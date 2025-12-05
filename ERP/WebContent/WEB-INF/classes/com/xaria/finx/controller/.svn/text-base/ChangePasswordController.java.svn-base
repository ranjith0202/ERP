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
import com.xaria.finx.bo.UserServicesBO;
import com.xaria.finx.model.ChangePassword;
import com.xaria.finx.model.RecordModifier;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.model.UserPasswordHistory;
import com.xaria.finx.model.UserSecuritySettings;
import com.xaria.finx.util.Helper;
import com.xaria.finx.util.XTCryptoService;
import com.xaria.finx.validator.ChangePasswordValidator;
import com.xaria.finx.validator.PwdValidator;

/**
 * 
 * @author Venkatesh
 *
 */
public class ChangePasswordController extends BaseController {
	protected GenericManager<UserMaster, Long> genericManager;
	protected GenericManager<UserSecuritySettings, Long> securityManager;
	protected GenericManager<UserPasswordHistory, Long> passwordManager;
	protected UserServicesBO userServiceManager; 
	protected static Logger _log = Logger
			.getLogger(ChangePasswordController.class);

	/**
	 * Method loadMethod
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
		HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 
		try {
			clearAllError();
			ChangePassword _ChangePassword = new ChangePassword();
			getDefaultValues(_Map, request);
			BindException _BindException = new BindException(_ChangePassword,
					getCommandName(_ChangePassword));
			_ModelAndView = getModelViewObject("ChangePassword.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}
	
	/**
	 * Method save - ChangePassword
	 * @param request
	 * @param response
	 * @param _ChangePassword
	 * @return
	 * @throws Exception
	 */
	public ModelAndView save(HttpServletRequest request,
		HttpServletResponse response, ChangePassword _ChangePassword) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 
		List<UserPasswordHistory> _UserPasswordList = null;
		List<UserSecuritySettings> _UserSecuritySettingsList = null;
		UserPasswordHistory _UserPassword = new UserPasswordHistory();
		RecordModifier _Modifier = new RecordModifier();
		Boolean minLengCheck = Boolean.FALSE,specialChar = Boolean.FALSE,numericalChar = Boolean.FALSE,
		alphaChar = Boolean.FALSE,upperCase = Boolean.FALSE,lowerCase = Boolean.FALSE,
		userPwdCheck = Boolean.FALSE,dupflag = Boolean.FALSE;
		Long minLength = 0L;
		try {
			clearAllError();
			
			BindException genricErrors = bindObject(request, _ChangePassword ,
					 new ChangePasswordValidator()); 			
			if (genricErrors.hasErrors()) {	 
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				getDefaultValues(_Map, request);
				_ModelAndView = getModelViewObject("ChangePassword.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());					
				return _ModelAndView;
			}

			//Fetching - UserId
			Long userId = fetchUserID(request);	
			_ChangePassword.setUserId(userId);
			
			//Call Method - get UserMaster,UserPasswordHistory,UserSecuritySettings
			UserMaster _userMaster = genericManager.get(UserMaster.class, userId); 
			
			_UserPasswordList = passwordManager.getManyRecordByQueryObject("GET_PASSWORD_HISTORY", 
									new String[]{"userIdParam"}, new Object[]{userId});	
			
			_UserSecuritySettingsList = securityManager.getAllRecords(UserSecuritySettings.class);			
			UserSecuritySettings _UserSecuritySettings = _UserSecuritySettingsList.get(0);
			
			/* Checking - old passwords */
			if(null != _ChangePassword.getOldPassword() && _ChangePassword.getOldPassword().trim().length()>0){
				if (!XTCryptoService.decrypt ( _userMaster.getPassword()).
										equals(_ChangePassword.getOldPassword())) {				
					addErrorMessage(Helper.getStaticMessage("Password.invalidPassword"));
					getDefaultValues(_Map, request);
					_ModelAndView = getModelViewObject("ChangePassword.jsp", _Map,request,response);			
					_ModelAndView.addAllObjects(genricErrors.getModel());					
					return _ModelAndView;
				}
			} 		
			
			/* Checking  - for Password As Same In History - Begins */		
			if(_UserPasswordList.size() > 0) {
				for (UserPasswordHistory userPasswordHistory : _UserPasswordList) { 
					if(!dupflag){						
					  if(_ChangePassword.getNewPassword().equals
							  (XTCryptoService.decrypt(userPasswordHistory.getPassword()))){							    
						    addErrorMessage(Helper.getStaticMessage("Common.samePwdCheck"));
						   getDefaultValues(_Map, request);
							_ModelAndView = getModelViewObject("ChangePassword.jsp", _Map,request,response);			
							_ModelAndView.addAllObjects(genricErrors.getModel());					
							return _ModelAndView;
					  }
					}				
				}
			}			 
			/* Checking  - for Password As Same In History - Ends */
			
			/*Validate - Server Side Validation - Begins */			
			if(null != _UserSecuritySettings.getSecurityType() && _UserSecuritySettings.getSecurityType() == 1){
			
				if(null != _UserSecuritySettings.getMinLengthPwd()) {					
					minLength = _UserSecuritySettings.getMinLengthPwd();
					minLengCheck = Boolean.TRUE;
				}				
				if(null !=_UserSecuritySettings.getSpecialChar() && _UserSecuritySettings.getSpecialChar() == 1 ){
					specialChar = Boolean.TRUE;
				}					
				if(null !=_UserSecuritySettings.getNumericalChar() && _UserSecuritySettings.getNumericalChar() == 1){
					numericalChar = Boolean.TRUE;
				}				
				if(null !=_UserSecuritySettings.getAlphaChar() && _UserSecuritySettings.getAlphaChar() == 1){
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
			 
				//Call Method - passwordCheck for validate the given password
				String newpasswordCheck = PwdValidator.passwordCheck(_ChangePassword.getNewPassword(),
						 true,minLengCheck,minLength,specialChar,numericalChar,alphaChar,upperCase,
						 lowerCase,userPwdCheck,_userMaster.getUserName(),_ChangePassword.getNewPassword());
				
		    	if (null != newpasswordCheck ) {	 
		    		 
		    		_ChangePassword.setNewPasswordErr(Helper.getDynamicMessage(newpasswordCheck,
					   new String[] {String.valueOf(_UserSecuritySettings.getMinLengthPwd())}));
		    		 
					addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
					getDefaultValues(_Map, request);
					_ModelAndView = getModelViewObject("ChangePassword.jsp", _Map,request,response);			
					_ModelAndView.addAllObjects(genricErrors.getModel());					
					return _ModelAndView;
				}
			}
	    	/* Validate - Server side validation - Ends */
			
			/* Inserting Data Into Password History - Begins */						
			String password = XTCryptoService.encrypt(_ChangePassword.getNewPassword());
			_UserPassword.setPassword(password);
			_UserPassword.setUserId(fetchUserID(request));			
			_Modifier.setCreatedBy(fetchUserID(request));
			_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
			_UserPassword.setRecordModifier(_Modifier);
			
			long userNewId = fetchUserID(request);
			 
			//Call Method - Save				
			userServiceManager.saveChangePwd(_ChangePassword,_UserPassword,Boolean.FALSE,_UserPasswordList,_UserSecuritySettings,userNewId);
			_ChangePassword = new ChangePassword();
			_Map.put("successMsg", Helper.getStaticMessage("Password.change" ));
			getDefaultValues(_Map, request);
			_ModelAndView = getModelViewObject("ChangePassword.jsp", _Map,request,response);
			BindException _BindException = new BindException(
						_ChangePassword, getCommandName(_ChangePassword));
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}

	/**
	  * Method getDefaultValues
	  * @param _Map
	  * @throws Exception
	  */	 	
	private void getDefaultValues(Map<String, Object> _Map,HttpServletRequest request) throws Exception {		
	
		UserMaster _UserMaster = genericManager.get(UserMaster.class, fetchUserID(request));
		_Map.put("userName", _UserMaster.getUserName());
		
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
			if(null != _UserSecuritySettings.getPwdNonRep()) {
				passwordMsgList.add(Helper.getDynamicMessage("Common.repeatCheck",
						new String[] {String.valueOf(_UserSecuritySettings.getPwdNonRep())}));	
			}
		}		
		
		_Map.put("passwordMsgList", passwordMsgList);
		_Map.put("passwordMsgListSize", passwordMsgList.size());
	}	
	
	
	public GenericManager<UserMaster, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<UserMaster, Long> genericManager) {
		this.genericManager = genericManager;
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

	public GenericManager<UserPasswordHistory, Long> getPasswordManager() {
		return passwordManager;
	}

	public void setPasswordManager(
			GenericManager<UserPasswordHistory, Long> passwordManager) {
		if (null != passwordManager) {
			this.passwordManager = passwordManager;
		} else {
			this.passwordManager = null;
		}
	}

	public UserServicesBO getUserServiceManager() {
		return userServiceManager;
	}

	public void setUserServiceManager(UserServicesBO userServiceManager) {
		this.userServiceManager = userServiceManager;
	}

}
