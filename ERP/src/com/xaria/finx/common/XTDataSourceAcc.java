package com.xaria.finx.common;

import java.io.IOException;

import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;

/**
 * 
 * @author Gunasekaran
 *
 */
public class XTDataSourceAcc extends org.apache.commons.dbcp.BasicDataSource { 
 
	public XTDataSourceAcc() {
		super();
	} 
	
	public synchronized  void setPassword(String password) {   
		this.password = decode(password);  
	} 
	 
	private static String decode(String decode) {
		BASE64Decoder decoder = new BASE64Decoder();
		try {
			decode = new String(decoder.decodeBuffer(decode));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return decode;
	}
	
	
	private static String encode(String decode)  {
		BASE64Encoder decoder = new BASE64Encoder();
		try {
			decode = new String(decoder.encode(decode.getBytes()));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return decode;
	}
	
	

	 


}