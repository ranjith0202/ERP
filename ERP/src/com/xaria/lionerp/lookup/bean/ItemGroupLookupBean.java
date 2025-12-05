package com.xaria.lionerp.lookup.bean;

public class ItemGroupLookupBean {

	private Long itemGroupId;
	private String itemGroupCode;
	private String itemGroupNameEng;
	

	public ItemGroupLookupBean(Long itemGroupId, String itemGroupCode, String itemGroupNameEng){
		this.itemGroupId=itemGroupId;
		this.itemGroupCode=itemGroupCode;
		this.itemGroupNameEng=itemGroupNameEng;		
		
	}


	public Long getItemGroupId() {
		return itemGroupId;
	}


	public void setItemGroupId(Long itemGroupId) {
		itemGroupId = itemGroupId;
	}


	public String getItemGroupCode() {
		return itemGroupCode;
	}


	public void setItemGroupCode(String itemGroupCode) {
		this.itemGroupCode = itemGroupCode;
	}


	public String getItemGroupNameEng() {
		return itemGroupNameEng;
	}


	public void setItemGroupNameEng(String itemGroupNameEng) {
		this.itemGroupNameEng = itemGroupNameEng;
	}

}
