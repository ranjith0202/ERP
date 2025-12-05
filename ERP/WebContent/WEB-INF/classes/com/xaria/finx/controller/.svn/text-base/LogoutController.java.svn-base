package com.xaria.finx.controller;

import java.sql.Timestamp;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.AbstractController;

import com.sun.jersey.core.impl.provider.entity.XMLJAXBElementProvider.App;
import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.common.Application;
import com.xaria.finx.model.LoginAudit;

public class LogoutController extends AbstractController  {
	
		protected GenericManager<LoginAudit, Long> genericManager;
	 	
	protected ModelAndView handleRequestInternal(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		 	 	
		 	//Audit Trail Update logout time//
			
		 	LoginAudit _LoginAudit=new LoginAudit();
		 	
		 	_LoginAudit.setLogoutTime(new Timestamp(System
							.currentTimeMillis()));
			
			
			HttpSession _HttpSession =  request.getSession(false);
			
			if(null != _HttpSession && null != _HttpSession.getAttribute("AUDIT_ID")){
			genericManager.updateRecordByQry(
					"update LoginAudit set logoutTime='"+_LoginAudit.getLogoutTime()+"' " +
							" where auditId="+ _HttpSession.getAttribute("AUDIT_ID"), null);
			}
			
			Application.userSessionMap.remove(_HttpSession.getAttribute("USER_ID"));
			
		//End//

		if(null != _HttpSession) {
			_HttpSession.invalidate();
		}
		response.sendRedirect("login.htm");
		return null;
	}
	 	
		public GenericManager<LoginAudit, Long> getGenericManager() {
			return genericManager;
		}
		public void setGenericManager(GenericManager<LoginAudit, Long> genericManager) {
			this.genericManager = genericManager;
		}

 
	

}
