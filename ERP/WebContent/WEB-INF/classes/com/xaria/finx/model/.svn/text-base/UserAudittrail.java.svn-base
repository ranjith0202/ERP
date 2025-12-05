package com.xaria.finx.model;

import java.io.Serializable;
 
/**
 * 
 * @author Sitrarasan
 *
 */

public class UserAudittrail implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long audittrailId;
	private Integer operationId;  
	private Long userId;
	private String fieldName;
	private String fieldOldValue;
	private String fieldNewValue;
	
	RecordModifier recordModifier;
	 	
	public UserAudittrail() {
		
	}
	
	public UserAudittrail(UserAudittrail _RefUserAudittrail) { 
		this.operationId = _RefUserAudittrail.getOperationId();
		this.userId = _RefUserAudittrail.getUserId();
		this.recordModifier = _RefUserAudittrail.getRecordModifier();
	}
	
	public Long getAudittrailId() {
		return audittrailId;
	}

	public void setAudittrailId(Long audittrailId) {
		this.audittrailId = audittrailId;
	}

	 
	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getFieldOldValue() {
		return fieldOldValue;
	}

	public void setFieldOldValue(String fieldOldValue) {
		this.fieldOldValue = fieldOldValue;
	}

	public String getFieldNewValue() {
		return fieldNewValue;
	}

	public void setFieldNewValue(String fieldNewValue) {
		this.fieldNewValue = fieldNewValue;
	}

	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}

	public Integer getOperationId() {
		return operationId;
	}

	public void setOperationId(Integer operationId) {
		this.operationId = operationId;
	}
	
}

	
	
	
	