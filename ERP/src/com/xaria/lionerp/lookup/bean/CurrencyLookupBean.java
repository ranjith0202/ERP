package com.xaria.lionerp.lookup.bean;
/**
 * 
 * @author Vijay
 *
 */
public class CurrencyLookupBean {

	private Long currencyId;
	private String currencyCode;
	private String currencyName;
	private Integer status;

	public CurrencyLookupBean(Long currencyId, String currencyCode,
			String currencyName, Integer status) {
		this.currencyId = currencyId;
		this.currencyCode = currencyCode;
		this.currencyName = currencyName;
		this.status = status;
	}

	public Long getCurrencyId() {
		return currencyId;
	}

	public void setCurrencyId(Long currencyId) {
		this.currencyId = currencyId;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}


	

}
