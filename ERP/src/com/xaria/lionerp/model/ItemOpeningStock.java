package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;
/**
 * 
 * @author Beer
 *
 */
public class ItemOpeningStock implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Long itemStockId;
	private Long itemId;
	private String itemName;
	private Long itemGroupId;
	private String itemGroupName;
	private Long stockAreaId;
	private Float openingStock;
	private Date effectiveDate;
	private String effDateStr;
	private Long finYearId;
	private Long companyId;
	private String itemGroup;
	private Long itemUomId;
	private String itemUomName;
	
	protected RecordModifier recordModifier;
	
	
	public String getEffDateStr() {
		return effDateStr;
	}
	public void setEffDateStr(String effDateStr) {
		this.effDateStr = effDateStr;
	}
	public Long getItemStockId() {
		return itemStockId;
	}
	public void setItemStockId(Long itemStockId) {
		this.itemStockId = itemStockId;
	}
	public Long getItemId() {
		return itemId;
	}
	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}
	
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getItemGroupName() {
		return itemGroupName;
	}
	public void setItemGroupName(String itemGroupName) {
		this.itemGroupName = itemGroupName;
	}
	public Long getItemGroupId() {
		return itemGroupId;
	}
	public void setItemGroupId(Long itemGroupId) {
		this.itemGroupId = itemGroupId;
	}
	public Long getStockAreaId() {
		return stockAreaId;
	}
	public void setStockAreaId(Long stockAreaId) {
		this.stockAreaId = stockAreaId;
	}
	public Date getEffectiveDate() {
		return effectiveDate;
	}
	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	
	public Float getOpeningStock() {
		return openingStock;
	}
	public void setOpeningStock(Float openingStock) {
		this.openingStock = openingStock;
	}
	public Long getFinYearId() {
		return finYearId;
	}
	public void setFinYearId(Long finYearId) {
		this.finYearId = finYearId;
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
	
	public String getItemGroup() {
		return itemGroup;
	}
	public void setItemGroup(String itemGroup) {
		this.itemGroup = itemGroup;
	}
	public Long getItemUomId() {
		return itemUomId;
	}
	public void setItemUomId(Long itemUomId) {
		this.itemUomId = itemUomId;
	}
	public String getItemUomName() {
		return itemUomName;
	}
	public void setItemUomName(String itemUomName) {
		this.itemUomName = itemUomName;
	}
	
	
	
	
}