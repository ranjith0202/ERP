package com.xaria.erp.accounting.dao.impl;

import java.io.Serializable;
import java.sql.Connection;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.xaria.erp.accounting.dao.GenericDaoAcc;
/**
 * 
 * @author Guna
 *
 */
public class GenericDaoHibernateAcc<T, PK extends Serializable> extends
		HibernateDaoSupport implements GenericDaoAcc<T, PK> {
	protected final Log log = LogFactory.getLog(getClass());

	private Class<T> persistentClass;

	public GenericDaoHibernateAcc(Class<T> persistentClass) {
		this.persistentClass = persistentClass;
	}

	@SuppressWarnings("unchecked")
	public List<T> getAll() throws Exception{
		return super.getHibernateTemplate().loadAll(this.persistentClass);
	}

	public List<T> getAllRecords(Class className) throws Exception{
		return super.getHibernateTemplate().loadAll(className);
	}

	@SuppressWarnings("unchecked")
	public T get(Class object, PK id) throws Exception{
		T entity = (T) super.getHibernateTemplate().get(object, id);

		if (entity == null) {
			log.warn("Uh oh, '" + this.persistentClass + "' object with id '"
					+ id + "' not found...");
			throw new ObjectRetrievalFailureException(this.persistentClass, id);
		}

		return entity;
	}

	public boolean isDuplicateRecord(String className,
			List<String> columnNames, List<String> valuesList,
			List<String> idColumns, List<String> idCloumnValuesList) throws Exception {

		String query = "from " + className + " where 1=1 ";

		if (columnNames != null) {
			int i = 0;
			for (String columnName : columnNames) {
				query += " AND upper(" + columnName + ") = '" + valuesList.get(i).toUpperCase()
						+ "'";
				i++;
			}
		}

		if (idColumns != null) {

			log.info("query.." + query);

			int i = 0;
			for (String idColumn : idColumns) {

				log.info("query.." + idColumn);

				query += " AND " + idColumn + " <> '"
						+ idCloumnValuesList.get(i) + "'";
				i++;
			}
		}

		log.info("query.." + query);

		List objectList = getHibernateTemplate().find(query);

		if (objectList != null && objectList.size() > 0) {
			return Boolean.TRUE;
		}

		return Boolean.FALSE;

	}

	/*
	 * public List getLookupRecords(String className,String columnNames,String
	 * valuesList) { String query = "from "+className+" ";
	 * 
	 * if(valuesList != null) { query += " " + columnNames +" like '"+
	 * valuesList +"'%"; }
	 * 
	 * return getHibernateTemplate().find(query);
	 * 
	 * }
	 */

	public List<T> getRecordsHQLRaw(String queryName,
			Map<String, Object> valuesList) throws Exception{

		List objList = getSession().createQuery(queryName).setProperties(
						valuesList).list();
		return objList;

	}
	
	@SuppressWarnings("unchecked")
	public T evict(T object) throws Exception{
		super.getHibernateTemplate().evict(object);
		return object;
	}

	public List getLookupRecords(String queryName, String columnName,
			String columnValue) throws Exception{

		if (columnValue == null) {
			columnValue = "";
		}
		List objList = getHibernateTemplate().findByNamedQueryAndNamedParam(
				queryName, columnName, columnValue + "%");
		return objList;
	}

	@SuppressWarnings("unchecked")
	public boolean exists(PK id) throws Exception{
		T entity = (T) super.getHibernateTemplate().get(this.persistentClass,
				id);
		if (entity == null) {
			return false;
		} else {
			return true;
		}
	}

	public T saveOnly(T object) throws Exception{
		super.getHibernateTemplate().save(object);
		return null;
	}
	
	public T updateOnly(T object) throws Exception{
		super.getHibernateTemplate().saveOrUpdate(object);
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	public T save(T object) throws Exception{
		super.getHibernateTemplate().saveOrUpdate(object);
		int j = 0;
		
		/*getHibernateTemplate().execute(new HibernateCallback() {  
			public Object doInHibernate(Session session)
					throws HibernateException, SQLException {
				j = 12;
				//////Query queryObj = session.createQuery("{call ItemUpdateProc(18, 7, 1,45)}"); ///
			//	queryObj.list();
				return null;
			}
			
		}); */
		
	
	
		 
	
		
		 
		               // st.setString(1, Formatter.format(t));
		                //st.setString(2, formatter.format(parameter2));
		               
		 
		
		return object;
	}
	
	

	
	
	
	
	
	
  
   
 
 
	
	
	public void saveAll(List object) throws Exception{
		super.getHibernateTemplate().saveOrUpdateAll(object);
	}
	
	 public void saveAll(SortedSet object) throws Exception {
		 super.getHibernateTemplate().saveOrUpdateAll(object);
	 }

	public void remove(Class object, PK id) throws Exception{
		super.getHibernateTemplate().delete(this.get(object, id));
	}
	
	public void deleteAll(List object) throws Exception{
		super.getHibernateTemplate().deleteAll(object);
		
	}

	
	public List getAllObj(Class t) throws Exception {
		/*
		 * StopWatch stopWatch = new StopWatch(); stopWatch.start();
		 */
		// Criteria criteria=getSession().createCriteria(t).setCacheable(true);
		// stopWatch.stop();
		// return criteria.list();
		return super.getHibernateTemplate().loadAll(t);
	}

	public boolean getDependentObjects(Class obj, String colName, PK id)
			throws Exception {
		List list = getHibernateTemplate().find(
				"from Character o where o." + colName + " ='" + id + "'");
		if (null != list) {
			return true;
		} else {
			return false;
		}
	}
	
	public List<T> getAllRecordsByQuery(Class className, String queryName) throws Exception{
		return getHibernateTemplate().findByNamedQuery(queryName);
		}

	public T getSingleRecordByQuery(String queryName, String[] columnName,
			String[] columnValue) throws Exception{
		List<T> objList = getHibernateTemplate().findByNamedQueryAndNamedParam(
				queryName, columnName, columnValue);

		if (objList != null && objList.size() > 0) {
			return objList.get(0);
		} else {
			return null;
		}

	}

	public List<T> getManyRecordByQuery(String queryName, String[] columnName,
			String[] columnValue) throws Exception{
		List<T> objList = getHibernateTemplate().findByNamedQueryAndNamedParam(
				queryName, columnName, columnValue);

		return objList;

	}

	public List<T> getManyRecordByQueryObject(String queryName,
			String[] columnName, Object[] columnValue) throws Exception{
		List<T> objList = getHibernateTemplate().findByNamedQueryAndNamedParam(
				queryName, columnName, columnValue);

		return objList;
	}

	public boolean updateRecordByQry(String hqlQry, Object[] valuesArray) throws Exception{
		getHibernateTemplate().bulkUpdate(hqlQry, valuesArray);
		return Boolean.TRUE;
	}
	
	public int updateRecordByQryInt(String hqlQry, Object[] valuesArray) throws Exception{
		return getHibernateTemplate().bulkUpdate(hqlQry, valuesArray);
	}
	
	public boolean updateRecordByQryBoolean(String hqlQry, Object[] valuesArray) throws Exception{
		int affectedRow= getHibernateTemplate().bulkUpdate(hqlQry, valuesArray);
		getHibernateTemplate().flush();
		getHibernateTemplate().clear();
		if(affectedRow>0){
			return Boolean.TRUE;
		} 
		return Boolean.FALSE;
	}

	 
	 

	public T getSingleRecordByQuery(String queryName, String[] columnNames,
			Object[] valuesList) throws Exception{
		List<T> objList = getHibernateTemplate().findByNamedQueryAndNamedParam(
				queryName, columnNames, valuesList);

		if (objList != null && objList.size() > 0) {
			return objList.get(0);
		} else {
			return null;
		}

	} 
	
	
	
	public List<T> getLookupRecordsByQuery(String queryName, String[] columnName,
			String[] columnValue) throws Exception{
		List<T> objList = getHibernateTemplate().findByNamedQueryAndNamedParam(
				queryName, columnName, columnValue);

		return objList;

	}
	 
	
	
	 
	public List<T> getLookUpList(String hqlQuery, Map<String, Object> hqlParamMap,int currentPage,int pageSize) throws Exception{  
		
		
		Query queryObj = getSession().createQuery(hqlQuery).setProperties(
				hqlParamMap);
		queryObj.setFirstResult((currentPage - 1) * pageSize);
		queryObj.setMaxResults(pageSize);
		return queryObj.list();
	} 
	 
	public long getLookUpTotalCount(String hqlQuery, Map<String, Object> hqlParamMap) throws Exception {  
		List countValue = getSession().createQuery(hqlQuery).setProperties(
				hqlParamMap).list();
		
		if(null != countValue && countValue.size() > 0) {
			String recCount = String.valueOf(countValue.get(0));
			
			if(null != recCount) {				
				return Long.parseLong(recCount);
			}
		}  
		
		return 0;
	}
	 public long getCountValue(String hqlQuery, Map<String, Object> hqlParamMap) throws Exception {
		
		 List countValue = getSession().createQuery(hqlQuery).setProperties(
					hqlParamMap).list();
			
			if(null != countValue) {
				String recCount = String.valueOf(countValue.get(0));
				
				if(null != recCount) {				
					return Long.parseLong(recCount);
				}
			}  
			
			return 0;
	 }
	
	public List<T> getViewList(String queryName, Map<String, Object> valuesList) throws Exception {
		List list = getSession().createQuery(queryName).setProperties(
				valuesList).list();
	return list;
	}
	
	public String getLedgerId(String queryName, Map<String, Object> valuesList) throws Exception {
		
		List list = getSession().createQuery(queryName).setProperties(
			valuesList).list();
		if(list.size() > 0){
			return list.get(0).toString();
		}else {
			return null;
		}
	}
	
	public Connection getConnectionForReport() throws Exception{
		return getSession().connection();
	}
	
	public String getMaxCode(String queryName, Map<String, Object> valuesList) throws Exception {
		
		List list = getSession().createQuery(queryName).setProperties(
			valuesList).list();
			
		if(null != list.get(0)){
			return list.get(0).toString();
		}else {
			return null;
		}
	}
}
