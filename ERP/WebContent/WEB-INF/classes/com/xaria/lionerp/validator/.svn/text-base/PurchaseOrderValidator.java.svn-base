package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.PurchaseOrderHdr;


 
/**
 * 
 * @author Inba
 *
 */

public class PurchaseOrderValidator extends BaseValidator {
	public boolean supports(Class PurchaseOrderHdr)	{
		return PurchaseOrderHdr.class.equals(PurchaseOrderHdr);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		PurchaseOrderHdr _PurchaseOrderHdr = (PurchaseOrderHdr) object;
		
		if (null == _PurchaseOrderHdr) {
			_log.error("_PurchaseOrderHdr is null");
		} else {
			
			/*errMsg = alphaNumericCheck(_DepartMaster.getDepartmentName(), true, true, "1", "50", notAllowEngArb);

			if(null != errMsg) {
				errors.rejectValue("departmentName",errMsg ,new Object[] {new Integer(50)},"");
			}*/			
		}
	}
}
