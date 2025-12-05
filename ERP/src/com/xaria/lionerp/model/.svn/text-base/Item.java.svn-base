package com.xaria.lionerp.model;

import java.io.Serializable;

/**
 * 
 * @author Vijay
 */
public class Item implements Serializable {

	private static final long serialVersionUID = 1L;
	private java.lang.Long itemId;
	private String itemCode;
	private String itemName;
	private String itemGroup;
	private String itemGroupName;
	private String itemSpec;
	private Long UOM;
	private Integer reOrderQty;
	private Integer minQty;
	private Integer maxQty;
	private Integer itemType;
	private Integer status;
	private Long itemGroupId;
	private Long companyId;
	
	private String label = null;
	private String value = null;
	private Long parentItemId = null;
    private Long itemLevel = null;
    private String parentName = null;
    private String subTypeName;
    
    private Company compObj;
    private Uom uomObj;
    protected ItemGroup itemGrpobj;
    
    
    private Float itemRate;
    private Long itemSubType;
    //for View
    private String uomName;
    private Integer sno;
    
    private String tax;
    private String[] tax1;
    
    private String itemDisplayName;
    private Float basicPrise;
    private Float frightAmt;
    
    private Float freightPer;
    private Integer freightType;
    
    private Long exDutyId;
    private Long cstId;
    private Long vatId;
    
    //for Print
    private String title;
	protected RecordModifier recordModifier;
	
	public Float getItemRate() {
		return itemRate;
	}

	public void setItemRate(Float itemRate) {
		this.itemRate = itemRate;
	}

	public Item() {
        super();
    }
    
    public String getParentName() {
		return parentName;
	}

	public void setParentName(String parentName) {
		this.parentName = parentName;
	}

	public Long getParentItemId() {
		return parentItemId;
	}

	public void setParentItemId(Long parentItemId) {
		this.parentItemId = parentItemId;
	}

	public Long getItemLevel() {
		return itemLevel;
	}

	public void setItemLevel(Long itemLevel) {
		this.itemLevel = itemLevel;
	}

	public Item(String label, String value) {
		this.label = label;
		this.value = value;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public java.lang.Long getItemId() {
		return itemId;
	}

	public void setItemId(java.lang.Long itemId) {
		this.itemId = itemId;
	}

	public String getItemCode() {
		return itemCode;
	}

	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		if(null !=itemName){
			this.itemName = itemName.toUpperCase();
		}else{
			this.itemName = null;
		}
	}
/*
 * public void setTransporterName(String transporterName) {
		if(transporterName != null){
		this.transporterName = transporterName.toUpperCase();
	}else{
		this.transporterName = null;
	   }
	}
 */
	

	public String getItemSpec() {
		return itemSpec;
	}

	public String getItemGroup() {
		return itemGroup;
	}

	public void setItemGroup(String itemGroup) {
		this.itemGroup = itemGroup;
	}

	public void setItemSpec(String itemSpec) {
		if(null !=itemSpec){
			this.itemSpec = itemSpec.toUpperCase();
		}else{
			this.itemSpec=null;
		}
		
	}

	public Long getUOM() {
		return UOM;
	}

	public void setUOM(Long uOM) {
		UOM = uOM;
	}

	public Integer getReOrderQty() {
		return reOrderQty;
	}

	public void setReOrderQty(Integer reOrderQty) {
		this.reOrderQty = reOrderQty;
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

	public Integer getItemType() {
		return itemType;
	}

	public void setItemType(Integer itemType) {
		this.itemType = itemType;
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

	
	public Long getItemGroupId() {
		return itemGroupId;
	}

	public void setItemGroupId(Long itemGroupId) {
		this.itemGroupId = itemGroupId;
	}

	public Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}

	public Company getCompObj() {
		return compObj;
	}

	public void setCompObj(Company compObj) {
		this.compObj = compObj;
	}

	public Uom getUomObj() {
		return uomObj;
	}

	public void setUomObj(Uom uomObj) {
		this.uomObj = uomObj;
	}

	public ItemGroup getItemGrpobj() {
		return itemGrpobj;
	}

	public void setItemGrpobj(ItemGroup itemGrpobj) {
		this.itemGrpobj = itemGrpobj;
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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTax() {
		return tax;
	}

	public void setTax(String tax) {
		this.tax = tax;
	}

	public String[] getTax1() {
		return tax1;
	}

	public void setTax1(String[] tax1) {
		this.tax1 = tax1;
	}

	public String getItemDisplayName() {
		return itemDisplayName;
	}

	public void setItemDisplayName(String itemDisplayName) {
		this.itemDisplayName = itemDisplayName;
	}

	public Float getBasicPrise() {
		return basicPrise;
	}

	public void setBasicPrise(Float basicPrise) {
		this.basicPrise = basicPrise;
	}

	public Float getFrightAmt() {
		return frightAmt;
	}

	public void setFrightAmt(Float frightAmt) {
		this.frightAmt = frightAmt;
	}

	public Float getFreightPer() {
		return freightPer;
	}

	public void setFreightPer(Float freightPer) {
		this.freightPer = freightPer;
	}

	public Long getExDutyId() {
		return exDutyId;
	}

	public void setExDutyId(Long exDutyId) {
		this.exDutyId = exDutyId;
	}

	public Long getCstId() {
		return cstId;
	}

	public void setCstId(Long cstId) {
		this.cstId = cstId;
	}

	public Long getVatId() {
		return vatId;
	}

	public void setVatId(Long vatId) {
		this.vatId = vatId;
	}

	public Integer getFreightType() {
		return freightType;
	}

	public void setFreightType(Integer freightType) {
		this.freightType = freightType;
	}

	public Long getItemSubType() {
		return itemSubType;
	}

	public void setItemSubType(Long itemSubType) {
		this.itemSubType = itemSubType;
	}

	public String getSubTypeName() {
		return subTypeName;
	}

	public void setSubTypeName(String subTypeName) {
		this.subTypeName = subTypeName;
	}

	public Integer getSno() {
		return sno;
	}

	public void setSno(Integer sno) {
		this.sno = sno;
	}
	
	

}