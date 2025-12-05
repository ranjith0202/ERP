package com.xaria.lionerp.common;


import java.io.Serializable;


public class ItemEntry implements  Serializable {
    private static final long serialVersionUID = 3689355407466181430L;

    private Long itemId;
    private String itemCode;
    private String itemName;
    private String itemLocation;
    private Long purchaseUom;
  	private Long itemGroupId;
	private String itemDesc;
	private Long supplierId;
	private Long grnUom;
	private Long salesUom;
	private Long currencyId;
	private Long companyId;
	private Float currentStock=0f;
	private Double rate;
	private Double itemCost;
	private Double purPrice;
	private Double salesPrice;
	private Double itemAvgPrice;
	private String salesUomPrices;
	private Float unitConversion;
	private Long stockUom;
	private Character itemType;
	private Integer itmNoOfUom;
	
	private String label = null;
	private Long lableValue =null;
	private String value = null;
	 
    private Long parentItemId = null;
    private Long itemLevel = null;
    private String itemGroupCode = null;
    private String parentName = null;
	private Character subGroup=null;
	private Double uom1Qty=null;
	private Double uom2Qty=null;
	
	private Float itemTax1Percentage=0f;
	private Float itemTax2Percentage=0f;    
	private Float itemTax3Percentage=0f;    
	private Float itemTax4Percentage=0f;    
	private Float itemTax5Percentage=0f;    
	
	
    public ItemEntry() {
        super();
    }
   
    public ItemEntry(String label, String value) {
        this.label = label;
        this.value = value;
    }
    public ItemEntry(String lable,Long value ) {
    	this.label = lable;
        this.lableValue = value;
    }
    //for item code
    public ItemEntry(String itemNameEng,Long itemId,Long itemGroupId,String itemCode){
    	this.label = itemNameEng;
        this.lableValue = itemId;
        this.parentItemId=itemGroupId;
        this.itemGroupCode=itemCode;
    }
    //for item group code
    public ItemEntry(String lable,Long value,Long parentItemId ,Long itemLevel,String itemGroupCode,Character subGroup) {
    	this.label = lable;
        this.lableValue = value;
        this.parentItemId=parentItemId;
        this.itemLevel=itemLevel;
        this.itemGroupCode=itemGroupCode;
        this.subGroup=subGroup;
    }
    
    public ItemEntry(String lable,Long value,Long parentItemId ,Long itemLevel,String itemGroupCode,Character subGroup,String itemName) {
    	this.label = lable;
        this.lableValue = value;
        this.parentItemId=parentItemId;
        this.itemLevel=itemLevel;
        this.itemGroupCode=itemGroupCode;
        this.subGroup=subGroup;
        this.itemName=itemName;
    }
    
  //for item group code
    public ItemEntry(String lable,Long value,Long parentItemId ,String itemGroupCode,Character subGroup) {
    	this.label = lable;
        this.lableValue = value;
        this.parentItemId=parentItemId;
        this.itemGroupCode=itemGroupCode;
        this.subGroup=subGroup;
    }
    
    public ItemEntry(String lable,Long value,Long parentItemId ,Long itemLevel,String itemGroupCode) {
    	
    	this.label = lable;
        this.lableValue = value;
        this.parentItemId=parentItemId;
        this.itemLevel=itemLevel;
        this.itemGroupCode=itemGroupCode;
    }
    
	public Long getItemId() {
		return itemId;
	}

	public void setItemId(Long itemId) {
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
		this.itemName = itemName;
	}

	public String getItemLocation() {
		return itemLocation;
	}

	public void setItemLocation(String itemLocation) {
		this.itemLocation = itemLocation;
	}

	public Long getItemGroupId() {
		return itemGroupId;
	}

	public void setItemGroupId(Long itemGroupId) {
		this.itemGroupId = itemGroupId;
	}

	public String getItemDesc() {
		return itemDesc;
	}

	public void setItemDesc(String itemDesc) {
		this.itemDesc = itemDesc;
	}

	public Long getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}

	public Long getGrnUom() {
		return grnUom;
	}

	public void setGrnUom(Long grnUom) {
		this.grnUom = grnUom;
	}

	public Long getSalesUom() {
		return salesUom;
	}

	public void setSalesUom(Long salesUom) {
		this.salesUom = salesUom;
	}

	public Long getCurrencyId() {
		return currencyId;
	}

	public void setCurrencyId(Long currencyId) {
		this.currencyId = currencyId;
	}

	public Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public Long getLableValue() {
		return lableValue;
	}

	public void setLableValue(Long lableValue) {
		this.lableValue = lableValue;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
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

	public String getItemGroupCode() {
		return itemGroupCode;
	}

	public void setItemGroupCode(String itemGroupCode) {
		this.itemGroupCode = itemGroupCode;
	}

	public String getParentName() {
		return parentName;
	}

	public void setParentName(String parentName) {
		this.parentName = parentName;
	}

	public Character getSubGroup() {
		return subGroup;
	}

	public void setSubGroup(Character subGroup) {
		this.subGroup = subGroup;
	}

	
	public Float getCurrentStock() {
		return currentStock;
	}

	public void setCurrentStock(Float currentStock) {
		if (null != currentStock) {
			this.currentStock = currentStock;
		} else {
			this.currentStock = 0f;
		}
	}

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public Double getItemCost() {
		return itemCost;
	}

	public void setItemCost(Double itemCost) {
		if (null != itemCost) {
			this.itemCost = itemCost;
		} else {
			this.itemCost = null;
		}
	}

	public Double getPurPrice() {
		return purPrice;
	}

	public void setPurPrice(Double purPrice) {
		if (null != purPrice) {
			this.purPrice = purPrice;
		} else {
			this.purPrice = null;
		}
	}
	public Long getPurchaseUom() {
		return purchaseUom;
	}
	public void setPurchaseUom(Long purchaseUom) {
		if (null != purchaseUom) {
			this.purchaseUom = purchaseUom;
		} else {
			this.purchaseUom = null;
		}
	}

	public Double getSalesPrice() {
		return salesPrice;
	}

	public void setSalesPrice(Double salesPrice) {
		if (null != salesPrice) {
			this.salesPrice = salesPrice;
		} else {
			this.salesPrice = null;
		}
	}

	public Double getItemAvgPrice() {
		return itemAvgPrice;
	}

	public void setItemAvgPrice(Double itemAvgPrice) {
		if (null != itemAvgPrice) {
			this.itemAvgPrice = itemAvgPrice;
		} else {
			this.itemAvgPrice = null;
		}
	}

	public String getSalesUomPrices() {
		return salesUomPrices;
	}

	public void setSalesUomPrices(String salesUomPrices) {
		if (null != salesUomPrices) {
			this.salesUomPrices = salesUomPrices;
		} else {
			this.salesUomPrices = null;
		}
	}

	public Float getUnitConversion() {
		return unitConversion;
	}

	public void setUnitConversion(Float unitConversion) {
		if (null != unitConversion) {
			this.unitConversion = unitConversion;
		} else {
			this.unitConversion = null;
		}
	}

	public Long getStockUom() {
		return stockUom;
	}

	public void setStockUom(Long stockUom) {
		if (null != stockUom) {
			this.stockUom = stockUom;
		} else {
			this.stockUom = null;
		}
	}

	public Character getItemType() {
		return itemType;
	}

	public void setItemType(Character itemType) {
		if (null != itemType) {
			this.itemType = itemType;
		} else {
			this.itemType = null;
		}
	}

	public Double getUom1Qty() {
		return uom1Qty;
	}

	public void setUom1Qty(Double uom1Qty) {
		if (null != uom1Qty) {
			this.uom1Qty = uom1Qty;
		} else {
			this.uom1Qty = null;
		}
	}

	public Double getUom2Qty() {
		return uom2Qty;
	}

	public void setUom2Qty(Double uom2Qty) {
		if (null != uom2Qty) {
			this.uom2Qty = uom2Qty;
		} else {
			this.uom2Qty = null;
		}
	}

	public Integer getItmNoOfUom() {
		return itmNoOfUom;
	}

	public void setItmNoOfUom(Integer itmNoOfUom) {
		if (null != itmNoOfUom) {
			this.itmNoOfUom = itmNoOfUom;
		} else {
			this.itmNoOfUom = null;
		}
	}

	public Float getItemTax1Percentage() {
		return itemTax1Percentage;
	}

	public void setItemTax1Percentage(Float itemTax1Percentage) {
		if (null != itemTax1Percentage) {
			this.itemTax1Percentage = itemTax1Percentage;
		} else {
			this.itemTax1Percentage = null;
		}
	}

	public Float getItemTax2Percentage() {
		return itemTax2Percentage;
	}

	public void setItemTax2Percentage(Float itemTax2Percentage) {
		if (null != itemTax2Percentage) {
			this.itemTax2Percentage = itemTax2Percentage;
		} else {
			this.itemTax2Percentage = null;
		}
	}

	public Float getItemTax3Percentage() {
		return itemTax3Percentage;
	}

	public void setItemTax3Percentage(Float itemTax3Percentage) {
		if (null != itemTax3Percentage) {
			this.itemTax3Percentage = itemTax3Percentage;
		} else {
			this.itemTax3Percentage = null;
		}
	}

	public Float getItemTax4Percentage() {
		return itemTax4Percentage;
	}

	public void setItemTax4Percentage(Float itemTax4Percentage) {
		if (null != itemTax4Percentage) {
			this.itemTax4Percentage = itemTax4Percentage;
		} else {
			this.itemTax4Percentage = null;
		}
	}

	public Float getItemTax5Percentage() {
		return itemTax5Percentage;
	}

	public void setItemTax5Percentage(Float itemTax5Percentage) {
		if (null != itemTax5Percentage) {
			this.itemTax5Percentage = itemTax5Percentage;
		} else {
			this.itemTax5Percentage = null;
		}
	}

	
	
}