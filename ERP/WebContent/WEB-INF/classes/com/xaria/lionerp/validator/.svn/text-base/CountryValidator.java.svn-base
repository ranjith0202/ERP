package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.Country;
 
/**
 * 
 * @author murugavel
 *
 */

public class CountryValidator extends BaseValidator {
	public boolean supports(Class Country)	{
		return Country.class.equals(Country);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		Country _countryMaster = (Country) object;
		
		if (null == _countryMaster) {
			_log.error("_countryMaster is null");
		} else {
			
			errMsg = alphaNumericCheck(_countryMaster.getCountryCode(), true, true, "1","20",Boolean.TRUE);

			if(null != errMsg) {
				errors.rejectValue("countryCode",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg = alphaNumericCheck(_countryMaster.getCountryName(), true, true, "1", "50", notAllowEngArb);

			if(null != errMsg) {
				errors.rejectValue("countryName",errMsg ,new Object[] {new Integer(50)},"");
			}			
		}
	}
}
