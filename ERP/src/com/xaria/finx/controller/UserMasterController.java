 package com.xaria.finx.controller;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.UserServicesBO;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.model.RecordModifier;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.model.UserPasswordHistory;
import com.xaria.finx.model.UserSecuritySettings;
import com.xaria.finx.util.Helper;
import com.xaria.finx.util.XTCryptoService;
import com.xaria.finx.validator.PwdValidator;
import com.xaria.finx.validator.UserMasterValidator;


/**
 * 
 * @author Sathish
 * 		
 */
public class UserMasterController extends BaseController {
	protected GenericManager<UserMaster, Long> genericManager; 
    protected GenericManager<UserPasswordHistory, Long> userPasswordManager; 
    protected GenericManager<UserSecuritySettings, Long> securityManager;
    protected  static MasterBO masterManager;
    protected UserServicesBO userServiceManager;   
    protected static Logger _log = Logger.getLogger(UserMasterController.class);
    
	/**
	* Method loadMethod
    * @param request
	* @param response
	* @return
	* @throws Exception
	*/
    public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response)
    	throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>(); 
		try { 	
			clearAllError();
			UserMaster _userMaster = new UserMaster();
			_userMaster.setStatus(1);
			_userMaster.setUserType('B');		
			
			//Call methods - getDefaultValues
			getDefaultValues(_Map,request,_userMaster);
		
			BindException _BindException = new BindException(_userMaster,
			getCommandName(_userMaster));
			_ModelAndView = getModelViewObject("UserMaster.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		    }
		return _ModelAndView;
    }
    
    /**
	 * 
	 * @param companyId
	 * @return
	 * @throws Exception
	 */


	  public List<LabelValue> getBranch(String companyId) throws Exception {	
			
			if(companyId != null && companyId.trim().length() > 0) {
				
				List<LabelValue> defaultBranchList = masterManager.getCompanyBhList(Long.valueOf(companyId));
				Helper.getFirstElement(defaultBranchList, "C");
				return defaultBranchList;
			}	
			return null; 
		}
	   
	/**
	 * Method save
	 * @param request
	 * @param response
	 * @param _userMaster
	 * @return
	 * @throws Exception
	 */
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,
		UserMaster _userMaster) throws Exception {		
		
		ModelAndView _ModelAndView = null;			
		Map<String, Object> _Map = new HashMap<String, Object>();
		String succMsg = "",duplMsg = "",errorMsgCode="";	
		List<UserSecuritySettings> _UserSecuritySettingsList = null;
		Boolean minLengCheck = Boolean.FALSE,specialChar = Boolean.FALSE,numericalChar = Boolean.FALSE;
		Boolean alphaChar = Boolean.FALSE,upperCase = Boolean.FALSE,lowerCase = Boolean.FALSE;
		Boolean userPwdCheck = Boolean.FALSE, errorFlag = Boolean.FALSE;
		Long minLength = 0L;
		try { 	
			clearAllError();
			
			boolean duplicateFlag = Boolean.FALSE;	
			boolean roleChange=Boolean.FALSE;
			RecordModifier _Modifier = new RecordModifier();
			
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("userName");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_userMaster.getUserName()); 	
			
			_userMaster.setUserName(_userMaster.getUserName().trim().toLowerCase());
			_userMaster.setCheckAllFlag(1);
			
			// Check - Same User can't edit User Details
			if(_userMaster.getUserId() != null &&
					_userMaster.getUserId().equals(fetchUserID(request))) {
				
				addErrorMessage(Helper.getStaticMessage("User.sameUserErr"));
	   			
				//Call method -getDefaultValues 
				getDefaultValues(_Map,request,_userMaster);
	   			BindException _BindException = new BindException(_userMaster,
						getCommandName(_userMaster));			
				_ModelAndView = getModelViewObject("UserMaster.jsp", _Map,request,response);
				_ModelAndView.addAllObjects(_BindException.getModel());
				return _ModelAndView;
			}

			//Call Method - getManyRecordByQueryObject
			_UserSecuritySettingsList = securityManager.getManyRecordByQueryObject("GET_USER_SECURITY", 
								new String[]{}, new Object[]{});
			
			UserSecuritySettings _UserSecuritySettings = _UserSecuritySettingsList.get(0);
			
			/* Validate - Server Side Validation - Begins  	*/	
			if(null != _UserSecuritySettings.getSecurityType() && _UserSecuritySettings.getSecurityType() == 1){
			
				if(_UserSecuritySettings.getMinLengthPwd() != null){
				minLength=_UserSecuritySettings.getMinLengthPwd();
				minLengCheck = Boolean.TRUE;
				}				
				if(null!=_UserSecuritySettings.getSpecialChar() && _UserSecuritySettings.getSpecialChar() == 1 ){
					specialChar = Boolean.TRUE;
				}				
				if(null!=_UserSecuritySettings.getNumericalChar() && _UserSecuritySettings.getNumericalChar() == 1){
					numericalChar = Boolean.TRUE;
				}				
				if(null!=_UserSecuritySettings.getAlphaChar() && _UserSecuritySettings.getAlphaChar() == 1){
					alphaChar = Boolean.TRUE;
				}				
				if(null!=_UserSecuritySettings.getUpperCase() && _UserSecuritySettings.getUpperCase() == 1){
					upperCase = Boolean.TRUE;
				}				
				if(null!=_UserSecuritySettings.getLowerCase() && _UserSecuritySettings.getLowerCase() == 1){
					lowerCase = Boolean.TRUE;
				}				
				if(null!=_UserSecuritySettings.getPwdContain() && _UserSecuritySettings.getPwdContain() == 1){
					userPwdCheck = Boolean.TRUE;
				}			
			}
			
			/*Validate - for Server side -Begins */
			BindException genricErrors = bindObject(request, _userMaster ,new UserMasterValidator());			
			if (genricErrors.hasErrors()) {
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				//Call method -getDefaultValues 
				getDefaultValues(_Map,request,_userMaster);
	   			_ModelAndView = getModelViewObject("UserMaster.jsp", _Map,request,response);
				_ModelAndView.addAllObjects(genricErrors.getModel());					
				return _ModelAndView;
			}
			
			//Call Method - passwordCheck for validate the given password
			String newpasswordCheck = PwdValidator.passwordCheck(_userMaster.getPassword(),
				 true,minLengCheck,minLength,specialChar,numericalChar,alphaChar,upperCase,
				 lowerCase,userPwdCheck,_userMaster.getUserName(),_userMaster.getPassword());

			if ((!"null".equalsIgnoreCase(newpasswordCheck) && null!=newpasswordCheck) 
										&& _userMaster.getUserId()==null){
				
				_userMaster.setPasswordErr(Helper.getDynamicMessage(newpasswordCheck,
				   new String[] {String.valueOf(_UserSecuritySettings.getMinLengthPwd())}));
				
				errorFlag = Boolean.TRUE;
			} 
			
			if(null == _userMaster.getUserId()){
			if (!errorFlag && !_userMaster.getCnPassword().equals(
					_userMaster.getPassword())) {
				addErrorMessage(Helper.getStaticMessage("Password.mismatch"));
				errorFlag = Boolean.TRUE;
				}
			}
			/*Validate - for Server Side  - Ends*/

			
			if(_userMaster.getUserId() == null) { 
				
				//Call Method - isDuplicateRecord for checking the duplicate of the User Name
				duplicateFlag = genericManager.isDuplicateRecord("UserMaster", columnNames,
											valuesList,null,null);
				duplMsg=_userMaster.getUserName();	
				errorMsgCode = "UserMaster.duplicateName";
				
				_userMaster.setLastLoginTime(new Timestamp(System.currentTimeMillis()));
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_userMaster.setRecordModifier(_Modifier);	
				_userMaster.setVisitOnce('N');
				_userMaster.setPwdStatus('Y');
				
				succMsg = "UserMaster.save";
				
			} else {
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("userId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_userMaster.getUserId().toString());
				
				//Call Method - isDuplicateRecord for checking the duplicate of the User Name
				duplicateFlag = genericManager.isDuplicateRecord("UserMaster", columnNames,
													valuesList,idColumnNames,idValuesList);
				
				duplMsg=_userMaster.getUserName();
				errorMsgCode = "UserMaster.duplicateName";
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_userMaster.setRecordModifier(_Modifier);	
				UserMaster password = genericManager.get(UserMaster.class,
						_userMaster.getUserId());		
				_userMaster.setPassword(XTCryptoService.decrypt(password.getPassword()));
				
				if(_userMaster.getRoleId() != _userMaster.getOldRoleId()) {
					roleChange=Boolean.TRUE;
				}
				succMsg = "UserMaster.update";
			 }

			if (duplicateFlag) {
				getDefaultValues(_Map,request,_userMaster);
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
							new String[] {duplMsg}));
			} else if(errorFlag) {
				//Call methods - getDefaultValues, getBranchList
				getDefaultValues(_Map,request,_userMaster);
				_ModelAndView = getModelViewObject("UserMaster.jsp", _Map,request,response);
				BindException _BindException = new BindException(
						_userMaster, getCommandName(_userMaster));
				_ModelAndView.addAllObjects(_BindException.getModel());
			}else {
				_userMaster.setPassword(XTCryptoService.encrypt(
						_userMaster.getPassword()));
				
				//Call BO method - saveUserBranch
				userServiceManager.saveUserBranch(_userMaster,roleChange);
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
						new String[]{_userMaster.getUserName()}));	
				_userMaster = new UserMaster();
				_userMaster.setStatus(1);
				_userMaster.setUserType('B');
				
				//Call method - getDefaultValues, getBranchList
				getDefaultValues(_Map,request,_userMaster);
			}
			
			BindException _BindException = new BindException(_userMaster,
					getCommandName(_userMaster));
			_ModelAndView = getModelViewObject("UserMaster.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());				
		} catch (Exception e) {
		
			_log.error(e.getMessage(), e); throw e;
		}		
		
		return _ModelAndView;		
	}
		   
	/**
	 * Method editUserMethod  
	 * @param request
	 * @param response
	 * @param _userMaster
	 * @return
	 * @throws Exception
	 */
	public ModelAndView editUserMethod(HttpServletRequest request,HttpServletResponse response,
	    UserMaster _userMaster) throws Exception {		
		ModelAndView _ModelAndView = null;			
		Map<String, Object> _Map = new HashMap<String, Object>(); 
		try { 			
			clearAllError();
			
			//Call method - get UserMaster Values
			_userMaster = genericManager.get(UserMaster.class,_userMaster.getUserId());
			_userMaster.setOldRoleId(_userMaster.getRoleId());
			
			//Call method - getDefaultValues, getBranchList, getWarehouseList
			getDefaultValues(_Map,request,_userMaster);
			
			List<LabelValue> defaultBranchList = getBranch(String.valueOf(_userMaster.getCompanyId()));
	   		_Map.put("defaultBranchList",defaultBranchList);
	   		
			BindException _BindException = new BindException(_userMaster,
						getCommandName(_userMaster));
			_ModelAndView = getModelViewObject("UserMaster.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());				
		} catch (Exception e) {
				_log.error(e.getMessage(), e); throw e;
		}				
		return _ModelAndView;
	}
	 
	 /**
	  * Method getDefaultValues
	  * @param _Map
	  * @throws Exception
	  */	 	
	private void getDefaultValues(Map<String, Object> _Map,HttpServletRequest request,UserMaster _userMaster) throws Exception {		
		
	
		_Map.put("userstatus", Helper.getKeyList("common_status", null, null));
		
		List<LabelValue> userTypeList = new ArrayList<LabelValue>();
		
		for(int i=1;i<=3;i++){
			
			LabelValue _LabelValue = new LabelValue();
			
			if(i==1){
				_LabelValue.setLabel("Branch User");
				_LabelValue.setValue("B");
			}
			if(i==2){
				_LabelValue.setLabel("Admin");
				_LabelValue.setValue("A");
			}
			if(i==3){
				_LabelValue.setLabel("Manager");
				_LabelValue.setValue("M");
			}
			userTypeList.add(_LabelValue);
		}
		_Map.put("userTypeList", userTypeList);
		
		List<UserSecuritySettings> _UserSecuritySettingsList = securityManager.getAllRecords(UserSecuritySettings.class);
		UserSecuritySettings _UserSecuritySettings = _UserSecuritySettingsList.get(0);
		
		List<String> passwordMsgList = new  ArrayList<String>();
		
		if(null != _UserSecuritySettings.getSecurityType() && _UserSecuritySettings.getSecurityType() == 1) {
			
			if(null != _UserSecuritySettings.getMinLengthPwd()) {
				passwordMsgList.add(Helper.getDynamicMessage("Common.shouldBeMinLength",
						new String[] {String.valueOf(_UserSecuritySettings.getMinLengthPwd())}));
			}
			if(null != _UserSecuritySettings.getSpecialChar() && _UserSecuritySettings.getSpecialChar() == 1) {
				passwordMsgList.add(Helper.getStaticMessage("Common.specialCharRequired"));
			}
			if(null != _UserSecuritySettings.getNumericalChar() && _UserSecuritySettings.getNumericalChar() == 1) {
				passwordMsgList.add(Helper.getStaticMessage("Common.numberRequired"));
			}
			if(null != _UserSecuritySettings.getUpperCase() && _UserSecuritySettings.getUpperCase() == 1) {
				passwordMsgList.add(Helper.getStaticMessage("Common.upperRequired"));
			}
			if(null != _UserSecuritySettings.getLowerCase() && _UserSecuritySettings.getLowerCase() == 1) {
				passwordMsgList.add(Helper.getStaticMessage("Common.lowerRequired"));
			}
			if(null != _UserSecuritySettings.getPwdContain() && _UserSecuritySettings.getPwdContain() == 1) {
				passwordMsgList.add(Helper.getStaticMessage("Common.pwdCheck"));	
			}
		}
		_Map.put("passwordMsgList", passwordMsgList);
		_Map.put("passwordMsgListSize", passwordMsgList.size());
		
		//Call for - CompanybranchList	
		List<LabelValue> defaultBranchList = masterManager.getCompanyBhList(_userMaster.getUserId());
		Helper.getFirstElement(defaultBranchList, "C");
		_Map.put("defaultBranchList", defaultBranchList);
		
		List<LabelValue> staffRoleList = masterManager.getStaffRoleList();
		Helper.getFirstElement(staffRoleList, "C");
		_Map.put("staffRoleList", staffRoleList);
		
		List<LabelValue> companyList = masterManager.getCompanyList();
		Helper.getFirstElement(companyList, "C");
		_Map.put("companyList", companyList);
	}
	

	public GenericManager<UserMaster, Long> getGenericManager() {
		return genericManager;
	}
	
	public void setGenericManager(GenericManager<UserMaster, Long> genericManager) {
		this.genericManager = genericManager;
	}
	

	
	
	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		UserMasterController.masterManager = masterManager;
	}

	public GenericManager<UserPasswordHistory, Long> getUserPasswordManager() {
		return userPasswordManager;
	}

	public void setUserPasswordManager(
			GenericManager<UserPasswordHistory, Long> userPasswordManager) {
		if (null != userPasswordManager) {
			this.userPasswordManager = userPasswordManager;
		} else {
			this.userPasswordManager = null;
		}
	}

	public GenericManager<UserSecuritySettings, Long> getSecurityManager() {
		return securityManager;
	}

	public void setSecurityManager(
			GenericManager<UserSecuritySettings, Long> securityManager) {
		if (null != securityManager) {
			this.securityManager = securityManager;
		} else {
			this.securityManager = null;
		}
	}

	public UserServicesBO getUserServiceManager() {
		return userServiceManager;
	}

	public void setUserServiceManager(UserServicesBO userServiceManager) {
		this.userServiceManager = userServiceManager;
	}
	
	

}