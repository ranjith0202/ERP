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

import com.xaria.erp.accounting.common.XTDirPath;
import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.controller.BaseController;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.Uom;
import com.xaria.lionerp.validator.UomValidator;

/**
 * 
 * @author Beer
 *
 */

public class UomController extends BaseController{

	protected GenericManager <Uom,Long> genericManager;
	protected static Logger _log = Logger.getLogger(UomController.class);
	String path=XTDirPath.sharePath;
	
	/**
	 * Method loadMethod
	 */

	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response)
		throws Exception {
		ModelAndView _ModelAndView=null;
		Map<String,Object> _Map=new HashMap<String,Object>();
		try {
			
			clearAllError();
			Uom _Uom=new Uom();
			_Uom.setUomStatus('1');
			_Uom.setCompanyId(1l);
			
			//Call - Default Values
			getDefaultValues(_Map);
			_ModelAndView=getModelViewObject("Uom.jsp",_Map,request,response);
			BindException _BindException=new BindException(_Uom,
					getCommandName(_Uom));
			_ModelAndView.addAllObjects(_BindException.getModel());
		}

		catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	}
	
	/**
	 * Method saveOccMethod
	 * @param request
	 * @param response
	 * @param _UomMaster
	 * @return
	 * @throws Exception
	 */	
	
	public ModelAndView saveUomMethod(HttpServletRequest request, HttpServletResponse response, 
			Uom _Uom) throws Exception {
		ModelAndView _ModelAndView=null;
		Map<String, Object> _Map=new HashMap<String, Object>();
		Boolean duplicateFlag=Boolean.FALSE;
		String succMsg = "";

		try {
			
			//Clear All Error values in every objects
			clearAllError();
			
			//Check Duplicate values
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("uomCode");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_Uom.getUomCode().toUpperCase());
			
			//Server side validation - Begins 
			BindException genricErrors = bindObject(request, _Uom,new UomValidator());
		    	
			if (genricErrors.hasErrors()) {
				addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map);
				_ModelAndView = getModelViewObject("Uom.jsp", _Map,request,response);			
				_ModelAndView.addAllObjects(genricErrors.getModel());
				return _ModelAndView;
			}


			if(null == _Uom.getUomId()) {
				
				//Created Time && Created User ID
				RecordModifier _Modifier = new RecordModifier();
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_Uom.setRecordModifier(_Modifier);
				_Uom.setCompanyId(1l);
				
				duplicateFlag = genericManager.isDuplicateRecord("Uom", columnNames,
							valuesList,null,null);
				succMsg = "Uom.save";
			} else {

				succMsg = "Uom.update";
				 
				//Modified Time && Modified User ID
				RecordModifier _Modifier = new RecordModifier();
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_Uom.setRecordModifier(_Modifier);
				_Uom.setCompanyId(1l);
				
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("uomId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_Uom.getUomId().toString());
				duplicateFlag = genericManager.isDuplicateRecord("Uom", columnNames, valuesList,
										idColumnNames,idValuesList);
			}

		 if(duplicateFlag){
			 //Call - Default Values
			 getDefaultValues(_Map);
			 addErrorMessage(Helper.getDynamicMessage("alreadyexists.duplicatecode",
					 new String[]{_Uom.getUomCode().toUpperCase()}));
			 _ModelAndView=getModelViewObject("Uom.jsp",_Map,request,response);
		 }else {
			 //Call - Save Methods
			 genericManager.save(_Uom);
			 _Map=new HashMap<String,Object>();
			 
			 //Puts Success Msg Dynamic Values in Map
			 _Map.put("successMsg",Helper.getDynamicMessage(succMsg,
				 new String[]{_Uom.getUomCode().toUpperCase()}));
			 
			 //Create New Instance for Objects
			 _Uom = new Uom();
			 _Uom.setUomStatus('1');
			 
			 //Call - Default Values
			 getDefaultValues(_Map);
			 _ModelAndView=getModelViewObject("Uom.jsp",_Map,request,response);

		 }
		  BindException _BindException = new BindException(_Uom,getCommandName(_Uom));
		 _ModelAndView.addAllObjects(_BindException.getModel());
		}

		catch(Exception e){
			_log.error(e.getMessage(),e);
		}
		return _ModelAndView;
	 }
	
	/**
	 * Method editUomMethod
	 * @param request
	 * @param response
	 * @param _UomMaster
	 * @return
	 * @throws Exception
	 */	

	public ModelAndView editUomMethod(HttpServletRequest request,HttpServletResponse response, 
			Uom _Uom) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			_Uom = genericManager.get(Uom.class, _Uom.getUomId());
			
			//Call - Default Values
			getDefaultValues(_Map);

			_ModelAndView = getModelViewObject("Uom.jsp", _Map,request,response);
			BindException _BindException = new BindException(_Uom,
					getCommandName(_Uom));
			_ModelAndView.addAllObjects(_BindException.getModel());

		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;

	}
	
	/**
	 * Method getDefaultValues
	 * @param _Map
	 * @throws Exception
	 */	
	
	private void getDefaultValues(Map<String, Object> _Map) throws Exception {
		_Map.put("statusList", Helper.getKeyList("common_status", null, null));
	}
	
	public void setGenericManager(GenericManager<Uom, Long> genericManager) {
		this.genericManager = genericManager;
	}

}