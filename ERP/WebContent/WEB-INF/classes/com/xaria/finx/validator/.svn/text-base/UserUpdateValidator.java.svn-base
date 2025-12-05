package com.xaria.finx.validator;


import org.springframework.validation.Errors;

import com.xaria.finx.model.UserMaster;
 
/**
 * 
 * @author Prabhu
 *
 */

public class UserUpdateValidator extends BaseValidator {
	public boolean supports(Class UserMaster)	{
		return UserMaster.class.equals(UserMaster);
	}
	
	public void validate(Object object, Errors errors) {		
		String errMsg = null;
		UserMaster _userMaster = (UserMaster) object;
		_log.info("came here");
		if (null == _userMaster) {
			_log.error("_userMaster is null");
		} else {
			
			errMsg = XTValidation.lookupCheck(_userMaster.getUserName(), _userMaster.getUserId(), true);
			if(null != errMsg) {
				
				errors.rejectValue("userName",errMsg ,new Object[] {new Integer(50)},"");
			}
		}
	}
}