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
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.DeductionMaster;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.validator.DeductionMasterValidator;

/**
 * 
 * @author Pushparaj S
 */

public class DeductionMasterController extends BaseController {
	protected GenericManager<DeductionMaster, Long> genericManager;
	protected static Logger _log = Logger.getLogger(DeductionMasterController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
	throws Exception {		
	ModelAndView _ModelAndView = null;		
	Map<String, Object> _Map = new HashMap<String, Object>();
	try {			
		 clearAllError();
		 DeductionMaster _deduction = new DeductionMaster();
		 _deduction.setStatus(1);
		 _deduction.setType(1);
		 
		 //Call method - getDefaultValues
		 getDefaultValues(_Map, request);	
		 
		 BindException _BindException = new BindException(_deduction,
				getCommandName(_deduction));
	     _ModelAndView = getModelViewObject("DeductionMaster.jsp",_Map,request,response);			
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
	 * @param _deduction
	 * @return
	 * @throws Exception
	 */

		public ModelAndView save(HttpServletRequest request,HttpServletResponse response,DeductionMaster _deduction)
		throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		String succMsg = "",duplMsg = "",errorMsgCode=""; 		
		try { 	
			clearAllError();
			boolean duplicateFlag = Boolean.FALSE;
			RecordModifier _Modifier = new RecordModifier();
			
			/* Validate - for Server Side Validation - Begins */
			BindException genricErrors = bindObject(request, _deduction ,new DeductionMasterValidator());
			
			if (genricErrors.hasErrors()) {					
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map,request);					 		
				_ModelAndView = getModelViewObject("DeductionMaster.jsp", 
								_Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());
				
				return _ModelAndView;
			}  
			/* validate - for Server Side Validation - Ends */
			 
			
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("deductionName");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_deduction.getDeductionName());

			if (_deduction.getDeductionId() == null) {
				
				//Call Method - isDuplicateRecord for checking the duplicate of the CountryMaster name
				duplicateFlag = genericManager.isDuplicateRecord("DeductionMaster",
						columnNames, valuesList, null, null);
				duplMsg = _deduction.getDeductionName();
				errorMsgCode = "Deduction.duplicate";
			
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_deduction.setRecordModifier(_Modifier);
				succMsg = "Deduction.save";
				
			}else{
				
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("deductionId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_deduction.getDeductionId().toString());

				//Call Method - isDuplicateRecord for checking the duplicate of the CountryMaster name
				duplicateFlag = genericManager.isDuplicateRecord("DeductionMaster",
						columnNames, valuesList,idColumnNames, idValuesList);
				duplMsg = _deduction.getDeductionName();
				errorMsgCode = "Deduction.duplicate";				
			
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_deduction.setRecordModifier(_Modifier);
				succMsg = "Deduction.update";			
			}
			
			if (duplicateFlag) {
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] {duplMsg}));
			} else {
				
				genericManager.save(_deduction);
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
						 new String[]{_deduction.getDeductionName()}));
				_deduction = new DeductionMaster();
				_deduction.setStatus(1);
				_deduction.setType(1);

			}				
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_deduction,
					getCommandName(_deduction));
			_ModelAndView = getModelViewObject("DeductionMaster.jsp", _Map,request,response);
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
	    public ModelAndView editDeductionMethod(HttpServletRequest request,HttpServletResponse response,
	    		DeductionMaster _deduction) throws Exception {
	    	ModelAndView _ModelAndView = null;
	    	Map<String, Object> _Map = new HashMap<String, Object>();     		
	    	try { 			
	    		clearAllError();
	    		    			
	    		//Call HB Method - for get Branch
	    		_deduction = genericManager.get(DeductionMaster.class,_deduction.getDeductionId()); 
	    		
		    	//Call method - for getDefaultValues	
		   		getDefaultValues(_Map,request);
		   		
		    	BindException _BindException = new BindException(_deduction,getCommandName(_deduction));
	    		_ModelAndView = getModelViewObject("DeductionMaster.jsp", _Map,request,response);	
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
	_Map.put("typeList", Helper.getKeyList("deduct_type", null, null));
}

public GenericManager<DeductionMaster, Long> getGenericManager() {
	return genericManager;
}

public void setGenericManager(
		GenericManager<DeductionMaster, Long> genericManager) {
	this.genericManager = genericManager;
}

}
