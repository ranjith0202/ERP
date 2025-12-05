package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;
import java.util.SortedSet;
import java.util.TreeSet;
/**
 * 
 * @author Ranjith
 *
 */
public class ItemRateHdr implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Long itemRateId;
	private Long itemId;
	private Long itemGroupId;
	private Date effectiveDate;
	private String effDateStr;
	private Long companyId;
	protected RecordModifier recordModifier;
	private Integer status;
	
	//JSP Variable
	private String itemGroupNameVal;
	private String itemName;
	private String itemCode;
	private Integer uomId;
	private Integer minQty;
	private Integer maxQty;
	private Double itemRate;
	private Company companyObj;
	private String itemGroupName;
	private String uomName;
	protected ItemGroup itemGroupObj;
	protected Item itemMasterObj;
	
	//For Design
	private Integer dtlListSize;
	
	private SortedSet<ItemRateDtl> itemRateDtlList = new TreeSet<ItemRateDtl>();
	
	private SortedSet<ItemTaxDtl> itemTaxDtlList = new TreeSet<ItemTaxDtl>();
	
	
	
	public SortedSet<ItemTaxDtl> getItemTaxDtlList() {
		return itemTaxDtlList;
	}

	public void setItemTaxDtlList(SortedSet<ItemTaxDtl> itemTaxDtlList) {
		this.itemTaxDtlList = itemTaxDtlList;
	}

	public SortedSet<ItemRateDtl> getItemRateDtlList() {
		return itemRateDtlList;
	}
	
	public void setItemRateDtlList(SortedSet<ItemRateDtl> itemRateDtlList) {
		this.itemRateDtlList = itemRateDtlList;
	}
	
	public String getItemGroupNameVal() {
		return itemGroupNameVal;
	}
	public void setItemGroupNameVal(String itemGroupNameVal) {
		this.itemGroupNameVal = itemGroupNameVal;
	}
	
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	
	
	
	public Integer getUomId() {
		return uomId;
	}

	public void setUomId(Integer uomId) {
		this.uomId = uomId;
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
	public Double getItemRate() {
		return itemRate;
	}
	public void setItemRate(Double itemRate) {
		this.itemRate = itemRate;
	}
	public Long getItemRateId() {
		return itemRateId;
	}
	public void setItemRateId(Long itemRateId) {
		this.itemRateId = itemRateId;
	}
	public Long getItemId() {
		return itemId;
	}
	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}
	public Long getItemGroupId() {
		return itemGroupId;
	}
	public void setItemGroupId(Long itemGroupId) {
		this.itemGroupId = itemGroupId;
	}
	public Date getEffectiveDate() {
		return effectiveDate;
	}
	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	
	
	public String getEffDateStr() {
		return effDateStr;
	}

	public void setEffDateStr(String effDateStr) {
		this.effDateStr = effDateStr;		
	}

	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}
	public RecordModifier getRecordModifier() {
		return recordModifier;
	}
	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}
	public Company getCompanyObj() {
		return companyObj;
	}
	public void setCompanyObj(Company companyObj) {
		this.companyObj = companyObj;
	}

	public String getItemGroupName() {
		return itemGroupName;
	}

	public void setItemGroupName(String itemGroupName) {
		this.itemGroupName = itemGroupName;
	}

	public String getUomName() {
		return uomName;
	}

	public void setUomName(String uomName) {
		this.uomName = uomName;
	}

	
	public Integer getDtlListSize() {
		return dtlListSize;
	}

	public void setDtlListSize(Integer dtlListSize) {
		this.dtlListSize = dtlListSize;
	}

	public ItemGroup getItemGroupObj() {
		return itemGroupObj;
	}

	public void setItemGroupObj(ItemGroup itemGroupObj) {
		this.itemGroupObj = itemGroupObj;
	}

	public Item getItemMasterObj() {
		return itemMasterObj;
	}

	public void setItemMasterObj(Item itemMasterObj) {
		this.itemMasterObj = itemMasterObj;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getItemCode() {
		return itemCode;
	}

	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}
	
	
	
}