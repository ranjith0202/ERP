package com.xaria.lionerp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.common.ItemEntry;
import com.xaria.lionerp.model.BranchMaster;
import com.xaria.lionerp.model.ItemGroup;

/**
*
* @author Tamil
*
*/
public class ItemMasterLookupController extends BaseController {

	private static Logger _log = Logger.getLogger(ItemMasterLookupController.class);

	protected static GenericManager<ItemGroup, Long> genericManager;
	protected static GenericManager<BranchMaster, Long> branchManager;
	protected static MasterBO masterManager;
	
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		try {
			clearAllError();
			setUserLanguage(request, response);
			
			Map<String, Object> _Map = new HashMap<String, Object>();			
			_Map.put("itemGroupCode", request.getParameter("lookupText"));
			_Map.put("status", request.getParameter("status"));
			_Map.put("groupCodeOnly", request.getParameter("groupOnly"));
			
			_ModelAndView = new ModelAndView("ItemMasterLookup");
			_ModelAndView.addObject("pageContainer", _Map);
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	}

	public List<ItemEntry> getParentItemGroupNavigationt(String parentGrpId) throws Exception{		   
		
			
		 List<ItemEntry> itemGroupEntryList= new ArrayList<ItemEntry>();
		if(parentGrpId != null && parentGrpId.trim().length() > 0) {
			long parentId=Long.valueOf(parentGrpId);

			while(parentId!=0){
					 ItemGroup _ItemGroup = genericManager.get(ItemGroup.class,Long.valueOf(parentId));
					 parentId=_ItemGroup.getParentItemGroupId();
					 ItemEntry _ItemEntry= new ItemEntry();
					 
					 _ItemEntry.setLableValue(_ItemGroup.getItemGroupId() );
					 _ItemEntry.setItemGroupCode(_ItemGroup.getItemGroupCode());
					 _ItemEntry.setItemLevel(_ItemGroup.getItemGroupLevel());
					 _ItemEntry.setLabel(_ItemGroup.getItemGroupNameDesc());
					 _ItemEntry.setSubGroup(_ItemGroup.getHasChildItemGroup());
					 _ItemEntry.setParentItemId(_ItemGroup.getParentItemGroupId());
					 
					 _log.info("item level is-------->"+_ItemEntry.getItemLevel());
					 
					 itemGroupEntryList.add(_ItemEntry);
			}
			
		}	
		return itemGroupEntryList; 
	}
	public List<ItemEntry> getItemGroupListByCode(String itemCode,String level,HttpServletRequest request) throws Exception{		   
		   int length=0;
		   if(null==level) {
			   //length=Helper.getAccGrpCodeByLength(itemCode.length(),fetchCompanyID(request));
			   length=2;
		   } else {
			   length=Helper.getAccGrpCodeByLevel(Integer.valueOf(level),fetchCompanyID(request));
		   }
		   for(int i=0;i<length;i++) {
			   itemCode=itemCode+"_";
		   }
			List<ItemEntry> itemGroupList = masterManager.getItemEntryItemGroupByCode(itemCode,fetchCompanyID(request));
			
		return itemGroupList;
	}

	 public List<ItemEntry> getItemListByGroup(String itemGroupId,HttpServletRequest request) throws Exception{	
		
			long status=1;
			List<ItemEntry> itemList = masterManager.getItemEntryItemList(Long.valueOf(itemGroupId),status,fetchCompanyID(request));
			
			for (ItemEntry itemEntry : itemList) {
				
				if (null != itemEntry.getSubGroup() && itemEntry.getSubGroup().equals('0')) {
					itemEntry.setSubGroup(null);
				}
			}
			
			return itemList;
	 }
	 
	 public List<ItemEntry> getItemMaster(String itemGroupId,String status,HttpServletRequest request) throws Exception{	
			
			List<ItemEntry> itemList = masterManager.getItemMasterList(Long.valueOf(itemGroupId),Long.valueOf(status),fetchCompanyID(request));
			
			for (ItemEntry itemEntry : itemList) {
				
				if (null != itemEntry.getSubGroup() && itemEntry.getSubGroup().equals('0')) {
					itemEntry.setSubGroup(null);
				}
				if(itemEntry.getLabel() != null){
					itemEntry.setLabel(itemEntry.getLabel().replaceAll("[^a-zA-Z0-9]", " "));
				}
				
			}
			
			return itemList;
	 }
	
	public  MasterBO getMasterManager() {
		return masterManager;
	}

	public  void setMasterManager(MasterBO masterManager) {
		ItemMasterLookupController.masterManager = masterManager;
	}


	/*public  GenericManager<ItemHdr, Long> getItemManager() {
		return itemManager;
	}

	public  void setItemManager(GenericManager<ItemHdr, Long> itemManager) {
		ItemLookupController.itemManager = itemManager;
	}

	public  GenericManager<CurrentExchangeRate, Long> getExchangeRateManager() {
		return exchangeRateManager;
	}

	public  void setExchangeRateManager(
			GenericManager<CurrentExchangeRate, Long> exchangeRateManager) {
		ItemLookupController.exchangeRateManager = exchangeRateManager;
	}

	public GenericManager<CurrencyMaster, Long> getCurrencyManager() {
		return currencyManager;
	}

	public void setCurrencyManager(
			GenericManager<CurrencyMaster, Long> currencyManager) {
		ItemLookupController.currencyManager = currencyManager;
	}

	public static GenericManager<ItemCurrentStock, Long> getItemCurrentManager() {
		return itemCurrentManager;
	}

	public static void setItemCurrentManager(
			GenericManager<ItemCurrentStock, Long> itemCurrentManager) {
		if (null != itemCurrentManager) {
			ItemLookupController.itemCurrentManager = itemCurrentManager;
		} else {
			ItemLookupController.itemCurrentManager = null;
		}
	}

	public static GenericManager<ItemAvailableQty, Long> getItmAvlQtyManager() {
		return itmAvlQtyManager;
	}

	public static void setItmAvlQtyManager(
			GenericManager<ItemAvailableQty, Long> itmAvlQtyManager) {
		if (null != itmAvlQtyManager) {
			ItemLookupController.itmAvlQtyManager = itmAvlQtyManager;
		} else {
			ItemLookupController.itmAvlQtyManager = null;
		}
	}*/

	public static GenericManager<ItemGroup, Long> getGenericManager() {
		return genericManager;
	}

	public static void setGenericManager(
			GenericManager<ItemGroup, Long> genericManager) {
		ItemMasterLookupController.genericManager = genericManager;
	}

	public static GenericManager<BranchMaster, Long> getBranchManager() {
		return branchManager;
	}

	public static void setBranchManager(
			GenericManager<BranchMaster, Long> branchManager) {
		if (null != branchManager) {
			ItemMasterLookupController.branchManager = branchManager;
		} else {
			ItemMasterLookupController.branchManager = null;
		}
	}

	   

}

