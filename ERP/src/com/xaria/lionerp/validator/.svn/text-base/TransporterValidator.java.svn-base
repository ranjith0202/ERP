package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.Transporter;

 
/**
 * 
 * @author Beer
 *
 */

public class TransporterValidator extends BaseValidator {
	public boolean supports(Class Transporter)	{
		return Transporter.class.equals(Transporter);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		Transporter _TransporterMaster = (Transporter) object;
		
		if (null == _TransporterMaster) {
			_log.error("_TransporterMaster is null");
		} else {
			
			errMsg = alphaNumericCheck(_TransporterMaster.getTransporterCode(), true, true, "1","20",Boolean.TRUE);

			if(null != errMsg) {
				errors.rejectValue("transporterCode",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg = alphaNumericCheck(_TransporterMaster.getTransporterName(), true, true, "1","50",Boolean.FALSE);

			if(null != errMsg) {
				errors.rejectValue("transporterName",errMsg ,new Object[] {new Integer(50)},"");
			}
			
						
			errMsg = alphaNumericCheck(_TransporterMaster.getAddress1(), true, true, "1","100",Boolean.FALSE);
			
			if(null != errMsg) {
				errors.rejectValue("address1",errMsg ,new Object[] {new Integer(100)},"");
			}
			
			
			
			/*errMsg = numericCheck(String.valueOf(_Branch.getPinCode()), false, 6,0, "Unsigned.Real");
			
			if(null != errMsg) {
			errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(25)},"");
			} */
			
		/*	errMsg = numericCheck(String.valueOf(_TransporterMaster.getPinCode()), true, 6, 0, "Signed.Integer");

			if(null != errMsg) {
				errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(6)},"");
			}
			*/
			errMsg = alphaNumericCheck(String.valueOf(_TransporterMaster.getPinCode()), false, true, "0", "6", false);

			if(null != errMsg) {
				errors.rejectValue("pinCode",errMsg ,new Object[] {new Integer(6)},"");
			}
			
			errMsg = alphaNumericCheck(_TransporterMaster.getPhoneNumber1(), false, true, "1","25",Boolean.TRUE);
			
			if(null != errMsg) {
				errors.rejectValue("phoneNumber1",errMsg ,new Object[] {new Integer(25)},"");
			}
			
           			
			/*errMsg = alphaNumericCheck(_Branch.getSmsoBranchCode(), true, true, "1","20",Boolean.TRUE);
			
			if(null != errMsg) {
				errors.rejectValue("smsoBranchCode",errMsg ,new Object[] {new Integer(20)},"");
			}*/
			
			
			
			
			errMsg = emailCheck(_TransporterMaster.getEmailId(),false);
			if(null != errMsg) {
				errors.rejectValue("emailId",errMsg ,new Object[] {new Integer(50)},"");
			}
		}
	}
}
