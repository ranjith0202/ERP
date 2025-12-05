package com.xaria.finx.model;

import java.io.Serializable; 
import java.sql.Date;



/**
*
* @author Sundar
*
*/
public class ApplicationParameter implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Long  parameterId;
	private Date  appDate;
	private String appDateString;
	private Date nextAppDate;
	private String nextAppDateString;
	private Integer finYearStartDd;
	private Integer finYearStartMm;
	private Integer finYearEndDd;
	private Integer finYearEndMm;
	private Integer baseCountryId;
	private Character eodInProgress;
	private Character eodReportsGenerated;
	private Float appMinIntPer;
	private String appMinIntType;
	private String rtgsSenderName;
	private Double chequeMinEligAmt;
	private Character threeMonthStatus;
	private Character sixMonthStatus;
	
	
	
	
	public Long getParameterId() {
		return parameterId;
	}
	public void setParameterId(Long parameterId) {
		if (null != parameterId) {
			this.parameterId = parameterId;
		} else {
			this.parameterId = null;
		}
	}
	public Date getAppDate() {
		return appDate;
	}
	public void setAppDate(Date appDate) {
		if (null != appDate) {
			this.appDate = appDate;
		} else {
			this.appDate = null;
		}
	}
	public String getAppDateString() {
		return appDateString;
	}
	public void setAppDateString(String appDateString) {
		if (null != appDateString) {
			this.appDateString = appDateString;
		} else {
			this.appDateString = null;
		}
	}
	public Date getNextAppDate() {
		return nextAppDate;
	}
	public void setNextAppDate(Date nextAppDate) {
		if (null != nextAppDate) {
			this.nextAppDate = nextAppDate;
		} else {
			this.nextAppDate = null;
		}
	}
	public String getNextAppDateString() {
		return nextAppDateString;
	}
	public void setNextAppDateString(String nextAppDateString) {
		if (null != nextAppDateString) {
			this.nextAppDateString = nextAppDateString;
		} else {
			this.nextAppDateString = null;
		}
	}
	public Integer getFinYearStartDd() {
		return finYearStartDd;
	}
	public void setFinYearStartDd(Integer finYearStartDd) {
		if (null != finYearStartDd) {
			this.finYearStartDd = finYearStartDd;
		} else {
			this.finYearStartDd = null;
		}
	}
	public Integer getFinYearStartMm() {
		return finYearStartMm;
	}
	public void setFinYearStartMm(Integer finYearStartMm) {
		if (null != finYearStartMm) {
			this.finYearStartMm = finYearStartMm;
		} else {
			this.finYearStartMm = null;
		}
	}
	public Integer getFinYearEndDd() {
		return finYearEndDd;
	}
	public void setFinYearEndDd(Integer finYearEndDd) {
		if (null != finYearEndDd) {
			this.finYearEndDd = finYearEndDd;
		} else {
			this.finYearEndDd = null;
		}
	}
	public Integer getFinYearEndMm() {
		return finYearEndMm;
	}
	public void setFinYearEndMm(Integer finYearEndMm) {
		if (null != finYearEndMm) {
			this.finYearEndMm = finYearEndMm;
		} else {
			this.finYearEndMm = null;
		}
	}
	public Integer getBaseCountryId() {
		return baseCountryId;
	}
	public void setBaseCountryId(Integer baseCountryId) {
		if (null != baseCountryId) {
			this.baseCountryId = baseCountryId;
		} else {
			this.baseCountryId = null;
		}
	}
	public Character getEodInProgress() {
		return eodInProgress;
	}
	public void setEodInProgress(Character eodInProgress) {
		if (null != eodInProgress) {
			this.eodInProgress = eodInProgress;
		} else {
			this.eodInProgress = null;
		}
	}
	public Character getEodReportsGenerated() {
		return eodReportsGenerated;
	}
	public void setEodReportsGenerated(Character eodReportsGenerated) {
		if (null != eodReportsGenerated) {
			this.eodReportsGenerated = eodReportsGenerated;
		} else {
			this.eodReportsGenerated = null;
		}
	}
	public Float getAppMinIntPer() {
		return appMinIntPer;
	}
	public void setAppMinIntPer(Float appMinIntPer) {
		if(null != appMinIntPer) {
			this.appMinIntPer = appMinIntPer;
		} else {
			this.appMinIntPer = null;
		}
	}
	public String getAppMinIntType() {
		return appMinIntType;
	}
	public void setAppMinIntType(String appMinIntType) {
		if(null != appMinIntType) {
			this.appMinIntType = appMinIntType;
		} else {
			this.appMinIntType = null;
		}
		
	}
	public String getRtgsSenderName() {
		return rtgsSenderName;
	}
	public void setRtgsSenderName(String rtgsSenderName) {
		this.rtgsSenderName = rtgsSenderName;
	}
	public Double getChequeMinEligAmt() {
		return chequeMinEligAmt;
	}
	public void setChequeMinEligAmt(Double chequeMinEligAmt) {
		this.chequeMinEligAmt = chequeMinEligAmt;
	}
	public Character getThreeMonthStatus() {
		return threeMonthStatus;
	}
	public void setThreeMonthStatus(Character threeMonthStatus) {
		this.threeMonthStatus = threeMonthStatus;
	}
	public Character getSixMonthStatus() {
		return sixMonthStatus;
	}
	public void setSixMonthStatus(Character sixMonthStatus) {
		this.sixMonthStatus = sixMonthStatus;
	}
	
	}
