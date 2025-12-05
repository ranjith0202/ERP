package com.xaria.finx.controller;

import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bean.ReferenceData;
import com.xaria.finx.bean.ReloadCache;
import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.util.Helper;
import com.xaria.finx.util.ReferenceDataServices;
/**
 * 
 * @author Guna
 */
public class ReloadCacheController extends BaseController { 
	protected static MasterBO masterManager;
	protected GenericManager<Object, Long> genericManager;	
	protected static Logger _log = Logger.getLogger(ReloadCacheController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			ReloadCache _ReloadCache = new ReloadCache(); 
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);			
			BindException _BindException = new BindException(_ReloadCache,
					getCommandName(_ReloadCache));
			_ModelAndView = getModelViewObject("ReloadCache.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		return _ModelAndView;
	}
	
    /** Method reloadSecondLevelCache
    * @param request
    * @param response
    * @param _relationshipMaster
    * @return
    * @throws Exception
    */	
	public ModelAndView reloadReferenceData(HttpServletRequest request,HttpServletResponse response,
			ReloadCache _ReloadCache)	throws Exception {		
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		Connection _Connection = null;
		try {
			clearAllError();  
			 
				String[] reloadData = _ReloadCache.getReloadReferenceData();
				StringBuilder _Builder = new StringBuilder(20);
				_Map = new HashMap<String, Object>();
				
				if(null != reloadData && reloadData.length > 0) {
					
					for (String refData : reloadData) {
						
						 if("RELATIONSHIP_MASTER".equals(refData)) {
							 ReferenceDataServices.setReferenceData(ReferenceData.RELATIONSHIP_MASTER, masterManager.getRelationshipListDB());
							 _Builder.append(refData);
							 _Builder.append("</br>");
						 } else if("SMSO_BRANCH_MASTER".equals(refData)) {
							 ReferenceDataServices.setReferenceData(ReferenceData.SMSO_BRANCH_MASTER, masterManager.getBranchListDB()); 
							 _Builder.append(refData);
							 _Builder.append("</br>");
						 } else if("APP_DATE_DETAILS".equals(refData)) {
							 
							_Connection = Helper.getReportConnection();
							// ReferenceDataServices.setReferenceData(ReferenceData.APP_DATE_DETAILS, Helper.getAppDateDetails(_Connection)); 
							 _Builder.append(refData);
							 _Builder.append("</br>");
							 
							 Helper.closeConnection(_Connection);
						 }
						
					}
					
					_Map.put("successMsg",_Builder.append("Reference Data reloaded successfully.").toString());
				}  else {
					addErrorMessage("Reference Data Required.");	
				}
				
				
				
				
			_ReloadCache = new ReloadCache();
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_ReloadCache,
					getCommandName(_ReloadCache));
			_ModelAndView = getModelViewObject("ReloadCache.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());	
	    }catch (Exception e) {
	    	
	    	if(null != _Connection && !_Connection.isClosed()) {
	    		Helper.closeConnection(_Connection);
	    	}
	    	
		   _log.error(e.getMessage(), e); throw e;
	    }
	    return _ModelAndView;
    }
	
	 /** Method reloadSecondLevelCache
	    * @param request
	    * @param response
	    * @param _relationshipMaster
	    * @return
	    * @throws Exception
	    */	
		public ModelAndView reloadSecondLevelCache(HttpServletRequest request,HttpServletResponse response,
				ReloadCache _ReloadCache)	throws Exception {		
			ModelAndView _ModelAndView = null;
			Map<String, Object> _Map = new HashMap<String, Object>();	 
			try {
				clearAllError();
				  
				genericManager.clearL2Cache();
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", "Second Level Cache is reloaded successfully.");
				
			_ReloadCache = new ReloadCache();
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_ReloadCache,
					getCommandName(_ReloadCache));
			_ModelAndView = getModelViewObject("ReloadCache.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());	
		    }catch (Exception e) {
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
	
	private void getDefaultValues(Map<String, Object> _Map,	HttpServletRequest request)
	    throws Exception {	 
		
		_Map.put("referenceList", ReferenceDataServices.getReferenceDataKeys()); 
		_log.info("referenceList===>"+_Map.put("referenceList", ReferenceDataServices.getReferenceDataKeys()));
	}  

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		ReloadCacheController.masterManager = masterManager;
	}

	public GenericManager<Object, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<Object, Long> genericManager) {
		this.genericManager = genericManager;
	}

	
	
}	
