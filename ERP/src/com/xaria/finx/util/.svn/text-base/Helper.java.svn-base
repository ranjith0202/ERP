package com.xaria.finx.util;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.context.NoSuchMessageException;

import com.xaria.erp.accounting.common.AccountGroupEntry;
import com.xaria.finx.bean.ReferenceData;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.common.Application;
import com.xaria.finx.common.ApplicationGlobalContext;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.controller.LoginController;
import com.xaria.finx.model.Branch;
import com.xaria.lionerp.common.ItemEntry;

/**
 *
 * @author Thiru
 *
 */

public class Helper {
	public static SimpleDateFormat DB_DATE_FORMAT = new SimpleDateFormat(
			DateFormat.DB_DATE_FORMAT);
	public static SimpleDateFormat DB_TIME_STAMP = new SimpleDateFormat(
			DateFormat.DB_TIME_STAMP);
	public static SimpleDateFormat DB_TIME_STAMP_REP = new SimpleDateFormat(
			DateFormat.DB_TIME_STAMP_REP);
	public static SimpleDateFormat UPLOAD_DATE_FORMAT = new SimpleDateFormat(
			DateFormat.UPLOAD_DATE_FORMAT);	
	
	public  static SimpleDateFormat DB_DATE_FORMAT_NEW=new SimpleDateFormat(
			DateFormat.DB_DATE_FORMAT_NEW);
	
	public  static SimpleDateFormat UI_DATE_FORMAT=new SimpleDateFormat(
			DateFormat.OT_DATE_FORMAT);
	
	
	public static Timestamp CURRENT_TIME_FORMAT = new Timestamp(0);	
	protected static Logger _log = Logger.getLogger(LoginController.class);
	
	protected static MasterBO masterManager;
	/**
	 * Method getInQueryLong
	 * @param FieldName
	 * @param inOrNotInOper
	 * @param lisValue
	 * @return
	 */
	public static String getInQueryLong(String FieldName,String inOrNotInOper,
			List<Long> lisValue) throws Exception { 

		if(null == lisValue) {
			return "";
		}
		
		if (lisValue.size() > 1000) {
			int count = 0;
			int listSize = lisValue.size();
			StringBuilder subQry = new StringBuilder(1000); 
			subQry.append("(" + FieldName + " " + inOrNotInOper +" (");  
				
			for(int i=0;i<listSize;i++) {
				++count;
				
				if (count==1001 && listSize >=i+1) {
					
					if(inOrNotInOper.trim().equalsIgnoreCase("IN")) {
						subQry.append(") or " + FieldName + " " + inOrNotInOper +" (");
					} else {
						subQry.append(") AND " + FieldName + " " + inOrNotInOper +" (");
					} 
					count=1;
				} 
				 
				subQry.append(lisValue.get(i)); 
				
				if(listSize>i+1 && count!=1000) {
					subQry.append(",");
				}
			}
			subQry.append("))");
			 
			return subQry.toString();
			
		} else if(lisValue.size() > 0) {
			String subQry = FieldName + " " + inOrNotInOper +" (" + lisValue.toString().substring
			(1,lisValue.toString().length()-1) + ") ";
			return subQry;
		} else {
			String subQry = FieldName + " " + inOrNotInOper +" ('') ";
			return subQry;
		}
	} 
	
	/**
	 * Method getInQueryString
	 * @param FieldName
	 * @param inOrNotInOper
	 * @param lisValue
	 * @return
	 */
	public static String getInQueryString(String FieldName,String inOrNotInOper,
			 List<String> lisValue) throws Exception { 

		if(null == lisValue) {
			return "";
		}
		
		if (lisValue.size() > 1) {
			int count = 0;
			int listSize = lisValue.size();
			StringBuilder subQry = new StringBuilder(1000); 
			subQry.append("(" + FieldName + " " + inOrNotInOper +" (");  
				
			for(int i=0;i<listSize;i++) {
				++count;
				
				if (count==1001 && listSize >=i+1) {
					
					if(inOrNotInOper.trim().equalsIgnoreCase("IN")) {
						subQry.append(") or " + FieldName + " " + inOrNotInOper +" (");
					} else {
						subQry.append(") AND " + FieldName + " " + inOrNotInOper +" (");
					} 
					count=1;
				} 
				 
				subQry.append("'" + lisValue.get(i).trim() + "'");
				
				if(listSize>i+1 && count!=1000) {
					subQry.append(",");
				}
			}
			subQry.append("))"); 
			
			return subQry.toString();			
		
		} else {
			String subQry = FieldName + " " + inOrNotInOper +" ('') ";
			return subQry;
		}
	} 
	
	
	/**
	 * Method getInQueryString
	 * @param FieldName
	 * @param inOrNotInOper
	 * @param lisValue
	 * @return
	 */
	public static String getInQueryLableValue(String FieldName,String inOrNotInOper,
			 List<LabelValue> lisValue) throws Exception { 

		if(null == lisValue) {
			return "";
		}
		
		if (lisValue.size() > 1) {
			int count = 0;
			int listSize = lisValue.size();
			StringBuilder subQry = new StringBuilder(1000); 
			subQry.append("(" + FieldName + " " + inOrNotInOper +" (");  
				
			for(int i=0;i<listSize;i++) {
				++count;
				
				if (count==1001 && listSize >=i+1) {
					
					if(inOrNotInOper.trim().equalsIgnoreCase("IN")) {
						subQry.append(") or " + FieldName + " " + inOrNotInOper +" (");
					} else {
						subQry.append(") AND " + FieldName + " " + inOrNotInOper +" (");
					} 
					count=1;
				} 
				 
				subQry.append("'" + lisValue.get(i).getLableValue() + "'");
				
				if(listSize>i+1 && count!=1000) {
					subQry.append(",");
				}
			}
			subQry.append("))"); 
			
			return subQry.toString();			
		
		} else {
			String subQry = FieldName + " " + inOrNotInOper +" ('"+lisValue.get(0).getLableValue()+"') ";
			return subQry;
		}
	} 

	public static Long getFinancialID(HttpServletRequest request) throws Exception {
		HttpSession session = request.getSession(false);
		 return Long.parseLong(String.valueOf(session.getAttribute("FIN_YEAR_ID")));
	}
	
	/**
	 * Load branch list. This branch list filter based on the user access/Active Branch.
	 */
	public static String fetchBranchIdListStr(HttpServletRequest request) throws Exception {
		HttpSession session = request.getSession(false);
		List<LabelValue> sesBranchList = (ArrayList<LabelValue>) session.getAttribute("ACTIVE_BRANCH_LIST");
		
		StringBuilder branchIdStr = new StringBuilder();
		boolean firstValFlag = true;
		
		if(sesBranchList !=null &&  sesBranchList.size() > 0 ){
			for (LabelValue labelValue : sesBranchList) {
				if(firstValFlag) {
					branchIdStr.append(labelValue.getLableValue().toString());
					firstValFlag = false;
				} else {
					branchIdStr.append(",");
					branchIdStr.append(labelValue.getLableValue().toString());
				}
				
			}
		}
		return branchIdStr.toString();
	}
	
	public static Double floorRound(double amount) throws Exception {
		return Math.floor(amount);
	}
	public static Double normalRound(double amount) throws Exception {
		return Double.valueOf(Math.round(amount));
	}
	public static Double ceilRound(double amount) throws Exception {
		return Math.ceil(amount);
	}
	
	
	public static Long getUserBranchId(HttpServletRequest request) throws Exception {
		
		return (Long) request.getSession().getAttribute("HOME_BRANCH_ID") ;
		
	}
	
	public static String getUserName(HttpServletRequest request) throws Exception {
		
		return (String) request.getSession().getAttribute("USER_NAME") ;
		
	}
	public static String getUserShortName(HttpServletRequest request) throws Exception {
		
		return (String) request.getSession().getAttribute("USER_SHORT_NAME") ;
		
	}
	/**
	 * Method getBranchName
	 * @param _Connection
	 * @param branchId
	 * @return
	 * @throws Exception
	 */
	public static Branch getBranch(Connection _Connection,Long branchId) throws Exception {
		
		PreparedStatement pstBranch = null;
		ResultSet rsBranch = null;
		Branch _branchObj = new Branch();
		try {
			String qryBranch = "SELECT branch_id,branch_name,branch_code,address1,address2,address3," +
					" pincode,smso_branch_code,phone_no,acc_branch_code from branch where branch_id=?"; 
			pstBranch = _Connection.prepareStatement(qryBranch); 
			pstBranch.setLong (1,branchId);
			rsBranch = pstBranch.executeQuery();
	  		
			if(rsBranch.next()){
				_branchObj.setBranchId(rsBranch.getLong("branch_id"));
				_branchObj.setBranchName(rsBranch.getString("branch_name"));
				_branchObj.setBranchCode(rsBranch.getString("branch_code"));
				_branchObj.setAddress1(rsBranch.getString("address1"));
				_branchObj.setAddress2(rsBranch.getString("address2"));
				_branchObj.setAddress3(rsBranch.getString("address3"));
				_branchObj.setPinCode(rsBranch.getString("pincode"));
				_branchObj.setSmsoBranchCode(rsBranch.getString("smso_branch_code"));
				_branchObj.setPhoneNumber(rsBranch.getString("phone_no"));
				_branchObj.setAccBranchCode(rsBranch.getLong("acc_branch_code"));
				
			} 
			pstBranch.close();
			rsBranch.close();
			
		} catch (Exception e) {
			if(pstBranch != null) {
				pstBranch.close();
			}
			if(rsBranch != null) {
				rsBranch.close();
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		
		return _branchObj;
	}
	
	
public static String getBranchName(Connection _Connection,Long branchId) throws Exception {
		
		PreparedStatement pstBranch = null;
		ResultSet rsBranch = null;
		String branchName ="";
		try {
			String qryBranch = "SELECT getBranchName(?)"; 
			pstBranch = _Connection.prepareStatement(qryBranch); 
			pstBranch.setLong (1,branchId);
			rsBranch = pstBranch.executeQuery();
	  		
			if(rsBranch.next()){
				
				branchName = rsBranch.getString(1);
			} 
			pstBranch.close();
			rsBranch.close();
			
		} catch (Exception e) {
			if(pstBranch != null) {
				pstBranch.close();
			}
			if(rsBranch != null) {
				rsBranch.close();
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		
		return branchName;
	}




public static Long getLedgerId(Connection _Connection,Long branchId,String accthead) throws Exception {
	
	PreparedStatement pstLedger = null;
	ResultSet rsLedger = null;
	Long ledgerId = null;
	try {
		String qryLedger = "SELECT a.ledger_id FROM acc_posting_config_dtl a,acc_posting_config b where " +
				" a.acc_head=? and a.acc_config_hdr_id=b.acc_config_id and b.branch_id=?"; 
		pstLedger = _Connection.prepareStatement(qryLedger); 
		pstLedger.setString(1,accthead);
		pstLedger.setLong (2,branchId);
		rsLedger = pstLedger.executeQuery();
  		
		if(rsLedger.next()){
			
			ledgerId = rsLedger.getLong("a.ledger_id");
		} 
		rsLedger.close();
		pstLedger.close();
		
	} catch (Exception e) {
		if(rsLedger != null) {
			rsLedger.close();
		}
		if(pstLedger != null) {
			pstLedger.close();
		}
		_log.error(e.getMessage(), e);
		throw e;
	}
	
	return ledgerId;
}



/**
 * getRelationShipName
 * @param relationshipId
 * @return RelationShipName
 * @throws Exception
 */
public static String getRelationShipName(Long relationshipId) throws Exception {
	
	String relationShip = "";
  		
		List<LabelValue> relationshipList = (List<LabelValue>) ReferenceDataServices.getReferenceData(ReferenceData.RELATIONSHIP_MASTER);
		
		for (LabelValue labelValue : relationshipList) {
			if(labelValue.getLableValue().equals(relationshipId)){
				relationShip = labelValue.getLabel();
			}
		}
	
	return relationShip;
}

	
	/**
	 * Method getBranchName
	 * @param _Connection
	 * @param branchId
	 * @return
	 * @throws Exception
	 */
	public static String getUserName(Connection _Connection,Long userId) throws Exception {
		
		PreparedStatement pstUser = null;
		ResultSet rsUser = null;
		String userName = "";
		try {
			String qryUser = "SELECT user_name from app_user_master where user_id=?"; 
			pstUser = _Connection.prepareStatement(qryUser); 
			pstUser.setLong (1,userId);
			rsUser = pstUser.executeQuery();
	  		
			if(rsUser.next()){
				userName =  rsUser.getString("user_name");
			} 
			pstUser.close();
			rsUser.close();
			
		} catch (Exception e) {
			if(pstUser != null) {
				pstUser.close();
			}
			if(rsUser != null) {
				rsUser.close();
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		
		return userName;
	}
	
	/**
	 * Method isBranchClosed
	 * @param toBranchId
	 * @return
	 * @throws Exception
	 */
	
	public static Boolean isBranchClosed(Connection _Connection,Long toBranchId) throws Exception {
		
		PreparedStatement branchClosedPst =null;
		ResultSet branchClosedRs = null;
		Boolean isclosedFlag=false;
		
		try {
			
			String branchClosed = ("SELECT * FROM branch where branch_status=1 and branch_id=? and day_closed_date=? ");
			branchClosedPst = _Connection.prepareStatement(branchClosed);
			branchClosedPst.setLong(1, toBranchId);
			branchClosedPst.setDate(2, Helper.getApplicationDate());
			branchClosedRs = branchClosedPst.executeQuery();
			
			if(branchClosedRs.first()){
				isclosedFlag=true;
			}
			
			branchClosedPst.close();
			branchClosedRs.close();
		
		} catch (Exception e) {
			
			if(branchClosedPst != null) {
				branchClosedPst.close();
			}
			if(branchClosedRs != null) {
				branchClosedRs.close();
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		
		return isclosedFlag;
	}
	
	/**
	 * Method getBranchName
	 * @param _Connection
	 * @param branchId
	 * @return
	 * @throws Exception
	 */
	/*public String getAppKeyName(Connection _Connection,String keyListName,String keyCode) throws Exception {
		
		PreparedStatement pstAppKey = null;
		ResultSet rsAppKey = null;
		String appKeyName = "";
		try {
			String qryAppKey = "SELECT key_desc from application_keys where key_list=? and key_code=?"; 
			pstAppKey = _Connection.prepareStatement(qryAppKey); 
			pstAppKey.setString (1,keyListName);
			pstAppKey.setString (2,keyCode);
			rsAppKey = pstAppKey.executeQuery();
	  		
			if(rsAppKey.next()){
				appKeyName =  rsAppKey.getString("key_desc");
			} 
			pstAppKey.close();
			rsAppKey.close();
			
		} catch (Exception e) {
			if(pstAppKey != null) {
				pstAppKey.close();
			}
			if(rsAppKey != null) {
				rsAppKey.close();
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		
		return appKeyName;
	}*/
		
	/**
	 * Method getKeyList
	 * @param language
	 * @param keyListName
	 * @param chooseName
	 * @param ommitList
	 * @return
	 * @throws Exception
	 */
	public static List<LabelValue> getKeyList(String keyListName,String chooseName,
		String[] ommitList) throws Exception { 
		Map<String, Object> keyMap = (HashMap<String, Object>) ApplicationGlobalContext._ServletContext
				.getAttribute("applicationKeyMap");

		List<LabelValue> keyList = new ArrayList<LabelValue>();

		if (null != chooseName) {
			if (chooseName.equalsIgnoreCase("C")) { 
				keyList.add(new LabelValue(getDynamicMessage("Common.Choose", null), ""));
			} else if (chooseName.equalsIgnoreCase("A")) {
				keyList.add(new LabelValue("All", ""));
			}
		}

		keyList.addAll((ArrayList<LabelValue>) keyMap.get(keyListName));
		
		if (null != ommitList) {
			int length = ommitList.length;
			for (int i = 0; i < length; i++) {
				int keySize = keyList.size();
				for (int j = 0; j < keySize; j++) {
					LabelValue _LabelValue = keyList.get(j);
					if (_LabelValue.getValue().equals(ommitList[i])) {
						keyList.remove(j);
						keySize--;
						j--;
					}
				}
			}
		}

		return keyList;
	}
	
	/**
	 * Method getSelectKeyList
	 * @param keyListName
	 * @param chooseName
	 * @param selectList
	 * @return keyList1
	 * @throws Exception
	 */
	public static List<LabelValue> getSelectKeyList(String keyListName,String chooseName,
			String[] selectList) throws Exception { 
			Map<String, Object> keyMap = (HashMap<String, Object>) ApplicationGlobalContext._ServletContext
					.getAttribute("applicationKeyMap");

			List<LabelValue> keyList = new ArrayList<LabelValue>();
			List<LabelValue> newkeyList = new ArrayList<LabelValue>();

			if (null != chooseName) {
				if (chooseName.equalsIgnoreCase("C")) { 
					keyList.add(new LabelValue(getDynamicMessage("Common.Choose", null), ""));
					newkeyList.add(new LabelValue(getDynamicMessage("Common.Choose", null), ""));
				} else if (chooseName.equalsIgnoreCase("A")) {
					keyList.add(new LabelValue("All", ""));
					newkeyList.add(new LabelValue("All", ""));
				}
			}
			keyList.addAll((ArrayList<LabelValue>) keyMap.get(keyListName));
			if (null != selectList) {			
				int length = selectList.length;			
				for (int i = 0; i < length; i++) {				
					int keySize = keyList.size();
					for (int j = 0; j < keySize; j++) {
						LabelValue _LabelValue = keyList.get(j);
						if (_LabelValue.getValue().equals(selectList[i])) {
							newkeyList.add(_LabelValue);						
						}
					}
				}
			}
			return newkeyList;
		}

	/**
	 * Method getKeyDesc
	 * @param language
	 * @param keyListName
	 * @param keycode
	 * @return
	 * @throws Exception
	 */
	public static String getKeyDesc(String keyListName, String keycode)	throws Exception {
		String keyDesc = "";		
		Map<String, Object> keyMap = (HashMap<String, Object>) ApplicationGlobalContext._ServletContext
				.getAttribute("applicationKeyMap");

		List<LabelValue> keyList = new ArrayList<LabelValue>();
		keyList.addAll((ArrayList<LabelValue>) keyMap.get(keyListName));

		if (null != keycode) {
			int keySize = keyList.size();
			for (int j = 0; j < keySize; j++) {
				LabelValue _LabelValue = keyList.get(j);
				if (_LabelValue.getValue().equals(keycode)) {
					return _LabelValue.getLabel();
				}
			}
		}
		return keyDesc;
	}	
	
	/**
	 * Method getFirstElement
	 * @param language
	 * @param keyList
	 * @param chooseName
	 * @return
	 * @throws Exception
	 */
	public static List<LabelValue> getFirstElement(List<LabelValue> keyList,
		String chooseName) throws Exception {
		
		if (null != chooseName) {
			if (chooseName.equalsIgnoreCase("C")) {
				keyList.add(0, new LabelValue(getDynamicMessage("Common.Choose",null),""));
			} else if (chooseName.equalsIgnoreCase("A")) {			
				keyList.add(0, new LabelValue(getDynamicMessage("Common.all",null),""));
			} else if (chooseName.equalsIgnoreCase("")) {
				keyList.add(0, new LabelValue("", ""));
			}
		}

		return keyList;
	}
	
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
	
	/**
	 * Method getDateFromString
	 * @param dateFormate
	 * @param newDate
	 * @return
	 * @throws Exception
	 */
	public static java.sql.Date getDateFromString(String dateFormate,String newDate) throws Exception {

		if (newDate == null) {
			return null;
		}

		if (dateFormate.equals(DateFormat.DB_DATE_FORMAT)) {
			return new java.sql.Date(DB_DATE_FORMAT.parse(newDate).getTime());
		} else if (dateFormate.equals(DateFormat.DB_TIME_STAMP)) {
			return new java.sql.Date(DB_TIME_STAMP.parse(newDate).getTime());
		}
		
		return null;
	}

	/**
	 * Method getStringFromDate
	 * @param dateFormate
	 * @param newDate
	 * @return
	 * @throws Exception
	 */
	public static String getStringFromDate(String dateFormate,java.sql.Date newDate) throws Exception {

		if (newDate == null) {
			return null;
		}

		if (dateFormate.equals(DateFormat.DB_DATE_FORMAT)) {
			return DB_DATE_FORMAT.format(newDate);
		} else if (dateFormate.equals(DateFormat.DB_TIME_STAMP)) {
			return DB_TIME_STAMP.format(newDate);
		}
		
		return null;
	}
	
	/**
	 * Method getStringFromUtilDate
	 * @param dateFormate
	 * @param newDate
	 * @return
	 * @throws Exception
	 */
	public static String getStringFromUtilDate(String dateFormate,java.util.Date newDate) throws Exception {

		if (newDate == null) {
			return null;
		}

		if (dateFormate.equals(DateFormat.DB_DATE_FORMAT)) {
			return DB_DATE_FORMAT.format(newDate);
		} else if (dateFormate.equals(DateFormat.DB_TIME_STAMP)) {
			return DB_TIME_STAMP.format(newDate);
		}
		
		return null;
	}
	
	/**
	 * Method getDateParameter
	 * @param newDate
	 * @return
	 * @throws Exception
	 */
	public static java.sql.Date getDateParameter(String newDate) throws Exception {
		
		String dateFormate =DateFormat.DB_DATE_FORMAT;
		
		if ( null != newDate && newDate.trim().length() > 0) { 
			
			if (dateFormate.equals(DateFormat.DB_DATE_FORMAT)) {
				return new java.sql.Date(DB_DATE_FORMAT.parse(newDate).getTime());
			} else if (dateFormate.equals(DateFormat.DB_TIME_STAMP)) {
				return new java.sql.Date(DB_TIME_STAMP.parse(newDate).getTime());
			}			
		} else {
			return null;
		}
		
		return null;
	}
	
	public static java.sql.Date addSqlDates(java.sql.Date date,String type,int count) throws Exception{

		 Calendar cal =Calendar.getInstance();
		 cal.setTime(date);
		 //Add Date
		 if("D".equals(type))
			 cal.add(Calendar.DATE, count);
		 //Add Month
		if("M".equals(type))
			cal.add(Calendar.MONTH, count);
		//Add Year
		if("Y".equals(type))
			cal.add(Calendar.YEAR, count);
		
		return  new java.sql.Date(DB_DATE_FORMAT.parse(DB_DATE_FORMAT.format(cal.getTime())).getTime());
		//_DateFormat.format(cal.getTime());
	}
	
	public static java.sql.Date addOneDaySQLDate(java.sql.Date newDate) throws Exception {
		Calendar toCal = Calendar.getInstance();
		toCal.setTime(newDate); 
		toCal.add(Calendar.DATE, 1); 
		return new java.sql.Date(toCal.getTimeInMillis()); 
	}
	
	public static java.sql.Date getPreviousDaySQLDate(java.sql.Date newDate) throws Exception {
		Calendar toCal = Calendar.getInstance();
		toCal.setTime(newDate); 
		toCal.add(Calendar.DATE, -1); 
		return new java.sql.Date(toCal.getTimeInMillis()); 
	}
	
	
	public static java.sql.Date getPreviousMonthSQLDate(java.sql.Date newDate,Integer month) throws Exception {
		Calendar toCal = Calendar.getInstance();
		toCal.setTime(newDate); 
		toCal.add(Calendar.MONTH, -month); 
		return new java.sql.Date(toCal.getTimeInMillis()); 
	}
	
	
	public static java.sql.Date addAppOneMonthSQLDate(java.sql.Date newDate) throws Exception {
		Calendar toCal = Calendar.getInstance();
		toCal.setTime(newDate); 
		toCal.add(Calendar.DATE, 30); 
		return new java.sql.Date(toCal.getTimeInMillis()); 
	}
	
	public static Date addOneDayUtilDate(Date newDate) throws Exception {
		Calendar toCal = Calendar.getInstance();
		toCal.setTime(newDate); 
		toCal.add(Calendar.DATE, 1); 
		return toCal.getTime(); 
	}

	/**
	 * Method getUploadDateFromString
	 * @param dateFormate
	 * @param newDate
	 * @return
	 * @throws Exception
	 */
	public static java.sql.Date getUploadDateFromString(String dateFormate,	String newDate)
		throws Exception {

		if (newDate == null) {
			return null;
		}

		if (dateFormate.equals(DateFormat.UPLOAD_DATE_FORMAT)) {
			return new java.sql.Date(UPLOAD_DATE_FORMAT.parse(newDate).getTime());
		}
		
		return null;
	}
	
	/**
	 * Method getCurrentDateTimeString
	 * @return
	 * @throws Exception
	 */
	public static String getCurrentDateTimeString() throws Exception {
		return DB_TIME_STAMP.format(new Timestamp(System.currentTimeMillis()));
	}
	
	public static String getReportTime() throws Exception {
		return DB_TIME_STAMP_REP.format(new Timestamp(System.currentTimeMillis()));
	}
	
	/**
	 * Method getCurrentDateString	 * @return
	 * @throws Exception
	 */
	public static String getCurrentDateString() throws Exception {
		 SimpleDateFormat dateFormat = new SimpleDateFormat(DateFormat.DB_DATE_FORMAT);
		return	dateFormat.format(new Date()); 
	}
	
	
	public static String getCurrentTimeString() throws Exception {
		 SimpleDateFormat dateFormat = new SimpleDateFormat(DateFormat.DATE_FORMAT_24_HOURS);
		return	dateFormat.format(new Date()); 
	}
	 
	/**
	 * Method getCurrentDateTime
	 * @return
	 * @throws Exception
	 */
	public static java.sql.Timestamp getCurrentDateTime() throws Exception {
		return new Timestamp(System.currentTimeMillis());
	}
	
	/**
	 * Method getApplicationDate
	 * @return
	 * @throws Exception
	 */
	
   public static java.sql.Date getApplicationDate() throws Exception {
	   return new java.sql.Date(new Date().getTime());
	 //return Application.applicationDate;
   }
	
   public static String getApplicationDateStr() throws Exception {
	   SimpleDateFormat _dateFormat = new SimpleDateFormat(DateFormat.DB_DATE_FORMAT);
	   return _dateFormat.format(new java.sql.Date(new Date().getTime()));
	  //return Application.applicationDateString;
   }
	
   public static java.util.Date getApplicationDateUtil() throws Exception {	   
	 //Date appDate = new Date(Application.applicationDate.getTime());
	 //return appDate;
	   return new Date();
  }
   
	
	
	/**
	 * Method getCurrentDate
	 * @return
	 * @throws Exception
	 */
	public static java.sql.Date getCurrentDate() throws Exception {
		return new java.sql.Date(System.currentTimeMillis());
	}	 
	
	/**
	 * Method getDynamicMessage
	 * @param keyCode
	 * @param keyValue
	 * @param language
	 * @return
	 * @throws Exception
	 */
	public static String getDynamicMessage(String keyCode, String[] keyValue) {		
		try {	
			return Application.messageBundle.getMessage(keyCode, keyValue,Locale.ENGLISH);			
		} catch (NoSuchMessageException e) {
			return "There is no message for the code ["+keyCode+"]";
		} 

	} 	 
	
	/**
	 * Method getDisplayMessage
	 * @param language
	 * @param keyCode
	 * @return
	 * @throws Exception
	 */
	public static String getDisplayMessage(String keyCode) {		
		try {
			ResourceBundle _Bundle = ResourceBundle.getBundle("DisplayResources"); 			
			return _Bundle.getString(keyCode).trim();			
		} catch (NoSuchMessageException e) {
			return "There is no display value for the code ["+keyCode+"]";
		} 
	}	
	
	/**
	 * Method getDisplayMessage
	 * @param language
	 * @param keyCode
	 * @return
	 * @throws Exception
	 */
	public static String getAppPropertyStr(String keyCode) {		
		try {
			ResourceBundle _Bundle = ResourceBundle.getBundle("Application"); 			
			return _Bundle.getString(keyCode).trim();			
		} catch (NoSuchMessageException e) {
			return null;
		} 
	}
	
	/**
	 * Method getPaymentTransTypeList
	 * @return
	 * @throws Exception
	 */
	public static void getPaymentTransTypeList(Map<String, Object> _Map) throws Exception {
		_Map.put("TransTypeList", Helper.getKeyList("payment_bus_type", null, null));
	}
	
	/**
	 * Method getReciptTransTypeList
	 * @return
	 * @throws Exception
	 */
	public static void getReciptTransTypeList(Map<String, Object> _Map) throws Exception {
		_Map.put("TransTypeList", Helper.getKeyList("recipt_bus_type", null, null));
	}

	
	public static Integer getAppPropertyInt(String keyCode) {		
		try {
			ResourceBundle _Bundle = ResourceBundle.getBundle("Application"); 			
			return Integer.parseInt(_Bundle.getString(keyCode).trim());			
		} catch (NoSuchMessageException e) {
			return 0;
		} 
	}
	
	
	public static boolean getAppPropertyBoolean(String keyCode) {		
		try {
			ResourceBundle _Bundle = ResourceBundle.getBundle("Application"); 			
			if("1".equals(_Bundle.getString(keyCode).trim())) {
				return Boolean.TRUE;
			}
			return Boolean.FALSE;
		} catch (NoSuchMessageException e) {
			return Boolean.FALSE;
		} 
	}
	
	/**
	 * Method getStaticMessage
	 * @param language
	 * @param keyCode
	 * @return
	 * @throws Exception
	 */
	public static String getStaticMessage(String keyCode) throws Exception {	 
		try {
			
			ResourceBundle _Bundle = ResourceBundle.getBundle("MessageResources"); 			
			return _Bundle.getString(keyCode).trim();
		} catch (NoSuchMessageException e) {
			return "There is no message for the code ["+keyCode+"]";
		} 
	}	
	
	
	
	/**
	 * Method isMidDate
	 * @param fromDate
	 * @param toDate
	 * @param checkingDate
	 * @return
	 */
	public static boolean isMidDate(Date fromDate, Date toDate, Date checkingDate) {
		
	//	System.out.println(fromDate.compareTo(checkingDate) );
	//	System.out.println(checkingDate.compareTo(toDate));
		if(fromDate.compareTo(checkingDate) < 0 && checkingDate.compareTo(toDate) < 0 
				|| (fromDate.compareTo(checkingDate) == 0 || checkingDate.compareTo(toDate) == 0)) {
			return Boolean.TRUE;
		}
		
		return Boolean.FALSE;
	}
	
	/**
	 * Method getRoundedValue
	 * @param amount
	 * @return
	 */
	public static Long getRoundedValue(Double amount) {		
		return Math.round(amount);
	}
	
	/**
	 * Method getRoundDecValue
	 * @param amount
	 * @return
	 * @throws Exception
	 */
	public static String getRoundDecValue(double amount) throws Exception {			
		double totalAmount=amount;	
		DecimalFormat _DecimalFormat = new DecimalFormat("########0.00");
		return _DecimalFormat.format(totalAmount);	
	}
	
	public static String getRoundFloatValue(float amount) throws Exception {			
		double totalAmount=amount;	
		DecimalFormat _DecimalFormat = new DecimalFormat("########0.00");
		return _DecimalFormat.format(totalAmount);	
	}
	
	public static String getDynamicRoundDecVal(double amount,int decFraction) throws Exception {			
		double totalAmount=amount;
		
		if(decFraction < 1 ){
			decFraction=1;
		}
		String dec="";
		for(int i=0;i<decFraction;i++){
			dec=dec+"0";
		}
		
		DecimalFormat _DecimalFormat = new DecimalFormat("########0."+dec);
		return _DecimalFormat.format(totalAmount);	
	}
	
	public static Long getNoOfDaysBetween(Date fromDate, Date toDate) {
		Long noOfDays = null;
		java.lang.Long time1 = fromDate.getTime();
		java.lang.Long time2 = toDate.getTime();
		noOfDays = (time2 - time1) / (1000 * 60 * 60 * 24);
		return noOfDays;
	}
	public static boolean updateEodProcessStatus(Connection _Connection,String eodStatus) throws Exception {
		String fetchfdIntQry = "update application_parameters set eod_in_progress = ?";
		
		PreparedStatement preUpdatApp = _Connection.prepareStatement(fetchfdIntQry);
		preUpdatApp.setString(1, eodStatus);
		preUpdatApp.executeUpdate();
		preUpdatApp.close();
		
		return true;
	}
	
	public static void updateFDIntRoAmt() throws Exception {
		
		String qryFDmpqryUp = " update fd_deposit_monthly_interest set fd_int_amount=fd_int_amount+? where fd_int_id=?";
		PreparedStatement pstFDmpUp = null;
		
		
		String qryFDmpQry = "select (SELECT CEIL(sum(b.fd_int_amount))-sum(b.fd_int_amount) " +
		" FROM fd_deposit_monthly_interest b where b.fd_deposit_id=a.fd_deposit_id group by b.fd_deposit_id) as intROAmt,a.fd_int_id as intId " +
		" from  fd_deposit_monthly_interest a,fd_fixed_deposit h " +
		" where a.fd_deposit_id=h.fd_deposit_id and a.ac_type='F' and h.status='O' and a.fd_int_id =(select min(c.fd_int_id) " +
		" from fd_deposit_monthly_interest c where c.fd_deposit_id=a.fd_deposit_id group by c.fd_deposit_id)";
		
		 Connection _Connection = getSensitiveConnection();
		 
		PreparedStatement pstFDmpQry = _Connection.prepareStatement(qryFDmpQry);
		ResultSet rsFDmpQry = pstFDmpQry.executeQuery();
		
		double totAmt = 0,amt = 0;
		
		while (rsFDmpQry.next()) {
			
			totAmt = totAmt + rsFDmpQry.getDouble("intROAmt");
			System.out.println("amt........"+rsFDmpQry.getDouble("intROAmt")+".....id...."+rsFDmpQry.getLong("intId"));
			pstFDmpUp = _Connection.prepareStatement(qryFDmpqryUp);
			pstFDmpUp.setDouble(1, rsFDmpQry.getDouble("intROAmt"));
			pstFDmpUp.setLong(2, rsFDmpQry.getLong("intId"));
			pstFDmpUp.executeUpdate();
			pstFDmpUp.close();
		}
		rsFDmpQry.close();
		pstFDmpQry.close();
		
		System.out.println("final tootAmt........"+totAmt);
		
		_Connection.commit();
		closeConnection(_Connection);
	}
	
	public static void main(String[] args) throws Exception {
	
		
		Calendar now = Calendar.getInstance();

		Date appDate,nextAppDate,currDate;
		appDate = Helper.getDateParameter("01/06/2014");
		nextAppDate = Helper.getDateParameter("04/04/2014");
		currDate = appDate;
		
		
		String str = "SANJAY",values="";
		Map<String,Integer> _brSbAmtMap = new HashMap<String, Integer>();
		
		int n = str.length();
		int j=1;
		int keyValue=0;
		Boolean iterateFlag = Boolean.TRUE;
		for (int i = 0; i < n; i++) {
			
			
			if(iterateFlag){
				iterateFlag = Boolean.FALSE;
			}else {
				_brSbAmtMap.get(String.valueOf(str.charAt(i)));
				//if(null != ){
					
				//}
			}
			_brSbAmtMap.put(String.valueOf(str.charAt(i)), j);
			
			values = values + str.charAt(i);
		}
		
		//System.out.println("values in the string are------------->"+values);
		
		Set set = new HashSet();
		set.add("Bernadine");
		set.add("Elizabeth");
		set.add("Gene");
		set.add("Elizabeth");
		set.add("Clara");
		System.out.println("Hash SET==>"+set);
		
		Set sortedSet = new TreeSet();
		
		sortedSet.add("SUNDAR");
		sortedSet.add("ARUN");
		sortedSet.add("SUNDAR");
		sortedSet.add("RAMESH");
		sortedSet.add("5");
		sortedSet.add("2");
		sortedSet.add("4");
		
		System.out.println("Tree Set===>"+sortedSet);
		
		sortedSet.addAll(set);
		
		String S1= "2";
		
		System.out.println("Contains=======>"+sortedSet.contains(S1));
		sortedSet.removeAll(set);
		System.out.println("Tree Set=removeAll=>"+sortedSet);
		sortedSet.retainAll(set);
		
		System.out.println("Tree Set=retainAll=>"+sortedSet);
		
		Iterator iterator = sortedSet.iterator();
		while (iterator.hasNext()) {
			//Object element = iterator.next();
			System.out.println("element===1===>"+iterator.next());
			System.out.println("element===2===>"+iterator.next());
			System.out.println("element====3==>"+iterator.next());
			System.out.println("element===4===>"+iterator.next());
			System.out.println("element====5==>"+iterator.next());
			System.out.println("element====6==>"+iterator.next());
			System.out.println("element===7===>"+iterator.next());
			System.out.println("element====8==>"+iterator.next());
			System.out.println("element===9===>"+iterator.next());
			System.out.println("element====10==>"+iterator.next());
		}

		for (Iterator iterator1 = sortedSet.iterator(); iterator1.hasNext();) {
			
			System.out.println("Emmmm===1===>"+iterator1.next());
			System.out.println("Emmmm===2===>"+iterator1.next());
			
		}
		
		System.out.println("Tree Set===>"+sortedSet);
		
		 sortedSet = new TreeSet(set);
		System.out.println(sortedSet);
sortedSet.clear();
		
		System.out.println("Tree Set===>"+sortedSet);
		
		
		
		 Calendar calendar = Calendar.getInstance();
		    int lastDate = calendar.getActualMaximum(Calendar.DATE);

		    calendar.set(Calendar.DATE, lastDate);
		    int lastDay = calendar.get(Calendar.DAY_OF_WEEK);

		    System.out.println("Last Date: " + calendar.getTime());

		    System.out.println("Last Day : " + lastDay);
		
		//appDate = ss;
		Date ss = new Date();
		/*ss.setMonth(11);
		ss.setDate(31);
		ss.setYear(2014);*/
		
		
		
		System.out.println("ss===>"+ss);
		
		
		System.out.println("sss==comp=======:"+appDate.compareTo(ss));
		
		
		
		System.out.println("ss============>"+appDate);
		
		Integer fromDate,toDate;
		
		toDate = nextAppDate.getDate();
		
		System.out.println(""+appDate.getTime());
		System.out.println(""+nextAppDate);

		Date eodFromDate = new Date(appDate.getTime());
		eodFromDate.setDate(eodFromDate.getDate()+1);	
		
		Calendar _cal = Calendar.getInstance();
		_cal.setTime(appDate);
		_cal.add(_cal.MONTH, 1);
	
		
		System.out.println(""+nextAppDate.compareTo(appDate));
		appDate.setDate(appDate.getDate()+1);
		int i=1;
		while (nextAppDate.compareTo(appDate) == 1) {
			System.out.println("sundar===="+appDate+"====i======>"+i);
			appDate.setDate(appDate.getDate()+1);
			i++;
		}
		
		
		
		 /*for(fromDate=appDate.getDate()+1; fromDate < toDate; fromDate++){
			 
			 currDate = addOneDayUtilDate(currDate);
			 
			 System.out.println("currDate===>"+currDate);
			 
		 }*/
		
		 
		
		 
		
		/*Map<String,String> _brSbAmtMap = new HashMap<String, String>();
		
		_brSbAmtMap.put("1_1", "123");
		_brSbAmtMap.put("1_2", "124");
		_brSbAmtMap.put("1_3", "125");
		_brSbAmtMap.put("1_4", "126");
		_brSbAmtMap.put("1_5", "127");
		
		Set<Map.Entry<String,String>> mapEnt = _brSbAmtMap.entrySet();
		
		for (Map.Entry<String,String> string : mapEnt) {
			
			System.out.println("key...."+string.getKey()+"...val......."+string.getValue());
		}*/
				
		/*float intPer;
		double depositAmt,intCumulatAmt;
		int monthIntDays,totDays;
		boolean firstMonthFlag = true;
		Date effectiveDate,appDate = Helper.getDateParameter("01/12/2013");
		Calendar cal = Calendar.getInstance();
		
		intPer=10;
		totDays=0;
		depositAmt=213679;
		intCumulatAmt=0;
		effectiveDate = Helper.getDateParameter("30/10/2013");
		cal.setTime(effectiveDate);
		
		firstMonthFlag = true; 
		
		while(new java.sql.Date(cal.getTimeInMillis()).compareTo(appDate) < 0) {
		
			if(firstMonthFlag) {
				monthIntDays = (cal.getActualMaximum(Calendar.DAY_OF_MONTH) - cal.get(Calendar.DAY_OF_MONTH)) + 1;
				
				firstMonthFlag = false;
			} else {
				monthIntDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH) ;
			}
			totDays= totDays + monthIntDays;
			
			intCumulatAmt = intCumulatAmt + ((intCumulatAmt+depositAmt)*intPer/100/365*monthIntDays);
			
			cal.add(Calendar.MONTH, 1);
			cal.set(Calendar.DATE,cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		}
		
		
		System.out.println("final..........amt........"+intCumulatAmt);
		System.out.println("dtate..........amt........"+new Date(cal.getTimeInMillis())+"..totdays...."+totDays);
		
		System.out.println("cal days........"+getNoOfDaysBetween(effectiveDate, appDate));*/
		
		/*Date finLastDate=Helper.getDateParameter("13/12/2013");
		Date effDate=Helper.getDateParameter("13/1/2011");
	//	getMonthYrIdFrDt(null,effDate);
		Date finLastDate2=Helper.getDateParameter("01/04/2013");
		Date effDate2=Helper.getDateParameter("13/12/2013");
		
		Long days=Helper.getNoOfDaysBetween(effDate,finLastDate);
		Long days2=Helper.getNoOfDaysBetween(effDate2,finLastDate2);
		System.out.println("days..............."+days);
		System.out.println("days2..............."+days2);
		int val = Character.getNumericValue('Z');
		
		val = 92;
		*/
				
	}
/*public static boolean isdif(Date fromDate, Date toDate, Date effectDate) {
		
	if(fromDate.compareTo(effectDate) < 0  ||
			fromDate.compareTo(effectDate) < 1 
				&& toDate.compareTo(effectDate) == -1 
				&& toDate.compareTo(effectDate) == 0  ) {
		System.out.println("compare dare.........");
		
			if(fromMonth <= duration && toMonth >= duration) {
				System.out.println("compare month.........");
				if(fromAmount <= depAmt &&toAmount >=depAmt) {
					System.out.println("compare dare.........");
				//	return _FDInterestRate.getInterestRate();
				}
			}
		return Boolean.TRUE;
	}
	
	return Boolean.FALSE;
}*/
	

	
	
	/*public static Long getNoOfMonthsBetween(Date fromDate, Date toDate) {
		Long noOfMonths = null;
		java.lang.Long time1 = fromDate.getTime();
		java.lang.Long time2 = toDate.getTime();
		noOfMonths = ((time2 - time1) / (1000 * 60 * 60 * 24))/30;
		return noOfMonths;
	}*/
	
	
/*	public static Long getNoOfYearBetween(Date fromDate, Date toDate) {

		java.lang.Long time1 = fromDate.getTime();
		java.lang.Long time2 = toDate.getTime();
		long noOfDays = ((time2 - time1) / (1000 * 60 * 60 * 24))/365;
		
		
		return noOfDays;
	}*/
	
	
	/*public String[] getFDInterestSlab(Date effectDate,String classification,
			int duration,double depAmt) throws Exception {
		String[] fdIntRate = 10.0;
		
		Double intRate=0.0;
		
		if(fdIntRate != null){
			
			if("S".equals(classification)) {
				fdIntRate[2] =String.valueOf(Double.valueOf(fdIntRate[2]) + 0.5);
			}
			
			if("E".equals(classification)) {
				
				fdIntRate[2] =String.valueOf(Double.valueOf(fdIntRate[2]) + 1.0);
			}
		}
		return fdIntRate;		
	}*/
	
	
	public static boolean isMidDateAndDur(Date fromDate, Date toDate, Date checkingDate,
			int oldFromMonth,int newFromMoth,int oldToMonth,int newToMoth) {
		
		_log.info(oldFromMonth +"...."+newFromMoth+"...."+oldToMonth+"..."+newToMoth);
		
		if(oldFromMonth == newFromMoth && oldToMonth == newToMoth && 
				(checkingDate.compareTo(toDate) < 1 || checkingDate.compareTo(fromDate) < 1)) {
			return Boolean.TRUE;
		} 
		
		
		/*if(fromDate.compareTo(checkingDate) == 0) {
			return Boolean.TRUE;
		}*/
		
		/*if(checkingDate.compareTo(toDate) < 1) {
			return Boolean.TRUE;
		}*/
		
		/*if(toDate.compareTo(checkingDate) < 0) {
			return Boolean.TRUE;
		}
		

		_log.info(fromDate +"...."+checkingDate+"...."+toDate+"...");
		
		
		_log.info(fromDate.compareTo(checkingDate) +"...."+ checkingDate.compareTo(toDate)  
				+"...."+ fromDate.compareTo(checkingDate) +"...."+ checkingDate.compareTo(toDate));
				
		if( (fromDate.compareTo(checkingDate) < 0 && checkingDate.compareTo(toDate) < 0)
				|| fromDate.compareTo(checkingDate) == 0 || checkingDate.compareTo(toDate) == 0) {
			return Boolean.TRUE;
		}*/
			
			return Boolean.FALSE;
		}
	
	/*public static boolean isMidDateAndDurCD(Date fromDate, Date toDate, Date checkingDate,
			int oldMonth,int newMonth) {
		
		_log.info(oldMonth +"...."+newMonth);
		
		if(oldMonth == newMonth && 
				(checkingDate.compareTo(toDate) < 1 || checkingDate.compareTo(fromDate) < 1)) {
			return Boolean.TRUE;
		} 
			
			return Boolean.FALSE;
		}*/
	
	public static boolean isMidDateAndDurCD(Date fromDate, Date toDate, Date checkingFromDate, Date checkingtoDate,
			int oldFromMonth,int newFromMoth){
		
		Boolean isMiddleDate = Boolean.FALSE,isReveDateChecking= Boolean.FALSE;
		
		if(oldFromMonth == newFromMoth){
			isMiddleDate =isMidDate(fromDate, toDate, checkingFromDate);
			isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, fromDate);
		if(!isMiddleDate){
			isMiddleDate =isMidDate(fromDate, toDate, checkingtoDate);
		}	
		if(!isReveDateChecking){			
			isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, toDate);
		}
		if(isMiddleDate || isReveDateChecking){
			return Boolean.TRUE;
			}
		}
		return Boolean.FALSE;
	}
	

	
	public static boolean isMidDateAndDurJwlNew(Date fromDate, Date toDate, Date checkingFromDate, Date checkingtoDate) {
		
		Boolean isMiddleDate = Boolean.FALSE,isReveDateChecking= Boolean.FALSE,isFrmMnth=Boolean.FALSE;
		
		isMiddleDate =isMidDate(fromDate, toDate, checkingFromDate);
		isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, fromDate);
		if(!isMiddleDate){
			isMiddleDate =isMidDate(fromDate, toDate, checkingtoDate);
		}	
		if(!isReveDateChecking){			
			isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, toDate);
		}
		
		if(isMiddleDate || isReveDateChecking){
			
				return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}

	public static Boolean isMidAmount(long oldMinAmt,long oldMaxAmt,long newMinAmt,long newMaxAmt){
		
		if(oldMinAmt != oldMaxAmt){
		
			
			if(((oldMinAmt <=newMinAmt) && (oldMaxAmt >=newMinAmt)) 
					|| ((oldMaxAmt >=newMaxAmt) && (oldMaxAmt <=newMaxAmt))){
				return Boolean.TRUE;
			}
		}else if(oldMinAmt == oldMaxAmt){
			if((oldMinAmt == newMinAmt) || (oldMaxAmt == newMinAmt)
					||(oldMinAmt == newMaxAmt) || (oldMaxAmt == newMaxAmt)){
				
				return Boolean.TRUE;
			}
			
		}
		return Boolean.FALSE;
	}

	public static Boolean isMidAmountRev(long oldMinAmt,long oldMaxAmt,long newMinAmt,long newMaxAmt){
		
		if(oldMinAmt != oldMaxAmt){
			
			
			if(((oldMinAmt <=newMinAmt) && (oldMaxAmt >=newMinAmt)) 
					|| ((oldMaxAmt >=newMaxAmt) && (oldMaxAmt <=newMaxAmt))){
				return Boolean.TRUE;
			}
		}else if(oldMinAmt == oldMaxAmt){
			if((oldMinAmt == newMinAmt) || (oldMaxAmt == newMinAmt)
					||(oldMinAmt == newMaxAmt) || (oldMaxAmt == newMaxAmt)){
				
				return Boolean.TRUE;
			}
			
		}
		return Boolean.FALSE;
	}
	
	public static boolean emiSchemeDateCheck(Date fromDate, Date toDate, Date checkingFromDate, Date checkingtoDate,
		int noOfYrs , int checkingNoOfYrs) {
		
		Boolean isMiddleDate = Boolean.FALSE,isReveDateChecking= Boolean.FALSE;
		
		isMiddleDate =isMidDate(fromDate, toDate, checkingFromDate);
		
		isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, fromDate);
		
		if(!isMiddleDate){
			isMiddleDate =isMidDate(fromDate, toDate, checkingtoDate);
		}	
		if(!isReveDateChecking){			
			isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, toDate);
		}		
		if(isMiddleDate || isReveDateChecking){
			 	
			 if(noOfYrs == checkingNoOfYrs){
				 return Boolean.TRUE;	
			 }
					
		}		
		return Boolean.FALSE;
	}
	
public static Boolean isMidMonth(int fromMonth,int toMonth,int checkingFromMonth,int checkingToMonth){
		
		
		if(fromMonth != toMonth){
			if(((fromMonth <=checkingFromMonth) && (toMonth >=checkingFromMonth)) 
					|| ((toMonth >=checkingToMonth) && (toMonth <=checkingToMonth))){
				
				return Boolean.TRUE;
			}
		}else if(fromMonth == toMonth){
			
			if((fromMonth == checkingFromMonth) || (toMonth == checkingFromMonth)
					||(fromMonth == checkingToMonth) || (toMonth == checkingToMonth)){
				
				return Boolean.TRUE;
			}
			
		}
		return Boolean.FALSE;
	}
	
	public static boolean isMidDateAndDur1(Date fromDate, Date toDate, Date checkingFromDate, Date checkingtoDate,
			int oldFromMonth,int newFromMoth,int oldToMonth,int newToMoth,long fromAmt,long toAmt,long checkingFromAmt,long checkingToAmt) {
		
		Boolean isMiddleDate = Boolean.FALSE,isReveDateChecking= Boolean.FALSE,isFrmMnth=Boolean.FALSE,isMidAmtFlag=Boolean.FALSE;
		
		isMiddleDate =isMidDate(fromDate, toDate, checkingFromDate);
		
		isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, fromDate);
		
		if(!isMiddleDate){
			isMiddleDate =isMidDate(fromDate, toDate, checkingtoDate);
		}	
		if(!isReveDateChecking){			
			isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, toDate);
		}		
		if(isMiddleDate || isReveDateChecking){
			 isFrmMnth =isMidMonth(newFromMoth, newToMoth, oldFromMonth,oldToMonth);
			 if(!isFrmMnth){				 
				 isFrmMnth=isMidMonth(oldFromMonth, oldToMonth, newFromMoth,newToMoth);
			 }
			 if(isFrmMnth){				 
				 isMidAmtFlag =isMidAmount(fromAmt, toAmt, checkingFromAmt, checkingToAmt);
				 if(!isMidAmtFlag){
					 isMidAmtFlag =isMidAmountRev(checkingFromAmt, checkingToAmt, fromAmt, toAmt);
				 }		
				 if(isMidAmtFlag){
					 return Boolean.TRUE;	
				 }
			}			
		}		
		return Boolean.FALSE;
	}
	
	/*public static void main(String[] args) throws Exception {
    	
    	Date appDate =Helper.getDateParameter("10/08/2013");
    	Date matDate =Helper.getDateParameter("11/08/2013");
		   
		Calendar _cal=Calendar.getInstance();
		Integer year=null;
		_cal.setTime(appDate);
		year=_cal.get(Calendar.YEAR);
		_cal.add(_cal.MONTH, -1);
		System.out.println("result=======>"+appDate.compareTo(matDate));
		Date monthStartDate = new Date(_cal.getTimeInMillis());
		
		System.out.println("monthStartDate------->"+monthStartDate);
		   
		}*/
	
	public static java.sql.Date getMonthDeductDate(Date transDate) throws Exception {
		
		Calendar toCal = Calendar.getInstance();
		
		toCal.setTime(transDate); 
		toCal.get(Calendar.MONTH);
		
		if(toCal.get(Calendar.MONTH) > Application.EMP_FEST_ADV_DED_FROM_MONTH){
			toCal.add(Calendar.YEAR, 1);
		}
		toCal.set(Calendar.MONTH,Application.EMP_FEST_ADV_DED_FROM_MONTH);
		toCal.set(Calendar.DATE, 1);
		
		java.sql.Date newDeductDate = new java.sql.Date(toCal.getTimeInMillis());
		
		 return newDeductDate;
	}
		
	
	public static boolean isMidDateAndDurFlexi(Date fromDate, Date toDate, Date checkingFromDate, Date checkingtoDate,
			int oldFromMonth,int newFromMoth,int oldToMonth,int newToMoth) {
		
		Boolean isMiddleDate = Boolean.FALSE,isReveDateChecking= Boolean.FALSE,isFrmMnth=Boolean.FALSE;
		
		isMiddleDate =isMidDate(fromDate, toDate, checkingFromDate);
		
		isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, fromDate);
		
		if(!isMiddleDate){
			isMiddleDate =isMidDate(fromDate, toDate, checkingtoDate);
		}	
		if(!isReveDateChecking){			
			isReveDateChecking  =isMidDate(checkingFromDate, checkingtoDate, toDate);
		}
		if(isMiddleDate || isReveDateChecking){
			 isFrmMnth =isMidMonth(newFromMoth, newToMoth, oldFromMonth,oldToMonth);
				 if(!isFrmMnth){				 
					 isFrmMnth=isMidMonth(oldFromMonth, oldToMonth, newFromMoth,newToMoth);
				 }
				 if(isFrmMnth){		
				 
					 return Boolean.TRUE;	 
			}			
		}
		return Boolean.FALSE;
	}
	
	/**
	 * Method getUserDtls
	 * @param _Connection
	 * @param branchId
	 * @return
	 * @throws Exception
	 */
	public static String[] getUserDtls(Connection _Connection,Long userId) throws Exception {
		
		PreparedStatement pstUser = null;
		ResultSet rsUser = null;
		String userName[] = new String[6];
		try {
			String qryUser = "SELECT user_name,short_name from app_user_master where user_id=?"; 
			pstUser = _Connection.prepareStatement(qryUser); 
			pstUser.setLong (1,userId);
			rsUser = pstUser.executeQuery();
	  		
			if(rsUser.next()){
				userName[0] =  (String) rsUser.getString("user_name");
				userName[1] =  (String) rsUser.getString("short_name");
			} 
			pstUser.close();
			rsUser.close();
			
		} catch (Exception e) {
			if(pstUser != null) {
				pstUser.close();
			}
			if(rsUser != null) {
				rsUser.close();
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		
		return userName;
	}
	

	
	
	
	
	
	/*
	public static void main(String[] args) throws Exception{
		
		Helper.getReportConnection();
		System.out.println("branch name..."+new Helper().getBranchName(Helper.getReportConnection(), 1l));
		
		System.out.println("app key desc..."+new Helper().getAppKeyName(Helper.getReportConnection(),"status","C"));
		
		double val = 11.5;
		System.out.println("value.........."+Math.round(val));
		
		SimpleDateFormat _DateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date fromDate = Helper.getDateParameter("12/05/2013");		
		Date toDate = Helper.getDateParameter("15/05/2013");		
		Date checkingDate = Helper.getDateParameter("12/05/2013");
		
		Integer fromMonth=14;
		Integer toMonth = 18;
		Integer OldFromMonths =14;
		Integer OldToMonths = 14;
		
		
		System.out.println("Days"+DateUtil.getNoOfDaysBetween(fromDate, toDate));
		
		System.out.println("##########################");
		Date fromDate1 = _DateFormat.parse("10-12-2014");		
		Date toDate1 = _DateFormat.parse("10-04-2013");		
		Date checkingDate1 = _DateFormat.parse("01-01-2012");		
		System.out.println(isMidDate(fromDate1, toDate1,checkingDate1));
		
		
		
		System.out.println("##########################");
		Date fromDate2 = _DateFormat.parse("01-04-2013");		
		Date toDate2 = _DateFormat.parse("30-04-2013");		
				
		//System.out.println(isMidDate(fromDate2, toDate2, checkingDate2));
		
		System.out.println("##########################");
		Date fromDate3 = _DateFormat.parse("01-04-2013");		
		Date toDate3 = _DateFormat.parse("30-07-2013");		
		Date checkingFromDate3 = _DateFormat.parse("01-05-2013");	
		Date checkingToDate2 = _DateFormat.parse("31-05-2013");
		System.out.println(isMidDate(fromDate3, toDate3, checkingFromDate3));
		
		
		Date sunDate1 = _DateFormat.parse("09-05-2013");
		Date sunDate2 = _DateFormat.parse("07-05-2013");
		System.out.println("ssssssssssssss================"+sunDate1.compareTo(sunDate2));
		
		Date test1from = _DateFormat.parse("01-07-2013");		
		Date test1to = _DateFormat.parse("30-07-2013");		
		Date test1Checkfrom = _DateFormat.parse("01-05-2013");	
		Date test1Checkto = _DateFormat.parse("31-05-2013");
		if(test1Checkfrom.compareTo(test1from) == 1 && test1Checkto.compareTo(test1to) == -1){
			System.out.println("test1");
		}else if(test1Checkfrom.compareTo(test1from) < 1 || test1Checkfrom.compareTo(test1to) < 1){
			System.out.println("test2");
		}
		
		Date test2from = _DateFormat.parse("01-04-2013");		
		Date test2to = _DateFormat.parse("30-04-2013");		
		Date test2Checkfrom = _DateFormat.parse("01-05-2013");	
		Date test2Checkto = _DateFormat.parse("31-05-2013");
		if((test2Checkfrom.compareTo(test2from) !=0 && test2Checkto.compareTo(test2from) != 0 && 
				test2Checkto.compareTo(test2to) !=0 && test2Checkto.compareTo(test2to) != 0) &&
				test2Checkfrom.compareTo(test2from) <= 1 ){
			System.out.println("test1");
		}
		
		
		
		if((checkingFromDate3.compareTo(fromDate3) != 0 && checkingFromDate3.compareTo(toDate3) != 0) 
				&& checkingToDate2.compareTo(fromDate3) == 1){
			System.out.println("sundar1st true");
			if(checkingToDate2.compareTo(fromDate3) <= 1 || checkingToDate2.compareTo(toDate3) < 1){
				System.out.println("date============sundfromDate3========="+fromDate3.compareTo(toDate3));	
			}
		}
		if(checkingDate2.compareTo(fromDate3) < 1 || fromDate2.compareTo(fromDate3) > 1){
			System.out.println("date============sundfromDate2========"+fromDate3.compareTo(toDate3));	
		}
		if(fromDate3.compareTo(toDate3) < 1){
		System.out.println("checking sunar================"+fromDate3.compareTo(toDate3));
		}
		
		
		Calendar currenttime = Calendar.getInstance();
	    Date sqldate = new Date((currenttime.get(Calendar.MONTH)));
	    System.out.println("sql date"+sqldate);
		int sun=currenttime.get(Calendar.YEAR);
		System.out.println("year"+sun);
	    int days = currenttime.getActualMaximum(Calendar.DAY_OF_MONTH);
	    System.out.println("sql days"+days);
	    Date date= new Date();
	    date.setDate(days);
	    System.out.println("sql date"+date);
	    
	    SimpleDateFormat _DateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date effDate = _DateFormat.parse("01-04-2013");
		Date sDate = _DateFormat.parse("01-04-2013");
		Date matdate = _DateFormat.parse("01-05-2013");
		Date currDate = _DateFormat.parse("31-03-2013");
		
		java.util.Calendar effCal = java.util.Calendar.getInstance();
		effCal.setTime(sDate);
		effCal.add(java.util.Calendar.MONTH, 1);
		
		System.out.println("value"+effDate.compareTo(currDate));
	    if (effDate.compareTo(sDate) > -1 && effDate.compareTo(currDate) < 1) {
				//int interestDay = _FdEntry.getEffetiveDate().getDate() - today;
				System.out.println("interestDay2");
		
			}else if(matdate.compareTo(currDate) == -1 ){ 
 				//interestDay = _FdEntry.getMaturityDate().getDate();
 				System.out.println("interestDay for matured");
 			}
	    
		
	}*/
	
	public static Integer[] getMonthDtls(Date date) throws Exception {
		Integer monthDtls[] = new Integer[2];
				
		Calendar _cal=Calendar.getInstance();
		_cal.setTime(date);
		
		monthDtls[0] = date.getMonth();
		monthDtls[1] =  _cal.get(Calendar.YEAR);
		
		//monthDtls[0] = Application.APP_CUR_MONTH;
		//monthDtls[1] = Application.APP_CUR_YEAR;
		
		return monthDtls;
	}
	
	/*public static Long[] getMonthYearDtls(Long month,Long year) throws Exception {
		Long monthDtls[] = new Long[2];
		
		monthDtls[0] = Application.APP_CUR_MONTH_YEAR_ID;
		monthDtls[1] = Application.APP_CUR_MONTH_DAYS;
		
		return monthDtls;
	}*/
	
	/*public static AppDateDetails getAppDateDetails(Connection _Connection) throws Exception {
		
		AppDateDetails _AppDateDetails = new AppDateDetails();
		
		Integer[] monthDtls = getMonthDtls(Helper.getApplicationDate());
		Long[] monthYearDtls = getMonthYearIdDb(_Connection, monthDtls[0], monthDtls[1]);
		
		_AppDateDetails.setMonth(monthDtls[0]);
		_AppDateDetails.setYear(monthDtls[1]);
		_AppDateDetails.setMonthYearId(monthYearDtls[0]);
		_AppDateDetails.setMonthDays(monthYearDtls[1]);
	
		return _AppDateDetails;
	}*/
		
	public static Long[] getMonthYearIdDb(Connection _Connection, Integer monthId, Integer YearId) throws Exception {
		
		PreparedStatement pStFdIntServ = null;
	 	ResultSet rstFdIntServ = null;
	 	Long monthDtl[] = new Long[4];
	 	try {
			StringBuilder hqlQueryStReport = new StringBuilder(" select month_year_id,month_days from month_year " +
			" where cal_month_id=? and year =? ");
			
			pStFdIntServ =  _Connection.prepareStatement(hqlQueryStReport.toString());
			pStFdIntServ.setInt(1, monthId);
			pStFdIntServ.setInt(2, YearId);
			rstFdIntServ = pStFdIntServ.executeQuery();			
			
			while(rstFdIntServ.next()) {
				monthDtl[0] = rstFdIntServ.getLong("month_year_id");
				monthDtl[1] = rstFdIntServ.getLong("month_days");
			}
			rstFdIntServ.close();
			pStFdIntServ.close();
			
	 	} catch (Exception e) {
			if(null != rstFdIntServ) {
				rstFdIntServ.close();
			}
			if(null != pStFdIntServ) {
				pStFdIntServ.close();
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		return monthDtl;
	}
	
	
	public static String[] getMonthYearName(Connection _Connection, Long monthId) throws Exception {
		
		PreparedStatement monthNamePst = null;
	 	ResultSet monthNameRs = null;
	 	String monthYear[] = new String[4];
	 	try {
			StringBuilder fetchMonName = new StringBuilder(" select month_name,year from month_year " +
				" where month_year_id=? ");
			
			monthNamePst =  _Connection.prepareStatement(fetchMonName.toString());
			monthNamePst.setLong(1, monthId);
			monthNameRs = monthNamePst.executeQuery();
			
			_log.info("query========="+monthNamePst);
			while(monthNameRs.next()) {
				monthYear[1] = monthNameRs.getString("month_name");
				monthYear[2] = monthNameRs.getString("year");
			}
			monthNameRs.close();
			monthNamePst.close();
			
	 	} catch (Exception e) {
			if(null != monthNameRs) {
				monthNameRs.close();
			}
			if(null != monthNamePst) {
				monthNamePst.close();
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		return monthYear;
	}
	
	
	/*public static Long[] getMonYearId(Connection _Connection, Integer monthId, Integer YearId) throws Exception {
		
		PreparedStatement pStFdIntServ = null;
	 	ResultSet rstFdIntServ = null;
	 	
		StringBuilder hqlQueryStReport = new StringBuilder(" select month_year_id,month_days from month_year " +
		" where cal_month_id=? and year =? ");
		
		pStFdIntServ =  _Connection.prepareStatement(hqlQueryStReport.toString());
		
		
		
		pStFdIntServ.setInt(1, monthId);
		pStFdIntServ.setInt(2, YearId);
		rstFdIntServ = pStFdIntServ.executeQuery();
		System.out.println("querty===================="+pStFdIntServ);;
		Long monthDtl[]=new Long[4];
		while(rstFdIntServ.next()) {
			Long monthYearId=rstFdIntServ.getLong("month_year_id");
			Long monthDays=rstFdIntServ.getLong("month_days");
			monthDtl[0]=monthYearId;
			monthDtl[1]=monthDays;
		}
		return monthDtl;
	}*/
	
	public static Integer getMonthId(java.sql.Date transDate,Connection _Connection) throws Exception {
		
		StringBuilder mthYrID = new StringBuilder();
		PreparedStatement mthYrIDPreSt = null;
		ResultSet mthYrIDRs = null;
		Integer monYrID = 0;
		try {
		
			mthYrID.append(" SELECT getMonthId(?) ");
			mthYrIDPreSt = _Connection.prepareStatement(mthYrID.toString());
			mthYrIDPreSt.setDate(1, transDate);
			mthYrIDRs = mthYrIDPreSt.executeQuery();
			
			if(mthYrIDRs.first()) {
				monYrID = mthYrIDRs.getInt(1);
			}
			mthYrIDPreSt.close();
			mthYrIDRs.close();
		} catch (Exception e) {
			if(null != mthYrIDPreSt) {
				mthYrIDPreSt.close();
			}
			if(null != mthYrIDRs) {
				mthYrIDRs.close();
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		return monYrID;
	}
	
	public static Integer getFinYrId(Connection _Connection, Integer monthId, Integer YearId) throws Exception {
		
		PreparedStatement finYrPreSt = null;
	 	ResultSet finYrRs = null;
	 	
		StringBuilder hqlQueryStReport = new StringBuilder(" select financial_id from month_year " +
		" where cal_month_id=? and year =? ");
		
		finYrPreSt =  _Connection.prepareStatement(hqlQueryStReport.toString());
		finYrPreSt.setInt(1, monthId);
		finYrPreSt.setInt(2, YearId);
		finYrRs = finYrPreSt.executeQuery();
	//	System.out.println("query===================="+finYrRs);
		
		Integer finYrID = 0;
		while(finYrRs.next()) {
			 finYrID=finYrRs.getInt("financial_id");
		}
		finYrPreSt.close();
		finYrRs.close();
		return finYrID;
	}
		
	public static java.sql.Date getLastMonthLastDt() throws Exception {
		
		Calendar cal = Calendar.getInstance();
		cal.setTime(Helper.getApplicationDate());
		cal.add(Calendar.MONTH, -1);
		cal.set(Calendar.DATE,cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		java.sql.Date lastMonthmaxDate = new java.sql.Date(cal.getTimeInMillis());
		
		return lastMonthmaxDate;
	}
		 
	/**
	 * Method timeDiffInHrMinsInt
	 * @param lesserTime
	 * @param greaterTime
	 * @return
	 * @throws Exception
	 */
	public static Integer timeDiffInHrMinsInt(String lesserTime,String greaterTime) throws Exception {
	
		String[] timeAr=lesserTime.split(":");		
		int lrTimeHrs=Integer.parseInt(timeAr[0]);
		int lrTimeMins=Integer.parseInt(timeAr[1]);		
		timeAr=greaterTime.split(":");
		int grTimeHrs=Integer.parseInt(timeAr[0]);
		int grTimeMins=Integer.parseInt(timeAr[1]);		
		
		if(lrTimeHrs < grTimeHrs) {	
			return 1;
		} else if(lrTimeHrs > grTimeHrs) {			
			return -1;
		} else {			
			if(lrTimeMins < grTimeMins) {			
				return 1;
			} else if(lrTimeMins > grTimeMins) {				
				return -1;
			} else {				
				return 0;
			}
		}
	}
	
	
	public static Double getRoundedAmount(double amount){
		
		double midValue = 20 * amount;
		double out = Math.round(midValue);
		out = out/20.0;
		return out;
	}
	
	/**
	 * Method getRoundedAmountValue
	 * @param decimal
	 * @param amount
	 * @return
	 * @throws Exception
	 */
	public static String getRoundedAmountValue(int decimal,double amount) throws Exception {	

		double totalAmount=amount;
		StringBuilder decimalSize=new StringBuilder("");
		
		for(int i=0;i<decimal;i++){
			decimalSize.append(0);
		}
	
		DecimalFormat _DecimalFormat = new DecimalFormat("########0."+decimalSize);

		return _DecimalFormat.format(totalAmount);
	
	}
	
/*public static Boolean isMidAmount(long fromAmount, long toAmount, long checkFromAmt,long checkToAmt){
		
		if(fromAmount != checkFromAmt && toAmount != checkToAmt){
			
			if((fromAmount <= checkFromAmt && toAmount <= checkToAmt && toAmount > checkToAmt)){
				System.out.println("condition true");
			}
		}else{
			System.out.println("condition true");
		}
		System.out.println("condition false");
		
		return Boolean.FALSE;
	}*/

    /*public static void main(String[] args) throws Exception {
    	
    	Calendar _cal=Calendar.getInstance();
    	//Date monthStartDate = null,monthEndDate = null;
    	Date monthStartDate = new Date();
    	System.out.println("app date================="+Helper.getApplicationDate());
    	monthStartDate.setDate(2013-05-30);
		monthStartDate.setDate(01);
		Date monthEndDate = new Date();
		monthEndDate.setDate(2013-01-20);
		System.out.println("monthEndDate================="+monthEndDate);
		monthEndDate.setDate(_cal.getActualMaximum(Calendar.DAY_OF_MONTH));
    	
    	
		System.out.println("monthStartDate================="+monthStartDate);
		
		System.out.println("monthEndDate================="+monthEndDate);
   
   long fromAmt=0,toAmt=0,chkFromAmt=0,chkToAmt=0; 	
   
   chkFromAmt = 100;
   chkToAmt = 500;
   fromAmt = 10;
   toAmt = 200;
   isMidAmount(fromAmt, toAmt, chkFromAmt, chkToAmt);
   SimpleDateFormat _DateFormat = new SimpleDateFormat("dd-MM-yyyy");
	Date loanDate = Helper.getDateParameter("16/05/2013");		
	Date firstdate = Helper.getDateParameter("01/05/2013");
	Date lastDate = Helper.getDateParameter("31/05/2013");
	
	 if (loanDate.compareTo(firstdate) > -1 && 
				(loanDate.compareTo(lastDate) < 1)) { //Loan date greater or equal first date of current month
		System.out.println("sundar");	
		 //fdLoanIntDays = (monthLastDay - rstFdLoan.getDate("loan_date").getDate()) + 1;
			
		}
    	
    }
    */
	


	public static Object getRDType(Map<String, Object> map) {
		List<LabelValue> rdTypeList = new ArrayList<LabelValue>();
		rdTypeList.add(new LabelValue("General","G"));
		rdTypeList.add(new LabelValue("Employee","E"));
		
		return rdTypeList;
	}
		
	/** 
	 * Method getAcctTransTypeName
	 * @param accTypeId
	 * @return
	 * @throws Exception
	 */
	public static String getAcctTransTypeName(Integer accTypeId) throws Exception { 
		
		String accTypeName = "";
		
		switch (accTypeId) {
		case 0:
			accTypeName = "SD TRANSACTION";
			break;
		case 2:
			accTypeName = "FD INTEREST";
			break;
		case 3:
			accTypeName = "FD SETTLEMENT";
			break;
		case 4:
			accTypeName = "FD CLOSURE";
			break;
		case 5:
			accTypeName = "FD LOAN";
			break;
		case 6:
			accTypeName = "FD LOAN PAYMENT";
			break;
		case 13:
			accTypeName = "CD SETTLEMENT";
			break;
		case 14:
			accTypeName = "CD CLOSURE";
			break;
		case 15:
			accTypeName = "CD LOAN";
			break;
		case 16:
			accTypeName = "CD LOAN PAYMENT";
			break;
		case 23:
			accTypeName = "FLEXI SETTLEMENT";
			break;
		case 32:
			accTypeName = "RD TRANSACTION";
			break;
		case 33:
			accTypeName = "RD SETTLEMENT";
			break;
		case 34:
			accTypeName = "RD CLOSURE";
			break;
		case 35:
			accTypeName = "RD LOAN";
			break;
		case 36:
			accTypeName = "RD LOAN PAYMENT";
			break;
		case 42:
			accTypeName = "SD TRANSACTION";
			break;
		case 43:
			accTypeName = "SD SETTLEMENT";
			break;
		case 51:
			accTypeName = "JEWEL LOAN OPENING";
			break;
		case 52:
			accTypeName = "JEWEL LOAN TRANSACTION";
			break;
		case 61:
			accTypeName = "EMI LOAN OPENING";
			break;
		case 62:
			accTypeName = "EMI TRANSACTION";
			break;
		case 72:
			accTypeName = "LOCKER CLAIM";
			break;
		case 73:
			accTypeName = "LOCKER CLOSING";
			break;
		case 121:
			accTypeName = "PERSONAL LOAN OPENING";
			break;
		case 122:
			accTypeName = "PERSONAL LOAN TRANSACTION";
			break;
		case 123:
			accTypeName = "HOUSING LOAN OPENING";
			break;
		case 124:
			accTypeName = "HOUSING LOAN TRANSACTION";
			break;
		case 125:
			accTypeName = "EDUCATION LOAN OPENING";
			break;
		case 126:
			accTypeName = "EDUCATION LOAN TRANSACTION";
			break;
		case 127:
			accTypeName = "VEHICLE LOAN OPENING";
			break;
		case 128:
			accTypeName = "VEHICLE LOAN TRANSACTION";
			break;
		case 129:
			accTypeName = "MARRIAGE LOAN OPENING";
			break;
		case 130:
			accTypeName = "MARRIAGE LOAN TRANSACTION";
			break;
		case 131:
			accTypeName = "FURTHER LOAN OPENING";
			break;
		case 132:
			accTypeName = "FURTHER LOAN TRANSACTION";
			break;
		case 134:
			accTypeName = "SOCIETY LOAN TRANSACTION";
			break;
		case 135:
			accTypeName = "WELFARE LOAN OPENING";
			break;
		case 136:
			accTypeName = "WELFARE LOAN TRANSACTION";
			break;
		case 138:
			accTypeName = "FESTIVEL ADVANCE TRANSACTION";
			break;
		}
		
		return accTypeName;
	}
	
	
	/** get Adjustment Narration Dtls
	 * getAcctNarration
	 * @param AdjustList
	 * @return 
	 * @throws Exception
	 */
	
	public static DecimalFormat getDecimalFormat(int decimal) throws Exception { 
		
		StringBuilder decimalSize=new StringBuilder("");
		for(int i=0;i<decimal;i++){
			if(i == 0) {
				decimalSize.append(.0);
			} else {
				decimalSize.append(0);
			}			
		}
		
		return new DecimalFormat("########"+decimalSize);		 
	}
	
	/** 
	 * Method getAccountGroupFirstElement
	 * @param language
	 * @param keyList
	 * @param chooseName
	 * @return
	 * @throws Exception
	 */
	public static List<AccountGroupEntry> getAccountGroupFirstElement(
			List<AccountGroupEntry> keyList, String chooseName) throws Exception {

		if (null != chooseName) {
			if (chooseName.equalsIgnoreCase("C")) {
				keyList.add(0, new AccountGroupEntry(getDynamicMessage("Common.Choose", 
						null), ""));
			} else if (chooseName.equalsIgnoreCase("A")) {
				keyList.add(0, new AccountGroupEntry(getDynamicMessage("Common.all", 
						null), ""));
			}  else if (chooseName.equalsIgnoreCase("N")) {
				keyList.add(0, new AccountGroupEntry(getDynamicMessage("Common.new", 
						null), ""));
			} else if (chooseName.equalsIgnoreCase("")) {
				keyList.add(0, new AccountGroupEntry("", ""));
			}
		}
		
      return keyList;
	}
	
	/**
	 * Method getAccGrpCodeByLevel
	 * @param level
	 * @param companyId
	 * @return
	 * @throws Exception
	 */
	public static int getAccGrpCodeByLevel(int level,long companyId) throws Exception {		
		
		/*List<AccountCodeLevel> accLevel = Application.AccountCodeLevelMap.get(companyId);
		
		for (AccountCodeLevel accountCodeLevel : accLevel) {
			if(accountCodeLevel.getLevel() == level) {				
				return accountCodeLevel.getDigit(); 
			}
			
		}*/
		
		return 4;
	}
	
	/**
	 * Method getApplicationParamInt
	 * @param keyCode
	 * @return
	 * @throws Exception
	 */
	public static int getApplicationParamInt(String keyCode) {
	
		try { 
			String value = Application.applicationBundle.getMessage(keyCode,null,null);
			int intValue = 0;
			
			if(null != value) {
				intValue = Integer.parseInt(value.trim());
			}
			return intValue;
		} catch (NoSuchMessageException e) {
			_log.error("Applicaiton Param: Not Found..."+keyCode);
			return 0;
		}  
	}
	
	/**
	 * Method getMaxCode
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	public static String getMaxCode(String oldMaxCode,Boolean isFirst,int levelSize) 
		throws Exception {
		_log.info("oldMaxCode.........."+oldMaxCode.toString()+"...levelSize........."+levelSize+".....oldMaxCode.length()....."+oldMaxCode.length());
		int totalFullSize = oldMaxCode.length();
		int currCodeInt = 0;
		StringBuilder preFixCode = null;
		if(isFirst) {
			currCodeInt = 1;
			preFixCode = new StringBuilder(oldMaxCode);
		} else {
			String currLevelMaxCode = oldMaxCode.substring(totalFullSize-2, totalFullSize);
			currCodeInt = Integer.parseInt(currLevelMaxCode);
			
			currCodeInt += 1;
			preFixCode = new StringBuilder(oldMaxCode.substring(0,totalFullSize-2));
		}
		
		String curNextCode = String.valueOf(currCodeInt);
		
		int currCodeLength = curNextCode.length();
		
		for(int i=currCodeLength; i<levelSize;i++ ) {			
			//preFixCode.append("0");			
		}
		if(currCodeLength == 1) {
			preFixCode.append("0");	
		}
		preFixCode.append(curNextCode);
			
		return preFixCode.toString();
	
	}	
	
	/**
	 * Method getFDDepOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getFDDepOpenBal(java.sql.Date fromdate,long branchId,Connection _Connection) throws Exception {
		PreparedStatement openBalFDPst = null;
		ResultSet openBalFDRs = null;
		
		String fetchdepAmt =  "select fdOB (?, ?) as openBal";
		
		openBalFDPst = _Connection.prepareStatement(fetchdepAmt);
		openBalFDPst.setDate(1, fromdate);
		openBalFDPst.setLong(2, branchId);
		openBalFDRs = openBalFDPst.executeQuery();
		_log.info("fd opening balance query==================="+openBalFDPst);
		double openingBal = 0;
		
		if(openBalFDRs.next()) {
			openingBal = openBalFDRs.getDouble("openBal");
		}
		
		//close Resultset and preparestatement
		openBalFDRs.close();
		openBalFDPst.close();
		
		return openingBal;
		
	}*/
	
	
	
	/**
	 * Method getFDLoanOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getFDLoanOpenBal(java.sql.Date fromdate,Long branchId,Connection _Connection) throws Exception {
		PreparedStatement fdLoanOBPst = null;
		ResultSet fdLoanOBRs = null;
		Double fdLoanOpenBal = 0.00;
		
		String fDLoan = "select fdLoanOB(?,?)";
		
		fdLoanOBPst = _Connection.prepareStatement(fDLoan);
		fdLoanOBPst.setDate(1, fromdate);
		fdLoanOBPst.setLong(2, branchId);
		fdLoanOBRs = fdLoanOBPst.executeQuery();
		
		while (fdLoanOBRs.next()) {
			fdLoanOpenBal = fdLoanOBRs.getDouble(1);
		}
		
		//Close prepareStatement and ResultSet
		fdLoanOBPst.close();
		fdLoanOBRs.close();
		
		return fdLoanOpenBal;
	}*/
	
	/**
	 * Method getFDPPOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getFDPPOpenBal(java.sql.Date fromdate,Long branchId,Connection _Connection) throws Exception {
		PreparedStatement fdppOBPreSt = null;
		ResultSet fdppOBRs = null;
		
		StringBuilder fdppOB = new StringBuilder();
		
		fdppOB.append("SELECT fdppOB(?,?)");
		
		fdppOBPreSt = _Connection.prepareStatement(fdppOB.toString());
		fdppOBPreSt.setDate(1, fromdate);
		fdppOBPreSt.setLong(2, branchId);
		
		fdppOBRs = fdppOBPreSt.executeQuery();
		
		double openBal = 0 ;
		while (fdppOBRs.next()) {
			openBal = fdppOBRs.getDouble("openingBal");
		}
		
		//Close prepareStatement and ResultSet
		fdppOBPreSt.close();
		fdppOBRs.close();
			
		return openBal;
	}*/
	
	/**
	 * Method getCDOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getCDOpenBal(java.sql.Date fromdate,Long branchId,Connection _Connection) throws Exception {

		PreparedStatement openBalCDPst = null;
		ResultSet openBalCDRs = null;
		String fetchdepAmt = " SELECT cdOB(?,?) as openingBal ";

		openBalCDPst = _Connection.prepareStatement(fetchdepAmt);
		openBalCDPst.setDate(1, fromdate);
		openBalCDPst.setLong(2, branchId);
		openBalCDRs = openBalCDPst.executeQuery();
		
		double openingBal = 0;
		
		while (openBalCDRs.next()) {
			openingBal = openBalCDRs.getDouble("openingBal");
		}
	
		return openingBal;
	}*/
	
	/**
	 * Method getCDPPOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getCDPPOpenBal(java.sql.Date fromdate,Long branchId,Connection _Connection) throws Exception {
		PreparedStatement openBalPst = null;
		ResultSet openBalRs = null;
		
		StringBuilder fetchFdMatAmt = new StringBuilder();
		fetchFdMatAmt.append("SELECT SUM(cd_mat_amt)-(ifnull((SELECT sum(capital_amt) FROM fd_payment where pay_type='P' and " +
				"receipt_date<? and branch_id=? and ac_type='C'),0)) as openingBal FROM fd_fixed_deposit WHERE fd_mature_type = 'P' " +
					" AND ac_type='C' AND branch_id=? and pending_pay_date < ?");
		
		openBalPst = _Connection.prepareStatement(fetchFdMatAmt.toString());
		
		openBalPst.setDate(1, fromdate);
		openBalPst.setLong(2, branchId);
		
		openBalPst.setLong(3, branchId);
		openBalPst.setDate(4, fromdate);
		openBalRs = openBalPst.executeQuery();
		
		double openBal = 0;
		while (openBalRs.next()) {
			openBal = openBalRs.getDouble("openingBal");
		}
		
		//Close prepareStatement and ResultSet
		openBalPst.close();
		openBalRs.close();
		
		return openBal;
	}*/
	
	
	/**
	 * Method getSDOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getSDOpenBal(java.sql.Date fromdate,Long branchId,Connection _Connection) throws Exception {
		PreparedStatement sdOBPrSt = null;
		ResultSet sdOBRs = null;
		StringBuilder sdOB = new StringBuilder();
		double openBal = 0 ;
		
		sdOB.append("SELECT sdOB(?,?)");
		
		sdOBPrSt = _Connection.prepareStatement(sdOB.toString());
		sdOBPrSt.setDate(1, fromdate);
		sdOBPrSt.setLong(2, branchId);
		sdOBRs = sdOBPrSt.executeQuery();
		
		while (sdOBRs.next()) {
			openBal = sdOBRs.getDouble(1);
		}
		
		//Close prepareStatement and ResultSet
		sdOBPrSt.close();
		sdOBRs.close();
		
		return openBal;
	}*/
	
	
	/**
	 * Method getRDOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getRDOpenBal(java.sql.Date fromdate,Long branchId,Connection _Connection) throws Exception {
		PreparedStatement openBalPst = null;
		ResultSet openBalRs = null;
		
		StringBuilder fetchOpenBal = new StringBuilder();
			
		fetchOpenBal.append("select sum(subscr_pay_amt) as openingBal from rd_transaction a,recurring_deposit b where trans_date<? " +
				"and rd_acc_id not in (select rd_acct_id from recurring_deposit where pending_pay_date<? or rd_closing_date <? and branch_id=?)" +
				" and b.branch_id=? and a.rd_acc_id=b.rd_acct_id");
		openBalPst = _Connection.prepareStatement(fetchOpenBal.toString());
		openBalPst.setDate(1, fromdate);
		openBalPst.setDate(2, fromdate);
		openBalPst.setDate(3, fromdate);
		openBalPst.setLong(4, branchId);
		openBalPst.setLong(5, branchId);
		openBalRs = openBalPst.executeQuery();
		
		Double openBal = null ;
		while (openBalRs.next()) {
			openBal = openBalRs.getDouble("openingBal");
		}	
		
		//Close prepareStatement and ResultSet
		openBalRs.close();
		openBalPst.close();
		
		return openBal;
	}*/
	
	/**
	 * Method getRDLoanOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getRDLoanOpenBal(java.sql.Date fromdate,Long branchId,Connection _Connection) throws Exception {
		PreparedStatement fdLoanOBPst1 = null;
		ResultSet rdLoanOBRs1 = null;
		
		double rdLoanOpenBal = 0.00;
		
		String fetRDLoan = "SELECT SUM(a.rdl_prin_pay) as prinPay FROM rd_loan_payment a " +
				" WHERE a.rdl_pay_date < ? AND a.branch_id=? ";
		
		fdLoanOBPst1 = _Connection.prepareStatement(fetRDLoan);
		fdLoanOBPst1.setDate(1, fromdate);
		fdLoanOBPst1.setLong(2, branchId);
		rdLoanOBRs1 = fdLoanOBPst1.executeQuery();
		
		double prinPay = 0;
		
		while (rdLoanOBRs1.next()) {
			prinPay = rdLoanOBRs1.getDouble("prinPay");
		}
		
		//Close prepareStatement and ResultSet
		fdLoanOBPst1.close();
		rdLoanOBRs1.close();
		
		PreparedStatement fdLoanOBPst2 = null;
		ResultSet fdLoanOBRs2 = null;
		
		String capAmt = "SELECT SUM(receipt_amt) as receiptAmt FROM rd_loan_receipt  WHERE receipt_date <? AND branch_id=? ";
		
		fdLoanOBPst2 = _Connection.prepareStatement(capAmt);
		fdLoanOBPst2.setDate(1, fromdate);
		fdLoanOBPst2.setLong(2, branchId);
		fdLoanOBRs2 = fdLoanOBPst2.executeQuery();
		double receiptAmt = 0.00;
		
		if (fdLoanOBRs2.next()) {
			receiptAmt = receiptAmt + fdLoanOBRs2.getDouble("receiptAmt");
		}
		rdLoanOpenBal = receiptAmt - prinPay ;
		
		//Close prepareStatement and ResultSet
		fdLoanOBPst2.close();
		fdLoanOBRs2.close();
		
		return rdLoanOpenBal;
	}*/
	
	
	/**
	 * Method getRDPPOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getRDPPOpenBal(java.sql.Date fromdate,Long branchId,Connection _Connection) throws Exception {
		PreparedStatement openBalPst = null;
		ResultSet openBalRs = null;
		
		String reOpenBalQry = "SELECT SUM(maturity_amt)- (ifnull((SELECT sum(capital_amt) FROM rd_payment where pay_type='P' " +
				"and payment_date<? and branch_id=?),0)) as openingBal " +
					" FROM recurring_deposit WHERE pending_pay_date < ? AND branch_id = ? AND rd_mature_type='P'";
		
		openBalPst = _Connection.prepareStatement(reOpenBalQry);
		openBalPst.setDate(1, fromdate);
		openBalPst.setLong(2, branchId);
		openBalPst.setDate(3, fromdate);
		openBalPst.setLong(4, branchId);
		
		openBalRs = openBalPst.executeQuery();
		
		Double openBal = null ;
		while (openBalRs.next()) {
			openBal = openBalRs.getDouble("openingBal");
		}
		openBalRs.close();
		openBalPst.close();
		
		return openBal;
	}*/
	
	/**
	 * Method getEMIOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getEMIOpenBal(java.sql.Date fromdate,long branchId,Connection _Connection) throws Exception {
		PreparedStatement openBalLGPst = null;
		ResultSet openBalLGRs = null;
		
		String fetchdepAmt = "SELECT SUM(loan_grant_amt) as depAmt FROM emi_loan_acc WHERE emi_loan_date < ? AND branch_id = ?" +
				" AND status <> 'D'";
		openBalLGPst = _Connection.prepareStatement(fetchdepAmt);
		openBalLGPst.setDate(1, fromdate);
		openBalLGPst.setLong(2, branchId);
		openBalLGRs = openBalLGPst.executeQuery();
		double depAmt = 0 ;
		
		while (openBalLGRs.next()) {
			depAmt = openBalLGRs.getDouble("depAmt");
		}
		//Close prepareStatement and ResultSet
		openBalLGPst.close();
		openBalLGRs.close();
		
		
		PreparedStatement openBalPst = null;
		ResultSet openBalRs = null;
		
		String capAmt = "SELECT SUM(emi_princ_pay)+SUM(loan_pay) as capAmt FROM emi_loan_transaction WHERE trans_date < ? AND branch_id =? ";
		
		openBalPst = _Connection.prepareStatement(capAmt);
		openBalPst.setDate(1, fromdate);
		openBalPst.setLong(2, branchId);
		openBalRs = openBalPst.executeQuery();
		_log.info("emi opening balance query============="+openBalPst);
		
		if (openBalRs.next()) {
			depAmt = depAmt - openBalRs.getDouble("capAmt");
		}
		
		//Close prepareStatement and ResultSet
		openBalPst.close();
		openBalRs.close();
		
		return depAmt+13124;
	}*/
	
	
	/**
	 * Method getJewelOpenBal
	 * @param oldMaxCode
	 * @param isFirst
	 * @param levelSize
	 * @return
	 * @throws Exception
	 */
	/*public static Double getJewelOpenBal(java.sql.Date fromdate,long branchId,Connection _Connection) throws Exception {
		PreparedStatement jwlOpenBalPst = null;
	    ResultSet jwlOpenBalRs = null;
		
		String fetchdepAmt = " SELECT SUM(loan_grant_amt) - (SELECT SUM(prin_pay_amt) FROM jwl_loan_tran_payment " +
				" WHERE jwl_pay_date <? AND branch_id=? ) as openBal" +
				" FROM jwl_account WHERE jwl_loan_date <? AND branch_id=? AND status <> 'D'";		
		jwlOpenBalPst = _Connection.prepareStatement(fetchdepAmt);
		jwlOpenBalPst.setDate(1, fromdate);
		jwlOpenBalPst.setLong(2, branchId);
		jwlOpenBalPst.setDate(3, fromdate);
		jwlOpenBalPst.setLong(4, branchId);
		jwlOpenBalRs = jwlOpenBalPst.executeQuery();
		
		_log.info("jewel opening balance query============="+jwlOpenBalPst);
		double depAmt = 0 ;
		
		while (jwlOpenBalRs.next()) {
			depAmt = jwlOpenBalRs.getDouble("openBal");
		}
		
		//Close prepareStatement and ResultSet
		jwlOpenBalPst.close();
		jwlOpenBalRs.close();
		
		return depAmt;
	}*/

	/*public static Double getFDIntOpenBal(java.sql.Date fromDate, Long branchId,
			Connection connection) throws Exception {
		
		PreparedStatement fdIntDueOBPst = null;
		ResultSet fdIntDueOBRs = null;
		
		String fetchIntDueOB = "select sum(a.fd_int_pay_amt)-(select sum(b.fd_int_pay_amt) from fd_deposit_monthly_interest b," +
				"fd_fixed_deposit d where b.ac_type='F' and b.fd_status='T' and b.fd_int_tran_date<? " +
				"and d.fd_deposit_id=b.fd_deposit_id and d.branch_id=?) as openBal from fd_deposit_monthly_interest a," +
				"fd_fixed_deposit c where a.ac_type='F' and a.fd_int_process_date<? and c.branch_id=? " +
				"and c.fd_deposit_id=a.fd_deposit_id";

		
		fdIntDueOBPst = connection.prepareStatement(fetchIntDueOB);
		fdIntDueOBPst.setDate(1, fromDate);
		fdIntDueOBPst.setLong(2, branchId);
		fdIntDueOBPst.setDate(3, fromDate);
		fdIntDueOBPst.setLong(4, branchId);
		fdIntDueOBRs = fdIntDueOBPst.executeQuery();
		double openBal = 0;
		
		if(fdIntDueOBRs.next()) {
			openBal = fdIntDueOBRs.getDouble("openBal");
		}
		return openBal;
	}*/

	public static double getfdIntPay(java.sql.Date fromDate, Long branchId,
			Connection connection) throws Exception {
		
		PreparedStatement fdIntPayOBPst = null;
		ResultSet fdIntPayOBRs = null;
		
		String fetchIntDueOB = "SELECT SUM(a.fd_int_pay_amt) as payAmt " +
				" FROM fd_deposit_monthly_interest a , fd_fixed_deposit b" +
				" WHERE a.fd_deposit_id=b.fd_deposit_id AND a.ac_type='F'  " +
				" AND a.fd_int_tran_date <? AND b.branch_id=? AND b.status <> 'D'";
		
		fdIntPayOBPst = connection.prepareStatement(fetchIntDueOB);
		fdIntPayOBPst.setDate(1, fromDate);
		fdIntPayOBPst.setLong(2, branchId);
		fdIntPayOBRs = fdIntPayOBPst.executeQuery();
		double payAmt = 0 , recpAmt = 0 ,openBal = 0;
		
		if(fdIntPayOBRs.next()) {
			payAmt = fdIntPayOBRs.getDouble("payAmt");
		}
		
		//Close PreparedStatement and ResultSet
		fdIntPayOBPst.close();
		fdIntPayOBRs.close();
		
		
		PreparedStatement fdIntPayOBPst1 = null;
		ResultSet fdIntPayOBRs1 = null;
		
		String fetchIntDueOB1 = "SELECT SUM(a.receipt_amt) as recpAmt FROM fd_payment a" +
				" WHERE a.ac_type='F' AND a.receipt_date <? AND a.branch_id=?";
		
		fdIntPayOBPst1 = connection.prepareStatement(fetchIntDueOB1);
		fdIntPayOBPst1.setDate(1, fromDate);
		fdIntPayOBPst1.setLong(2, branchId);
		fdIntPayOBRs1 = fdIntPayOBPst1.executeQuery();
		
		if(fdIntPayOBRs1.next()) {
			recpAmt = fdIntPayOBRs1.getDouble("recpAmt");
		}
		
		//Close PreparedStatement and ResultSet
		fdIntPayOBPst1.close();
		fdIntPayOBRs1.close();
		
		openBal = payAmt - recpAmt;
		return openBal;
	}

	/*public static double getCDLoanOpenBal(java.sql.Date fromDate,
			Long branchId, Connection _Connection) throws SQLException {
		PreparedStatement cdLoanOBPst1 = null;
		ResultSet cdLoanOBRs1 = null;
		Double cdLoanOpenBal = 0.00;
		
		String fetFDLoan = "SELECT SUM(b.fdl_prin_pay) as prinPay " +
				" FROM fd_fixed_deposit a ,fd_loan_payment b,fd_loan d"+
				" WHERE a.fd_deposit_id=d.fd_reg_id AND d.fd_loan_id = b.fd_loan_id AND b.fdl_pay_date < ?"+
				" AND a.branch_id=? AND a.ac_type = 'C' AND a.status <> 'D'";
		
		cdLoanOBPst1 = _Connection.prepareStatement(fetFDLoan);
		cdLoanOBPst1.setDate(1, fromDate);
		cdLoanOBPst1.setLong(2, branchId);
		cdLoanOBRs1 = cdLoanOBPst1.executeQuery();
		
		double prinPay = 0 ;
		
		while (cdLoanOBRs1.next()) {
			prinPay = cdLoanOBRs1.getDouble("prinPay");
		}
		
		//Close prepareStatement and ResultSet
		cdLoanOBPst1.close();
		cdLoanOBRs1.close();
		
		PreparedStatement cdLoanOBPst2 = null;
		ResultSet cdLoanOBRs2 = null;
		
		String capAmt = "SELECT SUM(b.receipt_amt) as lg" +
				" FROM fd_fixed_deposit a ,fd_loan_receipt b,fd_loan d"+
				" WHERE a.fd_deposit_id=d.fd_reg_id AND b.fd_loan_id = d.fd_loan_id " +
				" AND b.receipt_date <? AND a.branch_id=? " +
				" AND a.ac_type = 'C' AND a.status <> 'D'";
		
		cdLoanOBPst2 = _Connection.prepareStatement(capAmt);
		cdLoanOBPst2.setDate(1, fromDate);
		cdLoanOBPst2.setLong(2, branchId);
		cdLoanOBRs2 = cdLoanOBPst2.executeQuery();
		
		double lg = 0.00;
		
		if (cdLoanOBRs2.next()) {
			lg = cdLoanOBRs2.getDouble("lg");
		}
		cdLoanOpenBal = lg - prinPay ;
		
		//Close prepareStatement and ResultSet
		cdLoanOBPst2.close();
		cdLoanOBRs2.close();
		
		return cdLoanOpenBal;
	}*/

	public static String getCreatedTime(String dateFormate,java.sql.Timestamp newDate) throws Exception {

		if (newDate == null) {
			return null;
		}

		if (dateFormate.equals(DateFormat.DB_DATE_FORMAT)) {
			return DB_DATE_FORMAT.format(newDate);
		} else if (dateFormate.equals(DateFormat.DB_TIME_STAMP)) {
			return DB_TIME_STAMP.format(newDate);
		}
		
		return null;
	}
	
	
	public static String getDbFormatDate(Date newDate) throws Exception {
		return DB_DATE_FORMAT_NEW.format(newDate);
	}
	
	public static String getUIFormatDate(Date date) throws Exception {
		return UI_DATE_FORMAT.format(date);
	}
	
	
	
	/**
	 * Method getItemGroupFirstElement
	 * @param language
	 * @param keyList
	 * @param chooseName
	 * @return
	 * @throws Exception
	 */
	public static List<ItemEntry> getItemGroupFirstElement(List<ItemEntry> keyList,
			String chooseName) throws Exception {		
		
		if (null != chooseName) {
			if (chooseName.equalsIgnoreCase("C")) {
				keyList.add(0, new ItemEntry(getDynamicMessage("Common.Choose", 
						null), ""));
			} else if (chooseName.equalsIgnoreCase("A")) {
				keyList.add(0, new ItemEntry(getDynamicMessage("Common.all", 
						null), ""));
			}  else if (chooseName.equalsIgnoreCase("N")) {
				keyList.add(0, new ItemEntry(getDynamicMessage("Common.new", 
						null), ""));
    		} else if (chooseName.equalsIgnoreCase("")) {
				keyList.add(0, new ItemEntry("", ""));
			}
		}
		
	  return keyList;
	}
}




