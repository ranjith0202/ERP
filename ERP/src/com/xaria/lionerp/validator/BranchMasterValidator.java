package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.BranchMaster;

 
/**
 * 
 * @author Inba
 *
 */

public class BranchMasterValidator extends BaseValidator {
	public boolean supports(Class BranchMaster)	{
		return BranchMaster.class.equals(BranchMaster);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		BranchMaster _BranchMaster = (BranchMaster) object;
		
		if (null == _BranchMaster) {
			_log.error("_BranchMaster is null");
		} else {
			
			errMsg = alphaNumericCheck(_BranchMaster.getBranchCode(), true, true, "1","20",Boolean.TRUE);

			if(null != errMsg) {
				errors.rejectValue("branchCode",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg = alphaNumericCheck(_BranchMaster.getBranchName(), true, true, "1","50",Boolean.TRUE);

			if(null != errMsg) {
				errors.rejectValue("branchName",errMsg ,new Object[] {new Integer(50)},"");
			}
			
						
			errMsg = alphaNumericCheck(_BranchMaster.getAddress1(), true, true, "1","100",Boolean.FALSE);
			
			if(null != errMsg) {
				errors.rejectValue("address1",errMsg ,new Object[] {new Integer(100)},"");
			}
			
			errMsg = alphaNumericCheck(_BranchMaster.getAddress2(), false, true, "1","100",Boolean.FALSE);
			
			if(null != errMsg) {
				errors.rejectValue("address2",errMsg ,new Object[] {new Integer(100)},"");
			}
			
			/*errMsg = numericCheck(String.valueOf(_BranchMaster.getPinCode()), true, 6, 0, "Signed.Integer");

			if(null != errMsg) {
				errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(6)},"");
			}
			
			errMsg = alphaNumericCheck(String.valueOf(_BranchMaster.getPinCode()), false, true, "6", "6", false);

			if(null != errMsg) {
				errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(6)},"");
			}
			*/
			errMsg = alphaNumericCheck(_BranchMaster.getPhoneNumber1(), false, true, "1","25",Boolean.TRUE);
			
			if(null != errMsg) {
				errors.rejectValue("phoneNumber1",errMsg ,new Object[] {new Integer(25)},"");
			}
			
           errMsg = alphaNumericCheck(_BranchMaster.getPhoneNumber2(), false, true, "1","25",Boolean.TRUE);
			
			if(null != errMsg) {
				errors.rejectValue("phoneNumber2",errMsg ,new Object[] {new Integer(25)},"");
			}

			errMsg = alphaNumericCheck(_BranchMaster.getFaxNumber(), false, true, "1","25",Boolean.TRUE);
			
			if(null != errMsg) {
				errors.rejectValue("faxNumber",errMsg ,new Object[] {new Integer(25)},"");
			}
			
			errMsg = emailCheck(_BranchMaster.getEmailId(),false);
			if(null != errMsg) {
				errors.rejectValue("emailId",errMsg ,new Object[] {new Integer(50)},"");
			}
		}
	}
}
