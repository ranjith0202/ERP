package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;

import com.xaria.lionerp.model.Department;


 
/**
 * 
 * @author Inba
 *
 */

public class DepartmentValidator extends BaseValidator {
	public boolean supports(Class DepartMaster)	{
		return Department.class.equals(DepartMaster);
	}
	
	public void validate(Object object, Errors errors)	{		
		String errMsg = null;
		Department _DepartMaster = (Department) object;
		
		if (null == _DepartMaster) {
			_log.error("_DepartMaster is null");
		} else {
			
			errMsg = alphaNumericCheck(_DepartMaster.getDepartmentName(), true, true, "1", "50", notAllowEngArb);

			if(null != errMsg) {
				errors.rejectValue("departmentName",errMsg ,new Object[] {new Integer(50)},"");
			}			
		}
	}
}
