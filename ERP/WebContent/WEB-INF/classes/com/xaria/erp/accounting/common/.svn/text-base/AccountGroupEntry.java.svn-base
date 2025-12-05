package com.xaria.erp.accounting.common;

import java.io.Serializable;
import java.util.Comparator;


public class AccountGroupEntry implements  Serializable {
    private static final long serialVersionUID = 3689355407466181430L;

    
    private String label = null;
    private Long lableValue =null;
    private Long parentAccountId = null;
    private Long accountTypeId = null;
    private Integer accountLevel = null;
    private String accountGroupCode = null;
    private String parentName = null;
    private Integer subGroup = null;
    private String value = null;
    private Integer digits = null;
    
    public String getParentName() {
		return parentName;
	}
	public void setParentName(String parentName) {
		this.parentName = parentName;
	}
	
    
    public AccountGroupEntry() {
        super();
    }
    
    
    
    public AccountGroupEntry(String lable,Long value,Long parentAccountId ,Long accountTypeId,
    		Integer accountLevel,String accountGroupCode,Integer subGroup) {
    	this.label = lable;
        this.lableValue = value;
        this.parentAccountId=parentAccountId;
        this.accountTypeId=accountTypeId;
        this.accountLevel=accountLevel;
        this.accountGroupCode=accountGroupCode;
        this.subGroup=subGroup;
    }
    
    public AccountGroupEntry(String lable,Long value,Long parentAccountId ,String accountGroupCode,Integer accountLevel) {
    	this.label = lable;
        this.lableValue = value;
        this.parentAccountId=parentAccountId;
        this.accountGroupCode=accountGroupCode;
        this.accountLevel=accountLevel;
    }
    
    public AccountGroupEntry(String label, String value) {
        this.label = label;
        this.value = value;
    }
    public AccountGroupEntry(String lable,Long value ) {
    	this.label = lable;
        this.lableValue = value;
    }
    
    public Integer getAccountLevel() {
		return  this.accountLevel;
	}

	public void setAccountLevel(Integer accountLevel) {
		 this.accountLevel = accountLevel;
	}

	public Long getAccountTypeId() {
		return  this.accountTypeId;
	}

	public void setAccountTypeId(Long accountTypeId) {
		 this.accountTypeId = accountTypeId;
	}

	public Long getParentAccountId() {
		return  this.parentAccountId;
	}

	public void setParentAccountId(Long parentAccountId) {
		 this.parentAccountId = parentAccountId;
	}

	public String getLabel() {
        return this.label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
  
    

    public String getValue() {
        return this.value;
    }
    public void setValue(String value) {
        this.value = value;
    }
    
    public Long getLableValue() {
		return lableValue;
	}
	public void setLableValue(Long lableValue) {
		this.lableValue = lableValue;
	}
	
	public String getAccountGroupCode() {
		return accountGroupCode;
	}
	public void setAccountGroupCode(String accountGroupCode) {
		this.accountGroupCode = accountGroupCode;
	}
	public Integer getSubGroup() {
		return subGroup;
	}
	public void setSubGroup(Integer subGroup) {
		if (null != subGroup) {
			this.subGroup = subGroup;
		} else {
			this.subGroup = null;
		}
	}
	public Integer getDigits() {
		return digits;
	}
	public void setDigits(Integer digits) {
		if (null != digits) {
			this.digits = digits;
		} else {
			this.digits = null;
		}
	}
	
	
	
}