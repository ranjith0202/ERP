package com.xaria.finx.controller;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bean.BroadCast;
import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.common.Application;
import com.xaria.finx.model.BroadCastMessage;
import com.xaria.finx.model.RecordModifier;
import com.xaria.finx.util.Helper;
/**
 * 
 * @author Venkatesh
 */
public class BroadCastMsgController extends BaseController {
	protected GenericManager<BroadCastMessage, Long> genericManager;
	protected static Logger _log = Logger.getLogger(BroadCastMsgController.class);	
	
	/**
	 * Method loadMethod
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response)
	throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			BroadCastMessage _broadCastMessage = new BroadCastMessage();
			
			// Call method - getDefaultValues
			getDefaultValues(_Map,_broadCastMessage,request);		
			BindException _BindException = new BindException(_broadCastMessage,
					getCommandName(_broadCastMessage));
			_ModelAndView = getModelViewObject("BroadCastMessage.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		 }
		return _ModelAndView;
	}
	
	/**
	 * Method save
	 * @param request
	 * @param response
	 * @param _countryMaster
	 * @return
	 * @throws Exception
	 */
	public ModelAndView save(HttpServletRequest request,
		HttpServletResponse response,BroadCastMessage _broadCastMessage) throws Exception {		
		ModelAndView _ModelAndView = null;		    
		Map<String, Object> _Map = new HashMap<String, Object>();		    
		String succMsg = "";
		try { 	
	    	clearAllError();

   			RecordModifier _Modifier = new RecordModifier();
			
			if(_broadCastMessage.getBroadCasdId() == null) {					
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_broadCastMessage.setRecordModifier(_Modifier);

			} else {
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_broadCastMessage.setRecordModifier(_Modifier);

			}
			
			if(_broadCastMessage.getBroadCastStatus().equals('I')){
				succMsg = "BroadCastMsg.stopped";
			} else {
				succMsg = "BroadCastMsg.started";
			 }
			
			//Call method - save
			genericManager.save(_broadCastMessage);
			
			if(_broadCastMessage.getBroadCastStatus().equals('B')) {
				 Application.broadCast = new BroadCast('B',_broadCastMessage.getMessage());
			} else {
				 Application.broadCast = null;
			}
			
			
			
			_Map = new HashMap<String, Object>();
		    _Map.put("successMsg", Helper.getDynamicMessage(succMsg,
				      new String[] { }));
		    _broadCastMessage = new BroadCastMessage();
		    
		    //Call method - getDefaultValues
		    getDefaultValues(_Map,_broadCastMessage,request);	
		
			 BindException _BindException = new BindException(_broadCastMessage,
					 getCommandName(_broadCastMessage));			
			_ModelAndView = getModelViewObject("BroadCastMessage.jsp", _Map, request, response);			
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
	private void getDefaultValues(Map<String, Object> _Map,BroadCastMessage _broadCastMessage,
			HttpServletRequest request) throws Exception {
		_Map.put("statusList", Helper.getKeyList("common_status", null, null));
		 Map<String, Object> hqlParamMap = new HashMap<String, Object>();
		 
		 //Query -for based on companyIdParam
		 String fetchMsgQry = " from  BroadCastMessage "; 		
	
		   //Call Method - getRecordsHQLRaw
		   List<BroadCastMessage> objectList = genericManager.getRecordsHQLRaw(
				   								fetchMsgQry, hqlParamMap);
		   if(objectList.size() > 0) {
			   BroadCastMessage _BroadCastMessage = objectList.get(0);
			   _broadCastMessage.setBroadCasdId(_BroadCastMessage.getBroadCasdId()); 
			   _broadCastMessage.setBroadCastStatus(_BroadCastMessage.getBroadCastStatus());   
			   _broadCastMessage.setMessage(_BroadCastMessage.getMessage());
		   }
		
	}

	public GenericManager<BroadCastMessage, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<BroadCastMessage, Long> genericManager) {
		this.genericManager = genericManager;
	}

}
