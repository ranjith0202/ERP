package com.xaria.finx.model;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 
 * @author Venkatesh 
 *
 */

public class ResetPassword implements Serializable {

	private static final long serialVersionUID = 1L;	
	private Long userId; 
	private String userName;	
	private String newPassword;
	private String confirmPassword;
	private String companyId;
	private Timestamp lastPwdReset;
	private String newPasswordErr = null;
	private String confirmPasswordErr = null;
		
	private String newPasswordTemp;
	private String confirmPasswordTemp;
	
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getNewPassword() {
		return newPassword;
	}
	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
	public String getConfirmPassword() {
		return confirmPassword;
	}
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}
	public String getCompanyId() {
		return companyId;
	}
	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}
	public Timestamp getLastPwdReset() {
		return lastPwdReset;
	}
	public void setLastPwdReset(Timestamp lastPwdReset) {
		if (null != lastPwdReset) {
			this.lastPwdReset = lastPwdReset;
		} else {
			this.lastPwdReset = null;
		}
	}
	public String getNewPasswordErr() {
		return newPasswordErr;
	}
	public void setNewPasswordErr(String newPasswordErr) {
		if (null != newPasswordErr) {
			this.newPasswordErr = newPasswordErr.trim();
		} else {
			this.newPasswordErr = null;
		}
	}
	public String getConfirmPasswordErr() {
		return confirmPasswordErr;
	}
	public void setConfirmPasswordErr(String confirmPasswordErr) {
		if (null != confirmPasswordErr) {
			this.confirmPasswordErr = confirmPasswordErr.trim();
		} else {
			this.confirmPasswordErr = null;
		}
	}	
	public String getNewPasswordTemp() {
		return newPasswordTemp;
	}
	public void setNewPasswordTemp(String newPasswordTemp) {
		this.newPasswordTemp = newPasswordTemp;
	}
	public String getConfirmPasswordTemp() {
		return confirmPasswordTemp;
	}
	public void setConfirmPasswordTemp(String confirmPasswordTemp) {
		this.confirmPasswordTemp = confirmPasswordTemp;
	}
	
}
