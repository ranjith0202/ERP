package com.xaria.lionerp.model;

import java.io.Serializable;




public class Uom implements Serializable{

	private static final long serialVersionUID = 1L;

	private Long uomId;
	private String uomCode;
	private String uomName;
	private Character uomStatus;
	private Long companyId;
	protected RecordModifier recordModifier;
	
	
	
	public Long getUomId() {
		return uomId;
	}
	public void setUomId(Long uomId) {
		this.uomId = uomId;
	}
	public String getUomCode() {
		return uomCode;
	}
	public void setUomCode(String uomCode) {
		if (null != uomCode) {
		this.uomCode = uomCode.toUpperCase();
	}else{
		this.uomCode = null;
	  }
	}
	public String getUomName() {
		return uomName;
	}
	public void setUomName(String uomName) {
		if (null != uomName) {
		this.uomName = uomName.toUpperCase();
	}else{
		this.uomName = null;
	   }
	}
	public Character getUomStatus() {
		return uomStatus;
	}
	public void setUomStatus(Character uomStatus) {
		this.uomStatus = uomStatus;
	}
	public RecordModifier getRecordModifier() {
		return recordModifier;
	}
	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}
	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}
}