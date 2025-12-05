package com.xaria.lionerp.model;

import java.io.Serializable;

/**
 * 
 * @author Thiru	 
 *
 */

public class ItemGroup implements Serializable {
	
	private static  final long serialVersionUID = 1L;
	private Long itemGroupId;
	private String itemGroupCode;
	private String itemGroupName;
	private String itemGroupNameDesc;
	private Long parentItemGroupId;
	private Long itemGroupLevel;
	private Long itemGroupStatus;
	private Character hasChildItemGroup;
	private Long companyId;
	
	protected RecordModifier recordModifier;
	protected Company companyObj;
	
	//jsp variable
	private String itemGroupNameVal;
	private String parentName;
	private String groupCode;
	private Integer sno;
	
	private Long itemTypeId;
	
	
	public String getGroupCode() {
		return groupCode;
	}
	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}
	public String getItemGroupNameDesc() {
		return itemGroupNameDesc;
	}
	public void setItemGroupNameDesc(String itemGroupNameDesc) {
		this.itemGroupNameDesc = itemGroupNameDesc;
	}
	public Long getItemGroupId() {
		return itemGroupId;
	}
	public void setItemGroupId(Long itemGroupId) {
		this.itemGroupId = itemGroupId;
	}
	public String getItemGroupCode() {
		return itemGroupCode;
	}
	public void setItemGroupCode(String itemGroupCode) {
		this.itemGroupCode = itemGroupCode;
	}
	public String getItemGroupNameVal() {
		return itemGroupNameVal;
	}
	public void setItemGroupNameVal(String itemGroupNameVal) {
		this.itemGroupNameVal = itemGroupNameVal;
	}
	public Long getParentItemGroupId() {
		return parentItemGroupId;
	}
	public void setParentItemGroupId(Long parentItemGroupId) {
		this.parentItemGroupId = parentItemGroupId;
	}
	public Long getItemGroupLevel() {
		return itemGroupLevel;
	}
	public void setItemGroupLevel(Long itemGroupLevel) {
		this.itemGroupLevel = itemGroupLevel;
	}
	public Long getItemGroupStatus() {
		return itemGroupStatus;
	}
	public void setItemGroupStatus(Long itemGroupStatus) {
		this.itemGroupStatus = itemGroupStatus;
	}
	public Character getHasChildItemGroup() {
		return hasChildItemGroup;
	}
	public void setHasChildItemGroup(Character hasChildItemGroup) {
		this.hasChildItemGroup = hasChildItemGroup;
	}
	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}
	
	public String getParentName() {
		return parentName;
	}
	public void setParentName(String parentName) {
		this.parentName = parentName;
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
	public Long getItemTypeId() {
		return itemTypeId;
	}
	public void setItemTypeId(Long itemTypeId) {
		this.itemTypeId = itemTypeId;
	}
	public Integer getSno() {
		return sno;
	}
	public void setSno(Integer sno) {
		this.sno = sno;
	}
	
	
	
}
	
	