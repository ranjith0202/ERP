package com.xaria.lionerp.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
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
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.ItemOpeningStock;


/**
 * 
 * @author Beer
 *
 */

public class ItemOpeningStockController extends BaseController {
	
	protected GenericManager<ItemOpeningStock, Long> genericManager;
	protected  MasterBO masterManager;
	private ServicesBO serviceManager;
	protected static Logger _log = Logger.getLogger(ItemOpeningStockController.class);	
	
	
	/**
	 * Method loadMethod	 
	 */		
	public ModelAndView loadMethod(HttpServletRequest request,
		HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();		
		try {
			clearAllError();
			
			ItemOpeningStock _ItemOpeningStock = new ItemOpeningStock();
			
			getDefaultValues(_Map, request);			
			BindException _BindException = new BindException(_ItemOpeningStock,
					getCommandName(_ItemOpeningStock));
		    _ModelAndView = getModelViewObject("ItemOpeningStock.jsp",_Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel()); 
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
	}
	
	public ModelAndView viewItemStock(HttpServletRequest request,HttpServletResponse response,
			ItemOpeningStock _ItemOpeningStock) throws Exception {			
			ModelAndView _ModelAndView = null;	
			Connection _Connection = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			String currDateStr = Helper.getCurrentDateString();	
			StringBuilder fetchTdsRep = new StringBuilder();
			Map<String, Object> _Map = new HashMap<String, Object>();
			ItemOpeningStock _ItemOpeningStockNew=null;
			List<ItemOpeningStock> itemStockList = new ArrayList<ItemOpeningStock>();
			SimpleDateFormat _DateFormat = new SimpleDateFormat(DateFormat.DB_DATE_FORMAT);
			try {
				clearAllError();	
			       
				_Connection =  Helper.getReportConnection();
				
			/*	fetchTdsRep.append(" SELECT a.item_group_id as groupid,a.item_group_name as groupname," +
						" b.item_id as itemid,b.item_name as itemname"+
						" FROM item_group a,item_master b,stock_area d" +
						" where a.item_group_id=b.item_group_id and b.status=1");	*/
				
				/*fetchTdsRep.append(" SELECT a.item_group_id as groupid,a.item_group_name as groupname," +
						" b.item_id as itemid,b.item_name as itemname,c.opening_stock as openingStock,c.effective_date as efftdate"+
						" FROM item_group a,item_master b,item_opening_stock c,stock_area d" +
						" where a.item_group_id=b.item_group_id and b.status=1");*/
				
			
				fetchTdsRep.append("SELECT os.item_id as itemid, os.item_group_id as itemgroupid, item_name as itemname,ig.item_group_name "
							+ "as itemgroupname, os.effective_date as efftdate, opening_stock as openingStock,um.uom_name as uom "
							+ "FROM item_opening_stock os, item_master im ,item_group ig,uom_master um "
							+ "where  os.item_id =  im.item_id and ig.item_group_code like ? "
							+ "and os.item_group_id=ig.item_group_id and um.uom_id=im.uom_id "
							+ "union all "
							+ "SELECT item_id as itemid, ig.item_group_id as itemgroupid, item_name as itemname,ig.item_group_name as itemgroupname ,"
							+ "curdate() as efftdate ,0 as openingStock,um.uom_name as uom "
							+ "FROM item_master im,item_group ig,uom_master um where ig.item_group_code like ?"
							+ " and im.item_group_id=ig.item_group_id and item_id not in (SELECT item_id as itemid "
							+ "FROM item_opening_stock os where os.item_group_id =ig.item_group_id and ig.item_group_code like ? )"
							+ " and um.uom_id=im.uom_id ");
			
				ps = _Connection.prepareStatement(fetchTdsRep.toString());	
				
				if(null != _ItemOpeningStock.getItemGroupId()){
					ps.setString(1, _ItemOpeningStock.getItemGroup()+"%");
					ps.setString(2, _ItemOpeningStock.getItemGroup()+"%");
					ps.setString(3, _ItemOpeningStock.getItemGroup()+"%");

				}
				_log.info("item opening stock qry-----------------"+ps);
				rs = ps.executeQuery();
				
				while (rs.next()) {
					
					_ItemOpeningStockNew = new ItemOpeningStock();
			    	_ItemOpeningStockNew.setItemGroupId(rs.getLong("itemgroupid"));
					_ItemOpeningStockNew.setItemGroupName(rs.getString("itemgroupname"));
					_ItemOpeningStockNew.setItemId(rs.getLong("itemid"));
					_ItemOpeningStockNew.setItemName(rs.getString("itemname"));
					_ItemOpeningStockNew.setEffDateStr(_DateFormat.format(rs.getDate("efftdate")));
					_ItemOpeningStockNew.setOpeningStock(rs.getFloat("openingStock"));
					_ItemOpeningStockNew.setStockAreaId(_ItemOpeningStock.getStockAreaId());
					_ItemOpeningStockNew.setItemUomName(rs.getString("uom"));
					
					itemStockList.add(_ItemOpeningStockNew);
				}
				rs.close();
				ps.close();
				
				_Map.put("showTable", Boolean.TRUE);
				_Map.put("itemstockList", itemStockList);
				_Map.put("itemstockListSize", itemStockList.size());
				
				//Connection - Connection closed
				Helper.closeConnection(_Connection);			
				//Call method - getDefaultValues
				getDefaultValues(_Map,request);
				BindException _BindException = new BindException(_ItemOpeningStock,
						getCommandName(_ItemOpeningStock));
			    _ModelAndView = getModelViewObject("ItemOpeningStock.jsp",_Map,request,response);			
				_ModelAndView.addAllObjects(_BindException.getModel()); 
			} catch (Exception e) {			
	    		_log.error(e.getMessage(), e);     			
				if(_Connection != null && !_Connection.isClosed()) {
					Helper.closeConnection(_Connection);
				}
	    	}
			return _ModelAndView;
		} 
	
	

	public ModelAndView saveItemOpenStock(HttpServletRequest request,HttpServletResponse response,
			ItemOpeningStock _ItemOpeningStock) throws Exception {
			ModelAndView _ModelAndView = null;	
			String  succMsg = "";
			Boolean saveFlag=Boolean.TRUE;
			Map<String, Object> _Map = new HashMap<String, Object>();
			try {
				clearAllError();
				int size = Integer.valueOf(request.getParameter("itemstockListSize"));
				/*
	    		XtObjectFactory _Factory = new XtObjectFactory();
	    		List<String> gridErrorList = new ArrayList<String>();
	    		List<Object> objectArrayList =_Factory.
	    		createObjects("com.xaria.lionerp.model.ItemOpeningStock",request, 0, size, gridErrorList);
				
	    		List<ItemOpeningStock> itemStockList = new ArrayList<ItemOpeningStock>();
	    		ItemOpeningStock _itemStock = null;
				
	    		for (Object object : objectArrayList) {
	    			_itemStock= (ItemOpeningStock)object;	    			
	    			_itemStock.setEffectiveDate(Helper.getDateParameter(_itemStock.getEffDateStr()));
	    			itemStockList.add(_itemStock);	    				
	    		}*/
				
				
	    		if(saveFlag){
	    			serviceManager.saveItemOpeningStock(_ItemOpeningStock,size,request);	
	    		}

	    		succMsg="ItemOpenStock.save";
				
				_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
						 new String[]{}));
				
				//call method - getDefaultValues
				getDefaultValues(_Map, request);
				BindException _BindException = new BindException(_ItemOpeningStock,
						getCommandName(_ItemOpeningStock));
			    _ModelAndView = getModelViewObject("ItemOpeningStock.jsp",_Map,request,response);			
				_ModelAndView.addAllObjects(_BindException.getModel()); 
			} catch (Exception e) {
				_log.error(e.getMessage(), e); throw e;
			}
			return _ModelAndView;
		} 
	
	
	private void getDefaultValues(Map<String, Object> _Map,
			HttpServletRequest request) throws Exception {
		
		long companyId = fetchCompanyID(request);
		
		List<LabelValue> stockAreaList = masterManager.stockAreaList(companyId);
		Helper.getFirstElement(stockAreaList, "C");
		_Map.put("stockAreaList", stockAreaList);
		
		List<LabelValue> itemGroupList = masterManager.itemGroupList(companyId);
		Helper.getFirstElement(itemGroupList, "C");
		_Map.put("itemGroupList", itemGroupList);
		
	}
	
	

	public GenericManager<ItemOpeningStock, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(
			GenericManager<ItemOpeningStock, Long> genericManager) {
		this.genericManager = genericManager;
	}
	
	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}

	
}
