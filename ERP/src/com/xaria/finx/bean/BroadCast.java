package com.xaria.finx.bean;


/**
 * 
 * @author Guna
 *
 */

public class BroadCast  {
 
	private Character broadCastStatus;
	private String message;
	
	public BroadCast() {
		// TODO Auto-generated constructor stub
	}
	
	public BroadCast(Character broadCastStatus,String message) {
		this.broadCastStatus = broadCastStatus ; 
		this.message = message.trim();
	}
	
	public Character getBroadCastStatus() {
		return broadCastStatus;
	}
	public void setBroadCastStatus(Character broadCastStatus) {
		 
			this.broadCastStatus = broadCastStatus ; 
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		if (null != message) {
			this.message = message.trim();
		} else {
			this.message = null;
		}
	}
	 
    
}
