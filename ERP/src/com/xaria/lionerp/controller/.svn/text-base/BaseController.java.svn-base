package com.xaria.lionerp.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.jfree.util.Log;
import org.springframework.validation.BindException;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.xaria.finx.common.Application;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.util.Helper;

/**
 *
 * @author Thiru
 *
 */
public abstract class BaseController extends MultiActionController {

	public List<String> errorList = new ArrayList<String>(1); 
	public Logger _log = Logger.getLogger(BaseController.class); 
	private boolean pageError = Boolean.FALSE;
	public final String autoNo = "[Auto Number]"; 
	public static ServletContext _ServletContext; 
	final String SEARCH_NEED="true";
	public final String ENGLISH="_en";
	public static ServletContext get_ServletContext() {
		return _ServletContext;
	}

	public static void set_ServletContext(ServletContext servletContext) {
		_ServletContext = servletContext;
	}

	/**
	 *
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public abstract ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception;

	/**
	 *
	 * @param request
	 * @param command
	 * @param validator
	 * @return
	 * @throws Exception
	 */
	protected BindException bindObject(HttpServletRequest request,Object command, Validator validator)
		throws Exception {
		BindException _BindException = new BindException(command,
				getCommandName(command));
		if (validator != null) {
			ValidationUtils.invokeValidator(
					validator, command, _BindException); 
		}

		if (_BindException.hasErrors()) {
			pageError = Boolean.TRUE;
		}
		
		return _BindException;
	}	 
	
	public ModelAndView getModelViewObjectPopup(String urlObj, Map<String, Object> pageContainer,
		HttpServletRequest request) throws Exception {
		ModelAndView _ModelAndView = new ModelAndView("ProjectTemplateHome");

		if (errorList != null && ! errorList.isEmpty()) {
			pageError = Boolean.TRUE;
			_ModelAndView.addObject("errorList", errorList);
		} else {
			pageError = Boolean.FALSE;
		}
		
		setMapValues(pageContainer,request);
		
		_ModelAndView.addObject("pageError", pageError);
		_ModelAndView.addObject("pageContainer", pageContainer);
		_ModelAndView.addObject("viewJsp", urlObj);
		
		return _ModelAndView;
	}	
	
	public ModelAndView getModelViewObjectPopup1(String urlObj, Map<String, Object> pageContainer,
			HttpServletRequest request,HttpServletResponse response) throws Exception {
			ModelAndView _ModelAndView = new ModelAndView("ProjectTemplateHomeNew");

			if (errorList != null && ! errorList.isEmpty()) {
				pageError = Boolean.TRUE;
				_ModelAndView.addObject("errorList", errorList);
			} else {
				pageError = Boolean.FALSE;
			}
			
			setMapValues(pageContainer,request);
			
			_ModelAndView.addObject("pageError", pageError);
			_ModelAndView.addObject("pageContainer", pageContainer);
			_ModelAndView.addObject("viewJsp", urlObj);
			
			return _ModelAndView;
		}	
	
	/**
    *
    * @param url
    * @param modelObj
    * @return
    */
	public ModelAndView getModelViewObject(String urlObj, Map<String, Object> pageContainer,
		HttpServletRequest request,HttpServletResponse response) throws Exception {				
		ModelAndView _ModelAndView = new ModelAndView("ProjectTemplateHome");

		if (errorList != null && ! errorList.isEmpty()) {
			pageError = Boolean.TRUE;
			_ModelAndView.addObject("errorList", errorList);
		} else {
			pageError = Boolean.FALSE;
		}
		
		setMapValues(pageContainer,request);		
		_ModelAndView.addObject("pageError", pageError);
		_ModelAndView.addObject("pageContainer", pageContainer);
		_ModelAndView.addObject("viewJsp", urlObj); 
		
		//Set currency and quantity fractions in pageContainer map
		setCurrencyandQtyFractions(null, request, pageContainer);
		
		return _ModelAndView;
	}
	
	public ModelAndView getReportView(String urlObj, Map<String, Object> pageContainer,
		HttpServletRequest request,HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = new ModelAndView("ProjectReportTemplate"); 		
		setMapValues(pageContainer,request);
		_ModelAndView.addObject("pageContainer", pageContainer);
		_ModelAndView.addObject("viewJsp", urlObj); 
		return _ModelAndView;
	}
	
	public ModelAndView setErrorLost(ModelAndView _ModelAndView) { 
		if (errorList != null && ! errorList.isEmpty()) {
			pageError = Boolean.TRUE;
			_ModelAndView.addObject("errorList", errorList);
		} else {
			pageError = Boolean.FALSE;
		} 
		
		_ModelAndView.addObject("pageError", pageError); 		
		return _ModelAndView;
	}


	public void setMapValues(Map<String, Object> pageContainer,HttpServletRequest request) throws Exception {
			
		if(Application.broadCast != null && Application.broadCast.getBroadCastStatus().equals('B')) {
			pageContainer.put("broadCast",Application.broadCast.getMessage());
		} else {
			pageContainer.put("broadCast","");	
		}
		
	}
	
	
	public ModelAndView getHomeView(String urlObj, Map<String, Object> pageContainer,HttpServletRequest request) throws Exception { 
		
		setMapValues(pageContainer,request);
		
		ModelAndView _ModelAndView = new ModelAndView("ProjectTemplate");
		_ModelAndView.addObject("pageContainer", pageContainer);
		_ModelAndView.addObject("viewJsp", urlObj);		
		
		return _ModelAndView;
	}
	
	public ModelAndView getLoginView(Map<String, Object> pageContainer,HttpServletRequest request) throws Exception {
		
		ModelAndView _ModelAndView = new ModelAndView("Login");
		_ModelAndView.addObject("pageContainer", pageContainer); 		
		
		return _ModelAndView;
	}	

	public void addErrorMessage(String errorObj) {
		if (errorObj.length() >0 ) {
			errorList.add(errorObj);
		}
	}

	
	
	public void clearAllError() {
		errorList.clear();
	}

	public void setSessionValue(HttpServletRequest request,
			String variableName, Object value) {
		request.getSession(true).setAttribute(variableName, value);
	}

	public Object getSessionValue(HttpServletRequest request,String variableName) {
		HttpSession session = request.getSession(false);
		Object obj = null;
		if (hasSessionAttribute(request, variableName)) {
			obj = session.getAttribute(variableName);
		}

		return obj;
	}
	
	public String getSessionString(HttpServletRequest request,
			String variableName) {
		HttpSession session = request.getSession(false);
		String obj = null;
		if (hasSessionAttribute(request, variableName)) {
			obj = (String) session.getAttribute(variableName);
		}

		return obj;
	}	

	public void removeSessionAttribute(HttpServletRequest request,
			String variableName) {
		HttpSession session = request.getSession(false);
		if (null != session) {
			if (null != session.getAttribute(variableName)) {
				session.removeAttribute(variableName);
			}
		}
	}

	public boolean hasSessionAttribute(HttpServletRequest request,
			String variableName) {
		HttpSession session = request.getSession(false);
		boolean retFlag = false;
		if (null != session) {
			if (null != session.getAttribute(variableName)) {
				retFlag = true;
			}
		}
		return retFlag;
	}

	public void setServletContext(String proName, Object proValue) {
		getServletContext().setAttribute(proName, proValue);
	}

	public Object setServletContext(String proName) {
		return getServletContext().getAttribute(proName);
	}

	public boolean isSessionVariableEmpty(HttpServletRequest request,String variableName) {
		HttpSession session = request.getSession(false);
		boolean retFlag = false;
		if (null != session) {
			String sessValue = session.getAttribute(variableName) == null ? ""
					: session.getAttribute(variableName).toString();
			if (sessValue.equals("")) {
				retFlag = true;
			}
		}
		return retFlag;
	}	 

	public Long fetchUserID(HttpServletRequest request) throws Exception {
		HttpSession session = request.getSession(false);
		 return Long.parseLong(String.valueOf(session.getAttribute("USER_ID")));
	}
	
	/**
	 * Load branch list. This branch list filter based on the Active Branch.
	 */
	public void fetchBranchList(HttpServletRequest request,Map<String, Object> _Map,String chooseType) throws Exception {
		HttpSession session = request.getSession(false);
		List<LabelValue> sesBranchList = (ArrayList<LabelValue>) session.getAttribute("ACTIVE_BRANCH_LIST");
		
		List<LabelValue> branchList = new ArrayList<LabelValue>();
		branchList.addAll(sesBranchList);
		
		if(branchList !=null &&  branchList.size() > 1 ){
			Helper.getFirstElement(branchList, chooseType);
		}
		_Map.put("branchList",branchList);
	}
	
	/**
	 * Load Homebranch list. This branch list Loads Home Branch only.
	 */
	
	public void fetchHomeBranchList(HttpServletRequest request,Map<String, Object> _Map,String chooseType) throws Exception {
		HttpSession session = request.getSession(false);
		
		List<LabelValue> sesBranchList = (ArrayList<LabelValue>) session.getAttribute("HOME_BRANCH_LIST");
		
		List<LabelValue> homeBranchList = new ArrayList<LabelValue>();
		homeBranchList.addAll(sesBranchList);
		
		if(homeBranchList !=null &&  homeBranchList.size() > 1 ){
			Helper.getFirstElement(homeBranchList, chooseType);
		}
		
		_Map.put("homeBranchList",homeBranchList);
	}
	
	/**
	 * Load fetchSDAdjustBranchList list. This branch list Loads sd adjustment branches based on home branch.
	 */
	
	public void fetchSDAdjustHomeBranchList(HttpServletRequest request,Map<String, Object> _Map,String chooseType) throws Exception {
		HttpSession session = request.getSession(false);
		
		List<LabelValue> sesBranchList = (ArrayList<LabelValue>) session.getAttribute("HOME_BRANCH_LIST");
		
		List<LabelValue> homeBranchList = new ArrayList<LabelValue>();
		homeBranchList.addAll(sesBranchList);
		
		if(homeBranchList !=null &&  homeBranchList.size() > 1 ){
			Helper.getFirstElement(homeBranchList, chooseType);
		}
		
		_Map.put("sdAdjBranchList",homeBranchList);
	}
	
	/**
	 * Load Default branch based on the login user.
	 */
	public Long fetchHomeBranchID(HttpServletRequest request) throws Exception {
		HttpSession session = request.getSession(false);
		String branchId=String.valueOf(session.getAttribute("HOME_BRANCH_ID"));

		if(!"null".equals(branchId) && branchId.trim().length() > 0) {
			return Long.parseLong(branchId);
		}
		return 0L; 
	}
		
	public HttpSession getSession(HttpServletRequest request) throws Exception {
		return request.getSession(false); 
	}
	
	public boolean checkNotNull(HttpServletRequest request,String paramName) {	
		String value = request.getParameter(paramName);
		return (null !=  value && value.trim().length() >0);
	} 
    
	public void setUserLanguage(HttpServletRequest request,
			HttpServletResponse response) { 
		
		if(request.getParameter("language") != null) { 
			  setSessionValue(request, "USER_LANG", request.getParameter("language")); 
		}  
	}
	
	public String fetchUserLanguage(HttpServletRequest request) {  
		HttpSession session = request.getSession(false); 
		
		if(ENGLISH.equals("_"+session.getAttribute("USER_LANG"))) {
			request.setAttribute("ENGLISH_LANG", Boolean.TRUE);
		}
		
		return "_" +(String) session.getAttribute("USER_LANG");
		
	}
	
	
	
	public boolean getRefCodeGenType(String accConfigCode,long companyId) throws Exception {			
		 return Boolean.TRUE;
	}
	
	public int fetchCurrencyFraction(Long curId,HttpServletRequest request,
			Map<String, Object> pageContainer) throws Exception {		
		
			pageContainer.put("DEFAULT_CURRENCY_PATTERN", "0.00");			
			pageContainer.put("DEFAULT_CURRENCY_FRACTION", "2");			
			return 2;
		
		
	}
	
	public void setCurrencyandQtyFractions(Long curId,HttpServletRequest request,
			Map<String, Object> pageContainer) throws Exception {
		 
		HttpSession session = request.getSession(false);
		Integer comDecimalSize = 0;//Integer.valueOf(session.getAttribute("DEFAULT_CURRENCY_DECIMAL").toString());
		Integer qtyDecimalSize = 0;//Integer.valueOf(session.getAttribute("DEFAULT_QTY_DECIMAL").toString());
		
		if(qtyDecimalSize == 0) {
			pageContainer.put("DEFAULT_QTY_PATTERN", "0.00");
			pageContainer.put("DEFAULT_QTY_FRACTION", "2");			
		} else {
			pageContainer.put("DEFAULT_QTY_PATTERN", session.getAttribute("DEFAULT_QTY_PATTERN"));
			pageContainer.put("DEFAULT_QTY_FRACTION", session.getAttribute("DEFAULT_QTY_DECIMAL"));
		}
		
		if(comDecimalSize == 0) {
			pageContainer.put("DEFAULT_CURRENCY_PATTERN", "0.00");			
			pageContainer.put("DEFAULT_CURRENCY_FRACTION", "2");			
			//return 2;
		} else {
			pageContainer.put("DEFAULT_CURRENCY_PATTERN", session.getAttribute("DEFAULT_CURRENCY_PATTERN"));
			pageContainer.put("DEFAULT_CURRENCY_FRACTION", session.getAttribute("DEFAULT_CURRENCY_DECIMAL"));			
			//return Integer.parseInt(session.getAttribute("DEFAULT_CURRENCY_DECIMAL").toString());
		}
	}
	
	public Long fetchFinancialID(HttpServletRequest request) throws Exception {
		HttpSession session = request.getSession(false);
		 return Long.parseLong(String.valueOf(session.getAttribute("FIN_YEAR_ID")));
	}
	
	public Long fetchRoleID(HttpServletRequest request) throws Exception {
		HttpSession session = request.getSession(false);
		 return Long.parseLong(String.valueOf(session.getAttribute("USER_ROLE_ID")));
	}
	
	public Long fetchCompanyID(HttpServletRequest request) throws Exception {
		HttpSession session = request.getSession(false);
	
		return Long.parseLong(String.valueOf(session.getAttribute("COMPANY_ID")));
		//return 1L;
	}
}
