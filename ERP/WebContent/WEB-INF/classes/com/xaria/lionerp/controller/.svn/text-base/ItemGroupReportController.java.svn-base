package com.xaria.lionerp.controller;

/**
 * 
 * @author Thiru	 
 *
 */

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
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.common.ItemEntry;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.ItemGroup;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.Transporter;
import com.xaria.lionerp.report.BaseJasperReport;

public class ItemGroupReportController extends BaseController {
    protected static Logger _log = Logger.getLogger(ItemGroupReportController.class);   
        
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
			BindException _BindException = new BindException(_ItemGroup,
					getCommandName(_ItemGroup));
			_ModelAndView = getModelViewObject("ItemGroupReport.jsp", _Map, request, response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
    }
   
  
    public ModelAndView view(HttpServletRequest request,
    		HttpServletResponse response,ItemGroup _Item) throws Exception {
    		ModelAndView _ModelAndView = null;				
    		Map<String, Object> _Map = new HashMap<String, Object>();
    		Connection _Connection=null;
    		PreparedStatement _Statement=null;
    		ResultSet _ResultSet=null;
    		
    		try {
    			clearAllError();	
    			String _Builder="";
    			List<ItemGroup> itemGroupList = new ArrayList<ItemGroup>();
    			
    			_log.info("Item Group code---->");
    			
    			
    			_Builder="SELECT * FROM item_group where item_group_code like  ? ";  
    			_Connection =Helper.getReportConnection();
    			_Statement=_Connection.prepareStatement(_Builder.toString());
    			_Statement.setString(1, _Item.getGroupCode().trim()+"%");
    			//_Statement.setString(1,_Item.getGroupCode());
    			_ResultSet =_Statement.executeQuery();
    			/*Long itemGroupCode=_Item.getItemGroup();
    			String itemGroupName=_Item.getItemGroupName();*/
    			
    			
    			while(_ResultSet.next())
    			{
    				 _Item =new ItemGroup();
    				/*_Item.setItemCode(_ResultSet.getString("item_code"));
    				_Item.setItemName(_ResultSet.getString("item_name"));
    				_Item.setItemSpec(_ResultSet.getString("item_spec"));
    				_Item.setUomName(_ResultSet.getString("uom_name"));
    				_Item.setMinQty(_ResultSet.getInt("min_qty"));
    				_Item.setMaxQty(_ResultSet.getInt("max_qty"));*/
    				 _Item.setGroupCode(_ResultSet.getString("item_group_code"));
    				 itemGroupList.add(_Item);
    			}
    	
    				_ResultSet.close();
    				_Statement.close();
    				
    		    _Map.put("itemGroupList", itemGroupList);
    		    _Map.put("itemGroupListSize", itemGroupList.size());
    		    _Map.put("showTable",Boolean.TRUE );    	
    		   
    			if (null != _Connection && !_Connection.isClosed()) {
    				Helper.closeConnection(_Connection);
    			}
    			BindException _BindException = new BindException(_Item,
    					getCommandName(_Item));			
    			_ModelAndView = getModelViewObject("ItemGroupReport.jsp", _Map,request,response);			
    			_ModelAndView.addAllObjects(_BindException.getModel());
    		} catch (Exception e) {
    			_log.error(e.getMessage(), e); throw e;
    		}
    		
    		return _ModelAndView;
    	}
    
  /*  public ModelAndView print(HttpServletRequest request,
    		HttpServletResponse response,Item _Item) throws Exception {
    		ModelAndView _ModelAndView = null;				
    		Map<String, Object> _Map = new HashMap<String, Object>();
    		Connection _Connection=null;
    		PreparedStatement _Statement=null;
    		ResultSet _ResultSet=null;
    		
    		try {
    			clearAllError();	
    			String _Builder="";
    			List<Item> itemGroupList = new ArrayList<Item>();
    			_Builder="select *,uom_name from item_master a,uom_master b where item_group_id=? and a.uom_id=b.uom_id and a.item_type=1 ";  
    			_Connection =Helper.getReportConnection();
    			_Statement=_Connection.prepareStatement(_Builder.toString());
    			_Statement.setLong(1,_Item.getItemGroupId());
    			_ResultSet =_Statement.executeQuery();
    			Long itemGroupCode=_Item.getItemGroup();
    			String itemGroupName=_Item.getItemGroupName();
    			while(_ResultSet.next())
    			{
    				 _Item =new Item();
    				 
    				_Item.setItemCode(_ResultSet.getString("item_code"));
    				_Item.setItemName(_ResultSet.getString("item_name"));
    				_Item.setItemSpec(_ResultSet.getString("item_spec"));
    				_Item.setUomName(_ResultSet.getString("uom_name"));
    				_Item.setMinQty(_ResultSet.getInt("min_qty"));
    				_Item.setMaxQty(_ResultSet.getInt("max_qty"));
    				 itemGroupList.add(_Item);
    			}
    	
    				_ResultSet.close();
    				_Statement.close();
    				_Item.setTitle("ITEM REPORT");
    				_Item.setItemGroupName(itemGroupName);
        			_Item.setItemGroup(itemGroupCode);
    				HashMap<String, Object> conditionsMap = new HashMap<String, Object>();
    				conditionsMap.put("TITLE", _Item.getTitle());
    				request.setAttribute("itemGroupList", itemGroupList);
    				
    				if (!BaseJasperReport.callReport(request, response,
    						conditionsMap, "ItemReport").isEmpty()) {
    					_Map.put("reportSuccessMsg", "Records");
    				} else {
    					addErrorMessage(Helper.getDynamicMessage("Common.norecord",null));
    				}
    			if (null != _Connection && !_Connection.isClosed()) {
    				Helper.closeConnection(_Connection);
    			}
    			BindException _BindException = new BindException(_Item,
    					getCommandName(_Item));			
    			_ModelAndView = getModelViewObject("ItemReport.jsp", _Map,request,response);			
    			_ModelAndView.addAllObjects(_BindException.getModel());
    		} catch (Exception e) {
    			_log.error(e.getMessage(), e); throw e;
    		}
    		
    		return _ModelAndView;
    	}*/


   
}