package com.xaria.lionerp.controller;

import java.sql.Connection;
import java.sql.Date;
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
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.XtObjectFactory;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.ItemRateDtl;
import com.xaria.lionerp.model.ItemRateDtlHistory;
import com.xaria.lionerp.model.ItemRateHdr;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.TaxGroup;

public class ItemRateController extends BaseController {

	protected GenericManager<ItemRateHdr, Long> genericManager;
	protected GenericManager<Item, Long> itemManager;
	protected GenericManager<ItemRateDtl, Long> itemRateDtlManager;
	protected  MasterBO masterManager;
	private ServicesBO serviceManager;
	protected static Logger _log = Logger.getLogger(ItemRateController.class);	
	int GRID_DEFAULT_ROWS = Helper.getApplicationParamInt("COMMON_GRID_DEFAULT_ROWS");
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();
			ItemRateHdr _ItemRateHdr = new ItemRateHdr();
			
			getDefaultValues(_Map, request);
			reCreateGrid(_Map, request);
			BindException _BindException = new BindException(_ItemRateHdr,
					getCommandName(_ItemRateHdr));
			_ModelAndView = getModelViewObject("ItemRate.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}

		return _ModelAndView;
	}
	
	/*
	 * view 
	 */
	
	public ModelAndView viewItemStock(HttpServletRequest request,HttpServletResponse response,
			ItemRateHdr _ItemRateHdr) throws Exception {			
			ModelAndView _ModelAndView = null;	
			Connection _Connection = null;
			PreparedStatement ps = null;
			PreparedStatement dtlPs = null;
			ResultSet rs = null;
			ResultSet dtlRS = null;
			PreparedStatement taxDtlPst = null;
			ResultSet taxDtlRst = null;
			StringBuilder fetchTdsRep = new StringBuilder();
			Map<String, Object> _Map = new HashMap<String, Object>();
			ItemRateHdr _ItemRateHdrNew=null;
			List<ItemRateHdr> itemRateHdrList = new ArrayList<ItemRateHdr>();
			SortedSet<ItemRateDtl> itemRateDtlList = new TreeSet<ItemRateDtl>();
			try {
				clearAllError();	
			       
				_Connection =  Helper.getReportConnection();
				
				fetchTdsRep.append("select a.item_rate_id as rateHdrId,a.effective_date as effectdate,a.item_group_id as groupid," +
						"b.item_group_name as groupname,a.item_id as itemid,c.item_name as itemname,c.item_code as itemcode from item_rate_hdr a," +
						"item_group b,item_master c where a.item_group_id=b.item_group_id and a.item_id=c.item_id " +
						"and a.item_group_id =? and a.status = 1");			
				
				ps = _Connection.prepareStatement(fetchTdsRep.toString());	
				ps.setLong(1, _ItemRateHdr.getItemGroupId());
				rs = ps.executeQuery();
				String rateDtlQry = "select a.*,b.uom_code,b.uom_name from item_rate_dtl a, uom_master b where a.uom_id=b.uom_id and rate_hdr_id=?";
				
				String getTaxListQry = "SELECT itd.tax_group_id, tm.tax_per FROM item_tax_dtl itd,tax_master tm where item_rate_hdr_id=? and tm.tax_id= itd.tax_id";
				
				List<Long> idList = new ArrayList<Long>();
				//List<ItemRateDtl> itemTaxList = new ArrayList<ItemRateDtl>();
				
				while (rs.next()) {
					idList.add(rs.getLong("itemid"));
					
					itemRateDtlList = new TreeSet<ItemRateDtl>();
					_ItemRateHdrNew = new ItemRateHdr();
					_ItemRateHdrNew.setItemRateId(rs.getLong("rateHdrId"));
					_ItemRateHdrNew.setItemGroupId(rs.getLong("groupid"));
					_ItemRateHdrNew.setItemGroupName(rs.getString("groupname"));
					_ItemRateHdrNew.setItemId(rs.getLong("itemid"));
					_ItemRateHdrNew.setItemName(rs.getString("itemname"));
					_ItemRateHdrNew.setItemCode(rs.getString("itemcode"));
					
					// Date to string 
					_ItemRateHdrNew.setEffDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,rs.getDate("effectdate")));
					
					dtlPs = _Connection.prepareStatement(rateDtlQry);
					dtlPs.setLong(1, _ItemRateHdrNew.getItemRateId());
					dtlRS = dtlPs.executeQuery();
					
					while (dtlRS.next()) {
						ItemRateDtl	itemRateDtlObj = new ItemRateDtl();
						itemRateDtlObj.setRateDtlId(dtlRS.getLong("rate_dtl_id"));
						itemRateDtlObj.setRateHdrId(dtlRS.getLong("rate_hdr_id"));
						itemRateDtlObj.setMinQty(dtlRS.getInt("min_qty"));
						itemRateDtlObj.setMaxQty(dtlRS.getInt("max_qty"));
						itemRateDtlObj.setItemRate(dtlRS.getFloat("item_rate"));
						itemRateDtlObj.setUomCode(dtlRS.getString("uom_code"));
						itemRateDtlObj.setUomName(dtlRS.getString("uom_name"));
						itemRateDtlObj.setBasicAmount(dtlRS.getFloat("basic"));
						
						taxDtlPst = _Connection.prepareStatement(getTaxListQry);
						taxDtlPst.setLong(1, _ItemRateHdrNew.getItemRateId());
						taxDtlRst = taxDtlPst.executeQuery();
						
						while(taxDtlRst.next()){
							
							if(taxDtlRst.getLong("tax_group_id") == 1){
								itemRateDtlObj.setExciseDty(itemRateDtlObj.getBasicAmount() * taxDtlRst.getFloat("tax_per") /100);
							}
							if(taxDtlRst.getLong("tax_group_id") == 2){
								itemRateDtlObj.setCst(itemRateDtlObj.getBasicAmount() * taxDtlRst.getFloat("tax_per") /100);
							}
							if(taxDtlRst.getLong("tax_group_id") == 3){
								itemRateDtlObj.setVat(itemRateDtlObj.getBasicAmount() * taxDtlRst.getFloat("tax_per") /100);
							}
						}
						taxDtlRst.close();
						taxDtlPst.close();
						
						itemRateDtlObj.setFreightAmt(dtlRS.getFloat("freight_amt"));
						itemRateDtlObj.setFreightType(dtlRS.getInt("freight_type"));
						itemRateDtlObj.setFrieghtPer(dtlRS.getFloat("freight_per"));
						itemRateDtlList.add(itemRateDtlObj);

					}
					dtlRS.close();
					dtlPs.close();
					
					_ItemRateHdrNew.setItemRateDtlList(itemRateDtlList);
					_ItemRateHdrNew.setDtlListSize(itemRateDtlList.size()+1);
					itemRateHdrList.add(_ItemRateHdrNew);
				}
				rs.close();
				ps.close();
				
				String itemFetchQry = "select a.item_group_id as groupid,b.item_group_name as groupname," +
						"a.item_id as itemid,a.item_name as itemname,a.item_code from item_master a,item_group b where " +
						"a.item_group_id=b.item_group_id and a.item_group_id=? and item_id not in(select item_id from item_rate_hdr where status=1)";
				PreparedStatement itemPs = _Connection.prepareStatement(itemFetchQry);
				itemPs.setLong(1, _ItemRateHdr.getItemGroupId());
				ResultSet itemRS = itemPs.executeQuery();
				while (itemRS.next()) {

					_ItemRateHdrNew = new ItemRateHdr();
					_ItemRateHdrNew.setItemRateId(null);
					_ItemRateHdrNew.setItemGroupId(itemRS.getLong("groupid"));
					_ItemRateHdrNew.setItemGroupName(itemRS.getString("groupname"));
					_ItemRateHdrNew.setItemId(itemRS.getLong("itemid"));
					_ItemRateHdrNew.setItemName(itemRS.getString("itemname"));	
					_ItemRateHdrNew.setItemCode(itemRS.getString("item_code"));	
					_ItemRateHdrNew.setDtlListSize(2);
					itemRateHdrList.add(_ItemRateHdrNew);
				}
				itemRS.close();
				itemPs.close();
				if(itemRateHdrList.size()>0){
				//	_Map.put("itemTaxList",itemTaxList);
					
					_Map.put("itemGroupNameDesc", _ItemRateHdr.getItemGroupNameVal());
					_Map.put("itemGroupName", _ItemRateHdrNew.getItemGroupName());
					_Map.put("showTable", Boolean.TRUE);
					_Map.put("itemRateDtlList", itemRateHdrList);
					_Map.put("itemRateDtlListSize", itemRateHdrList.size());
				}else{
					addErrorMessage(Helper.getStaticMessage("Common.norecord"));
				}
				
				
				//Connection - Connection closed
				Helper.closeConnection(_Connection);
				
				//Call method - getDefaultValues
				
				getDefaultValues(_Map,request);
				BindException _BindException = new BindException(_ItemRateHdr,
						getCommandName(_ItemRateHdr));
			    _ModelAndView = getModelViewObject("ItemRate.jsp",_Map,request,response);			
				_ModelAndView.addAllObjects(_BindException.getModel()); 
			} catch (Exception e) {			
	    		_log.error(e.getMessage(), e);     			
				if(_Connection != null && !_Connection.isClosed()) {
					Helper.closeConnection(_Connection);
				}
	    	}
			return _ModelAndView;
		} 	
	
	/*
	 * save
	 */
	/**
	 * Method saveItemRtRequest
	 * @param request
	 * @param response
	 * @param _ItemRateHdr
	 * @return
	 * @throws Exception
	 */
	public ModelAndView saveItemRtRequest(HttpServletRequest request,HttpServletResponse response,
			ItemRateHdr _ItemRateHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();	
		String succMsg = "",errMsg="";
		boolean iserrMsg=Boolean.FALSE;
		List<ItemRateDtlHistory> saveItemRateHis = new ArrayList<ItemRateDtlHistory>();
		try {
			 
			clearAllError();
			RecordModifier _Modifier = new RecordModifier();
			Timestamp curTime = new Timestamp(System.currentTimeMillis());
					
			//Call Method - for getGridValues prDtlList
			SortedSet<ItemRateDtl> itemRtDtlList = null;
			
			/* ------- validation for Date ------- */
			if(null !=_ItemRateHdr.getItemRateId()) {
			if (null != _ItemRateHdr.getEffDateStr() && _ItemRateHdr.getEffDateStr().trim().length() > 0) {
				_ItemRateHdr.setEffectiveDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT, 
						_ItemRateHdr.getEffDateStr()));
			}	
			ItemRateHdr _ItemRateHdrOldNew = genericManager.get(ItemRateHdr.class, _ItemRateHdr.getItemRateId());
			if( null != _ItemRateHdrOldNew.getEffectiveDate() && 
					(_ItemRateHdrOldNew.getEffectiveDate().compareTo(_ItemRateHdr.getEffectiveDate())==1) ) {
				errMsg = "ItemRate.dateCheck";
				iserrMsg = Boolean.TRUE;
			}
			
			if(iserrMsg) {
				addErrorMessage(Helper.getDynamicMessage(errMsg,
						new String[] {}));
				
				getDefaultValues(_Map,request);
				_Map.put("showPrint", Boolean.FALSE);
				BindException _BindException = new BindException(_ItemRateHdr,
						getCommandName(_ItemRateHdr));
				_ModelAndView = getModelViewObject("ItemRateSetting.jsp", _Map,request,response);
				_ModelAndView.addAllObjects(_BindException.getModel());
				return _ModelAndView;
			}
			}

			/* ------- validation for Date ends ------- */
			if(!request.getParameter("oldEffectDate").equals(_ItemRateHdr.getEffDateStr())) {
				if(null !=_ItemRateHdr.getItemRateId()) {

					ItemRateHdr _ItemRateHdrOld = genericManager.get(ItemRateHdr.class, _ItemRateHdr.getItemRateId());
					_ItemRateHdrOld.setStatus(0);
					_Modifier.setModifiedBy(fetchUserID(request));
					_Modifier.setModifiedTime(curTime);
					_ItemRateHdrOld.setRecordModifier(_Modifier);
					
					serviceManager.saveItemRtRequest(_ItemRateHdrOld,null,request);
				}
				 itemRtDtlList = getGridValues(_ItemRateHdr, request,true);
				 
				 _ItemRateHdr.setItemRateId(null);			 
			}
			else {
				 itemRtDtlList = getGridValues(_ItemRateHdr, request,false);
			}		
	
		    _ItemRateHdr.setItemRateDtlList(itemRtDtlList);
			_ItemRateHdr.setCompanyId(fetchCompanyID(request));	
			
			_ItemRateHdr.setItemGroupId(_ItemRateHdr.getItemGroupId());
			_ItemRateHdr.setItemId(_ItemRateHdr.getItemId());
			_ItemRateHdr.setEffectiveDate(new Date(System.currentTimeMillis()));
			_ItemRateHdr.setStatus(1);
			if (null != _ItemRateHdr.getEffDateStr() && _ItemRateHdr.getEffDateStr().trim().length() > 0) {
				_ItemRateHdr.setEffectiveDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT, 
						_ItemRateHdr.getEffDateStr()));
			}			
			
			if(_ItemRateHdr.getItemRateId() == null) {
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(curTime);	
				succMsg="ItemRate.Save";
			} else {
				
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(curTime);
				succMsg="ItemRate.Update";
			}
			
			_ItemRateHdr.setRecordModifier(_Modifier);
			
			if(_ItemRateHdr.getItemRateId() != null){
				ItemRateDtlHistory _ItemRateDtlHistory = new ItemRateDtlHistory();
				ItemRateDtl oldItemRateDtl = new ItemRateDtl();
				
				for (ItemRateDtl _itemRateDtl:_ItemRateHdr.getItemRateDtlList()) {
					oldItemRateDtl = new ItemRateDtl();
					if(_itemRateDtl.getRateDtlId() != null){
						oldItemRateDtl = itemRateDtlManager.get(ItemRateDtl.class,_itemRateDtl.getRateDtlId());
						
						_ItemRateDtlHistory = new ItemRateDtlHistory();
						_ItemRateDtlHistory.setItemId(_ItemRateHdr.getItemId());
						_ItemRateDtlHistory.setEffectiveDate(_ItemRateHdr.getEffectiveDate());
						_ItemRateDtlHistory.setMinQty(oldItemRateDtl.getMinQty());
						_ItemRateDtlHistory.setMaxQty(oldItemRateDtl.getMaxQty());
						_ItemRateDtlHistory.setItemRate(oldItemRateDtl.getItemRate());
						_ItemRateDtlHistory.setUomId(oldItemRateDtl.getUomId());
						_ItemRateDtlHistory.setBasicAmount(oldItemRateDtl.getBasicAmount());
						_ItemRateDtlHistory.setExciseDty(oldItemRateDtl.getExciseDty());
						_ItemRateDtlHistory.setCst(oldItemRateDtl.getCst());
						_ItemRateDtlHistory.setVat(oldItemRateDtl.getVat());
						_ItemRateDtlHistory.setVat2(oldItemRateDtl.getVat2());
						_ItemRateDtlHistory.setFreightAmt(oldItemRateDtl.getFreightAmt());
						_ItemRateDtlHistory.setModifiedBy(fetchUserID(request));
						_ItemRateDtlHistory.setModifiedTime(curTime);
						saveItemRateHis.add(_ItemRateDtlHistory);
					}
					
				}
			}
			if(saveItemRateHis.size()==0){
				saveItemRateHis = null;
			}
			
			//Call Method - for savePrRequest _PurchaseRequestHdr
			serviceManager.saveItemRtRequest(_ItemRateHdr,saveItemRateHis,request);
			
			_ItemRateHdr = genericManager.get(ItemRateHdr.class, _ItemRateHdr.getItemRateId());
			
			_ItemRateHdr.setEffDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
					_ItemRateHdr.getEffectiveDate()));
			
			_ItemRateHdr.setDtlListSize(_ItemRateHdr.getItemRateDtlList().size());
			
			reCreateGrid(_Map, request);
			
			//Call method - getDefaultValues
			_Map.put("successMsg", Helper.getDynamicMessage(succMsg,new String [] {_ItemRateHdr.getItemMasterObj().getItemName()}));
			
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_ItemRateHdr,
					getCommandName(_ItemRateHdr));
			_ModelAndView = getModelViewObject("ItemRateSetting.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {			
			
			_log.error(e.getMessage(), e);throw e;
			
		}
		
		return _ModelAndView;
	}
	

	/**
	 * Method reCreateGrid
	 * @param _Map
	 * @param request
	 * @param prDtlList
	 * @throws Exception
	 */
	public void reCreateGrid(Map<String, Object> _Map,HttpServletRequest request) throws Exception {
		
		SortedSet<ItemRateDtl> itemRateDtlList = new TreeSet<ItemRateDtl>();
		ItemRateDtl _itemRateDtl = null;
		
		for (int i = 0; i < GRID_DEFAULT_ROWS; i++) {
			_itemRateDtl = new ItemRateDtl();
			itemRateDtlList.add(_itemRateDtl);
		}
		
		_Map.put("itemRateDtlList", itemRateDtlList);
		_Map.put("itemRateDtlListSize", itemRateDtlList.size());
	}
	
	public String[] calculatePrice(String price,String itemId,String frightAmt,String frieghtPer,String freightType) throws Exception {
		float exieseDuty = 0f;
		float vat = 0f;
		float cst = 0f;
		
		Float basicprice = Float.valueOf(price);
		Float getFreightPer = Float.valueOf(frieghtPer);
		
		Float frightPrice = Float.valueOf(frightAmt);
		
		String[] returnvalue = new String[6];
		
		Connection _Connection = Helper.getReportConnection();
		PreparedStatement taxDtlPst = null;
		ResultSet taxDtlRst = null;
		String getTaxListQry = "SELECT itd.tax_group_id, tm.tax_per,tm.tax_id FROM item_tax_dtl itd,tax_master tm where item_rate_hdr_id=? and tm.tax_id= itd.tax_id";
		taxDtlPst = _Connection.prepareStatement(getTaxListQry);
		taxDtlPst.setLong(1, Long.valueOf(itemId));
		taxDtlRst = taxDtlPst.executeQuery();
		
		while(taxDtlRst.next()){
			if(taxDtlRst.getLong("tax_group_id") == 1){
				
				exieseDuty = basicprice * taxDtlRst.getFloat("tax_per") /100;
			}
			if(taxDtlRst.getLong("tax_group_id") == 2){
				cst = basicprice * taxDtlRst.getFloat("tax_per") /100;
			}
			if(taxDtlRst.getLong("tax_group_id") == 3){
				vat = basicprice * taxDtlRst.getFloat("tax_per") /100;
			}
		}
		taxDtlRst.close();
		taxDtlPst.close();
		
		if(getFreightPer != 0 && freightType.equals("2")){
			frightPrice = getFreightPer * basicprice /100;
		}
		
		returnvalue[0] =  String.valueOf(exieseDuty);
		returnvalue[1] =  String.valueOf(vat);
		returnvalue[2] =  String.valueOf(cst);
		returnvalue[4] = String.valueOf(frightPrice);
		returnvalue[5] = String.valueOf(Helper.getRoundFloatValue(exieseDuty+vat+cst+basicprice+frightPrice));
		
		return returnvalue;
	}
	
	public ModelAndView goItemSetting(HttpServletRequest request,HttpServletResponse 
			response,ItemRateHdr _ItemRateHdr) throws Exception {
		
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		Connection _Connection = null;
		PreparedStatement taxDtlPst = null;
		ResultSet taxDtlRst = null;
		
		try {
			ItemRateHdr _ItemRateNewHdr = new ItemRateHdr();
			reCreateGrid(_Map, request);
			if(null != _ItemRateHdr.getItemRateId()) {
				_ItemRateNewHdr = genericManager.get(ItemRateHdr.class, _ItemRateHdr.getItemRateId());
				_ItemRateNewHdr.setEffDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
						_ItemRateNewHdr.getEffectiveDate()));
				
				_Connection = Helper.getReportConnection();
				String getTaxListQry = "SELECT itd.tax_group_id, tm.tax_per,tm.tax_id FROM item_tax_dtl itd,tax_master tm where item_rate_hdr_id=? and tm.tax_id= itd.tax_id";
				taxDtlPst = _Connection.prepareStatement(getTaxListQry);
				taxDtlPst.setLong(1, _ItemRateNewHdr.getItemRateId());
				taxDtlRst = taxDtlPst.executeQuery();
				for(ItemRateDtl itemRateDtlObj:_ItemRateNewHdr.getItemRateDtlList()){
					while(taxDtlRst.next()){
						
						if(taxDtlRst.getLong("tax_group_id") == 1){
							itemRateDtlObj.setExciseDty(itemRateDtlObj.getBasicAmount() * taxDtlRst.getFloat("tax_per") /100);
						}
						if(taxDtlRst.getLong("tax_group_id") == 2){
							itemRateDtlObj.setCst(itemRateDtlObj.getBasicAmount() * taxDtlRst.getFloat("tax_per") /100);
						}
						if(taxDtlRst.getLong("tax_group_id") == 3){
							itemRateDtlObj.setVat(itemRateDtlObj.getBasicAmount() * taxDtlRst.getFloat("tax_per") /100);
						}
					}
					taxDtlRst.close();
				}
				taxDtlPst.close();
				_ItemRateNewHdr.setDtlListSize(_ItemRateNewHdr.getItemRateDtlList().size());
				_Map.put("itemTaxDtl",_ItemRateNewHdr.getItemTaxDtlList() );
			} else {
				Item itemObj = itemManager.get(Item.class, _ItemRateHdr.getItemId());
				_ItemRateNewHdr.setItemGroupId(itemObj.getItemGroupId());
				_ItemRateNewHdr.setItemId(itemObj.getItemId());
				_ItemRateNewHdr.setItemGroupObj(itemObj.getItemGrpobj());
				_ItemRateNewHdr.setItemMasterObj(itemObj);
				_ItemRateNewHdr.setDtlListSize(1);
				//show the Date
				_ItemRateNewHdr.setEffDateStr(Helper.getApplicationDateStr());
				
				ItemRateDtl	itemRateDtlObj = new ItemRateDtl();
				SortedSet<ItemRateDtl> itemRateDtlList = new TreeSet<ItemRateDtl>();
				itemRateDtlList.add(itemRateDtlObj);
				_ItemRateNewHdr.setItemRateDtlList(itemRateDtlList);
				
			}			
			
			getDefaultValues(_Map, request);
			BindException _BindException = new BindException(_ItemRateNewHdr,
					getCommandName(_ItemRateNewHdr));			
			_ModelAndView = getModelViewObject("ItemRateSetting.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		
		return _ModelAndView;		
	}
	
	public SortedSet<ItemRateDtl> getGridValues(ItemRateHdr _ItemRateHdr,
			HttpServletRequest request,Boolean creatFlag) throws Exception {
		
			SortedSet<ItemRateDtl> itemRtDtlList = new TreeSet<ItemRateDtl>();			
			try {
				
				int size = 0;
				String strParam = request.getParameter("totalRowCount");
				if(null != strParam && strParam.trim().length() > 0) {	
					size = Integer.parseInt(strParam);		
				}
				
				/* Getting Child Values From Object - Begins */
				XtObjectFactory _Factory = new XtObjectFactory();
				List<String> gridErrorList = new ArrayList<String>();
				
				//Call method - createObjects for creating PurchaseRequestDetails
				List<Object> objectArrayList =_Factory.createObjects("com.xaria.lionerp.model.ItemRateDtl", 
												request, 0, size, gridErrorList);
				 
                  for (int j=0;j< objectArrayList.size();j++) {
					
                	  	ItemRateDtl prDtlObj = new ItemRateDtl();
						prDtlObj = (ItemRateDtl) objectArrayList.get(j);
						if(creatFlag) {
							prDtlObj.setRateDtlId(null);
						}
						itemRtDtlList.add(prDtlObj);
                  }
                  /* Getting Child Values From Object - Ends */
			} catch (Exception e) {
				_log.error(e.getMessage(), e); throw e;
			}
			
			return itemRtDtlList;
		}	
	
	/**
	 * Method getDefaultValues
	 * @param _Map
	 * @param request
	 * @throws Exception
	 */
	private void getDefaultValues(Map<String, Object> _Map,
	    HttpServletRequest request) throws Exception {	
		_Map.put("showPrint", Boolean.TRUE);
		List<LabelValue> uomList = masterManager.getUomList();
		Helper.getFirstElement(uomList, "C");
		_Map.put("uomList", uomList);
		
		List<TaxGroup> taxGroupList = masterManager.getTaxGroupList();
		_Map.put("taxGroupList", taxGroupList);
		
		_Map.put("freightTypeList",Helper.getKeyList("deduct_type", null, null));
	}
	
	
	public ServicesBO getServiceManager() {
		return serviceManager;
	}


	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}


	public GenericManager<ItemRateHdr, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(
			GenericManager<ItemRateHdr, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}

	public GenericManager<Item, Long> getItemManager() {
		return itemManager;
	}

	public void setItemManager(GenericManager<Item, Long> itemManager) {
		this.itemManager = itemManager;
	}

	public GenericManager<ItemRateDtl, Long> getItemRateDtlManager() {
		return itemRateDtlManager;
	}

	public void setItemRateDtlManager(
			GenericManager<ItemRateDtl, Long> itemRateDtlManager) {
		this.itemRateDtlManager = itemRateDtlManager;
	}
	
	
	
	
}
