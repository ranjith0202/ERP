package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;

/**
 * 
 * @author User
 *
 */
public class PICourierStatusDtl implements Serializable {

	private static final long serialVersionUID = 1L;
	

	//for View
	
	private Integer sNo;
	private String grnNo;
	private String grnDateStr;
	private String supplierName;
	private String invRefNo;
	private String invDateStr;
	private Double invAmount;
	private String invCopy;
	private String remarks;
	private Long grnCourierStatus2;
	private String grnCourierDate;
	private Long purInvId;
	private String courierDateStr;
	private Date courierDate;
	
	
	public Long getGrnCourierStatus2() {
		return grnCourierStatus2;
	}
	public void setGrnCourierStatus2(Long grnCourierStatus2) {
		this.grnCourierStatus2 = grnCourierStatus2;
	}
	public Integer getsNo() {
		return sNo;
	}
	public void setsNo(Integer sNo) {
		this.sNo = sNo;
	}
	public String getGrnNo() {
		return grnNo;
	}
	public void setGrnNo(String grnNo) {
		this.grnNo = grnNo;
	}
	public String getGrnDateStr() {
		return grnDateStr;
	}
	public void setGrnDateStr(String grnDateStr) {
		this.grnDateStr = grnDateStr;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public String getInvRefNo() {
		return invRefNo;
	}
	public void setInvRefNo(String invRefNo) {
		this.invRefNo = invRefNo;
	}
	public String getInvDateStr() {
		return invDateStr;
	}
	public void setInvDateStr(String invDateStr) {
		this.invDateStr = invDateStr;
	}
	public Double getInvAmount() {
		return invAmount;
	}
	public void setInvAmount(Double invAmount) {
		this.invAmount = invAmount;
	}
	public String getInvCopy() {
		return invCopy;
	}
	public void setInvCopy(String invCopy) {
		this.invCopy = invCopy;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	public String getGrnCourierDate() {
		return grnCourierDate;
	}
	public void setGrnCourierDate(String grnCourierDate) {
		this.grnCourierDate = grnCourierDate;
	}

	public Long getPurInvId() {
		return purInvId;
	}
	public void setPurInvId(Long purInvId) {
		this.purInvId = purInvId;
	}
	public String getCourierDateStr() {
		return courierDateStr;
	}
	public void setCourierDateStr(String courierDateStr) {
		this.courierDateStr = courierDateStr;
	}
	public Date getCourierDate() {
		return courierDate;
	}
	public void setCourierDate(Date courierDate) {
		this.courierDate = courierDate;
	}
	
	
	
}