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
import com.xaria.lionerp.model.BranchMaster;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.validator.BranchMasterValidator;



/**
 * 
 * @author Inba
 */

public class BranchMasterController extends BaseController {
	protected GenericManager<BranchMaster, Long> genericManager;
	private ServicesBO serviceManager;
	protected static MasterBO masterManager;
	protected static Logger _log = Logger.getLogger(BranchMasterController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			BranchMaster _BranchMaster = new BranchMaster();
			_BranchMaster.setStatus(1);
			/*if(fetchCompanyID(request)>0){
			_BranchMaster=genericManager.get(BranchMaster.class, fetchCompanyID(request));
			_BranchMaster.setCompanyId(fetchCompanyID(request));
	        _BranchMaster.setBranchId(fetchHomeBranchID(request));	
	        _BranchMaster.setBranchCode(_BranchMaster.getBranchCode());
	        _BranchMaster.setBranchName(_BranchMaster.getBranchName());
			}*/
	        
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_BranchMaster);
			BindException _BindException = new BindException(_BranchMaster,
					getCommandName(_BranchMaster));
			_ModelAndView = getModelViewObject("BranchMaster.jsp", _Map,request,response);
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
    * Method save
    * @param request
    * @param response
    * @param _Branch
    * @return
    * @throws Exception
    */	
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,
			BranchMaster _BranchMaster) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();		
		String succMsg = "",duplMsg = "",errorMsgCode="" ;
		try {
			clearAllError();
			boolean duplicateFlag = Boolean.FALSE;
			RecordModifier _Modifier = new RecordModifier();
			
			// Server side validation - Begins 
			BindException genricErrors = bindObject(request, _BranchMaster,new BranchMasterValidator());
  	
			if (genricErrors.hasErrors()) { 
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map,request,_BranchMaster);
				_ModelAndView = getModelViewObject("BranchMaster.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());
				
				return _ModelAndView;
			} 
			 //Server side validation - Ends 
			
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("branchCode");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_BranchMaster.getBranchCode());
			
			if (_BranchMaster.getBranchId() == null) {
				
				//Call Method - isDuplicateRecord for checking the duplicate of the Branch Code
				duplicateFlag = genericManager.isDuplicateRecord("BranchMaster",
						columnNames, valuesList, null, null);
				duplMsg = _BranchMaster.getBranchCode();
				errorMsgCode = "BranchMaster.codeDuplicate";

				if (!duplicateFlag) {
					columnNames = new ArrayList<String>();
					columnNames.add("branchName");
					valuesList = new ArrayList<String>();
					valuesList.add(_BranchMaster.getBranchName());

					//Call Method - isDuplicateRecord for checking the duplicate of the Branch Name
					duplicateFlag = genericManager.isDuplicateRecord("BranchMaster", 
							columnNames, valuesList, null,null);
					duplMsg = _BranchMaster.getBranchName();
					errorMsgCode = "BranchMaster.nameDuplicate";
					
					//Call Method - isDuplicateRecord for checking the duplicate of the  Branch Code
					
				}
				
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_BranchMaster.setRecordModifier(_Modifier);
				succMsg = "BranchMaster.save";
			} else {
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("branchId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_BranchMaster.getBranchId().toString());

				//Call Method - isDuplicateRecord for checking the duplicate of the Branch Code
				duplicateFlag = genericManager.isDuplicateRecord("BranchMaster",
						columnNames, valuesList,idColumnNames, idValuesList);
				duplMsg = _BranchMaster.getBranchCode();
				errorMsgCode = "BranchMaster.codeDuplicate";

				if (!duplicateFlag) {
					columnNames = new ArrayList<String>();
					columnNames.add("branchName");
					valuesList = new ArrayList<String>();
					valuesList.add(_BranchMaster.getBranchName());

					//Call Method - isDuplicateRecord for checking the duplicate of the Branch Name
					duplicateFlag = genericManager.isDuplicateRecord("BranchMaster", 
							columnNames, valuesList,idColumnNames, idValuesList);
					duplMsg = _BranchMaster.getBranchName();
					errorMsgCode = "BranchMaster.nameDuplicate";
					
					//Call Method - isDuplicateRecord for checking the duplicate of the  Branch Code
			  	}				
				
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_BranchMaster.setRecordModifier(_Modifier);
				succMsg = "BranchMaster.update";
		   	   }

			   if (duplicateFlag) {
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] {duplMsg}));
			   } else {
				
			        genericManager.save(_BranchMaster);
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
						new String[] { _BranchMaster.getBranchName().trim() }));
				_BranchMaster=new BranchMaster();
				_BranchMaster.setStatus(1);	
			 }
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_BranchMaster);
			BindException _BindException = new BindException(_BranchMaster,
					getCommandName(_BranchMaster));
			_ModelAndView = getModelViewObject("BranchMaster.jsp", _Map,request,response);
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
    
    public ModelAndView editBranchMasterMethod(HttpServletRequest request,HttpServletResponse response,
    		BranchMaster _BranchMaster) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			//Call HB Method - for get Bank
			_BranchMaster = genericManager.get(BranchMaster.class,_BranchMaster.getBranchId()); 
			//Call method - for getDefaultValues	
			getDefaultValues(_Map,request,_BranchMaster);
			
			List<LabelValue> stateList = getState(String.valueOf(_BranchMaster.getCountry()));
	   		_Map.put("stateList",stateList);
			BindException _BindException = new BindException(_BranchMaster,
						getCommandName(_BranchMaster));
			_ModelAndView = getModelViewObject("BranchMaster.jsp", _Map,request,response);	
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
			BranchMaster _branch) throws Exception {		
		_Map.put("statusList", Helper.getKeyList("common_status", null, null)); 
		
		List<LabelValue> countryList = masterManager.getCountryList();
		Helper.getFirstElement(countryList, null);
		_Map.put("countryList", countryList);
		
		List<LabelValue> stateList = masterManager.getCurStateList(_branch.getBranchId());
		Helper.getFirstElement(stateList, "C");
		_Map.put("stateList", stateList);
		
		List<LabelValue> comList = masterManager.getCompanyList();
		Helper.getFirstElement(comList, "C");
		_Map.put("comList", comList);
		
		
			
	}

	public GenericManager<BranchMaster, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<BranchMaster, Long> genericManager) {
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
		BranchMasterController.masterManager = masterManager;
	}
	
}
