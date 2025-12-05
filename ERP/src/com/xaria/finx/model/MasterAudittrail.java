package com.xaria.finx.model;

import java.io.Serializable;
import java.sql.Timestamp;
 
/**
 * 
 * @author Tamil
 *
 */

public class MasterAudittrail implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long audittrailId;
	private String tableName;
	private String keyField;
	private String keyValue;
	private String fieldName;
	private String fieldOldValue;
	private String fieldNewValue;
	
	RecordModifier recordModifier;
	 
	
	
	public MasterAudittrail() {
		
	}
	
	public MasterAudittrail(MasterAudittrail _RefMasterAudittrail) {
		this.tableName = _RefMasterAudittrail.getTableName();
		this.keyField = _RefMasterAudittrail.getKeyField();
		this.keyValue = _RefMasterAudittrail.getKeyValue();
		this.recordModifier = _RefMasterAudittrail.getRecordModifier();
	}


	
	public Long getAudittrailId() {
		return audittrailId;
	}

	public void setAudittrailId(Long audittrailId) {
		this.audittrailId = audittrailId;
	}

	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getKeyField() {
		return keyField;
	}
	public void setKeyField(String keyField) {
		this.keyField = keyField;
	}
	public String getKeyValue() {
		return keyValue;
	}
	public void setKeyValue(String keyValue) {
		this.keyValue = keyValue;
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

	

	
	
	
	
	}

	
	
	
	