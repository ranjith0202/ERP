package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.Country;
import com.xaria.lionerp.model.State;
 
/**
 * 
 * @author murugavel
 *
 */

public class StateValidator extends BaseValidator {
	public boolean supports(Class State)	{
		return State.class.equals(State);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		State _state = (State) object;
		
		if (null == _state) {
			_log.error("_state is null");
		} else {
			
			errMsg = alphaNumericCheck(_state.getStateName(), true, true, "1", "25", notAllowEngArb);

			if(null != errMsg) {
				errors.rejectValue("stateName",errMsg ,new Object[] {new Integer(25)},"");
			}			
		}
	}
}
