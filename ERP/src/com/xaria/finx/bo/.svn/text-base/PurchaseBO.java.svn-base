package com.xaria.finx.bo;

import javax.servlet.http.HttpServletRequest;

import com.xaria.lionerp.model.PurchaseOrderHdr;
import com.xaria.lionerp.model.PurchasePaymentHdr;



/**
 * 
 * @author Prabhu
 *
 */

public interface PurchaseBO {

	public Boolean savePurcahseOrder(HttpServletRequest request,
			PurchaseOrderHdr _PurchaseOrderHdr) throws Exception;
	
	public Boolean updatePoStatus(HttpServletRequest request,
			PurchaseOrderHdr _PurchaseOrderHdr,Long userID,Integer statusType) throws Exception;
	
	public Boolean savePurPay(HttpServletRequest request,
			PurchasePaymentHdr _paymentHdr) throws Exception;
	public Boolean updatePurchasePayStatus(HttpServletRequest request,
			PurchasePaymentHdr _PurchasePayHdr,Long userID,Integer statusType) throws Exception;
}
