package com.xaria.finx.controller;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.UserServicesBO;
import com.xaria.finx.common.Application;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.util.Helper;
import com.xaria.finx.validator.UserUpdateValidator;


/**
 * 
 * @author Prabhu
 * 
 */
public class UserUpdateController extends BaseController {
	protected GenericManager<UserMaster, Long> genericManager;
	protected UserServicesBO userServiceManager;
    protected static Logger _log = Logger.getLogger(UserUpdateController.class);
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
			
			//Call methods - getDefaultValues
			getDefaultValues(_Map,request);	
		
			BindException _BindException = new BindException(_userMaster,
					getCommandName(_userMaster));
			_ModelAndView = getModelViewObject("UserUpdate.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		    }
		return _ModelAndView;
    }
    
    /**
	 * Method - save
	 * @param request
	 * @param response
	 * @param _userMaster
	 * @return
	 * @throws Exception
	 */
    public ModelAndView save(HttpServletRequest request,
    		HttpServletResponse response,UserMaster _userMaster) throws Exception {
    		ModelAndView _ModelAndView = null;
    		Map<String, Object> _Map = new HashMap<String, Object>();		
    		String succMsg = "";
    		try {
    			clearAllError();
    			
    			if(_userMaster.getUserId() != null &&
    					_userMaster.getUserId().equals(fetchUserID(request))) {
    				addErrorMessage(Helper.getStaticMessage("User.sameUserErr"));
    				_userMaster.setCurrentStatus(_userMaster.getStatus());
    				//Call method -getDefaultValues 
    	   			getDefaultValues(_Map,request);
    	   			BindException _BindException = new BindException(_userMaster,
    						getCommandName(_userMaster));			
    				_ModelAndView = getModelViewObject("UserUpdate.jsp", _Map,request,response);
    				_ModelAndView.addAllObjects(_BindException.getModel());
    				return _ModelAndView;
    			}
    			
    			/*if(_userMaster.getUserId() != null) {
    				UserMaster loginUserObj=genericManager.get(UserMaster.class, fetchUserID(request));
    				UserMaster givenUserObj=genericManager.get(UserMaster.class,_userMaster.getUserId());
    				String loggedMsg=null;
    				
    				loggedMsg=userServiceManager.validUserCheckUpdate(givenUserObj,loginUserObj,Boolean.FALSE);	
    				if(null !=loggedMsg) {
    					addErrorMessage(Helper.getDynamicMessage(loggedMsg,
    							new String[] {loginUserObj.getErrMsgAllBranch()}));
    					
    					//Call methods - getDefaultValues, getBranchList
    					getDefaultValues(_Map,request);
    					BindException _BindException = new BindException(_userMaster,
    							getCommandName(_userMaster));
    					_ModelAndView = getModelViewObject("UserUpdate.jsp", _Map,request,response);
    					_ModelAndView.addAllObjects(_BindException.getModel());		
    					return _ModelAndView;
    				}
    			}*/
    			
    			/* Validate - for Server Side Validation - Begins */
    			BindException genricErrors = bindObject(request, _userMaster 
    										,new UserUpdateValidator());
    			
    			if (genricErrors.hasErrors()) {					
    				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
    			
    				//Call method - getDefaultValues
    				getDefaultValues(_Map,request);					 		
    				_ModelAndView = getModelViewObject("UserUpdate.jsp", 
    								_Map,request,response);			
    				_ModelAndView.addAllObjects(genricErrors.getModel());
    				
    				return _ModelAndView;
    			}      				
    			/* validate - for Server Side Validation - Ends */
    			
    			 Timestamp lastPwdReset = new Timestamp(System.currentTimeMillis());
    			 long userId=fetchUserID(request);
    			 UserMaster _UserMaster = genericManager.get(UserMaster.class, _userMaster.getUserId());
    			 
    			if(_userMaster.getStatus() == 1) {      				
					 succMsg = "UserStatusInactive.active";					 
    			}else {   				 
    				 succMsg = "UserStatusInactive.inactive";
    			}
    			
    			//Call BO method - saveUser
 				userServiceManager.saveUserUpdate(_userMaster,userId,lastPwdReset,_UserMaster);
    			_Map = new HashMap<String, Object>();
    			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
    					 new String[]{_userMaster.getUserName()}));
    			_userMaster = new UserMaster();
    			_userMaster.setStatus(1);
    			
    			//Call method - getDefaultValues
    			getDefaultValues(_Map,request);
    			BindException _BindException = new BindException(_userMaster,
    					getCommandName(_userMaster));
    			
    			_ModelAndView = getModelViewObject("UserUpdate.jsp", _Map,request,response);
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
			_userMaster.setCurrentStatus(_userMaster.getStatus());
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);	
			BindException _BindException = new BindException(_userMaster,
						getCommandName(_userMaster));
			_ModelAndView = getModelViewObject("UserUpdate.jsp", _Map,request,response);			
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
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response,
	    UserMaster _userMaster) throws Exception {		
		ModelAndView _ModelAndView = null;			
		Map<String, Object> _Map = new HashMap<String, Object>(); 
		try { 			
			clearAllError();
			
			if(Helper.getAppPropertyBoolean("SIMULTANEOUS_LOGIN")) {		
				
				Application.userSessionMap.remove(_userMaster.getUserId());
			}
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);	
			BindException _BindException = new BindException(_userMaster,
						getCommandName(_userMaster));
			_ModelAndView = getModelViewObject("UserUpdate.jsp", _Map,request,response);			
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
	private void getDefaultValues(Map<String, Object> _Map,HttpServletRequest request) 
		throws Exception {		
		  
		_Map.put("userStatus", Helper.getKeyList("common_status", null, null));
	}
		
	public GenericManager<UserMaster, Long> getGenericManager() {
		return genericManager;
	}
	
	public void setGenericManager(GenericManager<UserMaster, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public UserServicesBO getUserServiceManager() {
		return userServiceManager;
	}

	public void setUserServiceManager(UserServicesBO userServiceManager) {
		this.userServiceManager = userServiceManager;
	}
	
}