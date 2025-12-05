package com.xaria.lionerp.model;

import java.io.Serializable;

/**
 * 
 * @author Inba
 *
 */

public class Department implements Serializable {
	private static final long serialVersionUID = 1L;
	private Long deptId;
	private java.lang.Long companyId;
	private String departmentCode;
	private String departmentName;
	private Integer status;
	
	protected RecordModifier recordModifier;

	

	public Long getDeptId() {
		return deptId;
	}

	public void setDeptId(Long deptId) {
		this.deptId = deptId;
	}

	
	
	public java.lang.Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(java.lang.Long companyId) {
		this.companyId = companyId;
	}

	public String getDepartmentCode() {
		return departmentCode;
	}

	public void setDepartmentCode(String departmentCode) {
		if(departmentCode != null){
		this.departmentCode = departmentCode.toUpperCase();
	}else{
		this.departmentCode = null;
	  }
	}
	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		if(departmentName != null){
		this.departmentName = departmentName.toUpperCase();
	}else{
		this.departmentName = null;
     	}
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		if (null != status) {
			this.status = status;
		} else {
			this.status = null;
		}
	}

	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}	
}