package com.xaria.lionerp.controller;

/**
 * 
 * @author Thiru	 
 *
 */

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
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.common.ItemEntry;
import com.xaria.lionerp.model.ItemGroup;
import com.xaria.lionerp.model.RecordModifier;

public class ItemGroupController extends BaseController {
	protected static GenericManager<ItemGroup, Long> genericManager;
	protected static MasterBO masterManager;	
    protected static Logger _log = Logger.getLogger(ItemGroupController.class);   
        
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
			ItemGroup _ItemGroup = new ItemGroup();
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);			
			_ItemGroup.setItemGroupStatus(Long.valueOf(0));			
			_ItemGroup.setHasChildItemGroup('1');			
	     	_Map.put("itemGroupSize", 0);
			BindException _BindException = new BindException(_ItemGroup,
					getCommandName(_ItemGroup));
			_ModelAndView = getModelViewObject("ItemGroup.jsp", _Map, request, response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
    }
   
    /**
     * Method getItemGroupList
     * @param parentItemGroupId
     * @param request
     * @return
     * @throws Exception
     */
    public List<ItemEntry> getItemGroupList(String parentItemGroupId,
    HttpServletRequest request) throws Exception {		
    	try {
	    	if(!"".equals(parentItemGroupId)) {
	    		
	    		//Call method - get item group
				ItemGroup _ItemGroup = genericManager.get(ItemGroup.class, 
						  Long.valueOf(parentItemGroupId));
				  
				  if(_ItemGroup !=null) {
					  
					  List<ItemEntry> itemGroupList = masterManager.getItemGroupList(_ItemGroup.getItemGroupId(),fetchCompanyID(request));
				
					 /* if (null != _ItemGroup.getHasChildItemGroup() && _ItemGroup.getHasChildItemGroup().equals('1')) {
						  
						  Helper.getItemGroupFirstElement(itemGroupList, "N");				 
						  ItemEntry firstElement = itemGroupList.get(0);
						  firstElement.setParentItemId(_ItemGroup.getItemGroupId());
						  firstElement.setItemLevel(_ItemGroup.getItemGroupLevel());
						  itemGroupList.set(0, firstElement);
					 
						  for(int i=0;i<itemGroupList.size();i++) {
							itemGroupList.get(i).setParentName(_ItemGroup.getItemGroupNameDesc());						
						  }
					  } else {
						  
						  ItemEntry firstElement = new ItemEntry();
						  firstElement.setParentItemId(_ItemGroup.getItemGroupId());
						  firstElement.setItemLevel(_ItemGroup.getItemGroupLevel());
						  firstElement.setLabel(_ItemGroup.getItemGroupNameDesc());
						  //firstElement.setLabel(_ItemGroup.get);
						  itemGroupList.add(firstElement);
					 
						  	 
					  }*/
					  
					  Helper.getItemGroupFirstElement(itemGroupList, "N");				 
					  ItemEntry firstElement = itemGroupList.get(0);
					  firstElement.setParentItemId(_ItemGroup.getItemGroupId());
					  firstElement.setItemLevel(_ItemGroup.getItemGroupLevel());
					  firstElement.setSubGroup(_ItemGroup.getHasChildItemGroup().charValue());
					  itemGroupList.set(0, firstElement);
					 
					  if(itemGroupList.get(0).getSubGroup().equals('0')){
						  return null;
					  }
					  
					  for(int i=0;i<itemGroupList.size();i++) {
						itemGroupList.get(i).setParentName(_ItemGroup.getItemGroupNameDesc());						
					  }
				
					return itemGroupList;
				  }
	    	}	
    	} catch (Exception e) {
    		_log.error(e.getMessage(), e); throw e;
		}
    	return null; 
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
		//	System.out.println(_ItemGroup.getItemGroupNameDesc());
			valuesList.add(_ItemGroup.getItemGroupNameDesc().replace(",", ""));
			valuesList.add(fetchCompanyID(request).toString());
			
			if (_ItemGroup.getItemGroupId() == null) {		
				
				//Call Method - isDuplicateRecord for checking the duplicate of the Arabic Name
				duplicateFlag = genericManager.isDuplicateRecord("ItemGroup", 
						columnNames, valuesList, null, null);
				duplMsg=_ItemGroup.getItemGroupNameDesc().replaceAll(",", "");
				errorMsgCode = "ItemGroup.nameDuplicate";
			}
			
			if(duplicateFlag!=true) {
				
				if(Long.valueOf(request.getParameter("size")) == 1) {
					_ItemGroup.setItemGroupLevel((Long.valueOf(request.getParameter("itemLevel"))+1));
			        _ItemGroup.setParentItemGroupId(Long.valueOf(request.getParameter("groupid").trim()));
				} else {
					_ItemGroup.setItemGroupLevel(Long.valueOf(request.getParameter("itemLevel")));
					_ItemGroup.setParentItemGroupId(Long.valueOf(request.getParameter("parentItemGrpId")));
		       }
				
				/* Item Group Code Generation - Begins */
	            Map<String, Object> hqlParamMap = new HashMap<String, Object>();
				StringBuilder hqlQueryStReport = new StringBuilder("select max(CAST(itemGroupCode AS int)) as maxItemGroupId" +
						" from ItemGroup where 1=1"); 

				hqlParamMap.put("parentItemGroupIdParam",_ItemGroup.getParentItemGroupId());
				hqlQueryStReport.append(" and parentItemGroupId = :parentItemGroupIdParam"); 
					
				hqlParamMap.put("companyIdParam",fetchCompanyID(request));
				hqlQueryStReport.append(" and companyId = :companyIdParam"); 
				  
		        String oldMaxCode=genericManager.getMaxCode(hqlQueryStReport.toString(), hqlParamMap);
		        String parentCode="";
		        if(_ItemGroup.getParentItemGroupId() !=0) {
		          ItemGroup _itemGroupObj=genericManager.get(ItemGroup.class,
		        		  _ItemGroup.getParentItemGroupId());
		          parentCode=_itemGroupObj.getItemGroupCode();
		        } 
		        						
		        int levelSize=Helper.getAccGrpCodeByLevel(Integer.valueOf(
		        		(_ItemGroup.getItemGroupLevel().toString())),fetchCompanyID(request));   
		        String NewMaxCode="";
	          
		        if(null !=oldMaxCode){
		        	oldMaxCode = "0"+oldMaxCode;
	        	   NewMaxCode=Helper.getMaxCode(oldMaxCode,Boolean.FALSE,levelSize);	
	            } else {
	        	   NewMaxCode=Helper.getMaxCode(parentCode,Boolean.TRUE,levelSize);	
	           }
				     
		        _ItemGroup.setItemGroupCode(NewMaxCode);
		        /* Item Group Code Generation - Ends */
		        
	            _ItemGroup.setItemGroupStatus(Long.valueOf(1));
	            _ItemGroup.setCompanyId(fetchCompanyID(request));
	            //_ItemGroup.setHasChildItemGroup('1');
	           //Call method - save item group
	            _ItemGroup.setItemGroupNameDesc(_ItemGroup.getItemGroupNameDesc().replace(",", ""));
			   genericManager.save(_ItemGroup);		
			   succMsg = "ItemGroup.Save";			
			   _Map = new HashMap<String, Object>();
			   _Map.put("successMsg",Helper.getDynamicMessage(succMsg,
						 new String[]{_ItemGroup.getItemGroupCode()}));
			   _ItemGroup = new ItemGroup();
			} else {
				
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] {duplMsg}));
				_ItemGroup.setItemGroupNameDesc("");
			}			
		 _ItemGroup.setHasChildItemGroup('Y');
		 _ItemGroup.setHasChildItemGroup('1');
		 
		 //Call method - getDefaultValues
		 getDefaultValues(_Map,request);	
		 BindException _BindException = new BindException(_ItemGroup,
								getCommandName(_ItemGroup));			
		_ModelAndView = getModelViewObject("ItemGroup.jsp", _Map, request, response);			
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
    private void getDefaultValues(Map<String, Object> _Map,HttpServletRequest request) 
    	throws Exception {		
    	 List<ItemEntry> itemGroupList = masterManager.getItemGroupList(
    			 Long.valueOf("0"),fetchCompanyID(request));
    	 Helper.getItemGroupFirstElement(itemGroupList, "N");
 		_Map.put("itemGroupList", itemGroupList);
 		_Map.put("size", itemGroupList.size());
 		_Map.put("subGroupApplicable", Helper.getKeyList("is_true",
 				null, null));
 		//fetchRightsDetails(request, _Map);
	}

    public GenericManager<ItemGroup, Long> getGenericManager() {
    	return genericManager;
    }

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		ItemGroupController.masterManager = masterManager;
	}

	public static void setGenericManager(
			GenericManager<ItemGroup, Long> genericManager) {
		ItemGroupController.genericManager = genericManager;
	}

}