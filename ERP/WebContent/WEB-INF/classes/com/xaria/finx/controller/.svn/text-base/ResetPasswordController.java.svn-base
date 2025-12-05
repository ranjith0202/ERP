package com.xaria.finx.controller;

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
import com.xaria.finx.model.ResetPassword;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.model.UserPasswordHistory;
import com.xaria.finx.model.UserSecuritySettings;
import com.xaria.finx.util.Helper;
import com.xaria.finx.validator.PwdValidator;
import com.xaria.finx.validator.ResetPasswordValidator;

/**
 * 
 * @author Venkatesh
 *
 */

public class ResetPasswordController extends BaseController {
	protected GenericManager<ResetPassword, Long> genericManager;
	protected GenericManager<UserMaster, Long> userManager;
	protected GenericManager<UserSecuritySettings, Long> securityManager;
	protected GenericManager<UserPasswordHistory, Long> passwordManager;
	protected UserServicesBO userServiceManager; 
	protected static Logger _log = Logger.getLogger(ResetPasswordController.class);
	String USER_LANGUAGE="";
	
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
			ResetPassword _ResetPassword = new ResetPassword();		
			getDefaultValues(_Map, request);
			BindException _BindException = new BindException(_ResetPassword,
			    	       getCommandName(_ResetPassword));
			_ModelAndView = getModelViewObject("ResetPassword.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
	  } catch (Exception e) {
		_log.error(e.getMessage(), e);throw e;
	  }
	  return _ModelAndView;
	}
	
	/**
	 * Method save
	 * @param request
	 * @param response
	 * @param _ResetPassword
	 * @return
	 * @throws Exception
	 */
	public ModelAndView save(HttpServletRequest request,
	    HttpServletResponse response, ResetPassword _ResetPassword)throws Exception {
	    ModelAndView _ModelAndView = null;
	    Map<String, Object> _Map = new HashMap<String, Object>();
	    String succMsg = "";
	    Boolean minLengCheck = Boolean.FALSE,specialChar = Boolean.FALSE,numericalChar = Boolean.FALSE,
		alphaChar = Boolean.FALSE,upperCase = Boolean.FALSE,lowerCase = Boolean.FALSE,
		userPwdCheck = Boolean.FALSE;
		Long minLength = 0L;
	    try {
			clearAllError(); 	
			
			if(_ResetPassword.getUserId() != null &&
					_ResetPassword.getUserId().equals(fetchUserID(request))) {
				addErrorMessage(Helper.getStaticMessage("User.sameUserErr"));
	   			
				//Call method -getDefaultValues 
	   			getDefaultValues(_Map,request);
	   			BindException _BindException = new BindException(_ResetPassword,
						getCommandName(_ResetPassword));			
				_ModelAndView = getModelViewObject("ResetPassword.jsp", _Map,request,response);
				_ModelAndView.addAllObjects(_BindException.getModel());
				return _ModelAndView;
			}
			/*if(_ResetPassword.getUserId() != null) {
				UserMaster loginUserObj=userManager.get(UserMaster.class, fetchUserID(request));
				UserMaster givenUserObj=userManager.get(UserMaster.class,_ResetPassword.getUserId());
				String loggedMsg=null;
				
				loggedMsg=userServiceManager.validUserCheckUpdate(givenUserObj,loginUserObj,Boolean.FALSE);	
				if(null !=loggedMsg) {
					addErrorMessage(Helper.getDynamicMessage(loggedMsg,
							new String[] {loginUserObj.getErrMsgAllBranch()}));
					
					//Call methods - getDefaultValues, getBranchList
					getDefaultValues(_Map,request);
					BindException _BindException = new BindException(_ResetPassword,
							getCommandName(_ResetPassword));
					_ModelAndView = getModelViewObject("ResetPassword.jsp", _Map,request,response);
					_ModelAndView.addAllObjects(_BindException.getModel());		
					return _ModelAndView;
				}
			}*/
			BindException genricErrors = bindObject(request, _ResetPassword ,
					 new ResetPasswordValidator()); 			
			if (genricErrors.hasErrors()) {	 
				//Call method -getDefaultValues 
	   			getDefaultValues(_Map,request);
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));			
				_ModelAndView = getModelViewObject("ResetPassword.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());					
				return _ModelAndView;
			}
			
			Long userId = _ResetPassword.getUserId();
			UserMaster _userMaster = userManager.get(UserMaster.class, userId);
			
			List<UserSecuritySettings> _UserSecuritySettingsList = securityManager.getAllRecords(UserSecuritySettings.class);
			UserSecuritySettings _UserSecuritySettings = _UserSecuritySettingsList.get(0);
			
			/*Validate - Server Side Validation - Begins */		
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
			//Call Method - passwordCheck for validate the given password
			String newpasswordCheck = PwdValidator.passwordCheck(_ResetPassword.getNewPassword(),
					true,minLengCheck,minLength,specialChar,numericalChar,alphaChar,
					upperCase,lowerCase,userPwdCheck,_userMaster.getUserName(),_ResetPassword.getNewPassword());
			
			if (null != newpasswordCheck ) {			  
			
				_ResetPassword.setNewPasswordErr(Helper.getDynamicMessage(newpasswordCheck,
				   new String[] {String.valueOf(_UserSecuritySettings.getMinLengthPwd())}));
				//Call method -getDefaultValues 
	   			getDefaultValues(_Map,request);
			    addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				_ModelAndView = getModelViewObject("ResetPassword.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());					
				return _ModelAndView;
			}
			 /* Server side validation - Ends */
			
			long userNewId = fetchUserID(request);
		    
			//Call BO Method - for Save 
			userServiceManager.saveResetPwd(_ResetPassword,userNewId);
			
			succMsg ="Password.reset";
			_Map.put("successMsg", Helper.getDynamicMessage(succMsg, 
					new String[]{_ResetPassword.getUserName()}));
			_ResetPassword = new ResetPassword();
			getDefaultValues(_Map, request);
			_ModelAndView = getModelViewObject("ResetPassword.jsp",  _Map,request,response);
			BindException _BindException = new BindException(
					_ResetPassword, getCommandName(_ResetPassword));
			_ModelAndView.addAllObjects(_BindException.getModel());
			
	   } catch (Exception e) {
		_log.error(e.getMessage(), e);throw e;
	   }
	   return _ModelAndView;
	}
	
	 /**
	  * Method editUserMethod
	  * @param request
	  * @param response
	  * @param _ResetPassword
	  * @return
	  * @throws Exception
	  */
	public ModelAndView editUserMethod(HttpServletRequest request,
		HttpServletResponse response,ResetPassword _ResetPassword) throws Exception {
	    ModelAndView _ModelAndView = null;
	    Map<String, Object> _Map = new HashMap<String, Object>(); 
        try { 			
			clearAllError();
			UserMaster _userMaster = userManager.get(UserMaster.class,_ResetPassword.getUserId());
			_ResetPassword.setUserName(_userMaster.getUserName());
			getDefaultValues(_Map, request);
			BindException _BindException = new BindException(_ResetPassword,
					getCommandName(_ResetPassword));
			_ModelAndView = getModelViewObject("ResetPassword.jsp",_Map,request,response);			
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
	private void getDefaultValues(Map<String, Object> _Map,HttpServletRequest request) throws Exception {	
		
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
		
	}	
	
	public GenericManager<UserMaster, Long> getUserManager() {
		return userManager;
	}

	public void setUserManager(GenericManager<UserMaster, Long> userManager) {
		this.userManager = userManager;
	}

	public GenericManager<ResetPassword, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<ResetPassword, Long> genericManager) {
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
