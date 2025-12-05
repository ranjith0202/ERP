 package com.xaria.lionerp.model;

import java.io.Serializable;
 
/**
 * 
 * @author murugavel
 *
 */

public class State implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long stateId;
	private Long countryId;
	private String stateName;
	private Integer status;
	protected Country countryObject;

	protected RecordModifier recordModifier;

	public Long getStateId() {
		return stateId;
	}

	public String getStateName() {
		return stateName;
	}

	public Integer getStatus() {
		return status;
	}

	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setStateId(Long stateId) {
		this.stateId = stateId;
	}

	
	public Long getCountryId() {
		return countryId;
	}

	public void setCountryId(Long countryId) {
		this.countryId = countryId;
	}

	public void setStateName(String stateName) {
		if(stateName != null){
		this.stateName = stateName.trim().toUpperCase();
	}else{
		this.stateName = null;
	    }
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}

	public Country getCountryObject() {
		return countryObject;
	}

	public void setCountryObject(Country countryObject) {
		this.countryObject = countryObject;
	}

}
