package com.xaria.lionerp.controller;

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

import com.xaria.lionerp.model.City;
import com.xaria.lionerp.validator.CityValidator;
/**
 * 
 * @author Inbaraj
 */

public class CityController extends BaseController {
	protected GenericManager<City, Long> genericManager;
	protected static MasterBO masterManager;
	private ServicesBO serviceManager;
	protected static Logger _log = Logger.getLogger(CityController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();
			City _cityMaster = new City();
			_cityMaster.setStatus(1);

			// Call method - getDefaultValues
			getDefaultValues(_Map, request,_cityMaster);
			BindException _BindException = new BindException(_cityMaster,
					getCommandName(_cityMaster));
			_ModelAndView = getModelViewObject("City.jsp", _Map,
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
	
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,City _city)
	throws Exception {
	ModelAndView _ModelAndView = null;
	Map<String, Object> _Map = new HashMap<String, Object>();		
	String succMsg = "",duplMsg = "",errorMsgCode=""; 			
	try { 	
		clearAllError();
		boolean duplicateFlag = Boolean.FALSE;
		
		/* Validate - for Server Side Validation - Begins */
		BindException genricErrors = bindObject(request, _city 
									,new CityValidator());
		
		if (genricErrors.hasErrors()) {					
			addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_city);					 		
			_ModelAndView = getModelViewObject("City.jsp", 
							_Map,request,response);			
			_ModelAndView.addAllObjects(genricErrors.getModel());
			
			return _ModelAndView;
		}  
		/* validate - for Server Side Validation - Ends */
		
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("cityName");
		List<String> valuesList = new ArrayList<String>();
		valuesList.add(_city.getCityName());

		if (_city.getCityId() == null) {
			
			//Call Method - isDuplicateRecord for checking the duplicate  name
			duplicateFlag = genericManager.isDuplicateRecord("City",
					columnNames, valuesList, null, null);
			duplMsg = _city.getCityName();
			errorMsgCode = "City.duplicate";
		
			succMsg = "City.save";
			
		}else{
			
			List<String> idColumnNames = new ArrayList<String>();
			idColumnNames.add("cityId");
			List<String> idValuesList = new ArrayList<String>();
			idValuesList.add(_city.getCityId().toString());

			//Call Method - isDuplicateRecord for checking the duplicate  name
			duplicateFlag = genericManager.isDuplicateRecord("City",
					columnNames, valuesList,idColumnNames, idValuesList);
			duplMsg = _city.getCityName();
			errorMsgCode = "City.duplicate";				
		
			succMsg = "City.update";			
		}
		
		if (duplicateFlag) {
			addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
					new String[] {duplMsg}));
		} else {
			
		genericManager.save(_city);
			
			_Map = new HashMap<String, Object>();
			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
					 new String[]{_city.getCityName()}));
			_city = new City();
			_city.setStatus(1);
		}				
		
		//Call method - getDefaultValues
		getDefaultValues(_Map,request,_city);
		BindException _BindException = new BindException(_city,
				getCommandName(_city));
		_ModelAndView = getModelViewObject("City.jsp", _Map,request,response);
		_ModelAndView.addAllObjects(_BindException.getModel());
	} catch (Exception e) {
		_log.error(e.getMessage(), e);throw e;
	}
	
	return _ModelAndView;
}
        
    public ModelAndView editCityMethod(HttpServletRequest request,HttpServletResponse response,
    		City _city) throws Exception {
    	ModelAndView _ModelAndView = null;
    	Map<String, Object> _Map = new HashMap<String, Object>();     		
    	try { 			
    		clearAllError();
    		    			
    		//Call HB Method - for get Branch
    		_city = genericManager.get(City.class,_city.getCityId()); 
    		
	    	//Call method - for getDefaultValues	
	   		getDefaultValues(_Map,request,_city);
	   		List<LabelValue> stateList = getState(String.valueOf(_city.getCountryId()));
	   		_Map.put("stateList",stateList);
	    	BindException _BindException = new BindException(_city,getCommandName(_city));
    		_ModelAndView = getModelViewObject("City.jsp", _Map,request,response);	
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
	private void getDefaultValues(Map<String, Object> _Map,
			HttpServletRequest request,City _city) throws Exception {
		_Map.put("statusList", Helper.getKeyList("common_status", null, null));

		List<LabelValue> countryList = masterManager.getCountryList();
		Helper.getFirstElement(countryList, "null");
		_Map.put("countryList", countryList);
		
		List<LabelValue> stateList = masterManager.getCurStateList(_city.getCityId());
		Helper.getFirstElement(stateList, "C");
		_Map.put("stateList", stateList);
	}

	public GenericManager<City, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<City, Long> genericManager) {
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
		CityController.masterManager = masterManager;
	}
	
}
