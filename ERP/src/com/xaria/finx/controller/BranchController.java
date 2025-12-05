package com.xaria.finx.controller;

import java.sql.Connection;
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

import com.xaria.finx.bean.ReferenceData;
import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.model.Branch;
import com.xaria.finx.model.RecordModifier;
import com.xaria.finx.util.Helper;
import com.xaria.finx.util.ReferenceDataServices;
import com.xaria.finx.validator.BranchValidator;

/**
 * 
 * @author Thamizh J
 */

public class BranchController extends BaseController {
	protected GenericManager<Branch, Long> genericManager;
	private ServicesBO serviceManager;
	protected static MasterBO masterManager;
	protected static Logger _log = Logger.getLogger(BranchController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			Branch _Branch = new Branch();
			_Branch.setStatus(1);
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_Branch,
					getCommandName(_Branch));
			_ModelAndView = getModelViewObject("Branch.jsp", _Map,request,response);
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
    * @param _Branch
    * @return
    * @throws Exception
    */	
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,
		Branch _Branch) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();		
		String succMsg = "",duplMsg = "",errorMsgCode="" ;
		Connection _connection=null;
		try {
			clearAllError();
			boolean duplicateFlag = Boolean.FALSE;
			RecordModifier _Modifier = new RecordModifier();
			
			
			/* Server side validation - Begins */
			BindException genricErrors = bindObject(request, _Branch,new BranchValidator());
  	
			if (genricErrors.hasErrors()) { 
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map,request);
				_ModelAndView = getModelViewObject("Branch.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());
				
				return _ModelAndView;
			} 
			/* Server side validation - Ends */
			
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("branchCode");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_Branch.getBranchCode());

			if (_Branch.getBranchId() == null) {
				
				//Call Method - isDuplicateRecord for checking the duplicate of the Branch Code
				duplicateFlag = genericManager.isDuplicateRecord("Branch",
						columnNames, valuesList, null, null);
				duplMsg = _Branch.getBranchCode();
				errorMsgCode = "BranchMaster.codeDuplicate";

				if (!duplicateFlag) {
					columnNames = new ArrayList<String>();
					columnNames.add("branchName");
					valuesList = new ArrayList<String>();
					valuesList.add(_Branch.getBranchName());

					//Call Method - isDuplicateRecord for checking the duplicate of the Branch Name
					duplicateFlag = genericManager.isDuplicateRecord("Branch", 
							columnNames, valuesList, null,null);
					duplMsg = _Branch.getBranchName();
					errorMsgCode = "BranchMaster.nameDuplicate";
					
					
					/*columnNames = new ArrayList<String>();
					columnNames.add("smsoBranchCode");
					valuesList = new ArrayList<String>();
					valuesList.add(_Branch.getSmsoBranchCode());
					
					//Call Method - isDuplicateRecord for checking the duplicate of the Bank Branch Code
					duplicateFlag = genericManager.isDuplicateRecord("Branch", 
							columnNames, valuesList, null,null);
					duplMsg = _Branch.getSmsoBranchCode();
					errorMsgCode = "BranchMaster.bnkBranchCode";*/
					
					
				}
				
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_Branch.setRecordModifier(_Modifier);
				succMsg = "BranchMaster.save";
			} else {
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("branchId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_Branch.getBranchId().toString());

				//Call Method - isDuplicateRecord for checking the duplicate of the Branch Code
				duplicateFlag = genericManager.isDuplicateRecord("Branch",
						columnNames, valuesList,idColumnNames, idValuesList);
				duplMsg = _Branch.getBranchCode();
				errorMsgCode = "BranchMaster.codeDuplicate";

				if (!duplicateFlag) {
					columnNames = new ArrayList<String>();
					columnNames.add("branchName");
					valuesList = new ArrayList<String>();
					valuesList.add(_Branch.getBranchName());

					//Call Method - isDuplicateRecord for checking the duplicate of the Branch Name
					duplicateFlag = genericManager.isDuplicateRecord("Branch", 
							columnNames, valuesList,idColumnNames, idValuesList);
					duplMsg = _Branch.getBranchName();
					errorMsgCode = "BranchMaster.nameDuplicate";
					
					/*columnNames = new ArrayList<String>();
					columnNames.add("smsoBranchCode");
					valuesList = new ArrayList<String>();
					valuesList.add(_Branch.getSmsoBranchCode());
					
					//Call Method - isDuplicateRecord for checking the duplicate of the Bank Branch Code
					duplicateFlag = genericManager.isDuplicateRecord("Branch", 
							columnNames, valuesList, null,null);
					duplMsg = _Branch.getSmsoBranchCode();
					errorMsgCode = "BranchMaster.bnkBranchCode";*/
				}				
				
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_Branch.setRecordModifier(_Modifier);
				succMsg = "BranchMaster.update";
			}

			if (duplicateFlag) {
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] {duplMsg}));
			} else {
				
				//Call Method - serviceManager
				 _connection = Helper.getSensitiveConnection();
				 
				serviceManager.saveBranch(_Branch,fetchUserID(request),_connection,fetchFinancialID(request));				
				_connection.commit();
				genericManager.clearL2CacheObject("com.xaria.finx.model.Branch");
				ReferenceDataServices.setReferenceData(ReferenceData.SMSO_BRANCH_MASTER, masterManager.getBranchListDB()); 
				Helper.closeConnection(_connection);
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
						new String[] { _Branch.getBranchName().trim() }));
				_Branch=new Branch();
				_Branch.setStatus(1);	
			}
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_Branch,
					getCommandName(_Branch));
			_ModelAndView = getModelViewObject("Branch.jsp", _Map,request,response);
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
     * @param _Branch
     * @return
     * @throws Exception
     */    
    public ModelAndView editBranchMethod(HttpServletRequest request,HttpServletResponse response,
    	Branch _Branch) throws Exception {
    	ModelAndView _ModelAndView = null;
    	Map<String, Object> _Map = new HashMap<String, Object>();     		
    	try { 			
    		clearAllError();
    		    			
    		//Call HB Method - for get Branch
    		_Branch = genericManager.get(Branch.class,_Branch.getBranchId()); 
    		
	    	//Call method - for getDefaultValues	
	   		getDefaultValues(_Map,request);
	    	BindException _BindException = new BindException(_Branch,getCommandName(_Branch));
    		_ModelAndView = getModelViewObject("Branch.jsp", _Map,request,response);	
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
	
	private void getDefaultValues(Map<String, Object> _Map,	HttpServletRequest request) throws Exception {		
		_Map.put("statusList", Helper.getKeyList("common_status", null, null)); 
	}

	public GenericManager<Branch, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<Branch, Long> genericManager) {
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
		BranchController.masterManager = masterManager;
	}
	
	
}
