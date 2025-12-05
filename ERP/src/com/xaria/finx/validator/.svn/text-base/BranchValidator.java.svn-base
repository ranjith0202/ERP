package com.xaria.finx.validator;


import org.springframework.validation.Errors;

import com.xaria.finx.model.Branch;
 
/**
 * 
 * @author Thamizh J
 *
 */

public class BranchValidator extends BaseValidator {
	public boolean supports(Class Branch)	{
		return Branch.class.equals(Branch);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		Branch _Branch = (Branch) object;
		
		if (null == _Branch) {
			_log.error("_Branch is null");
		} else {
			
			errMsg = alphaNumericCheck(_Branch.getBranchCode(), true, true, "1","20",Boolean.TRUE);

			if(null != errMsg) {
				errors.rejectValue("branchCode",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg = alphaNumericCheck(_Branch.getBranchName(), true, true, "1","50",Boolean.TRUE);

			if(null != errMsg) {
				errors.rejectValue("branchName",errMsg ,new Object[] {new Integer(50)},"");
			}
			
			errMsg = alphaNumericCheck(_Branch.getSmsoBranchCode(), true, true, "1","10",Boolean.FALSE);

			if(null != errMsg) {
				errors.rejectValue("smsoBranchCode",errMsg ,new Object[] {new Integer(50)},"");
			}
			
			errMsg = alphaNumericCheck(_Branch.getAddress1(), true, true, "1","100",Boolean.FALSE);
			
			if(null != errMsg) {
				errors.rejectValue("address1",errMsg ,new Object[] {new Integer(100)},"");
			}
			
			errMsg = alphaNumericCheck(_Branch.getAddress2(), false, true, "1","100",Boolean.FALSE);
			
			if(null != errMsg) {
				errors.rejectValue("address2",errMsg ,new Object[] {new Integer(100)},"");
			}
			
			errMsg = alphaNumericCheck(_Branch.getAddress3(), false, true, "1","100",Boolean.FALSE);
			
			if(null != errMsg) {
				errors.rejectValue("address3",errMsg ,new Object[] {new Integer(100)},"");
			}
			
			/*errMsg = numericCheck(String.valueOf(_Branch.getPinCode()), false, 6,0, "Unsigned.Real");
			
			if(null != errMsg) {
			errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(25)},"");
			} */
			
			errMsg = numericCheck(String.valueOf(_Branch.getPinCode()), true, 6, 0, "Signed.Integer");

			if(null != errMsg) {
				errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(6)},"");
			}
			
			errMsg = alphaNumericCheck(String.valueOf(_Branch.getPinCode()), false, true, "6", "6", false);

			if(null != errMsg) {
				errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(6)},"");
			}
			
			errMsg = alphaNumericCheck(_Branch.getPhoneNumber(), false, true, "1","25",Boolean.TRUE);
			
			if(null != errMsg) {
				errors.rejectValue("phoneNumber",errMsg ,new Object[] {new Integer(25)},"");
			}

			errMsg = alphaNumericCheck(_Branch.getFaxNumber(), false, true, "1","25",Boolean.TRUE);
			
			if(null != errMsg) {
				errors.rejectValue("faxNumber",errMsg ,new Object[] {new Integer(25)},"");
			}
			
			/*errMsg = alphaNumericCheck(_Branch.getSmsoBranchCode(), true, true, "1","20",Boolean.TRUE);
			
			if(null != errMsg) {
				errors.rejectValue("smsoBranchCode",errMsg ,new Object[] {new Integer(20)},"");
			}*/
			
			
			
			
			errMsg = emailCheck(_Branch.getEmailId(),false);
			if(null != errMsg) {
				errors.rejectValue("emailId",errMsg ,new Object[] {new Integer(50)},"");
			}
		}
	}
}
