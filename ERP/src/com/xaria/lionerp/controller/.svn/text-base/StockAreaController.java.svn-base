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
import com.xaria.lionerp.model.StockArea;
import com.xaria.lionerp.validator.StockAreaValidator;

/**
 * 
 * @author murugavel
 */

public class StockAreaController extends BaseController {
	protected GenericManager<StockArea, Long> genericManager;
	protected static MasterBO masterManager;
	private ServicesBO serviceManager;
	protected static Logger _log = Logger.getLogger(StockAreaController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
		HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			StockArea _stock = new StockArea();			
			_stock.setStatus(1);
			_stock.setCompanyId(1l);

			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_stock);
			BindException _BindException = new BindException(_stock,
					getCommandName(_stock));
			_ModelAndView = getModelViewObject("StockArea.jsp", _Map,request,response);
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
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param _state
	 * @return
	 * @throws Exception
	 */
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,StockArea _stock)
	throws Exception {
	ModelAndView _ModelAndView = null;
	Map<String, Object> _Map = new HashMap<String, Object>();		
	String succMsg = "",duplMsg = "",errorMsgCode=""; 			
	try { 	
		clearAllError();
		boolean duplicateFlag = Boolean.FALSE;
		RecordModifier _Modifier = new RecordModifier();
		
		/* Validate - for Server Side Validation - Begins */
		BindException genricErrors = bindObject(request, _stock 
									,new StockAreaValidator());
		
		if (genricErrors.hasErrors()) {					
			addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_stock);					 		
			_ModelAndView = getModelViewObject("StockArea.jsp", 
							_Map,request,response);			
			_ModelAndView.addAllObjects(genricErrors.getModel());
			
			return _ModelAndView;
		}  
		/* validate - for Server Side Validation - Ends */
		
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("stockAreaCode");
		List<String> valuesList = new ArrayList<String>();
		valuesList.add(_stock.getStockAreaCode());
		_stock.setCompanyId(1l);

		if (_stock.getStockAreaId() == null) {
			
			//Call Method - DuplicateRecord for checking
			duplicateFlag = genericManager.isDuplicateRecord("StockArea",
					columnNames, valuesList, null, null);
			duplMsg = _stock.getStockAreaCode();
			errorMsgCode = "StockArea.duplicate";
		
			_Modifier.setCreatedBy(fetchUserID(request));
			_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
			_stock.setRecordModifier(_Modifier);
			succMsg = "StockArea.save";
			
		}else{
			
			List<String> idColumnNames = new ArrayList<String>();
			idColumnNames.add("stockAreaId");
			List<String> idValuesList = new ArrayList<String>();
			idValuesList.add(_stock.getStockAreaId().toString());

			//Call Method - DuplicateRecord for checking
			duplicateFlag = genericManager.isDuplicateRecord("StockArea",
					columnNames, valuesList,idColumnNames, idValuesList);
			duplMsg = _stock.getStockAreaCode();
			errorMsgCode = "StockArea.duplicate";				
		
			_Modifier.setModifiedBy(fetchUserID(request));
			_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
			_stock.setRecordModifier(_Modifier);
			succMsg = "StockArea.update";			
		}
		
		if (duplicateFlag) {
			addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
					new String[] {duplMsg}));
		} else {
			
		genericManager.save(_stock);
			
			_Map = new HashMap<String, Object>();
			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
					 new String[]{_stock.getStockAreaCode()}));
			_stock = new StockArea();
			_stock.setStatus(1);
		}				
		
		//Call method - getDefaultValues
		getDefaultValues(_Map,request,_stock);
		BindException _BindException = new BindException(_stock,
				getCommandName(_stock));
		_ModelAndView = getModelViewObject("StockArea.jsp", _Map,request,response);
		_ModelAndView.addAllObjects(_BindException.getModel());
	} catch (Exception e) {
		_log.error(e.getMessage(), e);throw e;
	}
	
	return _ModelAndView;
}
  /**
   * 
   * @param request
   * @param response
   * @param _stock
   * @return
   * @throws Exception
   */
	 public ModelAndView editStockAreaMethod(HttpServletRequest request,HttpServletResponse response,
			 StockArea _stock) throws Exception {
	    	ModelAndView _ModelAndView = null;
	    	Map<String, Object> _Map = new HashMap<String, Object>();     		
	    	try { 			
	    		clearAllError();
	    		    			
	    		//Call HB Method - for get Branch
	    		_stock = genericManager.get(StockArea.class,_stock.getStockAreaId());

		    	//Call method - for getDefaultValues	
		   		getDefaultValues(_Map,request,_stock);
		   		List<LabelValue> stateList = getState(String.valueOf(_stock.getCountry()));
		   		_Map.put("stateList",stateList);
		   		
		    	BindException _BindException = new BindException(_stock,getCommandName(_stock));
	    		_ModelAndView = getModelViewObject("StockArea.jsp", _Map,request,response);	
	    		_ModelAndView.addAllObjects(_BindException.getModel());
	    		} catch (Exception e) {
	    			_log.error(e.getMessage(), e); throw e;
	    		}
	    		return _ModelAndView;
	    	}

	
/**
 * 
 * @param _Map
 * @param request
 * @throws Exception
 */
	private void getDefaultValues(Map<String, Object> _Map,
						HttpServletRequest request,StockArea _stock) throws Exception {
		_Map.put("statusList", Helper.getKeyList("common_status", null, null)); 

		List<LabelValue> countryList = masterManager.getCountryList();
		Helper.getFirstElement(countryList, null);
		_Map.put("countryList", countryList);
		
		List<LabelValue> stateList = masterManager.getCurStateList(_stock.getStockAreaId());
		Helper.getFirstElement(stateList, "C");
		_Map.put("stateList", stateList);
		
		List<LabelValue>branchList = masterManager.getBranList();
		Helper.getFirstElement(branchList, "C");
		_Map.put("branchList", branchList);
	}

	public GenericManager<StockArea, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(
			GenericManager<StockArea, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}
	public static void setMasterManager(MasterBO masterManager) {
		StockAreaController.masterManager = masterManager;
	}
	public ServicesBO getServiceManager() {
		return serviceManager;
	}
	
	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}

}
