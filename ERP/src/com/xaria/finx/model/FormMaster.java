package com.xaria.finx.model;

import java.io.Serializable;

/**
 * 
 * @author mani
 *
 */

public class FormMaster implements Serializable {
	private static final long serialVersionUID = 1L;
	private java.lang.Long formId;
	private Long moduleId;
	private String formName;
	private String formUrl;
	private Character status;
	
	
	protected RecordModifier recordModifier;

	public java.lang.Long getFormId() {
		return formId;
	}

	public void setFormId(java.lang.Long formId) {
		this.formId = formId;
	}


	public Long getModuleId() {
		return moduleId;
	}

	public void setModuleId(Long moduleId) {
		this.moduleId = moduleId;
	}

	public String getFormName() {
		return formName;
	}

	public void setFormName(String formName) {
		this.formName = formName;
	}

	public String getFormUrl() {
		return formUrl;
	}

	public void setFormUrl(String formUrl) {
		this.formUrl = formUrl;
	}

	public Character getStatus() {
		return status;
	}

	public void setStatus(Character status) {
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
