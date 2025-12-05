package com.xaria.finx.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.PurchaseReqHdr;
 
/**
 * 
 * @author Ulaganathan
 *
 */

public class PurchaseRequestValidator extends BaseValidator {

	
	public boolean supports(Class _pRequestHdr)	{
		return PurchaseReqHdr.class.equals(_pRequestHdr);
	}
	
	public void validate(Object object, Errors errors)	{		 
		String errMsg = null;
		PurchaseReqHdr _pRequestHdr = (PurchaseReqHdr) object;
		
		if (null == _pRequestHdr) {
			_log.error("_pRequestHdr is null");
		} else {
			
			errMsg = dateCheck(_pRequestHdr.getPrDateStr(),true);
			if(null != errMsg) {
				errors.rejectValue("prDateStr",errMsg ,new Object[] {new Integer(10)},"");
			}
			
			
			errMsg = XTValidation.mandatoryCheckOnly(_pRequestHdr.getBranchId());
			if(null != errMsg) {
				errors.rejectValue("branchId",errMsg ,new Object[] {new Integer(10)},"");
			}
			
			errMsg = XTValidation.mandatoryCheckOnly(_pRequestHdr.getPrDeptId());
			if(null != errMsg) {
				errors.rejectValue("prDeptId",errMsg ,new Object[] {new Integer(10)},"");
			}
		}
	}

	
}
