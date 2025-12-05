package com.xaria.finx.security;

import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.xaria.finx.common.Application;
import com.xaria.finx.common.FromBean;
import com.xaria.finx.common.MenuBean;
import com.xaria.finx.util.Helper;

public class ApplicationGateway extends HandlerInterceptorAdapter{

	private static final Logger _log = Logger.getLogger(ApplicationGateway.class);

	//before the actual handler will be executed
	public boolean preHandle(HttpServletRequest request,
		HttpServletResponse response, Object handler)
	    throws Exception {
 

		response.setHeader("Cache-Control","no-store");
		response.setHeader("Pragma","no-cache"); //HTTP 1.0
		response.setDateHeader ("Expires", 0);

		response.setCharacterEncoding("UTF-8");
		response.setContentType("application/json; charset=UTF-8");
		
		String reqUrl = request.getRequestURI();
		int lastIndex = reqUrl.lastIndexOf("/"); 
		
		HttpSession _HttpSession = request.getSession(false); 
		
		if(null != request.getParameter("formName") && request.getParameter("formName").trim().length() > 0) {
			if(null != _HttpSession) {
				_HttpSession.setAttribute("formName", request.getParameter("formName"));
				
				System.out.println(">>>>>>>>>>>>"+_HttpSession.getAttribute("formName"));
			}
		}
		
		boolean checkUrl = Boolean.FALSE;
		 
		_log.error("reqUrl....."+reqUrl);
		
		if(null != request.getParameter("successNum")) {
			return Boolean.TRUE;
		}
 
		if(lastIndex != reqUrl.length()) { 
			if(reqUrl.contains("lookupMaster.htm") || reqUrl.contains("login.htm") ||
					reqUrl.contains("changePassword.htm") || reqUrl.contains("logout.htm")) { 
				
				return true;
			} else {
				checkUrl = Boolean.TRUE;
			}
		} else {
			response.sendRedirect("login.htm");
			return false;
		}	
		
	    if(checkUrl && (null == _HttpSession || 
			  null == _HttpSession.getAttribute("USER_ID"))) {
		   response.sendRedirect("login.htm");
		   return false;
	    }
		List<MenuBean> menuList = (List<MenuBean>)_HttpSession.getAttribute("menuXML");
		
		int F5_ACTIVE = Helper.getApplicationParamInt("F5_ACTIVE");
		
		if(F5_ACTIVE == 1) {
			if(null == request.getParameter("avoidToken")) {
				String sessionPage = (String) _HttpSession.getAttribute("successNo");
				String pageVerificationNo = request.getParameter("successNo");
		
				Boolean retunFlg = Boolean.TRUE; 
				 
				if(null == sessionPage || sessionPage.equals(pageVerificationNo)) {
					_HttpSession.setAttribute("PrevioussuccessNo",pageVerificationNo);
					Random randomGenerator = new Random();			
					pageVerificationNo = String.valueOf(randomGenerator.nextLong());
					_HttpSession.setAttribute("successNo",pageVerificationNo);
		
				} else {
					//Comment in DEV Mode
					response.sendRedirect("login.htm");
					retunFlg = Boolean.FALSE;
					request.getSession().invalidate();
					return false;
				}
			}
		}
		reqUrl = reqUrl.substring(lastIndex+1);
		
		if(!reqUrl.equals("home.htm")) {
			for (MenuBean menuBean : menuList) { 
				for (MenuBean subMenu : menuBean.getSubMenuList()) {  
					for (FromBean formBean : subMenu.getFromList()) {
						
						if(formBean.getModuleUrl().equals(reqUrl)){
						 return Boolean.TRUE;
						}					
					}
			    }				
			} 
		} else {
			 return Boolean.TRUE;
		}
		 
		return Boolean.TRUE;
		/* _HttpSession.invalidate();
		 response.sendRedirect("AccessDenied.jsp");

		 return Boolean.FALSE;*/
	}

	//after the handler is executed
	public void postHandle(
		HttpServletRequest request, HttpServletResponse response,
		Object handler, ModelAndView modelAndView)
		throws Exception {


		if(null == modelAndView) {

			HttpSession _HttpSession = request.getSession(false);
			if(null != _HttpSession) {
			request.getSession(false).setAttribute("successNo",
					request.getSession(false).getAttribute("PrevioussuccessNo"));
			}
		}
	}
}