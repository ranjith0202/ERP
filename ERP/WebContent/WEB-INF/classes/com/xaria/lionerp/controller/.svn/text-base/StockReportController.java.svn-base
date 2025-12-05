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

import com.xaria.finx.common.DateFormat;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.StockReport;
import com.xaria.lionerp.report.BaseJasperReport;
import com.xaria.xtx.xlReport.XtXLCell;
import com.xaria.xtx.xlReport.XtXLGenerator;
import com.xaria.xtx.xlReport.XtXLRow;

public class StockReportController extends BaseController {
    protected static Logger _log = Logger.getLogger(StockReportController.class);   
        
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
			StockReport _stockReport = new StockReport();
			_stockReport.setFromDateStr(Helper.getCurrentDateString());
			_stockReport.setToDateStr(Helper.getCurrentDateString());
			BindException _BindException = new BindException(_stockReport,
					getCommandName(_stockReport));
			
			_ModelAndView = getModelViewObject("StockReport.jsp", _Map, request, response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
    }
   
  
    public ModelAndView view(HttpServletRequest request,
			HttpServletResponse response, StockReport _StockReport)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		Connection _Connection = null;
		List<String> headNameList = new ArrayList<String>();
		List<XtXLRow> xtXLRowList = new ArrayList<XtXLRow>();
		List<XtXLCell> xtXLCellList = null;
		try {
			clearAllError();
			String itemQry = "";

			if (null != _StockReport.getFromDateStr()
					&& _StockReport.getFromDateStr().trim().length() > 0) {
				_StockReport.setFromDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT,
						_StockReport.getFromDateStr()));
			}
			if (null != _StockReport.getToDateStr()
					&& _StockReport.getToDateStr().trim().length() > 0) {
				_StockReport.setToDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT,
								_StockReport.getToDateStr()));
			}

			List<StockReport> stockList = new ArrayList<StockReport>();

			StockReport _StockReportView = new StockReport();
			Map<Long, String> itemIdMap = new HashMap<Long, String>();
			Map<Long, Integer> itemOBMap = new HashMap<Long, Integer>();
			Map<Long, String> itemUomMap = new HashMap<Long, String>();
			Map<Long, Integer> itemGrnMap = new HashMap<Long, Integer>();

			_Connection = Helper.getReportConnection();

			PreparedStatement itemNamePst = null;
			ResultSet itemNameRst = null;

			itemQry = "SELECT im.item_id, im.item_display_name,um.uom_name FROM item_master im,item_group ig,uom_master um "
					+ "where ig.item_group_id=im.item_group_id and im.uom_id=um.uom_id and ig.item_group_code like ? order by ig.item_group_code";

			itemNamePst = _Connection.prepareStatement(itemQry.toString());
			itemNamePst.setString(1, _StockReport.getItemGroup().trim() + "%");
			itemNameRst = itemNamePst.executeQuery();

			while (itemNameRst.next()) {
				
				itemIdMap.put(itemNameRst.getLong(1), itemNameRst.getString(2));
				itemUomMap.put(itemNameRst.getLong(1), itemNameRst.getString(3));
				itemGrnMap.put(itemNameRst.getLong(1), 0);
				itemOBMap.put(itemNameRst.getLong(1), 0);
			}
			itemNameRst.close();
			itemNamePst.close();

			PreparedStatement itemOBPst = null;
			ResultSet itemOBRst = null;

			String itemOBQry = "SELECT os.item_id,opening_stock  FROM item_opening_stock os,item_group ig "
					+ "where os.item_group_id=ig.item_group_id and ig.item_group_code like ? and effective_date between ? and ?";

			itemOBPst = _Connection.prepareStatement(itemOBQry);
			itemOBPst.setString(1, _StockReport.getItemGroup().trim() + "%");
			itemOBPst.setDate(2, _StockReport.getFromDate());
			itemOBPst.setDate(3, _StockReport.getToDate());
			itemOBRst = itemOBPst.executeQuery();

			while (itemOBRst.next()) {
				itemOBMap.put(itemOBRst.getLong(1), itemOBRst.getInt(2));
			}
			itemOBRst.close();
			itemOBPst.close();

			PreparedStatement itemGrnPst = null;
			ResultSet itemGrnRst = null;
			String itemGrnQry = "SELECT grn_item_id,grn_recd_qty FROM item_group ig, item_master im ,"
					+ "grn_dtl gd,grn_hdr gh where  im.item_group_id= ig.item_group_id "
					+ "and gh.grn_id=gd.grn_hdr_id and  gd.grn_item_id=im.item_id and ig.item_group_code "
					+ "like ? and grn_date between ? and ?";

			itemGrnPst = _Connection.prepareStatement(itemGrnQry);
			itemGrnPst.setString(1, _StockReport.getItemGroup().trim() + "%");
			itemGrnPst.setDate(2, _StockReport.getFromDate());
			itemGrnPst.setDate(3, _StockReport.getToDate());
			itemGrnRst = itemGrnPst.executeQuery();

			while (itemGrnRst.next()) {
				itemGrnMap.put(itemGrnRst.getLong(1), itemGrnMap.get(itemGrnRst.getLong(1))+itemGrnRst.getInt(2));
			}
			itemGrnRst.close();
			itemGrnPst.close();

			if (null != _Connection && !_Connection.isClosed()) {
				Helper.closeConnection(_Connection);
			}

			for (Long itemId : itemIdMap.keySet()) {
				_StockReportView = new StockReport();
				_StockReportView.setItemName(itemIdMap.get(itemId));
				_StockReportView.setUomName(itemUomMap.get(itemId));
				if (itemOBMap.get(itemId) != null) {
					_StockReportView.setOpenStock(itemOBMap.get(itemId));
				} else {
					_StockReportView.setOpenStock(0);
				}
				
				if (itemGrnMap.get(itemId) != null) {
					_StockReportView.setInword(itemGrnMap.get(itemId));
				} else {
					_StockReportView.setInword(0);
				}
				_StockReportView.setCloseStock(_StockReportView.getOpenStock()+ _StockReportView.getInword());
				stockList.add(_StockReportView);
			}

			if (stockList.size() > 0) {

				if (_StockReport.getReportType().equals("V")) {
					_Map.put("stockList", stockList);
					_Map.put("stockListSize", stockList.size());
					_Map.put("showTable", Boolean.TRUE);
				} else if (_StockReport.getReportType().equals("E")) {

					XtXLRow xtXLRow = null;
					xtXLRow = new XtXLRow();
					xtXLCellList = new ArrayList<XtXLCell>();
					xtXLCellList.add(new XtXLCell(""));
					xtXLCellList.add(new XtXLCell(""));
					xtXLCellList.add(new XtXLCell(
							"LION DATES IMPEX PRIVATE LIMITED", Boolean.TRUE));
					xtXLRow.setXlCells(xtXLCellList);
					xtXLRowList.add(xtXLRow);

					xtXLRow = new XtXLRow();
					xtXLCellList = new ArrayList<XtXLCell>();
					xtXLCellList.add(new XtXLCell("", Boolean.FALSE));
					xtXLRow.setXlCells(xtXLCellList);
					xtXLRowList.add(xtXLRow);

					xtXLRow = new XtXLRow();
					xtXLCellList = new ArrayList<XtXLCell>();
					xtXLCellList.add(new XtXLCell("STOCK REPORT "
							+ _StockReport.getFromDateStr() + " To "
							+ _StockReport.getToDateStr(), Boolean.FALSE));
					xtXLRow.setXlCells(xtXLCellList);
					xtXLRowList.add(xtXLRow);

					xtXLRow = new XtXLRow();
					xtXLCellList = new ArrayList<XtXLCell>();
					xtXLCellList.add(new XtXLCell("", Boolean.FALSE));
					xtXLRow.setXlCells(xtXLCellList);
					xtXLRowList.add(xtXLRow);

					xtXLCellList = new ArrayList<XtXLCell>();
					xtXLRow = new XtXLRow();
					xtXLCellList.add(new XtXLCell("ITEM NAME"));
					xtXLCellList.add(new XtXLCell("OPENING STOCK"));
					xtXLCellList.add(new XtXLCell("STOCK INWARD"));
					xtXLCellList.add(new XtXLCell("STOCK OUTWARD"));
					xtXLCellList.add(new XtXLCell("CLOSING STOCK"));
					xtXLCellList.add(new XtXLCell("UOM"));
					xtXLRow.setXlCells(xtXLCellList);
					xtXLRowList.add(xtXLRow);

					for (StockReport _StockReportEx : stockList) {
						xtXLRow = new XtXLRow();
						xtXLCellList = new ArrayList<XtXLCell>();
						xtXLCellList.add(new XtXLCell(_StockReportEx.getItemName()));
						xtXLCellList.add(new XtXLCell(_StockReportEx.getOpenStock().toString()));
						xtXLCellList.add(new XtXLCell(_StockReportEx.getInword().toString()));
						xtXLCellList.add(new XtXLCell(_StockReportEx.getOutword().toString()));
						xtXLCellList.add(new XtXLCell(_StockReportEx.getCloseStock().toString()));
						xtXLCellList.add(new XtXLCell(_StockReportEx.getUomName()));
						xtXLRow.setXlCells(xtXLCellList);
						xtXLRowList.add(xtXLRow);
					}

					XtXLGenerator.generateXLReport(request, response,
							getSession(request), headNameList, xtXLRowList,
							"Stock_report", "_en");
				} else {
					
					_StockReport.setTitle("STOCK REPORT");
					HashMap<String, Object> conditionsMap = new HashMap<String, Object>();
					conditionsMap.put("TITLE", _StockReport.getTitle());
					request.setAttribute("stockList", stockList);

					if (!BaseJasperReport.callReport(request, response,
							conditionsMap, "StockReport").isEmpty()) {
						_Map.put("reportSuccessMsg", "Records");
					}
				}
			} else {
				addErrorMessage(Helper.getDynamicMessage("Common.norecord",null));
			}

			BindException _BindException = new BindException(_StockReport,
					getCommandName(_StockReport));
			_ModelAndView = getModelViewObject("StockReport.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			if (null != _Connection && !_Connection.isClosed()) {
				Helper.closeConnection(_Connection);
			}
			_log.error(e.getMessage(), e);
			throw e;
		}
		if (_StockReport.getReportType().equals("E")) {
			if (xtXLRowList.size() > 0 && null != xtXLRowList) {
				return null;
			} else {
				return _ModelAndView;
			}
		}
		return _ModelAndView;
	}
    
    public ModelAndView print(HttpServletRequest request,
    		HttpServletResponse response,StockReport _StockReport) throws Exception {
    		ModelAndView _ModelAndView = null;				
    		Map<String, Object> _Map = new HashMap<String, Object>();
    		Connection _Connection=null;
    		PreparedStatement _Statement=null;
    		ResultSet _ResultSet=null;
    		
    		try {
    			clearAllError();	
    			String _Builder="";
    			String fromDateStr=null;
    			String toDateStr=null;
    			if (null != _StockReport.getFromDateStr() && _StockReport.getFromDateStr().trim().length() > 0) {
    				_StockReport.setFromDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT,
    						_StockReport.getFromDateStr()));
    			}
    			if (null != _StockReport.getToDateStr() && _StockReport.getToDateStr().trim().length() > 0) {
    				_StockReport.setToDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT,
    						_StockReport.getToDateStr()));
    			}
    			fromDateStr=_StockReport.getFromDateStr();
    			toDateStr=_StockReport.getToDateStr();
    			List<StockReport> stockList = new ArrayList<StockReport>();
    			
    			 _Builder="select item_name, opening_stock ,grn_recd_qty , (opening_stock + grn_recd_qty ) as closingstock" +
    			 		" from item_group ig, item_master im ,item_opening_stock ios ,grn_dtl gd,grn_hdr gh " +
    			 		" where im.item_group_id= ig.item_group_id and gh.grn_id=gd.grn_hdr_id and ios.item_group_id=im.item_group_id " +
    			 		" and gd.grn_item_id=im.item_id and ig.item_group_code like ? ";
    			 
    			_Connection =Helper.getReportConnection();
    			_Statement=_Connection.prepareStatement(_Builder.toString());
    			_Statement.setString(1, _StockReport.getItemGroup().trim()+"%");
    			_ResultSet =_Statement.executeQuery();
    			String itemGroupCode=_StockReport.getItemGroup();
    			String itemGroupName=_StockReport.getItemGroupName();
    			_log.info("Item Group Code---."+_StockReport.getItemGroup());
    			_log.info(_Statement);
    			
    			
    			while(_ResultSet.next())
    			{
    				_StockReport =new StockReport();
    				_StockReport.setItemName(_ResultSet.getString("item_name"));
    				_StockReport.setOpenStock(_ResultSet.getInt("opening_stock"));
    				_StockReport.setInword(_ResultSet.getInt("grn_recd_qty"));
    				_StockReport.setOutword(Integer.valueOf(0));
    				_StockReport.setCloseStock(_ResultSet.getInt("closingstock"));
    				
    				stockList.add(_StockReport);
    			}
    	
    				_ResultSet.close();
    				_Statement.close();
    				   _StockReport.setItemGroupName(itemGroupName);
    	    			_StockReport.setItemGroup(itemGroupCode);
    	    			
    	    			_StockReport.setFromDateStr(fromDateStr);
    	    			_StockReport.setToDateStr(toDateStr);
    	    			_StockReport.setTitle("STOCK REPORT");
    				HashMap<String, Object> conditionsMap = new HashMap<String, Object>();
    				conditionsMap.put("TITLE", _StockReport.getTitle());
    				request.setAttribute("stockList", stockList);
    				
    				if (!BaseJasperReport.callReport(request, response,
    						conditionsMap, "StockReport").isEmpty()) {
    					_Map.put("reportSuccessMsg", "Records");
    				} else {
    					addErrorMessage(Helper.getDynamicMessage("Common.norecord",null));
    				}
    			if (null != _Connection && !_Connection.isClosed()) {
    				Helper.closeConnection(_Connection);
    			}
    			BindException _BindException = new BindException(_StockReport,
    					getCommandName(_StockReport));			
    			_ModelAndView = getModelViewObject("StockReport.jsp", _Map,request,response);			
    			_ModelAndView.addAllObjects(_BindException.getModel());
    		} catch (Exception e) {
    			_log.error(e.getMessage(), e); throw e;
    		}
    		
    		return _ModelAndView;
    	}


   
}