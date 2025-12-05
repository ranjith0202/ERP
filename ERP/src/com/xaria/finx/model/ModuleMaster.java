package com.xaria.finx.model;

import java.io.Serializable;

/**
 * @author Guna
 *
 */

public class ModuleMaster implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long moduleId;
	private Long companyId;
	private String moduleName;
	
	public Long getModuleId() {
		return moduleId;
	}
	public void setModuleId(Long moduleId) {
		this.moduleId = moduleId;
	}
	public String getModuleName() {
		return moduleName;
	}
	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}
	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		if (null != companyId) {
			this.companyId = companyId;
		} else {
			this.companyId = null;
		}
	}
	
	
}
