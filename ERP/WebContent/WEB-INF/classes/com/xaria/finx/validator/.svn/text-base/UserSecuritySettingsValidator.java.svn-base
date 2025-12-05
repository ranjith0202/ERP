package com.xaria.finx.validator;


import org.springframework.validation.Errors;

import com.xaria.finx.model.UserSecuritySettings;
 
/**
 * 
 * @author Sitrarasan
 *
 */

public class UserSecuritySettingsValidator extends BaseValidator {
	public boolean supports(Class userSecuritySettings)	{
		return UserSecuritySettings.class.equals(userSecuritySettings);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		UserSecuritySettings _userSecuritySettings = (UserSecuritySettings) object; 
		
		if (null == _userSecuritySettings) {
			_log.error("_userSecuritySettings is null");
		} else {			
			  if(null != _userSecuritySettings.getMinLengthStr() && 
	    				_userSecuritySettings.getMinLengthStr().trim().length()>0) {
				errMsg = XTValidation.numericCheck(_userSecuritySettings.getMinLengthStr(), true, 1, 0, "Unsigned.Integer",true);
				if(null != errMsg) {
					errors.rejectValue("minLengthStr",errMsg ,new Object[] {new Integer(1)},"");
				}
			}
			if(null != _userSecuritySettings.getForcePwdChangeStr() &&
    				_userSecuritySettings.getForcePwdChangeStr().trim().length()>0) {
				errMsg = XTValidation.numericCheck(_userSecuritySettings.getForcePwdChangeStr(), false, 4, 0, "Unsigned.Integer",true);
				if(null != errMsg) {
					errors.rejectValue("forcePwdChangeStr",errMsg ,new Object[] {new Integer(4)},"");
				}
			}
			if(null != _userSecuritySettings.getUserMaxStr() &&
    				_userSecuritySettings.getUserMaxStr().trim().length()>0) {
				errMsg = XTValidation.numericCheck(_userSecuritySettings.getUserMaxStr(), false, 4, 0, "Unsigned.Integer",true);
				if(null != errMsg) {
					errors.rejectValue("userMaxStr",errMsg ,new Object[] {new Integer(4)},"");
				}
			}
			if(null != _userSecuritySettings.getPwdNonRepStr() && 
    				_userSecuritySettings.getPwdNonRepStr().trim().length()>0) {
				errMsg = XTValidation.numericCheck(_userSecuritySettings.getPwdNonRepStr(), false, 4, 0, "Unsigned.Integer",true);
				if(null != errMsg) {
					errors.rejectValue("pwdNonRepStr",errMsg ,new Object[] {new Integer(4)},"");
				}
			}
			if(null != _userSecuritySettings.getLoginAttemphStr() && 
    				_userSecuritySettings.getLoginAttemphStr().trim().length()>0) {
				errMsg = XTValidation.numericCheck(_userSecuritySettings.getLoginAttemphStr(), false, 4, 0, "Unsigned.Integer",true);
				if(null != errMsg) {
					errors.rejectValue("loginAttemphStr",errMsg ,new Object[] {new Integer(4)},"");
				}
			}
		}
	}
 }
