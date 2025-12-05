package com.xaria.finx.validator;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.validation.Validator;

import com.xaria.finx.common.DateFormat;
import com.xaria.finx.util.Helper;
 
/**
 * 
 * @author Guna
 *
 */

public abstract  class XTValidation implements Validator {
	public  static Logger _log = Logger.getLogger(XTValidation.class);
	private String reservedCharUsageMsg=null;

	// Allow arabic for all code fields if declare - FALSE	
	public static Boolean notAllowCodeArb = Boolean.TRUE;
	public static Boolean notAllowEngArb = Boolean.TRUE;
	
	SimpleDateFormat _DateFormat = new SimpleDateFormat("dd/MM/yyyy");
	
	public static String mandatoryCheckOnly(Object value) { 
	 
		if(null == value || value.equals("")) {
			return "Common.mandatoryField";
		} 
		
		return null;
	}
	
	public static String lookupCheck(String text,Long value,boolean ismandatory) { 
		 
		if(ismandatory) {
			if(null == text || text.equals("")) {
				return "Common.mandatoryField";
			} 
			if(null == value || value.equals("")) {
				return "Common.fetchLook";
			} 
		} else {
			if((null != text && ! text.equals("")) && (null == value || value.equals(""))) { 
				return "Common.fetchLook"; 
			}  
		} 
		return null;
	}
	
	public static String enquireFieldCheck(String text,Long value,boolean ismandatory) { 
		 
		if(ismandatory) {
			if(null == text || text.equals("")) {
				return "Common.mandatoryField";
			} 
			if(null == value || value.equals("")) {
				return "Common.enquireLookup";
			} 
		} else {
			if((null != text && ! text.equals("")) && (null == value || value.equals(""))) { 
				return "Common.enquireLookup"; 
			}  
		} 
		return null;
	}
	 
	public static String alphaNumericCheck(String value,boolean ismandatory,boolean isminmax ,
			String minlengthstr,String maxlengthstr,boolean specialCharsNotAllowed)	{
				
		if(ismandatory) { 
			if(null==value || value.equals("")) {
				return "Common.mandatoryField";
			}
		}

		if(specialCharsNotAllowed) {
			int asc;
			for (int i = 0; i<value.length();i++) {
				asc = value.charAt(i);
				if (!(   (asc>=48 && asc<=57)  || (asc>=65 && asc<=90) || 
						(asc>=97 && asc<=122) || (asc==32) || (asc==45) || (asc==95) ))	{
					return "Common.specialCharNotAllowed";
				}
			}
		}

		if(isminmax) {
			if(null!=value && !value.equals("")) {
				int minlength=Integer.parseInt(minlengthstr);
				int maxlength=Integer.parseInt(maxlengthstr);
				int len = value.length();
				if(len < minlength)
					return "Common.shouldBeMinLength";
				if(len > maxlength)
					return "Common.exceedsMaxLength";
			}
		}
		return null;
	}

	public static String numericCheck(String value,boolean ismandatory,int maxLength,
			int maxDecimals,String fieldType,boolean isZeroCheck) { 
		
		if(ismandatory)	{
			if(null==value||value.equals("") || value.equalsIgnoreCase("null")) {
				return "Common.mandatoryField";
			} 
		} else {
			if(null==value || value=="")
				return null;
		}		
		
		if(null!=value && value!="") {
			try {	
				Double dValue=Double.parseDouble(value);
				if(Double.isNaN(dValue)) {
					throw new NumberFormatException("");
				} else if(isZeroCheck) {
					if(dValue == 0.0 || dValue == 0){ 
						return "Common.shouldNotBeZero";
					}
				}
			} catch(NumberFormatException ex)	{ 
				return "Common.shouldBeNumber";
			}
		}

		if (null!=fieldType) {
			if(fieldType.contains("Signed"))
				value=value.replace("-", "");
			else if(fieldType.contains("Unsigned"))	{
				if(value.contains("-"))
					return "Common.shouldBeGreaterThanZero";
			}

			if (fieldType.equalsIgnoreCase("Signed.Integer") || fieldType.contains("Unsigned.Integer"))	{
				if(value.contains("."))
					return "Common.shouldBeInteger";

				if (maxLength!=0) {
					if(value.length()>maxLength)
						return "Common.exceedsLimit";
				}
			}
			
			if (fieldType.equalsIgnoreCase("Unsigned.Integer.Positive")) {
				if (Long.parseLong(value)<=0)
					return "Common.shouldBeGreaterThanZero";
			} else if (fieldType.equalsIgnoreCase("Signed.Real") || fieldType.equalsIgnoreCase("Unsigned.Real")) { 
				
				if (maxLength!=0) {
					if(value.length()>maxLength+1 && value.indexOf("E") == -1)
						return "Common.exceedsLimit";
				}
				
				if (maxDecimals!=0)	{
					String delim="\\.";
					String val[]=null;
					val=value.split(delim);
					int length=val.length;
					if(length>2) {
						return "Common.invalidFormat";
					}
					
					if(length>0 && value.indexOf("E") == -1) {
						int intpart=maxLength-maxDecimals;
						if(val[0].length()>intpart)	{
							return "Common.integerExceedsLimit";
						}
						if(length>1) {
							
							if(val[1].length()>maxDecimals) {
								return "Common.decimalExceedsLimit";
							}
						}
					}
				}
			}
		}
		return null;
	}
	
	public static void refNoCheck(BindException genricErrors,String checkCode,
			String refNo,HttpServletRequest request,Boolean isAutoGen)
			throws Exception {

			if(! isAutoGen) {
				String errMsg = alphaNumericCheck(refNo, true, true, "0", "20", true); 
				if(null != errMsg){
					genricErrors.rejectValue(checkCode,errMsg ,null,""); 
				}
			} else { 
				if(null != refNo && ! refNo.equalsIgnoreCase("Auto Number") && !"".equals(refNo)) {
					genricErrors.rejectValue(checkCode,"Common.autoNumber" ,null,""); 
				} 
			}
	}
		
	public static void finYearDateCheck(BindException genricErrors,String checkCode,
			String strDate,HttpServletRequest request) throws Exception{ 

		Date transactionDate = Helper.getDateParameter(strDate);
		
		HttpSession session = request.getSession(false);		
		java.sql.Date finYearStartDate=(java.sql.Date) session.getAttribute("FIN_YEAR_START_DATE");
		java.sql.Date finYearEndDate=(java.sql.Date) session.getAttribute("FIN_YEAR_END_DATE");

		Calendar finYearStart = Calendar.getInstance();
		finYearStart.setTime(finYearStartDate);
		
		Calendar finYearEnd = Calendar.getInstance();
		finYearEnd.setTime(finYearEndDate);
		
		Calendar transactionDt = Calendar.getInstance();
		transactionDt.setTime(transactionDate);
		
		if(-1 == transactionDt.getTime().compareTo(finYearStart.getTime())) {    
			genricErrors.rejectValue(checkCode,"Common.afterFinYearDate" ,new Object[] {
					 Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT, finYearStartDate)},"");      
		} 
		
		if(-1 == finYearEnd.getTime().compareTo(transactionDt.getTime())) {  
			genricErrors.rejectValue(checkCode,"Common.beforeFinYearDate" ,new Object[] {
					 Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT, finYearEndDate)},"");  
		}
 	}
	
	public static String dateCheck(String value,boolean ismandatory) {
	
		String date = null;
		String month= null;
		String year= null;
		
		int months[] = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

		int d = 0, m = 0, y = 0;

		String appdateformat = String.valueOf(""); // Date format
		if(ismandatory) { 
			if(null==value||value.equals("")) {
				return "Common.mandatoryField";
			}
		}
		
		if(null!=value && value.trim().length() > 0) {
			try {
				
				SimpleDateFormat _DateFormat = new SimpleDateFormat("dd/MM/yyyy");
				_DateFormat.parse(value);
				
			} catch (ParseException e) {
				return "Common.invalidFormat";
			}
		}

		StringTokenizer st = new StringTokenizer(value, "/");

		// split date,month,year from value
		if(st.hasMoreTokens()) {
			if(appdateformat.indexOf('d')>2) {
				month = st.nextToken();
				if(st.hasMoreTokens()) {
					date = st.nextToken();
				}
			} else {
				date = st.nextToken();
				if(st.hasMoreTokens()) {
					month = st.nextToken();
				}
			}
		}

		if(st.hasMoreTokens()) {
			year = st.nextToken();
		}
		if(ismandatory || (value !=null && !"".equals(value) && value.trim().length() > 0)) { 
			
		if((date == null || month == null || year == null) || (date.equals("") || month.equals("") || year.equals("")) ) {
			//"It should not be empty"
				return "Common.invalidFormat";
		} else {
			try	{
				d = Integer.parseInt(date);
				m = Integer.parseInt(month);
				y = Integer.parseInt(year);
			}
			catch(NumberFormatException e) {
				return "Common.shouldBeNumber";
			}

		}
		int yearLength=String.valueOf(y).length();
		if(yearLength !=4) {
			//"Invalid YEAR";
			return "Common.invalidYear";
		}

		if(m < 1 || m > 12)	{
			return "Common.invalidMonth";
		}

		if(y % 100 == 0) {
			months[1] = y % 400 == 0 ? 29 : 28;
		} else {
			months[1] = y % 4 == 0 ? 29 : 28;
		}
		if(d < 1 || d > months[m-1]) {
			//"Invalid DATE";
			return "Common.invalidDate";
		}
	  }
		
	return null;
   }
	
   public static void amountCheck(BindException genricErrors,String checkCode,
			String amount1,String amount2,HttpServletRequest request) { 

		   if(!Double.valueOf(amount1).equals(Double.valueOf(amount2)) ) {
				genricErrors.rejectValue(checkCode,"Common.totalMismatch" ,null);  
		} 

	}
	
	public String spaceCheck(String value) {
		if(null!=reservedSymbolCheck(value)) {
			return this.reservedCharUsageMsg;
		}
		if(value.contains(" "))
			return "Common.spaceNotAllowed";
		else
			return null;
	}
	
	public String passwordCheck(String allowPasswordChars) {
		
		int len = allowPasswordChars.length();
		char c = ' ';
		for(int i = 0; i < len; i++) {
			c = allowPasswordChars.charAt(i);
			if( !( (c > 47 && c < 58) || (c > 64 && c < 91) || (c > 96 && c < 123) || (c == 95) ||
					(c == 45) || (c==63) || (c==33)|| (c==43)||(c > 34 && c < 39) ||(c==42)||(c==94)||(c==64) )) {
				//"It shouldn't have Invalid character in the middle"
				return "Common.specialCharNotAllowed";
			}
		}
		return null;
	}
	
	public String compareDateCheck(String fromDate,String toDate) {
		
		try	{
			if( !fromDate.equals("") && ! toDate.equals("")) {
 
				Date  fDate = _DateFormat.parse(fromDate); 
				Date tDate =_DateFormat.parse(toDate); 

				if(tDate.before(fDate)) {
					return "Common.dateCompare";
				}
			}

		}
		catch(Exception ex)	{
			_log.error(ex.getMessage(),ex);
			return "Common.unexpectedError";
		}
	  return null;
	}

	public String reservedSymbolCheck(String value)	{
		this.reservedCharUsageMsg=null;
		 
			if(null!=value && !(value.equals(""))) {
				int asc;
				for (int i = 0; i<value.length();i++) {
					asc = value.charAt(i);
					if((asc==39) || (asc==62)|| (asc==60) || (asc==38) || (asc==34)) {
						reservedCharUsageMsg= "Common.reservedCharErrMsg";
					}
				}
			}
		
		return this.reservedCharUsageMsg;
	}
	
	public String emailCheck(String value,boolean ismandatory){
		
		if(ismandatory){
			if(null == value || value.equals("")) {
				return "Common.mandatoryField";
			} 
		}
		
		if(null!=value && value!="") {
			
		}
		
	 return null;
	}

}
