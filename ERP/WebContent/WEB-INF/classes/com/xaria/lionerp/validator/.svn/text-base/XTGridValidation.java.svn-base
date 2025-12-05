package com.xaria.lionerp.validator;

import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.validation.Validator;

import com.xaria.finx.util.Helper;
import com.xaria.finx.validator.XTValidation;
import com.xaria.lionerp.model.PurchaseOrderDtl;
 
/**
 * 
 * @author Thiru
 *
 */

public abstract  class XTGridValidation implements Validator {
	public  static Logger _log = Logger.getLogger(XTGridValidation.class);
	
	public static boolean poGridValidation(List<PurchaseOrderDtl> _poDtlList) throws Exception {
	  
		Iterator<PurchaseOrderDtl> _Iterator = _poDtlList.iterator();

		Boolean anyError = Boolean.FALSE;
		int i=0;
		int listSize =  _poDtlList.size();
	
		if(listSize == 0){
			anyError = Boolean.TRUE;
		}
		
		while(_Iterator.hasNext()) { 
		
			PurchaseOrderDtl _poDtl = _Iterator.next();  
			
			 String	errMsg =XTValidation.dateCheck(_poDtl.getDueDtStr(), true);
				
			if(null != errMsg) {
				_poDtl.setErrMsgDueDate(Helper.getDynamicMessage(errMsg, new 
						String[] {"10"})); 
				anyError = Boolean.TRUE;
			}
			
		  i++;
		
		}
		
		
		return anyError;
	}
		
	

}
