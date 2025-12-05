package com.xaria.lionerp.lookup.bean;

/**
 * 
 * @author murugavel
 *
 */

public class PurchaseReqLookupBean {

	private Long prId;
	private String prNo;
	private Character prStatus;
	private String departmentName;

	public PurchaseReqLookupBean(Long prId, String prNo, Character prStatus,String departmentName) {
		this.prId = prId;
		this.prNo = prNo;
		this.prStatus = prStatus;
		this.departmentName = departmentName;

	}
	public Long getPrId() {
		return prId;
	}

	public void setPrId(Long prId) {
		this.prId = prId;
	}

	public String getPrNo() {
		return prNo;
	}

	public void setPrNo(String prNo) {
		this.prNo = prNo;
	}

	public Character getPrStatus() {
		return prStatus;
	}

	public void setPrStatus(Character prStatus) {
		this.prStatus = prStatus;
	}
	
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

}
