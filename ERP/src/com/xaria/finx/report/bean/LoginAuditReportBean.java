package com.xaria.finx.report.bean;



import java.io.Serializable;
import java.sql.Date;

/**
 * 
 * @author Prabhu
 *
 */

public class LoginAuditReportBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Long userId; 
	private String fromDateString;
	private Date fromDate;
	private String toDateString;
	private Date toDate;
	private String userName;
	private String loginTime;
	private String logoutTime; 
	private String oprType; 
	private String ipAddress;  

	
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		if (null != ipAddress) {
			this.ipAddress = ipAddress.trim();
		} else {
			this.ipAddress = null;
		}
	}

	public String getOprType() {
		return oprType;
	}

	public void setOprType(String oprType) {
		if (null != oprType) {
			this.oprType = oprType.trim();
		} else {
			this.oprType = null;
		}
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

 
	public String getFromDateString() {
		return fromDateString;
	}

	public void setFromDateString(String fromDateString) {
		if (null != fromDateString) {
			this.fromDateString = fromDateString.trim();
		} else {
			this.fromDateString = null;
		}
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		if (null != fromDate) {
			this.fromDate = fromDate;
		} else {
			this.fromDate = null;
		}
	}

	public String getToDateString() {
		return toDateString;
	}

	public void setToDateString(String toDateString) {
		if (null != toDateString) {
			this.toDateString = toDateString;
		} else {
			this.toDateString = null;
		}
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		if (null != toDate) {
			this.toDate = toDate;
		} else {
			this.toDate = null;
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

	public String getLoginTime() {
		return loginTime;
	}

	public void setLoginTime(String loginTime) {
		if (null != loginTime) {
			this.loginTime = loginTime.trim();
		} else {
			this.loginTime = null;
		}
	}

	public String getLogoutTime() {
		return logoutTime;
	}

	public void setLogoutTime(String logoutTime) {
		if (null != logoutTime) {
			this.logoutTime = logoutTime.trim();
		} else {
			this.logoutTime = null;
		}
	}

	 
	


}
