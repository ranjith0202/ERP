package com.xaria.lionerp.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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

import com.xaria.finx.common.DateFormat;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.ItemRateDtl;
import com.xaria.lionerp.model.ItemRateHdr;
import com.xaria.xtx.xlReport.XtXLCell;
import com.xaria.xtx.xlReport.XtXLGenerator;
import com.xaria.xtx.xlReport.XtXLRow;

public class ItemRateSettingReportController extends BaseController {
	protected static Logger _log = Logger.getLogger(ItemRateController.class);	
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
			
			BindException _BindException = new BindException(_ItemRateHdr,
					getCommandName(_ItemRateHdr));
			_ModelAndView = getModelViewObject("ItemRateSettingReport.jsp", _Map,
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
				List<Long> idList = new ArrayList<Long>();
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
						itemRateDtlObj.setVat(dtlRS.getFloat("vat"));
						itemRateDtlObj.setCst(dtlRS.getFloat("cst"));
						itemRateDtlObj.setExciseDty(dtlRS.getFloat("excise_duty"));
						itemRateDtlObj.setFreightAmt(dtlRS.getFloat("freight_amt"));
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
				
				//getDefaultValues(_Map,request);
				BindException _BindException = new BindException(_ItemRateHdr,
						getCommandName(_ItemRateHdr));
			    _ModelAndView = getModelViewObject("ItemRateSettingReport.jsp",_Map,request,response);			
				_ModelAndView.addAllObjects(_BindException.getModel()); 
			} catch (Exception e) {			
	    		_log.error(e.getMessage(), e);     			
				if(_Connection != null && !_Connection.isClosed()) {
					Helper.closeConnection(_Connection);
				}
	    	}
			return _ModelAndView;
		} 	
	 /**
	 * 
	 * @param request
	 * @param response
	 * @param _Transporter
	 * @return
	 * @throws Exception
	 */ 
 public ModelAndView generateXl(HttpServletRequest request,
    		HttpServletResponse response,ItemRateHdr _ItemRateHdr) throws Exception {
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
    			
    			String currDateStr = Helper.getCurrentDateString();
    			_Builder.append("select d.*,e.uom_code,e.uom_name,a.item_rate_id as rateHdrId,a.effective_date as effectdate,"
    					+ "a.item_group_id as groupid,b.item_group_name as groupname,a.item_id as itemid,c.item_name as itemname,"
    					+ "c.item_code as itemcode from item_rate_hdr a,item_group b,item_master c,item_rate_dtl d,uom_master e "
    					+ "where a.item_group_id=b.item_group_id and a.item_id=c.item_id and d.uom_id=e.uom_id "
    					+ "and d.rate_hdr_id=a.item_rate_id and a.item_group_id =? and a.status = 1");	
    			
    			_Connection =Helper.getReportConnection();
    			_Statement=_Connection.prepareStatement(_Builder.toString());
    			
    			_Statement.setLong(1, _ItemRateHdr.getItemGroupId());
    			
    			_ResultSet =_Statement.executeQuery();
    			
    			   XtXLRow xtXLRow = null;
    			   xtXLRow = new XtXLRow();
    				xtXLCellList = new ArrayList<XtXLCell>();
    				xtXLCellList.add(new XtXLCell(""));
    				xtXLCellList.add(new XtXLCell(""));
    				xtXLCellList.add(new XtXLCell("LION DATES IMPEX PRIVATE LIMITED",Boolean.TRUE));
    				xtXLRow.setXlCells(xtXLCellList);
    				xtXLRowList.add(xtXLRow);
    				
    				xtXLRow = new XtXLRow();
    				xtXLCellList = new ArrayList<XtXLCell>();
    				xtXLCellList.add(new XtXLCell("",Boolean.FALSE));
    				xtXLRow.setXlCells(xtXLCellList);
    				xtXLRowList.add(xtXLRow);
    				
    				xtXLRow = new XtXLRow();
    				xtXLCellList = new ArrayList<XtXLCell>();
    				xtXLCellList.add(new XtXLCell("ITEM RATE SETTING REPORT AS ON "+currDateStr,Boolean.FALSE));
    				xtXLRow.setXlCells(xtXLCellList);
    				xtXLRowList.add(xtXLRow);
    				
    				xtXLRow = new XtXLRow();
    				xtXLCellList = new ArrayList<XtXLCell>();
    				xtXLCellList.add(new XtXLCell("",Boolean.FALSE));
    				xtXLRow.setXlCells(xtXLCellList);
    				xtXLRowList.add(xtXLRow);
    				
				   xtXLCellList = new ArrayList<XtXLCell>(); 
				   xtXLRow = new XtXLRow();
				   xtXLCellList.add(new XtXLCell("Item Code"));
				   xtXLCellList.add(new XtXLCell("Item Name"));
				   xtXLCellList.add(new XtXLCell("Effective Date"));
				   xtXLCellList.add(new XtXLCell("", Boolean.FALSE));
				   xtXLCellList.add(new XtXLCell("Basic"));
				   xtXLCellList.add(new XtXLCell("UOM"));
				   xtXLCellList.add(new XtXLCell("Min Qty"));
				   xtXLCellList.add(new XtXLCell("Max Qty"));
				   xtXLCellList.add(new XtXLCell("EXCISE DUTY"));
				   xtXLCellList.add(new XtXLCell("CST"));
				   xtXLCellList.add(new XtXLCell("VAT"));
				   xtXLCellList.add(new XtXLCell("FRIEGHT AMT"));
				   xtXLCellList.add(new XtXLCell("Rate"));

				   xtXLRow.setXlCells(xtXLCellList);
			   	   xtXLRowList.add(xtXLRow);
			   	Integer itemId =0;
    			while(_ResultSet.next()){
    				 xtXLRow = new XtXLRow();
					 xtXLCellList = new ArrayList<XtXLCell>(); 
					 if(_ResultSet.isFirst() || !itemId.equals(_ResultSet.getInt("itemid"))){
						 xtXLCellList.add(new XtXLCell(_ResultSet.getString("itemcode")));
	    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("itemname")));
	    				 xtXLCellList.add(new XtXLCell(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT, 
	    						 _ResultSet.getDate("effectdate"))));
							xtXLRow.setXlCells(xtXLCellList);
							xtXLRowList.add(xtXLRow);
							
							xtXLRow = new XtXLRow();
							xtXLCellList = new ArrayList<XtXLCell>();
						}
						xtXLCellList.add(new XtXLCell(""));
						xtXLCellList.add(new XtXLCell(""));
						xtXLCellList.add(new XtXLCell(""));
						xtXLCellList.add(new XtXLCell(""));
						xtXLCellList.add(new XtXLCell(_ResultSet.getString("basic")));
						xtXLCellList.add(new XtXLCell(_ResultSet.getString("uom_code")+"-"+(_ResultSet.getString("uom_name"))));
						xtXLCellList.add(new XtXLCell(_ResultSet.getString("min_qty")));
						xtXLCellList.add(new XtXLCell(_ResultSet.getString("max_qty")));
						xtXLCellList.add(new XtXLCell(_ResultSet.getString("excise_duty")));
						xtXLCellList.add(new XtXLCell(_ResultSet.getString("cst")));
						xtXLCellList.add(new XtXLCell(_ResultSet.getString("vat")));
						xtXLCellList.add(new XtXLCell(_ResultSet.getString("freight_amt")));
						xtXLCellList.add(new XtXLCell(_ResultSet.getString("item_rate")));
						itemId = Integer.parseInt(_ResultSet.getString("itemid"));
    				 xtXLRow.setXlCells(xtXLCellList);
    				 xtXLRowList.add(xtXLRow);
    			}
    	
    				_ResultSet.close();
    				_Statement.close();
    					
    				if(xtXLRowList.size() > 0 && null!= xtXLRowList) {
    					XtXLGenerator.generateXLReport(request, response,
    							getSession(request), headNameList, xtXLRowList, " ItemRateSetting_Report", "_en");
    					
    				} else {
    					addErrorMessage(Helper.getDynamicMessage("Common.norecord",	null));
    				}
    			if (null != _Connection && !_Connection.isClosed()) {
    				Helper.closeConnection(_Connection);
    			}
    			BindException _BindException = new BindException(_ItemRateHdr,
    					getCommandName(_ItemRateHdr));			
    			_ModelAndView = getModelViewObject("ItemRateSettingReport.jsp", _Map,request,response);			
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
