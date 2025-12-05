package com.xaria.erp.accounting.common;


 
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.xaria.finx.common.Application;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.controller.LoginController;
/**
 *
 * @author Ulaganathan
 *
 */
public class AccHelper {
	public static SimpleDateFormat DB_DATE_FORMAT = new SimpleDateFormat(
			DateFormat.DB_DATE_FORMAT);
	public static SimpleDateFormat DB_TIME_STAMP = new SimpleDateFormat(
			DateFormat.DB_TIME_STAMP);
	public static SimpleDateFormat DB_TIME_STAMP_REP = new SimpleDateFormat(
			DateFormat.DB_TIME_STAMP_REP);
	public static SimpleDateFormat UPLOAD_DATE_FORMAT = new SimpleDateFormat(
			DateFormat.UPLOAD_DATE_FORMAT);	
	protected static Logger _log = Logger.getLogger(LoginController.class);
	
	
	
	/**
	 * Method getSensitiveConnection
	 * @return
	 * @throws Exception
	 */
	public static Connection getSensitiveConnection()throws Exception {
		Connection _Connection = Application.datasource.getConnection();
		_Connection.setAutoCommit(Boolean.FALSE); 
		_Connection.setReadOnly(Boolean.FALSE);
		return _Connection;
	}
		
	/**
	 * Method getReportConnection
	 * @return
	 * @throws Exception
	 */
	public static Connection getReportConnection()throws Exception {
		Connection _Connection = Application.datasource.getConnection();
		_Connection.setAutoCommit(Boolean.FALSE);
		_Connection.setReadOnly(Boolean.TRUE);
		return _Connection;
	}
	
	/**
	 * Method colseConnection
	 * @throws Exception
	 */
	public static void closeConnection(Connection _Connection)throws Exception {
		_Connection.setReadOnly(Boolean.FALSE);
		_Connection.close();	
	}
	
	public static void main1(String args[]){
		List<Object> list = new ArrayList<Object>();
		List<Object> listNew = new ArrayList<Object>();
		list.add("1");
		list.add("2");
		list.add("3");
		Map<String, List<Object>> ulaga = new HashMap<String, List<Object>>();
		ulaga.put("bankConfigDtlsList", list);
		listNew.addAll((List<Object>)ulaga.get("bankConfigDtlsList"));
		
		Map<String, Object> u = new HashMap<String, Object>();
		
		u.put("1", 1);
		u.put("1", 2);
		u.put("1", 3);
		u.put("1", 4);
		
		Collection<Object> coll = u.values();
		
		list.addAll(coll);
	
		Iterator<Object > iterator =list.iterator();
		
		
		if(iterator.hasNext()){
			
			Object object = iterator.next();
			
		
		}
	}
	
	
 }
	
	
