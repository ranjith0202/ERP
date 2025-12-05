package com.xaria.lionerp.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
import com.xaria.lionerp.model.Transporter;
import com.xaria.lionerp.validator.TransporterValidator;


/**
 * 
 * @author Beer
 */

public class TransporterController extends BaseController {
	protected GenericManager<Transporter, Long> genericManager;
	private ServicesBO serviceManager;
	protected static MasterBO masterManager;
	protected static Logger _log = Logger.getLogger(TransporterController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			Transporter _Transporter = new Transporter();
			_Transporter.setStatus(1);
			_Transporter.setCompanyId(1l);
			_Transporter.setTransporterCode("Auto Number");
			_Map.put("isAutoGen", Boolean.TRUE);
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_Transporter);
			BindException _BindException = new BindException(_Transporter,
					getCommandName(_Transporter));
			_ModelAndView = getModelViewObject("Transporter.jsp", _Map,request,response);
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
			Transporter _Transporter) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();		
		String succMsg = "",duplMsg = "",errorMsgCode="" ;
		Connection _connection=null;
		try {
			clearAllError();
			boolean duplicateFlag = Boolean.FALSE;
			RecordModifier _Modifier = new RecordModifier();
			
			
			// Server side validation - Begins 
			BindException genricErrors = bindObject(request, _Transporter,new TransporterValidator());
  	
			if (genricErrors.hasErrors()) { 
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map,request,_Transporter);
				_ModelAndView = getModelViewObject("Transporter.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());
				
				return _ModelAndView;
			} 
			 //Server side validation - Ends 
			
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("transporterCode");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_Transporter.getTransporterCode());

			if (_Transporter.getTransporterId() == null) {
				
				//Call Method - isDuplicateRecord for checking the duplicate of the Branch Code
				duplicateFlag = genericManager.isDuplicateRecord("Transporter",
						columnNames, valuesList, null, null);
				duplMsg = _Transporter.getTransporterCode();
				errorMsgCode = "Transporter.codeDuplicate";

				if (!duplicateFlag) {
					columnNames = new ArrayList<String>();
					columnNames.add("transporterName");
					valuesList = new ArrayList<String>();
					valuesList.add(_Transporter.getTransporterName());

					//Call Method - isDuplicateRecord for checking the duplicate of the Branch Name
					duplicateFlag = genericManager.isDuplicateRecord("Transporter", 
							columnNames, valuesList, null,null);
					duplMsg = _Transporter.getTransporterName();
					errorMsgCode = "Transporter.nameDuplicate";
					
					//Call Method - isDuplicateRecord for checking the duplicate of the Bank Branch Code
					
				}
				
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_Transporter.setRecordModifier(_Modifier);
				//_Transporter.setDefaultCurrency("1");
				_Transporter.setCompanyId(1l);
				succMsg = "Transporter.save";
			} else {
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("transporterId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_Transporter.getTransporterId().toString());

				//Call Method - isDuplicateRecord for checking the duplicate of the Branch Code
				duplicateFlag = genericManager.isDuplicateRecord("Transporter",
						columnNames, valuesList,idColumnNames, idValuesList);
				duplMsg = _Transporter.getTransporterCode();
				errorMsgCode = "Transporter.codeDuplicate";

				if (!duplicateFlag) {
					columnNames = new ArrayList<String>();
					columnNames.add("transporterName");
					valuesList = new ArrayList<String>();
					valuesList.add(_Transporter.getTransporterName());

					//Call Method - isDuplicateRecord for checking the duplicate of the Branch Name
					duplicateFlag = genericManager.isDuplicateRecord("Transporter", 
							columnNames, valuesList,idColumnNames, idValuesList);
					duplMsg = _Transporter.getTransporterName();
					errorMsgCode = "Transporter.nameDuplicate";
					
					
					//Call Method - isDuplicateRecord for checking the duplicate of the Bank Branch Code
					
				}				
				
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_Transporter.setRecordModifier(_Modifier);
				//_Transporter.setDefaultCurrency("1");
				_Transporter.setCompanyId(1l);
				succMsg = "Transporter.update";
			}

			if (duplicateFlag) {
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] {duplMsg}));
			} else {
				
				_Transporter.setCompanyId(1L);
				Long branchId=fetchHomeBranchID(request);
				Long finYearId=fetchFinancialID(request);
				serviceManager.saveTransporter(_Transporter,branchId,finYearId);
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
						new String[] { _Transporter.getTransporterName().trim() }));
				_Transporter=new Transporter();
				_Transporter.setTransporterCode("Auto Number");
				_Map.put("isAutoGen", Boolean.TRUE);
				_Transporter.setCompanyId(1L);
				_Transporter.setStatus(1);	
			}
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_Transporter);
			BindException _BindException = new BindException(_Transporter,
					getCommandName(_Transporter));
			_ModelAndView = getModelViewObject("Transporter.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			
			if(null !=_connection && !_connection.isClosed()){
				_connection.rollback();
				Helper.closeConnection(_connection);
			}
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
    
    public ModelAndView editTransporterMethod(HttpServletRequest request,HttpServletResponse response,
    		Transporter _Transporter) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			//Call HB Method - for get Bank
			_Transporter = genericManager.get(Transporter.class,_Transporter.getTransporterId()); 
			//Call method - for getDefaultValues	
			getDefaultValues(_Map,request,_Transporter);
			List<LabelValue> stateList = getState(String.valueOf(_Transporter.getCountry()));
	   		_Map.put("stateList",stateList);
			BindException _BindException = new BindException(_Transporter,
						getCommandName(_Transporter));
			_ModelAndView = getModelViewObject("Transporter.jsp", _Map,request,response);	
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
			HttpServletRequest request,Transporter _Transporter) throws Exception {		
		_Map.put("statusList", Helper.getKeyList("common_status", null, null)); 
		
		List<LabelValue> countryList = masterManager.getCountryList();
		Helper.getFirstElement(countryList, null);
		_Map.put("countryList", countryList);
		
		List<LabelValue> stateList = masterManager.getCurStateList(_Transporter.getTransporterId());
		Helper.getFirstElement(stateList, "C");
		_Map.put("stateList", stateList);
		
		List<LabelValue> currencyList = masterManager.getCurrencyList();
		Helper.getFirstElement(currencyList, null);
		_Map.put("defList", currencyList);

	}

	public GenericManager<Transporter, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<Transporter, Long> genericManager) {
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
		TransporterController.masterManager = masterManager;
	}
	
	
}
