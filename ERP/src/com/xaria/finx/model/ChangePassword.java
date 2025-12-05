package com.xaria.finx.model;

import java.io.Serializable;
import java.util.List;
/**
 * 
 * @author Venkatesh
 *
 */
public class ChangePassword implements Serializable {

	private static final long serialVersionUID = 1L;
	private String oldPassword;
	private String newPassword;
	private String confirmPassword;
	private String newPasswordErr = null;
	private String confirmPasswordErr = null;
	private Long userId;
	
	private String oldPasswordTemp;
	private String newPasswordTemp;
	private String confirmPasswordTemp;
	private List<String> passwordMsgList ;
	
	public String getOldPassword() {
		return oldPassword;
	}
	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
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
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		if (null != userId) {
			this.userId = userId;
		} else {
			this.userId = null;
		}
	}
	public String getOldPasswordTemp() {
		return oldPasswordTemp;
	}
	public void setOldPasswordTemp(String oldPasswordTemp) {
		this.oldPasswordTemp = oldPasswordTemp;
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
	public List<String> getPasswordMsgList() {
		return passwordMsgList;
	}
	public void setPasswordMsgList(List<String> passwordMsgList) {
		this.passwordMsgList = passwordMsgList;
	}
	
	

}
