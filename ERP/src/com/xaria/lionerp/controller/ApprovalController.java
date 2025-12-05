package com.xaria.lionerp.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.PurchaseBO;
import com.xaria.finx.bo.PurchaseInvBO;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Approval;
import com.xaria.lionerp.model.Info;
import com.xaria.lionerp.model.PurchaseInvoiceDetuctDtl;
import com.xaria.lionerp.model.PurchaseInvoiceDtl;
import com.xaria.lionerp.model.PurchaseInvoiceHdr;
import com.xaria.lionerp.model.PurchaseOrderDtl;
import com.xaria.lionerp.model.PurchaseOrderHdr;
import com.xaria.lionerp.model.PurchaseOrderTax;
import com.xaria.lionerp.model.PurchasePaymentDetail;
import com.xaria.lionerp.model.PurchasePaymentHdr;
import com.xaria.lionerp.model.PurchaseReqHdr;
import com.xaria.lionerp.model.TaxMaster;
/**
 * 
 * @author Ranjith
 *
 */

public class ApprovalController extends BaseController {
	
	protected static Logger _log = Logger.getLogger(ApprovalController.class);
	protected GenericManager<PurchaseOrderHdr, Long> poHdrManager;
	protected GenericManager<PurchaseInvoiceHdr, Long> puInvHdrManager;
	protected GenericManager<PurchaseReqHdr, Long> purchaseRequestManager;
	protected GenericManager<PurchasePaymentHdr, Long> ppHdrManager;
	protected static PurchaseBO purchaseManager;
	protected MasterBO masterManager;
	protected static PurchaseInvBO purchaseInvManager;
	/**
	 * Load Method
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();
			Approval _Approval = new Approval();
			_Map.put("isLoadMethod", 'Y');
			_Approval.setBranchId(fetchHomeBranchID(request));
			getDefaultValues(_Map, Boolean.TRUE, request);
			BindException _BindException = new BindException(_Approval,getCommandName(_Approval));
			_ModelAndView = getModelViewObject("Approval.jsp", _Map, request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}
	/**
	 * 
	 * @param request
	 * @param response
	 * @param _Approval
	 * @return
	 * @throws Exception
	 */
	public ModelAndView loadApproval(HttpServletRequest request,
			HttpServletResponse response, Approval _Approval) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		Connection _Connection = null;
		try {
			clearAllError();

			if (_Approval.getBusType().equals('P')) {
				_Approval.setBusTypeLabel("PO");
			}else if (_Approval.getBusType().equals('I')) {
				_Approval.setBusTypeLabel("INVOICE");
			}else if (_Approval.getBusType().equals('M')) { //M for Purchase Payment
				_Approval.setBusTypeLabel("PAYMENT");
			}

			_Connection = Helper.getReportConnection();
			getAccountDtls(_Map, _Connection, _Approval);

			Helper.closeConnection(_Connection);
			getDefaultValues(_Map, Boolean.FALSE, request);
			BindException _BindException = new BindException(_Approval,getCommandName(_Approval));
			_ModelAndView = getModelViewObject("Approval.jsp", _Map, request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			if (null != _Connection && !_Connection.isClosed()) {
				Helper.closeConnection(_Connection);
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}
	
	/**
	 * 
	 * @param _Map
	 * @param _Connection
	 * @param _Approval
	 * @throws Exception
	 */
	public void getAccountDtls(Map<String, Object> _Map,
			Connection _Connection, Approval _Approval) throws Exception {
		PreparedStatement approvalStat = null;
		ResultSet authResultSet = null;
		StringBuilder approvalQuery = new StringBuilder();
		List<Approval> ApprovalList = new ArrayList<Approval>();
		Approval _ApprovalNew = null;

		if (_Approval.getBusinessType().equals('P')) {

			approvalQuery.append("SELECT po_id, po_no,supplier_name FROM purchase_order_hdr po," +
					"supplier_master sm where po_status=1 and sm.supplier_id = po.supplier_id");

			approvalStat = _Connection.prepareStatement(approvalQuery.toString());

			authResultSet = approvalStat.executeQuery();
			while (authResultSet.next()) {
				_ApprovalNew = new Approval();
				_ApprovalNew.setDepositId(authResultSet.getLong(1));
				_ApprovalNew.setRegNo(authResultSet.getString(2));
				_ApprovalNew.setDepName(authResultSet.getString(3));
				ApprovalList.add(_ApprovalNew);
			}
		} else if (_Approval.getBusinessType().equals('I')) {

			approvalQuery.append("SELECT purchase_invoice_id, purchase_invoice_no,pi_ref_no FROM purchase_invoice_hdr where status=0");

			approvalStat = _Connection.prepareStatement(approvalQuery.toString());

			authResultSet = approvalStat.executeQuery();
			while (authResultSet.next()) {
				_ApprovalNew = new Approval();
				_ApprovalNew.setDepositId(authResultSet.getLong(1));
				_ApprovalNew.setRegNo(authResultSet.getString(2));
				_ApprovalNew.setDepName(authResultSet.getString(3));
				ApprovalList.add(_ApprovalNew);
			}
		} else if (_Approval.getBusinessType().equals('M')) {

			approvalQuery.append("SELECT purch_payment_id, purch_payment_ref_code,supplier_name " +
					"FROM purch_payment_hdr pp,supplier_master sm  where pp.status=0 and sm.supplier_id = pp.supplier_id");

			approvalStat = _Connection.prepareStatement(approvalQuery.toString());

			authResultSet = approvalStat.executeQuery();
			while (authResultSet.next()) {
				_ApprovalNew = new Approval();
				_ApprovalNew.setDepositId(authResultSet.getLong(1));
				_ApprovalNew.setRegNo(authResultSet.getString(2));
				_ApprovalNew.setDepName(authResultSet.getString(3));
				ApprovalList.add(_ApprovalNew);
			}

		}
		approvalStat.close();
		authResultSet.close();
		_Map.put("ApprovalAcctList", ApprovalList);
		_Map.put("ApprovalAcctListSize", ApprovalList.size());
	}
	 
	 /**
	  * 
	  * @param request
	  * @param response
	  * @param _PurchaseOrderHdr
	  * @return
	  * @throws Exception
	  */
	public ModelAndView accountDetails(HttpServletRequest request,
			HttpServletResponse response, PurchaseOrderHdr _PurchaseOrderHdr)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		String jsp = "";
		UserMaster _User = new UserMaster();
		try {
			clearAllError();

			String depId = request.getParameter("depositId");
			String businessType = request.getParameter("businessType");

			if (businessType.equals("P")) {

				PurchaseOrderHdr _poHdr = poHdrManager.get(
						PurchaseOrderHdr.class, Long.valueOf(depId));

				List<PurchaseOrderDtl> poDtlList = new ArrayList<PurchaseOrderDtl>();

				Info _poInfo = new Info();
				SimpleDateFormat _SimpleDateFormat = new SimpleDateFormat(DateFormat.DB_TIME_STAMP_REP);
				if(null != _poHdr.getRecordModifier().getCreatedBy()) {
					
					_User = masterManager.getUserMaster(_poHdr.getRecordModifier().getCreatedBy());
					_poInfo.setCreatedBy(_User.getUserName());
				}
				
				_poInfo.setCreatedTime(_SimpleDateFormat.format(_poHdr.getRecordModifier().getCreatedTime()));
				
				if(null != _poHdr.getRecordModifier().getModifiedBy()) {
					
					_User = masterManager.getUserMaster(_poHdr.getRecordModifier().getModifiedBy());
					_poInfo.setModifyBy(_User.getUserName());
				}
				if(_poHdr.getRecordModifier().getModifiedTime() != null){
					_poInfo.setModifyTime(_SimpleDateFormat.format(_poHdr.getRecordModifier().getModifiedTime()));
				}
				
				_poInfo.setDepositId(_poHdr.getPoId());
				_poInfo.setPoId(_poHdr.getPoId());
				_poInfo.setPoNo(_poHdr.getPoNo());
				_poInfo.setPoDateStr(Helper.getStringFromDate(
						DateFormat.DB_DATE_FORMAT, _poHdr.getPoDate()));
				_poInfo.setSupplierName(_poHdr.getSuppObj().getSupplierName());
				_poInfo.setBillingTo(_poHdr.getBillingObj().getBranchName());
				_poInfo.setShippingTo(_poHdr.getShipObj().getStockAreaName());
				_poInfo.setSupplierRef(_poHdr.getSupplierRef());
				_poInfo.setOtherRef(_poHdr.getOtherRef());
				_poInfo.setDispatchMode(_poHdr.getDispatchMode());
				_poInfo.setPoDistination(_poHdr.getPoDistination());
				_poInfo.setDeliveryTerms(_poHdr.getDeliveryTerms());
				_poInfo.setPaymentTerms(_poHdr.getPaymentTerms());
				_poInfo.setPoTypeName(_poHdr.getPoType().toString());
				_poInfo.setPoType(Helper.getKeyDesc("po_type", _poHdr.getPoType().toString()));
				_poInfo.setNoItems(_poHdr.getNoItems());
				_poInfo.setTotalQty(_poHdr.getTotalQty());
				_poInfo.setTotalAmount(_poHdr.getTotalAmount());
				_poInfo.setTotCst(_poHdr.getTotCst());
				_poInfo.setTotExceisDuty(_poHdr.getTotExceisDuty());
				_poInfo.setTotVat(_poHdr.getTotVat());
				_poInfo.setTotVat2(_poHdr.getTotVat2());
				_poInfo.setTotBasic(_poHdr.getTotBasic());
				_poInfo.setTotFreightAmt(_poHdr.getTotFreightAmt());
				_poInfo.setTotFreightCalc(_poHdr.getTotFreightCalc());
				_poInfo.setRoundOf(_poHdr.getRoundOf());
				_poInfo.setSubTotal(_poHdr.getSubTotal());
				_poInfo.setTotDiscAmt(_poHdr.getTotDiscAmt());
				//_Connection = Helper.getReportConnection();
				PurchaseReqHdr _prh = new PurchaseReqHdr();
				for (PurchaseOrderDtl _poDtl : _poHdr.getPurchaseOrderDtlList()) {
					if (_poDtl.getPrDtlId() != null) {
						_prh = new PurchaseReqHdr();
						_prh = purchaseRequestManager.get(PurchaseReqHdr.class,_poDtl.getPrHdrId() );
						_poDtl.setPrNo(_prh.getPrNo());
						
					}
					
					_poDtl.setDueDtStr(Helper.getStringFromDate(
							DateFormat.DB_DATE_FORMAT, _poDtl.getDueDt()));
					
					poDtlList.add(_poDtl);
				}
				
				List<TaxMaster> taxMasterList = masterManager.getTaxMasterList();

				Map<Long, Double> taxAmountMap = new HashMap<Long, Double>();
				SortedSet<PurchaseOrderTax> poTaxDtlList = new TreeSet<PurchaseOrderTax>();
				PurchaseOrderTax _poTaxDtl = new PurchaseOrderTax();
				for (PurchaseOrderTax _potax :_poHdr.getPoTaxDtlList() ) {
					taxAmountMap.put(_potax.getTaxId(), _potax.getTaxAmount());
				}

				for (TaxMaster taxMaster : taxMasterList) {
					_poTaxDtl = new PurchaseOrderTax();
					_poTaxDtl.setTaxId(taxMaster.getTaxId());
					_poTaxDtl.setTaxName(taxMaster.getTaxName());
					if (null != taxAmountMap.get(taxMaster.getTaxId())) {
						_poTaxDtl.setTaxAmount(taxAmountMap.get(taxMaster.getTaxId()));
					} else {
						_poTaxDtl.setTaxAmount(0d);
					}

					poTaxDtlList.add(_poTaxDtl);

				}
				
				_Map.put("poTaxDtlList",poTaxDtlList);
				_Map.put("poTaxDtlListSize",poTaxDtlList.size());
				
				_Map.put("purchaseDtlList", poDtlList);
				_Map.put("purchaseDtlListSize", poDtlList.size());

				jsp = "PoApproval.jsp";

				getDefaultValues(_Map, Boolean.FALSE, request);
				BindException _BindException = new BindException(_poInfo,
						getCommandName(_poInfo));
				_ModelAndView = getModelViewObjectPopup1(jsp, _Map, request,
						response);
				_ModelAndView.addAllObjects(_BindException.getModel());

			}else if (businessType.equals("I")) {
				PurchaseInvoiceHdr _InvoiceHdr = puInvHdrManager.get(
						PurchaseInvoiceHdr.class, Long.valueOf(depId));

				List<PurchaseInvoiceDetuctDtl> puInDeDtlList = new ArrayList<PurchaseInvoiceDetuctDtl>();
				List<PurchaseInvoiceDtl> puInDtlList = new ArrayList<PurchaseInvoiceDtl>();

				Info _poInfo = new Info();
				SimpleDateFormat _SimpleDateFormat = new SimpleDateFormat(DateFormat.DB_TIME_STAMP_REP);
				if(null != _InvoiceHdr.getRecordModifier().getCreatedBy()) {
					
					_User = masterManager.getUserMaster(_InvoiceHdr.getRecordModifier().getCreatedBy());
					_poInfo.setCreatedBy(_User.getUserName());
				}
				
				_poInfo.setCreatedTime(_SimpleDateFormat.format(_InvoiceHdr.getRecordModifier().getCreatedTime()));
				
				if(null != _InvoiceHdr.getRecordModifier().getModifiedBy()) {
					
					_User = masterManager.getUserMaster(_InvoiceHdr.getRecordModifier().getModifiedBy());
					_poInfo.setModifyBy(_User.getUserName());
				}
				if(_InvoiceHdr.getRecordModifier().getModifiedTime() != null){
					_poInfo.setModifyTime(_SimpleDateFormat.format(_InvoiceHdr.getRecordModifier().getModifiedTime()));
				}
				_poInfo.setDepositId(_InvoiceHdr.getPurInvId());
				_poInfo.setPurInvId(_InvoiceHdr.getPurInvId());
				_poInfo.setPurInvNo(_InvoiceHdr.getPurInvNo());
				_poInfo.setPurInvDateStr(Helper.getStringFromDate(
						DateFormat.DB_DATE_FORMAT, _InvoiceHdr.getPurInvDate()));
				_poInfo.setSupplierName(_InvoiceHdr.getSuppObj().getSupplierName());
				_poInfo.setDeductApplicable(Helper.getKeyDesc("is_true", _InvoiceHdr.getDeductApplicable().toString()));
				_poInfo.setGrnNo(_InvoiceHdr.getGrnObj().getGrnNo());
				_poInfo.setNetAmount(Helper.getRoundedAmount(_InvoiceHdr.getNetAmount()));
				_poInfo.setTotVatAmount(Helper.getRoundedAmount(_InvoiceHdr.getTotVatAmount()));
				_poInfo.setTotVat2(Helper.getRoundedAmount(_InvoiceHdr.getTotVatAmount2()));
				_poInfo.setTotCst(Helper.getRoundedAmount(_InvoiceHdr.getTotCstAmount()));
				_poInfo.setTotExceisDuty(Helper.getRoundedAmount(_InvoiceHdr.getTotExdutyAmount()));
				_poInfo.setFinalAmount(Helper.getRoundedAmount(_InvoiceHdr.getNetAmount()+_InvoiceHdr.getTotExdutyAmount()+
						_InvoiceHdr.getTotCstAmount()+_InvoiceHdr.getTotVatAmount()));
				_poInfo.setTotDeductAmt(_InvoiceHdr.getTotDeductAmt());
				_poInfo.setRoundOff(_InvoiceHdr.getRoundOff());
				_poInfo.setSubTotal(_InvoiceHdr.getSubTotal());
				_poInfo.setTotalAmount(_InvoiceHdr.getInvoiceAmount());
				_poInfo.setTotQty(_InvoiceHdr.getTotalQty());
				_poInfo.setNoItems(_InvoiceHdr.getTotalItems());
				_poInfo.setDiscountPer(_InvoiceHdr.getDiscountPer());
				_poInfo.setDiscountAmt(_InvoiceHdr.getDiscountAmt());
				for (PurchaseInvoiceDetuctDtl _pidedDtl : _InvoiceHdr.getPIDeductDtlList()) {
					puInDeDtlList.add(_pidedDtl);
				}
				for (PurchaseInvoiceDtl _piDtl : _InvoiceHdr.getPurchaseInvoiceDtlList()) {
					puInDtlList.add(_piDtl);
				}

				_Map.put("purchaseInvDtList", puInDtlList);
				_Map.put("purchaseInvDtListSize", puInDtlList.size());
				_Map.put("purchaseInvDedtList", puInDeDtlList);
				_Map.put("purchaseInvDedtListSize", puInDeDtlList.size());

				jsp = "InvApproval.jsp";

				getDefaultValues(_Map, Boolean.FALSE, request);
				BindException _BindException = new BindException(_poInfo,
						getCommandName(_poInfo));
				_ModelAndView = getModelViewObjectPopup1(jsp, _Map, request,
						response);
				_ModelAndView.addAllObjects(_BindException.getModel());

			}else if (businessType.equals("M")) {

				PurchasePaymentHdr _ppHdr = ppHdrManager.get(
						PurchasePaymentHdr.class, Long.valueOf(depId));
	
				List<PurchasePaymentDetail> ppDtlList = new ArrayList<PurchasePaymentDetail>();
	
				Info _poInfo = new Info();
				SimpleDateFormat _SimpleDateFormat = new SimpleDateFormat(DateFormat.DB_TIME_STAMP_REP);
				if(null != _ppHdr.getRecordModifier().getCreatedBy()) {
					
					_User = masterManager.getUserMaster(_ppHdr.getRecordModifier().getCreatedBy());
					_poInfo.setCreatedBy(_User.getUserName());
				}
				
				_poInfo.setCreatedTime(_SimpleDateFormat.format(_ppHdr.getRecordModifier().getCreatedTime()));
				
				if(null != _ppHdr.getRecordModifier().getModifiedBy()) {
					
					_User = masterManager.getUserMaster(_ppHdr.getRecordModifier().getModifiedBy());
					_poInfo.setModifyBy(_User.getUserName());
				}
				if(_ppHdr.getRecordModifier().getModifiedTime() != null){
					_poInfo.setModifyTime(_SimpleDateFormat.format(_ppHdr.getRecordModifier().getModifiedTime()));
				}
				
				_poInfo.setDepositId(_ppHdr.getPurchasePaymentId());
				_poInfo.setPurchasePaymentId(_ppHdr.getPurchasePaymentId());
				_poInfo.setPurchasePaymentRefNo(_ppHdr.getPurchasePaymentRefNo());
				_poInfo.setPurchasePaymentDateString(Helper.getStringFromDate(
						DateFormat.DB_DATE_FORMAT, _ppHdr.getPurchasePaymentDate()));
				_poInfo.setChequeDateString(Helper.getStringFromDate(
						DateFormat.DB_DATE_FORMAT, _ppHdr.getChequeDate()));
				_poInfo.setSupplierName(_ppHdr.getSupplierObj().getSupplierName());
				_poInfo.setTotalPayAmount(_ppHdr.getTotalPayAmount());
				_poInfo.setTotalAmount(_ppHdr.getTotalAmount());
				
				for (PurchasePaymentDetail _ppDtl : _ppHdr.getPurchasePaymentDetailList()){
					ppDtlList.add(_ppDtl);
				}
				
				_Map.put("ppDtlList", ppDtlList);
				_Map.put("ppDtlListSize", ppDtlList.size());
	
				jsp = "PpApproval.jsp";
	
				getDefaultValues(_Map, Boolean.FALSE, request);
				BindException _BindException = new BindException(_poInfo,
						getCommandName(_poInfo));
				_ModelAndView = getModelViewObjectPopup1(jsp, _Map, request,
						response);
				_ModelAndView.addAllObjects(_BindException.getModel());
			}
		} catch (Exception e) {
			setSessionValue(request, "HIDDEN_OBJ", null);
			
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}
	 
	/**
	 * 
	 * @param _Map
	 * @param isLoadMethod
	 * @param request
	 * @throws Exception
	 */
	
	public ModelAndView approveAccount(HttpServletRequest request,
			HttpServletResponse response, Info _PoInfo)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		String succMsg = "";
		String refCode[] = new String[3];
		Boolean saveFlag = Boolean.TRUE;
		try {
			clearAllError();
			String businessType = request.getParameter("businessType");

			if (businessType.equals("P")){
				PurchaseOrderHdr _poHdr = new PurchaseOrderHdr();
				_poHdr = poHdrManager.get(PurchaseOrderHdr.class,_PoInfo.getDepositId());
				refCode[0] = _poHdr.getPoNo();
				Long deptId = _poHdr.getPoId();

				if (_poHdr.getPoStatus() == 1) {

					if (_PoInfo.getMethodType().equals("A")) {
						succMsg = "purchaseOdr.approved";
						saveFlag = purchaseManager.updatePoStatus(request, _poHdr,fetchUserID(request), 1);
						if (saveFlag) {
							_Map.put("successMsg", Helper.getDynamicMessage(
									succMsg, new String[] { refCode[0] }));
							_Map.put("authenticatedMsg", Helper.getDynamicMessage(
									succMsg, new String[] { refCode[0] }));
							_Map.put("finalMsg", "Authorized");
						}
						_PoInfo.setDepositId(deptId);
						_PoInfo.setIsApproved('Y');
					} else {
						succMsg = "purchaseOdr.delete";
						purchaseManager.updatePoStatus(request, _poHdr,fetchUserID(request), 0);
						_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
								new String[] { refCode[0] }));
						_Map.put("authenticatedMsg", Helper.getDynamicMessage(
								succMsg, new String[] { refCode[0] }));
						_Map.put("finalMsg", "Deleted");
						_PoInfo.setIsApproved('C');
						_PoInfo.setDepositId(deptId);
					}
				} else {
					_PoInfo = new Info();
					succMsg = Helper.getStaticMessage("Common.sessionValChange");
					addErrorMessage(succMsg);
					_Map.put("authenticatedMsg", succMsg);
					_PoInfo.setIsApproved('C');
				}
				getDefaultValues(_Map, Boolean.FALSE, request);
				BindException _BindException = new BindException(_PoInfo,
						getCommandName(_PoInfo));
				_ModelAndView = getModelViewObjectPopup1("PoApproval.jsp", _Map,
						request, response);
				_ModelAndView.addAllObjects(_BindException.getModel());
			}else if(businessType.equals("I")){
				PurchaseInvoiceHdr _invHdr = new PurchaseInvoiceHdr();
				_invHdr = puInvHdrManager.get(PurchaseInvoiceHdr.class, _PoInfo.getDepositId());
				refCode[0] = _invHdr.getPurInvNo();
				Long deptId = _invHdr.getPurInvId();
				if (_invHdr.getStatus() == 0) {
					if (_PoInfo.getMethodType().equals("A")) {
						succMsg = "pi.approved";
						saveFlag = purchaseInvManager.updatePurchaseInvStatus(request, _invHdr, fetchUserID(request), 1);
						if (saveFlag) {
							_Map.put("successMsg", Helper.getDynamicMessage(
									succMsg, new String[] { refCode[0] }));
							_Map.put("authenticatedMsg", Helper.getDynamicMessage(
									succMsg, new String[] { refCode[0] }));
							_Map.put("finalMsg", "Authorized");
						}
						_PoInfo.setDepositId(deptId);
						_PoInfo.setIsApproved('Y');
					}else {
						succMsg = "pi.delete";
						purchaseInvManager.updatePurchaseInvStatus(request, _invHdr,fetchUserID(request), 2);
						_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
								new String[] { refCode[0] }));
						_Map.put("authenticatedMsg", Helper.getDynamicMessage(
								succMsg, new String[] { refCode[0] }));
						_Map.put("finalMsg", "Deleted");
						_PoInfo.setIsApproved('C');
						_PoInfo.setDepositId(deptId);
					}
				}else{
					_PoInfo = new Info();
					succMsg = Helper.getStaticMessage("Common.sessionValChange");
					addErrorMessage(succMsg);
					_Map.put("authenticatedMsg", succMsg);
					_PoInfo.setIsApproved('C');
				}
				getDefaultValues(_Map, Boolean.FALSE, request);
				BindException _BindException = new BindException(_PoInfo,
						getCommandName(_PoInfo));
				_ModelAndView = getModelViewObjectPopup1("InvApproval.jsp", _Map,
						request, response);
				_ModelAndView.addAllObjects(_BindException.getModel());
			}else if(businessType.equals("M")){
				PurchasePaymentHdr _payHdr = new PurchasePaymentHdr();
				_payHdr = ppHdrManager.get(PurchasePaymentHdr.class, _PoInfo.getDepositId());
				refCode[0] = _payHdr.getPurchasePaymentRefNo();
				Long deptId = _payHdr.getPurchasePaymentId();
				if (_payHdr.getStatus() == 0) {
					if (_PoInfo.getMethodType().equals("A")) {
						succMsg = "pp.approved";
						saveFlag = purchaseManager.updatePurchasePayStatus(request, _payHdr, fetchUserID(request), 1);
						if (saveFlag) {
							_Map.put("successMsg", Helper.getDynamicMessage(
									succMsg, new String[] { refCode[0] }));
							_Map.put("authenticatedMsg", Helper.getDynamicMessage(
									succMsg, new String[] { refCode[0] }));
							_Map.put("finalMsg", "Authorized");
						}
						_PoInfo.setDepositId(deptId);
						_PoInfo.setIsApproved('Y');
					}else {
						succMsg = "pp.delete";
						purchaseManager.updatePurchasePayStatus(request, _payHdr,fetchUserID(request), 2);
						_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
								new String[] { refCode[0] }));
						_Map.put("authenticatedMsg", Helper.getDynamicMessage(
								succMsg, new String[] { refCode[0] }));
						_Map.put("finalMsg", "Deleted");
						_PoInfo.setIsApproved('C');
						_PoInfo.setDepositId(deptId);
					}
				}else{
					_PoInfo = new Info();
					succMsg = Helper.getStaticMessage("Common.sessionValChange");
					addErrorMessage(succMsg);
					_Map.put("authenticatedMsg", succMsg);
					_PoInfo.setIsApproved('C');
				}
				getDefaultValues(_Map, Boolean.FALSE, request);
				BindException _BindException = new BindException(_PoInfo,
						getCommandName(_PoInfo));
				_ModelAndView = getModelViewObjectPopup1("PpApproval.jsp", _Map,
						request, response);
				_ModelAndView.addAllObjects(_BindException.getModel());
			
			}
			
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}
	 
	/**
	 *  
	 * @param _Map
	 * @param isLoadMethod
	 * @param request
	 * @throws Exception
	 */
	public void getDefaultValues(Map<String, Object> _Map,
			Boolean isLoadMethod, HttpServletRequest request) throws Exception {
		fetchHomeBranchList(request, _Map, null);
		if (isLoadMethod) {
			_Map.put("showTable", Boolean.FALSE);
			_Map.put("BusinessList",Helper.getKeyList("authorization", "C", null));
		} else {
			_Map.put("showTable", Boolean.TRUE);
			_Map.put("BusinessList",Helper.getKeyList("authorization", null, null));
		}

	}

	public GenericManager<PurchaseOrderHdr, Long> getPoHdrManager() {
		return poHdrManager;
	}

	public void setPoHdrManager(GenericManager<PurchaseOrderHdr, Long> poHdrManager) {
		this.poHdrManager = poHdrManager;
	}
	public static PurchaseBO getPurchaseManager() {
		return purchaseManager;
	}
	public static void setPurchaseManager(PurchaseBO purchaseManager) {
		ApprovalController.purchaseManager = purchaseManager;
	}
	public GenericManager<PurchaseReqHdr, Long> getPurchaseRequestManager() {
		return purchaseRequestManager;
	}
	public void setPurchaseRequestManager(
			GenericManager<PurchaseReqHdr, Long> purchaseRequestManager) {
		this.purchaseRequestManager = purchaseRequestManager;
	}
	public MasterBO getMasterManager() {
		return masterManager;
	}
	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}
	public GenericManager<PurchaseInvoiceHdr, Long> getPuInvHdrManager() {
		return puInvHdrManager;
	}
	public void setPuInvHdrManager(
			GenericManager<PurchaseInvoiceHdr, Long> puInvHdrManager) {
		this.puInvHdrManager = puInvHdrManager;
	}
	
	public static PurchaseInvBO getPurchaseInvManager() {
		return purchaseInvManager;
	}
	public static void setPurchaseInvManager(PurchaseInvBO purchaseInvManager) {
		ApprovalController.purchaseInvManager = purchaseInvManager;
	}
	public GenericManager<PurchasePaymentHdr, Long> getPpHdrManager() {
		return ppHdrManager;
	}
	public void setPpHdrManager(
			GenericManager<PurchasePaymentHdr, Long> ppHdrManager) {
		this.ppHdrManager = ppHdrManager;
	}
	
	
}