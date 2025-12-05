package com.xaria.lionerp.controller;

/**
 * 
 * @author Ranjith	 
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

public class ItemGroupNewController extends BaseController {
	protected static MasterBO masterManager;
	protected static GenericManager<ItemGroup, Long> genericManager;
	protected static Logger _log = Logger
			.getLogger(ItemGroupNewController.class);

	/**
	 * Method loadMethod
	 * 
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();
			ItemGroup _ItemGroup = new ItemGroup();

			// Call method - getDefaultValues
			getDefaultValues(_Map, request);
			_ItemGroup.setItemGroupStatus(Long.valueOf(1));
			_ItemGroup.setHasChildItemGroup('0');
			_Map.put("itemGroupSize", 0);
			BindException _BindException = new BindException(_ItemGroup,
					getCommandName(_ItemGroup));
			_ModelAndView = getModelViewObject("ItemGroupNew.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}

	/**
	 * Method save
	 * 
	 * @param request
	 * @param response
	 * @param _ItemGroup
	 * @return
	 * @throws Exception
	 */
	public ModelAndView save(HttpServletRequest request,
			HttpServletResponse response, ItemGroup _ItemGroup)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		String succMsg = "", duplMsg = "", errorMsgCode = "";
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
				
				duplicateFlag = genericManager.isDuplicateRecord("ItemGroup",
						columnNames, valuesList, null, null);
				duplMsg = _ItemGroup.getItemGroupNameDesc().replaceAll("'", "");
				errorMsgCode = "ItemGroup.nameDuplicate";
			} else {
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System
						.currentTimeMillis()));
				_ItemGroup.setRecordModifier(_Modifier);

				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("itemGroupId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_ItemGroup.getItemGroupId().toString());

				duplicateFlag = genericManager.isDuplicateRecord("ItemGroup",
						columnNames, valuesList, idColumnNames, idValuesList);
				duplMsg = _ItemGroup.getItemGroupNameDesc().replaceAll("'", "");
				errorMsgCode = "ItemGroup.nameDuplicate";
				succMsg = "ItemGroup.update";
			}

			if (duplicateFlag != true) {

				if (_ItemGroup.getItemGroupId() == null) {
					succMsg = "ItemGroup.Save";
					_Modifier.setCreatedBy(fetchUserID(request));
					_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
					_ItemGroup.setRecordModifier(_Modifier);
					Map<String, Object> hqlParamMap = new HashMap<String, Object>();
					StringBuilder hqlQueryStReport = new StringBuilder(
							"select max(CAST(itemGroupCode AS int)) as maxItemGroupId"
									+ " from ItemGroup where 1=1");

					hqlParamMap.put("parentItemGroupIdParam",_ItemGroup.getParentItemGroupId());
					hqlQueryStReport.append(" and parentItemGroupId = :parentItemGroupIdParam");

					hqlParamMap.put("companyIdParam", fetchCompanyID(request));
					hqlQueryStReport.append(" and companyId = :companyIdParam");

					String oldMaxCode = genericManager.getMaxCode(hqlQueryStReport.toString(), hqlParamMap);
					String parentCode = "";
					if (_ItemGroup.getParentItemGroupId() != 0) {
						ItemGroup _itemGroupObj = genericManager.get(ItemGroup.class,_ItemGroup.getParentItemGroupId());
						parentCode = _itemGroupObj.getItemGroupCode();
					}

					int levelSize = 4;
					String NewMaxCode = "";

					if (null != oldMaxCode) {
						oldMaxCode = "0" + oldMaxCode;
						NewMaxCode = Helper.getMaxCode(oldMaxCode,Boolean.FALSE, levelSize);
					} else {
						NewMaxCode = Helper.getMaxCode(parentCode,Boolean.TRUE, levelSize);
					}
					_ItemGroup.setItemGroupCode(NewMaxCode);
				}

				_ItemGroup.setItemGroupLevel(1l);
				_ItemGroup.setCompanyId(fetchCompanyID(request));
				_ItemGroup.setHasChildItemGroup('0');
				genericManager.save(_ItemGroup);

				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
						new String[] { _ItemGroup.getItemGroupCode() }));
				_ItemGroup = new ItemGroup();
				_ItemGroup.setItemGroupStatus(1l);

			} else {

				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] { duplMsg }));
			}
			
			// Call method - getDefaultValues
			getDefaultValues(_Map, request);
			BindException _BindException = new BindException(_ItemGroup,
					getCommandName(_ItemGroup));
			_ModelAndView = getModelViewObject("ItemGroupNew.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}

	public ModelAndView viewItem(HttpServletRequest request,
			HttpServletResponse response, ItemGroup _ItemGroup)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();

		try {
			clearAllError();
			StringBuilder _Builder = new StringBuilder();
			List<ItemGroup> itemGroupListView = new ArrayList<ItemGroup>();

			Map<String, Object> hqlParamMap = new HashMap<String, Object>();
			_Builder.append("from ItemGroup where 1=1 ");

			if (_ItemGroup.getItemGroupNameDesc() != null
					&& _ItemGroup.getItemGroupNameDesc().length() > 0) {
				hqlParamMap.put("itemNameParam",_ItemGroup.getItemGroupNameDesc().replaceAll("'", "") + "%");
				_Builder.append(" and itemGroupNameDesc like :itemNameParam");
			}

			if (_ItemGroup.getParentItemGroupId() != null) {
				hqlParamMap.put("itemTypeParam",_ItemGroup.getParentItemGroupId());
				_Builder.append(" and parentItemGroupId =:itemTypeParam");
			}
		
			_Builder.append(" and itemGroupStatus ="+ _ItemGroup.getItemGroupStatus());
			
			_Builder.append(" order by itemGroupNameDesc");
			List<ItemGroup> itemGroupListNew = new ArrayList<ItemGroup>();

			itemGroupListNew = genericManager.getRecordsHQLRaw(_Builder.toString(), hqlParamMap);
			int sno =1;
			ItemGroup _itemNew = new ItemGroup();
			ItemGroup _parentItem = new ItemGroup();
			for (ItemGroup _itemGroup : itemGroupListNew) {
				_itemNew = new ItemGroup();
				_itemNew.setSno(sno);
				sno++;
				if (_itemGroup.getParentItemGroupId() != 0) {
					_parentItem = new ItemGroup();
					_parentItem = genericManager.get(ItemGroup.class,_itemGroup.getParentItemGroupId());
					_itemNew.setParentName(_parentItem.getItemGroupNameDesc().replaceAll("'", ""));
				}
				_itemNew.setItemGroupCode(_itemGroup.getItemGroupCode());
				_itemNew.setItemGroupNameDesc(_itemGroup.getItemGroupNameDesc().replaceAll("'", ""));
				_itemNew.setItemGroupStatus(_itemGroup.getItemGroupStatus());
				_itemNew.setItemGroupId(_itemGroup.getItemGroupId());
				itemGroupListView.add(_itemNew);
			}
			_Map.put("itemGroupListView", itemGroupListView);
			_Map.put("itemGroupListViewSize", itemGroupListView.size());
			_Map.put("showTable", Boolean.TRUE);

			getDefaultValues(_Map, request);

			BindException _BindException = new BindException(_ItemGroup,
					getCommandName(_ItemGroup));
			_ModelAndView = getModelViewObject("ItemGroupNew.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}

		return _ModelAndView;
	}

	public ModelAndView editItemGroup(HttpServletRequest request,
			HttpServletResponse response, ItemGroup _itemGroup)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();

			// Call HB Method - for get Branch
			_itemGroup = genericManager.get(ItemGroup.class,_itemGroup.getItemGroupId());

			// Call method - for getDefaultValues
			getDefaultValues(_Map, request);

			BindException _BindException = new BindException(_itemGroup,
					getCommandName(_itemGroup));
			_ModelAndView = getModelViewObject("ItemGroupNew.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}

	/**
	 * Method getDefaultValues
	 * 
	 * @param _Map
	 * @param request
	 * @throws Exception
	 */
	private void getDefaultValues(Map<String, Object> _Map,
			HttpServletRequest request) throws Exception {
		List<ItemEntry> itemGroupList = masterManager.getItemGroupList(
				Long.valueOf("0"), fetchCompanyID(request));
		Helper.getItemGroupFirstElement(itemGroupList, "C");
		_Map.put("itemGroupList", itemGroupList);
		_Map.put("size", itemGroupList.size());
		_Map.put("statusList", Helper.getKeyList("common_status", null, null));
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		ItemGroupNewController.masterManager = masterManager;
	}

	public static GenericManager<ItemGroup, Long> getGenericManager() {
		return genericManager;
	}

	public static void setGenericManager(
			GenericManager<ItemGroup, Long> genericManager) {
		ItemGroupNewController.genericManager = genericManager;
	}

}