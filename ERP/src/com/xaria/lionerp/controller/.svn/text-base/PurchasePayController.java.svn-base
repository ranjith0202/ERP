package com.xaria.lionerp.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.PurchaseBO;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.XtObjectFactory;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.PurchaseInvoiceHdr;
import com.xaria.lionerp.model.PurchasePaymentDetail;
import com.xaria.lionerp.model.PurchasePaymentHdr;
import com.xaria.lionerp.model.RecordModifier;

/**
 * 
 * @author Pushparaj S
 */

public class PurchasePayController extends BaseController {
	protected static MasterBO masterManager;
	protected GenericManager<PurchasePaymentHdr, Long> genericManager;
	protected static GenericManager<PurchaseInvoiceHdr, Long> purInvManager;
	protected PurchaseBO purchaseManager;
	int GRID_DEFAULT_ROWS = Helper.getApplicationParamInt("COMMON_GRID_DEFAULT_ROWS");

	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();

		try {
			clearAllError();
			PurchasePaymentHdr _paymentHdr = new PurchasePaymentHdr();
			String currDateStr = Helper.getCurrentDateString();
			_paymentHdr.setPurchasePaymentDateString(currDateStr);
			_paymentHdr.setChequeDateString(currDateStr);
			_paymentHdr.setCompanyId(1L);
			// _paymentHdr.setPaymentMode('C');
			_paymentHdr.setPurchasePaymentRefNo("Auto Number");
			_Map.put("isAutoGen", Boolean.TRUE);
			_Map.put("showSaveButton", Boolean.TRUE);
			// Call method - getDefaultValues
			getDefaultValues(_Map, request);

			BindException _BindException = new BindException(_paymentHdr,
					getCommandName(_paymentHdr));
			_ModelAndView = getModelViewObject("PurchasePayment.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}

	/**
	 * Method save
	 * 
	 * @param request
	 * @param response
	 * @param _GrnHdr
	 * @return
	 * @throws Exception
	 */

	public ModelAndView save(HttpServletRequest request,
			HttpServletResponse response, PurchasePaymentHdr _paymentHdr)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		String succMsg = "";
		try {
			clearAllError();
			if (null != _paymentHdr&& _paymentHdr.getPurchasePaymentDateString().trim().length() > 0) {
				_paymentHdr.setPurchasePaymentDate(Helper.getDateFromString(
						DateFormat.DB_DATE_FORMAT,_paymentHdr.getPurchasePaymentDateString()));
			}

			if (null != _paymentHdr&& _paymentHdr.getChequeDateString().trim().length() > 0) {
				_paymentHdr.setChequeDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT,
						_paymentHdr.getChequeDateString()));
			}

			_paymentHdr.setBranchId(1l);
			_paymentHdr.setFinancialYearId(fetchFinancialID(request));
			_paymentHdr.setCompanyId(fetchCompanyID(request));

			RecordModifier _RecordModifier = new RecordModifier();

			if (_paymentHdr.getPurchasePaymentId() == null) {
				_RecordModifier.setCreatedBy(fetchUserID(request));
				_RecordModifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				succMsg = "PurchasePayment.save";
			} else {
				_RecordModifier.setModifiedBy(fetchUserID(request));
				_RecordModifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				succMsg = "PurchasePayment.Update";
			}

			_paymentHdr.setRecordModifier(_RecordModifier);

			int size = Integer.valueOf(request.getParameter("totalRowCount"));
			XtObjectFactory _Factory = new XtObjectFactory();
			List<String> gridErrorList = new ArrayList<String>();
			List<Object> objectArrayList = _Factory.createObjects(
					"com.xaria.lionerp.model.PurchasePaymentDetail", request,
					0, size, gridErrorList);

			SortedSet<PurchasePaymentDetail> PurchasePaymentDetailListNew = new TreeSet<PurchasePaymentDetail>();
			PurchasePaymentDetail _purPayDtl = null;
			for (Object object : objectArrayList) {
				_purPayDtl = (PurchasePaymentDetail) object;

				if (null != _purPayDtl
						&& _purPayDtl.getDueDateString().trim().length() > 0) {
					_purPayDtl.setDueDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT,
							_purPayDtl.getDueDateString()));
				}

				if (null != _purPayDtl
						&& _purPayDtl.getInvoiceDateString().trim().length() > 0) {
					_purPayDtl.setInvoiceDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT,
							_purPayDtl.getInvoiceDateString()));
				}

				PurchasePaymentDetailListNew.add(_purPayDtl);

			}

			_paymentHdr.setPurPayDtlList(PurchasePaymentDetailListNew);

			// Call Method - for savePrRequest _PurchaseRequestHdr
			_paymentHdr.setStatus(0);
			Boolean isSuccess = purchaseManager.savePurPay(request, _paymentHdr);

			if (isSuccess) {

				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
						new String[] { _paymentHdr.getPurchasePaymentRefNo() }));

				_paymentHdr = new PurchasePaymentHdr();
				_paymentHdr.setPurchasePaymentRefNo("Auto Number");
				_Map.put("isAutoGen", Boolean.TRUE);
				_paymentHdr.setCompanyId(1L);

				_paymentHdr.setPurchasePaymentDateString(Helper.getApplicationDateStr());
				reCreateGrid(_Map, request, null);
			} else {
				addErrorMessage(Helper.getStaticMessage("PurchasePayment.ErrorOnSave"));
			}

			// Call method - getDefaultValues
			getDefaultValues(_Map, request);

			BindException _BindException = new BindException(_paymentHdr,
					getCommandName(_paymentHdr));
			_ModelAndView = getModelViewObject("PurchasePayment.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);

			throw e;
		}

		return _ModelAndView;
	}

	public void reCreateGrid(Map<String, Object> _Map,
			HttpServletRequest request,
			SortedSet<PurchasePaymentDetail> purPayDtlDBList) throws Exception {
		SortedSet<PurchasePaymentDetail> purPayDtlList = new TreeSet<PurchasePaymentDetail>();
		PurchasePaymentDetail _purPayDtl = null;
		if (null == purPayDtlDBList) {

			for (int i = 0; i < GRID_DEFAULT_ROWS; i++) {
				_purPayDtl = new PurchasePaymentDetail();
				purPayDtlList.add(_purPayDtl);
			}
		} else {
			// purPayDtlList = purPayDtlDBList;
			PurchaseInvoiceHdr _invHdr = new PurchaseInvoiceHdr();
			for (PurchasePaymentDetail purPayDtl : purPayDtlDBList) {
				_invHdr = new PurchaseInvoiceHdr();
				_invHdr = purInvManager.get(PurchaseInvoiceHdr.class,purPayDtl.getInvoiceId());
				purPayDtl.setInvoiceNo(_invHdr.getPurInvNo());
				purPayDtlList.add(purPayDtl);
			}
		}
		_Map.put("purPayDtlList", purPayDtlList);
		_Map.put("purPayDtlListSize", purPayDtlList.size());

	}

	public ModelAndView editPp(HttpServletRequest request,
			HttpServletResponse response, PurchasePaymentHdr _paymentHdr)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();

			_paymentHdr = genericManager.get(PurchasePaymentHdr.class,
					_paymentHdr.getPurchasePaymentId());

			if (null != _paymentHdr.getPurchasePaymentDate()) {

				_paymentHdr.setPurchasePaymentDateString(Helper
						.getStringFromDate(DateFormat.DB_DATE_FORMAT,
								_paymentHdr.getPurchasePaymentDate()));
			}

			// Call method - for getDefaultValues
			getDefaultValues(_Map, request);
			_Map.put("showTable", Boolean.TRUE);
			if (_paymentHdr.getStatus().equals(0)) {
				_Map.put("showSaveButton", Boolean.TRUE);
			} else {
				_Map.put("showSaveButton", Boolean.FALSE);
			}

			reCreateGrid(_Map, request,
					_paymentHdr.getPurchasePaymentDetailList());
			if (_paymentHdr.getPurchasePaymentDetailList().size() > 0) {
				reCreateGrid(_Map, request,
						_paymentHdr.getPurchasePaymentDetailList());
			} else {
				reCreateGrid(_Map, request, null);
			}

			BindException _BindException = new BindException(_paymentHdr,
					getCommandName(_paymentHdr));
			_ModelAndView = getModelViewObject("PurchasePayment.jsp", _Map,
					request, response);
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
	 * @param _paymentHdr
	 * @return
	 * @throws Exception
	 */
	public ModelAndView view(HttpServletRequest request,
			HttpServletResponse response, PurchasePaymentHdr _paymentHdr)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		Connection _Connection = null;
		try {
			clearAllError();
			_Connection = Helper.getReportConnection();
			List<PurchasePaymentDetail> purPayHdrList = new ArrayList<PurchasePaymentDetail>();
			PurchasePaymentDetail _PurPayDtl = new PurchasePaymentDetail();
			PreparedStatement getPurPayPst = null;
			ResultSet getPurPayRst = null;

			String getPurPayQry = "SELECT purchase_invoice_id as purInvId,purchase_invoice_no as invoiceNo,purchase_invoice_date as invoiceDate,"
					+ "INTERVAL (credit_days) DAY +(purchase_invoice_date) as dueDate, invoice_amount as invoiceAmt ,paid_amount as paidAmount,"
					+ "(invoice_amount-paid_amount) as balAmount from purchase_invoice_hdr where status=1 and supplier_id = ? and payment_status='U' ";

			getPurPayPst = _Connection.prepareStatement(getPurPayQry);
			getPurPayPst.setLong(1, _paymentHdr.getPurSupplierId());
			getPurPayRst = getPurPayPst.executeQuery();

			while (getPurPayRst.next()) {

				_PurPayDtl = new PurchasePaymentDetail();

				_PurPayDtl.setInvoiceId(getPurPayRst.getLong("purInvId"));
				_PurPayDtl.setInvoiceNo(getPurPayRst.getString("invoiceNo"));
				_PurPayDtl.setInvoiceDate(getPurPayRst.getDate("invoiceDate"));
				_PurPayDtl.setDueDate(getPurPayRst.getDate("dueDate"));
				_PurPayDtl.setInvoiceAmount(getPurPayRst.getDouble("invoiceAmt"));
				_PurPayDtl.setPaidAmount(getPurPayRst.getDouble("paidAmount"));
				_PurPayDtl.setBalanceAmount(getPurPayRst.getDouble("balAmount"));

				purPayHdrList.add(_PurPayDtl);

			}
			getPurPayRst.close();
			getPurPayPst.close();

			_Map.put("showTable", Boolean.TRUE);
			PurchaseInvoiceHdr _invoiceHdr = new PurchaseInvoiceHdr();
			PurchasePaymentDetail _purPayDtl = new PurchasePaymentDetail();
			SortedSet<PurchasePaymentDetail> purPayHdrNewSet = new TreeSet<PurchasePaymentDetail>();
			for (PurchasePaymentDetail purPayHdrNew : purPayHdrList) {
				_purPayDtl = new PurchasePaymentDetail();
				_purPayDtl.setInvoiceId(purPayHdrNew.getInvoiceId());
				_invoiceHdr = purInvManager.get(PurchaseInvoiceHdr.class,_purPayDtl.getInvoiceId());
				_PurPayDtl.setpInvHdrObj(_invoiceHdr);
				_purPayDtl.setInvoiceNo(purPayHdrNew.getInvoiceNo());
				_purPayDtl.setInvoiceDate(purPayHdrNew.getInvoiceDate());
				_purPayDtl.setDueDate(purPayHdrNew.getDueDate());
				_purPayDtl.setInvoiceAmount(purPayHdrNew.getInvoiceAmount());
				_purPayDtl.setPaidAmount(purPayHdrNew.getPaidAmount());
				_purPayDtl.setBalanceAmount(purPayHdrNew.getBalanceAmount());
				purPayHdrNewSet.add(_purPayDtl);
			}
			if (purPayHdrNewSet.size() > 0) {
				reCreateGrid(_Map, request, purPayHdrNewSet);

			} else {
				addErrorMessage(Helper.getStaticMessage("Common.norecord"));
				reCreateGrid(_Map, request, null);
			}

			// Call method - for getDefaultValues
			getDefaultValues(_Map, request);

			BindException _BindException = new BindException(_paymentHdr,
					getCommandName(_paymentHdr));
			_ModelAndView = getModelViewObject("PurchasePayment.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}

	/**
	 * Method getDefaultValues
	 * 
	 * @param _Map
	 * @param request
	 * @throws Exception
	 */

	private void getDefaultValues(Map<String, Object> _Map,
			HttpServletRequest request) throws Exception {

		List<LabelValue> supplierList = masterManager.getSupplierList();
		Helper.getFirstElement(supplierList, "C");
		_Map.put("supplierList", supplierList);

		_Map.put("paymentList",Helper.getKeyList("payment_mode", "C", new String[] { "E" }));
		_Map.put("showSaveButton", Boolean.TRUE);
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		PurchasePayController.masterManager = masterManager;
	}

	public GenericManager<PurchasePaymentHdr, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(
			GenericManager<PurchasePaymentHdr, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public PurchaseBO getPurchaseManager() {
		return purchaseManager;
	}

	public void setPurchaseManager(PurchaseBO purchaseManager) {
		this.purchaseManager = purchaseManager;
	}

	public int getGRID_DEFAULT_ROWS() {
		return GRID_DEFAULT_ROWS;
	}

	public void setGRID_DEFAULT_ROWS(int grid_default_rows) {
		GRID_DEFAULT_ROWS = grid_default_rows;
	}

	public static GenericManager<PurchaseInvoiceHdr, Long> getPurInvManager() {
		return purInvManager;
	}

	public static void setPurInvManager(
			GenericManager<PurchaseInvoiceHdr, Long> purInvManager) {
		PurchasePayController.purInvManager = purInvManager;
	}

}
