package com.xaria.lionerp.controller;

/**
 * 
 * @author Thiru	 
 *
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Item;
import com.xaria.xtx.xlReport.XtXLCell;
import com.xaria.xtx.xlReport.XtXLGenerator;
import com.xaria.xtx.xlReport.XtXLRow;

public class ItemReportController extends BaseController {
    protected static Logger _log = Logger.getLogger(ItemReportController.class);   
        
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
			Item _ItemGroup = new Item();
			BindException _BindException = new BindException(_ItemGroup,
					getCommandName(_ItemGroup));
			_ModelAndView = getModelViewObject("ItemReport.jsp", _Map, request, response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
    }
   
  
    public ModelAndView viewItem(HttpServletRequest request,
    		HttpServletResponse response,Item _Item) throws Exception {
    		ModelAndView _ModelAndView = null;				
    		Map<String, Object> _Map = new HashMap<String, Object>();
    		Connection _Connection=null;
    		PreparedStatement _Statement=null;
    		ResultSet _ResultSet=null;
    		
    		try {
    			clearAllError();	
    			StringBuilder _Builder= new StringBuilder();;
    			List<Item> itemGroupList = new ArrayList<Item>();
				_Builder.append("select a.item_code as itemCode, a.item_name as itemName,uom_name,a.basic_price,a.status,"
						+ "a.fright_amt,c.item_group_code,c.item_group_name from item_master a,uom_master b,item_group c "
						+ "where a.uom_id=b.uom_id and a.item_type=1 and c.item_group_id=a.item_group_id ");
    			
    			if(_Item.getItemGroup() !="" && _Item.getItemGroup() != null){
    				_Builder.append(" and c.item_group_code like ?");
				} 
    			
    			_Builder.append(" order by c.item_group_code");
    			
    			_Connection =Helper.getReportConnection();
    			_Statement=_Connection.prepareStatement(_Builder.toString());
    			
    			if(_Item.getItemGroup() !="" && _Item.getItemGroup() != null){
    			_Statement.setString(1, _Item.getItemGroup().trim()+"%");
    			}
    			
    			_ResultSet =_Statement.executeQuery();
    			Item _itemNew = new Item();
    			while(_ResultSet.next())
    			{
    				_itemNew = new Item();
    				_itemNew.setItemCode(_ResultSet.getString("itemCode"));
    				_itemNew.setItemName(_ResultSet.getString("itemName"));
    				_itemNew.setUomName(_ResultSet.getString("uom_name"));
    				_itemNew.setItemGroup(_ResultSet.getString("c.item_group_code"));
    				_itemNew.setItemGroupName(_ResultSet.getString("c.item_group_name"));
    				_itemNew.setBasicPrise(_ResultSet.getFloat("a.basic_price"));
    				_itemNew.setFrightAmt(_ResultSet.getFloat("a.fright_amt"));
    				_itemNew.setStatus(_ResultSet.getInt("status"));
    				 itemGroupList.add(_itemNew);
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
    			_ModelAndView = getModelViewObject("ItemReport.jsp", _Map,request,response);			
    			_ModelAndView.addAllObjects(_BindException.getModel());
    		} catch (Exception e) {
    			_log.error(e.getMessage(), e); throw e;
    		}
    		
    		return _ModelAndView;
    	}
    
   /* public ModelAndView print(HttpServletRequest request,
    		HttpServletResponse response,Item _Item) throws Exception {
    		ModelAndView _ModelAndView = null;				
    		Map<String, Object> _Map = new HashMap<String, Object>();
    		Connection _Connection=null;
    		PreparedStatement _Statement=null;
    		ResultSet _ResultSet=null;
    		
    		try {
    			clearAllError();	
    			StringBuilder _Builder= new StringBuilder();;
    			List<Item> itemGroupList = new ArrayList<Item>();
    			
    			_Builder.append ("select *,uom_name,item_group_code from item_master a,uom_master b,item_group c " +
    					" where  a.uom_id=b.uom_id and a.item_type=1 and c.item_group_id=a.item_group_id ");  
    			
    			
    			if(_Item.getItemGroup() !="" && _Item.getItemGroup() != null){
    				_Builder.append(" and c.item_group_code like ?");
				} 
    			
    			_Connection =Helper.getReportConnection();
    			_Statement=_Connection.prepareStatement(_Builder.toString());
    			
    			if(_Item.getItemGroup() !="" && _Item.getItemGroup() != null){
    			_Statement.setString(1, _Item.getItemGroup().trim()+"%");
    			}
    			
    			_ResultSet =_Statement.executeQuery();
    			String itemGroupCode=_Item.getItemGroup();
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
    	}
*/
    public ModelAndView generateXl(HttpServletRequest request,
    		HttpServletResponse response,Item _Item) throws Exception {
    		ModelAndView _ModelAndView = null;				
    		Map<String, Object> _Map = new HashMap<String, Object>();
    		Connection _Connection=null;
    		PreparedStatement _Statement=null;
    		ResultSet _ResultSet=null;
			List<String> headNameList = new ArrayList<String>();
			List<XtXLRow> xtXLRowList = new ArrayList<XtXLRow>();
			List<XtXLCell> xtXLCellList = null;
    		try {
    			clearAllError();	
    			StringBuilder _Builder= new StringBuilder();
    			String curdate=Helper.getCurrentDateString();
    			
    			_Builder.append ("select a.item_code as itemCode, a.item_name as itemName,uom_name,item_group_code, " +
    					" a.basic_price,a.fright_amt,a.status,c.item_group_code,c.item_group_name " +
    					" from item_master a,uom_master b,item_group c " +
    					" where a.uom_id=b.uom_id and a.item_type=1 and c.item_group_id=a.item_group_id ");  
    			
    			
    			if(_Item.getItemGroup() !="" && _Item.getItemGroup() != null){
    				_Builder.append(" and c.item_group_code like ?");
				} 
    			
    			_Builder.append(" order by c.item_group_code");
 
    			_Connection =Helper.getReportConnection();
    			_Statement=_Connection.prepareStatement(_Builder.toString());
    			
    			if(_Item.getItemGroup() !="" && _Item.getItemGroup() != null){
    			_Statement.setString(1, _Item.getItemGroup().trim()+"%");
    			}
    			
    			_ResultSet =_Statement.executeQuery();
    			
    			   XtXLRow xtXLRow = null;
    			   xtXLRow = new XtXLRow();
    			   xtXLCellList = new ArrayList<XtXLCell>();
				   xtXLCellList.add(new XtXLCell(""));
				   xtXLCellList.add(new XtXLCell(""));
				   xtXLCellList.add(new XtXLCell("LION DATES IMPEX PRIVATE LIMITED",Boolean.TRUE));
				   xtXLRow.setXlCells(xtXLCellList);
				   xtXLRowList.add(xtXLRow);
    			   
				   xtXLCellList = new ArrayList<XtXLCell>();
    			   xtXLRow = new XtXLRow();
				   xtXLCellList.add(new XtXLCell(""));
				   xtXLCellList.add(new XtXLCell("ITEM REPORT AS ON "+curdate,Boolean.FALSE));
				   xtXLRow.setXlCells(xtXLCellList);
				   xtXLRowList.add(xtXLRow);
					
				   xtXLCellList = new ArrayList<XtXLCell>(); 
				   xtXLRow = new XtXLRow();
				   xtXLCellList.add(new XtXLCell(""));
				   xtXLRow.setXlCells(xtXLCellList);
			   	   xtXLRowList.add(xtXLRow);
			   	   
			   	
				   xtXLCellList = new ArrayList<XtXLCell>(); 
				   xtXLRow = new XtXLRow();
				   xtXLCellList.add(new XtXLCell("Item Group Code"));
				   xtXLCellList.add(new XtXLCell("Item Code"));
				   xtXLCellList.add(new XtXLCell("Item Group Name"));
				   xtXLCellList.add(new XtXLCell("Item Name"));
				   xtXLCellList.add(new XtXLCell("Uom Name"));
				   xtXLCellList.add(new XtXLCell("Basic Price"));
				   xtXLCellList.add(new XtXLCell("Fright Amount"));
				   xtXLCellList.add(new XtXLCell("Status"));

				   xtXLRow.setXlCells(xtXLCellList);
			   	   xtXLRowList.add(xtXLRow);
    			
    			while(_ResultSet.next()){
    				 xtXLRow = new XtXLRow();
					 xtXLCellList = new ArrayList<XtXLCell>(); 
    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("c.item_group_code")));
    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("itemCode")));
    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("c.item_group_name")));
    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("itemName")));
    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("uom_name")));
    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("basic_price")));
    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("fright_amt")));
    				 if ("1".equals(_ResultSet.getString("status"))) {
    						xtXLCellList.add(new XtXLCell("Active", Boolean.FALSE));
    					} else {
    						xtXLCellList.add(new XtXLCell("Inactive", Boolean.FALSE));
    					}
    				 xtXLRow.setXlCells(xtXLCellList);
    				 xtXLRowList.add(xtXLRow);
    			}
    	
    				_ResultSet.close();
    				_Statement.close();
    					
    				if(xtXLRowList.size() > 0 && null!= xtXLRowList) {
    					XtXLGenerator.generateXLReport(request, response,
    							getSession(request), headNameList, xtXLRowList, " Item_Report", "_en");
    					
    				} else {
    					addErrorMessage(Helper.getDynamicMessage("Common.norecord",	null));
    				}
    			if (null != _Connection && !_Connection.isClosed()) {
    				Helper.closeConnection(_Connection);
    			}
    			BindException _BindException = new BindException(_Item,
    					getCommandName(_Item));			
    			_ModelAndView = getModelViewObject("ItemReport.jsp", _Map,request,response);			
    			_ModelAndView.addAllObjects(_BindException.getModel());
    		}catch (Exception e) {	
				if(null != _Connection && !_Connection.isClosed()) {
    				Helper.closeConnection(_Connection);
    			 }
				_log.error(e.getMessage(), e);     	
	      }
		    if(xtXLRowList.size() > 0 && null != xtXLRowList) {
				return null;
			} else {
				return _ModelAndView;
		    }
    }
}