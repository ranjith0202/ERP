package com.xaria.finx.controller;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.log4j.Logger;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;
import org.xml.sax.SAXException;

import com.xaria.finx.bean.LoginBean;
import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.UserServicesBO;
import com.xaria.finx.common.Application;
import com.xaria.finx.common.ApplicationGlobalContext;
import com.xaria.finx.common.DateUtil;
import com.xaria.finx.common.FromBean;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.MenuBean;
import com.xaria.finx.model.ApplicationParameter;
import com.xaria.finx.model.LoginAudit;
import com.xaria.finx.model.MyFavouriteConfigDtl;
import com.xaria.finx.model.RoleMaster;
import com.xaria.finx.model.RoleScreenAccess;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.model.UserSecuritySettings;
import com.xaria.finx.util.AlphabeticComparator;
import com.xaria.finx.util.Helper;
import com.xaria.finx.util.XTCryptoService;
import com.xaria.finx.validator.LoginMasterValidator;
import com.xaria.lionerp.model.BranchMaster;
/**
 * 
 * @author Venkatesh
 *
 */
public class LoginController extends BaseController {
	protected static MasterBO masterManager; 
	protected UserServicesBO userServiceManager;  
	protected GenericManager<LoginAudit, Long> loginAuditManager; 
	protected GenericManager<UserMaster, Long> userManager;
	protected GenericManager<MyFavouriteConfigDtl, Long> favouriteManager; 
	protected GenericManager<UserSecuritySettings, Long> securityManager;
	protected GenericManager<BranchMaster, Long> branchManager;	
	protected GenericManager<ApplicationParameter, Long> appManager;
	protected GenericManager<RoleScreenAccess, Long> roleAccessManager; 
	protected static Logger _log = Logger.getLogger(LoginController.class);

	/**
	 * 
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
			LoginBean _LoginBean = new LoginBean(); 			
			HttpSession _HttpSession =  request.getSession(false);			
			
			if(null != _HttpSession) {
				_HttpSession.invalidate();
			} 			
				
			errorList = new ArrayList<String>(1);
			BindException _BindException = new BindException(_LoginBean,
							getCommandName(_LoginBean));
			_ModelAndView = getLoginView( _Map,request);		
			_ModelAndView.addAllObjects(_BindException.getModel());
			
			/*FlexiService _FlexiService = (FlexiService) Application._ApplicationContext.getBean("flexiServiceManager");
			
			System.out.println("********************"+_FlexiService.getMatureDate(new Date(), 1));*/
			
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	}
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param _LoginBean
	 * @return
	 * @throws Exception
	 */
	public ModelAndView loginMethod(HttpServletRequest request,
	HttpServletResponse response, LoginBean _LoginBean) throws Exception {
		ModelAndView _ModelAndView = null;
		List<UserMaster> userList = new ArrayList<UserMaster>();
		Map<String, Object> _Map = new HashMap<String, Object>();
		UserMaster _UserMaster = new UserMaster();	
		List<UserSecuritySettings> _UserSecSetting = null;
		UserSecuritySettings _UserSecuritySettings = null;
		List<ApplicationParameter> appList = null;
		LoginAudit _LoginAudit = new LoginAudit();
		errorList = new ArrayList<String>(1);
		String errMgs = null;
		Boolean wrongAtmpt = Boolean.FALSE,lockAccount = Boolean.FALSE;		
		int unsuccessattempt = 0,loginAttmpt=0,maxInactiveDays=0,pwdChangeDays = 0;	 
		try {
			clearAllError();		
			Date currentDate = Helper.getCurrentDate();
			/* Checking - for Eod process */	
			/*StringBuilder appQuery = new StringBuilder(" from  ApplicationParameter where eodInProgress = 'Y' " );
			appList = appManager.getRecordsHQLRaw(appQuery.toString(), _Map);
			if(appList.size() > 0) {	
				errMgs = Helper.getStaticMessage("Login.eodMsg"); 
				 _ModelAndView =  getMVObject(errMgs, _LoginBean, _Map, request);
				 return _ModelAndView;
			}*/
			/* Validate - Server side validation - Begins */
			BindException genricErrors = bindObject(request,_LoginBean,new LoginMasterValidator());
			if (genricErrors.hasErrors()) {			 
				// addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));				 
				 BindException _BindException = new BindException(_LoginBean,
						 							getCommandName(_LoginBean));
				 _ModelAndView = getLoginView(_Map,request);		
				 _ModelAndView.addAllObjects(_BindException.getModel());
				 _ModelAndView.addAllObjects(genricErrors.getModel());
				 _ModelAndView.addObject("errorList", errorList);
				 return _ModelAndView;				 
			}  
			 /* Validate - Server side validation - Ends */
			
			StringBuilder stringFormByModule = new StringBuilder(" from  UserMaster where " );
			_Map.put("userNameParam",_LoginBean.getLoginId());
			stringFormByModule.append(" userName =:userNameParam");
			
			userList = userManager.getRecordsHQLRaw(stringFormByModule.toString(), _Map);					
				
			/* Checking - for User Status - Begins */	
			if(userList.size() > 0) {				
				_UserMaster = userList.get(0);	 	 
				 				
				_LoginAudit.setUserId(_UserMaster.getUserId());					
				_LoginAudit.setLoginTime(new Timestamp(System.currentTimeMillis())); 
				_LoginAudit.setIpAddress(request.getRemoteAddr());	
				_LoginAudit.setLoginType(1); 
				
				if(_UserMaster.getStatus() == 0) {	
					 errMgs = Helper.getStaticMessage("Login.inactiveUser");  
				}	
			} else {
				errMgs = Helper.getStaticMessage("Login.invalidUser");	
			}
			
			if(null != errMgs) {				 
				 _ModelAndView =  getMVObject(errMgs, _LoginBean, _Map, request);
				 return _ModelAndView;
			} 
			/* Checking - for User Status - Ends */	
						 
			_UserSecSetting = securityManager.getAllRecords(UserSecuritySettings.class); 				 
			_UserSecuritySettings = _UserSecSetting.get(0); 
			
			 if(_UserSecuritySettings.getLoginAttemph() != null ) {							 
				  loginAttmpt =  _UserSecuritySettings.getLoginAttemph();	
			 }			 
			 if(_UserSecuritySettings.getUserMax() != null) {
				 maxInactiveDays = _UserSecuritySettings.getUserMax();
			 }			 
			 if(_UserSecuritySettings.getForcePwdChange() != null) {				
				 pwdChangeDays = Integer.valueOf(_UserSecuritySettings.getForcePwdChange());
			 }				
			
			/* Checking - for Correct Password - Begins */	
			if( !XTCryptoService.decrypt (_UserMaster.getPassword()).
					 	equals(_LoginBean.getUserPassword())) {					
				wrongAtmpt = Boolean.FALSE;	  
				
				if (_UserMaster.getUserType() != 'A') { 
					unsuccessattempt = _UserMaster.getWrongAttmpt() + 1;  
					wrongAtmpt = Boolean.TRUE;	  
					
					 if((loginAttmpt > 0) && loginAttmpt < unsuccessattempt) {										
						lockAccount = Boolean.TRUE;					
					 }  
				} 
				
				if(lockAccount) {
					errMgs = Helper.getStaticMessage("Login.maxAttempts");
				} else {
					errMgs = Helper.getStaticMessage("Login.invalid");	
				} 
				
				userServiceManager.saveLoginAudit(_LoginAudit, _UserMaster,lockAccount,wrongAtmpt,
												unsuccessattempt,Boolean.FALSE,Boolean.FALSE);
				
				if(null != errMgs) { 
					 _ModelAndView = getMVObject(errMgs, _LoginBean, _Map, request);	 
					 return _ModelAndView;
				} 			
			}				 

			if(Helper.getAppPropertyBoolean("SIMULTANEOUS_LOGIN")) {
				String lastIPAddress = Application.userSessionMap.get(_UserMaster.getUserId());
				if(null != lastIPAddress && ! lastIPAddress.equals(request.getRemoteAddr())) {
					 errMgs = Helper.getStaticMessage("Login.Simultaneouslogin");	
					 _ModelAndView = getMVObject(errMgs, _LoginBean, _Map, request);	 
					 return _ModelAndView;
				}
				Application.userSessionMap.put(_UserMaster.getUserId(),request.getRemoteAddr());
				/*Application.userSessionMap.put(_UserMaster.getUserId(),"192.168.1.2");
				Application.userSessionMap.put(_UserMaster.getUserId(),"192.168.1.3");
				Application.userSessionMap.put(_UserMaster.getUserId(),"192.168.1.4");
				Application.userSessionMap.put(_UserMaster.getUserId(),"192.168.1.5");*/
				
			}
			/* Checking - for Correct Password & Company  - Ends */	 
			
			/* Checking - for Maximum Inactive Days - Begins */	
			if (_UserMaster.getUserType() != 'A') {			
				
				if(maxInactiveDays > 0) {						
					 Date lastLoginDate = _UserMaster.getLastLoginTime();	
					 
					 if(null != lastLoginDate) {
						 long diffDays = DateUtil.getNoOfDaysBetween(lastLoginDate, currentDate);	
						 
						 if(diffDays > maxInactiveDays) {	 
								
							 userServiceManager.saveLoginAudit(_LoginAudit, _UserMaster, Boolean.FALSE,
												Boolean.FALSE,0,Boolean.TRUE,Boolean.FALSE);
								
							 errMgs = Helper.getStaticMessage("Login.inactiveMaxDays");
							 _ModelAndView = getMVObject(errMgs, _LoginBean, _Map, request);	 
							 return _ModelAndView;
						 }
					 }
				  }
			} 
			/* Checking - for Maximum Inactive Days - Ends */	
			 
			
			/* Checking - for Force Password change - Begins */		
			boolean showPasswordPage = Boolean.FALSE;
			
			if(_UserMaster.getPwdStatus() != null || _UserMaster.getVisitOnce() != null) {
				
			    if(_UserMaster.getPwdStatus().equals('Y') || _UserMaster.getVisitOnce().equals('N') ){					
				  showPasswordPage = Boolean.TRUE;			
			    } else {
			    	if(pwdChangeDays > 0) {				
						Date lastPwdResetDate = _UserMaster.getLastPwdReset();
						
						 if(null != lastPwdResetDate) {
							long diffDays = DateUtil.getNoOfDaysBetween(lastPwdResetDate, currentDate);  
							
							 if(diffDays > pwdChangeDays) {		
								 _LoginAudit.setLoginType(0);
								 userServiceManager.saveLoginAudit(_LoginAudit, _UserMaster, 
										 Boolean.FALSE,Boolean.FALSE,0,Boolean.FALSE,Boolean.TRUE);
								 showPasswordPage = Boolean.TRUE;
								 
								 HttpSession _HttpSession = request.getSession(true);	
								 
								 	_HttpSession.setAttribute("USER_ID", _UserMaster.getUserId());
									_HttpSession.setAttribute("USER_CODE", _UserMaster.getUserName());
									_HttpSession.setAttribute("USER_SHORT_NAME", _UserMaster.getShortName());
									_HttpSession.setAttribute("USER_NAME", _UserMaster.getUserName());
									_HttpSession.setAttribute("formName", "Home"); 
									_HttpSession.setAttribute("USER_TYPE", _UserMaster.getUserType());
									_HttpSession.setAttribute("USER_ROLE", _UserMaster.getRoleObj().getRoleCode());
									_HttpSession.setAttribute("HOME_BRANCH", _UserMaster.getBranchObj().getBranchName());	
									_HttpSession.setAttribute("USER_ROLE_ID", _UserMaster.getRoleId());
									//_HttpSession.setAttribute("APP_DATE", Helper.getApplicationDate());
									_HttpSession.setAttribute("COMPANY_ID", _UserMaster.getCompanyId());
								 response.sendRedirect("home.htm");
							 }
						 }
					}		
			    }
			}						
			/* Checking - for Force Password change - Ends */
				
			HttpSession _HttpSession = request.getSession(true);				
			 
			/* User Branch access - Begins */
			List<LabelValue> activeBranchList=new ArrayList<LabelValue>();
			
				String fetchBranch = new String(" from BranchMaster where status = 1 ORDER BY branchName"); 

				List<BranchMaster> allBranchList = branchManager.getRecordsHQLRaw(fetchBranch.toString(),null);
				
				for (BranchMaster allBranchObj : allBranchList) {
					activeBranchList.add(new LabelValue
						(allBranchObj.getBranchCode()+"/"+allBranchObj.getBranchName(),
						 allBranchObj.getBranchId()));
				}
			
			
			Collections.sort(activeBranchList, new AlphabeticComparator());			
			/* User Branch access - Ends */
			 			
			
			/* Home Branch only - Begins*/
			Map<String, Object> hqlParamMap = new HashMap<String, Object>();
			
			List<LabelValue> homeBranch=new ArrayList<LabelValue>();
			
				 fetchBranch = new String(" from BranchMaster where status = 1 and branchId = :branchIdParam ORDER BY branchName"); 
				
				hqlParamMap.put("branchIdParam",_UserMaster.getHomeBranch());
				 allBranchList = branchManager.getRecordsHQLRaw(fetchBranch.toString(),hqlParamMap);
				
				for (BranchMaster allBranchObj : allBranchList) {
					homeBranch.add(new LabelValue
						(allBranchObj.getBranchCode()+"/"+allBranchObj.getBranchName(),
						 allBranchObj.getBranchId()));
				}
			
			Collections.sort(homeBranch, new AlphabeticComparator());
			
			/* Home Branch only - Ends */
			
			
			Timestamp lastLogin=_UserMaster.getLastLoginTime();
					
			//Map<String, Object> hqlParamMap = new HashMap<String, Object>();
			StringBuilder hqlQueryStReport = new StringBuilder(
			" from MyFavouriteConfigDtl dtl ");
						
			hqlParamMap.put("userIdParam",_UserMaster.getUserId());
			hqlQueryStReport.append(" where dtl.favouriteConfigHdrObj.userId = :userIdParam");
			hqlQueryStReport.append(" order by dtl.displayOrder ");
			
			List<MyFavouriteConfigDtl> myFavouriteList = favouriteManager.
						getRecordsHQLRaw(hqlQueryStReport.toString(),	hqlParamMap);
			List<String> myFavFormList = new ArrayList<String>();
			
			for (MyFavouriteConfigDtl myFavouriteConfigDtl : myFavouriteList) {
				myFavFormList.add(String.valueOf(myFavouriteConfigDtl.getFormId()));
			} 
						
			Random randomGenerator = new Random();
			String pageVerificationNo = String.valueOf(randomGenerator.nextLong());
			request.setAttribute("successNo", pageVerificationNo);
			_HttpSession.setAttribute("USER_ID", _UserMaster.getUserId());			
			_HttpSession.setAttribute("USER_NAME", _UserMaster.getUserName());
			_HttpSession.setAttribute("USER_SHORT_NAME", _UserMaster.getShortName());
			_HttpSession.setAttribute("LAST_LOGIN_TIME", lastLogin);
			_HttpSession.setAttribute("formName", "Home");
			_HttpSession.setAttribute("ACTIVE_BRANCH_LIST", activeBranchList);
			_HttpSession.setAttribute("HOME_BRANCH_LIST", homeBranch);
			_HttpSession.setAttribute("USER_TYPE", _UserMaster.getUserType());
			_HttpSession.setAttribute("USER_ROLE", _UserMaster.getRoleObj().getRoleCode());
			_HttpSession.setAttribute("HOME_BRANCH_ID", _UserMaster.getHomeBranch());
			_HttpSession.setAttribute("USER_ROLE_ID", _UserMaster.getRoleId());
			_HttpSession.setAttribute("COMPANY_ID", _UserMaster.getCompanyId());
			_HttpSession.setAttribute("FIN_YEAR_ID", 1);
			
			//_HttpSession.setAttribute("FIN_YEAR_START_DATE", "2013-01-01");
			//_HttpSession.setAttribute("FIN_YEAR_END_DATE", "2013-12-31");
			
			if(null != _UserMaster.getBranchObj()) {
				_HttpSession.setAttribute("HOME_BRANCH", _UserMaster.getBranchObj().getBranchName());
			}
			
			
			
			_HttpSession.setAttribute("PWD_CHANGE_FLAG", Boolean.TRUE);
			
			//Date _Date = Helper.getApplicationDate();
			//SimpleDateFormat _DateFormat = new SimpleDateFormat("dd-MMM-yyyy ");
			//_HttpSession.setAttribute("APP_DATE", _DateFormat.format(_Date));
	 
			if(showPasswordPage) {
				_HttpSession.setAttribute("showPasswordPage", showPasswordPage);
				_HttpSession.setAttribute("PWD_CHANGE_FLAG", Boolean.FALSE);
			} else {
				
				_LoginAudit.setLoginType(0);	
				
				//Call BO method - save Login Audit
				userServiceManager.saveLoginAudit(_LoginAudit, _UserMaster, Boolean.FALSE,Boolean.FALSE,0,Boolean.FALSE,Boolean.FALSE);
				
				
				
				List<MenuBean> menuList = getMenuXML(_UserMaster.getRoleObj(),_UserMaster.getUserId());
				List<FromBean> favFormList = new ArrayList<FromBean>(); 
				
				for (MenuBean menuBean : menuList) { 
					for (MenuBean subMenu : menuBean.getSubMenuList()) { 
						
						for (FromBean formBean : subMenu.getFromList()) {
							
							if(myFavFormList.indexOf(formBean.getFormId()) > -1) {
								favFormList.add(formBean);
							}
						}
				    }				
				}  
				
				List<FromBean> favNewFormList = new ArrayList<FromBean>(); 
				
				for (String formID : myFavFormList) { 
					for (FromBean formBean : favFormList) {
						if(formBean.getFormId().equals(formID)) {
							favNewFormList.add(formBean);
						}
					}  
				}
				
				_HttpSession.setAttribute("menuXML", menuList);
				
				_HttpSession.setAttribute("favouriteMenuXML", favNewFormList); 
			}			
			_HttpSession.setAttribute("AUDIT_ID",_LoginAudit.getAuditId());		
			response.sendRedirect("home.htm");
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}		
		return _ModelAndView;		
	}
	
	private ModelAndView getMVObject(String errMgs,LoginBean _LoginBean,Map<String, Object> _Map, 
			HttpServletRequest request) throws Exception{
		addErrorMessage(errMgs);
		 BindException _BindException = new BindException(_LoginBean,
				 			getCommandName(_LoginBean));
		 ModelAndView  _ModelAndView = getLoginView(_Map,request);		
		 _ModelAndView.addAllObjects(_BindException.getModel());
		 _ModelAndView.addObject("errorList", errorList);
		 return _ModelAndView;
	}
	 
	/**
	 * 
	 * @param formIdList
	 * @return
	 * @throws ParserConfigurationException
	 * @throws SAXException
	 * @throws IOException
	 * @throws Exception
	 */
	private List<MenuBean> getMenuXML(RoleMaster userRole,Long userId)
	throws ParserConfigurationException, SAXException, IOException,Exception {
		
		Map _Map = new HashMap<String, Object>();
		StringBuilder appQuery = new StringBuilder(" from  RoleScreenAccess where roleId =  "+userRole.getRoleId() );
		List<RoleScreenAccess> _menuDBList = roleAccessManager.getRecordsHQLRaw(appQuery.toString(), _Map);
		 
		List<String> formIdList = new ArrayList<String>();
		
		if(_menuDBList != null) {
			for (RoleScreenAccess roleScreenAccess : _menuDBList) {
				formIdList.add(roleScreenAccess.getScreenId().toString()); 				 
			}
		}
		
		formIdList.add("100");
		formIdList.add("101");
		_log.info("role id......."+userRole.getRoleId());
		if(userRole.getRoleId().compareTo(1l) == 0 && userId.compareTo(1l) == 0) {
			formIdList.add("109");
			formIdList.add("106");
			formIdList.add("111");
		}
		//formIdList.add("107");
		//formIdList.add("4000");
		
		List<MenuBean> showMenuList = new ArrayList<MenuBean>();		
		
		File file = (File) ApplicationGlobalContext._ServletContext
				.getAttribute("MenuXML");
		
		Document docMenu = new SAXReader().read(file);		
		Element rootEle = docMenu.getRootElement();		 	
		MenuBean _MenuBean = null;		
		List<Element> mainMenuList =rootEle.elements();
		
		for (Element mainMenu : mainMenuList) {
			
			_MenuBean = new MenuBean();
			List<FromBean> newFormList = new ArrayList<FromBean>();
			List<MenuBean> newSubMenuList = new ArrayList<MenuBean>();
			
			_MenuBean.setHeaderName(mainMenu.valueOf("@name"));
			_MenuBean.setNoOfCols(mainMenu.valueOf("@cols").trim());
			List<Element> subMenuList = mainMenu.elements();			
			
			for (Element subMenu : subMenuList) {				
				//Check sub header
				if(subMenu.getName().indexOf("@subheader") != -1) {	
					
					if(formIdList.indexOf(subMenu.valueOf("@id")) != -1) {
						newFormList.add(new FromBean(subMenu.valueOf("@name"),
										subMenu.valueOf("@value"),subMenu.valueOf("@id"))); 
					}
				} else {	 
					
					MenuBean subHeader = new MenuBean();
					List<FromBean> innerFormList = new ArrayList<FromBean>();
					
					List<Element> subFromList = subMenu.elements(); 
					
					subHeader.setHeaderName(subMenu.valueOf("@name"));
					
					for (Element innerForm : subFromList) {
						
						if(formIdList.indexOf(innerForm.valueOf("@id")) != -1) {
							innerFormList.add(new FromBean(innerForm.valueOf("@name"),
											innerForm.valueOf("@value"),innerForm.valueOf("@id")));
						}
					}
					
					if(innerFormList.size() > 0) {	  
						subHeader.setFromList(innerFormList);						
						newSubMenuList.add(subHeader);
					} 					
				}
			}
			
			if(newFormList.size() > 0 || newSubMenuList.size() >0) { 
				
				_MenuBean.setFromList(newFormList);
				_MenuBean.setSubMenuList(newSubMenuList);
				
				showMenuList.add(_MenuBean);				
			}			
		} 	
		 
		return showMenuList;
	}	 
		 

	public GenericManager<LoginAudit, Long> getLoginAuditManager() {
		return loginAuditManager;
	}

	public void setLoginAuditManager(
			GenericManager<LoginAudit, Long> loginAuditManager) {
		this.loginAuditManager = loginAuditManager;
	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}	

	public GenericManager<UserMaster, Long> getUserManager() {
		return userManager;
	}

	public void setUserManager(GenericManager<UserMaster, Long> userManager) {
		if (null != userManager) {
			this.userManager = userManager;
		} else {
			this.userManager = null;
		}
	}
	public GenericManager<MyFavouriteConfigDtl, Long> getFavouriteManager() {
		return favouriteManager;
	}

	public void setFavouriteManager(
			GenericManager<MyFavouriteConfigDtl, Long> favouriteManager) {
		if (null != favouriteManager) {
			this.favouriteManager = favouriteManager;
		} else {
			this.favouriteManager = null;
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
	
	public GenericManager<BranchMaster, Long> getBranchManager() {
		return branchManager;
	}

	public void setBranchManager(GenericManager<BranchMaster, Long> branchManager) {
		if (null != branchManager) {
			this.branchManager = branchManager;
		} else {
			this.branchManager = null;
		}
	}

	public UserServicesBO getUserServiceManager() {
		return userServiceManager;
	}

	public void setUserServiceManager(UserServicesBO userServiceManager) {
		this.userServiceManager = userServiceManager;
	}

	public GenericManager<ApplicationParameter, Long> getAppManager() {
		return appManager;
	}

	public void setAppManager(GenericManager<ApplicationParameter, Long> appManager) {
		this.appManager = appManager;
	}

	public GenericManager<RoleScreenAccess, Long> getRoleAccessManager() {
		return roleAccessManager;
	}

	public void setRoleAccessManager(
			GenericManager<RoleScreenAccess, Long> roleAccessManager) {
		this.roleAccessManager = roleAccessManager;
	}

	
}