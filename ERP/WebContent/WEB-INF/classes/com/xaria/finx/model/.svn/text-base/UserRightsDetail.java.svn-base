package com.xaria.finx.model;

import java.io.Serializable;




/**
 * 
 * @author Sathish	 
 *
 */

public class UserRightsDetail implements Serializable,Comparable<UserRightsDetail>{
	private static  final long serialVersionUID = 1L;
	private Long userRightsDtlId;
	private Long userRightsHdrId;
	private Long formId;
	private Long userId;
	private Long formFlag;
	private Long companyId;
	private Integer addFlag = null;
	private Integer deleteFlag = null;
	private Integer viewFlag = null;
	private Integer printFlag = null; 
	
	protected RecordModifier recordModifier;
	
	private FormMaster formObj;	
	/*jsp purpose */
	private String formName;
	private Long ModuleId;
	private String userName;
	
	public UserRightsDetail(Long ModuleId,Long formId,String formName) {
		this.formName=formName;
		this.ModuleId=ModuleId;
		this.formId=formId;
	}
	public UserRightsDetail(Long userId,String userName) {
		this.userId=userId;
		this.userName=userName;
	}
	public UserRightsDetail() {
		
	}
	public Long getUserRightsDtlId() {
		return userRightsDtlId;
	}
	public void setUserRightsDtlId(Long userRightsDtlId) {
		if (null != userRightsDtlId) {
			this.userRightsDtlId = userRightsDtlId;
		} else {
			this.userRightsDtlId = null;
		}
	}
	public Long getUserRightsHdrId() {
		return userRightsHdrId;
	}
	public void setUserRightsHdrId(Long userRightsHdrId) {
		if (null != userRightsHdrId) {
			this.userRightsHdrId = userRightsHdrId;
		} else {
			this.userRightsHdrId = null;
		}
	}
	public Long getFormId() {
		return formId;
	}
	public void setFormId(Long formId) {
		if (null != formId) {
			this.formId = formId;
		} else {
			this.formId = null;
		}
	}
	public Long getFormFlag() {
		return formFlag;
	}
	public void setFormFlag(Long formFlag) {
		if (null != formFlag) {
			this.formFlag = formFlag;
		} else {
			this.formFlag = null;
		}
	}
	 	 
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
	public String getFormName() {
		return formName;
	}
	public void setFormName(String formName) {
		if (null != formName) {
			this.formName = formName.trim();
		} else {
			this.formName = null;
		}
	}
	public Long getModuleId() {
		return ModuleId;
	}
	public void setModuleId(Long moduleId) {
		if (null != moduleId) {
			ModuleId = moduleId;
		} else {
			ModuleId = null;
		}
	}
	public Integer getAddFlag() {
		return addFlag;
	}
	public Integer getDeleteFlag() {
		return deleteFlag;
	}
	public Integer getViewFlag() {
		return viewFlag;
	}
	public Integer getPrintFlag() {
		return printFlag;
	}
	public void setAddFlag(Integer addFlag) {
		if (null != addFlag) {
			this.addFlag = addFlag;
		} else {
			this.addFlag = null;
		}
	}
	public void setDeleteFlag(Integer deleteFlag) {
		if (null != deleteFlag) {
			this.deleteFlag = deleteFlag;
		} else {
			this.deleteFlag = null;
		}
	}
	public void setViewFlag(Integer viewFlag) {
		if (null != viewFlag) {
			this.viewFlag = viewFlag;
		} else {
			this.viewFlag = null;
		}
	}
	public void setPrintFlag(Integer printFlag) {
		if (null != printFlag) {
			this.printFlag = printFlag;
		} else {
			this.printFlag = null;
		}
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		if (null != userId) {
			this.userId = userId;
		} else {
			this.userId = null;
		}
	} 
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		if (null != userName) {
			this.userName = userName.trim();
		} else {
			this.userName = null;
		}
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
	public FormMaster getFormObj() {
		return formObj;
	}
	public void setFormObj(FormMaster formObj) {
		if (null != formObj) {
			this.formObj = formObj;
		} else {
			this.formObj = null;
		}
	}
	
	public int compareTo(UserRightsDetail arg0) {
		// TODO Auto-generated method stub
		return 1;
	}

		
}
	