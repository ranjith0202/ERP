package com.xaria.lionerp.model;

import java.io.Serializable;

public class PurchaseInvoiceDtl implements Serializable,Comparable<PurchaseInvoiceDtl>  {
	
	
	private static final long serialVersionUID = 1L;
	private Long purchaseInvDtlId;
	private Long purchaseInvHdrId;
	private Long itemId;
	private Long uomId;
	private Double itemRate;
	private Integer itemInvQty;
	private Double vatAmount;
	private Double cstAmount;
	private Double exdutyAmount;
	
	private Long itemRateId;
	private Float exDutyPer;
	private Float cstPer;
	private Float vatPer;
	
	private Double amount;
	private Double netAmount;
	private String uomName;
	private String itemName;
	private String itemCode;
	private Double basic;
	private Item itemObj;
	private Uom uomObj;
	private Double vat2Amount;
	
	public Long getPurchaseInvDtlId() {
		return purchaseInvDtlId;
	}
	public void setPurchaseInvDtlId(Long purchaseInvDtlId) {
		this.purchaseInvDtlId = purchaseInvDtlId;
	}
	public Long getPurchaseInvHdrId() {
		return purchaseInvHdrId;
	}
	public void setPurchaseInvHdrId(Long purchaseInvHdrId) {
		this.purchaseInvHdrId = purchaseInvHdrId;
	}
	public Long getItemId() {
		return itemId;
	}
	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}
	public Long getUomId() {
		return uomId;
	}
	public void setUomId(Long uomId) {
		this.uomId = uomId;
	}
	

	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public Double getNetAmount() {
		return netAmount;
	}
	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}
	

	public Double getItemRate() {
		return itemRate;
	}
	public void setItemRate(Double itemRate) {
		this.itemRate = itemRate;
	}
	public Integer getItemInvQty() {
		return itemInvQty;
	}
	public void setItemInvQty(Integer itemInvQty) {
		this.itemInvQty = itemInvQty;
	}
	public Double getVatAmount() {
		return vatAmount;
	}
	public void setVatAmount(Double vatAmount) {
		this.vatAmount = vatAmount;
	}
	public Double getCstAmount() {
		return cstAmount;
	}
	public void setCstAmount(Double cstAmount) {
		this.cstAmount = cstAmount;
	}
	public Double getExdutyAmount() {
		return exdutyAmount;
	}
	public void setExdutyAmount(Double exdutyAmount) {
		this.exdutyAmount = exdutyAmount;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getItemCode() {
		return itemCode;
	}
	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}
	
	public String getUomName() {
		return uomName;
	}
	public void setUomName(String uomName) {
		this.uomName = uomName;
	}
	
	public Double getBasic() {
		return basic;
	}
	public void setBasic(Double basic) {
		this.basic = basic;
	}
	
	public Item getItemObj() {
		return itemObj;
	}
	public void setItemObj(Item itemObj) {
		this.itemObj = itemObj;
	}
	public Uom getUomObj() {
		return uomObj;
	}
	public void setUomObj(Uom uomObj) {
		this.uomObj = uomObj;
	}
	public int compareTo(PurchaseInvoiceDtl arg0) {
		// TODO Auto-generated method stub
		return 1;
	}
	public Double getVat2Amount() {
		return vat2Amount;
	}
	public void setVat2Amount(Double vat2Amount) {
		this.vat2Amount = vat2Amount;
	}
	public Float getExDutyPer() {
		return exDutyPer;
	}
	public void setExDutyPer(Float exDutyPer) {
		this.exDutyPer = exDutyPer;
	}
	public Float getCstPer() {
		return cstPer;
	}
	public void setCstPer(Float cstPer) {
		this.cstPer = cstPer;
	}
	public Float getVatPer() {
		return vatPer;
	}
	public void setVatPer(Float vatPer) {
		this.vatPer = vatPer;
	}
	public Long getItemRateId() {
		return itemRateId;
	}
	public void setItemRateId(Long itemRateId) {
		this.itemRateId = itemRateId;
	}
	
	
	
}
