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
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.ItemGroup;
import com.xaria.lionerp.model.ItemRateDtl;
import com.xaria.lionerp.model.ItemRateDtlHistory;
import com.xaria.lionerp.model.ItemRateHdr;
import com.xaria.lionerp.model.ItemTaxDtl;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.validator.ItemValidator;
/**
 * 
 * @author Vijay
 */
public class ItemController extends BaseController {
	
	protected GenericManager<Item, Long> genericManager;
	protected GenericManager<ItemRateHdr, Long> itemRateHdrManager;
	protected GenericManager<ItemGroup, Long> itemGroupManager;
	
	protected  MasterBO masterManager;
	private ServicesBO serviceManager;
	protected static Logger _log = Logger.getLogger(StateController.class);	

    
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {		
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {			
			 clearAllError();
			 Item _item = new Item();
			 _item.setStatus(1);
			 //_item.setItemType(1);
			 _item.setItemCode("Auto Number");
		   	 _Map.put("isAutoGen", Boolean.TRUE);
		   	 _item.setFreightType(1);
			 //Call method - getDefaultValues
			 getDefaultValues(_Map, request);	
			 List<LabelValue> subGroupList = new ArrayList<LabelValue>();
			 Helper.getFirstElement(subGroupList, "C");
			 _Map.put("subGroupList", subGroupList);
			 BindException _BindException = new BindException(_item,
					getCommandName(_item));
		     _ModelAndView = getModelViewObject("Item.jsp",_Map,request,response);			
			 _ModelAndView.addAllObjects(_BindException.getModel()); 
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	}

	/**
	 * Method saveMethod
	 */
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response,Item _item)
			throws Exception {
			ModelAndView _ModelAndView = null;
			Map<String, Object> _Map = new HashMap<String, Object>();		
			String succMsg = "",duplMsg = "",errorMsgCode=""; 			
			try { 	
				clearAllError();
				boolean duplicateFlag = Boolean.FALSE;
				RecordModifier _Modifier = new RecordModifier();
				boolean editFlag = Boolean.FALSE;
				/* Validate - for Server Side Validation - Begins */
				BindException genricErrors = bindObject(request, _item 
											,new ItemValidator());
				
				if (genricErrors.hasErrors()) {					
					addErrorMessage(Helper.getStaticMessage("Common.MainErrorMsg"));
					
					//Call method - getDefaultValues
					getDefaultValues(_Map,request);					 		
					_ModelAndView = getModelViewObject("Item.jsp", 
									_Map,request,response);			
					_ModelAndView.addAllObjects(genricErrors.getModel());
					
			}  
				/* validate - for Server Side Validation - Ends */
				
				List<ItemRateDtl> _itemRateHdrOldList = new ArrayList<ItemRateDtl>();//For New Item Rate Dtls Insert
				
				List<String> columnNames = new ArrayList<String>();
				columnNames.add("itemDisplayName");
				List<String> valuesList = new ArrayList<String>();
				valuesList.add(_item.getItemGroupName()+"-"+_item.getItemName());
				
				if (_item.getItemId() == null) {
					
					//Call Method - isDuplicateRecord for checking the duplicate of the Item name
					/*duplicateFlag = genericManager.isDuplicateRecord("Item",
							columnNames, valuesList, null, null);
					duplMsg = _item.getItemName();
					errorMsgCode = "item.duplicate";*/
				
					_Modifier.setCreatedBy(fetchUserID(request));
					_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
					_item.setRecordModifier(_Modifier);
					succMsg = "item.save";
				} else {
					_Modifier.setCreatedBy(fetchUserID(request));
					_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
					List<String> idColumnNames = new ArrayList<String>();
					idColumnNames.add("itemId");
					List<String> idValuesList = new ArrayList<String>();
					idValuesList.add(_item.getItemId().toString());

					//Call Method - isDuplicateRecord for checking the duplicate of the Item name
					/*duplicateFlag = genericManager.isDuplicateRecord("Item",
							columnNames, valuesList,idColumnNames, idValuesList);
					duplMsg = _item.getItemName();
					errorMsgCode = "item.duplicate";	*/			
				
					_Modifier.setModifiedBy(fetchUserID(request));
					_Modifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
					_item.setRecordModifier(_Modifier);
					succMsg = "item.update";			
				}
				
				if (duplicateFlag) {
					addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
							new String[] {duplMsg}));
				} else {
					
					_item.setCompanyId(1l);
					Long branchId=fetchHomeBranchID(request);
					Long finYearId=fetchFinancialID(request);
				ItemGroup _itemGroup = itemGroupManager.get(ItemGroup.class, _item.getItemSubType());
				_item.setItemDisplayName(_itemGroup.getItemGroupNameDesc()+"-"+_item.getItemName());
				
				if(_item.getItemId() != null){
					Item newItem = new Item();
					newItem = genericManager.get(Item.class, _item.getItemId());
					_item.setBasicPrise(newItem.getBasicPrise());
					_item.setFrightAmt(newItem.getFrightAmt());
					_item.setFreightType(newItem.getFreightType());
					_item.setFreightPer(newItem.getFreightPer());
					editFlag = Boolean.TRUE;
					Timestamp curTime = new Timestamp(System.currentTimeMillis());
					Map<String, Object> hqlParamMap = new HashMap<String, Object>();			
					String query = "FROM ItemRateHdr WHERE status=:statusParam and itemId=:itemIdParam";
					hqlParamMap.put("statusParam", 1);
					hqlParamMap.put("itemIdParam", _item.getItemId());
					List<ItemRateHdr> _itemRateHdrList = itemRateHdrManager.getRecordsHQLRaw(query, hqlParamMap);
					ItemRateDtlHistory _ItemRateDtlHistory = new ItemRateDtlHistory();
					List<ItemRateDtlHistory> saveItemRateHis = new ArrayList<ItemRateDtlHistory>();
					for(ItemRateHdr _ItemRateHdr:_itemRateHdrList){
						for(ItemRateDtl _Dtl:_ItemRateHdr.getItemRateDtlList()){
							_ItemRateDtlHistory = new ItemRateDtlHistory();
							_ItemRateDtlHistory.setItemId(_ItemRateHdr.getItemId());
							_ItemRateDtlHistory.setEffectiveDate(_ItemRateHdr.getEffectiveDate());
							_ItemRateDtlHistory.setMinQty(_Dtl.getMinQty());
							_ItemRateDtlHistory.setMaxQty(_Dtl.getMaxQty());
							_ItemRateDtlHistory.setItemRate(_Dtl.getItemRate());
							_ItemRateDtlHistory.setUomId(_Dtl.getUomId());
							_ItemRateDtlHistory.setBasicAmount(_Dtl.getBasicAmount());
							_ItemRateDtlHistory.setExciseDty(_Dtl.getExciseDty());
							_ItemRateDtlHistory.setCst(_Dtl.getCst());
							_ItemRateDtlHistory.setVat(_Dtl.getVat());
							_ItemRateDtlHistory.setVat2(_Dtl.getVat2());
							_ItemRateDtlHistory.setFreightAmt(_Dtl.getFreightAmt());
							_ItemRateDtlHistory.setModifiedBy(fetchUserID(request));
							_ItemRateDtlHistory.setModifiedTime(curTime);
							saveItemRateHis.add(_ItemRateDtlHistory);
							_itemRateHdrOldList.add(_Dtl);
						}
						_ItemRateHdr.setStatus(0);
						_Modifier.setModifiedBy(fetchUserID(request));
						_Modifier.setModifiedTime(curTime);
						_ItemRateHdr.setRecordModifier(_Modifier);
						serviceManager.saveItemRtRequest(_ItemRateHdr,saveItemRateHis,request);
					}
					
				}
				Map<Long, Long> taxIdMap = new HashMap<Long, Long>();
				if(_item.getExDutyId() != null){
					taxIdMap.put(1l,_item.getExDutyId());
				}
				if(_item.getCstId() != null){
					taxIdMap.put(2l,_item.getCstId());
				}
				if(_item.getVatId() != null){
					taxIdMap.put(3l,_item.getVatId());
				}
				if(null !=_item.getItemSubType()){
					_item.setItemGroupId(_item.getItemSubType());
				}
								
				serviceManager.saveItem(_item,branchId,finYearId,editFlag,_itemRateHdrOldList,taxIdMap);
					
					_Map = new HashMap<String, Object>();
					_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
							 new String[]{_item.getItemCode()}));
					_item = new Item();
					_item.setStatus(1);
					//_item.setItemType(1);
					 List<LabelValue> subGroupList = new ArrayList<LabelValue>();
					 Helper.getFirstElement(subGroupList, "C");
					 _Map.put("subGroupList", subGroupList);
					_item.setFreightType(1);
				}	
				    _item.setItemCode("Auto Number");
				    _Map.put("isAutoGen", Boolean.TRUE);
				
				//Call method - getDefaultValues
				getDefaultValues(_Map,request);
				BindException _BindException = new BindException(_item,
						getCommandName(_item));
				_ModelAndView = getModelViewObject("Item.jsp", _Map,request,response);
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
    
    public ModelAndView editItemMethod(HttpServletRequest request,HttpServletResponse response,
    		Item _item) throws Exception {
    	ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>(); 		
		try { 			
			clearAllError();
			
			//Call HB Method - for get Item
	    	_item = genericManager.get(Item.class,_item.getItemId()); 
	    	Map<String, Object> _hqlParam = new HashMap<String, Object>();
			_item.setItemGroup(_item.getItemGrpobj().getItemGroupCode().trim());
			_item.setItemGroupName(_item.getItemGrpobj().getItemGroupNameDesc());
			_hqlParam.put("itemIdParam",_item.getItemId());
			String getTaxList = "from ItemRateHdr where status=1 and itemId =:itemIdParam";
			List<ItemRateHdr> itemRateHdrList =   itemRateHdrManager.getRecordsHQLRaw(getTaxList, _hqlParam);
			ItemRateHdr _itemRateHdr = new ItemRateHdr();
			//TreeSet<ItemTaxDtl> itemTaxDtlList = new TreeSet<ItemTaxDtl>();
			for(ItemRateHdr _itemRateHdrObj :itemRateHdrList ){
				_itemRateHdr = itemRateHdrManager.get(ItemRateHdr.class,_itemRateHdrObj.getItemRateId());
			}
			
			List<LabelValue> subGroupList = getSubGroup(String.valueOf(_item.getItemType()));
			_Map.put("subGroupList", subGroupList);
			_item.setItemSubType(_item.getItemSubType());
			for(ItemTaxDtl _taxDtl:_itemRateHdr.getItemTaxDtlList() ){
				if(_taxDtl.getTaxGroupId() == 1l){
					_item.setExDutyId(_taxDtl.getTaxId());
				}
				if(_taxDtl.getTaxGroupId() == 2l){
					_item.setCstId(_taxDtl.getTaxId());
				}
				if(_taxDtl.getTaxGroupId() == 3){
					_item.setVatId(_taxDtl.getTaxId());
				}
			}
			//Call method - for getDefaultValues	
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_item,
						getCommandName(_item));
			_ModelAndView = getModelViewObject("Item.jsp", _Map,request,response);	
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	}
	
    public List<LabelValue> getSubGroup(String parentGroupId) throws Exception {	
		
		if(parentGroupId != null && parentGroupId.trim().length() > 0) {
			
			/*long parentGroupIdVal = Long.valueOf(parentGroupId);
			List<LabelValue> subGroupList = masterManager.getSubGroupList(parentGroupIdVal);
			Helper.getFirstElement(subGroupList, "C");
			
			return subGroupList;*/
			
			List<LabelValue> subGroupList = new ArrayList<LabelValue>();
			String qry = "SELECT item_group_name,item_group_id FROM item_group  where  parent_item_group_id = "+parentGroupId;
			Connection _Connection = Helper.getReportConnection();
			
			PreparedStatement pst = _Connection.prepareStatement(qry);
			ResultSet rst = pst.executeQuery();
			while(rst.next()){
				LabelValue _lable = new LabelValue();
				_lable.setLabel(rst.getString(1));
				_lable.setLableValue(rst.getLong(2));
				subGroupList.add(_lable);
			}
			rst.close();
			pst.close();
			Helper.closeConnection(_Connection);
			Helper.getFirstElement(subGroupList, "C");
			
			return subGroupList;
		}	
			
		
		return null; 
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
		//_Map.put("itemTypeList", Helper.getKeyList("common_status", null, null)); 
		_Map.put("taxList", Helper.getKeyList("tax_list", null, null)); 
		_Map.put("freightTypeList", Helper.getKeyList("deduct_type", null, null)); 
		long companyId=fetchCompanyID(request);
		List<LabelValue> uomList = masterManager.getUomList();
		Helper.getFirstElement(uomList, "C");
		_Map.put("uomList", uomList);
		
		List<LabelValue> itemGroupList = masterManager.itemGroupList(companyId);
		Helper.getFirstElement(itemGroupList, "C");
		_Map.put("itemGroupList", itemGroupList);
		List<LabelValue> exDutyTaxList = masterManager.getTaxMasterListByTaxGroup(1L);
		Helper.getFirstElement(exDutyTaxList, "C");
		_Map.put("exDutyTaxList", exDutyTaxList);	
		List<LabelValue> cstTaxList = masterManager.getTaxMasterListByTaxGroup(2L);
		Helper.getFirstElement(cstTaxList, "C");
		_Map.put("cstTaxList", cstTaxList);	
		List<LabelValue> vatTaxList = masterManager.getTaxMasterListByTaxGroup(3L);
		Helper.getFirstElement(vatTaxList, "C");
		_Map.put("vatTaxList", vatTaxList);	
		
		List<LabelValue> parentGroupList = masterManager.getSubGroupList(Long.valueOf(0));
		Helper.getFirstElement(parentGroupList, "C");
		_Map.put("parentGroupList", parentGroupList);
		
	}


	public GenericManager<Item, Long> getGenericManager() {
		return genericManager;
	}


	public void setGenericManager(
			GenericManager<Item, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}

	public GenericManager<ItemRateHdr, Long> getItemRateHdrManager() {
		return itemRateHdrManager;
	}

	public void setItemRateHdrManager(
			GenericManager<ItemRateHdr, Long> itemRateHdrManager) {
		this.itemRateHdrManager = itemRateHdrManager;
	}

	public GenericManager<ItemGroup, Long> getItemGroupManager() {
		return itemGroupManager;
	}

	public void setItemGroupManager(GenericManager<ItemGroup, Long> itemGroupManager) {
		this.itemGroupManager = itemGroupManager;
	}
	
	
	
}
