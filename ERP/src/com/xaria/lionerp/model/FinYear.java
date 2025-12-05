package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;
/**
 * 
 * @author Ranjith
 *
 */
public class FinYear implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Long finYearId;
	private String finYearCode;
	private Date startDate;
	private Date endDate;
	private Long finYearStatus;
	
	private Long companyId;
	
	protected RecordModifier recordModifier;

	
	

	public Long getFinYearStatus() {
		return finYearStatus;
	}
	public void setFinYearStatus(Long finYearStatus) {
		this.finYearStatus = finYearStatus;
	}
	public Long getFinYearId() {
		return finYearId;
	}
	public void setFinYearId(Long finYearId) {
		this.finYearId = finYearId;
	}
	
	
	public String getFinYearCode() {
		return finYearCode;
	}
	public void setFinYearCode(String finYearCode) {
		this.finYearCode = finYearCode;
	}
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public Date getEndDate() {
		return endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	
	public java.lang.Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(java.lang.Long companyId) {
		this.companyId = companyId;
	}
	public RecordModifier getRecordModifier() {
		return recordModifier;
	}
	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}
}