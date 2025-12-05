package com.xaria.finx.common;

import java.sql.Date;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.sql.DataSource;

import org.apache.velocity.Template;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ResourceBundleMessageSource;

import com.xaria.finx.bean.BroadCast;

/**
 * 
 * @author Guna
 *
 */

public class Application {

	public static ResourceBundleMessageSource messageBundle;	
	public static ResourceBundleMessageSource applicationBundle;
	public static ResourceBundleMessageSource displayBundle;
	
	public static ServletContext _ServletContext; 
	public static String FINX_HOME; 
	
	public static ApplicationContext _ApplicationContext;
	
	public static DataSource datasource = null;

	public static Template VM_Template = null;
	public static Template VM_Master_Report_Template = null;  
	public static BroadCast broadCast = null;	
	public static String APPLICATION_CONFIG_MODE;	
	public static String EMPLOYEE_PHOTO_PATH ;
	public static String NO_PHOTO_IMAGE_PATH ;
	public static String EMPLOYEE_PHOTO_FOLDER ="employee_photo";
	public static String SD_PHOTO_PATH ;
	public static String SD_PHOTO_FOLDER ="sd_photo";
	public static String FD_PHOTO_PATH;
	public static String FD_PHOTO_FOLDER ="fd_photo";
	public static String CD_PHOTO_PATH;
	public static String CD_PHOTO_FOLDER ="cd_photo";
	public static String FLEXI_PHOTO_PATH;
	public static String FLEXI_PHOTO_FOLDER ="flexi_photo";
	public static String RD_PHOTO_PATH;
	public static String RD_PHOTO_FOLDER ="rd_photo";
	public static String LO_PHOTO_PATH;
	public static String LO_PHOTO_FOLDER ="lo_photo";
	public static String EMI_PHOTO_PATH;
	public static String EMI_PHOTO_FOLDER ="emi_photo";
	//public static Date applicationDate;
	//public static String applicationDateString;
	public static String RTGS_SENDER_NAME;
	public static Float appMinimumIntPer = null;
	public static Float JWL_COMP_INT_EXT_PER = 3f;
	public static Float LOAN_INT_EXT_PER = 2f;
	public static Integer JWL_INT_MOVING_DATE = 10;
	public static Integer JWL_MIN_INT_DAYS = 15;
	public static Float JWL_SERVICE_CHAR_PERC = 0f;//0.56
	public static Double CHEQUE_MIN_ELIG_AMT = 20001d;
	public static Double JWL_MAX_AMT = 1500000d;
	public static Float SENIOR_INT_PER = 0.5f;
	public static Double SENIOR_MIN_INT_AMT = 10000d;
	public static Float RETIRED_STAFF_INT_AMT = 2.5f;
	public static Double SD_EMP_MIN_BAL = 10d;
	public static Float SD_EMP_EXTRA_INT = 1f;
	public static Float EMP_INT_EXTRA_PER = 1f;
	public static Float ASSOCIATION_INT_EXTRA_PER = 1f;
	public static Double LOC_DISCOUNT_PER = 50d;
	public static Double SENIOR_AGE = 58d;
	public static Double FD_EMP_INT_MAX_AMT = 50000d;
	public static Double SD_MIN_BAL_AMT;
	public static Integer EMP_EDU_MAX_MONTHS = 108;
	public static Integer EMP_FEST_ADV_MAX_MONTHS = 10;
	public static Integer EMP_FEST_ADV_DED_FROM_MONTH = 0;//January-0
	
	
	public static Integer APP_CUR_MONTH = null;
	public static Integer APP_CUR_YEAR = null;
	public static Long APP_CUR_MONTH_DAYS = null;
	public static Long APP_CUR_MONTH_YEAR_ID = null;
	
	
	public static Float EMP_EMI_ELIG_PER = 70f;
	
	public static Long SOCIETY_LOAN_SD_ACCT_ID = 2771l;
	public static String SOCIETY_LOAN_SD_ACCT_NO = "12302";
	public static Long MEDICAL_AID_MONTHS = 3l;
	
	public static Map<Long,String> userSessionMap;
	public static String UPLOAD_PATH;
	public static String UPLOAD_PATH_FOLDER ="upload_xl";
	public static String UPLOAD_ALLOW_EXT;
	
	public static String CONT_FUND_SD_NO = "12302";
	public static String BOOK_FUND_SD_NO = "2727";
	public static String AVATAR_FUND_SD_NO = "11938";
	public static Double JWL_MARKET_VALUE = 2300.00;
	public static Boolean ADJ_HOME_BRANCH_SD_ONLY = Boolean.TRUE;//
	
	//maturity covering letter
	public static Double FD_ONE_YEAR_INT = 9.5d;
	public static Double CD_ONE_YEAR_INT = 10.5d;
	public static Double SIX_MONTH_INT = 8.5d;
	public static Double SIN_DEP_AMT = 10000d;
	
	public static Integer JWL_AUCTION_RETURN =0;//1-ON , 0-OFF
	
	//Loan Preclose charge calculation Flag for FDL,CDL,RDL,JWL
	public static Boolean LOAN_PRECLOSE_FLAG=Boolean.TRUE;
	
	
	public static String DB_NAME = "finx";
	public static String DB_USER_NAME = "finx";
	public static String DB_PWD = "finx01";
	public static String DB_PATH = "/home/xaria02/xaria02/DB_BAKUP/";
	
	//Single Share Rate
	public static Long ONE_SHARE_AMT=10l;
	
	public static Float EXCISE_DUTY=12.5f;
	public static Float CST=2f;
	public static Float VAT=5f;
	public static Float VAT2=14.5f;
 }
