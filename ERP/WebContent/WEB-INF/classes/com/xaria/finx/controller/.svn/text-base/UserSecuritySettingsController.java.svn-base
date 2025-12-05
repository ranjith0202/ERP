package com.xaria.finx.controller;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.model.RecordModifier;
import com.xaria.finx.model.UserSecuritySettings;
import com.xaria.finx.util.Helper;
import com.xaria.finx.validator.UserSecuritySettingsValidator;

/**
 * 
 * @author Sitrarasan
 *
 */

public class UserSecuritySettingsController extends BaseController{
	protected GenericManager<UserSecuritySettings, Long> genericManager;
	private ServicesBO serviceManager;
	protected static Logger _log = Logger.getLogger(UserSecuritySettingsController.class);
   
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
			UserSecuritySettings _userSecuritySettings = new UserSecuritySettings();
			
			List<UserSecuritySettings> userSecuritySettingsList =genericManager.getAllRecords(UserSecuritySettings.class);
			_userSecuritySettings = userSecuritySettingsList.get(0);
			
			if(null != _userSecuritySettings.getMinLengthPwd()) {				
				_userSecuritySettings.setMinLengthStr(String.valueOf(_userSecuritySettings.getMinLengthPwd()));
			}else {
		    	_userSecuritySettings.setMinLengthStr("");
		    }
			if(null != _userSecuritySettings.getForcePwdChange()) {
				_userSecuritySettings.setForcePwdChangeStr(_userSecuritySettings.getForcePwdChange());
			}else {
		    	_userSecuritySettings.setForcePwdChangeStr("");
		    }
			if(null != _userSecuritySettings.getLoginAttemph()) {
				_userSecuritySettings.setLoginAttemphStr(String.valueOf(_userSecuritySettings.getLoginAttemph()));
			}else {
		    	_userSecuritySettings.setLoginAttemphStr("");
		    }
			if(null != _userSecuritySettings.getPwdNonRep()) {
			_userSecuritySettings.setPwdNonRepStr(String.valueOf(_userSecuritySettings.getPwdNonRep()));
			}else {
		    	_userSecuritySettings.setPwdNonRepStr("");
		    }
			if(null != _userSecuritySettings.getUserMax()) {
				_userSecuritySettings.setUserMaxStr(String.valueOf(_userSecuritySettings.getUserMax()));
			}else {
		    	_userSecuritySettings.setUserMaxStr("");
		    }
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_userSecuritySettings,
					getCommandName(_userSecuritySettings));
			_ModelAndView = getModelViewObject("UserSecuritySettings.jsp" , _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
	    return _ModelAndView;
    }   
   
    /**
     * Method save
     * @param request
     * @param response
     * @param _userSecuritySettings
     * @return
     * @throws Exception
     */
    public ModelAndView save(HttpServletRequest request,HttpServletResponse response,
		UserSecuritySettings _userSecuritySettings) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 
		String succMsg = ""; 
		try {
			clearAllError();
			
			/*Validation for user security setting -Begins*/
			BindException genricErrors = bindObject(request, _userSecuritySettings ,
											new UserSecuritySettingsValidator());	
			
			if (genricErrors.hasErrors()) {
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map,request);
				_ModelAndView = getModelViewObject("UserSecuritySettings.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());
				return _ModelAndView;
			}  
			/*Validation for user security setting - Ends*/
						
		    RecordModifier _Modifier = new RecordModifier();
		    
		    if(_userSecuritySettings.getUserSecSettingsId() == null) {
		    	
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_userSecuritySettings.setRecordModifier(_Modifier);
				succMsg = "UserSecuritySettings.Save";
				
		    } else {
				
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System
						.currentTimeMillis()));
				_userSecuritySettings.setRecordModifier(_Modifier);
				succMsg = "UserSecuritySettings.Update";
			
		    }
			
		    if(null != _userSecuritySettings.getMinLengthStr() && 
		    				_userSecuritySettings.getMinLengthStr().trim().length()>0) {
		    	_userSecuritySettings.setMinLengthPwd(Long.valueOf(_userSecuritySettings.getMinLengthStr()));
		    }else {
		    	_userSecuritySettings.setMinLengthPwd(null);
		    }
		    if(null != _userSecuritySettings.getForcePwdChangeStr() &&
		    				_userSecuritySettings.getForcePwdChangeStr().trim().length()>0) {
		    	_userSecuritySettings.setForcePwdChange(_userSecuritySettings.getForcePwdChangeStr());
		    }else {
		    	_userSecuritySettings.setForcePwdChange(null);
		    }
		    if(null != _userSecuritySettings.getUserMaxStr() &&
		    				_userSecuritySettings.getUserMaxStr().trim().length()>0) {
		    	_userSecuritySettings.setUserMax(Integer.valueOf(_userSecuritySettings.getUserMaxStr()));
		    }else {
		    	_userSecuritySettings.setUserMax(null);
		    }
		    if(null != _userSecuritySettings.getPwdNonRepStr() && 
		    				_userSecuritySettings.getPwdNonRepStr().trim().length()>0) {
		    	_userSecuritySettings.setPwdNonRep(Integer.valueOf(_userSecuritySettings.getPwdNonRepStr()));
		    }else {
		    	_userSecuritySettings.setPwdNonRep(null);
		    }
		    if(null != _userSecuritySettings.getLoginAttemphStr() && 
		    				_userSecuritySettings.getLoginAttemphStr().trim().length()>0) {
		    	_userSecuritySettings.setLoginAttemph(Integer.valueOf(_userSecuritySettings.getLoginAttemphStr()));
		    }else {
		    	_userSecuritySettings.setLoginAttemph(null);
		    }		    
		    
		    //Call Method - serviceManager
			serviceManager.saveUserPwd(_userSecuritySettings);
			
			_Map = new HashMap<String, Object>();
			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
					 new String[]{}));

			//Call method - getDefaultValues
		    getDefaultValues(_Map,request);
		    BindException _BindException = new BindException(_userSecuritySettings,
		    				getCommandName(_userSecuritySettings));
		    _ModelAndView = getModelViewObject("UserSecuritySettings.jsp", _Map,request,response);
		    _ModelAndView.addAllObjects(_BindException.getModel());
	    } catch (Exception e) {
		     _log.error(e.getMessage(), e); throw e;
	      }
	    return _ModelAndView;
    }

	/**
	 * Method getDefaultValues
	 * @param _Map
	 * @param request
	 * @throws Exception
	 */
    private void getDefaultValues(Map<String, Object> _Map,HttpServletRequest request) 
    throws Exception {
	    _Map.put("orderType", Helper.getKeyList("security_type", null, null));	
	    _Map.put("yesList", Helper.getKeyList("common_applicable", null, 
	    					new String[]{String.valueOf(0)}));	
    }

	public GenericManager<UserSecuritySettings, Long> getGenericManager() {
		return genericManager;
	}
	
	public void setGenericManager(GenericManager<UserSecuritySettings, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}
	
}



