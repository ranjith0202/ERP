package com.xaria.lionerp.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
import com.xaria.lionerp.model.PurchaseOrderHdr;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.Uom;

/**
 * 
 * @author Inba
 */

public class GrnController extends BaseController {
	protected static MasterBO masterManager;
	protected GenericManager<GrnHdr, Long> genericManager;
	protected GenericManager<PurchaseOrderHdr, Long> poManager;
	protected GrnBO grnManager;
	protected static Logger _log = Logger.getLogger(GrnController.class);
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
			//_Map.put("grnTyope", "P");
			_GrnHdr.setGrnType("P");
			// Call method - getDefaultValues
			getDefaultValues(_Map, request);
			reCreateGrid(_Map, request, null);

			BindException _BindException = new BindException(_GrnHdr,
					getCommandName(_GrnHdr));
			_ModelAndView = getModelViewObject("Grn.jsp", _Map, request,
					response);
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
				_RecordModifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				succMsg = "grn.save";
			} else {
				_RecordModifier.setModifiedBy(fetchUserID(request));
				_RecordModifier.setModifiedTime(new Timestamp(System.currentTimeMillis()));
				succMsg = "grn.Update";
			}

			_GrnHdr.setRecordModifier(_RecordModifier);

			int size = Integer.valueOf(request.getParameter("totalRowCount"));
			XtObjectFactory _Factory = new XtObjectFactory();
			List<String> gridErrorList = new ArrayList<String>();
			List<Object> objectArrayList = _Factory.createObjects("com.xaria.lionerp.model.GrnDtl", request, 0, size,gridErrorList);

			SortedSet<GrnDtl> grnDtlListNew = new TreeSet<GrnDtl>();
			GrnDtl _GrnDtl = null;
			Double poReceivedQty = 0d;
			for (Object object : objectArrayList) {
				_GrnDtl = (GrnDtl) object;

				if (_GrnDtl.getGrnOrderQty() == null) {
					_GrnDtl.setGrnOrderQty(0.00);
				}
				if (_GrnDtl.getPoRef() == null) {
					_GrnDtl.setPoRef(0l);
				}
				if(_GrnDtl.getDbPoRecQty()== null){
					_GrnDtl.setDbPoRecQty(0d);
				}
				if(_GrnDtl.getPrePoRecQty() == null){
					_GrnDtl.setPrePoRecQty(0d);
				}
				
				poReceivedQty = _GrnDtl.getDbPoRecQty()-_GrnDtl.getPrePoRecQty()+_GrnDtl.getGrnRecdQty();
				_GrnDtl.setPoReceivedQty(poReceivedQty);
				
				if(_GrnDtl.getGrnOrderQty().equals(_GrnDtl.getGrnRecdQty()) ){
					_GrnDtl.setPoStatus('I');
				}else{
					_GrnDtl.setPoStatus('A');
				}
				grnDtlListNew.add(_GrnDtl);
				
			}
			
			_GrnHdr.setGrnDtlList(grnDtlListNew);
			
			// Call Method - for savePrRequest _PurchaseRequestHdr
			Boolean isSuccess = grnManager.saveGrn(request, _GrnHdr);
			
			
			if (isSuccess) {
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,new String[] { _GrnHdr.getGrnNo() }));
				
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
			BindException _BindException = new BindException(_GrnHdr,getCommandName(_GrnHdr));
			_ModelAndView = getModelViewObject("Grn.jsp", _Map, request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			
			throw e;
		}

		return _ModelAndView;
	}

	/**
	 * Method edit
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
		Connection _Connection = null;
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
			PreparedStatement grnDtlPst = null;
			ResultSet grnDtlRst = null;
			String grnDtlQry = "SELECT poh.po_no, im.item_code, im.item_name, um.uom_name,pod.po_dtl_id,pod.po_received_qty,pod.po_order_qty "
					+ "FROM purchase_order_hdr poh,item_master im,uom_master um,grn_dtl gt,purchase_order_dtl pod "
					+ "where gt.po_ref=poh.po_id and im.item_id=gt.grn_item_id and gt.po_item_uom=um.uom_id "
					+ "and gt.po_ref=? and gt.grn_item_id=? and gt.po_item_uom=? and gt.po_dtl_id=pod.po_dtl_id";
			_Connection = Helper.getReportConnection();
			grnDtlPst = _Connection.prepareStatement(grnDtlQry);
			Double remaingQty =0d;
			SortedSet<GrnDtl> grnDtlList = new TreeSet<GrnDtl>();
			for (GrnDtl _GrnDtl : _GrnHdr.getGrnDtlList()) {
				_GrnDtl.setPoRef(_GrnDtl.getPoRef());
				grnDtlPst.setLong(1, _GrnDtl.getPoRef());
				grnDtlPst.setLong(2, _GrnDtl.getGrnItemId());
				grnDtlPst.setLong(3, _GrnDtl.getPoItemUom());
				grnDtlRst = grnDtlPst.executeQuery();
				if (grnDtlRst.next()) {
					
					_GrnDtl.setPoNo(grnDtlRst.getString("po_no"));
					_GrnDtl.setItemCode(grnDtlRst.getString("item_code"));
					_GrnDtl.setItemName(grnDtlRst.getString("item_name"));
					_GrnDtl.setUom(grnDtlRst.getString("uom_name"));
					_GrnDtl.setPoDtlId(grnDtlRst.getLong("po_dtl_id"));
					_GrnDtl.setDbPoRecQty(grnDtlRst.getDouble("po_received_qty"));
					_GrnDtl.setOrderQty(grnDtlRst.getDouble("po_order_qty"));
					remaingQty = _GrnDtl.getOrderQty()-_GrnDtl.getDbPoRecQty();
					_GrnDtl.setGrnOrderQty(remaingQty+_GrnDtl.getGrnRecdQty());
					
				}
				grnDtlRst.close();
					_GrnDtl.setPrePoRecQty(_GrnDtl.getGrnRecdQty());
					grnDtlList.add(_GrnDtl);
				
			}
			grnDtlPst.close();
			if (null != _Connection && !_Connection.isClosed()) {
				Helper.closeConnection(_Connection);
			}
			
			_GrnHdr.setGrnDtlList(grnDtlList);
			
			// Call method - for getDefaultValues
			getDefaultValues(_Map, request);
			if(_GrnHdr.getGrnStatus()==0){
				_Map.put("showSaveButton",Boolean.FALSE);
			}
			reCreateGrid(_Map, request, _GrnHdr.getGrnDtlList());
			BindException _BindException = new BindException(_GrnHdr,getCommandName(_GrnHdr));
			_ModelAndView = getModelViewObject("Grn.jsp", _Map, request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			if (null != _Connection && !_Connection.isClosed()) {
				Helper.closeConnection(_Connection);
			}
			throw e;
		}
		return _ModelAndView;
	}

	/**
	 * Method getItemCode
	 * 
	 * @param poItemId
	 * @param request
	 * @return _Item
	 * @throws Exception
	 */

	public List<GrnHdr> getItemCode(String supplierId,
			HttpServletRequest request) throws Exception {
		if (supplierId != null && supplierId.trim().length() > 0) {

			List<GrnHdr> grnHdrList = masterManager.getpoList(Long.valueOf(supplierId));
			return grnHdrList;
		}
		return null;
	}

	public void reCreateGrid(Map<String, Object> _Map, HttpServletRequest request, SortedSet<GrnDtl> grnDtlDBList)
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
	 * @param request
	 * @param response
	 * @param _GrnHdr
	 * @return
	 * @throws Exception
	 */
	public ModelAndView view(HttpServletRequest request,
			HttpServletResponse response, GrnHdr _GrnHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		Connection _Connection = null;
		try {
			clearAllError();
			_Connection = Helper.getReportConnection();
			List<GrnDtl> grnHdrList = new ArrayList<GrnDtl>();
			GrnDtl _GrnDtl = new GrnDtl();
			PreparedStatement getGrnDtlPst = null;
			ResultSet getGrnDtlRst = null;
			
			String getGrnDtlQry = "select poHdr.po_id,poHdr.po_no,poDtl.po_order_qty,poDtl.po_item_id,poHdr.shipping_id,"
					+ "poHdr.supplier_Id,im.item_id,im.item_code,im.item_name,poDtl.po_item_uom,um.uom_name," 
					+ "poDtl.po_dtl_id,poDtl.po_received_qty,poDtl.po_order_qty,im.item_display_name "
					+ "from  purchase_order_hdr poHdr,purchase_order_dtl poDtl,item_master im,uom_master um  "
					+ "where poHdr.supplier_Id = ? and poHdr.po_Id=poDtl.po_Hdr_Id and "
					+ "poDtl.po_item_id=im.item_id and um.uom_id=poDtl.po_item_uom and " 
					+ "poDtl.po_status not in ('I','D') and poHdr.po_status=0";
			
			getGrnDtlPst = _Connection.prepareStatement(getGrnDtlQry);
			getGrnDtlPst.setLong(1, _GrnHdr.getSupplierId());
			getGrnDtlRst = getGrnDtlPst.executeQuery();
			
			while(getGrnDtlRst.next()){
				
				_GrnDtl = new GrnDtl();
				
				_GrnDtl.setPoId(getGrnDtlRst.getLong("po_id"));
				_GrnDtl.setPoItemId(getGrnDtlRst.getLong("po_item_id"));
				_GrnDtl.setPoNo(getGrnDtlRst.getString("po_no"));
				_GrnDtl.setItemCode(getGrnDtlRst.getString("item_code"));
				_GrnDtl.setItemName(getGrnDtlRst.getString("item_display_name"));
				_GrnDtl.setUom(getGrnDtlRst.getString("uom_name"));
				_GrnDtl.setPoItemUom(getGrnDtlRst.getLong("po_item_uom"));
				_GrnDtl.setOrderQty(getGrnDtlRst.getDouble("po_order_qty"));
				_GrnDtl.setShippingId(getGrnDtlRst.getLong("shipping_id"));
				_GrnDtl.setPoReceivedQty(getGrnDtlRst.getDouble("po_received_qty"));
				_GrnDtl.setPoDtlId(getGrnDtlRst.getLong("po_dtl_id"));
				
				grnHdrList.add(_GrnDtl);
				
			}
			getGrnDtlRst.close();
			getGrnDtlPst.close();
			
			GrnDtl _grnDtl = new GrnDtl();
			SortedSet<GrnDtl> grnDtlSet = new TreeSet<GrnDtl>();
			for (GrnDtl grnDtl : grnHdrList) {
				_grnDtl = new GrnDtl();
				//if ((grnDtl.getOrderQty() - grnDtl.getPoReceivedQty()) > 0) {
					_grnDtl.setPoRef(grnDtl.getPoId());
					_grnDtl.setPoNo(grnDtl.getPoNo());
					_grnDtl.setGrnItemId(grnDtl.getPoItemId());
					_grnDtl.setItemCode(grnDtl.getItemCode());
					_grnDtl.setItemName(grnDtl.getItemName());
					_grnDtl.setUom(grnDtl.getUom());
					_grnDtl.setPoItemUom(grnDtl.getPoItemUom());
					_grnDtl.setGrnOrderQty((grnDtl.getOrderQty() - grnDtl.getPoReceivedQty()));
					_grnDtl.setStockAreaId(grnDtl.getShippingId());
					_grnDtl.setPoDtlId(grnDtl.getPoDtlId());
					grnDtlSet.add(_grnDtl);
				//}
			}
			if (grnDtlSet.size() > 0) {
				reCreateGrid(_Map, request, grnDtlSet);

			} else {
				addErrorMessage(Helper.getStaticMessage("Common.norecord"));
				reCreateGrid(_Map, request, null);
			}

			// Call method - for getDefaultValues
			getDefaultValues(_Map, request);

			BindException _BindException = new BindException(_GrnHdr,
					getCommandName(_GrnHdr));
			_ModelAndView = getModelViewObject("Grn.jsp", _Map, request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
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
		List<LabelValue> supplierList = masterManager.getSupplierList();
		Helper.getFirstElement(supplierList, "C");
		_Map.put("supplierList", supplierList);

		List<LabelValue> departmentList = masterManager.getDepartmentList();
		//Helper.getFirstElement(departmentList, "C");
		_Map.put("departmentList", departmentList);

		List<LabelValue> stockAreaList = masterManager.stockAreaList(fetchCompanyID(request));
		Helper.getFirstElement(stockAreaList, "C");
		_Map.put("stockAreaList", stockAreaList);

		List<LabelValue> transporterList = masterManager.getTransporterList();
		Helper.getFirstElement(transporterList, "C");
		_Map.put("transporterList", transporterList);
		_Map.put("showSaveButton",Boolean.TRUE);
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		GrnController.masterManager = masterManager;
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
		GrnController.uomManager = uomManager;
	}

	public GenericManager<PurchaseOrderHdr, Long> getPoManager() {
		return poManager;
	}

	public void setPoManager(GenericManager<PurchaseOrderHdr, Long> poManager) {
		this.poManager = poManager;
	}

}
