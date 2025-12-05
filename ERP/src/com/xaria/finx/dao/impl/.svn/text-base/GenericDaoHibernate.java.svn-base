package com.xaria.finx.dao.impl;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.hibernate.persister.collection.AbstractCollectionPersister;
import org.hibernate.persister.entity.EntityPersister;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.xaria.finx.dao.GenericDao;
import com.xaria.finx.util.Helper;
/**
 * 
 * @author Guna
 *
 */
public class GenericDaoHibernate<T, PK extends Serializable> extends
		HibernateDaoSupport implements GenericDao<T, PK> {
	protected final Log log = LogFactory.getLog(getClass());

	private Class<T> persistentClass;

	public GenericDaoHibernate(Class<T> persistentClass) {
		this.persistentClass = persistentClass;
	}

	public void clearL2Cache() throws Exception{
		  
		 SessionFactory sf = getHibernateTemplate().getSessionFactory();
		 
		 Map classMetadata = sf.getAllClassMetadata();
		 for (Object obj : classMetadata.values()) {
			 EntityPersister  ep = (EntityPersister) obj;
			 
			log.info("entity..."+ep.getEntityName());
		 if (ep.hasCache()) {
			 
			  log.info("Clear Obj"+ep.getCache().getRegionName());
			 
			 sf.evictEntity(ep.getCache().getRegionName());
		 }
		 }
		  
		 Map collMetadata = sf.getAllCollectionMetadata();
		 for (Object obj : collMetadata.values()) {
			 AbstractCollectionPersister  acp = (AbstractCollectionPersister) obj;
			 
			 log.info("collections"+acp.getName());
		 if (acp.hasCache()) {
			 log.info("Clear Obj"+acp.getCache().getRegionName());
		 sf.evictCollection(acp.getCache().getRegionName());
		 }
		 } 
	}
	
	public void clearL2CacheObject(String clazzName) throws Exception {		  
		 SessionFactory sf = getHibernateTemplate().getSessionFactory();		 
		 sf.evictEntity(clazzName); 		  
	}
	public void clearL2CacheCollection(String clazzName) throws Exception {
		SessionFactory sf = getHibernateTemplate().getSessionFactory();		 
		 sf.evictCollection(clazzName); 	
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
	
	public T getSingleRecordHQLRaw(String queryName,
			Map<String, Object> valuesList) throws Exception{

		List<T> objList = getSession().createQuery(queryName).setProperties(
						valuesList).list();
		
		if (objList != null && objList.size() > 0) {
			return objList.get(0);
		} else {
			return null;
		}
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
		return object;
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
	
	
	public Connection getConnectionForReport() throws Exception{
		return getSession().connection();
	}
	
	public int executeSQLQuery(String sqlquery) throws Exception {

		Connection connection = getHibernateTemplate().getSessionFactory()
				.getCurrentSession().connection();
		
		Statement _Statement = connection.createStatement();
		return _Statement.executeUpdate(sqlquery);
		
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


public String  updateRefCode(String transCode,Long companyId,Long branchId,Long finYearId) throws Exception {	
 	
	Connection _Connection = null;
 	String latestValue = null;
	PreparedStatement pstRefCode = null,pstRecCodeUp = null,pstRefDailyHistory = null,pstRefDailyHistoryUpdate = null;
	ResultSet rsRefCode = null,rsRefCodeDailyHiistory=null;
	try {
		
		_Connection = Helper.getSensitiveConnection();
		
		 /*`auto_num_id` int(11) NOT NULL AUTO_INCREMENT,
		  `trans_code` varchar(30) NOT NULL,
		  `prefix_code` varchar(10) NOT NULL,
		  `auto_num` int(11) NOT NULL,
		  `company_id` int(11) NOT NULL,
		  `branch_id` int(11) NOT NULL,
		  `` int(11) NOT NULL,*/
		
		String qryRefCode = " select * from auto_number where trans_code=? and company_id=? and branch_id=? and fin_year_id=? ";
		pstRefCode = _Connection.prepareStatement(qryRefCode);
		pstRefCode.setString(1, transCode);
		pstRefCode.setLong(2, branchId);
		pstRefCode.setLong(3, companyId);
		pstRefCode.setLong(4, finYearId);
		rsRefCode = pstRefCode.executeQuery();
		
		Long autoNumnerId = null, latestAutoNumber=null;
		
		if(rsRefCode.next()) {
			
			autoNumnerId = rsRefCode.getLong("auto_num_id");
			latestAutoNumber = rsRefCode.getLong("auto_num");
			long autoNum = rsRefCode.getLong("auto_num");
			if(autoNum != 100000) {
				latestValue = String.valueOf(autoNum);						
				autoNum = autoNum + 1;		
				
				for (int i = latestValue.length();i<4; i++) {
					latestValue = "0" + latestValue;
				}
				latestValue = rsRefCode.getString("prefix_code") + latestValue;
			}
			//latestValue = rsRefCode.getString("prefix_code") + String.valueOf(latestAutoNumber);
			latestAutoNumber = latestAutoNumber + 1;
			
			String qryRefCodeUp = "update auto_number set auto_num=? where auto_num_id=? ";
			pstRecCodeUp = _Connection.prepareStatement(qryRefCodeUp);
			pstRecCodeUp.setLong(1, latestAutoNumber);
			pstRecCodeUp.setLong(2, autoNumnerId);
			pstRecCodeUp.executeUpdate();
			pstRecCodeUp.close();
			
		}
		rsRefCode.close();
		pstRefCode.close();
		
		/*String curDate = Helper.getDbFormatDate(new Date());
		
		String qryDailyHistory = " select * from auto_number_daily_history where auto_number_id=? and update_date between ? and ? ";
		pstRefDailyHistory = _Connection.prepareStatement(qryDailyHistory);
		pstRefDailyHistory.setLong(1, branchId);
		pstRefDailyHistory.setString(2, curDate+" 00:00:00");
		pstRefDailyHistory.setString(3, curDate+" 23:59:59");
		rsRefCodeDailyHiistory = pstRefDailyHistory.executeQuery();
		
		
		if(rsRefCodeDailyHiistory.next()) {
			
			String qryRefCodeHistory = "update auto_number_daily_history set auto_num_end=? where auto_number_id=? ";
			pstRefDailyHistoryUpdate = _Connection.prepareStatement(qryRefCodeHistory);
			pstRefDailyHistoryUpdate.setLong(1, latestAutoNumber);
			pstRefDailyHistoryUpdate.setLong(2, autoNumnerId);
			pstRefDailyHistoryUpdate.executeUpdate();
			pstRefDailyHistoryUpdate.close();
			
		}else{
			
			String qryRefCodeHistory = "INSERT INTO auto_number_daily_history(auto_number_id,auto_num_start,auto_num_end,update_date)" +
					"VALUES (?,?,?,?) ";
			pstRefDailyHistoryUpdate = _Connection.prepareStatement(qryRefCodeHistory);
			pstRefDailyHistoryUpdate.setLong(1, autoNumnerId);
			pstRefDailyHistoryUpdate.setLong(2, latestAutoNumber);
			pstRefDailyHistoryUpdate.setLong(3, latestAutoNumber);
			pstRefDailyHistoryUpdate.setString(4, curDate+" 10:00:00");
			pstRefDailyHistoryUpdate.executeUpdate();
			pstRefDailyHistoryUpdate.close();
			
		}*/
		
		_Connection.commit();
		Helper.closeConnection(_Connection);
		
	} catch (Exception e) {
		
		if(pstRecCodeUp != null) {
			pstRecCodeUp.close();
		}
		if(pstRefCode != null) {
			pstRefCode.close();
		}
		if(rsRefCode != null) {
			rsRefCode.close();
		}
		
		if(pstRefDailyHistory != null) {
			pstRefDailyHistory.close();
		}
		if(pstRefDailyHistoryUpdate != null) {
			pstRefDailyHistoryUpdate.close();
		}
		if(rsRefCodeDailyHiistory != null) {
			rsRefCodeDailyHiistory.close();
		}
		
		if(null != _Connection && !_Connection.isClosed()) {
			_Connection.rollback();
			Helper.closeConnection(_Connection);
		}
		throw e;
	}
	return latestValue;
} 
 
}
