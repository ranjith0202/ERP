package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;


import com.xaria.finx.validator.BaseValidator;
import com.xaria.lionerp.model.Currency;
 
/**
 * 
 * @author Vijay
 */

public class CurrencyValidator extends BaseValidator {
	public boolean supports(Class Currency)	{
		return Currency.class.equals(Currency);
	}
	
	public void validate(Object object, Errors errors) {
		String errMsg = "";
		Currency _currencyMaster = (Currency) object;
		
		if (null == _currencyMaster) {
			_log.error("_currencyMaster is null");
		} else {
			
			errMsg = alphaNumericCheck(_currencyMaster.getCurrencyCode(), true, true, "0", "20", notAllowCodeArb);
			if(null != errMsg) {
				errors.rejectValue("currencyCode",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg = alphaNumericCheck(_currencyMaster.getCurrencyName(), true, true, "0", "50", notAllowCodeArb);
			if(null != errMsg) {
				errors.rejectValue("currencyName",errMsg ,new Object[] {new Integer(100)},"");
			}
			
			errMsg = alphaNumericCheck(_currencyMaster.getFractionName(), true, true, "0", "50", false);
			if(null != errMsg) {
				errors.rejectValue("fractionName",errMsg ,new Object[] {new Integer(100)},"");
			}
			
				
			
	  } 
  }
}
