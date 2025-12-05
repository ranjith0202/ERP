package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.DeductionMaster;


 
/**
 * 
 * @author Pushparaj S
 *
 */

public class DeductionMasterValidator extends BaseValidator {
	public boolean supports(Class Dedution)	{
		return DeductionMaster.class.equals(Dedution);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		DeductionMaster _deduction = (DeductionMaster) object;
		
		if (null == _deduction) {
			_log.error("_deduction is null");
		} else {
			
			errMsg = alphaNumericCheck(_deduction.getDeductionName(), true, true, "1", "50", notAllowEngArb);

			if(null != errMsg) {
				errors.rejectValue("deductionName",errMsg ,new Object[] {new Integer(50)},"");
			}			
		}
	}
}
