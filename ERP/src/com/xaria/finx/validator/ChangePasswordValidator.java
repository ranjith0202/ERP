package com.xaria.finx.validator;


import org.springframework.validation.Errors;

import com.xaria.finx.model.ChangePassword;
 
/**
 * 
 * @author Venkatesh
 *
 */

public class ChangePasswordValidator extends BaseValidator {
	public boolean supports(Class _ChangePassword)	{
		return ChangePassword.class.equals(_ChangePassword);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		ChangePassword _ChangePassword = (ChangePassword) object; 
		
		if (null == _ChangePassword) {
			_log.error("_ChangePassword is null");
		} else {
			
			errMsg = mandatoryCheckOnly(_ChangePassword.getOldPassword());

			if(null != errMsg) {
				errors.rejectValue("oldPassword",errMsg ,new Object[] {new Integer(12)},"");
			}
			
			errMsg = mandatoryCheckOnly(_ChangePassword.getNewPassword());

			if(null != errMsg) {
				errors.rejectValue("newPassword",errMsg ,new Object[] {new Integer(12)},"");
			}
			
			errMsg = mandatoryCheckOnly(_ChangePassword.getConfirmPassword());
			if(null != errMsg) {
				errors.rejectValue("confirmPassword",errMsg ,new Object[] {new Integer(12)},"");
			}
			
			if (null == errMsg && !_ChangePassword.getConfirmPassword().equals(
					_ChangePassword.getNewPassword())) {				
				errors.rejectValue("confirmPassword","Password.mismatch" ,new Object[] {new Integer(12)},""); 
			}
			
		}
	}
}
