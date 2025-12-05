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
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Currency;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.validator.CurrencyValidator;

/**
 * 
 * @author Vijay
 *
 */
public class CurrencyController extends BaseController {
    protected GenericManager<Currency, Long> genericManager;
	protected static Logger _log = Logger.getLogger(CurrencyController.class);	
	private ServicesBO serviceManager;	
	
    
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {		
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {			
			 clearAllError();
			 Currency _currency = new Currency();
			 _currency.setStatus(1);
			 _currency.setIsDefault(0);
			 //Call method - getDefaultValues
			 getDefaultValues(_Map, request);	
			 
			 BindException _BindException = new BindException(_currency,
					getCommandName(_currency));
		     _ModelAndView = getModelViewObject("Currency.jsp",_Map,request,response);			
			 _ModelAndView.addAllObjects(_BindException.getModel()); 
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	}
	
	/**
	 * Method saveMethod
	 */
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,Currency _currency)
			throws Exception {
			ModelAndView _ModelAndView = null;
			Map<String, Object> _Map = new HashMap<String, Object>();		
			String succMsg = "",duplMsg = "",errorMsgCode=""; 			
			try { 	
				clearAllError();
				boolean duplicateFlag = Boolean.FALSE;
				RecordModifier _Modifier = new RecordModifier();
				
				/* Validate - for Server Side Validation - Begins */
				BindException genricErrors = bindObject(request, _currency 
											,new CurrencyValidator());
				
				if (genricErrors.hasErrors()) {					
					addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
					
					//Call method - getDefaultValues
					getDefaultValues(_Map,request);					 		
					_ModelAndView = getModelViewObject("Currency.jsp", 
									_Map,request,response);			
					_ModelAndView.addAllObjects(genricErrors.getModel());
					
			}  
				/* validate - for Server Side Validation - Ends */
				
				List<String> columnNames = new ArrayList<String>();
				columnNames.add("currencyCode");
				List<String> valuesList = new ArrayList<String>();
				valuesList.add(_currency.getCurrencyCode());

				if (_currency.getCurrencyId() == null) {
					
					//Call Method - isDuplicateRecord for checking the duplicate of the CcurrencyMaster name
					duplicateFlag = genericManager.isDuplicateRecord("Currency",
							columnNames, valuesList, null, null);
					duplMsg = _currency.getCurrencyCode();
					errorMsgCode = "Ccurrency.duplicate";
				
					_Modifier.setCreatedBy(fetchUserID(request));
					_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
					_currency.setRecordModifier(_Modifier);
					succMsg = "Currency.save";
				} else {
					
					
					
					List<String> idColumnNames = new ArrayList<String>();
					idColumnNames.add("currencyId");
					List<String> idValuesList = new ArrayList<String>();
					idValuesList.add(_currency.getCurrencyId().toString());

					//Call Method - isDuplicateRecord for checking the duplicate of the CcurrencyMaster name
					duplicateFlag = genericManager.isDuplicateRecord("Currency",
							columnNames, valuesList,idColumnNames, idValuesList);
					duplMsg = _currency.getCurrencyCode();
					errorMsgCode = "Currency.duplicate";				
				
					_Modifier.setModifiedBy(fetchUserID(request));
					_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
					_currency.setRecordModifier(_Modifier);
					succMsg = "Currency.update";			
				}
				
				if (duplicateFlag) {
					addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
							new String[] {duplMsg}));
				} else {
					
					serviceManager.saveCurrency(_currency);
					
					_Map = new HashMap<String, Object>();
					_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
							 new String[]{_currency.getCurrencyCode()}));
					_currency = new Currency();
					_currency.setStatus(1);
					_currency.setIsDefault(0);
				}				
				
				//Call method - getDefaultValues
				getDefaultValues(_Map,request);
				BindException _BindException = new BindException(_currency,
						getCommandName(_currency));
				_ModelAndView = getModelViewObject("Currency.jsp", _Map,request,response);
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
    
    public ModelAndView editCurrencyMethod(HttpServletRequest request,HttpServletResponse response,
    		Currency _currency) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			//Call HB Method - for get Bank
			_currency = genericManager.get(Currency.class,_currency.getCurrencyId()); 
		
			//Call method - for getDefaultValues	
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_currency,
						getCommandName(_currency));
			_ModelAndView = getModelViewObject("Currency.jsp", _Map,request,response);	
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
		_Map.put("isDefaultList", Helper.getKeyList("is_true", null, null)); 
	}


	public GenericManager<Currency, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(
			GenericManager<Currency, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}

}
