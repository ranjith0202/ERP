package com.xaria.finx.validator;


import org.springframework.validation.Errors;

import com.xaria.finx.model.ResetPassword;
 
/**
 * 
 * @author Venkatesh
 *
 */

public class ResetPasswordValidator extends BaseValidator {
	public boolean supports(Class _ResetPassword)	{
		return ResetPassword.class.equals(_ResetPassword);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		ResetPassword _ResetPassword = (ResetPassword) object; 
		
		if (null == _ResetPassword) {
			_log.error("_ResetPassword is null");
		} else {
			
			errMsg = XTValidation.lookupCheck(_ResetPassword.getUserName(),_ResetPassword.getUserId(),true);

			if(null != errMsg) {
				errors.rejectValue("userName",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg = mandatoryCheckOnly(_ResetPassword.getNewPassword());

			if(null != errMsg) {
				errors.rejectValue("newPassword",errMsg ,new Object[] {new Integer(12)},"");
			}
			
			errMsg = mandatoryCheckOnly(_ResetPassword.getConfirmPassword());
			if(null != errMsg) {
				errors.rejectValue("confirmPassword",errMsg ,new Object[] {new Integer(12)},"");
			}
			
			if (null == errMsg && !_ResetPassword.getConfirmPassword().equals(
					_ResetPassword.getNewPassword())) {				
				errors.rejectValue("confirmPassword","Password.mismatch" ,new Object[] {new Integer(12)},""); 
			}
			
		}
	}
}
