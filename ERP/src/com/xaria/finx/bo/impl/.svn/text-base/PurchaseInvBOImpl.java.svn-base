package com.xaria.finx.bo.impl;

import java.sql.Timestamp;

import javax.servlet.http.HttpServletRequest;

import com.xaria.finx.bo.PurchaseInvBO;
import com.xaria.finx.dao.GenericDao;
import com.xaria.lionerp.model.PurchaseInvoiceHdr;

/**
 * 
 * @author Prabhu
 *
 */

public class PurchaseInvBOImpl extends BaseBO implements PurchaseInvBO {

	protected GenericDao<Object, Long> genericPurchaseDAO;

	public PurchaseInvBOImpl(GenericDao<Object, Long> genericPurchaseDAO) {
		this.genericPurchaseDAO=genericPurchaseDAO;
	}

	public Boolean savePurchaseInv(HttpServletRequest request,
			PurchaseInvoiceHdr _PurchaseInvHdr) throws Exception {
		
		String piNumber = null;
		if(_PurchaseInvHdr.getPurInvId() == null) {
			piNumber = genericPurchaseDAO.updateRefCode("PI", _PurchaseInvHdr.getCompanyId(), _PurchaseInvHdr.getBranchId(), _PurchaseInvHdr.getFinYearId());
			_PurchaseInvHdr.setPurInvNo(piNumber);
		} else {
			piNumber = _PurchaseInvHdr.getPurInvNo();
		}
		if(null == piNumber || piNumber.isEmpty()){
			return false;
		}
		
	
		if(_PurchaseInvHdr.getPurInvId() == null) {
			String updateGrnStatus = "update GrnHdr set grnStatus=0 where grnId=?";
			genericPurchaseDAO.updateRecordByQry(updateGrnStatus,  new Object[]{_PurchaseInvHdr.getGrnId()});	
		} 
		
		if(_PurchaseInvHdr.getPurInvId() != null){
			String deleteDeductQry = "delete PurchaseInvoiceDetuctDtl  where purchaseInvHdrId=?";
			genericPurchaseDAO.updateRecordByQry(deleteDeductQry,  new Object[]{_PurchaseInvHdr.getPurInvId()});
		}
		
		genericPurchaseDAO.save(_PurchaseInvHdr);
		
		/*if(!_PurchaseInvHdr.getPaymentMode().equals('E')){
			
			PurchasePaymentHdr _payHdr = new PurchasePaymentHdr();
			
			Map<String, Object> hqlParamMap = new HashMap<String, Object>();
			String getPrePaymentDtlQry = " from PurchasePaymentDetail where invoiceId =:invoiceIdParam";
			hqlParamMap.put("invoiceIdParam",_PurchaseInvHdr.getPurInvId());
			List getPrePaymentDtlList =genericPurchaseDAO.getRecordsHQLRaw(getPrePaymentDtlQry, hqlParamMap);
			PurchasePaymentDetail _payDtl =new PurchasePaymentDetail();
			long payHdrId = 0l;
			String payHdrNo = null;
			for (Object object : getPrePaymentDtlList) {
				_payDtl = (PurchasePaymentDetail) object;
				payHdrId = _payDtl.getPurchasePaymentHdrId();
			}
			
			if(payHdrId !=0){
				_payHdr = (PurchasePaymentHdr) genericPurchaseDAO.get(PurchasePaymentHdr.class, payHdrId);
				payHdrNo = _payHdr.getPurchasePaymentRefNo();
			}else{
				_payHdr.setPurchasePaymentRefNo("2");
			}
			
			_payHdr.setPurchasePaymentDate(_PurchaseInvHdr.getPurInvDate());
			_payHdr.setPurSupplierId(_PurchaseInvHdr.getSupplierId());
			_payHdr.setRemarks("Cash On Delivery");
			_payHdr.setTotalAmount(_PurchaseInvHdr.getInvoiceAmount());
			_payHdr.setPurAmount(_PurchaseInvHdr.getInvoiceAmount());
			_payHdr.setPaymentMode(_PurchaseInvHdr.getPaymentMode());
			_payHdr.setTrackingStatus('P');
			_payHdr.setFinancialYearId(_PurchaseInvHdr.getFinYearId());
			_payHdr.setBranchId(_PurchaseInvHdr.getBranchId());
			_payHdr.setCompanyId(_PurchaseInvHdr.getCompanyId());
			_payHdr.setRecordModifier(_PurchaseInvHdr.getRecordModifier());
			genericPurchaseDAO.save(_payHdr);
			
			//_payDtl =new PurchasePaymentDetail();
			_payDtl.setPurchasePaymentHdrId(_payHdr.getPurchasePaymentId());
			_payDtl.setInvoiceId(_PurchaseInvHdr.getPurInvId());
			_payDtl.setInvoiceDate(_PurchaseInvHdr.getPurInvDate());
			_payDtl.setInvoiceAmount(_PurchaseInvHdr.getInvoiceAmount());
			_payDtl.setDueDate(_PurchaseInvHdr.getPurInvDate());
			_payDtl.setPaidAmount(_PurchaseInvHdr.getInvoiceAmount());
			_payDtl.setBalanceAmount(0d);
			_payDtl.setInvoiceDiscountAmount(0d);
			_payDtl.setPayAmount(0d);
			_payDtl.setpInvHdrObj(_PurchaseInvHdr);
			_payDtl.setpPmtHdrObj(_payHdr);
			genericPurchaseDAO.save(_payDtl);
		}else{
			PurchasePaymentHdr _payHdr = new PurchasePaymentHdr();
			
			Map<String, Object> hqlParamMap = new HashMap<String, Object>();
			String getPrePaymentDtlQry = " from PurchasePaymentDetail where invoiceId =:invoiceIdParam";
			hqlParamMap.put("invoiceIdParam",_PurchaseInvHdr.getPurInvId());
			List getPrePaymentDtlList =genericPurchaseDAO.getRecordsHQLRaw(getPrePaymentDtlQry, hqlParamMap);
			PurchasePaymentDetail _payDtl =new PurchasePaymentDetail();
			long payHdrId = 0l;
			for (Object object : getPrePaymentDtlList) {
				_payDtl = (PurchasePaymentDetail) object;
				payHdrId = _payDtl.getPurchasePaymentHdrId();
				genericPurchaseDAO.remove(PurchasePaymentDetail.class,_payDtl.getPurchasePaymentDetailId());
			}
			
			if(payHdrId !=0){
				 genericPurchaseDAO.remove(PurchasePaymentHdr.class, payHdrId);
			}
		}*/
		
		return true;
	}
	
	public Boolean updatePurchaseInvStatus(HttpServletRequest request,
			PurchaseInvoiceHdr _PurchaseInvHdr,Long userID,Integer statusType) throws Exception{
		
		if(statusType==1){
			genericPurchaseDAO.updateRecordByQry("UPDATE PurchaseInvoiceHdr set status=?," +
					" recordModifier.approvedBy=?, recordModifier.approvedTime=? WHERE purInvId = ? ",
					new Object[] {1,userID,new Timestamp(System.currentTimeMillis()),_PurchaseInvHdr.getPurInvId()});
			
		}else{
			
			genericPurchaseDAO.updateRecordByQry("UPDATE PurchaseInvoiceHdr set status=?," +
					" recordModifier.approvedBy=?, recordModifier.approvedTime=? WHERE purInvId = ? ",
					new Object[] {2,userID,new Timestamp(System.currentTimeMillis()),_PurchaseInvHdr.getPurInvId()});
			
			genericPurchaseDAO.updateRecordByQry("UPDATE from GrnHdr set grnStatus=1 where grnId = ? ",
					new Object[] {_PurchaseInvHdr.getGrnId()});
		}
		return Boolean.TRUE;
	}
}