package com.xaria.finx.validator;


import org.springframework.validation.Errors;

import com.xaria.finx.bean.LoginBean;
 
/**
 * 
 * @author Venkatesh
 *
 */

public class LoginMasterValidator extends BaseValidator {
	public boolean supports(Class loginBean)	{
		return LoginBean.class.equals(loginBean);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		LoginBean loginBean = (LoginBean) object; 
		
		if (null == loginBean) {
			_log.error("loginBean is null");
		} else {
			
			errMsg = alphaNumericCheck(loginBean.getLoginId(), true, true, "0", "20", false);

			if(null != errMsg) {
				errors.rejectValue("loginId",errMsg ,new Object[] {new Integer(20)},"");
			}

			errMsg = alphaNumericCheck(loginBean.getUserPassword(), true, true, "0", "50", false);

			if(null != errMsg) {
				errors.rejectValue("userTempPassword",errMsg ,new Object[] {new Integer(50)},"");
			}
			
		}
	}
}
