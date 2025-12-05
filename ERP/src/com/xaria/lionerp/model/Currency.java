package com.xaria.lionerp.model;

import java.io.Serializable;

/**
 * 
 * @author Vijay
 *
 */
public class Currency implements Serializable {

	private static final long serialVersionUID = 1L;
	private java.lang.Long currencyId;
	private String currencyCode;
	private String currencyName;
	private String fractionName;
	private Integer decimals;
	private Integer status;
	private Integer isDefault;
	
	protected RecordModifier recordModifier;
	

	public java.lang.Long getCurrencyId() {
		return currencyId;
	}

	public void setCurrencyId(java.lang.Long currencyId) {
		this.currencyId = currencyId;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		if(currencyCode != null){
		this.currencyCode = currencyCode.toUpperCase();
	}else{
		this.currencyCode = null;
	  }
	}
	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		if(currencyName != null){
		this.currencyName = currencyName.toUpperCase();
	}else{
		this.currencyName = null;
     	}
	}
		

	public String getFractionName() {
		return fractionName;
	}

	public void setFractionName(String fractionName) {
		if(fractionName != null){
		this.fractionName = fractionName.toUpperCase();
	}else{ 
		this.fractionName = null;
	    }
	}

	public Integer getDecimals() {
		return decimals;
	}

	public void setDecimals(Integer decimals) {
		this.decimals = decimals;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getIsDefault() {
		return isDefault;
	}

	public void setIsDefault(Integer isDefault) {
		this.isDefault = isDefault;
	}

	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}

	
}