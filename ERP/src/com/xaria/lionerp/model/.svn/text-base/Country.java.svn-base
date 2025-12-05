package com.xaria.lionerp.model;

import java.io.Serializable;
 



/**
 * 
 * @author  Murugavel k
 *
 */

public class Country implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long countryId;
	private Long currencyId;
	private String countryCode;
	private String countryName;
	private Integer status; 
	private Integer defaultCountry;
	
	protected RecordModifier recordModifier;

	public Long getCountryId() {
		return countryId;
	}

	public void setCountryId(Long countryId) {
		this.countryId = countryId;
	}

	public Long getCurrencyId() {
		return currencyId;
	}

	public void setCurrencyId(Long currencyId) {
		this.currencyId = currencyId;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		if(countryCode != null){
		this.countryCode = countryCode.toUpperCase();
	}else{
		this.countryCode = null;
	 }
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		if(countryName != null){
		this.countryName = countryName.toUpperCase();
	}else{
		this.countryName =null;
	   }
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

	public Integer getDefaultCountry() {
		return defaultCountry;
	}

	public void setDefaultCountry(Integer defaultCountry) {
		this.defaultCountry = defaultCountry;
	}
}