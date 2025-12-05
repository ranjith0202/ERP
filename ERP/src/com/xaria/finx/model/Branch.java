package com.xaria.finx.model;

import java.io.Serializable;
import java.util.Date;
 



/**
 * 
 * @author Thamizh J
 *
 */

public class Branch implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long branchId;
	private String branchCode;
	private String branchName;
	private String address1;
	private String address2;
	private String address3;
	private String pinCode;
	private String phoneNumber;
	private String faxNumber;
	private String smsoBranchCode;
	private String emailId;
	private Integer status;
	private Long accBranchCode;
	private Date dayClosedDate;
	private Boolean daycloseLabel;
	
	
	protected RecordModifier recordModifier;

	public Long getBranchId() {
		return branchId;
	}

	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode.trim();
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName.trim();
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1.trim();
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2.trim();
	}

	public String getAddress3() {
		return address3;
	}

	public void setAddress3(String address3) {
		this.address3 = address3.trim();
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode.trim();
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber.trim();
	}

	public String getFaxNumber() {
		return faxNumber;
	}

	public void setFaxNumber(String faxNumber) {
		this.faxNumber = faxNumber.trim();
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId.trim();
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}

	public static long getSerialVersionUID() {
		return serialVersionUID;
	}

	public String getSmsoBranchCode() {
		return smsoBranchCode;
	}

	public void setSmsoBranchCode(String smsoBranchCode) {
		this.smsoBranchCode = smsoBranchCode;
	}

	public Long getAccBranchCode() {
		return accBranchCode;
	}

	public void setAccBranchCode(Long accBranchCode) {
		this.accBranchCode = accBranchCode;
	}

	public Date getDayClosedDate() {
		return dayClosedDate;
	}

	public void setDayClosedDate(Date dayClosedDate) {
		this.dayClosedDate = dayClosedDate;
	}

	public Boolean getDaycloseLabel() {
		return daycloseLabel;
	}

	public void setDaycloseLabel(Boolean daycloseLabel) {
		this.daycloseLabel = daycloseLabel;
	}
}