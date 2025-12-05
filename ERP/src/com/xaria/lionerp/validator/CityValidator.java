package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.City;
 
/**
 * 
 * @author Inbaraj
 *
 */

public class CityValidator extends BaseValidator {
	public boolean supports(Class City)	{
		return City.class.equals(City);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		City _city = (City) object;
		
		if (null == _city) {
			_log.error("_city is null");
		} else {
			
			errMsg = alphaNumericCheck(_city.getCityName(), true, true, "1", "25", notAllowEngArb);

			if(null != errMsg) {
				errors.rejectValue("cityName",errMsg ,new Object[] {new Integer(25)},"");
			}			
		}
	}
}
