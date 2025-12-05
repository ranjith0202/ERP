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
import com.xaria.lionerp.model.Country;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.validator.CountryValidator;

/**
 * 
 * @author murugavel
 */

public class CountryController extends BaseController {
	protected GenericManager<Country, Long> genericManager;
	private ServicesBO serviceManager;
	protected  MasterBO masterManager;
	protected static Logger _log = Logger.getLogger(CountryController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
	throws Exception {		
	ModelAndView _ModelAndView = null;		
	Map<String, Object> _Map = new HashMap<String, Object>();
	try {			
		 clearAllError();
		 Country _country = new Country();
		 _country.setStatus(1);
		 _country.setDefaultCountry(0);
		 
		 //Call method - getDefaultValues
		 getDefaultValues(_Map, request);	
		 
		 BindException _BindException = new BindException(_country,
				getCommandName(_country));
	     _ModelAndView = getModelViewObject("Country.jsp",_Map,request,response);			
		 _ModelAndView.addAllObjects(_BindException.getModel()); 
	} catch (Exception e) {
		_log.error(e.getMessage(), e); throw e;
	}
	return _ModelAndView;
}

/**
 * 
 * @param request
 * @param response
 * @param _country
 * @return
 * @throws Exception
 */

	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,Country _country)
	throws Exception {
	ModelAndView _ModelAndView = null;
	Map<String, Object> _Map = new HashMap<String, Object>();
	String succMsg = "",duplMsg = "",errorMsgCode=""; 		
	try { 	
		clearAllError();
		boolean duplicateFlag = Boolean.FALSE;
		RecordModifier _Modifier = new RecordModifier();
		
		/* Validate - for Server Side Validation - Begins */
		BindException genricErrors = bindObject(request, _country 
									,new CountryValidator());
		
		if (genricErrors.hasErrors()) {					
			addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);					 		
			_ModelAndView = getModelViewObject("Country.jsp", 
							_Map,request,response);			
			_ModelAndView.addAllObjects(genricErrors.getModel());
			
			return _ModelAndView;
		}  
		/* validate - for Server Side Validation - Ends */
		 
		
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("countryCode");
		List<String> valuesList = new ArrayList<String>();
		valuesList.add(_country.getCountryCode());

		if (_country.getCountryId() == null) {
			
			//Call Method - isDuplicateRecord for checking the duplicate of the CountryMaster name
			duplicateFlag = genericManager.isDuplicateRecord("Country",
					columnNames, valuesList, null, null);
			duplMsg = _country.getCountryCode();
			errorMsgCode = "Country.duplicate";
		
			_Modifier.setCreatedBy(fetchUserID(request));
			_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
			_country.setRecordModifier(_Modifier);
			succMsg = "Country.save";
			
		}else{
			
			List<String> idColumnNames = new ArrayList<String>();
			idColumnNames.add("countryId");
			List<String> idValuesList = new ArrayList<String>();
			idValuesList.add(_country.getCountryId().toString());

			//Call Method - isDuplicateRecord for checking the duplicate of the CountryMaster name
			duplicateFlag = genericManager.isDuplicateRecord("Country",
					columnNames, valuesList,idColumnNames, idValuesList);
			duplMsg = _country.getCountryCode();
			errorMsgCode = "Country.duplicate";				
		
			_Modifier.setModifiedBy(fetchUserID(request));
			_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
			_country.setRecordModifier(_Modifier);
			succMsg = "Country.update";			
		}
		
		if (duplicateFlag) {
			addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
					new String[] {duplMsg}));
		} else {
			
		serviceManager.saveCountry(_country);
			
			_Map = new HashMap<String, Object>();
			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
					 new String[]{_country.getCountryName()}));
			_country = new Country();
			 _country.setStatus(1);
			 _country.setDefaultCountry(0);

		}				
		
		//Call method - getDefaultValues
		getDefaultValues(_Map,request);
		BindException _BindException = new BindException(_country,
				getCommandName(_country));
		_ModelAndView = getModelViewObject("Country.jsp", _Map,request,response);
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
     * @param _Branch
     * @return
     * @throws Exception
     */    
    public ModelAndView editCountryMethod(HttpServletRequest request,HttpServletResponse response,
    		Country _country) throws Exception {
    	ModelAndView _ModelAndView = null;
    	Map<String, Object> _Map = new HashMap<String, Object>();     		
    	try { 			
    		clearAllError();
    		    			
    		//Call HB Method - for get Branch
    		_country = genericManager.get(Country.class,_country.getCountryId()); 
    		
	    	//Call method - for getDefaultValues	
	   		getDefaultValues(_Map,request);
	   		
	    	BindException _BindException = new BindException(_country,getCommandName(_country));
    		_ModelAndView = getModelViewObject("Country.jsp", _Map,request,response);	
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
    HttpServletRequest request) throws Exception {			
	_Map.put("statusList", Helper.getKeyList("common_status", null, null)); 		
	
	List<LabelValue> currencyList = masterManager.getCurrencyList();
	Helper.getFirstElement(currencyList, "C");
	_Map.put("currencyList", currencyList);
	
	_Map.put("isDefaultList", Helper.getKeyList("is_true", null, null)); 

}

public GenericManager<Country, Long> getGenericManager() {
	return genericManager;
}

public ServicesBO getServiceManager() {
	return serviceManager;
}

public void setGenericManager(GenericManager<Country, Long> genericManager) {
	this.genericManager = genericManager;
}

public void setServiceManager(ServicesBO serviceManager) {
	this.serviceManager = serviceManager;
}

public MasterBO getMasterManager() {
	return masterManager;
}

public void setMasterManager(MasterBO masterManager) {
	this.masterManager = masterManager;
}
}
