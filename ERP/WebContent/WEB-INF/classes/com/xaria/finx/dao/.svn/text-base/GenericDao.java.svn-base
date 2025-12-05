package com.xaria.finx.dao;

import java.io.Serializable;
import java.sql.Connection;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


 
/**
 * 
 * @author Guna
 *
 */

public interface GenericDao <T, PK extends Serializable> {
     
    public List<T> getAll() throws Exception;
    
    public void clearL2Cache() throws Exception;
    
    public void clearL2CacheObject(String clazzName) throws Exception;
    public void clearL2CacheCollection(String clazzName) throws Exception;
    
    public List<T> getAllRecords(Class className) throws Exception;
    
    public T get(Class object, PK id) throws Exception;
    
    public boolean exists(PK id) throws Exception;
    
    public T save(T object) throws Exception;  
    
    public T saveOnly(T object) throws Exception;
    public T updateOnly(T object) throws Exception;
    
    public void saveAll(List object) throws Exception;
    
    public void saveAll(SortedSet object) throws Exception;
    
    public void deleteAll(List object) throws Exception;
    
    public void remove(Class object,PK id) throws Exception;
        
    public List getAllObj(Class t) throws Exception;
    
    public T evict(T object) throws Exception;
    
    public boolean getDependentObjects(Class obj,String colName,PK id) throws Exception;
    
    public List<T> getAllRecordsByQuery(Class className,String queryName) throws Exception;

    public boolean isDuplicateRecord(String className,List<String> columnNames,
    		List<String> valuesList,List<String> idColumns,List<String> idCloumnValuesList) throws Exception;;
    
    public List<T> getLookupRecords(String className,String columnNames,String valuesList) throws Exception;
  
    public T getSingleRecordByQuery(String className,String[] columnNames,String[] valuesList) throws Exception;
    
    public List<T> getManyRecordByQuery(String queryName,String[] columnName,String[] columnValue) throws Exception;
  
    public boolean updateRecordByQry(String hqlQry, Object[] valuesArray) throws Exception;  
    
    public int updateRecordByQryInt(String hqlQry, Object[] valuesArray) throws Exception;
    
    public boolean updateRecordByQryBoolean(String hqlQry, Object[] valuesArray) throws Exception;

    public List<T> getManyRecordByQueryObject(String queryName,
    		String[] columnName,Object[] columnValue) throws Exception;  

	public T getSingleRecordByQuery(String className, String[] columnNames,	Object[] valuesList) throws Exception;
	
	public List<T> getRecordsHQLRaw(String queryName, Map<String, Object> valuesList) throws Exception;

	
	 public List<T> getLookupRecordsByQuery(String className,String[] columnNames,String[] valuesList) throws Exception;
    
	 public T getSingleRecordHQLRaw(String queryName,Map<String, Object> valuesList) throws Exception;

	 
	 public List<T> getLookUpList(String hqlQuery,  Map<String, Object> hqlParamMap,int currentPage,int pageSize) throws Exception;  
	 
	 public long getLookUpTotalCount(String hqlQuery, Map<String, Object> hqlParamMap) throws Exception; 
	 
	 public long getCountValue(String hqlQuery, Map<String, Object> hqlParamMap) throws Exception; 
	 
	 public List<T> getViewList(String queryName, Map<String, Object> valuesList) throws Exception;
		 
	 public Connection getConnectionForReport() throws Exception;
	 
	 public int executeSQLQuery(String sqlquery)	throws Exception;

	public String getMaxCode(String queryName, Map<String, Object> valuesList) throws Exception;
	
	public String updateRefCode(String transCode,Long companyId,Long branchId,Long finYearId) throws Exception;
}