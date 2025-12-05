package com.xaria.finx.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import com.xaria.lionerp.model.BranchMaster;
import com.xaria.lionerp.model.Company;
/**
 * 
 * @author Satish	 
 *
 */

public class UserMaster implements Serializable{
	private static  final long serialVersionUID = 1L;
	private Long userId;
	private String userName;
	private String password;
	private String cnPassword;
	private String shortName;
	private Character visitOnce;
	private String emailId;	
	private Timestamp lastLoginTime;
	private Integer status;
	private Long companyId;
	private Long homeBranch;
	private String homeBranchCode;
	private String homeBranchName;
	private Date lastPwdReset;
	private Character pwdStatus;
	private Character userType;
	private String passwordErr;
	//jsp-usage//
	private Long roleId;
	private Long oldRoleId;
	private String roleCode;
	private Long reasonForLock=0l;
	private String empCode;
	private Integer wrongAttmpt=0;
	private String remarks;
	private Integer currentStatus;
	
	protected RecordModifier recordModifier;  
	private Integer checkAllFlag;
	private Integer warehouseAllFlag;
	private RoleMaster roleObj;
	private BranchMaster branchObj;
	
	
	private String errMsgAllBranch = null;
	private String newPasswordTemp;
	private String confirmPasswordTemp;
	private Integer selectFlag;
	
	//use validation
	private Character oldUserType;
		
	public String getHomeBranchName() {
		return homeBranchName;
	}
	public void setHomeBranchName(String homeBranchName) {
		this.homeBranchName = homeBranchName;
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
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		if (null != userName) {
			this.userName = userName.trim();
		} else {
			this.userName = null;
		}
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		if (null != password) {
			this.password = password.trim();
		} else {
			this.password = null;
		}
	}
	public String getCnPassword() {
		return cnPassword;
	}
	public void setCnPassword(String cnPassword) {
		if (null != cnPassword) {
			this.cnPassword = cnPassword.trim();
		} else {
			this.cnPassword = null;
		}
	}
	public String getShortName() {
		return shortName;
	}
	public void setShortName(String shortName) {
		if (null != shortName) {
			this.shortName = shortName.trim();
		} else {
			this.shortName = null;
		}
	}
	
	public Character getVisitOnce() {
		return visitOnce;
	}
	public void setVisitOnce(Character visitOnce) {
		if (null != visitOnce) {
			this.visitOnce = visitOnce;
		} else {
			this.visitOnce = null;
		}
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		if (null != emailId) {
			this.emailId = emailId.trim();
		} else {
			this.emailId = null;
		}
	}
	public Timestamp getLastLoginTime() {
		return lastLoginTime;
	}
	public void setLastLoginTime(Timestamp lastLoginTime) {
		if (null != lastLoginTime) {
			this.lastLoginTime = lastLoginTime;
		} else {
			this.lastLoginTime = null;
		}
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		if (null != status) {
			this.status = status;
		} else {
			this.status = null;
		}
	}
	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		if (null != companyId) {
			this.companyId = companyId;
		} else {
			this.companyId = null;
		}
	}
	public RecordModifier getRecordModifier() {
		return recordModifier;
	}
	public void setRecordModifier(RecordModifier recordModifier) {
		if (null != recordModifier) {
			this.recordModifier = recordModifier;
		} else {
			this.recordModifier = null;
		}
	}
	
	public Integer getCheckAllFlag() {
		return checkAllFlag;
	}
	public void setCheckAllFlag(Integer checkAllFlag) {
		if (null != checkAllFlag) {
			this.checkAllFlag = checkAllFlag;
		} else {
			this.checkAllFlag = null;
		}
	}
	public Long getHomeBranch() {
		return homeBranch;
	}
	public void setHomeBranch(Long homeBranch) {
		if (null != homeBranch) {
			this.homeBranch = homeBranch;
		} else {
			this.homeBranch = null;
		}
	}
	public Long getRoleId() {
		return roleId;
	}
	public Long getReasonForLock() {
		return reasonForLock;
	}
	public void setReasonForLock(Long reasonForLock) {
		if (null != reasonForLock) {
			this.reasonForLock = reasonForLock;
		} else {
			this.reasonForLock = null;
		}
	}	
	public Date getLastPwdReset() {
		return lastPwdReset;
	}
	public void setLastPwdReset(Date lastPwdReset) {
		if (null != lastPwdReset) {
			this.lastPwdReset = lastPwdReset;
		} else {
			this.lastPwdReset = null;
		}
	}
	public Character getPwdStatus() {
		return pwdStatus;
	}
	public void setPwdStatus(Character pwdStatus) {
		if (null != pwdStatus) {
			this.pwdStatus = pwdStatus;
		} else {
			this.pwdStatus = null;
		}
	}
	public String getEmpCode() {
		return empCode;
	}
	public void setEmpCode(String empCode) {
		if (null != empCode) {
			this.empCode = empCode.trim();
		} else {
			this.empCode = null;
		}
	}
	public Integer getWrongAttmpt() {
		return wrongAttmpt;
	}
	public void setWrongAttmpt(Integer wrongAttmpt) {
		if (null != wrongAttmpt) {
			this.wrongAttmpt = wrongAttmpt;
		} else {
			this.wrongAttmpt = null;
		}
	}
	
	public Integer getWarehouseAllFlag() {
		return warehouseAllFlag;
	}
	public void setWarehouseAllFlag(Integer warehouseAllFlag) {
		if (null != warehouseAllFlag) {
			this.warehouseAllFlag = warehouseAllFlag;
		} else {
			this.warehouseAllFlag = null;
		}
	}
	public String getPasswordErr() {
		return passwordErr;
	}
	public void setPasswordErr(String passwordErr) {
		if (null != passwordErr) {
			this.passwordErr = passwordErr.trim();
		} else {
			this.passwordErr = null;
		}
	}
	public void setRoleId(Long roleId) {
		if (null != roleId) {
			this.roleId = roleId;
		} else {
			this.roleId = null;
		}
	}
	public Character getUserType() {
		return userType;
	}
	public void setUserType(Character userType) {
		if (null != userType) {
			this.userType = userType;
		} else {
			this.userType = null;
		}
	}
	public RoleMaster getRoleObj() {
		return roleObj;
	}
	public void setRoleObj(RoleMaster roleObj) {
		if (null != roleObj) {
			this.roleObj = roleObj;
		} else {
			this.roleObj = null;
		}
	}	
		
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Integer getCurrentStatus() {
		return currentStatus;
	}
	public void setCurrentStatus(Integer currentStatus) {
		this.currentStatus = currentStatus;
	}
	public String getRoleCode() {
		return roleCode;
	}
	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}
	public String getHomeBranchCode() {
		return homeBranchCode;
	}
	public void setHomeBranchCode(String homeBranchCode) {
		this.homeBranchCode = homeBranchCode;
	}
	public BranchMaster getBranchObj() {
		return branchObj;
	}
	public void setBranchObj(BranchMaster branchObj) {
		this.branchObj = branchObj;
	}
	public String getErrMsgAllBranch() {
		return errMsgAllBranch;
	}
	public void setErrMsgAllBranch(String errMsgAllBranch) {
		if (null != errMsgAllBranch) {
			this.errMsgAllBranch = errMsgAllBranch.trim();
		} else {
			this.errMsgAllBranch = null;
		}
	
	}
	public String getNewPasswordTemp() {
		return newPasswordTemp;
	}
	public void setNewPasswordTemp(String newPasswordTemp) {
		if (null != newPasswordTemp) {
			this.newPasswordTemp = newPasswordTemp.trim();
		} else {
			this.newPasswordTemp = null;
		}
	
	}
	public String getConfirmPasswordTemp() {
		return confirmPasswordTemp;
	}
	public void setConfirmPasswordTemp(String confirmPasswordTemp) {
		if (null != confirmPasswordTemp) {
			this.confirmPasswordTemp = confirmPasswordTemp.trim();
		} else {
			this.confirmPasswordTemp = null;
		}
	
	}
	public Integer getSelectFlag() {
		return selectFlag;
	}
	public void setSelectFlag(Integer selectFlag) {
		if (null != selectFlag) {
			this.selectFlag = selectFlag;
		} else {
			this.selectFlag = null;
		}
	
	}
	
	public Long getOldRoleId() {
		return oldRoleId;
	}
	public void setOldRoleId(Long oldRoleId) {
		if (null != oldRoleId) {
			this.oldRoleId = oldRoleId;
		} else {
			this.oldRoleId = null;
		}
	}
	public Character getOldUserType() {
		return oldUserType;
	}
	public void setOldUserType(Character oldUserType) {
		this.oldUserType = oldUserType;
	}
	
	
	
		
}
	