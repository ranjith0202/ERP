package com.xaria.lionerp.validator;


import org.springframework.validation.Errors;
import com.xaria.finx.validator.BaseValidator;
import com.xaria.lionerp.model.Item;
 
/**
 * 
 * @author Vijay
 * 
 */

public class ItemValidator extends BaseValidator {
	public boolean supports(Class Item)	{
		return Item.class.equals(Item);
	}
	
	public void validate(Object object, Errors errors) {
		String errMsg = "";
		Item _item = (Item) object;
		
		if (null == _item) {
			_log.error("_item is null");
		} else {
			
			errMsg = alphaNumericCheck(_item.getItemCode(), true, true, "0", "20", notAllowCodeArb);
			if(null != errMsg) {
				errors.rejectValue("itemCode",errMsg ,new Object[] {new Integer(20)},"");
			}
			
			errMsg = alphaNumericCheck(_item.getItemName(), true, true, "0", "100", Boolean.FALSE);
			if(null != errMsg) {
				errors.rejectValue("itemName",errMsg ,new Object[] {new Integer(100)},"");
			}
	  } 
  }
}
