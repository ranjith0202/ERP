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
import com.xaria.lionerp.model.ItemGroup;
import com.xaria.lionerp.model.RecordModifier;

/**
 * 
 * @author Pushparaj S
 */

public class ItemTypeController extends BaseController {
	protected GenericManager<ItemGroup, Long> genericManager;
	protected static Logger _log = Logger.getLogger(ItemTypeController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
	throws Exception {		
	ModelAndView _ModelAndView = null;		
	Map<String, Object> _Map = new HashMap<String, Object>();
	try {			
		 clearAllError();
		 ItemGroup _itemType = new ItemGroup();
		 _itemType.setItemGroupStatus(1l);
		 
		 List<ItemGroup> itemGroupList = genericManager.getManyRecordByQueryObject("GET_ITEM_GROUP_DETAILS",
					new String[]{}, new Object[]{});
			
		    _Map.put("itemGroupList", itemGroupList);
		    _Map.put("itemGroupListSize", itemGroupList.size());
		 
		 //Call method - getDefaultValues
		 getDefaultValues(_Map, request);	
		 
		 BindException _BindException = new BindException(_itemType,
				getCommandName(_itemType));
	     _ModelAndView = getModelViewObject("ItemType.jsp",_Map,request,response);			
		 _ModelAndView.addAllObjects(_BindException.getModel()); 
	} catch (Exception e) {
		_log.error(e.getMessage(), e); throw e;
	}
	return _ModelAndView;
}
	
	/**
     * Method save
     * @param request
     * @param response
     * @param _ItemGroup
     * @return
     * @throws Exception
     */
    public ModelAndView save(HttpServletRequest request,
			HttpServletResponse response,ItemGroup _ItemGroup) throws Exception {	  
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		String succMsg = "",duplMsg = "",errorMsgCode="";
		try { 	
			clearAllError();
			
		     RecordModifier _Modifier = new RecordModifier();
			_Modifier.setCreatedBy(fetchUserID(request));
			_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
			_ItemGroup.setRecordModifier(_Modifier);
			
			boolean duplicateFlag = Boolean.FALSE;
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("itemGroupNameDesc");
			columnNames.add("companyId");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_ItemGroup.getItemGroupNameDesc().replaceAll("'", ""));
			valuesList.add(fetchCompanyID(request).toString());
			
			if (_ItemGroup.getItemGroupId() == null) {
				//Call Method - isDuplicateRecord for checking the duplicate of the ItemGroup name
				duplicateFlag = genericManager.isDuplicateRecord("ItemGroup",
						columnNames, valuesList, null, null);
				duplMsg = _ItemGroup.getItemGroupNameDesc().replaceAll("'", "");
				errorMsgCode = "ItemGroup.nameDuplicate";
			
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_ItemGroup.setRecordModifier(_Modifier);
				succMsg = "ItemGroup.Save";
				
			}else{
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("itemGroupId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_ItemGroup.getItemGroupId().toString());

				//Call Method - isDuplicateRecord for checking the duplicate of the ItemGroup name
				duplicateFlag = genericManager.isDuplicateRecord("ItemGroup",
						columnNames, valuesList,idColumnNames, idValuesList);
				duplMsg = _ItemGroup.getItemGroupNameDesc().replaceAll("'", "");
				errorMsgCode = "ItemGroup.nameDuplicate";				
			
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				_ItemGroup.setRecordModifier(_Modifier);
				succMsg = "ItemGroup.update";			
			}
			
			if(duplicateFlag!=true) {
				
				/* Item Group Code Generation - Begins */
				_ItemGroup.setParentItemGroupId(0l);
				if(_ItemGroup.getItemGroupId() == null){
	            Map<String, Object> hqlParamMap = new HashMap<String, Object>();
				StringBuilder hqlQueryStReport = new StringBuilder("select max(CAST(itemGroupCode AS int)) as maxItemGroupId" +
						" from ItemGroup where 1=1"); 
				
				hqlParamMap.put("parentItemGroupIdParam",_ItemGroup.getParentItemGroupId());
				hqlQueryStReport.append(" and parentItemGroupId = :parentItemGroupIdParam"); 
					
				hqlParamMap.put("companyIdParam",fetchCompanyID(request));
				hqlQueryStReport.append(" and companyId = :companyIdParam"); 
				  
		        String oldMaxCode=genericManager.getMaxCode(hqlQueryStReport.toString(), hqlParamMap);
		        
		        int levelSize= 4;
		        String NewMaxCode="";
	          
		        if(null !=oldMaxCode){
		        	oldMaxCode = "0"+oldMaxCode;
	        	   NewMaxCode=Helper.getMaxCode(oldMaxCode,Boolean.FALSE,levelSize);	
	            }
				     
		        _ItemGroup.setItemGroupCode(NewMaxCode);
				}
				
		        /* Item Group Code Generation - Ends */
				_ItemGroup.setItemGroupNameDesc(_ItemGroup.getItemGroupNameDesc().replaceAll("'", ""));
	            _ItemGroup.setCompanyId(fetchCompanyID(request));
	            _ItemGroup.setHasChildItemGroup('1');
	           //Call method - save item group
	            _ItemGroup.setItemGroupLevel(1l);
			   genericManager.save(_ItemGroup);	
			   _Map = new HashMap<String, Object>();
			   _Map.put("successMsg",Helper.getDynamicMessage(succMsg,
						 new String[]{_ItemGroup.getItemGroupCode()}));
			   _ItemGroup = new ItemGroup();
			   _ItemGroup.setItemGroupStatus(1l);
			} else {
				
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] {duplMsg}));
			}			
		 //_ItemGroup.setHasChildItemGroup('Y');
		 _ItemGroup.setHasChildItemGroup('1');
		 
		 List<ItemGroup> itemGroupList = genericManager.getManyRecordByQueryObject("GET_ITEM_GROUP_DETAILS",
					new String[]{}, new Object[]{});
		 
		    _Map.put("itemGroupList", itemGroupList);
		    _Map.put("itemGroupListSize", itemGroupList.size());
		    
		    
		 //Call method - getDefaultValues
		 getDefaultValues(_Map,request);	
		 BindException _BindException = new BindException(_ItemGroup,
								getCommandName(_ItemGroup));			
		_ModelAndView = getModelViewObject("ItemType.jsp", _Map, request, response);			
		_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
	    }		
		return _ModelAndView;
	}

	/**
	 * Method editItemTypeMethod
	 * @param request
	 * @param response
	 * @param _FxDeposit
	 * @return
	 * @throws Exception
	 */
    public ModelAndView editItemTypeMethod(HttpServletRequest request,
    	HttpServletResponse response,ItemGroup _itemGroup) throws Exception {
    	ModelAndView _ModelAndView = null;
    	Map<String, Object> _Map = new HashMap<String, Object>(); 
    	try { 			
    		clearAllError();
    		
    		_itemGroup = genericManager.get(ItemGroup.class,
    				_itemGroup.getItemGroupId());
    		
    		List<ItemGroup> itemGroupList = genericManager.getManyRecordByQueryObject("GET_ITEM_GROUP_DETAILS",
					new String[]{}, new Object[]{});
			
			_Map.put("itemGroupList", itemGroupList);
		    _Map.put("itemGroupListSize", itemGroupList.size());
    		//Call Method - for getDefaultValues
    		getDefaultValues(_Map, request);
    		BindException _BindException = new BindException(_itemGroup,
    				getCommandName(_itemGroup));
    		_ModelAndView = getModelViewObject("ItemType.jsp", _Map,request,response);	
    		_ModelAndView.addAllObjects(_BindException.getModel());
    	} catch (Exception e) {
    		_log.error(e.getMessage(), e); throw e;
    	}
    	
    	return _ModelAndView;
    }
    
    /**
	 * Method deleteMethod
	 * @param request
	 * @param response
	 * @param _FxDeposit
	 * @return
	 * @throws Exception
	 *//*
    public ModelAndView deleteMethod(HttpServletRequest request,
    	HttpServletResponse response,ItemGroup _itemGroup) throws Exception {
    	ModelAndView _ModelAndView = null;
    	Map<String, Object> _Map = new HashMap<String, Object>();
    	String succMsg = "";
		try {
			_itemGroup = genericManager.get(ItemGroup.class,
    				_itemGroup.getItemGroupId());
		    
			String updateQry="update ItemGroup set itemGroupStatus="+2l+" where itemGroupId="+_itemGroup.getItemGroupId();
			genericManager.updateRecordByQry(updateQry, null);
			succMsg="ItemGroup.Delete";
			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
					 new String[]{_itemGroup.getItemGroupCode()}));
    		List<ItemGroup> itemGroupList = genericManager.getManyRecordByQueryObject("GET_ITEM_GROUP_DETAILS",
					new String[]{}, new Object[]{});
			
			_Map.put("itemGroupList", itemGroupList);
		    _Map.put("itemGroupListSize", itemGroupList.size());
		    _itemGroup = new ItemGroup();
			   _itemGroup.setItemGroupStatus(1l);
    		//Call Method - for getDefaultValues
    		getDefaultValues(_Map, request);
    		BindException _BindException = new BindException(_itemGroup,
    				getCommandName(_itemGroup));
    		_ModelAndView = getModelViewObject("ItemType.jsp", _Map,request,response);	
    		_ModelAndView.addAllObjects(_BindException.getModel());
    	} catch (Exception e) {
    		_log.error(e.getMessage(), e); throw e;
    	}
    	
    	return _ModelAndView;
    }*/
    
    /**
	 * Method searchMethod
	 * @param request
	 * @param response
	 * @param _FxDeposit
	 * @return
	 * @throws Exception
	 */
    public ModelAndView searchMethod(HttpServletRequest request,
    	HttpServletResponse response,ItemGroup _itemGroup) throws Exception {
    	ModelAndView _ModelAndView = null;
    	Map<String, Object> _Map = new HashMap<String, Object>(); 
    	try { 			
    		clearAllError();
    		
    		List<ItemGroup> itemGroupList = genericManager.getManyRecordByQueryObject("GET_ITEM_NAME_SEARCH",
					new String[] { "itemGroupNameDescParam","itemGroupStatusParam" },
					new Object[] {_itemGroup.getItemGroupNameDesc().replaceAll("'", "") + "%",_itemGroup.getItemGroupStatus() });
			
			_Map.put("itemGroupList", itemGroupList);
		    _Map.put("itemGroupListSize", itemGroupList.size());
    		//Call Method - for getDefaultValues
    		getDefaultValues(_Map, request);
    		BindException _BindException = new BindException(_itemGroup,
    				getCommandName(_itemGroup));
    		_ModelAndView = getModelViewObject("ItemType.jsp", _Map,request,response);	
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

public GenericManager<ItemGroup, Long> getGenericManager() {
	return genericManager;
}

public void setGenericManager(GenericManager<ItemGroup, Long> genericManager) {
	this.genericManager = genericManager;
}

}
