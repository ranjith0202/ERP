package com.xaria.finx.controller;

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
import com.xaria.finx.validator.LoginRemoverValidator;


/**
 * 
 * @author Venkatesh
 * 
 */
public class LoginRemoverController extends BaseController {
	protected GenericManager<UserMaster, Long> genericManager;
	protected UserServicesBO userServiceManager;   
    protected static Logger _log = Logger.getLogger(LoginRemoverController.class);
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
			BindException _BindException = new BindException(_userMaster,
					getCommandName(_userMaster));
			_ModelAndView = getModelViewObject("LoginRemover.jsp", _Map,request,response);			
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
			_userMaster.setCurrentStatus(_userMaster.getStatus());
			
			BindException _BindException = new BindException(_userMaster,
						getCommandName(_userMaster));
			_ModelAndView = getModelViewObject("LoginRemover.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());				
		} catch (Exception e) {
				_log.error(e.getMessage(), e); throw e;
		}				
		return _ModelAndView;
	}
	
	/**
	 * Method delete  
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
		String succMsg = "";
		try { 			
			clearAllError();			
			BindException genricErrors = bindObject(request, _userMaster ,new LoginRemoverValidator());
			if (genricErrors.hasErrors() && _userMaster.getUserId()==null){
				
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				
				_ModelAndView = getModelViewObject("LoginRemover.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());					
				return _ModelAndView;
			} 
			if(_userMaster.getUserId() != null &&
					_userMaster.getUserId().equals(fetchUserID(request))) {
				
				addErrorMessage(Helper.getStaticMessage("User.sameUserErr"));
	   			
	   			BindException _BindException = new BindException(_userMaster,
						getCommandName(_userMaster));			
				_ModelAndView = getModelViewObject("LoginRemover.jsp", _Map,request,response);
				_ModelAndView.addAllObjects(_BindException.getModel());
				return _ModelAndView;
			}
			//UserMaster loginUserObj=genericManager.get(UserMaster.class, fetchUserID(request));
			//String loggedMsg=null;
			if(null !=_userMaster.getUserId()) {
				UserMaster _givenUserDBObj=genericManager.get(UserMaster.class, _userMaster.getUserId());
				_userMaster.setOldUserType(_givenUserDBObj.getUserType());
			}
			/*loggedMsg=userServiceManager.validUserCheckUpdate(_userMaster,loginUserObj,Boolean.TRUE);
			if(null !=loggedMsg) {
				addErrorMessage(Helper.getDynamicMessage(loggedMsg,
						new String[] {loginUserObj.getErrMsgAllBranch()}));
				
				BindException _BindException = new BindException(_userMaster,
						getCommandName(_userMaster));
				_ModelAndView = getModelViewObject("LoginRemover.jsp", _Map,request,response);
				_ModelAndView.addAllObjects(_BindException.getModel());		
				return _ModelAndView;
			}	*/		
			
			if(Application.userSessionMap.containsKey(_userMaster.getUserId())){				
				succMsg = "Login.removeUser";			
				Application.userSessionMap.remove(_userMaster.getUserId());		
				_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
						 new String[]{_userMaster.getUserName()}));	
			}else {
				
				addErrorMessage(Helper.getDynamicMessage( "Login.noUser",
						new String[] {_userMaster.getUserName()}));
			}					
			
			BindException _BindException = new BindException(_userMaster,
						getCommandName(_userMaster));
			_ModelAndView = getModelViewObject("LoginRemover.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());				
		} catch (Exception e) {
				_log.error(e.getMessage(), e); throw e;
		}				
		return _ModelAndView;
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