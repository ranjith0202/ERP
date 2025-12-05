package com.xaria.finx.bo.impl;

import java.io.Serializable;
import java.sql.Connection;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.dao.GenericDao;


public class GenericManagerImpl<T, PK extends Serializable> implements
		GenericManager<T, PK> {
	protected final Log log = LogFactory.getLog(getClass());

	protected GenericDao<T, PK> genericDao;

	public GenericManagerImpl(GenericDao<T, PK> genericDao) {
		this.genericDao = genericDao;
	}

	public void clearL2Cache() throws Exception {
		genericDao.clearL2Cache();
	}
	public void clearL2CacheObject(String clazzName) throws Exception {
		genericDao.clearL2CacheObject(clazzName);
	}
	
	public void clearL2CacheCollection(String clazzName) throws Exception {
		genericDao.clearL2CacheCollection(clazzName);
	}
	 
	public List<T> getAll() throws Exception {
		return genericDao.getAll();
	}

	public List<T> getAllRecords(Class className) throws Exception {
		return genericDao.getAllRecords(className);
	}

	public T get(Class object, PK id) throws Exception {
		return genericDao.get(object, id);
	}

	public boolean exists(PK id) throws Exception {
		return genericDao.exists(id);
	}

	public T save(T object) throws Exception {
		return genericDao.save(object);
	}
	
	public void saveAll(List object) throws Exception {
		genericDao.saveAll(object);
	}
	
	 public T saveOnly(T object) throws Exception {
		 return genericDao.saveOnly(object);
	 }
	 
	 public T updateOnly(T object) throws Exception {
		 return genericDao.updateOnly(object);
	 }
	
	public void deleteAll(List object) throws Exception{
		genericDao.deleteAll(object);
		
	}

	public void remove(Class object, PK id) throws Exception {
		genericDao.remove(object, id);
	}

	public List getAllObj(Class t) throws Exception {
		return genericDao.getAllObj(t);
	}

	public boolean getDependentObjects(Class obj, String colName, PK id) throws Exception {
		return genericDao.getDependentObjects(obj, colName, id);
	}

	public List<T> getAllRecordsByQuery(Class className, String queryName) throws Exception {
		return genericDao.getAllRecordsByQuery(className, queryName);
	}

	public boolean isDuplicateRecord(String className,
			List<String> columnNames, List<String> valuesList,
			List<String> idColumns, List<String> idCloumnValuesList) throws Exception {
		return genericDao.isDuplicateRecord(className, columnNames, valuesList,
				idColumns, idCloumnValuesList);
	}

	public List<T> getLookupRecords(String className, String columnNames,
			String valuesList) throws Exception {
		return genericDao.getLookupRecords(className, columnNames, valuesList);
	}

	public T getSingleRecordByQuery(String className, String[] columnNames,
			String[] valuesList) throws Exception {
		return genericDao.getSingleRecordByQuery(className, columnNames,
				valuesList);
	}
	public T getSingleRecordHQLRaw(String queryName,
			Map<String, Object> valuesList) throws Exception {
		return genericDao.getSingleRecordHQLRaw(queryName,valuesList);
	}

	public List<T> getManyRecordByQuery(String queryName, String[] columnName,
			String[] columnValue) throws Exception {
		return genericDao.getManyRecordByQuery(queryName, columnName,
				columnValue);
	}

	public boolean updateRecordByQry(String hqlQry, Object[] valuesArray) throws Exception {
		return genericDao.updateRecordByQry(hqlQry, valuesArray);
	} 
	
	public List<T> getManyRecordByQueryObject(String queryName,String[] columnName,Object[] columnValue) throws Exception {
		  return genericDao.getManyRecordByQueryObject(queryName, columnName, columnValue);
	}

	public T getSingleRecordByQuery(String className, String[] columnNames,
			Object[] valuesList) throws Exception {
		
		return genericDao.getSingleRecordByQuery(className, columnNames,
				valuesList);
	}
	
	public List<T> getRecordsHQLRaw(String queryName, Map<String, Object> valuesList) throws Exception {
		return genericDao.getRecordsHQLRaw(queryName, valuesList);
	} 
	
	
		
	public List<T> getLookupRecordsByQuery(String queryName, String[] columnName,
			String[] columnValue) throws Exception {
		return genericDao.getManyRecordByQuery(queryName, columnName,
				columnValue);
	}
	
		 
	public List<T> getLookUpList(String hqlQuery, Map<String, Object> hqlParamMap,int currentPage,int pageSize) throws Exception {
		return genericDao.getLookUpList(hqlQuery, hqlParamMap,currentPage, pageSize);
	}
	 
	 public long getLookUpTotalCount(String hqlQuery,Map<String, Object> hqlParamMap) throws Exception {
		 return genericDao.getLookUpTotalCount(hqlQuery,hqlParamMap);
	 }

	
	public Connection getConnectionForReport() throws Exception {
		return genericDao.getConnectionForReport();
	}
	
	public String getMaxCode(String queryName, Map<String, Object> valuesList) throws Exception {
		return genericDao.getMaxCode(queryName, valuesList);
		
	}
	
}

