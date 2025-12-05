package com.xaria.finx.validator;


import java.util.Iterator;

import org.springframework.validation.Errors;

import com.xaria.finx.model.UserMaster;
 
/**
 * 
 * @author Prabhu
 *
 */

public class UserMasterValidator extends BaseValidator {
	public boolean supports(Class UserMaster)	{
		return UserMaster.class.equals(UserMaster);
	}
	
	public void validate(Object object, Errors errors) {		
		String errMsg = null;
		boolean nameSpaceCheck=Boolean.FALSE;
		boolean ishomeBrEmpty=Boolean.TRUE;
		UserMaster _userMaster = (UserMaster) object;
		if (null == _userMaster) {
			_log.error("_userMaster is null");
		} else {
					
			errMsg = alphaNumericCheck(_userMaster.getUserName(), true, true, "0", "20", false);
			if(null != errMsg) {
				errors.rejectValue("userName",errMsg ,new Object[] {new Integer(20)},"");
				nameSpaceCheck=Boolean.TRUE;
			}
			if(!nameSpaceCheck) {
				
				errMsg = spaceCheck(_userMaster.getUserName());
				if(null != errMsg) {
					
					errors.rejectValue("userName",errMsg ,new Object[] {new Integer(20)},"");
				}
			}			
			
			errMsg = mandatoryCheckOnly(_userMaster.getRoleId());
			if(null != errMsg) {
				errors.rejectValue("roleId",errMsg ,new Object[] {new Integer(10)},"");
			}
			
			errMsg = mandatoryCheckOnly(_userMaster.getHomeBranch());
			if(null != errMsg) {
				errors.rejectValue("homeBranch",errMsg ,new Object[] {new Integer(10)},"");
				ishomeBrEmpty = Boolean.FALSE;
			}
			
			if(null==_userMaster.getUserId()) {
			
				errMsg = mandatoryCheckOnly(_userMaster.getPassword());
				if(null != errMsg) {
					errors.rejectValue("password",errMsg ,new Object[] {new Integer(20)},"");
				}
				errMsg = mandatoryCheckOnly(_userMaster.getCnPassword());
				if(null != errMsg) {
					errors.rejectValue("cnPassword",errMsg ,new Object[] {new Integer(20)},"");
				}
			}		
			
		}
	}

}