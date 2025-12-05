package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;

import com.xaria.finx.common.DateFormat;
import com.xaria.finx.util.Helper;

/**
 * 
 * @author Beer 
 *
 */
public class Company implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private Long   companyId;
	private String companyCode;
	private String companyName;
	private String shortName;
	private String officeAdd1;
	private String officeAdd2;
	private String city;
	private String state;
	private Long   countryId;
	private String postalCode;
	private String phoneNo1;
	private String phoneNo2;
	private String faxNo;
	private String email;
	private String webSite;
	private Integer status;
	private Long   currencyId;
	private String regsnNo;
	private String regsnDateString;
	private Date   regsnDate;
	private String lstNo;
	private String cstNo;
	private String tinNo;
	private String panNo;
	private String bookBeginDateString;
	private Date   bookBeginDate;
	
	//protected CurrencyMaster currencyMasterObj;
	
	protected RecordModifier recordModifier;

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

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		if (null != companyName) {
			this.companyName = companyName.trim().toUpperCase();
		} else {
			this.companyName = null;
		}
	}


	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		if (null != shortName) {
			this.shortName = shortName.trim().toUpperCase();
		} else {
			this.shortName = null;
		}
	}

	public String getOfficeAdd1() {
		return officeAdd1;
	}

	public void setOfficeAdd1(String officeAdd1) {
		if (null != officeAdd1) {
			this.officeAdd1 = officeAdd1.trim().toUpperCase();
		} else {
			this.officeAdd1 = null;
		}
	}

	public String getOfficeAdd2() {
		return officeAdd2;
	}

	public void setOfficeAdd2(String officeAdd2) {
		if (null != officeAdd2) {
			this.officeAdd2 = officeAdd2.trim().toUpperCase();
		} else {
			this.officeAdd2 = null;
		}
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		if (null != city) {
			this.city = city.trim().toUpperCase();
		} else {
			this.city = null;
		}
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		if (null != state) {
			this.state = state.trim();
		} else {
			this.state = null;
		}
	}

	public Long getCountryId() {
		return countryId;
	}

	public void setCountryId(Long countryId) {
		if (null != countryId) {
			this.countryId = countryId;
		} else {
			this.countryId = null;
		}
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		if (null != postalCode) {
			this.postalCode = postalCode.trim();
		} else {
			this.postalCode = null;
		}
	}

	public String getPhoneNo1() {
		return phoneNo1;
	}

	public void setPhoneNo1(String phoneNo1) {
		if (null != phoneNo1) {
			this.phoneNo1 = phoneNo1.trim();
		} else {
			this.phoneNo1 = null;
		}
	}

	public String getPhoneNo2() {
		return phoneNo2;
	}

	public void setPhoneNo2(String phoneNo2) {
		if (null != phoneNo2) {
			this.phoneNo2 = phoneNo2.trim();
		} else {
			this.phoneNo2 = null;
		}
	}

	public String getFaxNo() {
		return faxNo;
	}

	public void setFaxNo(String faxNo) {
		if (null != faxNo) {
			this.faxNo = faxNo.trim();
		} else {
			this.faxNo = null;
		}
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if (null != email) {
			this.email = email.trim();
		} else {
			this.email = null;
		}
	}

	public String getWebSite() {
		return webSite;
	}

	public void setWebSite(String webSite) {
		if (null != webSite) {
			this.webSite = webSite.trim();
		} else {
			this.webSite = null;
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

	public Long getCurrencyId() {
		return currencyId;
	}

	public void setCurrencyId(Long currencyId) {
		if (null != currencyId) {
			this.currencyId = currencyId;
		} else {
			this.currencyId = null;
		}
	}

	public String getRegsnNo() {
		return regsnNo;
	}

	public void setRegsnNo(String regsnNo) {
		if (null != regsnNo) {
			this.regsnNo = regsnNo.trim();
		} else {
			this.regsnNo = null;
		}
	}

	public String getRegsnDateString() {
		return regsnDateString;
	}

	public void setRegsnDateString(String regsnDateString) {
		if (null != regsnDateString) {
			this.regsnDateString = regsnDateString.trim();
		} else {
			this.regsnDateString = null;
		}
	}
	
	public Date getRegsnDate() {
		return regsnDate;
	}

	public void setRegsnDate(Date regsnDate) {
		this.regsnDate = regsnDate;
		try {
			if(regsnDate != null) {
				setRegsnDateString(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT, regsnDate));
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String getLstNo() {
		return lstNo;
	}

	public void setLstNo(String lstNo) {
		if (null != lstNo) {
			this.lstNo = lstNo.trim();
		} else {
			this.lstNo = null;
		}
	}

	public String getCstNo() {
		return cstNo;
	}

	public void setCstNo(String cstNo) {
		if (null != cstNo) {
			this.cstNo = cstNo.trim();
		} else {
			this.cstNo = null;
		}
	}

	public String getTinNo() {
		return tinNo;
	}

	public void setTinNo(String tinNo) {
		if (null != tinNo) {
			this.tinNo = tinNo.trim();
		} else {
			this.tinNo = null;
		}
	}

	public String getPanNo() {
		return panNo;
	}

	public void setPanNo(String panNo) {
		if (null != panNo) {
			this.panNo = panNo.trim();
		} else {
			this.panNo = null;
		}
	}

	public String getBookBeginDateString() {
		return bookBeginDateString;
	}

	public void setBookBeginDateString(String bookBeginDateString) {
		if (null != bookBeginDateString) {
			this.bookBeginDateString = bookBeginDateString.trim();
		} else {
			this.bookBeginDateString = null;
		}
	}

	public Date getBookBeginDate() {
		return bookBeginDate;
	}

	public void setBookBeginDate(Date bookBeginDate) {
		this.bookBeginDate = bookBeginDate;
		try {
			if(bookBeginDate !=null) {
				setBookBeginDateString(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT, bookBeginDate));
			}
				
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

/*	public CurrencyMaster getCurrencyMasterObj() {
		return currencyMasterObj;
	}

	public void setCurrencyMasterObj(CurrencyMaster currencyMasterObj) {
		if (null != currencyMasterObj) {
			this.currencyMasterObj = currencyMasterObj;
		} else {
			this.currencyMasterObj = null;
		}
	}
*/
	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		if (null != recordModifier) {
			this.recordModifier = recordModifier;
		} else {
			this.recordModifier = null;
		}
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		if (null != companyCode) {
			this.companyCode = companyCode.trim().toUpperCase();
		} else {
			this.companyCode = null;
		}
	}	
	
}
