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
import com.xaria.finx.bo.PurchaseBO;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.XtObjectFactory;
import com.xaria.finx.util.AmountConvert;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.ItemRateDtl;
import com.xaria.lionerp.model.ItemRateHdr;
import com.xaria.lionerp.model.ItemTaxDtl;
import com.xaria.lionerp.model.PurchaseOrderDtl;
import com.xaria.lionerp.model.PurchaseOrderHdr;
import com.xaria.lionerp.model.PurchaseOrderTax;
import com.xaria.lionerp.model.PurchaseReqDtl;
import com.xaria.lionerp.model.PurchaseReqHdr;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.TaxMaster;
import com.xaria.lionerp.report.BaseJasperReport;
import com.xaria.lionerp.report.bean.PurchaseOrderDtlReportBean;
import com.xaria.lionerp.report.bean.PurchaseOrderHdrReportBean;
import com.xaria.lionerp.validator.PurchaseOrderValidator;
import com.xaria.lionerp.validator.XTGridValidation;

/**
 * 
 * @author Prabhu
 */

public class PurchaseOrderController extends BaseController {
	protected GenericManager<PurchaseOrderHdr, Long> genericManager;
	protected GenericManager<PurchaseReqHdr, Long> purchaseRequestManager;
	protected static GenericManager<Item, Long> itemManager;
	protected static GenericManager<ItemRateHdr, Long> itemRateHdrManager;
	protected static GenericManager<TaxMaster, Long> taxManager;
	
	protected static MasterBO masterManager;
	protected PurchaseBO purchaseManager;
	protected static Logger _log = Logger.getLogger(PurchaseOrderController.class);	
	int GRID_DEFAULT_ROWS = Helper.getApplicationParamInt("COMMON_GRID_DEFAULT_ROWS");
	
	/**
	 * Method loadMethod
	 */
	
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			PurchaseOrderHdr _PurchaseOrderHdr = new PurchaseOrderHdr();
			
			_PurchaseOrderHdr.setPoDateStr(Helper.getApplicationDateStr());
			_PurchaseOrderHdr.setPoType('N');
			_PurchaseOrderHdr.setPoNo("Auto Number");
			_PurchaseOrderHdr.setDeliveryTerms("IMMEDIATELY");
			_Map.put("isAutoGen", Boolean.TRUE);
			
			 _Map.put("showSaveButton", Boolean.TRUE);
			 _PurchaseOrderHdr.setTotBasic(0d);
			 _PurchaseOrderHdr.setTotFreightAmt(0d);
			 _PurchaseOrderHdr.setTotFreightCalc(0d);
			 _PurchaseOrderHdr.setNoItems(0);
			 _PurchaseOrderHdr.setTotalQty(0d);
			 _PurchaseOrderHdr.setSubTotal(0d);
			 _PurchaseOrderHdr.setRoundOf(0d);
			 _PurchaseOrderHdr.setTotalAmount(0d);
			 _PurchaseOrderHdr.setTotDiscAmt(0d);
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			reCreateGrid(_Map, request,null,null);
			BindException _BindException = new BindException(_PurchaseOrderHdr,
					getCommandName(_PurchaseOrderHdr));
			_ModelAndView = getModelViewObject("PurchaseOrder.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		
		return _ModelAndView;
	}
	
	/**
	 * Method save
	 * @param request
	 * @param response
	 * @param _BranchMaster
	 * @return
	 * @throws Exception
	 */
	
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,
			PurchaseOrderHdr _PurchaseOrderHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();	
		String succMsg = "";
		try {
			clearAllError();
			if (null != _PurchaseOrderHdr && _PurchaseOrderHdr.getPoDateStr().trim().length() > 0) {
				_PurchaseOrderHdr.setPoDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT, 
						_PurchaseOrderHdr.getPoDateStr()));
			}
			_PurchaseOrderHdr.setBranchId(fetchHomeBranchID(request));
			_PurchaseOrderHdr.setFinYearId(fetchFinancialID(request));
			_PurchaseOrderHdr.setCompanyId(fetchCompanyID(request));
			_PurchaseOrderHdr.setPoStatus(1);
			
			RecordModifier _RecordModifier = new RecordModifier();
			if(_PurchaseOrderHdr.getPoId() == null) {
				_RecordModifier.setCreatedBy(fetchUserID(request));
				_RecordModifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				succMsg="purchaseOdr.save";
			} else {
				_RecordModifier.setModifiedBy(fetchUserID(request));
				_RecordModifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				succMsg="purchaseOdr.Update";
			}
			
			_PurchaseOrderHdr.setRecordModifier(_RecordModifier);
			
			int size = Integer.valueOf(request.getParameter("totalRowCount"));
    		XtObjectFactory _Factory = new XtObjectFactory();
    		List<String> gridErrorList = new ArrayList<String>();
    		List<Object> objectArrayList =_Factory.
    		createObjects("com.xaria.lionerp.model.PurchaseOrderDtl",request, 0, size, gridErrorList);
			
    		SortedSet<PurchaseOrderDtl> purchaseOrderDtlList = new TreeSet<PurchaseOrderDtl>();
    		PurchaseOrderDtl _PurchaseOrderDtl = null;
    		Item _poDtlItem = new Item();
    		for (Object object : objectArrayList) {
    			_PurchaseOrderDtl= (PurchaseOrderDtl)object;
    			_poDtlItem = itemManager.get(Item.class,_PurchaseOrderDtl.getPoItemId());
    			if (null != _PurchaseOrderDtl && _PurchaseOrderDtl.getDueDtStr().trim().length() > 0) {
    				_PurchaseOrderDtl.setDueDt(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT, 
    						_PurchaseOrderDtl.getDueDtStr()));
				}
    			
    			if(_PurchaseOrderDtl.getPoReqQty() == null) {
    				_PurchaseOrderDtl.setPoReqQty(0.00);
    			}
    			_PurchaseOrderDtl.setItemObj(_poDtlItem);
    			_PurchaseOrderDtl.setPoReceivedQty(0.00);
    			_PurchaseOrderDtl.setPoCurrentStatus('N');
    			_PurchaseOrderDtl.setPoStatus('A');
    			purchaseOrderDtlList.add(_PurchaseOrderDtl);
    		}
    		_PurchaseOrderHdr.setPurchaseOrderDtlList(purchaseOrderDtlList);
    		Boolean isSuccess = Boolean.FALSE;
    		List<PurchaseOrderDtl> poDtlList = new ArrayList<PurchaseOrderDtl>(purchaseOrderDtlList);
    		BindException genricErrors = bindObject(request, _PurchaseOrderHdr ,new PurchaseOrderValidator());
			 
    		Boolean gridHasError = XTGridValidation.poGridValidation(poDtlList);
    		if(gridHasError || genricErrors.hasErrors()){
    			addErrorMessage(Helper.getStaticMessage("purchaseOdr.ErrorOnSave"));
				getDefaultValues(_Map, request);
				reCreateGrid(_Map,request,_PurchaseOrderHdr.getPurchaseOrderDtlList(),
						_PurchaseOrderHdr.getPoTaxDtlList());
				_Map.put("showSaveButton", Boolean.TRUE);
				_Map.put("isAutoGen", Boolean.TRUE);
				_ModelAndView = getModelViewObject("PurchaseOrder.jsp", _Map,request, response);
				_ModelAndView.addAllObjects(genricErrors.getModel());
				return _ModelAndView;
    		}
    		
    		int taxListSize = Integer.valueOf(request.getParameter("totalRowCount2"));
    		XtObjectFactory _taxFactory = new XtObjectFactory();
    		List<String> gridTaxErrorList = new ArrayList<String>();
    		String hiddenId = "rowHiddenId2_";
    		List<Object> taxObjectArrayList =_taxFactory.
    		createObjectFactoryNew("com.xaria.lionerp.model.PurchaseOrderTax",request, 0, taxListSize, gridTaxErrorList,hiddenId );
    		SortedSet<PurchaseOrderTax> getTaxList = new TreeSet<PurchaseOrderTax>();
    		PurchaseOrderTax _PurchaseOrderTax = null;
    		for (Object object : taxObjectArrayList) {
    			_PurchaseOrderTax= (PurchaseOrderTax)object;
    			getTaxList.add(_PurchaseOrderTax);
    		}
    		_PurchaseOrderHdr.setPoTaxDtlList(getTaxList);
    		
			if (_PurchaseOrderHdr.getPurchaseOrderDtlList().size() > 0 ) {
				
				isSuccess = purchaseManager.savePurcahseOrder(request,_PurchaseOrderHdr);
			} else {
				addErrorMessage(Helper.getStaticMessage("purchaseOdr.ErrorOnSave"));
				getDefaultValues(_Map, request);
				_Map.put("showPrintButton", Boolean.TRUE);
				_Map.put("showSaveButton", Boolean.FALSE);
				
				BindException _BindException = new BindException(
						_PurchaseOrderHdr, getCommandName(_PurchaseOrderHdr));
				_ModelAndView = getModelViewObject("PurchaseOrder.jsp", _Map,request, response);
				_ModelAndView.addAllObjects(_BindException.getModel());
				return _ModelAndView;
			}
    		
			if(isSuccess){
				_Map = new HashMap<String, Object>();
    			_Map.put("successMsg", Helper.getDynamicMessage(succMsg,new String [] {_PurchaseOrderHdr.getPoNo()}));
    			_PurchaseOrderHdr.setPoDateStr(Helper.getApplicationDateStr());
    			_Map.put("isAutoGen", Boolean.TRUE);
    			reCreateGrid(_Map, request,null,null);
    		}else{
    			addErrorMessage(Helper.getStaticMessage("purchaseOdr.ErrorOnSave"));
    		}
			PurchaseOrderHdr _PurchaseOrderHdr2=genericManager.get(PurchaseOrderHdr.class, _PurchaseOrderHdr.getPoId());
			//Call method - getDefaultValues
			_PurchaseOrderHdr.setTotFreightAmt(_PurchaseOrderHdr2.getTotFreightAmt());
			_PurchaseOrderHdr.setTotDiscAmt(_PurchaseOrderHdr2.getTotDiscAmt());
			getDefaultValues(_Map,request);
			 _Map.put("showPrintButton", Boolean.TRUE);
			 _Map.put("showSaveButton", Boolean.FALSE);
			 
			reCreateGrid(_Map, request,_PurchaseOrderHdr2.getPurchaseOrderDtlList(),_PurchaseOrderHdr2.getPoTaxDtlList());
			BindException _BindException = new BindException(_PurchaseOrderHdr,
					getCommandName(_PurchaseOrderHdr));
			_ModelAndView = getModelViewObject("PurchaseOrder.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		return _ModelAndView;
	}
	
	/**
	 * Method edit
	 * @param request
	 * @param response
	 * @param _PurchaseOrderHdr
	 * @return
	 * @throws Exception
	 */
	
	public ModelAndView edit(HttpServletRequest request,HttpServletResponse response,
			PurchaseOrderHdr _PurchaseOrderHdr) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			_PurchaseOrderHdr=genericManager.get(PurchaseOrderHdr.class, _PurchaseOrderHdr.getPoId());
			
			if (null != _PurchaseOrderHdr.getPoDate()) {
				
				_PurchaseOrderHdr.setPoDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
						_PurchaseOrderHdr.getPoDate()));
			}
			//Call method - for getDefaultValues
			getDefaultValues(_Map,request);
			if(_PurchaseOrderHdr.getPoStatus().equals(1)){
				_Map.put("showSaveButton", Boolean.TRUE);
				_Map.put("showPrintButton", Boolean.TRUE);
			}else{
			 _Map.put("showPrintButton", Boolean.TRUE);
			}
			reCreateGrid(_Map, request,_PurchaseOrderHdr.getPurchaseOrderDtlList(),_PurchaseOrderHdr.getPoTaxDtlList());
			BindException _BindException = new BindException(_PurchaseOrderHdr,
						getCommandName(_PurchaseOrderHdr));
			_ModelAndView = getModelViewObject("PurchaseOrder.jsp", _Map,request,response);	
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	 }
	
	/**
	 * Method edit
	 * @param request
	 * @param response
	 * @param _PurchaseOrderHdr
	 * @return
	 * @throws Exception
	 */
	
	public ModelAndView editByPoTypeChange(HttpServletRequest request,HttpServletResponse response,
			PurchaseOrderHdr _PurchaseOrderHdr) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			if(_PurchaseOrderHdr.getPoType().equals('P')) {
				Map<String, Object> hqlParamMap = new HashMap<String, Object>();			
				String query = "FROM PurchaseReqHdr WHERE prStatus=:prStatusParam order by prId";
				hqlParamMap.put("prStatusParam", 'N');
				List<PurchaseReqHdr> purchaseRequestList = purchaseRequestManager.getRecordsHQLRaw(query, hqlParamMap);
	
				SortedSet<PurchaseOrderDtl> podtlList = new TreeSet<PurchaseOrderDtl>();
				for (PurchaseReqHdr purchaseReqHdr : purchaseRequestList) {
					
					for (PurchaseReqDtl prDtl : purchaseReqHdr.getPRDtlForPO()) {
						PurchaseOrderDtl poDtl = new PurchaseOrderDtl();
						poDtl.setPoItemId(prDtl.getPrItemId());
						poDtl.setPoItemUom(prDtl.getPrItemUom());
						poDtl.setPoReqQty(prDtl.getPrRequestQty());
						poDtl.setPrDtlId(prDtl.getPrDtlId());
						
						Double prQty =0.0; 
						if(prDtl.getPrRequestQty() != null) {
							prQty = prDtl.getPrRequestQty();
						}
						if(prDtl.getPrOrderQty() != null) {
							prQty = prQty - prDtl.getPrOrderQty();
						}
						poDtl.setPoReqQty(prQty);
						if(prDtl.getPrRequiredDate() != null){
							poDtl.setDueDtStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT, prDtl.getPrRequiredDate()));
						}
						if(prQty > 0) {
							poDtl.setPrNo(prDtl.getPrRequestHdrObj().getPrNo());
							poDtl.setPrHdrId(prDtl.getPrRequestHdrObj().getPrId());
							
							Item _Item = itemManager.get(Item.class,prDtl.getPrItemId());
							poDtl.setPoItemId(_Item.getItemId());
							poDtl.setPoItemCode(_Item.getItemCode());
							poDtl.setPoItemName(_Item.getItemDisplayName());
							poDtl.setItemObj(_Item);
							
							Map<String, Object> hqlParamMapPr = new HashMap<String, Object>();			
							String queryPr = "FROM ItemRateHdr WHERE itemId=:itemIdParam and status=1";
							hqlParamMapPr.put("itemIdParam",prDtl.getPrItemId());
							List<ItemRateHdr> itemRateHdrList1 = itemRateHdrManager.getRecordsHQLRaw(queryPr, hqlParamMapPr);
								
							SortedSet<ItemRateDtl> _ItemRateDtlList1 = new TreeSet<ItemRateDtl>();
							
							for (ItemRateHdr _ItemRateHdr1 : itemRateHdrList1) {
								
								_ItemRateDtlList1 = _ItemRateHdr1.getItemRateDtlList();
								
								for (ItemRateDtl _ItemRateDtl1 : _ItemRateDtlList1) {
									
									if(_ItemRateDtl1.getUomId().equals(prDtl.getPrItemUom())) {
										poDtl.setPoItemRate(Double.valueOf(_ItemRateDtl1.getItemRate()));
									}
								}
							}
							podtlList.add(poDtl);
						}
						
					}
				}
				_PurchaseOrderHdr.setPurchaseOrderDtlList(podtlList);
				if(podtlList.isEmpty()) {
					addErrorMessage(Helper.getStaticMessage("purchaseOdr.noPurchaseRequest"));
				}
			}
			 _Map.put("showSaveButton", Boolean.TRUE);
			_PurchaseOrderHdr.setPoNo("Auto Number");
			_Map.put("isAutoGen", Boolean.TRUE);
			
			 //Call method - for getDefaultValues	
			getDefaultValues(_Map,request);
			reCreateGrid(_Map, request,_PurchaseOrderHdr.getPurchaseOrderDtlList(),_PurchaseOrderHdr.getPoTaxDtlList());
			BindException _BindException = new BindException(_PurchaseOrderHdr,getCommandName(_PurchaseOrderHdr));
			_ModelAndView = getModelViewObject("PurchaseOrder.jsp", _Map,request,response);	
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	 }
	
    /**
     * Method getItemCode
     * @param poItemId
     * @param request
     * @return _Item
     * @throws Exception
     */
    
    public Item getItemCode(String poItemId,HttpServletRequest request) throws Exception {	
    	
		if(poItemId != null && poItemId.trim().length() > 0) {
			
			Item _Item = itemManager.get(Item.class,Long.valueOf(poItemId.trim()));
			
			Map<String, Object> hqlParamMap = new HashMap<String, Object>();			
			String query = "FROM ItemRateHdr WHERE itemId=:itemIdParam and status=1";
			hqlParamMap.put("itemIdParam", Long.valueOf(poItemId.trim()));
			List<ItemRateHdr> itemRateHdrList = itemRateHdrManager.getRecordsHQLRaw(query, hqlParamMap);
			
			SortedSet<ItemRateDtl> _ItemRateDtlList = new TreeSet<ItemRateDtl>();
			for (ItemRateHdr _ItemRateHdr : itemRateHdrList) {
				
				_ItemRateDtlList = _ItemRateHdr.getItemRateDtlList();
				
				for (ItemRateDtl _ItemRateDtl : _ItemRateDtlList) {
					if(_ItemRateDtl.getUomId().equals(_Item.getUOM())) {
						_Item.setItemRate(_ItemRateDtl.getBasicAmount());
						return _Item;
					}				
				}	
			}
			return _Item;
		}	
		return null; 
	}
    	
 public Float getItemRate(Long poItemUom,String poItemId,HttpServletRequest request) throws Exception {
	 
    	float itemRate=0f;
		if(poItemId != null && poItemUom != null && poItemId.trim().length() > 0) {
			
			Map<String, Object> hqlParamMap = new HashMap<String, Object>();			
			String query = "FROM ItemRateHdr WHERE itemId=:itemIdParam and status=1";
			hqlParamMap.put("itemIdParam", Long.valueOf(poItemId.trim()));
			List<ItemRateHdr> itemRateHdrList = itemRateHdrManager.getRecordsHQLRaw(query, hqlParamMap);
			
			SortedSet<ItemRateDtl> _ItemRateDtlList = new TreeSet<ItemRateDtl>();
			
			for (ItemRateHdr _ItemRateHdr : itemRateHdrList) {
				
				_ItemRateDtlList = _ItemRateHdr.getItemRateDtlList();
				
				for (ItemRateDtl _ItemRateDtl : _ItemRateDtlList) {
			
					if(_ItemRateDtl.getUomId().equals(poItemUom)) {
						
						itemRate=_ItemRateDtl.getBasicAmount();
						return Float.valueOf(Helper.getDynamicRoundDecVal(itemRate,2));
					}				
				}	
			}
			return Float.valueOf(Helper.getDynamicRoundDecVal(itemRate,2));
		}	
		return null; 
	}

 	public String[] getItemQtyRate(Long poItemUom,String poItemId,Integer qty ,HttpServletRequest request) throws Exception {
 		String[] returnvalue = new String[13];
	 
 		double itemRate=0.00,totAmt=0.00;
 		double basic=0d,fright=0d;
 		
 		if(poItemId != null && poItemUom != null  && qty != null
 				&& poItemId.trim().length() > 0) {
			
 			Map<String, Object> hqlParamMap = new HashMap<String, Object>();			
			String query = "FROM ItemRateHdr WHERE itemId=:itemIdParam and status=1";
			hqlParamMap.put("itemIdParam", Long.valueOf(poItemId.trim()));
			List<ItemRateHdr> itemRateHdrList = itemRateHdrManager.getRecordsHQLRaw(query, hqlParamMap);
			
			SortedSet<ItemRateDtl> _ItemRateDtlList = new TreeSet<ItemRateDtl>();
			SortedSet<ItemTaxDtl> _ItemTaxDtlList = new TreeSet<ItemTaxDtl>();
			
			for (ItemRateHdr _ItemRateHdr : itemRateHdrList) {
				
				_ItemRateDtlList = _ItemRateHdr.getItemRateDtlList();
				
				returnvalue[4] = "0";
				returnvalue[5] = "0";
				returnvalue[6] = "0";
				returnvalue[7] = "0";
				returnvalue[8] = "0";
				returnvalue[9] = "0";
				returnvalue[10] = "0";
				returnvalue[11] = "0";
				returnvalue[12] = "0";
				
				_ItemTaxDtlList = _ItemRateHdr.getItemTaxDtlList();
				List<ItemTaxDtl> _taxList = new ArrayList<ItemTaxDtl>(_ItemTaxDtlList);//set convert list using iteration
				for (ItemTaxDtl itemTaxDtl : _taxList) {
					
					if(itemTaxDtl.getTaxGroupId() == 1){
						returnvalue[4] = String.valueOf(Helper.getRoundedAmountValue(2,itemTaxDtl.getTaxObj().getTaxPer()));
						returnvalue[5] = String.valueOf(Helper.getRoundedAmountValue(2,itemTaxDtl.getTaxId()));
						
					}else if(itemTaxDtl.getTaxGroupId() == 2){
						returnvalue[6] = String.valueOf(Helper.getRoundedAmountValue(2,itemTaxDtl.getTaxObj().getTaxPer()));
						returnvalue[7] = String.valueOf(Helper.getRoundedAmountValue(2,itemTaxDtl.getTaxId()));
						
					}else if(itemTaxDtl.getTaxGroupId() == 3){
						returnvalue[8] = String.valueOf(Helper.getRoundedAmountValue(2,itemTaxDtl.getTaxObj().getTaxPer()));
						returnvalue[9] = String.valueOf(Helper.getRoundedAmountValue(2,itemTaxDtl.getTaxId()));
					}	
				}
				
				List<ItemRateDtl> _dtllist = new ArrayList<ItemRateDtl>(_ItemRateDtlList);//set convert list using iteration
				
				for( ItemRateDtl _ItemRateDtl : _dtllist){
			
					if(_ItemRateDtl.getUomId().equals(poItemUom)) {
						
						if(_ItemRateDtl.getMaxQty() >= qty){
							itemRate=_ItemRateDtl.getItemRate();
								basic = _ItemRateDtl.getBasicAmount();
							if(_ItemRateDtl.getFreightAmt() != null){
								fright = _ItemRateDtl.getFreightAmt();
							}
							if(_ItemRateDtl.getFrieghtPer() != null){
								returnvalue[11] = _ItemRateDtl.getFrieghtPer().toString();
							}
							if(_ItemRateDtl.getFreightType() != null){
								returnvalue[12] = _ItemRateDtl.getFreightType().toString();
							}
							
							totAmt =  basic * qty ;
							fright = fright * qty;
							
							returnvalue[0] = Helper.getRoundedAmountValue(2, totAmt) ;
							returnvalue[1] = String.valueOf(Helper.getRoundedAmountValue(2,itemRate));
							returnvalue[2] = String.valueOf(Helper.getRoundedAmountValue(2,basic));	
							returnvalue[3] = String.valueOf(Helper.getRoundedAmountValue(2,fright));
							
							return returnvalue;
						}
					}	
				}	
			}
		}	
		return null;
	}
 
 	 /**
 	  * 
 	  * @param request
 	  * @param response
 	  * @param _PurchaseOrderHdr
 	  * @return
 	  * @throws Exception
 	  */
 	 	public ModelAndView print(HttpServletRequest request,
 				HttpServletResponse response, PurchaseOrderHdr _PurchaseOrderHdr)throws Exception {
 			Map<String, Object> _Map = new HashMap<String, Object>();
 			ModelAndView _ModelAndView = null;
 			Connection _Connection = null;
 			PreparedStatement ps = null;
 			ResultSet rs = null;
 		
 			try {
 				clearAllError();

				_Connection = Helper.getReportConnection();
				StringBuilder fetchPO = new StringBuilder();
				
				PurchaseOrderHdr _PurchaseOrderHdr2=genericManager.get(PurchaseOrderHdr.class, _PurchaseOrderHdr.getPoId());
				Map<Long, String> taxNameMap = new HashMap<Long, String>();
				Map<Long, String> taxAmountMap = new HashMap<Long, String>();
				String poTaxQry = "SELECT * FROM purchase_order_taxes where po_hdr_id= "+_PurchaseOrderHdr2.getPoId();
				PreparedStatement poTaxPst = _Connection.prepareStatement(poTaxQry);
				ResultSet poTaxRst = poTaxPst.executeQuery();
				
				while(poTaxRst.next()){
					TaxMaster _tax = taxManager.get(TaxMaster.class,poTaxRst.getLong("tax_id"));
					if(poTaxRst.getDouble("tax_amount") >0){
						taxNameMap.put(poTaxRst.getLong("tax_id"), _tax.getTaxName());
						taxAmountMap.put(poTaxRst.getLong("tax_id"), poTaxRst.getString("tax_amount"));
					}
				}
				poTaxRst.close();
				poTaxPst.close();
				
				fetchPO.append("select  po.po_no as poNo,bm.branch_name as branch, bm.address1 as invoiceBranch,bm.address2 as branchaddress2," +
						" bm.city,bm.postal_code,sm.tin_no as supTinNo,c.city_name,sm.pincode,st.city as stCity,st.postal_code as stPos," +
						" po.total_amount as totAmount,po.no_items as noOfItems,sm.supplier_name as supplier, st.stock_area_name as DespatchTo," +
						" st.address1 as StockAddress , st.address2 as StockAddress2 ,po.tot_freight,DATE_FORMAT(po.po_date,'%d-%b-%Y') as poDate," +
						" sm.address1 as supplierAddress ,sm.address2 as supplierAddress2 ,com.tin_no as CompanyTinNo,po.tot_disc_amt," +
						" com.cst_no as companyCstNo,po.tot_exceis_duty, po.tot_cst, po.tot_vat,po.tot_vat2,po.round_off as roundAmt,po.sub_total as subTot " +
						" FROM purchase_order_hdr po ,branch_master bm , supplier_master sm, stock_area st ,company_master com,city_master c" +
						" where bm.branch_id=po.billing_id and com.company_id=po.company_id and c.city_id=sm.city_id and " +
						" po.supplier_id=sm.supplier_id and st.stock_area_id=po.shipping_id and po.po_id=?");

				ps = _Connection.prepareStatement(fetchPO.toString());	

				if(null != _PurchaseOrderHdr.getPoId()){
					ps.setLong(1,_PurchaseOrderHdr.getPoId());
				}
				
				rs = ps.executeQuery();
				String comCstNo=null;
				String comTinNo=null;
				String supTinNo=null;
				String amountInWords=null;
				String roundOf=null;
				String subTotal=null;
				
				PurchaseOrderHdrReportBean _RepBean = null;
				AmountConvert _AmountConvert = new AmountConvert();
				List<PurchaseOrderHdrReportBean> purchaseList = new ArrayList<PurchaseOrderHdrReportBean>();
					if (rs.next()) {
						
						_RepBean = new PurchaseOrderHdrReportBean();
						_RepBean.setPo("PURCHASE ORDER");
						_RepBean.setBranchName(rs.getString("branch"));
						_RepBean.setBranchAddress(rs.getString("invoiceBranch")+" "+rs.getString("branchaddress2")+" "+System.getProperty("line.separator")+
								rs.getString("bm.city")+"-"+rs.getString("bm.postal_code"));
						_RepBean.setSupplierName(rs.getString("supplier"));
						_RepBean.setSupplierAddress("");
						if(rs.getString("supplierAddress") != null && rs.getString("supplierAddress") != ""){
							_RepBean.setSupplierAddress(rs.getString("supplierAddress"));
						}
						if(rs.getString("supplierAddress2") != null && rs.getString("supplierAddress2") !=""){
							_RepBean.setSupplierAddress(_RepBean.getSupplierAddress()+" "+rs.getString("supplierAddress2"));
						}
						if(rs.getString("city_name") != null && rs.getString("city_name") !=""){
							_RepBean.setSupplierAddress(_RepBean.getSupplierAddress()+" "+System.getProperty("line.separator")+rs.getString("city_name"));
						}
						if(rs.getString("sm.pincode") != null && rs.getString("sm.pincode") !="")
						{
							_RepBean.setSupplierAddress(_RepBean.getSupplierAddress()+"-"+rs.getString("sm.pincode"));
						}
						_RepBean.setDespatchTo(rs.getString("DespatchTo"));
						_RepBean.setDespatchAddress(rs.getString("StockAddress")+" "+rs.getString("StockAddress2")+" ");
						if(rs.getString("stCity") != null && rs.getString("stCity") !="")
						{
							_RepBean.setDespatchAddress(_RepBean.getDespatchAddress()+" "+System.getProperty("line.separator")+rs.getString("stCity"));
						}
						if(rs.getString("stPos") != null && rs.getString("stPos") != ""){
							_RepBean.setDespatchAddress(_RepBean.getDespatchAddress()+"-"+rs.getString("stPos"));
						}
						 supTinNo= rs.getString("supTinNo");
						 comTinNo=rs.getString("CompanyTinNo");
						 roundOf= rs.getString("roundAmt");
						 subTotal= rs.getString("subTot");
					 	 amountInWords= " Amount chargeable(in words)"+System.getProperty("line.separator")+" INDIA RUPEES"+" "+_AmountConvert.inWords
					 	 	(Helper.getRoundedValue(rs.getDouble("totAmount"))).concat(" Only");
					 	_RepBean.setPoNo(rs.getString("poNo"));
						_RepBean.setPoDateStr(rs.getString("poDate"));
						_RepBean.setSupRefNo(_PurchaseOrderHdr.getSupplierRef());
						_RepBean.setOtherRef(_PurchaseOrderHdr.getOtherRef());
						_RepBean.setDespetchTrough(_PurchaseOrderHdr.getDispatchMode());
						_RepBean.setDestination(_PurchaseOrderHdr.getPoDistination());
						_RepBean.setTermsOfDelivery(_PurchaseOrderHdr.getDeliveryTerms());
						_RepBean.setTermOfPayment(_PurchaseOrderHdr.getPaymentTerms());
						comCstNo=rs.getString("companyCstNo");
						_RepBean.setTotExceiseDuty(rs.getString("tot_exceis_duty"));
						_RepBean.setTotCst(rs.getString("tot_cst"));
						_RepBean.setTotVat(rs.getString("tot_vat"));
						_RepBean.setTotVat2(rs.getString("tot_vat2"));
						_RepBean.setTotAmount(rs.getDouble("totAmount"));
						_RepBean.setNoOfItems(rs.getInt("noOfItems"));
						_RepBean.setTotFreightAmt(rs.getString("tot_freight"));
						_RepBean.setTotDiscAmt(rs.getString("tot_disc_amt"));
					}
					rs.close();
					ps.close();
					
					PreparedStatement poDtlPst = null;
					ResultSet poDtlRst = null;
					StringBuilder poDtlQyy =new StringBuilder();
					poDtlQyy.append("select im.item_display_name as Description,podtl.po_order_qty as Quantity," +
							"DATE_FORMAT(podtl.due_dt,'%d-%b-%Y') as DueOn,podtl.basic, " +
							" uom.uom_name as per,podtl.po_item_rate as Rate,podtl.po_item_amount as Amount, " +
							" podtl.excies_duty, podtl.cst, podtl.vat,podtl.vat2 " +
							" from purchase_order_dtl podtl,item_master im, " +
							" uom_master uom,purchase_order_hdr poHdr " +
							" where podtl.po_item_id=im.item_id and poHdr.po_id=podtl.po_hdr_id and " +
							" uom.uom_id=podtl.po_item_uom and podtl.po_hdr_id=?");
					
					poDtlPst = _Connection.prepareStatement(poDtlQyy.toString());	

					if(null != _PurchaseOrderHdr.getPoId()){
						poDtlPst.setLong(1,_PurchaseOrderHdr.getPoId());
					}
					
					poDtlRst = poDtlPst.executeQuery();
					int r=1;
					Double totQty=0.00;
					Double totAmt=0.00;
					PurchaseOrderDtlReportBean _RepBeanDtl =null;
					List<PurchaseOrderDtlReportBean> poDtlList = new ArrayList<PurchaseOrderDtlReportBean>();
					while (poDtlRst.next()) {
						
						_RepBeanDtl= new PurchaseOrderDtlReportBean();
						_RepBeanDtl.setSno(r);
						r++;
						_RepBeanDtl.setDescription(poDtlRst.getString("Description"));
						_RepBeanDtl.setDueOnDateStr(poDtlRst.getString("DueOn"));
						_RepBeanDtl.setQuantity(poDtlRst.getString("Quantity"));
						_RepBeanDtl.setRate(poDtlRst.getDouble("Rate"));
						_RepBeanDtl.setBasic(poDtlRst.getDouble("basic"));
						_RepBeanDtl.setPer(poDtlRst.getString("per"));
						_RepBeanDtl.setAmount(poDtlRst.getDouble("Amount"));
						_RepBeanDtl.setExceiseDuty(poDtlRst.getDouble("excies_duty"));
						_RepBeanDtl.setCst(poDtlRst.getDouble("cst"));
						_RepBeanDtl.setVat(poDtlRst.getDouble("vat"));
						_RepBeanDtl.setVat2(poDtlRst.getDouble("vat2"));
						totQty +=poDtlRst.getDouble("Quantity");
						totAmt +=poDtlRst.getDouble("Amount");
						
						_RepBeanDtl.setComCstNo(comCstNo);
						_RepBeanDtl.setComTinNo(comTinNo);
						_RepBeanDtl.setAmtWords(amountInWords);
						_RepBeanDtl.setSupTinNo(supTinNo);
						_RepBeanDtl.setTotalQty(totQty);
						_RepBeanDtl.setTotalAmount(totAmt);
						_RepBeanDtl.setFinalAmount(_RepBean.getTotAmount());
						_RepBeanDtl.setNoOfitems(_RepBean.getNoOfItems());
						_RepBeanDtl.setRoundOf(roundOf);
						_RepBeanDtl.setSubTotal(subTotal);
						
						for(Long key :taxNameMap.keySet() ){
							if(_RepBeanDtl.getHeadName() != null){
								_RepBeanDtl.setHeadName(_RepBeanDtl.getHeadName()+"\n"+taxNameMap.get(key));
							}else{
								_RepBeanDtl.setHeadName(taxNameMap.get(key));
							}
							
						}
						for(Long key2 : taxAmountMap.keySet()){
							if(_RepBeanDtl.getTotCstt() != null){
								_RepBeanDtl.setTotCstt(_RepBeanDtl.getTotCstt()+"\n"+taxAmountMap.get(key2).toString());
							}else{
								_RepBeanDtl.setTotCstt(taxAmountMap.get(key2).toString());
							}
						}
						if (null != _RepBean.getTotFreightAmt() && Double.valueOf(_RepBean.getTotFreightAmt()) >0){
							if(_RepBeanDtl.getTotCstt() != null){
								_RepBeanDtl.setTotCstt(_RepBeanDtl.getTotCstt()+"\n"+_RepBean.getTotFreightAmt().toString());
								_RepBeanDtl.setHeadName(_RepBeanDtl.getHeadName()+"\n"+"Freight Amount");
							}else{
								_RepBeanDtl.setTotCstt(_RepBean.getTotFreightAmt().toString());
								_RepBeanDtl.setHeadName("Freight Amount");
							}
						}
						if (null != _RepBean.getTotDiscAmt() && Double.valueOf(_RepBean.getTotDiscAmt()) >0){
							if(_RepBeanDtl.getTotCstt() != null){
								_RepBeanDtl.setTotCstt(_RepBeanDtl.getTotCstt()+"\n"+_RepBean.getTotDiscAmt().toString());
								_RepBeanDtl.setHeadName(_RepBeanDtl.getHeadName()+"\n"+"Discount Amount");
							}else{
								_RepBeanDtl.setTotCstt(_RepBean.getTotDiscAmt().toString());
								_RepBeanDtl.setHeadName("Discount Amount");
							}
						}
						poDtlList.add(_RepBeanDtl);
					}
			
					poDtlRst.close();
					poDtlPst.close();
					
					_RepBean.setPoDtlList(poDtlList);
					purchaseList.add(_RepBean);
										
				HashMap<String, Object> conditionsMap = new HashMap<String, Object>();
				conditionsMap.put("TITLE", _RepBean.getPo());
				request.setAttribute("purchaseList", purchaseList);
				
				if (!BaseJasperReport.callReport(request, response,
						conditionsMap, "PurchaseOrderReport").isEmpty()) {
					_Map.put("reportSuccessMsg", "Records");
				} else {
					addErrorMessage(Helper.getDynamicMessage("Common.norecord",null));
				}
 				
 				if (null != _Connection && !_Connection.isClosed()) {
 					Helper.closeConnection(_Connection);
 				}
 				
 				getDefaultValues(_Map,request);
 				 _Map.put("showPrintButton", Boolean.TRUE);
 				_Map.put("isAutoGen", Boolean.FALSE);
 				reCreateGrid(_Map, request,_PurchaseOrderHdr2.getPurchaseOrderDtlList(),_PurchaseOrderHdr2.getPoTaxDtlList());
 				
 				BindException _BindException = new BindException(_PurchaseOrderHdr,getCommandName(_PurchaseOrderHdr));
 				_ModelAndView = getModelViewObject("PurchaseOrder.jsp", _Map,request,response);	
 				_ModelAndView.addAllObjects(_BindException.getModel());
 			} catch (Exception e) {
 				if (_Connection != null && !_Connection.isClosed()) {
 					Helper.closeConnection(_Connection);
 				}
 				_log.error(e.getMessage());
 				throw e;
 			}
 			return _ModelAndView;
 		}
    
  /**
   * Method getDefaultValuesO
   * @param _Map
   * @param request
   * @throws Exception
   */
	
	private void getDefaultValues(Map<String, Object> _Map,	HttpServletRequest request) throws Exception {		
		_Map.put("poType",Helper.getKeyList("po_type", null,null));
		
		List<LabelValue> supplierList=masterManager.getSupplierList();
		Helper.getFirstElement(supplierList, "C");
		_Map.put("supplierList",supplierList);
		
		List<LabelValue> uomList=masterManager.getUomList();
		Helper.getFirstElement(uomList, "C");
		_Map.put("uomList",uomList);
		
		List<LabelValue> branchList=masterManager.getBranchList();
		Helper.getFirstElement(branchList, "C");
		_Map.put("branchList",branchList);
		
		List<LabelValue> stockAreaList=masterManager.stockAreaList(fetchCompanyID(request));
		Helper.getFirstElement(stockAreaList, "C");
		_Map.put("stockAreaList",stockAreaList);
		
		_Map.put("vatTypeList",Helper.getKeyList("vat_type", null,null));
		_Map.put("cstTypeList",Helper.getKeyList("vat_type", null,null));
		_Map.put("frieghtTypeList",Helper.getKeyList("deduct_type", null,null));
		_Map.put("discountTypeList",Helper.getKeyList("deduct_type", null,null));
	}
	
	public void reCreateGrid(Map<String, Object> _Map,HttpServletRequest request,
			SortedSet<PurchaseOrderDtl> purchDtlDBList,SortedSet<PurchaseOrderTax> purchTaxDBList) throws Exception {

		SortedSet<PurchaseOrderDtl> purchaseDtlList = new TreeSet<PurchaseOrderDtl>();
		PurchaseOrderDtl _purchaseDtl = null;

		if (null == purchDtlDBList) {

			for (int i = 0; i < GRID_DEFAULT_ROWS; i++) {
				_purchaseDtl = new PurchaseOrderDtl();
				_purchaseDtl.setDueDtStr(Helper.getCurrentDateString());
				purchaseDtlList.add(_purchaseDtl);
			}
		} else {
			
			for (PurchaseOrderDtl purchaseOrderDtl : purchDtlDBList) {
				if (purchaseOrderDtl.getPoDtlid() != null) {
					purchaseOrderDtl.setDueDtStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
							purchaseOrderDtl.getDueDt()));
				}
			
				PurchaseReqHdr _prh = new PurchaseReqHdr();
				if (purchaseOrderDtl.getPrHdrId() != null) {
					_prh = purchaseRequestManager.get(PurchaseReqHdr.class,
							purchaseOrderDtl.getPrHdrId());
					purchaseOrderDtl.setPrNo(_prh.getPrNo());
				}
				purchaseDtlList.add(purchaseOrderDtl);
			}
		}
		_Map.put("purchaseDtlList", purchaseDtlList);
		_Map.put("purchaseDtlListSize", purchaseDtlList.size());

		List<TaxMaster> taxMasterList = masterManager.getTaxMasterList();

		Map<Long, Double> taxAmountMap = new HashMap<Long, Double>();
		SortedSet<PurchaseOrderTax> poTaxDtlList = new TreeSet<PurchaseOrderTax>();
		PurchaseOrderTax _poTaxDtl = new PurchaseOrderTax();

		if (null != purchTaxDBList) {

			for (PurchaseOrderTax _potax : purchTaxDBList) {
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
		} else {
			for (TaxMaster taxMaster : taxMasterList) {
				_poTaxDtl = new PurchaseOrderTax();
				_poTaxDtl.setTaxId(taxMaster.getTaxId());
				_poTaxDtl.setTaxAmount(0.00);
				_poTaxDtl.setTaxName(taxMaster.getTaxName());

				poTaxDtlList.add(_poTaxDtl);
			}
		}
		
		_Map.put("poTaxDtlList", poTaxDtlList);
		_Map.put("poTaxDtlListSize", poTaxDtlList.size());
	}

	/**
	 * Manager return
	 * @return
	 */
	
	public GenericManager<PurchaseOrderHdr, Long> getGenericManager() {
		return genericManager;
	}
	
	public void setGenericManager(GenericManager<PurchaseOrderHdr, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		PurchaseOrderController.masterManager = masterManager;
	}

	public static GenericManager<Item, Long> getItemManager() {
		return itemManager;
	}

	public static void setItemManager(GenericManager<Item, Long> itemManager) {
		PurchaseOrderController.itemManager = itemManager;
	}

	public PurchaseBO getPurchaseManager() {
		return purchaseManager;
	}

	public void setPurchaseManager(PurchaseBO purchaseManager) {
		this.purchaseManager = purchaseManager;
	}

	public GenericManager<PurchaseReqHdr, Long> getPurchaseRequestManager() {
		return purchaseRequestManager;
	}

	public void setPurchaseRequestManager(
			GenericManager<PurchaseReqHdr, Long> purchaseRequestManager) {
		this.purchaseRequestManager = purchaseRequestManager;
	}

	public static GenericManager<ItemRateHdr, Long> getItemRateHdrManager() {
		return itemRateHdrManager;
	}

	public static void setItemRateHdrManager(
			GenericManager<ItemRateHdr, Long> itemRateHdrManager) {
		PurchaseOrderController.itemRateHdrManager = itemRateHdrManager;
	}

	public static GenericManager<TaxMaster, Long> getTaxManager() {
		return taxManager;
	}

	public static void setTaxManager(GenericManager<TaxMaster, Long> taxManager) {
		PurchaseOrderController.taxManager = taxManager;
	}
}
