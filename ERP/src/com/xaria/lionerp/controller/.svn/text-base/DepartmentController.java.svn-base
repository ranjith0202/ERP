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
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.util.Helper;

import com.xaria.lionerp.model.Department;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.validator.DepartmentValidator;

/**
 * 
 * @author Inba 
 * 
 */

public class DepartmentController extends BaseController {
	protected GenericManager<Department, Long> genericManager;
	protected static Logger _log = Logger.getLogger(DepartmentController.class);	
	private ServicesBO serviceManager;	
	
	/**
	 *  loadMethod for department master
	 */
	
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response)
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();		
		try {			
			clearAllError();
					
			Department _Department = new Department();
			_Department.setStatus(1);
			_Department.setCompanyId(1L);
			_Department.setDepartmentCode("Auto Number");
			_Map.put("isAutoGen", Boolean.TRUE);
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_Department,
					getCommandName(_Department));
			_ModelAndView = getModelViewObject("Department.jsp", _Map, request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		return _ModelAndView;
	}

	/**
	 * Method - save
	 * @param request
	 * @param response
	 * @param _bank
	 * @return
	 * @throws Exception
	 */
	
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,Department _Department)
		throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();		
		String succMsg = "",duplMsg = "",errorMsgCode=""; 			
		try { 	
			clearAllError();
			boolean duplicateFlag = Boolean.FALSE;
			RecordModifier _Modifier = new RecordModifier();
			
			/* Validate - for Server Side Validation - Begins */
			BindException genricErrors = bindObject(request, _Department ,new DepartmentValidator());
			
			if (genricErrors.hasErrors()) {					
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map,request);					 		
				_ModelAndView = getModelViewObject("Department.jsp", 
								_Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());
				
				return _ModelAndView;
			}  
			/* validate - for Server Side Validation - Ends */
			
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("departmentName");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_Department.getDepartmentName());

			if (_Department.getDeptId()== null) {
				
				//Call Method - isDuplicateRecord for checking the duplicate of the bank name
				duplicateFlag = genericManager.isDuplicateRecord("Department",
						columnNames, valuesList, null, null);
				duplMsg = _Department.getDepartmentName();
				errorMsgCode = "Depart.duplicate";
			
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_Department.setRecordModifier(_Modifier);
				succMsg = "Depart.save";
			} else {
				
				if(_Department.getDeptId() == 1 && _Department.getStatus() == 0) {
					addErrorMessage(Helper.getStaticMessage("Depart.smsoBranch"));
					//Call method - getDefaultValues
					getDefaultValues(_Map,request);
					BindException _BindException = new BindException(_Department,
							getCommandName(_Department));
					_ModelAndView = getModelViewObject("Department.jsp", _Map,request,response);
					_ModelAndView.addAllObjects(_BindException.getModel());
					return _ModelAndView;
				}
				
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("deptId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_Department.getDeptId().toString());

				//Call Method - isDuplicateRecord for checking the duplicate of the bank name
				duplicateFlag = genericManager.isDuplicateRecord("Department",
						columnNames, valuesList,idColumnNames, idValuesList);
				duplMsg = _Department.getDepartmentName();
				errorMsgCode = "Depart.duplicate";				
			
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_Department.setRecordModifier(_Modifier);
				succMsg = "Depart.update";	
				_Department.setCompanyId(1L);
			}
			
			
			
		/*	_Department.setDepartmentCode("Auto Number");
			Integer depCode=1;
			Connection _Connection = null;
			 PreparedStatement _depPst = null;
	         ResultSet _depRst = null;
			 _Connection = Helper.getReportConnection();
		        StringBuilder  DeptQuery = new StringBuilder();
		        DeptQuery.append("SELECT MAX(department_code) as deptCode from department_master");
		        _depPst = _Connection.prepareStatement(DeptQuery.toString());
		        _depRst = _depPst.executeQuery();
		        if(_depRst.next()){
		 		   if(null != _depRst.getString("deptCode") && _depRst.getString("deptCode").trim().length() > 0)
		 		{  
		 			  depCode = _depRst.getInt("deptCode");
		 			 depCode = depCode + 1;
		 		}
		 		   _Department.setDepartmentCode(String.valueOf(depCode));
		 	}
		        _depRst.close();
		        _depPst.close();
		 	*/
		        
			
			if (duplicateFlag) {
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] {duplMsg}));
			} else {
				
				_Department.setCompanyId(1L);
				Long branchId=fetchHomeBranchID(request);
				Long finYearId=fetchFinancialID(request);
				serviceManager.saveDepartment(_Department,branchId,finYearId);
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
						 new String[]{_Department.getDepartmentName()}));
				_Department = new Department();
				 _Department.setDepartmentCode("Auto Number");
				 _Department.setStatus(1);
				//_Department = new Department();
		
					_Map.put("isAutoGen", Boolean.TRUE);
				 _Department.setCompanyId(1L);
				 
			}				
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_Department,
					getCommandName(_Department));
			_ModelAndView = getModelViewObject("Department.jsp", _Map,request,response);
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
    
    public ModelAndView editDepartMasterMethod(HttpServletRequest request,HttpServletResponse response,
    		Department _Department) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			//Call HB Method - for get Bank
			_Department = genericManager.get(Department.class,_Department.getDeptId()); 
	
			 
			//Call method - for getDefaultValues	
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_Department,
						getCommandName(_Department));
			_ModelAndView = getModelViewObject("Department.jsp", _Map,request,response);	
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
	}
			
	

	public GenericManager<Department, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<Department, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}

	
}
