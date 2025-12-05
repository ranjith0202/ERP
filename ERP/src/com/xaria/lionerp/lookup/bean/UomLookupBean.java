package com.xaria.lionerp.lookup.bean;

public class UomLookupBean {

	private java.lang.Long uomId;
	private String uomCode;
	private String uomName;
	private Character uomStatus;

	public UomLookupBean(Long uomId,String uomCode,String uomName,Character uomStatus ){
		this.uomId=uomId;
		this.uomCode=uomCode;
		this.uomName=uomName;
		this.uomStatus=uomStatus;
	}

	public java.lang.Long getUomId() {
		return uomId;
	}

	public void setUomId(java.lang.Long uomId) {
		this.uomId = uomId;
	}

	public String getUomCode() {
		return uomCode;
	}

	public void setUomCode(String uomCode) {
		this.uomCode = uomCode;
	}

	public String getUomName() {
		return uomName;
	}

	public void setUomName(String uomName) {
		this.uomName = uomName;
	}

	public Character getUomStatus() {
		return uomStatus;
	}

	public void setUomStatus(Character uomStatus) {
		this.uomStatus = uomStatus;
	}
}

	
