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
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.controller.BaseController;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Company;
import com.xaria.lionerp.model.RecordModifier;


/**
 * 
 * @author Beer
 *
 */
public class CompanyController extends BaseController{
	protected GenericManager<Company, Long> genericManager; 
	protected static MasterBO masterManager;
    protected static Logger _log = Logger.getLogger(CompanyController.class);
    
    /**
     * Method loadMethod
     */    
    public ModelAndView loadMethod(HttpServletRequest request,
		HttpServletResponse response) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		
		try {	
			clearAllError();
			Company _Company = new Company();
			
			_Company.setRegsnDateString(Helper.getCurrentDateString());
			_Company.setBookBeginDateString(Helper.getCurrentDateString());
			_Company.setStatus(1);
			
			if(fetchCompanyID(request)>0){
		    _Company=genericManager.get(Company.class, fetchCompanyID(request));
			_Company.setCompanyId(fetchCompanyID(request));
			_Company.setCompanyCode(_Company.getCompanyCode());
			_Company.setCompanyName(_Company.getCompanyName());
			}
			//Call method - for getDefaultValues
			getDefaultValues(_Map,request,_Company);				
			BindException _BindException = new BindException(_Company,
				getCommandName(_Company));
		_ModelAndView = getModelViewObject("Company.jsp", _Map,request,response);			
		_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
   }
   
    /**
     * Method getState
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
    * Method saveCompany
    * @param request
    * @param response
    * @param _companyMaster
    * @return
    * @throws Exception
    */
    
    public ModelAndView save(HttpServletRequest request,
		HttpServletResponse response,Company _Company) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();		
		String succMsg = ""; 
		try { 	
			
			clearAllError();
			
			boolean duplicateFlag = Boolean.FALSE;
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("companyCode");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_Company.getCompanyCode()); 
			
			if(_Company.getCompanyId() == null) { 
				
				 //Call Method - isDuplicateRecord for checking the duplicate of the NameEng
				 duplicateFlag = genericManager.isDuplicateRecord("Company",
						 columnNames,valuesList,null,null);
				 //duplMsg=_Company.getCompanyCode();
				 
				 if (!duplicateFlag) {
					 columnNames = new ArrayList<String>();
					 columnNames.add("companyName");
					 valuesList = new ArrayList<String>();
					 valuesList.add(_Company.getCompanyName());  
					 
					 //Call Method - isDuplicateRecord for checking the duplicate of the NameEng
					 duplicateFlag = genericManager.isDuplicateRecord("Company", 
							 columnNames,valuesList,null,null);
					 //duplMsg=_Company.getCompanyName();
				 }
				 
				 if(!duplicateFlag && (_Company.getShortName()!= null && 
						 _Company.getShortName().trim().length() > 0)) { 
					 columnNames = new ArrayList<String>();
					 columnNames.add("shortName");
					 valuesList = new ArrayList<String>();
					 valuesList.add(_Company.getShortName());
					 
					//Call Method - isDuplicateRecord for checking the duplicate of the Arabic Name
					 duplicateFlag = genericManager.isDuplicateRecord("Company", columnNames,
								valuesList,null,null);
					 //duplMsg=_Company.getShortName(); 
			    }
				
				 
			 	RecordModifier _Modifier = new RecordModifier();
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_Company.setRecordModifier(_Modifier);
				
				succMsg = "Company.save";
		   } else { 
			   List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("companyId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_Company.getCompanyId().toString());
				
				//Call Method - isDuplicateRecord for checking the duplicate of the Code
				duplicateFlag = genericManager.isDuplicateRecord("Company", columnNames,
						valuesList,idColumnNames,idValuesList);
				
				//duplMsg=_Company.getCompanyCode();
				
				if (!duplicateFlag&& (_Company.getCompanyName()!= null && 
						_Company.getCompanyName().trim().length() > 0)){
					 columnNames = new ArrayList<String>();
					 columnNames.add("companyName");
					 valuesList = new ArrayList<String>();
					 valuesList.add(_Company.getCompanyName());  
					 
					 //Call Method - isDuplicateRecord for checking the duplicate of the NameEng
					 duplicateFlag = genericManager.isDuplicateRecord("Company", columnNames,
								valuesList,idColumnNames,idValuesList);
					 //duplMsg=_Company.getCompanyName();
				 }
				
				 if(!duplicateFlag && (_Company.getShortName()!= null && 
						 _Company.getShortName().trim().length() > 0)) { 
					 columnNames = new ArrayList<String>();
					 columnNames.add("shortName");
					 valuesList = new ArrayList<String>();
					 valuesList.add(_Company.getShortName());
					 
					//Call Method - isDuplicateRecord for checking the duplicate of the Arabic Name
					 duplicateFlag = genericManager.isDuplicateRecord("Company", columnNames,
								valuesList,idColumnNames,idValuesList);
					 //duplMsg=_Company.getShortName(); 
			    }
				 
				 RecordModifier _Modifier = new RecordModifier();
					_Modifier.setModifiedBy(fetchUserID(request));
					_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
					_Company.setRecordModifier(_Modifier);
					
				succMsg = "Company.update";
			}
			
			_Company.setBookBeginDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT, _Company.getBookBeginDateString()));
			_Company.setRegsnDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT, _Company.getRegsnDateString()));
			
		
			//Call Method - for Save Company
			genericManager.save(_Company);
			
			_Map = new HashMap<String, Object>();
			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
					 new String[]{_Company.getCompanyCode()}));
			 
			 _Company = new Company();
			 _Company.setStatus(1);		
			 _Company.setRegsnDateString(Helper.getCurrentDateString());
			 _Company.setBookBeginDateString(Helper.getCurrentDateString());
			
			//Call method - for getDefaultValues	
			getDefaultValues(_Map,request,_Company);
			BindException _BindException = new BindException(_Company,
									getCommandName(_Company));
			_ModelAndView = getModelViewObject("Company.jsp", _Map,request,response);		
			_ModelAndView.addAllObjects(_BindException.getModel());
			
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
	    }
		return _ModelAndView;
	}
    
  /**
   * Method editCompanyMethod
   * @param request
   * @param response
   * @param _companyMaster
   * @return
   * @throws Exception
   */
    public ModelAndView editCompanyMethod(HttpServletRequest request,
		HttpServletResponse response, Company _Company) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 
		
		try { 			
			clearAllError();
			
			//Call HB Method - for get Company
			_Company = genericManager.get(Company.class,
												_Company.getCompanyId()); 
		
			
			_Company.setBookBeginDateString(Helper.getStringFromDate(
					DateFormat.DB_DATE_FORMAT, _Company
							.getBookBeginDate()));						
			_Company.setRegsnDateString(Helper.getStringFromDate(
					DateFormat.DB_DATE_FORMAT, _Company.getRegsnDate()));
		
			//Call method - for getDefaultValues	
			getDefaultValues(_Map,request,_Company);
			List<LabelValue> stateList = getState(String.valueOf(_Company.getCountryId()));
	   		_Map.put("stateList",stateList);
			BindException _BindException = new BindException(_Company,
						getCommandName(_Company));
			_ModelAndView = getModelViewObject("Company.jsp", _Map,request,response);	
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
         HttpServletRequest request,Company _company) throws Exception {
		_Map.put("statusList", Helper.getKeyList("common_status", null, null)); 
			
			List<LabelValue> countryList = masterManager.getCountryList();
			Helper.getFirstElement(countryList, null);
			_Map.put("countryList", countryList);
			
			List<LabelValue> stateList = masterManager.getCurStateList(_company.getCompanyId());
			Helper.getFirstElement(stateList, "C");
			_Map.put("stateList", stateList);
			
			List<LabelValue> currencyList = masterManager.getCurrencyList();
			Helper.getFirstElement(currencyList, null);
			_Map.put("defList", currencyList);

	}
 
 	public GenericManager<Company, Long> getGenericManager() {
 		return genericManager;
 	}

 	public void setGenericManager(GenericManager<Company, Long> genericManager) {
 		this.genericManager = genericManager;
 	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		CompanyController.masterManager = masterManager;
	}

}
