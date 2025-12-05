package com.xaria.lionerp.model;

import java.io.Serializable;
 



/**
 * 
 * @author Inba
 *
 */

public class BranchMaster implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long branchId;
	private String branchCode;
	private String branchName;
	private String address1;
	private String address2;
	private String city;
	private String country;
	private String state;
	private String pinCode;
	private String phoneNumber1;
	private String phoneNumber2;
	private String faxNumber;
	private String emailId;
	private Integer status;
	private Long companyId;
	
	protected Company companyObj;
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
		if(branchCode != null){
		this.branchCode = branchCode.trim().toUpperCase();
	}else{
		this.branchCode = null;
		}
	}
	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		if(branchName != null){
		this.branchName = branchName.trim().toUpperCase();
	}else{
		this.branchName = null;
		}
	}
	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		if(null != address1){
		this.address1 = address1.trim().toUpperCase();
	}else{
		this.address1 = null;
	    }
	}
	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
	 if(null != address2){
	    this.address2 = address2.trim().toUpperCase();
		}else{
		this.address2 = null;
	   }
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		 if(null != pinCode){
		this.pinCode = pinCode.trim();
	}else{
		this.pinCode = null;
		}
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		 if(null != city){
		this.city = city.trim().toUpperCase();
	}else{
		this.city = null;
    	}
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPhoneNumber1() {
		return phoneNumber1;
	}

	public void setPhoneNumber1(String phoneNumber1) {
		this.phoneNumber1 = phoneNumber1;
	}

	public String getPhoneNumber2() {
		return phoneNumber2;
	}

	public void setPhoneNumber2(String phoneNumber2) {
		this.phoneNumber2 = phoneNumber2;
	}

	public String getFaxNumber() {
		return faxNumber;
	}

	public void setFaxNumber(String faxNumber) {
		if(null != faxNumber){
		this.faxNumber = faxNumber.trim();
	}else{
		this.faxNumber = null;
	   }
   }

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		if(null !=emailId){
		this.emailId = emailId.trim();
	}else{
		this.emailId = null;
	  }
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public java.lang.Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(java.lang.Long companyId) {
		this.companyId = companyId;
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

	public Company getCompanyObj() {
		return companyObj;
	}

	public void setCompanyObj(Company companyObj) {
		this.companyObj = companyObj;
	}

}