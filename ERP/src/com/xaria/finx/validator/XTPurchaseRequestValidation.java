package com.xaria.finx.validator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.validation.Validator;

import com.xaria.finx.bean.PurchaseErrMsgBean;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.PurchaseOrderHdr;
import com.xaria.lionerp.model.PurchaseReqDtl;
import com.xaria.lionerp.model.PurchaseReqHdr;
/**
 * 
 * @author Ulaganathan
 *
 */


public abstract  class XTPurchaseRequestValidation implements Validator {
	public  static Logger _log = Logger.getLogger(XTPurchaseRequestValidation.class);
	
	
	public static boolean itemDupCheck(SortedSet<PurchaseReqDtl> prDtlList){
		
		 boolean anyError = Boolean.FALSE;
		 Set<String> id=new HashSet<String>();
		
		 for (PurchaseReqDtl poDtl : prDtlList) {
			 
			if(!id.add(poDtl.getPrItemId()+"_"+poDtl.getPrItemUom())){
				String errMsg = Helper.getDynamicMessage("Common.itemCodeDuplicate", new String[] {poDtl.getItemCode()});
				
				PurchaseErrMsgBean _MsgBean=new PurchaseErrMsgBean();
				
				_MsgBean.setErrMsgitemCode(errMsg);
				poDtl.setPurchaseErrMsgBean(_MsgBean);
				anyError = Boolean.TRUE;
			}
			
		}
		 id = null;
		 return anyError;
	}
	
	public static boolean validateGrid(PurchaseReqHdr _pRequestHdr,int decimalPart) throws Exception {
		
		  int size=_pRequestHdr.getPurchaseReqDtlList().size();
		  int i=0;
		  int j=0;
		  Iterator<PurchaseReqDtl> _Iterator = _pRequestHdr.getPurchaseReqDtlList().iterator();
	      Boolean anyError = Boolean.FALSE;
	      
	      if(size == 0){
				anyError = Boolean.TRUE;
			}
		  
			while(_Iterator.hasNext()) {
				
				PurchaseReqDtl poDtl = _Iterator.next();
				PurchaseErrMsgBean _ErrMsgBean=new PurchaseErrMsgBean();
				
				if((poDtl.getPrItemId() != null) || 
						(poDtl.getItemCode() != null && poDtl.getItemCode().trim().length()  >0) ||
						(poDtl.getPrRequestQty() != null) ){
				   
				    String errMsg = XTValidation.lookupCheck(poDtl.getItemCode(), poDtl.getPrItemId(), Boolean.TRUE);
					if(null != errMsg) {
						_ErrMsgBean.setErrMsgitemCode(Helper.getDynamicMessage(errMsg, null)); 
						anyError = Boolean.TRUE;
					}
					
					errMsg = XTValidation.mandatoryCheckOnly(poDtl.getPrItemUom()); 
					if(null != errMsg) {
						_ErrMsgBean.setErrMsgItemUom(Helper.getDynamicMessage(errMsg, null)); 
						anyError = Boolean.TRUE;
					}
					
					errMsg =XTValidation.numericCheck(String.valueOf(poDtl.getPrRequestQty()), true, 10, decimalPart, "Unsigned.Real",true);
					if(null != errMsg) {
						_ErrMsgBean.setErrMsgQty(Helper.getDynamicMessage(errMsg, new String[] {"10"})); 
						anyError = Boolean.TRUE;
					}
					
					errMsg = XTValidation.mandatoryCheckOnly(poDtl.getPrItemRequestBy()); 
					if(null != errMsg) {
						_ErrMsgBean.setErrMsgrequestByName(Helper.getDynamicMessage(errMsg, null)); 
						anyError = Boolean.TRUE;
					}
					
					errMsg = XTValidation.dateCheck(poDtl.getPrRequiredDateStr(), true); 
					if(null != errMsg) {
						_ErrMsgBean.setErrMsgrequestDate(Helper.getDynamicMessage(errMsg, null)); 
						anyError = Boolean.TRUE;
					}
			   
					poDtl.setPurchaseErrMsgBean(_ErrMsgBean);
				}
			
				 j++;
				}
			
				if(!anyError){
					//anyError=XTPurchaseRequestValidation.itemDupCheck(_pRequestHdr.getPurchaseReqDtlList());
				}
				return anyError;
		  }
	
	
	public static boolean validateHdr(PurchaseReqHdr _pRequestHdr, BindException errors,int decimalPart) throws Exception {
		  
		  Boolean anyError = Boolean.FALSE;
		  
		  
		  	String  errMsg = XTValidation.dateCheck(_pRequestHdr.getPrDateStr(),true);
			if(null != errMsg) {
				errors.rejectValue("prDateStr",errMsg ,new Object[] {new Integer(10)},"");
				anyError = Boolean.TRUE;
			}
			
			
			errMsg = XTValidation.mandatoryCheckOnly(_pRequestHdr.getBranchId());
			if(null != errMsg) {
				errors.rejectValue("branchId",errMsg ,new Object[] {new Integer(10)},"");
				anyError = Boolean.TRUE;
			}
			
			errMsg = XTValidation.mandatoryCheckOnly(_pRequestHdr.getPrDeptId());
			if(null != errMsg) {
				errors.rejectValue("prDeptId",errMsg ,new Object[] {new Integer(10)},"");
				anyError = Boolean.TRUE;
			}
			
		    return anyError;
	  }
}
