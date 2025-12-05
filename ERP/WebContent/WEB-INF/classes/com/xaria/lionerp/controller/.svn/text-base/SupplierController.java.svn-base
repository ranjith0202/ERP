package com.xaria.lionerp.controller;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.Supplier;
import com.xaria.lionerp.validator.SupplierValidator;

/**
 * 
 * @author Inba
 */

public class SupplierController extends BaseController {
	protected GenericManager<Supplier, Long> genericManager;
	private ServicesBO serviceManager;
	protected static MasterBO masterManager;
	protected static Logger _log = Logger.getLogger(SupplierController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			Supplier _Supplier = new Supplier();
			_Supplier.setStatus(1);
			_Supplier.setCompanyId(1l);
			_Supplier.setSupplierCode("Auto Number");
			_Map.put("isAutoGen", Boolean.TRUE);
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_Supplier);
			BindException _BindException = new BindException(_Supplier,
					getCommandName(_Supplier));
			_ModelAndView = getModelViewObject("Supplier.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		
		return _ModelAndView;
	}
	/**
	 * 
	 * @param countryId
	 * @return
	 * @throws Exception
	 */
	 public List<LabelValue> getState(String countryId) throws Exception {	
			
			if(countryId != null && countryId.trim().length() > 0) {
				
				List<LabelValue> stateList = masterManager.getCurStateList(Long.valueOf(countryId));
				Helper.getFirstElement(stateList, "C");
				return stateList;
		}	
			
		return null; 
	}
	 
	 public List<LabelValue> getCity(String stateId) throws Exception {	
			
			if(stateId != null && stateId.trim().length() > 0) {
				
				List<LabelValue> cityList = masterManager.getCityList(Long.valueOf(stateId));
				Helper.getFirstElement(cityList, "C");
				return cityList;
		}	
			
		return null; 
	}
	 
	/**
    * Method save
    * @param request
    * @param response
    * @param _Branch
    * @return
    * @throws Exception
    */	
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,
			Supplier _Supplier) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();		
		String succMsg = "",duplMsg = "",errorMsgCode="" ;
		try {
			clearAllError();
			boolean duplicateFlag = Boolean.FALSE;
			RecordModifier _Modifier = new RecordModifier();
			
			
			// Server side validation - Begins 
			BindException genricErrors = bindObject(request, _Supplier,new SupplierValidator());
  	
			if (genricErrors.hasErrors()) { 
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map,request,_Supplier);
				_ModelAndView = getModelViewObject("Supplier.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());
				
				return _ModelAndView;
			} 
			 //Server side validation - Ends 
			
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("supplierCode");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_Supplier.getSupplierCode());
			_Supplier.setCompanyId(1l);

			if (_Supplier.getSupplierId() == null) {
				
				//Call Method - isDuplicateRecord for checking the duplicate of the Branch Code
				duplicateFlag = genericManager.isDuplicateRecord("Supplier",
						columnNames, valuesList, null, null);
				duplMsg = _Supplier.getSupplierCode();
				errorMsgCode = "Supplier.duplicate";

				if (!duplicateFlag) {
					columnNames = new ArrayList<String>();
					columnNames.add("supplierName");
					valuesList = new ArrayList<String>();
					valuesList.add(_Supplier.getSupplierName());

					//Call Method - isDuplicateRecord for checking the duplicate of the Branch Name
					duplicateFlag = genericManager.isDuplicateRecord("Supplier", 
							columnNames, valuesList, null,null);
					duplMsg = _Supplier.getSupplierName();
					errorMsgCode = "Supplier.nameDuplicate";
					
					//Call Method - isDuplicateRecord for checking the duplicate of the Bank Branch Code
					
				}
				
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_Supplier.setRecordModifier(_Modifier);
				succMsg = "Supplier.save";
			} else {
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("supplierId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_Supplier.getSupplierId().toString());

				//Call Method - isDuplicateRecord for checking the duplicate of the Branch Code
				duplicateFlag = genericManager.isDuplicateRecord("Supplier",
						columnNames, valuesList,idColumnNames, idValuesList);
				duplMsg = _Supplier.getSupplierCode();
				errorMsgCode = "Supplier.codeDuplicate";

				if (!duplicateFlag) {
					columnNames = new ArrayList<String>();
					columnNames.add("supplierName");
					valuesList = new ArrayList<String>();
					valuesList.add(_Supplier.getSupplierName());

					//Call Method - isDuplicateRecord for checking the duplicate of the Branch Name
					duplicateFlag = genericManager.isDuplicateRecord("Supplier", 
							columnNames, valuesList,idColumnNames, idValuesList);
					duplMsg = _Supplier.getSupplierName();
					errorMsgCode = "Supplier.nameDuplicate";
					
					
					//Call Method - isDuplicateRecord for checking the duplicate of the Bank Branch Code
					
				}				
				
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_Supplier.setRecordModifier(_Modifier);
				succMsg = "Supplier.update";
				_Supplier.setCompanyId(1L);
			}

			if (duplicateFlag) {
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] {duplMsg}));
			} else {
				_Supplier.setCompanyId(1L);
				Long branchId=fetchHomeBranchID(request);
				Long finYearId=fetchFinancialID(request);
				serviceManager.saveSupplier(_Supplier,branchId,finYearId);
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
						new String[] { _Supplier.getSupplierName().trim() }));
				_Supplier=new Supplier();
				_Supplier.setSupplierCode("Auto Number");
				_Map.put("isAutoGen", Boolean.TRUE);
				_Supplier.setCompanyId(1L);
				_Supplier.setStatus(1);	
				
			}
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_Supplier);
			BindException _BindException = new BindException(_Supplier,
					getCommandName(_Supplier));
			_ModelAndView = getModelViewObject("Supplier.jsp", _Map,request,response);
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
     * @param _bank
     * @return
     * @throws Exception
     */
    
    public ModelAndView editSupplierMethod(HttpServletRequest request,HttpServletResponse response,
    		Supplier _Supplier) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			//Call HB Method - for get Bank
			_Supplier = genericManager.get(Supplier.class,_Supplier.getSupplierId()); 
			//Call method - for getDefaultValues	
			
			getDefaultValues(_Map,request,_Supplier);
			List<LabelValue> stateList = getState(String.valueOf(_Supplier.getCountry()));
	   		_Map.put("stateList",stateList);
	   		List<LabelValue> cityList = getCity(String.valueOf(_Supplier.getState()));
	   		_Map.put("cityList",cityList);
			BindException _BindException = new BindException(_Supplier,
						getCommandName(_Supplier));
			_ModelAndView = getModelViewObject("Supplier.jsp", _Map,request,response);	
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	}
    
    
    
    
  /**
   * Method getDefaultValues
   * @param _Map
   * @param request
   * @throws Exception
   */
	
	private void getDefaultValues(Map<String, Object> _Map,	HttpServletRequest request,
			Supplier _Supplier) throws Exception {		
		_Map.put("statusList", Helper.getKeyList("common_status", null, null)); 
		
		List<LabelValue> countryList = masterManager.getCountryList();
		Helper.getFirstElement(countryList, "null");
		_Map.put("countryList", countryList);
		
		List<LabelValue> stateList = masterManager.getCurStateList(_Supplier.getSupplierId());
		Helper.getFirstElement(stateList, "C");
		_Map.put("stateList", stateList);
		
		List<LabelValue> currencyList = masterManager.getCurrencyList();
		Helper.getFirstElement(currencyList, null);
		_Map.put("defList", currencyList);
		
		List<LabelValue> cityList = masterManager.getCityList(_Supplier.getSupplierId());
		Helper.getFirstElement(cityList, "C");
		_Map.put("cityList", cityList);

	}

	public GenericManager<Supplier, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<Supplier, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		SupplierController.masterManager = masterManager;
	}
	
	
}
