package com.xaria.lionerp.model;

import java.io.Serializable;
/**
 * 
 * @author Ranjith
 *
 */
public class ItemRateDtl implements Serializable,Comparable<ItemRateDtl> {
	
	private static final long serialVersionUID = 1L;
	private Long rateDtlId;
	private Long rateHdrId;
	private Integer minQty;
	private Integer maxQty;
	private Float itemRate;
	private Long uomId;
	protected ItemRateHdr itemRateHdrObj;
	
	//for Design
	private String uomCode;
	private String uomName;
	
	private Float basicAmount;
	private Float exciseDty;
	private Float cst;
	private Float vat;
	private Float freightAmt;
	private Float frieghtPer;
	private Float vat2;
	private Integer freightType;
	
	public String getUomCode() {
		return uomCode;
	}
	public void setUomCode(String uomCode) {
		this.uomCode = uomCode;
	}
	public Long getRateDtlId() {
		return rateDtlId;
	}
	public void setRateDtlId(Long rateDtlId) {
		this.rateDtlId = rateDtlId;
	}
	public Long getRateHdrId() {
		return rateHdrId;
	}
	public void setRateHdrId(Long rateHdrId) {
		this.rateHdrId = rateHdrId;
	}
	public Integer getMinQty() {
		return minQty;
	}
	public void setMinQty(Integer minQty) {
		this.minQty = minQty;
	}
	public Integer getMaxQty() {
		return maxQty;
	}
	public void setMaxQty(Integer maxQty) {
		this.maxQty = maxQty;
	}
	
	public Float getItemRate() {
		return itemRate;
	}
	public void setItemRate(Float itemRate) {
		this.itemRate = itemRate;
	}
	public Long getUomId() {
		return uomId;
	}
	public void setUomId(Long uomId) {
		this.uomId = uomId;
	}
	public int compareTo(ItemRateDtl arg0) {
		return 1;
	}
	public ItemRateHdr getItemRateHdrObj() {
		return itemRateHdrObj;
	}
	public void setItemRateHdrObj(ItemRateHdr itemRateHdrObj) {
		this.itemRateHdrObj = itemRateHdrObj;
	}
	public String getUomName() {
		return uomName;
	}
	public void setUomName(String uomName) {
		this.uomName = uomName;
	}
	public Float getExciseDty() {
		return exciseDty;
	}
	public void setExciseDty(Float exciseDty) {
		this.exciseDty = exciseDty;
	}
	public Float getCst() {
		return cst;
	}
	public void setCst(Float cst) {
		this.cst = cst;
	}
	public Float getVat() {
		return vat;
	}
	public void setVat(Float vat) {
		this.vat = vat;
	}
	public Float getBasicAmount() {
		return basicAmount;
	}
	public void setBasicAmount(Float basicAmount) {
		this.basicAmount = basicAmount;
	}
	public Float getFreightAmt() {
		return freightAmt;
	}
	public void setFreightAmt(Float freightAmt) {
		this.freightAmt = freightAmt;
	}
	public Float getVat2() {
		return vat2;
	}
	public void setVat2(Float vat2) {
		this.vat2 = vat2;
	}
	public Float getFrieghtPer() {
		return frieghtPer;
	}
	public void setFrieghtPer(Float frieghtPer) {
		this.frieghtPer = frieghtPer;
	}
	public Integer getFreightType() {
		return freightType;
	}
	public void setFreightType(Integer freightType) {
		this.freightType = freightType;
	}
	
	
}