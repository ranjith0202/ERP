package com.xaria.lionerp.lookup.bean;


/**
 * 
 * @author Inbaraj
 *
 */

public class CityLookupBean {

	private Long cityId;
	private String cityName;
	private String countryName;
	private String stateName;
	private Integer status;

	
	public CityLookupBean(Long cityId, String cityName,String stateName,Integer status) {
		this.cityId = cityId;
		this.cityName = cityName;
		this.stateName = stateName;
		this.status = status;

	}

	public Long getCityId() {
		return cityId;
	}

	public void setCityId(Long cityId) {
		this.cityId = cityId;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

}
