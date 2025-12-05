package com.xaria.lionerp.validator;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;
import org.springframework.validation.Validator;

import com.xaria.finx.util.Helper;
 

public abstract  class BaseValidator implements Validator {
	public  static Logger _log = Logger.getLogger(BaseValidator.class);
	private String reservedCharUsageMsg=null;

	// Allow arabic for all code fields if declare - FALSE	
	public static Boolean notAllowCodeArb = Boolean.TRUE;
	public static Boolean notAllowEngArb = Boolean.TRUE;
	
	SimpleDateFormat _DateFormat = new SimpleDateFormat("dd/MM/yyyy");
	
	public String mandatoryCheckOnly(Object value) { 
	 
		if(null == value || value.equals("")) {
			return "Common.mandatoryField";
		} 
		
		return null;
	}
	
	 
	public String alphaNumericCheck(String value,boolean ismandatory,boolean isminmax ,
			String minlengthstr,String maxlengthstr,boolean specialCharsNotAllowed)	{
		/*if(reservedSymbolCheck(value)!=null) {
			return this.reservedCharUsageMsg;
		}*/
		
		
		if(ismandatory) { 
			
			if(null==value || value.equals("")) {
				return "Common.mandatoryField";
			}
		}

		if(specialCharsNotAllowed) {
			if(null!=value && !value.equals("")) {
				int asc;
				for (int i = 0; i<value.length();i++) {
					asc = value.charAt(i);
					if (!(  (asc>=48 && asc<=57)  || (asc>=65 && asc<=90) || 
							(asc>=97 && asc<=122) || (asc==32) || (asc==45) || (asc==95) ))	{
						return "Common.specialCharNotAllowed";
					}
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

	public String spaceCheck(String value) {
		/*if(null!=reservedSymbolCheck(value)) {
			return this.reservedCharUsageMsg;
		}*/
		if(value.contains(" "))
			return "Common.spaceNotAllowed";
		else
			return null;
	}

	public String numericCheck(String value,boolean ismandatory,int maxLength,int maxDecimals,String fieldType) {
		
		if(ismandatory)	{
		      if(null == value||value.trim().equals("")||value.equalsIgnoreCase("null"))
				return "Common.mandatoryField";
		} else {
			if(null==value || value.trim().equals("") || "null".equals(value))
				return null;
		}
		
		value = value.trim();
		if(null!=reservedSymbolCheck(value)) {
			return this.reservedCharUsageMsg;
		}
		
		if(null!=value && value!="") {
			try {
				Double.parseDouble(value);
			}
			catch(NumberFormatException ex)	{

				if (fieldType.contains("Real"))
					return "Common.shouldBeRealNumber";
				else
					return "Common.shouldBeInteger";
			}
		}


		if (null!=fieldType && null!=value) {

			if(fieldType.contains("Signed")){
				value=value.replace("-", "");

			}else if(fieldType.contains("Unsigned"))	{

				if(value.contains("-"))
					return "Common.shouldBeGreaterThanZero";
			}

			if (fieldType.equalsIgnoreCase("Signed.Integer") || fieldType.contains("Unsigned.Integer"))	{

				if(value.contains(".")){

					return "Common.shouldBeInteger";
				}
				if (maxLength!=0) {
					if(value.length()>maxLength)
						return "Common.exceedsLimit";
				}
			}
			if (fieldType.equalsIgnoreCase("Unsigned.Integer.Positive")) {
				if (Long.parseLong(value)<=0)
					return "Common.shouldBeGreaterThanZero";
			}

			else if (fieldType.equalsIgnoreCase("Signed.Real") || fieldType.equalsIgnoreCase("Unsigned.Real")) {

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

	public String dateCheck(String value,boolean ismandatory) {
		if(null!=reservedSymbolCheck(value)) {
			return this.reservedCharUsageMsg;
		}
		String date = null,month= null,year= null;

		int months[] = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

		int d = 0, m = 0, y = 0;

		String appdateformat = String.valueOf(""); // Date format
		if(ismandatory) { 
			if(null==value||value.equals("")) {
				return "Common.mandatoryField";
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
		//System.out.println("date : "+date+": month : "+month+" : year : "+year);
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


	public String compareDateCheck(String fromDate,String toDate) {
		
		try	{
			if( !fromDate.equals("") && ! toDate.equals("")) {
 
				Date  fDate = _DateFormat.parse(fromDate); // thiru
				Date tDate =_DateFormat.parse(toDate); // thiru

				if(tDate.before(fDate))  {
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
	public String beforeAppDateCheck(String dateStr) {
		
		try	{
			if( !dateStr.equals("") && ! dateStr.equals("")) {
 
				Date  fDate = _DateFormat.parse(dateStr); 
				Date appDate = Helper.getApplicationDate();

				if(appDate.before(fDate))  {
					return "Common.appDateCompare";
				}
			}

		}
		catch(Exception ex)	{
			_log.error(ex.getMessage(),ex);
			return "Common.unexpectedError";
		}
	  return null;
	}

	
	/*public String compareNumber(String fromNumber,String toNumber) {
			
			try	{
				if( !fromNumber.equals("") && ! toNumber.equals("")) {
	 
					int  fNumber = Integer.valueOf(fromNumber);
					int  tNumber = Integer.valueOf(fromNumber);
	
					if(Integer.valueOf(fNumber).compareTo(tNumber) > 0)  {
						return "Common.dateCompare";
					}
				}
	
			}
			catch(Exception ex)	{
				_log.error(ex.getMessage(),ex);
				return "Common.unexpectedError";
			}
		  return null;
	}*/
	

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
	
	 // Date Validation for finalcial year - thiru 
	/**
	 * Checks if is given date in current financial year date.
	 *
	 * @param fromDate the finYearStart Date
	 * @param toDate the finYearEnd Date
	 * @param transactionDate the Current Date or Transaction Date
	 *
	 * @return boolean, if is between the transactionDate date in fromDate and toDate
	 */
	public String isCurrentFinYearDateCheck(Date fromDate,Date toDate,Date transactionDate) {

		String errFlagMsg = null;

		if(-1 == fromDate.compareTo(transactionDate) && 1 != toDate.compareTo(transactionDate)) {
			errFlagMsg = "Common.notInFinYearDate";
		}

		return errFlagMsg;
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
