package com.xaria.finx.model;


import java.io.Serializable;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class RecordModifier implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8051109021233822962L;
	Long createdBy;
	Long modifiedBy;
	Long approvedBy;
	Timestamp createdTime;
	Timestamp modifiedTime;
	Timestamp approvedTime;
	
	String createdTimeStr;
	String modifiedTimeStr;
	String createdByStr;
	String modifiedByStr;
	String approvedByStr;
	String approvedTimeStr;
	
	Character transStatus;
	
	
	public void setCreatedDate(Long createdTime) {
		this.createdTime = new Timestamp(createdTime);
	}
	
	public void setmodifiedDate(Long modifiedTime) {
		this.modifiedTime = new Timestamp(modifiedTime);
	}
	
	
	public String getCreatedTimeStr() {
		return createdTimeStr;
	}
	public void setCreatedTimeStr(String createdTimeStr) throws Exception {
		if (null != createdTimeStr) {			
			this.createdTimeStr = createdTimeStr.trim();
		} else {
			this.createdTimeStr = null;
		}
	}
	
	public String getModifiedTimeStr() {
		return modifiedTimeStr;
	}


	public void setModifiedTimeStr(String modifiedTimeStr) throws ParseException {
		if (null != modifiedTimeStr) {
			this.modifiedTimeStr = modifiedTimeStr.trim();
		} else {
			this.modifiedTimeStr = null;
		}
	}


	/**
	 * @return the createdBy
	 */
	public Long getCreatedBy() {
		return createdBy;
	}
	/**
	 * @param createdBy the createdBy to set
	 */
	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	/**
	 * @return the modifiedBy
	 */
	public Long getModifiedBy() {
		return modifiedBy;
	}
	/**
	 * @param modifiedBy the modifiedBy to set
	 */
	public void setModifiedBy(Long modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	/**
	 * @return the createdTime
	 */
	public Timestamp getCreatedTime() {
		return createdTime;
	}
	/**
	 * @param createdTime the createdTime to set
	 */
	public void setCreatedTime(Timestamp createdTime) {
		this.createdTime = createdTime;
	}
	/**
	 * @return the modifiedTime
	 */
	public Timestamp getModifiedTime() {
		return modifiedTime;
	}
	/**
	 * @param modifiedTime the modifiedTime to set
	 */
	public void setModifiedTime(Timestamp modifiedTime) {
		this.modifiedTime = modifiedTime;
	}
	public Long getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(Long approvedBy) {
		this.approvedBy = approvedBy;
	}
	public Timestamp getApprovedTime() {
		return approvedTime;
	}
	public void setApprovedTime(Timestamp approvedTime) {
		this.approvedTime = approvedTime;
	}
	public Character getTransStatus() {
		return transStatus;
	}
	public void setTransStatus(Character transStatus) {
		this.transStatus = transStatus;
	}

	public String getCreatedByStr() {
		return createdByStr;
	}

	public void setCreatedByStr(String createdByStr) {
		this.createdByStr = createdByStr;
	}

	public String getModifiedByStr() {
		return modifiedByStr;
	}

	public void setModifiedByStr(String modifiedByStr) {
		this.modifiedByStr = modifiedByStr;
	}

	public String getApprovedByStr() {
		return approvedByStr;
	}

	public void setApprovedByStr(String approvedByStr) {
		this.approvedByStr = approvedByStr;
	}

	public String getApprovedTimeStr() {
		return approvedTimeStr;
	}

	public void setApprovedTimeStr(String approvedTimeStr) {
		this.approvedTimeStr = approvedTimeStr;
	}

}
