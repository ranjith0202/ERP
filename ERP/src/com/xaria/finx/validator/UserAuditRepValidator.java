package com.xaria.finx.validator;


import org.springframework.validation.Errors;

import com.xaria.finx.model.UserAuditRep;

 
/**
 * 
 * @author Ram
 *
 */

public class UserAuditRepValidator extends BaseValidator {
	public boolean supports(Class UserAuditRep)	{
		return UserAuditRep.class.equals(UserAuditRep);
	}
	
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		UserAuditRep _UserAuditRep = (UserAuditRep) object;
		
		if (null == _UserAuditRep) {
			_log.error("UserAuditRep is null");
		} else {
			
			errMsg = dateCheck(_UserAuditRep.getFromDateString(),true);
			if(null != errMsg) {
				errors.rejectValue("fromDateString",errMsg);
			}
			
			errMsg = dateCheck(_UserAuditRep.getToDateString(),true);
			if(null != errMsg) {
				errors.rejectValue("toDateString",errMsg);
			}
			
			if(null == errMsg) {
				errMsg = compareDateCheck(_UserAuditRep.getFromDateString(), _UserAuditRep.getToDateString());
			}
			
			if(null != errMsg) {
				errors.rejectValue("fromDateString",errMsg);
			}
			
			errMsg = mandatoryCheckOnly(_UserAuditRep.getUserValue());
			if(null != errMsg) {
				errors.rejectValue("userValue",errMsg);
			}
			
			errMsg = XTValidation.lookupCheck(_UserAuditRep.getUserName(), _UserAuditRep.getUserId(), false);
			if(null != errMsg) {
				errors.rejectValue("userName",errMsg ,new Object[] {new Integer(25)},"");
			}
		} 
			
	}
}
