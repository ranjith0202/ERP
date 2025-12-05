package com.xaria.lionerp.controller;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.GrnBO;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.XtObjectFactory;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.GrnDtl;
import com.xaria.lionerp.model.GrnHdr;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.Uom;

/**
 * 
 * @author Ranjith
 */

public class GrnWithoutPoController extends BaseController {
	protected static MasterBO masterManager;
	protected GenericManager<GrnHdr, Long> genericManager;
	protected GrnBO grnManager;
	protected static GenericManager<Item, Long> itemManager;
	protected static Logger _log = Logger.getLogger(GrnWithoutPoController.class);
	int GRID_DEFAULT_ROWS = Helper.getApplicationParamInt("COMMON_GRID_DEFAULT_ROWS");
	protected static GenericManager<Uom, Long> uomManager;

	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();

		try {
			clearAllError();
			GrnHdr _GrnHdr = new GrnHdr();
			String currDateStr = Helper.getCurrentDateString();
			_GrnHdr.setGrnDateStr(currDateStr);
			_GrnHdr.setInvDateStr(currDateStr);
			_GrnHdr.setDcDateStr(currDateStr);
			_GrnHdr.setGrnNo("Auto Number");
			_Map.put("isAutoGen", Boolean.TRUE);
			_GrnHdr.setGrnType("N");
			getDefaultValues(_Map, request);
			reCreateGrid(_Map, request, null);

			BindException _BindException = new BindException(_GrnHdr,
					getCommandName(_GrnHdr));
			_ModelAndView = getModelViewObject("GrnWithoutPo.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}

	/**
	 * 
	 * @param _Map
	 * @param request
	 * @param grnDtlDBList
	 * @throws Exception
	 */
	public void reCreateGrid(Map<String, Object> _Map,
			HttpServletRequest request, SortedSet<GrnDtl> grnDtlDBList)
			throws Exception {
		SortedSet<GrnDtl> grnDtlList = new TreeSet<GrnDtl>();
		GrnDtl _grnDtl = null;
		if (null == grnDtlDBList) {

			for (int i = 0; i < GRID_DEFAULT_ROWS; i++) {
				_grnDtl = new GrnDtl();
				grnDtlList.add(_grnDtl);
			}
		} else {
			grnDtlList = grnDtlDBList;
		}
		_Map.put("grnDtlList", grnDtlList);
		_Map.put("grnDtlListSize", grnDtlList.size());

	}

	/**
	 * 
	 * @param itemId
	 * @param request
	 * @return
	 * @throws Exception
	 */
	public Item getItemCode(String itemId, HttpServletRequest request)
			throws Exception {

		if (itemId != null && itemId.trim().length() > 0) {

			Item _Item = itemManager.get(Item.class,
					Long.valueOf(itemId.trim()));

			return _Item;
		}

		return null;
	}

	/**
	 * 
	 * @param request
	 * @param response
	 * @param _GrnHdr
	 * @return
	 * @throws Exception
	 */
	public ModelAndView save(HttpServletRequest request,
			HttpServletResponse response, GrnHdr _GrnHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		String succMsg = "";
		try {
			clearAllError();
			if (null != _GrnHdr && _GrnHdr.getGrnDateStr().trim().length() > 0) {
				_GrnHdr.setGrnDate(Helper.getDateFromString(
						DateFormat.DB_DATE_FORMAT, _GrnHdr.getDcDateStr()));
			}

			if (null != _GrnHdr && _GrnHdr.getInvDateStr().trim().length() > 0) {
				_GrnHdr.setInvDate(Helper.getDateFromString(
						DateFormat.DB_DATE_FORMAT, _GrnHdr.getInvDateStr()));
			}

			if (null != _GrnHdr && _GrnHdr.getDcDateStr().trim().length() > 0) {
				_GrnHdr.setDcDate(Helper.getDateFromString(
						DateFormat.DB_DATE_FORMAT, _GrnHdr.getDcDateStr()));
			}

			_GrnHdr.setBranchId(fetchHomeBranchID(request));
			_GrnHdr.setFinYearId(fetchFinancialID(request));
			_GrnHdr.setCompanyId(fetchCompanyID(request));
			_GrnHdr.setGrnStatus(1);

			RecordModifier _RecordModifier = new RecordModifier();

			if (_GrnHdr.getGrnId() == null) {
				_RecordModifier.setCreatedBy(fetchUserID(request));
				_RecordModifier.setCreatedTime(new Timestamp(System
						.currentTimeMillis()));
				succMsg = "grn.save";
			} else {
				_RecordModifier.setModifiedBy(fetchUserID(request));
				_RecordModifier.setModifiedTime(new Timestamp(System
						.currentTimeMillis()));
				succMsg = "grn.Update";
			}

			_GrnHdr.setRecordModifier(_RecordModifier);

			int size = Integer.valueOf(request.getParameter("totalRowCount"));
			XtObjectFactory _Factory = new XtObjectFactory();
			List<String> gridErrorList = new ArrayList<String>();
			List<Object> objectArrayList = _Factory.createObjects(
					"com.xaria.lionerp.model.GrnDtl", request, 0, size,
					gridErrorList);

			SortedSet<GrnDtl> grnDtlListNew = new TreeSet<GrnDtl>();
			GrnDtl _GrnDtl = null;

			for (Object object : objectArrayList) {
				_GrnDtl = (GrnDtl) object;
				_GrnDtl.setGrnOrderQty(0d);
				grnDtlListNew.add(_GrnDtl);

			}

			_GrnHdr.setGrnDtlList(grnDtlListNew);

			// Call Method - for savePrRequest _PurchaseRequestHdr
			Boolean isSuccess = grnManager.saveGrn(request, _GrnHdr);

			if (isSuccess) {

				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
						new String[] { _GrnHdr.getGrnNo() }));

				_GrnHdr = new GrnHdr();
				_GrnHdr.setGrnDateStr(Helper.getApplicationDateStr());
				_GrnHdr.setInvDateStr(Helper.getApplicationDateStr());
				_GrnHdr.setDcDateStr(Helper.getApplicationDateStr());
				_GrnHdr.setGrnNo("Auto Number");
				_Map.put("isAutoGen", Boolean.TRUE);
				reCreateGrid(_Map, request, null);
			} else {
				addErrorMessage(Helper.getStaticMessage("grn.ErrorOnSave"));
			}

			// Call method - getDefaultValues
			getDefaultValues(_Map, request);
			BindException _BindException = new BindException(_GrnHdr,
					getCommandName(_GrnHdr));
			_ModelAndView = getModelViewObject("GrnWithoutPo.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);

			throw e;
		}

		return _ModelAndView;
	}

	/**
	 * 
	 * @param request
	 * @param response
	 * @param _GrnHdr
	 * @return
	 * @throws Exception
	 */

	public ModelAndView edit(HttpServletRequest request,
			HttpServletResponse response, GrnHdr _GrnHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();
			_GrnHdr = genericManager.get(GrnHdr.class, _GrnHdr.getGrnId());

			if (null != _GrnHdr.getGrnDate()) {
				_GrnHdr.setGrnDateStr(Helper.getStringFromDate(
						DateFormat.DB_DATE_FORMAT, _GrnHdr.getGrnDate()));
			}
			if (null != _GrnHdr.getInvDate()) {
				_GrnHdr.setInvDateStr(Helper.getStringFromDate(
						DateFormat.DB_DATE_FORMAT, _GrnHdr.getInvDate()));
			}
			if (null != _GrnHdr.getDcDate()) {
				_GrnHdr.setDcDateStr(Helper.getStringFromDate(
						DateFormat.DB_DATE_FORMAT, _GrnHdr.getDcDate()));
			}
			// Call method - for getDefaultValues
			getDefaultValues(_Map, request);
			if (_GrnHdr.getGrnStatus() == 0) {
				_Map.put("showSaveButton", Boolean.FALSE);
			}
			reCreateGrid(_Map, request, _GrnHdr.getGrnDtlList());
			BindException _BindException = new BindException(_GrnHdr,
					getCommandName(_GrnHdr));
			_ModelAndView = getModelViewObject("GrnWithoutPo.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);

			throw e;
		}
		return _ModelAndView;
	}

	/**
	 * 
	 * @param request
	 * @param response
	 * @param _GrnHdr
	 * @return
	 * @throws Exception
	 */

	private void getDefaultValues(Map<String, Object> _Map,
			HttpServletRequest request) throws Exception {
		List<LabelValue> supplierList = masterManager.getSupplierList();
		Helper.getFirstElement(supplierList, "C");
		_Map.put("supplierList", supplierList);

		List<LabelValue> departmentList = masterManager.getDepartmentList();
		_Map.put("departmentList", departmentList);

		List<LabelValue> stockAreaList = masterManager
				.stockAreaList(fetchCompanyID(request));
		Helper.getFirstElement(stockAreaList, "C");
		_Map.put("stockAreaList", stockAreaList);

		List<LabelValue> uomList = masterManager.getUomList();
		Helper.getFirstElement(uomList, "C");
		_Map.put("uomList", uomList);

		List<LabelValue> transporterList = masterManager.getTransporterList();
		Helper.getFirstElement(transporterList, "C");
		_Map.put("transporterList", transporterList);

		_Map.put("showSaveButton", Boolean.TRUE);
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		GrnWithoutPoController.masterManager = masterManager;
	}

	public GrnBO getGrnManager() {
		return grnManager;
	}

	public void setGrnManager(GrnBO grnManager) {
		this.grnManager = grnManager;
	}

	public GenericManager<GrnHdr, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<GrnHdr, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public static GenericManager<Uom, Long> getUomManager() {
		return uomManager;
	}

	public static void setUomManager(GenericManager<Uom, Long> uomManager) {
		GrnWithoutPoController.uomManager = uomManager;
	}

	public static GenericManager<Item, Long> getItemManager() {
		return itemManager;
	}

	public static void setItemManager(GenericManager<Item, Long> itemManager) {
		GrnWithoutPoController.itemManager = itemManager;
	}

}
