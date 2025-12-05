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

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.PurchaseInvBO;
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.XtObjectFactory;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.DeductionMaster;
import com.xaria.lionerp.model.GrnHdr;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.ItemRateHdr;
import com.xaria.lionerp.model.ItemTaxDtl;
import com.xaria.lionerp.model.PurchaseInvoiceDetuctDtl;
import com.xaria.lionerp.model.PurchaseInvoiceDtl;
import com.xaria.lionerp.model.PurchaseInvoiceHdr;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.Uom;

/**
 * 
 * @author Ranjith
 */

public class PurchaseInvController extends BaseController {
	protected static MasterBO masterManager;
	protected GenericManager<PurchaseInvoiceHdr, Long> genericManager;
	protected PurchaseInvBO purchaseInvManager;
	private ServicesBO serviceManager; 
	protected static GenericManager<GrnHdr, Long> grnHdrManager;
	protected static GenericManager<Item, Long> itemManager;
	protected static GenericManager<ItemRateHdr, Long> ItemRateHdrManager;
	protected static GenericManager<DeductionMaster, Long> deductionManager;
	protected static Logger _log = Logger.getLogger(PurchaseInvController.class);
	int GRID_DEFAULT_ROWS = Helper.getApplicationParamInt("COMMON_GRID_DEFAULT_ROWS");
	//int GRID_DEFAULT_ROWS = 2;
	protected static GenericManager<Uom, Long> uomManager;

	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();

		try {
			clearAllError();
			PurchaseInvoiceHdr _InvoiceHdr = new PurchaseInvoiceHdr();
			String currDateStr = Helper.getCurrentDateString();
			_InvoiceHdr.setPurInvDateStr(currDateStr);
			_InvoiceHdr.setDeductApplicable(0);
			_InvoiceHdr.setPurInvNo("Auto Number");
			_Map.put("isAutoGen", Boolean.TRUE);
			// Call method - getDefaultValues
			getDefaultValues(_Map, request);
			//reCreateGrid(_Map, request, null);
			reCreateGridForDeduct(_Map, request, null);
			BindException _BindException = new BindException(_InvoiceHdr,
					getCommandName(_InvoiceHdr));
			_ModelAndView = getModelViewObject("PurchaseInvoice.jsp", _Map, request,
					response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}
	
	public ModelAndView editGrn(HttpServletRequest request,
			HttpServletResponse response, PurchaseInvoiceHdr _InvoiceHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		Connection _Connection = null;
		try{
			_Connection = Helper.getReportConnection();
			PreparedStatement grnPst = null;
			ResultSet grnRst = null;
			int noOfItems = 0;
			int totQty =0;
			double subTotal = 0d;
			double totexDuty = 0d;
			double totCst = 0d;
			double totVat = 0d;
			double totVat2 = 0d;
			double totBasic = 0d;
			PurchaseInvoiceDtl _InvoiceDtl = new PurchaseInvoiceDtl();
			List<PurchaseInvoiceDtl> grnDtlList = new ArrayList<PurchaseInvoiceDtl>();
			
			String grnQry = "SELECT gd.grn_item_id as itemId,im.item_code as itemCode,im.item_display_name as itemName," +
					" gd.po_item_uom as uomId, um.uom_name as uomName, gd.grn_inv_qty, gd.grn_recd_qty as grnInvQty," +
					" ird.basic as itemRate, ird.excise_duty as exDuty, ird.cst as cst , ird.vat as vat,ird.vat2 as vat2," +
					" ird.freight_amt,ih.item_rate_id as itemHdrId   "
					+ "FROM grn_hdr gh,grn_dtl gd,item_rate_hdr ih,item_rate_dtl ird,item_master im,uom_master um "
					+ "where gd.po_item_uom=um.uom_id and gd.grn_item_id=im.item_id and ih.item_rate_id=ird.rate_hdr_id"
					+ " and ih.status=1 and gh.grn_id=gd.grn_hdr_id and gd.grn_item_id=ih.item_id and  gh.grn_id=?";
			grnPst = _Connection.prepareStatement(grnQry);
			grnPst.setLong(1, _InvoiceHdr.getGrnId());
			grnRst = grnPst.executeQuery();
			
			while(grnRst.next()){
				_InvoiceDtl = new PurchaseInvoiceDtl();
				_InvoiceDtl.setItemId(grnRst.getLong("itemId"));
				_InvoiceDtl.setUomId(grnRst.getLong("uomId"));
				_InvoiceDtl.setItemInvQty(grnRst.getInt("grnInvQty"));
				_InvoiceDtl.setItemRate(grnRst.getDouble("itemRate"));
				Item _Item = itemManager.get(Item.class,grnRst.getLong("itemId"));
				_InvoiceDtl.setItemObj(_Item);
				Uom _Uom = uomManager.get(Uom.class,grnRst.getLong("uomId"));
				_InvoiceDtl.setUomObj(_Uom);
				_InvoiceDtl.setBasic(Helper.getRoundedAmount(grnRst.getDouble("itemRate") * _InvoiceDtl.getItemInvQty()));
				_InvoiceDtl.setExdutyAmount(Helper.getRoundedAmount(grnRst.getDouble("exDuty") * _InvoiceDtl.getItemInvQty()));
				_InvoiceDtl.setCstAmount(Helper.getRoundedAmount(grnRst.getDouble("cst") * _InvoiceDtl.getItemInvQty()));
				_InvoiceDtl.setVatAmount(Helper.getRoundedAmount(grnRst.getDouble("vat") * _InvoiceDtl.getItemInvQty()));
				_InvoiceDtl.setVat2Amount(Helper.getRoundedAmount(grnRst.getDouble("vat2") * _InvoiceDtl.getItemInvQty()));
				_InvoiceDtl.setAmount((double)Helper.getRoundedAmount(
						_InvoiceDtl.getItemRate()*_InvoiceDtl.getItemInvQty()+_InvoiceDtl.getExdutyAmount()
						+_InvoiceDtl.getCstAmount()+_InvoiceDtl.getVatAmount()+_InvoiceDtl.getVat2Amount()));
				_InvoiceDtl.setItemRateId(grnRst.getLong("itemHdrId"));
				ItemRateHdr _itemRate = ItemRateHdrManager.get(ItemRateHdr.class,_InvoiceDtl.getItemRateId());
				for(ItemTaxDtl itemTax:_itemRate.getItemTaxDtlList()){
					if(itemTax.getTaxGroupId()==1){
						_InvoiceDtl.setExDutyPer(itemTax.getTaxObj().getTaxPer());
					}
					if(itemTax.getTaxGroupId()==2){
						_InvoiceDtl.setCstPer(itemTax.getTaxObj().getTaxPer());
					}
					if(itemTax.getTaxGroupId()==3){
						_InvoiceDtl.setVatPer(itemTax.getTaxObj().getTaxPer());
					}
				}
				if(_InvoiceDtl.getExDutyPer() == null){
					_InvoiceDtl.setExDutyPer(0f);
				}
				
				if(_InvoiceDtl.getCstPer() == null){
					_InvoiceDtl.setCstPer(0f);
				}
				
				if(_InvoiceDtl.getVatPer() == null){
					_InvoiceDtl.setVatPer(0f);
				}
				//_InvoiceDtl.setExDutyPer(0f);
				noOfItems++; 
				totQty = totQty+_InvoiceDtl.getItemInvQty();
				subTotal = subTotal+_InvoiceDtl.getAmount();
				totexDuty = totexDuty+_InvoiceDtl.getExdutyAmount();
				totCst = totCst+_InvoiceDtl.getCstAmount();
				totVat = totVat+ _InvoiceDtl.getVatAmount();
				totVat2 = totVat2+ _InvoiceDtl.getVat2Amount();
				totBasic = totBasic+_InvoiceDtl.getBasic();
				grnDtlList.add(_InvoiceDtl);
				
			}
			grnRst.close();
			grnPst.close();
			Helper.closeConnection(_Connection);
			_InvoiceHdr.setTotalItems(noOfItems);
			_InvoiceHdr.setTotalQty(totQty);
			_InvoiceHdr.setNetAmount(Helper.getRoundedAmount(totBasic));
			_InvoiceHdr.setTotExdutyAmount(Helper.getRoundedAmount(totexDuty));
			_InvoiceHdr.setTotCstAmount(Helper.getRoundedAmount(totCst));
			_InvoiceHdr.setTotVatAmount(Helper.getRoundedAmount(totVat));
			_InvoiceHdr.setTotVatAmount2(Helper.getRoundedAmount(totVat2));
			_InvoiceHdr.setFinalAmount(Helper.getRoundedAmount(_InvoiceHdr.getNetAmount()+_InvoiceHdr.getTotExdutyAmount()+
					_InvoiceHdr.getTotCstAmount()+_InvoiceHdr.getTotVatAmount()+_InvoiceHdr.getTotVatAmount2()));
			
			_InvoiceHdr.setInvoiceAmount(Double.valueOf(Helper.getRoundedValue(_InvoiceHdr.getFinalAmount())));
			_InvoiceHdr.setSubTotal(_InvoiceHdr.getFinalAmount());
			_InvoiceHdr.setRoundOff((float) ( _InvoiceHdr.getInvoiceAmount()-_InvoiceHdr.getFinalAmount()));
			_InvoiceHdr.setTotDeductAmt(0d);
			_InvoiceHdr.setDeductApplicable(0);
			_Map.put("gridDetlListSize", grnDtlList.size());
			_Map.put("gridDetlList", grnDtlList);
			
			getDefaultValues(_Map, request);
			reCreateGridForDeduct(_Map, request, null);
			
			BindException _BindException = new BindException(_InvoiceHdr,
					getCommandName(_InvoiceHdr));
			_ModelAndView = getModelViewObject("PurchaseInvoice.jsp", _Map, request,
					response);
			_ModelAndView.addAllObjects(_BindException.getModel());
			
		}catch (Exception e) {
			_log.error(e);
		}
		return _ModelAndView;
	}
	
	public String[] calculatePrice(String price,String itemId,String invQty) throws Exception {
		float exieseDuty = 0f;
		float vat = 0f;
		float cst = 0f;
		Integer qty = Integer.valueOf(invQty);
		Float basicprice = Float.valueOf(price);
		float basic = 0f;
		/*if(frightAmt.equals("")){
			frightAmt="0";
		}
		
		if(frieghtPer.equals("")){
			frieghtPer = "0";
		}
		*/
		
	//	Float frightPrice = Float.valueOf(frightAmt);
		//Float getFreightPer = Float.valueOf(frieghtPer);
		String[] returnvalue = new String[6];
	/*	String tax = null;
		
		Item _item = itemManager.get(Item.class, Long.valueOf(itemId.trim()));
		tax = _item.getTax();
		
		if(tax != null ){
			
			List<String> taxList = Arrays.asList(tax.split(","));
			
			for(String _tax:taxList){
				if(_tax.equals("E")){
					exieseDuty = Application.EXCISE_DUTY;
					exieseDuty = basicprice*exieseDuty/100;
					exieseDuty = qty * exieseDuty;
					//returnvalue[0] =  String.valueOf(exieseDuty);
				}
				if(_tax.equals("V")){
					vat = Application.VAT;
					vat = basicprice*vat/100;
					vat = vat * qty;
					//returnvalue[1] =  String.valueOf(vat);
				}
				if(_tax.equals("C")){
					cst = Application.CST;
					cst = basicprice*cst/100;
					cst = cst * qty;
					//returnvalue[2] =  String.valueOf(cst);
				}
				if(_tax.equals("A")){
					vat2 = Application.VAT2;
					vat2 = basicprice*vat2/100;
					vat2 = vat2 * qty;
					//returnvalue[1] =  String.valueOf(vat);
				}
			}
		}*/
		
		Connection _Connection = Helper.getReportConnection();
		PreparedStatement taxDtlPst = null;
		ResultSet taxDtlRst = null;
		String getTaxListQry = "SELECT itd.tax_group_id, tm.tax_per,tm.tax_id " +
				"FROM item_tax_dtl itd,tax_master tm,item_rate_hdr ih,item_master im " +
				"where tm.tax_id= itd.tax_id and im.item_id = ih.item_id " +
				"and ih.item_rate_id= itd.item_rate_hdr_id and ih.status=1 and im.item_id=?";
		taxDtlPst = _Connection.prepareStatement(getTaxListQry);
		taxDtlPst.setLong(1, Long.valueOf(itemId));
		taxDtlRst = taxDtlPst.executeQuery();
		while(taxDtlRst.next()){
			if(taxDtlRst.getLong("tax_group_id") == 1){
				
				exieseDuty = basicprice * taxDtlRst.getFloat("tax_per") /100;
				exieseDuty = exieseDuty * qty;
			}
			if(taxDtlRst.getLong("tax_group_id") == 2){
				cst = basicprice * taxDtlRst.getFloat("tax_per") /100;
				cst = cst * qty;
			}
			if(taxDtlRst.getLong("tax_group_id") == 3){
				vat = basicprice * taxDtlRst.getFloat("tax_per") /100;
				vat = vat * qty;
			}
		}
		taxDtlRst.close();
		taxDtlPst.close();
		
		/*if(getFreightPer != 0 && freightType.equals("2")){
			frightPrice = getFreightPer * basicprice /100;
		}*/
		
		basic = basicprice * qty;
		//frightPrice = frightPrice * qty;
		
		returnvalue[0] =  String.valueOf(Helper.getRoundFloatValue(exieseDuty));
		returnvalue[1] =  String.valueOf(Helper.getRoundFloatValue(vat));
		returnvalue[2] =  String.valueOf(Helper.getRoundFloatValue(cst));
		returnvalue[3] =  String.valueOf(Helper.getRoundFloatValue(basic));
		//returnvalue[4] =  String.valueOf(Helper.getRoundFloatValue(vat2));
		returnvalue[5] = String.valueOf(Helper.getRoundFloatValue(exieseDuty+vat+cst+basic));
		
		return returnvalue;
	}
	
	public String[] getDeductionDtls(String deductionId,String totBasic) throws Exception {
		String[] returnvalue = new String[3];
		DeductionMaster _deduct = new DeductionMaster();
		
		_deduct = deductionManager.get(DeductionMaster.class, Long.valueOf(deductionId));
		double deductionPer = 0d;
		double deductionAmount=0d;
		double totBasicAmt = Double.valueOf(totBasic);
		
		if(_deduct.getPercentage() != null){
			deductionPer = _deduct.getPercentage();
			deductionAmount = deductionPer * totBasicAmt/100;
		}
		
		if(deductionPer >0){
			returnvalue[0] = String.valueOf(deductionPer);
			returnvalue[1] = String.valueOf(deductionAmount);
			return returnvalue;
		}else {
			return null;
		}
		
	}
	
	public void reCreateGrid(Map<String, Object> _Map, HttpServletRequest request, SortedSet<PurchaseInvoiceDtl> grnDtlDBList)
			throws Exception {
		SortedSet<PurchaseInvoiceDtl> grnDtlList = new TreeSet<PurchaseInvoiceDtl>();
		PurchaseInvoiceDtl _grnDtl = null;
		if (null == grnDtlDBList) {
			
			for (int i = 0; i < GRID_DEFAULT_ROWS; i++) {
				_grnDtl = new PurchaseInvoiceDtl();
				grnDtlList.add(_grnDtl);
			}
		} else {
			grnDtlList = grnDtlDBList;
		}
		
		_Map.put("gridDetlListSize", grnDtlList.size());
		_Map.put("gridDetlList", grnDtlList);

	}
	
	public void reCreateGridForDeduct(Map<String, Object> _Map, HttpServletRequest request, SortedSet<PurchaseInvoiceDetuctDtl> deductDBList)
	throws Exception {
		SortedSet<PurchaseInvoiceDetuctDtl> deductList = new TreeSet<PurchaseInvoiceDetuctDtl>();
		PurchaseInvoiceDetuctDtl _invDeductDtl = null;
		if (null == deductDBList) {
			
			for (int i = 0; i < GRID_DEFAULT_ROWS; i++) {
				_invDeductDtl = new PurchaseInvoiceDetuctDtl();
				deductList.add(_invDeductDtl);
			}
		} else {
			deductList = deductDBList;
		}
		
		_Map.put("deductListSize", deductList.size());
		_Map.put("deductList", deductList);

	}
	
	public SortedSet<PurchaseInvoiceDetuctDtl>  clearDedutionList(String size) {
			SortedSet<PurchaseInvoiceDetuctDtl> deductList = new TreeSet<PurchaseInvoiceDetuctDtl>();
			int GridSize = Integer.parseInt(size);
			PurchaseInvoiceDetuctDtl _invDeductDtl = null;
				for (int i = 0; i < GridSize; i++) {
					_invDeductDtl = new PurchaseInvoiceDetuctDtl();
					deductList.add(_invDeductDtl);
				}
				return deductList;
	}
	
	public ModelAndView editPi(HttpServletRequest request,HttpServletResponse response,
			PurchaseInvoiceHdr _PurchaseInvoiceHdr) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			_PurchaseInvoiceHdr=genericManager.get(PurchaseInvoiceHdr.class, _PurchaseInvoiceHdr.getPurInvId());
			
			if (null != _PurchaseInvoiceHdr.getPurInvDate()) {
				
				_PurchaseInvoiceHdr.setPurInvDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
						_PurchaseInvoiceHdr.getPurInvDate()));
			}
			GrnHdr _grnHdr = new GrnHdr();
			_grnHdr =grnHdrManager.get(GrnHdr.class, _PurchaseInvoiceHdr.getGrnId());
			_PurchaseInvoiceHdr.setGrnNo(_grnHdr.getGrnNo());
			_PurchaseInvoiceHdr.setTotDeductCalc(_PurchaseInvoiceHdr.getTotDeductAmt());
			//Call method - for getDefaultValues
			getDefaultValues(_Map,request);
			if(_PurchaseInvoiceHdr.getStatus()==1){
				_Map.put("showSaveButton", Boolean.FALSE);
			}
			reCreateGrid(_Map, request,_PurchaseInvoiceHdr.getPurchaseInvoiceDtlList());
			if(_PurchaseInvoiceHdr.getPIDeductDtlList().size()>0){
				reCreateGridForDeduct(_Map, request, _PurchaseInvoiceHdr.getPIDeductDtlList());
			}else{
				reCreateGridForDeduct(_Map, request, null);
			}
			
			
			BindException _BindException = new BindException(_PurchaseInvoiceHdr,
						getCommandName(_PurchaseInvoiceHdr));
			_ModelAndView = getModelViewObject("PurchaseInvoice.jsp", _Map,request,response);	
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	 }
	
	public ModelAndView save(HttpServletRequest request,
			HttpServletResponse response, PurchaseInvoiceHdr _InvoiceHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		String succMsg = "";
		try {
			clearAllError();
			
			RecordModifier _RecordModifier = new RecordModifier();
			_InvoiceHdr.setPurInvDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT, _InvoiceHdr.getPurInvDateStr()));
			
			if(_InvoiceHdr.getPurInvId() == null){
				_RecordModifier.setCreatedBy(fetchUserID(request));
				_RecordModifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				succMsg = "pi.save";
			}else{
				_RecordModifier.setModifiedBy(fetchUserID(request));
				_RecordModifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				succMsg ="pi.update";
			}
			
			_InvoiceHdr.setRecordModifier(_RecordModifier);

			int size = Integer.valueOf(request.getParameter("totalRowCount"));
			XtObjectFactory _Factory = new XtObjectFactory();
			List<String> gridErrorList = new ArrayList<String>();
			List<Object> objectArrayList = _Factory.createObjects("com.xaria.lionerp.model.PurchaseInvoiceDtl", request, 0, size,gridErrorList);
			
			SortedSet<PurchaseInvoiceDtl> purchaseInvDtlList = new TreeSet<PurchaseInvoiceDtl>();
			PurchaseInvoiceDtl _invoiceDtl = null;
			for (Object object : objectArrayList) {
				
				_invoiceDtl = (PurchaseInvoiceDtl) object;
				
				purchaseInvDtlList.add(_invoiceDtl);
			
			}
			if(_InvoiceHdr.getDeductApplicable()==1){
				int sizeForDeduct = Integer.valueOf(request.getParameter("totalRowCountDet"));
				XtObjectFactory _FactoryForDed = new XtObjectFactory();
				String rowHiddenIdDed = "rowHiddenIdDed_";
				
				List<Object> deductobjectArrayList = _FactoryForDed.createObjectFactoryNew("com.xaria.lionerp.model.PurchaseInvoiceDetuctDtl", 
						request, 0, sizeForDeduct,gridErrorList,rowHiddenIdDed);

				SortedSet<PurchaseInvoiceDetuctDtl> deductList = new TreeSet<PurchaseInvoiceDetuctDtl>();
				PurchaseInvoiceDetuctDtl _deductDtl = null;
				for (Object object : deductobjectArrayList) {
					
					_deductDtl = (PurchaseInvoiceDetuctDtl) object;
					deductList.add(_deductDtl);
				}
				_InvoiceHdr.setPIDeductDtlList(deductList);
				
			}
			
			_InvoiceHdr.setPurchaseInvoiceDtlList(purchaseInvDtlList);
			_InvoiceHdr.setFinYearId(fetchFinancialID(request));
			_InvoiceHdr.setCompanyId(fetchCompanyID(request));
			_InvoiceHdr.setBranchId(fetchHomeBranchID(request));
			
			if(_InvoiceHdr.getPaymentMode()=='C'){
				_InvoiceHdr.setPaidAmt(_InvoiceHdr.getInvoiceAmount());
				_InvoiceHdr.setPaymentStatus('P');//Paid
			}else{
				_InvoiceHdr.setPaidAmt(0d);
				_InvoiceHdr.setPaymentStatus('U');//UnPaid
			}
			
			Boolean isSuccess = Boolean.FALSE;
			_InvoiceHdr.setStatus(0);
			isSuccess = purchaseInvManager.savePurchaseInv(request, _InvoiceHdr) ;
			
			if (isSuccess) {
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,new String[] {_InvoiceHdr.getPurInvNo()  }));
				_InvoiceHdr = new PurchaseInvoiceHdr();
				_InvoiceHdr.setPurInvDateStr(Helper.getApplicationDateStr());
				_InvoiceHdr.setDeductApplicable(0);
			} else {
				addErrorMessage(Helper.getStaticMessage("pi.ErrorOnSave"));
			}
			// Call method - getDefaultValues
			getDefaultValues(_Map, request);
			BindException _BindException = new BindException(_InvoiceHdr,getCommandName(_InvoiceHdr));
			_ModelAndView = getModelViewObject("PurchaseInvoice.jsp", _Map, request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			
			throw e;
		}

		return _ModelAndView;
	}
 
	
	private void getDefaultValues(Map<String, Object> _Map,
			HttpServletRequest request) throws Exception {
		
		List<LabelValue> supplierList = masterManager.getSupplierList();
		Helper.getFirstElement(supplierList, "C");
		_Map.put("supplierList", supplierList);
		
		List<LabelValue> deductionList = masterManager.getDetuctionList();
		Helper.getFirstElement(deductionList, "C");
		_Map.put("deductionList", deductionList);
		
		_Map.put("deductApplicableList", Helper.getKeyList("is_true", null, null));
		_Map.put("paymentModeList", Helper.getKeyList("payment_mode", "C",new String[]{"C","Q"} ));
		_Map.put("showSaveButton", Boolean.TRUE);
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		PurchaseInvController.masterManager = masterManager;
	}

	
	public static GenericManager<Uom, Long> getUomManager() {
		return uomManager;
	}

	public static void setUomManager(GenericManager<Uom, Long> uomManager) {
		PurchaseInvController.uomManager = uomManager;
	}

	public GenericManager<PurchaseInvoiceHdr, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(
			GenericManager<PurchaseInvoiceHdr, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}

	public static GenericManager<Item, Long> getItemManager() {
		return itemManager;
	}

	public static void setItemManager(GenericManager<Item, Long> itemManager) {
		PurchaseInvController.itemManager = itemManager;
	}

	public static GenericManager<GrnHdr, Long> getGrnHdrManager() {
		return grnHdrManager;
	}

	public static void setGrnHdrManager(GenericManager<GrnHdr, Long> grnHdrManager) {
		PurchaseInvController.grnHdrManager = grnHdrManager;
	}

	public static GenericManager<DeductionMaster, Long> getDeductionManager() {
		return deductionManager;
	}

	public static void setDeductionManager(
			GenericManager<DeductionMaster, Long> deductionManager) {
		PurchaseInvController.deductionManager = deductionManager;
	}

	public PurchaseInvBO getPurchaseInvManager() {
		return purchaseInvManager;
	}

	public void setPurchaseInvManager(PurchaseInvBO purchaseInvManager) {
		this.purchaseInvManager = purchaseInvManager;
	}

	public static GenericManager<ItemRateHdr, Long> getItemRateHdrManager() {
		return ItemRateHdrManager;
	}

	public static void setItemRateHdrManager(
			GenericManager<ItemRateHdr, Long> itemRateHdrManager) {
		ItemRateHdrManager = itemRateHdrManager;
	}
	
	

}
