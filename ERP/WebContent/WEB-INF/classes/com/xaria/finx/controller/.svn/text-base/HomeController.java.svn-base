package com.xaria.finx.controller;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.model.Branch;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.util.Helper;

public class HomeController extends BaseController {
	 
	 protected GenericManager<UserMaster, Long> genericManager;
	 protected GenericManager<Branch, Long> branchManager;

	 protected static MasterBO masterManager;

	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> hqlParamMap = new HashMap<String, Object>();
		try { 
			Map<String, Object> _Map = new HashMap<String, Object>();
			clearAllError(); 

			_Map.put("roleCode",getSessionValue(request, "USER_ROLE"));
			_Map.put("homeBranchName",getSessionValue(request, "HOME_BRANCH")); 
	 
			Object obj = getSessionValue(request, "LAST_LOGIN_TIME");
			
			if(null != obj) {
				Timestamp _Timestamp = (Timestamp) obj;
				SimpleDateFormat _DateFormat = new SimpleDateFormat("EEE, dd-MMM-yyyy hh:mm:ss aa");
				_Map.put("LAST_LOGIN", _DateFormat.format(_Timestamp));
			}
			 			
			
			if(null != getSessionValue(request, "showPasswordPage")) {				
				response.sendRedirect("changePassword.htm");
			} else{
				
				UserMaster _UserMaster = new  UserMaster();
				BindException _BindException = new BindException(_UserMaster,
						getCommandName(_UserMaster));
				_ModelAndView = getModelViewObject("Home.jsp", _Map,request,response);
				_ModelAndView.addAllObjects(_BindException.getModel());
			}
			
			

		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}
	
	public ModelAndView goMenu(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();
			
			UserMaster _UserMaster=new UserMaster();
			/*UserMaster _UserMaster = genericManager.get(UserMaster.class, fetchUserID(request));
			
			
			
			Map<Integer, RightsBean> rightsConfigMap = new HashMap<Integer, RightsBean>(); 
			
			 List<RightsBean> rightList = masterManager.getRightsDetails(userList.get(0).getUserId(),userList.get(0).getCompanyId()); 
			 List<String> formIdList = new ArrayList<String>();
			 
			 if(null != rightList) {
				 for (RightsBean rightsConfigRefBean : rightList) {			 
					 rightsConfigMap.put(rightsConfigRefBean.getFormId(), rightsConfigRefBean);	
					 formIdList.add(rightsConfigRefBean.getFormId().toString());
				 }	 			 
			 }*/
			_Map.put("curMenuName", request.getParameter("curMenuName"));
			_ModelAndView = getModelViewObject("HomeOne.jsp", _Map,request,response);
			BindException _BindException = new BindException(_UserMaster,
					getCommandName(_UserMaster));
			_ModelAndView.addAllObjects(_BindException.getModel());

		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}


	public GenericManager<UserMaster, Long> getGenericManager() {
		return genericManager;
	}


	public void setGenericManager(GenericManager<UserMaster, Long> genericManager) {
		if (null != genericManager) {
			this.genericManager = genericManager;
		} else {
			this.genericManager = null;
		}
	}	

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		if (null != masterManager) {
			HomeController.masterManager = masterManager;
		} else {
			HomeController.masterManager = null;
		}
	}

	public GenericManager<Branch, Long> getBranchManager() {
		return branchManager;
	}

	public void setBranchManager(GenericManager<Branch, Long> branchManager) {
		this.branchManager = branchManager;
	}

}