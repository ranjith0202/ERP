package com.xaria.finx.util;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;

import com.xaria.finx.common.Application;

/**
 *
 * @author Sitrarasan
 *
 */
public class HelperHR {
	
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
	
	public Double getEmpEmiEligAmt(Long empId,Connection _Connection) throws Exception {
		double empEmiEligAmt = 0;
		
		PreparedStatement pstEmpSalPack = null;
		ResultSet rsEmpSalPack = null;
		try {
			
			String qryEmpSalPack = "select last_net_salary,total_emi_amt from hr_emp_sal_package where emp_salary_id=?";
			pstEmpSalPack = _Connection.prepareStatement(qryEmpSalPack);
			pstEmpSalPack.setLong(1,empId);
			rsEmpSalPack = pstEmpSalPack.executeQuery();
			
			if(rsEmpSalPack.next()) {
				empEmiEligAmt = rsEmpSalPack.getDouble("last_net_salary")*Application.EMP_EMI_ELIG_PER/100; 
				empEmiEligAmt = empEmiEligAmt - rsEmpSalPack.getDouble("total_emi_amt");
			}
			rsEmpSalPack.close();
			pstEmpSalPack.close();
			
		} catch (Exception e) {
			
			if(rsEmpSalPack != null) {
				rsEmpSalPack.close();
			}
			if(pstEmpSalPack != null) {
				pstEmpSalPack.close();
			}
			throw e;
		}
		
		
		return Math.floor(empEmiEligAmt);
	}
	
	
	public static String getEmpDeparmentName(Long empDepId,Connection _Connection) throws Exception {
		String departName="";
		PreparedStatement pstEmpDepName = null;
		ResultSet rsEmpDepName = null;
		
		try {
			String qryEmpDepName = "select department_name_eng from hr_department_master where department_id=?";
			pstEmpDepName = _Connection.prepareStatement(qryEmpDepName);
			pstEmpDepName.setLong(1,empDepId);
			rsEmpDepName = pstEmpDepName.executeQuery();
			
			if(rsEmpDepName.next()) {
				departName = rsEmpDepName.getString("department_name_eng"); 
			}
			rsEmpDepName.close();
			pstEmpDepName.close();
			
		} catch (Exception e) {
			
			if(null != rsEmpDepName) {
				rsEmpDepName.close();
			}
			if(null != pstEmpDepName) {
				pstEmpDepName.close();
			}
			
			throw e;
		}
		return departName;
	}
	
	public static String getEmpDesigName(Long empDesigId,Connection _Connection) throws Exception {
		String desigName="";
		PreparedStatement pstEmpDesigName = null;
		ResultSet rsEmpDesigName = null;
		
		try {
			String qryEmpDesigName = "select desig_name_eng from hr_designation_master where desig_id=?";
			pstEmpDesigName = _Connection.prepareStatement(qryEmpDesigName);
			pstEmpDesigName.setLong(1,empDesigId);
			rsEmpDesigName = pstEmpDesigName.executeQuery();
			
			if(rsEmpDesigName.next()) {
				desigName = rsEmpDesigName.getString("desig_name_eng"); 
			}
			rsEmpDesigName.close();
			pstEmpDesigName.close();
			
		} catch (Exception e) {
			
			if(null != rsEmpDesigName) {
				rsEmpDesigName.close();
			}
			if(null != pstEmpDesigName) {
				pstEmpDesigName.close();
			}
			
			throw e;
		}
		
		return desigName;
	}
	
	public static String getEmployeeName(Long empId,Connection _Connection) throws Exception {
		String empName="";
		PreparedStatement pstEmpName = null;
		ResultSet rsEmpName = null;
		
		try {
			String qryEmpName = "select emp_first_name_eng from hr_emp_master where emp_id=?";
			pstEmpName = _Connection.prepareStatement(qryEmpName);
			pstEmpName.setLong(1,empId);
			rsEmpName = pstEmpName.executeQuery();
			
			if(rsEmpName.next()) {
				empName = rsEmpName.getString("emp_first_name_eng"); 
			}
			rsEmpName.close();
			pstEmpName.close();
			
		} catch (Exception e) {
			
			if(null != rsEmpName) {
				rsEmpName.close();
			}
			if(null != pstEmpName) {
				pstEmpName.close();
			}
			
			throw e;
		}
		return empName;
	}
	
	/**
	 * Method getSalaryWithAllowance
	 * @param salaryType
	 * @param allowance
	 * @param basicSalary
	 * @param currencyFraction
	 * @return
	 * @throws Exception
	 */
	public static Double getSalaryWithAllowance(Character salaryType,Double allowance,
			Double basicSalary,Integer currencyFraction) throws Exception {
		
		Double finalAmount =0.0;
		
		if(salaryType.equals('P')) {
	 	   Double percentage = Double.valueOf(allowance.toString());
	 	   Double alloAmt =  basicSalary * (percentage/100);
	 	   finalAmount = alloAmt;
	 	 } else {
	 	   finalAmount = allowance;
	    }
		
		Double expRoundedAmount=Double.valueOf(getRoundedAmount(finalAmount));
		return expRoundedAmount;
	}
	
	/**
	 * Method getSalaryWithDetection
	 * @param salaryType
	 * @param detection
	 * @param basicSalary
	 * @param detectBasis
	 * @param totAllowance
	 * @param currencyFraction
	 * @return
	 * @throws Exception
	 */
	public static Double getSalaryWithDetection(Character salaryType,Double detection,Double basicSalary,
			Character detectBasis,Double totAllowance,Integer currencyFraction) throws Exception {
		
		Double finalAmount =0.0;
		
		if(salaryType.equals('P')) {			
			if(detectBasis.equals('B')) {			
		 	   Double detectAmt = Double.valueOf(detection.toString());
		 	   Double alloAmt =  basicSalary * (detectAmt/100);
		 	   finalAmount = alloAmt;
			} else if(detectBasis.equals('A')) {
				 Double detectAmt = Double.valueOf(detection.toString());
				 Double totAllowancBasic = totAllowance + basicSalary;
				 Double persentAmt = totAllowancBasic * (detectAmt/100);
				 finalAmount = persentAmt;
			} else {
			 	   Double detectAmt = Double.valueOf(detection.toString());
			 	   Double alloAmt =  basicSalary * (detectAmt/100);
			 	   finalAmount = alloAmt;
			}
	 	} else {
	 		finalAmount = detection;
	    }
		
		Double expRoundedAmount=Double.valueOf(getRoundedAmount(finalAmount));
		
		return expRoundedAmount;
	}
	
	
	/**
	 * Method timeAdditionOnly
	 * @param returnTime
	 * @param time
	 * @return
	 * @throws Exception
	 */
	public static String timeAdditionOnly(String returnTime,String time) throws Exception {

		String[] timeAr=returnTime.split(":");		
		int returnTimeHrs=Integer.parseInt(timeAr[0]);
		int returnTimeMins=Integer.parseInt(timeAr[1]);		
		timeAr=time.split(":");
		int timeHrs=Integer.parseInt(timeAr[0]);
		int timeMins=Integer.parseInt(timeAr[1]);		
		int hr=00, min=00;		
		String hrStr="00",minStr="00";
		hr=returnTimeHrs+timeHrs;
		min=returnTimeMins+timeMins;
		
		if(min>=60) {			
			if(min>=120) {
				hr=hr+2;
				min=(min%60);
			} else {
				hr=hr+1;
				min=(min%60);
			}			
		}
		hrStr=String.valueOf(hr);
		minStr=String.valueOf(min);
		if(hr<10){
			hrStr="0"+hr;
		}
		if(min<10){
			minStr="0"+min;
		}
		return (hrStr+":"+minStr);
	}
	
 }
