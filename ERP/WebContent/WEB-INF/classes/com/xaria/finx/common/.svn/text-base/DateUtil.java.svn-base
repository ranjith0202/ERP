package com.xaria.finx.common;

import groovy.sql.Sql;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Guna
 *
 */
public class DateUtil {
	
	/** dateFormatRegEx property. */
	static String []dateFormatRegEx = {
		                              "[0-9]{2}[ ]{1}[a-zA-Z]{3}[ ]{1}[0-9]{4}",
		                              "[0-9]{2}[ ]{1}[0-9]{4}[ ]{1}[a-zA-Z]{3}",
		                              "[a-zA-Z]{3}[ ]{1}[0-9]{2}[ ]{1}[0-9]{4}",
		                              "[a-zA-Z]{3}[ ]{1}[0-9]{4}[ ]{1}[0-9]{2}",
		                              "[0-9]{4}[ ]{1}[0-9]{2}[ ]{1}[a-zA-Z]{3}",
		                              "[0-9]{4}[ ]{1}[a-zA-Z]{3}[ ]{1}[0-9]{2}",
		                              "[0-9]{2}[ ]{1}[0-9]{2}[ ]{1}[0-9]{4}",
		                              "[0-9]{4}[ ]{1}[0-9]{2}[ ]{1}[0-9]{2}"};

	/** dateFormat property. */
	static String []dateFormat = {"dd MMM yyyy", "dd yyyy MMM", "MMM dd yyyy",
		                          "MMM yyyy dd", "yyyy dd MMM", "yyyy MMM dd",
		                          "dd MM yyyy", "yyyy MM dd"};

	/** timeFormat property. */
	static String timeFormat = "k:m:s";

	/**
	 * Gets the current date.
	 *
	 * @return currentDate String
	 */
	public static String getCurrentDate() {
		String currentDay = "";
		String currentMonth = "";

		Calendar calendar = Calendar.getInstance();

		int currDay = calendar.get(Calendar.DATE);
		int currMon = (calendar.get(Calendar.MONTH) + 1);

		if (currDay < 10) {
			currentDay = "0" + currDay;
		} else {
			currentDay = currDay + "";
		}
		if (currMon < 10) {
			currentMonth = "0" + currMon;
		} else {
			currentMonth = currMon + "";
		}

		return currentDay + "/"
					+ currentMonth + "/"
					+ calendar.get(Calendar.YEAR);
	}

	/**
	 * Gets the current date time.
	 *
	 * @return currentDateTime String
	 */
	public String getCurrentDateTime() {
		String currentDay = "";
		String currentMonth = "";

		Calendar calendar = Calendar.getInstance();

		int currDay = calendar.get(Calendar.DATE);
		int currMon = calendar.get(Calendar.MONTH) + 1;
		
		
		///calendar.get(Calendar.DATE

		if (currDay < 10) {
			
			
			currentDay = "0" + currDay;
		} else {
			currentDay = currDay + "";
		}
		if (currMon < 10) {
			currentMonth = "0" + currMon;
		} else {
			currentMonth = currMon + "";
		}
		
		System.out.println("currDay..........>"+currentDay);
		System.out.println("currentMonth..........>"+currentMonth);
		
		return currentMonth;

		/*return  currentDay + "/"
			+ currentMonth + "/"
			+ calendar.get(Calendar.YEAR) + " "
			+ calendar.get(Calendar.HOUR_OF_DAY) + ":"
			+ calendar.get(Calendar.MINUTE) + ":"
			+ calendar.get(Calendar.SECOND);*/
	}

	/**
	 * Gets the date.
	 *
	 * @return calendar Date
	 */
	public Date getDate() {
		Calendar calendar = Calendar.getInstance();
		return calendar.getTime();
	}


	/**
	 * Gets the date without time.
	 *
	 * @return the date without time
	 */
	public static Date getDateWithoutTime() {
		Calendar calendar = Calendar.getInstance();
		calendar.set(Calendar.HOUR, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.AM_PM, Calendar.AM);
		System.out.println(calendar.getTime());
		return calendar.getTime();
	}
	public static int getRepeatedDaysInMonth(Calendar calendar,int reqDay) {

		int maxDays=  calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
		int repeatedDays=4;
		if(maxDays>28){
			int startday=calendar.get(Calendar.DAY_OF_WEEK);
			int remainDays=maxDays%7;
			Boolean dayFlag=true;
			if(startday<=reqDay && reqDay<(startday+remainDays)){
				repeatedDays=5;
				dayFlag=false;
			}
			if(dayFlag){
				reqDay+=7;
				if(startday<=reqDay && reqDay<(startday+remainDays)){
					repeatedDays=5;
				}
			}
		}
		System.out.println("days/............"+repeatedDays);
		return repeatedDays;
	}

	/**
	 * Convert date.
	 *
	 * @param givenDate String
	 * @param toFormat String
	 *
	 * @return String
	 */
	public static String convertDate(String givenDate, String toFormat) {
		SimpleDateFormat givenFormat = null;
		SimpleDateFormat toDateFormat =  new SimpleDateFormat(toFormat);
		Date date = null;
		boolean flag = false;
		int length = dateFormatRegEx.length;
		int i;
		givenDate = givenDate.replaceAll("\\W", " ");
		for (i = 0; i < length; i++) {
			if (givenDate.matches(dateFormatRegEx[i])) {
				flag = true;
				break;
			}
		}
		if (flag) {
			try {
				givenFormat = new SimpleDateFormat(dateFormat[i]);
				date = givenFormat.parse(givenDate);
			} catch (ParseException e) {
				return e.getMessage();
			}
		} else {
			return "Given date is InValid";
		}

		return toDateFormat.format(date);
	}

	/**
	 * Get Time Difference.
	 *
	 * @param forTime Date
	 *
	 * @return String
	 */
	public static String getTimeDiffTillNow(Date forTime) {
		long fromTime = forTime.getTime();
		long toTime = new Date().getTime();
		long result = Math.abs(toTime - fromTime);

		long min = 60 * 1000;
		long hour = 60 * min;
		long day = 24 * hour;

//		int days = (int) (result / day);
		int hours = (int) ((result % day) / hour);
		int mins = (int) ((result % hour) / min);

		if (hours > 0) {
			if (hours == 1) {
				if (mins == 1) {
					return hours + " hr " + mins + " min";
				} else {
					return hours + " hr " + mins + " mins";
				}
			} else {
				if (mins == 1) {
					return hours + " hrs " + mins + " min";
				} else {
					return hours + " hrs " + mins + " mins";
				}
			}
		} else {
			if (mins == 1) {
				return mins + " min";
			} else {
				return mins + " mins";
			}
		}
	}

	/**
	 * Get Time Difference.
	 *
	 * @param greaterTime the greater time
	 * @param lesserTime the lesser time
	 *
	 * @return the time difference
	 */
	public static String getTimeDifference(Date lesserTime,
			Date greaterTime) {
		long fromTime = lesserTime.getTime();
		long toTime = greaterTime.getTime();
		long result = Math.abs(toTime - fromTime);

		long min = 60 * 1000;
		long hour = 60 * min;
		long day = 24 * hour;

//		int days = (int) (result / day);
		int hours = (int) ((result % day) / hour);
		int mins = (int) ((result % hour) / min);

		return hours + " hrs" + mins + " mins";
	}
	public static String getTimeMinStr(long value){
		
		if(value!=0){
			long min = 60 * 1000;
			long hour = 60 * min;
			long day = 24 * hour;
	
	//		int days = (int) (result / day);
			int hours = (int) ((value % day) / hour);
			int mins = (int) ((value % hour) / min);
	
			return hours+":"+mins;
		} else {
			return "00:00";
		}
		
	}

	/**
	 * Date format index.
	 *
	 * @param givenDate String
	 *
	 * @return int
	 */
	private int dateFormatIndex(String givenDate) {
		int length = dateFormatRegEx.length;
		for (int i = 0; i < length; i++) {
			if (givenDate.matches(dateFormatRegEx[i])) {
				return i;
			}
		}
		return 100;
	}

	/**
	 * Parses the time.
	 *
	 * @param time String.
	 *
	 * @return ap String
	 */
	public static String parseTime(String time) {
		String te = time.split("+")[0];
		String ap = te.substring(0, te.lastIndexOf(":"));
		return ap;
	}

	/**
	 * Convert date with time.
	 *
	 * @param givenDate String
	 * @param toFormat String
	 *
	 * @return String
	 */
	public String convertDateWithTime(String givenDate, String toFormat) {
		SimpleDateFormat fromTimeFormatter = null;
		SimpleDateFormat toTimeFormatter = null;
		String returnString = "";
		int fromPos = givenDate.lastIndexOf(" ");
		String datePart = givenDate.substring(0, fromPos);
		String timePart = givenDate.substring(fromPos + 1, givenDate.length());

		fromPos = toFormat.lastIndexOf(" ");
		String datePatn = toFormat.substring(0, fromPos);
		String timePatn = toFormat.substring(fromPos + 1, toFormat.length());

		datePart = datePart.replaceAll("\\W", " ");
		givenDate = datePart + " " + timePart;
		returnString = convertDate(datePart, datePatn);

		int dtFmtInd = dateFormatIndex(datePart);
		if (dtFmtInd != 100) {
			fromTimeFormatter = new SimpleDateFormat(
				                dateFormat[dtFmtInd] + " " + timeFormat);
		}  else {
			return "Invalid Time Format";
		}
		toTimeFormatter = new SimpleDateFormat(timePatn);
		try {
			returnString += " " + toTimeFormatter.format(
					              fromTimeFormatter.parse(givenDate));
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return returnString;
	}

	 

	/**
	 * Gets the no of days between.
	 *
	 * @param toDate the to date
	 * @param fromDate the from date
	 *
	 * @return the no of days between
	 */
	public static Long getNoOfDaysBetween(Date fromDate, Date toDate) {
		Long noOfDays = null;
		java.lang.Long time1 = fromDate.getTime();
		java.lang.Long time2 = toDate.getTime();
		noOfDays = (time2 - time1) / (1000 * 60 * 60 * 24);
		return noOfDays;
	}
	
	public static Long getNoOfYearBetween(Date fromDate, Date toDate) {

		java.lang.Long time1 = fromDate.getTime();
		java.lang.Long time2 = toDate.getTime();
		long noOfDays = ((time2 - time1) / (1000 * 60 * 60 * 24))/365;
		
		
		return noOfDays;
	}
	
	public static Long getNoOfMonthsBetween(Date fromDate, Date toDate) {
		Long noOfMonths = null;
		java.lang.Long time1 = fromDate.getTime();
		java.lang.Long time2 = toDate.getTime();
		noOfMonths = ((time2 - time1) / (1000 * 60 * 60 * 24))/30;
		return noOfMonths;
	}
	
	/*public static Long getNoOfMonthsBetween1(Date fromDate, Date toDate) {
		Long noOfMonths = null;
		
		System.out.println("toyear......"+toDate.getYear()+".....frmyear........."+fromDate.getYear());
		
		long noOfYears =  toDate.getYear() - fromDate.getYear();
		noOfMonths = 12 *noOfYears;
		System.out.println("noOfMonths..1..."+noOfMonths);
		noOfMonths = noOfMonths + (Math.abs(toDate.getMonth() - fromDate.getMonth()));
		System.out.println("tomonth......"+toDate.getMonth()+".....frmmonth........."+fromDate.getMonth());
		System.out.println("tomonth.date....."+toDate.getDate()+".....frmmonth....date....."+fromDate.getDate());
		System.out.println("noOfMonths...........noOfMonths........."+noOfMonths);
		
		return noOfMonths;
	}*/

	/**
	 * Gets the twelve hour format.
	 *
	 * @param forDate Date
	 *
	 * @return String
	 */
	public static String getTwelveHourFormat(Date forDate) {
		SimpleDateFormat objFormat = new SimpleDateFormat("hh:mm a");
		return objFormat.format(forDate);
	}
	

	 
	 
	/**
	 * Checks if is same date.
	 *
	 * @param date1 the date1
	 * @param date2 the date2
	 *
	 * @return true, if is same date
	 */
	public static boolean isSameDate(Date date1, Date date2) {
		boolean flag = false;
		Calendar cal1 = Calendar.getInstance();
		cal1.setTime(date1);
		Calendar cal2 = Calendar.getInstance();
		cal2.setTime(date2);

		if ((cal1.get(Calendar.DATE) == cal2.get(Calendar.DATE))
				&& (cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH))
				&& (cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR))) {
			flag = true;
		}
		return flag;
	}
	
	/**
	 * Checks if is given date in current financial year date.
	 *
	 * @param fromDate the finYearStart Date
	 * @param toDate the finYearEnd Date
	 * @param transactionDate the Current Date or Transaction Date
	 *
	 * @return boolean, if is between the transactionDate date in fromDate and toDate
	 */
	public static boolean isCurrentFinYearDate(Date finYearStartDate,Date finYearEndDate,Date transactionDate) {
		boolean flag = Boolean.FALSE;
		Calendar cal1 = Calendar.getInstance();
		cal1.setTime(finYearStartDate);
		Calendar cal2 = Calendar.getInstance();
		cal2.setTime(finYearEndDate);
		Calendar cal3 = Calendar.getInstance();
		cal3.setTime(transactionDate);

		if(-1 != cal3.getTime().compareTo(cal1.getTime())){
			if(1 == cal2.getTime().compareTo(cal3.getTime())){
				flag = Boolean.TRUE;
			}
		}

		return flag;
	}

	public static Integer getCurrentHour24() {
	Calendar cal = Calendar.getInstance();
	return cal.get(Calendar.HOUR_OF_DAY);
	}
	public static Integer getCurrentMinute() {
		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.MINUTE);
	}

	/**
	 * @param args
	 * @throws ParseException
	 */
	public static void main(String[] args) throws ParseException {
		
		
	/*	Integer [] valAr ={1,5,8,2,6,34,0,8,3,5,1,2,7,8,34,4,6};
		
		int temp1 = valAr[0]; 
		
		for(int j=1;j<valAr.length;j++) {
			if(temp1 < valAr[j]) {
				temp1 = valAr[j];
			}
		}
			
		for(int i=0;i<valAr.length;i++) {
			System.out.println(valAr[i]);
		}
		System.out.println("max val.............."+temp1);*/
		
		
		
		Calendar calendar = Calendar.getInstance();
		
		calendar.set(Calendar.MONTH, 0);
		calendar.set(Calendar.DATE, 25);
		Date fromDate = new Date(calendar.getTimeInMillis());
		//System.out.println("time-----1------------>"+fromDate);
		calendar.add(Calendar.DAY_OF_MONTH,4);
		Date toDate = new Date(calendar.getTimeInMillis());
		//System.out.println("time------2----------->"+toDate);
		
		//System.out.println("time------days---------->"+DateUtil.getNoOfDaysBetween(fromDate, toDate));
		
		SimpleDateFormat DB_TIME_STAMP = new SimpleDateFormat(
				DateFormat.DB_TIME_STAMP_REP);
		Timestamp timeDb = new Timestamp(System.currentTimeMillis());
		
		//System.out.println("max val.............."+DB_TIME_STAMP.format(timeDb));
		
		SimpleDateFormat _DateFormat = new SimpleDateFormat("dd/MM/yyyy");
		Date formdate = _DateFormat.parse("30/11/2013");
		Date todate = _DateFormat.parse("31/10/2013");
		Date curdate = _DateFormat.parse("02/07/2013");
		//System.out.println("formdate.compareTo(todate)..."+formdate.compareTo(todate));
		if(formdate.compareTo(todate) == 0){
			//System.out.println("ok");
		} else {
			//System.out.println("no");
		}
		
		int days=30;
		System.out.println("old date........."+curdate+"..addedDays....."+days);
		
		Calendar cal  = Calendar.getInstance();
		cal.setTime(curdate);
		cal.add(Calendar.DATE,days);
		
		Date date = new Date(cal.getTimeInMillis());
		System.out.println("new date........."+date);
		
		System.out.println("days between........."+getNoOfDaysBetween(formdate, todate));
		//getNoOfMonthsBetween1(formdate, todate);
		
		
		//isCurrentFinYearDate(formdate,todate,curdate);
	//	System.out.println(addDates(formdate,"M",4));
		
		//getDateList(2013,2);
		
	}
	
	
	public static String addDatesString(Date date,String type,int count) {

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
		
		 SimpleDateFormat _DateFormat = new SimpleDateFormat(DateFormat.DB_DATE_FORMAT);
		 
		return _DateFormat.format(cal.getTime());
	}
	
	public static Date addSqlDate(Date date,String type,int count) {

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
		
		 SimpleDateFormat _DateFormat = new SimpleDateFormat(DateFormat.DB_DATE_FORMAT);
		 
		return new Date(cal.getTimeInMillis());
	}
	
	
	
	public static String addDates(Date date,String type,int count) {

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
		 SimpleDateFormat _DateFormat = new SimpleDateFormat(DateFormat.UPLOAD_DATE_FORMAT);
		 
		return _DateFormat.format(cal.getTime());
	}
	
	public static List<java.sql.Date> getDateList(int yearId,int monthId) {
	//Date Heading
	Calendar fromCal = Calendar.getInstance();
	Calendar toCal = Calendar.getInstance();

	 int year = yearId;
	 int month = (monthId-1);
	 int date = 1;
  
	 fromCal.set(year, month, date);	 
	 int maxDay = fromCal.getActualMaximum(fromCal.DAY_OF_MONTH);
	 toCal.set(year, month, maxDay);	
	
	long dateDiff = (toCal.getTimeInMillis() - fromCal.getTimeInMillis())/1000;
	
	dateDiff = dateDiff/(24*60*60);			
	
	List<java.sql.Date> headingDates = new ArrayList<java.sql.Date>();	
		
	headingDates.add(new java.sql.Date(fromCal.getTimeInMillis()));
	
	int k=1;
	
		while(k <= dateDiff) {
			k++;				
			fromCal.add(Calendar.DATE,1);
			headingDates.add(new java.sql.Date(fromCal.getTimeInMillis()));
		}
		for (Date date2 : headingDates) {
			//System.out.println("date.."+date2);
		}
	return headingDates;
	}
}
