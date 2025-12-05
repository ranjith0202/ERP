package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.finx.validator.BaseValidator;
import com.xaria.finx.validator.XTValidation;
import com.xaria.lionerp.model.Uom;


/**
 * 
 * @author Beer
 *
 */

public class UomValidator extends BaseValidator {
	public boolean supports(Class Uom)	{
		return Uom.class.equals(Uom);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		Uom _Uom = (Uom) object; 
		
		if (null == _Uom) {
			_log.error("_Uom is null");
		} else {
			
			errMsg =XTValidation.alphaNumericCheck(_Uom.getUomCode(),true,true,"0","20",true);

			if(null != errMsg) {
				errors.rejectValue("uomCode",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg =XTValidation.alphaNumericCheck(_Uom.getUomName(),true,true,"0","200",true);

			if(null != errMsg) {
				errors.rejectValue("uomName",errMsg ,new Object[] {new Integer(20)},"");
			}

		}
	}
}
