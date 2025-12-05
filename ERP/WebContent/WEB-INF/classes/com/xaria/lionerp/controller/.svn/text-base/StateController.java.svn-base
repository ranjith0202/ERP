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
import com.xaria.lionerp.model.State;
import com.xaria.finx.util.Helper;

import com.xaria.lionerp.validator.StateValidator;
import com.xaria.lionerp.model.RecordModifier;
/**
 * 
 * @author murugavel
 */

public class StateController extends BaseController {
	protected GenericManager<State, Long> genericManager;
	protected  MasterBO masterManager;
	private ServicesBO serviceManager;
	protected static Logger _log = Logger.getLogger(StateController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();
			State _stateMaster = new State();
			_stateMaster.setStatus(1);

			// Call method - getDefaultValues
			getDefaultValues(_Map, request);
			BindException _BindException = new BindException(_stateMaster,
					getCommandName(_stateMaster));
			_ModelAndView = getModelViewObject("State.jsp", _Map,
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
	 * @param _state
	 * @return
	 * @throws Exception
	 */
	
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,State _state)
	throws Exception {
	ModelAndView _ModelAndView = null;
	Map<String, Object> _Map = new HashMap<String, Object>();		
	String succMsg = "",duplMsg = "",errorMsgCode=""; 			
	try { 	
		clearAllError();
		boolean duplicateFlag = Boolean.FALSE;
		RecordModifier _Modifier = new RecordModifier();
		
		/* Validate - for Server Side Validation - Begins */
		BindException genricErrors = bindObject(request, _state 
									,new StateValidator());
		
		if (genricErrors.hasErrors()) {					
			addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);					 		
			_ModelAndView = getModelViewObject("State.jsp", 
							_Map,request,response);			
			_ModelAndView.addAllObjects(genricErrors.getModel());
			
			return _ModelAndView;
		}  
		/* validate - for Server Side Validation - Ends */
		
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("stateName");
		List<String> valuesList = new ArrayList<String>();
		valuesList.add(_state.getStateName());

		if (_state.getStateId() == null) {
			
			//Call Method - isDuplicateRecord for checking the duplicate  name
			duplicateFlag = genericManager.isDuplicateRecord("State",
					columnNames, valuesList, null, null);
			duplMsg = _state.getStateName();
			errorMsgCode = "State.duplicate";
		
			_Modifier.setCreatedBy(fetchUserID(request));
			_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
			_state.setRecordModifier(_Modifier);
			succMsg = "State.save";
			
		}else{
			
			List<String> idColumnNames = new ArrayList<String>();
			idColumnNames.add("stateId");
			List<String> idValuesList = new ArrayList<String>();
			idValuesList.add(_state.getStateId().toString());

			//Call Method - isDuplicateRecord for checking the duplicate  name
			duplicateFlag = genericManager.isDuplicateRecord("State",
					columnNames, valuesList,idColumnNames, idValuesList);
			duplMsg = _state.getStateName();
			errorMsgCode = "State.duplicate";				
		
			_Modifier.setModifiedBy(fetchUserID(request));
			_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
			_state.setRecordModifier(_Modifier);
			succMsg = "State.update";			
		}
		
		if (duplicateFlag) {
			addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
					new String[] {duplMsg}));
		} else {
			
		genericManager.save(_state);
			
			_Map = new HashMap<String, Object>();
			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
					 new String[]{_state.getStateName()}));
			_state = new State();
			_state.setStatus(1);
		}				
		
		//Call method - getDefaultValues
		getDefaultValues(_Map,request);
		BindException _BindException = new BindException(_state,
				getCommandName(_state));
		_ModelAndView = getModelViewObject("State.jsp", _Map,request,response);
		_ModelAndView.addAllObjects(_BindException.getModel());
	} catch (Exception e) {
		_log.error(e.getMessage(), e);throw e;
	}
	
	return _ModelAndView;
}
        
    public ModelAndView editStateMethod(HttpServletRequest request,HttpServletResponse response,
    		State _state) throws Exception {
    	ModelAndView _ModelAndView = null;
    	Map<String, Object> _Map = new HashMap<String, Object>();     		
    	try { 			
    		clearAllError();
    		    			
    		//Call HB Method - for get Branch
    		_state = genericManager.get(State.class,_state.getStateId()); 
    		
	    	//Call method - for getDefaultValues	
	   		getDefaultValues(_Map,request);
	   		
	    	BindException _BindException = new BindException(_state,getCommandName(_state));
    		_ModelAndView = getModelViewObject("State.jsp", _Map,request,response);	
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

		List<LabelValue> countryList = masterManager.getCountryList();
		Helper.getFirstElement(countryList, "C");
		_Map.put("countryList", countryList);
	}

	public GenericManager<State, Long> getGenericManager() {
		return genericManager;
	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setGenericManager(GenericManager<State, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}	

}
