package com.xaria.finx.validator;


import org.springframework.validation.Errors;

import com.xaria.finx.model.MasterAuditRep;

 
/**
 * 
 * @author Ram
 *
 */

public class MasterAuditRepValidator extends BaseValidator {
	public boolean supports(Class MasterAuditRep)	{
		return MasterAuditRep.class.equals(MasterAuditRep);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		MasterAuditRep _MasterAuditRep = (MasterAuditRep) object;
		
		if (null == _MasterAuditRep) {
			_log.error("_LoginAuditReport is null");
		} else {		
			errMsg = dateCheck(_MasterAuditRep.getFromDateString(),true);
				
			if(null != errMsg) {
				errors.rejectValue("fromDateString",errMsg);
			}
			
			errMsg = dateCheck(_MasterAuditRep.getToDateString(),true);
			
			if(null != errMsg) {
				errors.rejectValue("toDateString",errMsg);
			}
			
			if(null == errMsg) {
				errMsg = compareDateCheck(_MasterAuditRep.getFromDateString(), _MasterAuditRep.getToDateString());
			}
			
			if(null != errMsg) {
				errors.rejectValue("fromDateString",errMsg);
			}
			
			errMsg = mandatoryCheckOnly(_MasterAuditRep.getMasterValue());
			if(null != errMsg) {
				errors.rejectValue("masterValue",errMsg);
			}
		} 
			
	}
}
