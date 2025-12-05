package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.StockArea;


/**
 * 
 * @author murugavel
 *
 */

public class StockAreaValidator extends BaseValidator {
	public boolean supports(Class StockArea)	{
		return StockArea.class.equals(StockArea);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		StockArea _stockMaster = (StockArea) object;
		
		if (null == _stockMaster) {
			_log.error("_stockMaster is null");
		} else {
			
			errMsg = alphaNumericCheck(_stockMaster.getStockAreaCode(), true, true, "1","20",Boolean.TRUE);

			if(null != errMsg) {
				errors.rejectValue("stockAreaCode",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg = alphaNumericCheck(_stockMaster.getStockAreaName(), true, true, "1", "50", notAllowEngArb);

			if(null != errMsg) {
				errors.rejectValue("stockAreaName",errMsg ,new Object[] {new Integer(50)},"");
			}		
			errMsg = alphaNumericCheck(_stockMaster.getCountry(), true, true, "1", "50", notAllowEngArb);

			if(null != errMsg) {
				errors.rejectValue("country",errMsg ,new Object[] {new Integer(50)},"");
			}			
		}
	}
}
