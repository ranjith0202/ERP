package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.Supplier;
 
/**
 * 
 * @author Thamizh J
 *
 */

public class SupplierValidator extends BaseValidator {
	public boolean supports(Class Supplier)	{
		return Supplier.class.equals(Supplier);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		Supplier _Supplier = (Supplier) object;
		
		if (null == _Supplier) {
			_log.error("_Supplier is null");
		} else {
			
			errMsg = alphaNumericCheck(_Supplier.getSupplierCode(), true, true, "1","20",Boolean.TRUE);

			if(null != errMsg) {
				errors.rejectValue("supplierCode",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg = alphaNumericCheck(_Supplier.getSupplierName(), true, true, "1","50",Boolean.FALSE);

			if(null != errMsg) {
				errors.rejectValue("supplierName",errMsg ,new Object[] {new Integer(50)},"");
			}
			
						
			errMsg = alphaNumericCheck(_Supplier.getAddress1(), true, true, "1","100",Boolean.FALSE);
			
			if(null != errMsg) {
				errors.rejectValue("address1",errMsg ,new Object[] {new Integer(100)},"");
			}
			
			
			errMsg = numericCheck(String.valueOf(_Supplier.getPinCode()), false, 6, 0, "Signed.Integer");

			if(null != errMsg) {
				errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(6)},"");
			}
			
			/*errMsg = alphaNumericCheck(String.valueOf(_Supplier.getPinCode()), false, true, "6", "6", false);

			if(null != errMsg) {
				errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(6)},"");
			}*/
			
			errMsg = alphaNumericCheck(_Supplier.getPhoneNumber1(), false, true, "1","25",Boolean.TRUE);
			
			if(null != errMsg) {
				errors.rejectValue("phoneNumber1",errMsg ,new Object[] {new Integer(25)},"");
			}
			
			errMsg = emailCheck(_Supplier.getEmailId(),false);
			if(null != errMsg) {
				errors.rejectValue("emailId",errMsg ,new Object[] {new Integer(50)},"");
			}
		}
	}
}
