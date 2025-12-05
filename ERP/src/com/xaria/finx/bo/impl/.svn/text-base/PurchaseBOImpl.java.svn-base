package com.xaria.finx.bo.impl;

import java.sql.Timestamp;
import java.util.HashSet;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import com.xaria.finx.bo.PurchaseBO;
import com.xaria.finx.dao.GenericDao;
import com.xaria.lionerp.model.PurchaseOrderDtl;
import com.xaria.lionerp.model.PurchaseOrderHdr;
import com.xaria.lionerp.model.PurchasePaymentDetail;
import com.xaria.lionerp.model.PurchasePaymentHdr;

/**
 * 
 * @author Prabhu
 *
 */

public class PurchaseBOImpl extends BaseBO implements PurchaseBO {

	protected GenericDao<Object, Long> genericPurchaseDAO;

	public PurchaseBOImpl(GenericDao<Object, Long> genericPurchaseDAO) {
		this.genericPurchaseDAO=genericPurchaseDAO;
	}

	public Boolean savePurcahseOrder(HttpServletRequest request,
			PurchaseOrderHdr _PurchaseOrderHdr) throws Exception {
		
		String poNumber = null;
		if(_PurchaseOrderHdr.getPoId() == null) {
			poNumber = genericPurchaseDAO.updateRefCode("PO", _PurchaseOrderHdr.getCompanyId(), _PurchaseOrderHdr.getBranchId(), _PurchaseOrderHdr.getFinYearId());
			_PurchaseOrderHdr.setPoNo(poNumber);
		} else {
			poNumber = _PurchaseOrderHdr.getPoNo();
		}
		if(null == poNumber || poNumber.isEmpty()){
			return false;
		}
		
		Set<Long> prhdrIds = new HashSet<Long>();
		if(_PurchaseOrderHdr.getPoId() == null) {
			if(_PurchaseOrderHdr.getPoType().equals('P')) {
				for (PurchaseOrderDtl poDtl : _PurchaseOrderHdr.getPurchaseOrderDtlList()) {
					if(poDtl.getPrDtlId() != null && poDtl.getPoReqQty() > 0) {
						Double qty = poDtl.getPoReqQty();
						if(poDtl.getPoOrderQty() < poDtl.getPoReqQty()) {
							qty = poDtl.getPoOrderQty();
						}
						prhdrIds.add(poDtl.getPrHdrId());
						String prDtlUpdateQry = "Update PurchaseReqDtl set prOrderQty=prOrderQty+? where prDtlId= ?";
						genericPurchaseDAO.updateRecordByQry(prDtlUpdateQry, new Object[] {qty,poDtl.getPrDtlId()});
					}
				}
			}
			
			for (Long prHdrId : prhdrIds) {
				String prHdrUpdateQry = "Update PurchaseReqHdr set poStatus=? where prId= ?";
				genericPurchaseDAO.updateRecordByQry(prHdrUpdateQry, new Object[] {'Y',prHdrId});
			}
			
		} else {
			PurchaseOrderHdr poHdr = (PurchaseOrderHdr)genericPurchaseDAO.get(PurchaseOrderHdr.class, _PurchaseOrderHdr.getPoId());
			genericPurchaseDAO.evict(poHdr);
			
			//Update deleted records ordered quantity
			for (PurchaseOrderDtl poDtl : poHdr.getPurchaseOrderDtlList()) {
				if(poDtl.getPrDtlId() != null && poDtl.getPoReqQty() > 0) {
					Double qty = poDtl.getPoReqQty();
					if(poDtl.getPoOrderQty() < poDtl.getPoReqQty()) {
						qty = poDtl.getPoOrderQty();
					}
					
					String prDtlUpdateQry = "Update PurchaseReqDtl set prOrderQty=prOrderQty-? where prDtlId= ?";
					genericPurchaseDAO.updateRecordByQry(prDtlUpdateQry, new Object[] {qty,poDtl.getPrDtlId()});
				}
			}
			
			//Query - deleteQuery for PurchaseInvoiceDtl
			String deleteQuery="delete PurchaseOrderDtl where poHdrId = ?";
			genericPurchaseDAO.updateRecordByQry(deleteQuery,new Object[] {_PurchaseOrderHdr.getPoId()});
			
			String deletePoTaxQuery="delete PurchaseOrderTax where poHdrId = ?";
			genericPurchaseDAO.updateRecordByQry(deletePoTaxQuery,new Object[] {_PurchaseOrderHdr.getPoId()});
			
			//Update new records ordered quantity
			for (PurchaseOrderDtl poDtl : _PurchaseOrderHdr.getPurchaseOrderDtlList()) {
				if(poDtl.getPrDtlId() != null && poDtl.getPoReqQty() > 0) {
					Double qty = poDtl.getPoReqQty();
					if(poDtl.getPoOrderQty() < poDtl.getPoReqQty()) {
						qty = poDtl.getPoOrderQty();
					}
					String prDtlUpdateQry = "Update PurchaseReqDtl set prOrderQty=prOrderQty+? where prDtlId= ?";
					genericPurchaseDAO.updateRecordByQry(prDtlUpdateQry, new Object[] {qty,poDtl.getPrDtlId()});
				}
			}
		}
		
		genericPurchaseDAO.save(_PurchaseOrderHdr);		
		return true;
	}

	public Boolean updatePoStatus(HttpServletRequest request,
			PurchaseOrderHdr _PurchaseOrderHdr,Long userID,Integer statusType) throws Exception {
		
		if(_PurchaseOrderHdr.getPoType().equals("N")){
			if(statusType==1){
				genericPurchaseDAO.updateRecordByQry("UPDATE PurchaseOrderHdr set poStatus=?," +
						" recordModifier.approvedBy=?, recordModifier.approvedTime=? WHERE poId = ? ",
						new Object[] {0,userID,new Timestamp(System.currentTimeMillis()),_PurchaseOrderHdr.getPoId()});
				
				genericPurchaseDAO.updateRecordByQry("UPDATE from PurchaseOrderDtl set poCurrentStatus=?,poStatus=? where poHdrId = ? ",
						new Object[] {'A','A',_PurchaseOrderHdr.getPoId()});
			}else{
				
				genericPurchaseDAO.updateRecordByQry("UPDATE PurchaseOrderHdr set poStatus=?," +
						" recordModifier.approvedBy=?, recordModifier.approvedTime=? WHERE poId = ? ",
						new Object[] {2,userID,new Timestamp(System.currentTimeMillis()),_PurchaseOrderHdr.getPoId()});
				
				genericPurchaseDAO.updateRecordByQry("UPDATE from PurchaseOrderDtl set poCurrentStatus=?,poStatus=? where poHdrId = ? ",
						new Object[] {'D','D',_PurchaseOrderHdr.getPoId()});
			}
		}else{
			Set<Long> prhdrIds = new HashSet<Long>();
			for (PurchaseOrderDtl poDtl : _PurchaseOrderHdr.getPurchaseOrderDtlList()) {
				if(poDtl.getPrDtlId() != null && poDtl.getPoReqQty() > 0) {
					Double qty = poDtl.getPoReqQty();
					if(poDtl.getPoOrderQty() < poDtl.getPoReqQty()) {
						qty = poDtl.getPoOrderQty();
					}
					prhdrIds.add(poDtl.getPrHdrId());
					if(statusType==0){
						String prDtlUpdateQry = "Update PurchaseReqDtl set prOrderQty=prOrderQty-? where prDtlId= ?";
						genericPurchaseDAO.updateRecordByQry(prDtlUpdateQry, new Object[] {qty,poDtl.getPrDtlId()});
					}
				}
			}
			if(statusType==1){
				
				genericPurchaseDAO.updateRecordByQry("UPDATE PurchaseOrderHdr set poStatus=?," +
						" recordModifier.approvedBy=?, recordModifier.approvedTime=? WHERE poId = ? ",
						new Object[] {0,userID,new Timestamp(System.currentTimeMillis()),_PurchaseOrderHdr.getPoId()});
				
				genericPurchaseDAO.updateRecordByQry("UPDATE from PurchaseOrderDtl set poCurrentStatus=?,poStatus=? where poHdrId = ? ",
						new Object[] {'A','A',_PurchaseOrderHdr.getPoId()});
				
			}else{
				
				for (Long prHdrId : prhdrIds) {
					String prHdrUpdateQry = "Update PurchaseReqHdr set poStatus=? where prId= ?";
					genericPurchaseDAO.updateRecordByQry(prHdrUpdateQry, new Object[] {'N',prHdrId});
				}
				
				genericPurchaseDAO.updateRecordByQry("UPDATE PurchaseOrderHdr set poStatus=?," +
						" recordModifier.approvedBy=?, recordModifier.approvedTime=? WHERE poId = ? ",
						new Object[] {2,userID,new Timestamp(System.currentTimeMillis()),_PurchaseOrderHdr.getPoId()});
				
				genericPurchaseDAO.updateRecordByQry("UPDATE from PurchaseOrderDtl set poCurrentStatus=?,poStatus=? where poHdrId = ? ",
						new Object[] {'D','D',_PurchaseOrderHdr.getPoId()});
			}
		}
		
		return Boolean.TRUE;
	}

	public Boolean savePurPay(HttpServletRequest request,
			PurchasePaymentHdr _paymentHdr) throws Exception {

		String purPayNumber = null;
		if (_paymentHdr.getPurchasePaymentId() == null) {
			purPayNumber = genericPurchaseDAO.updateRefCode("PP",
					_paymentHdr.getCompanyId(), _paymentHdr.getBranchId(),
					_paymentHdr.getFinancialYearId());
			_paymentHdr.setPurchasePaymentRefNo(purPayNumber);
		} else {
			purPayNumber = _paymentHdr.getPurchasePaymentRefNo();
		}

		if (null == purPayNumber || purPayNumber.isEmpty()) {
			return false;
		}
		String updatePaidDtlQry = "";
		if (_paymentHdr.getPurchasePaymentId() == null) {

			for (PurchasePaymentDetail _invHdr : _paymentHdr.getPurPayDtlList()) {
				updatePaidDtlQry = "update PurchaseInvoiceHdr set paidAmt = paidAmt+?,paymentStatus = 'W' where purInvId=?";
				genericPurchaseDAO.updateRecordByQry(updatePaidDtlQry,new Object[] { _invHdr.getPayAmount(),
								_invHdr.getInvoiceId() });
			}

		} else {
			double paidAmt = 0d;
			for (PurchasePaymentDetail _invHdr : _paymentHdr.getPurPayDtlList()) {
				updatePaidDtlQry = "update PurchaseInvoiceHdr set paidAmt = ?,paymentStatus = 'W' where purInvId=?";
				paidAmt = _invHdr.getPaidAmount() + _invHdr.getPayAmount();
				genericPurchaseDAO.updateRecordByQry(updatePaidDtlQry,
						new Object[] { paidAmt, _invHdr.getInvoiceId() });
			}
			String deletePayDtlQry = "delete PurchasePaymentDetail where purchasePaymentHdrId=?";
			genericPurchaseDAO.updateRecordByQry(deletePayDtlQry,
					new Object[] { _paymentHdr.getPurchasePaymentId() });
		}
		
		genericPurchaseDAO.save(_paymentHdr);
		return Boolean.TRUE;
		
	}

	public Boolean updatePurchasePayStatus(HttpServletRequest request,
			PurchasePaymentHdr _PurchasePayHdr, Long userID, Integer statusType)throws Exception {
		
		if (statusType == 1) {
			genericPurchaseDAO.updateRecordByQry(
				"UPDATE PurchasePaymentHdr set status=?, recordModifier.approvedBy=?, recordModifier.approvedTime=? " +
				"WHERE purchasePaymentId = ? ",new Object[] { 1, userID,new Timestamp(System.currentTimeMillis()),_PurchasePayHdr.getPurchasePaymentId() });
			for (PurchasePaymentDetail _invHdr : _PurchasePayHdr.getPurPayDtlList()) {
				if (_invHdr.getBalanceAmount() - _invHdr.getPayAmount() == 0) {
					String updatePayStatusDtlQry = "update PurchaseInvoiceHdr set paymentStatus='P' where purInvId=?";
					genericPurchaseDAO.updateRecordByQry(updatePayStatusDtlQry,
							new Object[] { _invHdr.getInvoiceId() });
				} else {
					String updatePayStatusDtlQry = "update PurchaseInvoiceHdr set paymentStatus='U' where purInvId=?";
					genericPurchaseDAO.updateRecordByQry(updatePayStatusDtlQry,
							new Object[] { _invHdr.getInvoiceId() });
				}

			}

		} else {

			for (PurchasePaymentDetail _invHdr : _PurchasePayHdr.getPurPayDtlList()) {
				String updateDeletePaidDtlQry = "update PurchaseInvoiceHdr set paidAmt = paidAmt-?,paymentStatus='U' where purInvId=?";
				genericPurchaseDAO.updateRecordByQry(updateDeletePaidDtlQry,new Object[] { _invHdr.getPayAmount(),_invHdr.getInvoiceId() });
			}

			genericPurchaseDAO.updateRecordByQry("UPDATE PurchasePaymentHdr set status=?,recordModifier.approvedBy=?," +
					" recordModifier.approvedTime=? WHERE purchasePaymentId = ? ",new Object[] 
					{ 2, userID,new Timestamp(System.currentTimeMillis()),_PurchasePayHdr.getPurchasePaymentId() });
		}
		return Boolean.TRUE;
	}
	
}