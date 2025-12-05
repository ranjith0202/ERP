package com.xaria.lionerp.controller;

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
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.ItemGroup;


/**
 * 
 * @author Beer
 */

public class ItemSearchController extends BaseController {
	protected static MasterBO masterManager;
	protected GenericManager<ItemGroup, Long> itemGroupManager;	
	protected GenericManager<Item, Long> itemManager;
	protected static Logger _log = Logger.getLogger(ItemSearchController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			Item _Item = new Item();
			_Item.setStatus(1);
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_Item,
					getCommandName(_Item));
			_ModelAndView = getModelViewObject("ItemSearch.jsp", _Map,request,response);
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
    public List<LabelValue> getSubGroup(String parentGroupId) throws Exception {	
		
		if(parentGroupId != null && parentGroupId.trim().length() > 0) {
			
			List<LabelValue> subGroupList = masterManager.getSubGroupList(Long.valueOf(parentGroupId));
			Helper.getFirstElement(subGroupList, "C");
			return subGroupList;
		}	
		
		return null; 
	}
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param _Transporter
	 * @return
	 * @throws Exception
	 */
    public ModelAndView viewItem(HttpServletRequest request,
    		HttpServletResponse response,Item _Item) throws Exception {
    		ModelAndView _ModelAndView = null;				
    		Map<String, Object> _Map = new HashMap<String, Object>();
    		
    		try {
    			clearAllError();	
    			StringBuilder _Builder= new StringBuilder();
    			List<Item> itemGroupList = new ArrayList<Item>();
				
    			 Map<String, Object> hqlParamMap = new HashMap<String, Object>();
    			_Builder.append("from Item where 1=1 ");
    			
    			if(_Item.getItemName() != null && _Item.getItemName().length()>0){
    				hqlParamMap.put("itemNameParam",_Item.getItemName()+"%");
    				_Builder.append(" and itemName like :itemNameParam");
    			}
    			
    			if(_Item.getParentItemId() != null){
    				hqlParamMap.put("itemTypeParam",_Item.getParentItemId().intValue());
    				_Builder.append(" and itemType =:itemTypeParam");
    			}
    			if(_Item.getItemGroupId() != null){
    				hqlParamMap.put("itemSubTypeParam",_Item.getItemGroupId());
    				_Builder.append(" and itemSubType =:itemSubTypeParam ");
    			}
    			
    			_Builder.append(" and status ="+_Item.getStatus());
    			_Builder.append(" order by itemName");
    			List<Item> itemGroupListNew = new ArrayList<Item>();
    			
    			 itemGroupListNew =  itemManager.getRecordsHQLRaw(_Builder.toString(),hqlParamMap);
    			 int sno = 1;
    			 Item _itemNew = new Item();
    			 ItemGroup _itemGroup = new ItemGroup();
    			 for(Item _item:itemGroupListNew){
    				 _itemGroup = new ItemGroup();
    				 _itemNew = new Item();
    				 _itemNew.setSno(sno);
    				 sno++;
    				 if(_item.getItemType() !=0 && _item.getItemType() != null){
    					 _itemGroup =  itemGroupManager.get(ItemGroup.class, Long.valueOf(_item.getItemType()));
        				 _itemNew.setParentName(_itemGroup.getItemGroupNameDesc());
    				 }
    				
    				 if(null != _item.getItemSubType()){
    					 _itemNew.setSubTypeName(_item.getItemGrpobj().getItemGroupNameDesc());
    				 }
    				 
    				 _itemNew.setUomName(_item.getUomObj().getUomName());
    				 _itemNew.setItemName(_item.getItemName());
    				 _itemNew.setBasicPrise(_item.getBasicPrise());
    				 _itemNew.setFrightAmt(_item.getFrightAmt());
    				 _itemNew.setStatus(_item.getStatus());
    				 _itemNew.setItemId(_item.getItemId());
    				 _itemNew.setItemCode(_item.getItemCode());
    				 itemGroupList.add(_itemNew);
    			 }
    		    _Map.put("itemGroupList", itemGroupList);
    		    _Map.put("itemGroupListSize", itemGroupList.size());
    		    _Map.put("showTable",Boolean.TRUE );
    		     
    			getDefaultValues(_Map,request);
    			if(_Item.getParentItemId() != null){
    				List<LabelValue> subGroupList = getSubGroup(String.valueOf(_Item.getParentItemId()));
        	   		_Map.put("subGroupList",subGroupList);
    			}
    			
    			BindException _BindException = new BindException(_Item,
    					getCommandName(_Item));			
    			_ModelAndView = getModelViewObject("ItemSearch.jsp", _Map,request,response);			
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
			
			List<LabelValue> parentGroupList = masterManager.getSubGroupList(Long.valueOf(0));
			Helper.getFirstElement(parentGroupList, "C");
			_Map.put("parentGroupList", parentGroupList);
			
			 List<LabelValue> subGroupList = new ArrayList<LabelValue>();
			 Helper.getFirstElement(subGroupList, "C");
			 _Map.put("subGroupList", subGroupList);
			
			_Map.put("statusList", Helper.getKeyList("common_status", null, null)); 
			
		}
	
		public static MasterBO getMasterManager() {
			return masterManager;
		}

		public static void setMasterManager(MasterBO masterManager) {
			ItemSearchController.masterManager = masterManager;
		}
		public GenericManager<ItemGroup, Long> getItemGroupManager() {
			return itemGroupManager;
		}
		public void setItemGroupManager(GenericManager<ItemGroup, Long> itemGroupManager) {
			this.itemGroupManager = itemGroupManager;
		}
		public GenericManager<Item, Long> getItemManager() {
			return itemManager;
		}
		public void setItemManager(GenericManager<Item, Long> itemManager) {
			this.itemManager = itemManager;
		}
		
		
}
