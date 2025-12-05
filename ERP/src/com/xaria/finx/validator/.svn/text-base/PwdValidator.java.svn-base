package com.xaria.finx.validator;

import org.apache.log4j.Logger;
import org.springframework.validation.Validator;



public abstract  class PwdValidator implements Validator {
	public  static Logger _log = Logger.getLogger(PwdValidator.class);
	private static String reservedCharUsageMsg=null;

	public String mandatoryCheckOnly(Object value) { 
		 
		if(null == value || value.equals("")) {
			return "Common.mandatoryField";
		} 
		
		return null;
	}
	
	public static String passwordCheck(String value,boolean ismandatory,boolean minLengCheck,long minLength,boolean specCharReq,boolean numberReq
			,boolean alphaReq,boolean upperCaseReq,boolean lowerCaseReq,boolean userPwdCheck,String userName,String newPassword) {
		
		
		if(null!=reservedSymbolCheck(value)) {
			return reservedCharUsageMsg;
		}
		
		if(ismandatory){
			if(null==value || value.equals("")) {
				
				
				return "Common.mandatoryField";
			}
		}
		
		
		
		if(null!=value && !value.equals("")){
			int len = value.length();			
			
			boolean speCharRe=Boolean.TRUE;
			boolean numRe=Boolean.TRUE;
			boolean alphaRe=Boolean.TRUE;
			boolean upperRe=Boolean.TRUE;
			boolean lowerRe=Boolean.TRUE;
			int num=0, alpha=0,speChar=0,upper=0,lower=0;
			
			if(minLengCheck){
				if(len < minLength){
					return "Common.shouldBeMinLength";
				}
			}
			
			/*if(len > 5){
				return "Common.shouldBeMaxLength";
			}*/
			
			if(specCharReq){
			char asc = ' ';
			for(int i = 0; i < len; i++) {
				asc = value.charAt(i);
				/*if( ( (c > 47 && c < 58) || (c > 64 && c < 91) || (c > 96 && c < 123) || (c == 95) ||
						(c == 45) || (c==63) || (c==33)|| (c==43)||(c > 34 && c < 39) ||(c==42)||(c==94)||(c==64) )) {*/
				if( !( (asc>=48 && asc<=57)  || (asc>=65 && asc<=90) || 
						(asc>=97 && asc<=122) || (asc==32) || (asc==45) || (asc==95) )) {
					speChar+=1;
				}
			}
			
				if(speChar == 0){
					return "Common.specialCharRequired";
				}
			}
			
			if(numberReq){
				char asc = ' ';
				for(int i = 0; i < len; i++) {
					asc = value.charAt(i);
					
					if((asc >= 48 && asc <= 57)) {
						num+=1;
					}
				}
	
					if(num == 0){					
						return "Common.numberRequired";
					}
				}
			
			if(alphaReq){
				char asc = ' ';
				for(int i = 0; i < len; i++) {
					asc = value.charAt(i);
					
					if((asc >= 65 && asc <= 90) || (asc >= 97 && asc <= 172)) {
						alpha+=1;
					}
				}
	
					if(alpha == 0){					
						return "Common.alphaRequired";
					}
				}
			
			if(upperCaseReq){
				char asc = ' ';
				for(int i = 0; i < len; i++) {
					asc = value.charAt(i);
					
					if(asc >= 65 && asc <= 90)  {
						upper+=1;
					}
				}
	
					if(upper == 0){					
						return "Common.upperRequired";
					}
				}
			
			if(lowerCaseReq){
				char asc = ' ';
				for(int i = 0; i < len; i++) {
					asc = value.charAt(i);
					
					if(asc >= 97 && asc <= 172)  {
						lower+=1;
					}
				}
	
					if(lower == 0){					
						return "Common.lowerRequired";
					}
				}
			if(userPwdCheck){				
	
					if((newPassword.toLowerCase()).contains(userName.toLowerCase())){					
						return "Common.pwdCheck";
					}
				}
		}
			return null;
	}
	
	
	public static String reservedSymbolCheck(String value)	{
		reservedCharUsageMsg=null;
		 
			if(null!=value && !(value.equals(""))) {
				int asc;
				for (int i = 0; i<value.length();i++) {
					asc = value.charAt(i);
					if((asc==39) || (asc==62)|| (asc==60) || (asc==38) || (asc==34)) {
						reservedCharUsageMsg= "Common.reservedCharErrMsg";
					}
				}
			}
		
		return reservedCharUsageMsg;
		
	}
}
