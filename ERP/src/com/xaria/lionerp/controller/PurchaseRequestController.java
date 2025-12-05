package com.xaria.lionerp.controller;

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
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.XtObjectFactory;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.PurchaseReqDtl;
import com.xaria.lionerp.model.PurchaseReqHdr;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.Uom;



/**
 * 
 * @author Thamizh J
 */

public class PurchaseRequestController extends BaseController {
	protected GenericManager<PurchaseReqHdr, Long> genericManager;
	protected GenericManager<Uom, Long> uomManager; 
	protected static GenericManager<Item, Long> itemManager;
	protected GenericManager<PurchaseReqDtl, Long> purDtlManager;
	protected static MasterBO masterManager;
	private ServicesBO serviceManager;	
	int decimalPart = 2;
	protected static Logger _log = Logger.getLogger(PurchaseRequestController.class);	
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
			PurchaseReqHdr _PurchaseReqHdr = new PurchaseReqHdr();
			String currDateStr = Helper.getCurrentDateString();	
			_PurchaseReqHdr.setPrDateStr(currDateStr);
			
			_PurchaseReqHdr.setBranchId(Helper.getUserBranchId(request));
			_PurchaseReqHdr.setPrNo("Auto Number");
			_Map.put("isAutoGen", Boolean.TRUE);
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			reCreateGrid(_Map, request,null,_PurchaseReqHdr);
			
			BindException _BindException = new BindException(_PurchaseReqHdr,
					getCommandName(_PurchaseReqHdr));
			_ModelAndView = getModelViewObject("PurchaseRequest.jsp", _Map,request,response);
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
	
	public ModelAndView closePR(HttpServletRequest request,HttpServletResponse response,
			PurchaseReqHdr _PurchaseReqHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();	
		String succMsg = "";
		try {
			clearAllError();
			
			RecordModifier _Modifier = new RecordModifier();
			Timestamp curTime = new Timestamp(System.currentTimeMillis());
			
			_Modifier.setModifiedBy(fetchUserID(request));
			_Modifier.setModifiedTime(curTime);
			succMsg="PurchaseRequest.Close";
			
			_PurchaseReqHdr.setRecordModifier(_Modifier);
			
			//Call Method - for Closing _PurchaseRequestHdr
    		Boolean isSuccess = serviceManager.updatePrRequest(_PurchaseReqHdr,request);
			
			_Map = new HashMap<String, Object>();
			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
					 new String[]{_PurchaseReqHdr.getPrNo()}));
			
			_PurchaseReqHdr = new PurchaseReqHdr();
			reCreateGrid(_Map, request,null,_PurchaseReqHdr);

			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_PurchaseReqHdr,
					getCommandName(_PurchaseReqHdr));
			_ModelAndView = getModelViewObject("PurchaseRequest.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		
		return _ModelAndView;
	}
	
	
	public ModelAndView editPurchaseReqMethod(HttpServletRequest request,HttpServletResponse response,
			PurchaseReqHdr _PurchaseReqHdr) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			//Call Edit Method - for get HDr Id
    		_PurchaseReqHdr = genericManager.get(PurchaseReqHdr.class,_PurchaseReqHdr.getPrId()); 
    		
    		_PurchaseReqHdr.setPrDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
    				_PurchaseReqHdr.getPrDate())); 
			
			//Call method - for getDefaultValues	
			getDefaultValues(_Map,request);
			reCreateGrid(_Map, request,_PurchaseReqHdr.getPurchaseReqDtlList(),_PurchaseReqHdr);
			
			BindException _BindException = new BindException(_PurchaseReqHdr,
						getCommandName(_PurchaseReqHdr));
			_ModelAndView = getModelViewObject("PurchaseRequest.jsp", _Map,request,response);	
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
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
			PurchaseReqHdr _PurchaseReqHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();	
		String succMsg = "";
		try {
			clearAllError();
			
			
			int size = Integer.valueOf(request.getParameter("totalRowCount"));
    		XtObjectFactory _Factory = new XtObjectFactory();
    		List<String> gridErrorList = new ArrayList<String>();
    		List<Object> objectArrayList =_Factory.
    		createObjects("com.xaria.lionerp.model.PurchaseReqDtl",request, 0, size, gridErrorList);
			
    		
    		SortedSet<PurchaseReqDtl> prDtlList = new TreeSet<PurchaseReqDtl>();
    		PurchaseReqDtl _PurchaseReqDtl = null;
    		
    		for (Object object : objectArrayList) {
    			_PurchaseReqDtl= (PurchaseReqDtl)object;
    			
    			_PurchaseReqDtl.setPrRequiredDate((Helper.getDateFromString(DateFormat.DB_DATE_FORMAT, 
    						_PurchaseReqDtl.getPrRequiredDateStr())));
    			_PurchaseReqDtl.setPrItemStatus('N');
    			_PurchaseReqDtl.setPrOrderQty(0.00);
    			prDtlList.add(_PurchaseReqDtl);
    		}
			
    		_PurchaseReqHdr.setPurchaseReqDtlList(prDtlList);
    		
			/*
			 Validation - for server side - Begins 
			BindException genricErrors = bindObject(request, _PurchaseReqHdr,
					new PurchaseRequestValidator());
			Boolean hdrHasError = Boolean.FALSE;
			Boolean gridHasError = Boolean.FALSE;
			
			//Call Methods - For validating - AutoNumber,Financial Year & validateHdr
			if ( !genricErrors.hasErrors()){
				
				if(_PurchaseReqHdr.getPrId() == null) {
					XTValidation.refNoCheck(genricErrors,"prNo",
							_PurchaseReqHdr.getPrNo(),request,true);
				}
				XTValidation.finYearDateCheck(genricErrors,"prDateStr",
						_PurchaseReqHdr.getPrDateStr(),request);
				
				hdrHasError = XTPurchaseRequestValidation.validateHdr(_PurchaseReqHdr,
						genricErrors, decimalPart);
			}
			
			//Call Method - for validateGrid
			gridHasError = XTPurchaseRequestValidation.validateGrid(_PurchaseReqHdr,
					decimalPart);
			
			if (genricErrors.hasErrors() || hdrHasError || gridHasError) {
				
				System.out.println("Grid Sixe------->"+prDtlList.size());
				
				if(prDtlList.size() < 1){
					addErrorMessage(Helper.getStaticMessage("Common.GridRowErrorMsg"));
				} else {
					addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				} 
				
				//Call Methods - getDefaultValues,reCreateGrid,fetchCurrencyFraction
				getDefaultValues(_Map, request);
				reCreateGrid(_Map, request, _PurchaseReqHdr.getPurchaseReqDtlList());
				_ModelAndView = getModelViewObject("PurchaseRequest.jsp", _Map,request,response);	
				_ModelAndView.addAllObjects(genricErrors.getModel());
				return _ModelAndView;
			}*/
			
			
			_PurchaseReqHdr.setPrDate(Helper.getDateParameter(_PurchaseReqHdr.getPrDateStr()));
			_PurchaseReqHdr.setCompanyId(fetchCompanyID(request));	
			_PurchaseReqHdr.setFinYearId(fetchFinancialID(request));
			//_PurchaseReqHdr.setBranchId(fetchHomeBranchID(request));
		
			RecordModifier _Modifier = new RecordModifier();
			Timestamp curTime = new Timestamp(System.currentTimeMillis());
			
			if(_PurchaseReqHdr.getPrId() == null) {
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(curTime);	
			
				succMsg="PurchaseRequest.Save";
			} else {
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(curTime);
				succMsg="PurchaseRequest.Update";
			}
			_PurchaseReqHdr.setRecordModifier(_Modifier);

			
			
			//Call Method - for savePrRequest _PurchaseRequestHdr
    		Boolean isSuccess = serviceManager.savePrRequest(_PurchaseReqHdr,request);
			
    		if(isSuccess){
    			_Map = new HashMap<String, Object>();
    			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
    					 new String[]{_PurchaseReqHdr.getPrNo()}));
    			
    			_PurchaseReqHdr = new PurchaseReqHdr();
    			reCreateGrid(_Map, request,null,_PurchaseReqHdr);
    		}else{
    			addErrorMessage(Helper.getStaticMessage("PurchaseRequest.ErrorOnSave"));
    		}
    		_PurchaseReqHdr.setPrNo("Auto Number");
			_Map.put("isAutoGen", Boolean.TRUE);
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_PurchaseReqHdr,
					getCommandName(_PurchaseReqHdr));
			_ModelAndView = getModelViewObject("PurchaseRequest.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		
		return _ModelAndView;
	}
	
	 public Item getItemCode(String prItemId,HttpServletRequest request) throws Exception {	
			
			if(prItemId != null && prItemId.trim().length() > 0) {
				
				Item _Item = itemManager.get(Item.class,Long.valueOf(prItemId.trim()));
				
				return _Item;
			}	
			
			return null; 
		}
	
	
	public void reCreateGrid(Map<String, Object> _Map,HttpServletRequest request,
			SortedSet<PurchaseReqDtl> PurchReqDtlList,PurchaseReqHdr purchaseReqHdr) throws Exception {
		
		SortedSet<PurchaseReqDtl> gridDetlList = new TreeSet<PurchaseReqDtl>();
		PurchaseReqDtl _PurchaseReqDtl = null;
		
		if (null == PurchReqDtlList) {
			
			String userShortName = Helper.getUserShortName(request);
			String currDateStr = Helper.getCurrentDateString();
			
			for (int i = 0; i < GRID_DEFAULT_ROWS; i++) {
				_PurchaseReqDtl = new PurchaseReqDtl();
			//	_PurchaseReqDtl.setPrItemRequestBy(userShortName);
				_PurchaseReqDtl.setPrRequiredDateStr(currDateStr);
				gridDetlList.add(_PurchaseReqDtl);
			}
			
		} else {
			
			Double totalOrderedQty = 0.0;
			
			for (PurchaseReqDtl purchaseOrderDtl : PurchReqDtlList) {
				
				if(null != purchaseOrderDtl.getPrItemId() ){
					Item item = itemManager.get(Item.class, purchaseOrderDtl.getPrItemId());
					purchaseOrderDtl.setPrItemId(item.getItemId());
					purchaseOrderDtl.setItemCode(item.getItemCode());
					purchaseOrderDtl.setItemName(item.getItemName());
					purchaseOrderDtl.setItemObj(item);
					
					totalOrderedQty = totalOrderedQty + purchaseOrderDtl.getPrOrderQty();
				}
				
				purchaseOrderDtl.setPrRequiredDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
						purchaseOrderDtl.getPrRequiredDate()));
				gridDetlList.add(purchaseOrderDtl);
			}
			purchaseReqHdr.setTotalOrderedQty(totalOrderedQty);
		}
		
		_Map.put("gridDetlList", gridDetlList);
		_Map.put("gridDetlListSize", gridDetlList.size());
		
	}
	
  /**
   * Method getDefaultValues
   * @param _Map
   * @param request
   * @throws Exception
   */
	
	private void getDefaultValues(Map<String, Object> _Map,	HttpServletRequest request) throws Exception {		
		
		List<LabelValue> departmentList = masterManager.getDepartmentList();
		Helper.getFirstElement(departmentList, "C");
		_Map.put("departmentList", departmentList);	
		
		List<LabelValue> branchList = masterManager.getBranchList();
		Helper.getFirstElement(branchList, "C");
		_Map.put("branchList", branchList);	
		
		//Call Method - uomList
		List<LabelValue> uomList = masterManager.getUomList();
		Helper.getFirstElement(uomList, "C");
		_Map.put("uomList",uomList); 
		
	}
	


	public GenericManager<PurchaseReqHdr, Long> getGenericManager() {
		return genericManager;
	}
	
	public void setGenericManager(
			GenericManager<PurchaseReqHdr, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		PurchaseRequestController.masterManager = masterManager;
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
		PurchaseRequestController.itemManager = itemManager;
	}



	public GenericManager<PurchaseReqDtl, Long> getPurDtlManager() {
		return purDtlManager;
	}



	public void setPurDtlManager(GenericManager<PurchaseReqDtl, Long> purDtlManager) {
		this.purDtlManager = purDtlManager;
	}



	public GenericManager<Uom, Long> getUomManager() {
		return uomManager;
	}



	public void setUomManager(GenericManager<Uom, Long> uomManager) {
		this.uomManager = uomManager;
	}

	
}
