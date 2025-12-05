package com.xaria.lionerp.controller;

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

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.PendingPOReport;
/**
 * 
 * @author pushparaj
 */

public class PendingPOReportController extends BaseController {
	protected GenericManager<PendingPOReport, Long> genericManager;	
	protected static MasterBO masterManager;
	protected static Logger _log = Logger.getLogger(PendingPOReportController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			PendingPOReport _pendingRep = new PendingPOReport();
			_pendingRep.setGroupBy(1);
			getDefaultValues(_Map,request,_pendingRep);
			BindException _BindException = new BindException(_pendingRep,
					getCommandName(_pendingRep));
			_ModelAndView = getModelViewObject("PendingPOReportView.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		
		return _ModelAndView;
	}
	    
    /**
	 * Method clearValues
	 * @param _Map
	 * @param request
	 * @param _EMILoanTrans
	 * @throws Exception
	 */
    
   
   	public ModelAndView clearValues(HttpServletRequest request,
        		HttpServletResponse response,PendingPOReport _pendingRep) throws Exception {
		ModelAndView _ModelAndView = null;	
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {			
			 clearAllError();
			 _pendingRep.setGroupBy(_pendingRep.getGroupBy());
			 
			 //Call method - getDefaultValues,getAdjAccList
			 getDefaultValues(_Map,request,_pendingRep);
			_Map.put("showTable", Boolean.FALSE);
			 BindException _BindException = new BindException(_pendingRep,
					getCommandName(_pendingRep));
		     _ModelAndView = getModelViewObject("PendingPOReportView.jsp",_Map,request,response);			
			 _ModelAndView.addAllObjects(_BindException.getModel()); 
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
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
	 public ModelAndView view(HttpServletRequest request,
	    		HttpServletResponse response,PendingPOReport _pendingRep) throws Exception {
	    		ModelAndView _ModelAndView = null;				
	    		Map<String, Object> _Map = new HashMap<String, Object>();
	    		Connection _Connection=null;
	    		PreparedStatement _Statement=null;
	    		ResultSet _ResultSet=null;
	    		List<PendingPOReport> PendingList = new ArrayList<PendingPOReport>();
	    		
	    		try {
	    			clearAllError();	
	    			List<String> valueList = new ArrayList<String>();
	    			StringBuilder _Builder=new StringBuilder();
	    			
	    			if(_pendingRep.getGroupBy()==1){
	    			_Builder.append("select s.supplier_name,c.city_name,s.mobile_no,im.item_code,im.item_id,im.item_display_name," +
	    					"sum(poDtl.po_order_qty)-sum(po_received_qty) as balanceQty,poHdr.supplier_id from purchase_order_hdr poHdr," +
	    					"purchase_order_dtl poDtl,item_master im,supplier_master s,city_master c where poHdr.po_Id=poDtl.po_Hdr_Id  " +
	    					"and poHdr.supplier_id=s.supplier_id and poDtl.po_item_id=im.item_id  and poDtl.po_status not in " +
	    					"('I','D') and poHdr.po_status=0 and s.city_id=c.city_id ");  
	    			
	    			}else{
	    				_Builder.append("select s.supplier_name,c.city_name,s.mobile_no,im.item_code,im.item_id,im.item_display_name," +
	    						"sum(poDtl.po_order_qty)-sum(po_received_qty) as balanceQty,poHdr.supplier_id from  " +
	    						"purchase_order_hdr poHdr,purchase_order_dtl poDtl,item_master im,supplier_master s,city_master c" +
		    					" where poHdr.po_Id=poDtl.po_Hdr_Id  and poHdr.supplier_id=s.supplier_id and" +
		    					" poDtl.po_item_id=im.item_id  and poDtl.po_status not in ('I','D') " +
		    					"and poHdr.po_status=0 and s.city_id=c.city_id ");
	    			}
	    			if(null != _pendingRep.getSupplierId() && !_pendingRep.getSupplierId().equals("")){
	    				_Builder.append(" AND s.supplier_id =?");
	    				valueList.add(String.valueOf(_pendingRep.getSupplierId()));
	    			}
	    			if(null != _pendingRep.getItemName() && !_pendingRep.getItemName().equals("")){
	    				_Builder.append(" AND im.item_name like ?");
	    				valueList.add(_pendingRep.getItemName().trim()+"%");
	    			}
	    			if(null != _pendingRep.getPoNo() && !_pendingRep.getPoNo().equals("")){
	    				_Builder.append(" AND poHdr.po_no =?");
	    				valueList.add(_pendingRep.getPoNo().trim());
	    			}
	    			if(_pendingRep.getGroupBy()==1){
	    				_Builder.append("group by s.supplier_name");
	    			}else{
	    				_Builder.append("group by im.item_code order by poHdr.supplier_id");
	    			}
	    			_Connection =Helper.getReportConnection();
	    			_Statement=_Connection.prepareStatement(_Builder.toString());
	    			int index = 1;
	    			for (Object object : valueList) {
	    				_Statement.setObject(index, object);
	    				index ++;
	    			}
	    			_ResultSet =_Statement.executeQuery();
	    			while(_ResultSet.next())
	    			{
	    				PendingPOReport _pendingRepObj =new PendingPOReport();
	    				
	    				_pendingRepObj.setSupplierName((_ResultSet.getString("supplier_name")));
	    				_pendingRepObj.setBalanceQty((_ResultSet.getString("balanceQty")));
	    				_pendingRepObj.setItemCode((_ResultSet.getString("item_code")));
	    				_pendingRepObj.setItemName((_ResultSet.getString("item_display_name")));
	    				_pendingRepObj.setSupplierId(_ResultSet.getLong("supplier_id"));
	    				_pendingRepObj.setItemId(_ResultSet.getLong("item_id"));
	    				_pendingRepObj.setCity(_ResultSet.getString("city_name"));
	    				_pendingRepObj.setMobileNo(_ResultSet.getString("mobile_no"));
	    				
	    				PendingList.add(_pendingRepObj);
	    				
	    			}
	    				_ResultSet.close();
	    				_Statement.close();
	    				
	    		    _Map.put("PendingList", PendingList);
	    		    _Map.put("PendingListSize", PendingList.size());
	    		    _Map.put("showTable",Boolean.TRUE );    		    
	    			
	    			if (null != _Connection && !_Connection.isClosed()) {
	    				Helper.closeConnection(_Connection);
	    			}
	    			getDefaultValues(_Map,request,_pendingRep);
	    	   		
	    			BindException _BindException = new BindException(_pendingRep,
	    					getCommandName(_pendingRep));			
	    			_ModelAndView = getModelViewObject("PendingPOReportView.jsp", _Map,request,response);			
	    			_ModelAndView.addAllObjects(_BindException.getModel());
	    		} catch (Exception e) {
	    			_log.error(e.getMessage(), e); throw e;
	    		}
	    		
	    		return _ModelAndView;
	    	}
	 
	 /**
	  * 
	  * @param request
	  * @param response
	  * @param _PurchaseOrderHdr
	  * @return
	  * @throws Exception
	  */
	 public ModelAndView viewDtls(HttpServletRequest request,
				HttpServletResponse response,PendingPOReport _pendingRep) throws Exception {
				ModelAndView _ModelAndView = null;		
				Map<String, Object> _Map = new HashMap<String, Object>();   
				String jsp="";
				Connection _Connection=null;
	    		PreparedStatement _Statement=null;
	    		ResultSet _ResultSet=null;
	    		List<PendingPOReport> PendingList = new ArrayList<PendingPOReport>();
				try {
					clearAllError();	
	    			StringBuilder _Builder=new StringBuilder();
	    			
	    			_Builder.append("select s.supplier_name,im.item_code,im.item_display_name,im.item_id,poDtl.po_order_qty," +
	    					"po_received_qty,poDtl.po_order_qty-po_received_qty as balanceQty,poHdr.po_no,u.uom_code,u.uom_name," +
	    					"poHdr.po_date,poHdr.supplier_id from  purchase_order_hdr poHdr,purchase_order_dtl poDtl," +
	    					"item_master im,supplier_master s,uom_master u where poHdr.po_Id=poDtl.po_Hdr_Id  and " +
	    					"poHdr.supplier_id=s.supplier_id and poHdr.supplier_id=? and poDtl.po_item_id=im.item_id  " +
	    					"and u.uom_id=poDtl.po_item_uom and poDtl.po_status not in ('I','D') and poHdr.po_status=0");  
						
	    			_Connection =Helper.getReportConnection();
	    			_Statement=_Connection.prepareStatement(_Builder.toString());
	    			_Statement.setLong(1, _pendingRep.getSupplierId());
	    			_ResultSet =_Statement.executeQuery();
	    			int total=0;
	    			while(_ResultSet.next())
	    			{
	    				PendingPOReport _pendingRepObj =new PendingPOReport();
	    				total +=_ResultSet.getInt(("balanceQty"));
	    				_pendingRepObj.setSupplierName((_ResultSet.getString("supplier_name")));
	    				_pendingRepObj.setBalanceQty((_ResultSet.getString("balanceQty")));
	    				_pendingRepObj.setItemCode((_ResultSet.getString("item_code")));
	    				_pendingRepObj.setItemName((_ResultSet.getString("item_display_name")));
	    				_pendingRepObj.setSupplierId(_ResultSet.getLong("supplier_id"));
	    				_pendingRepObj.setPoNo(_ResultSet.getString("po_no"));
	    				_pendingRepObj.setPoDateStr(Helper.getStringFromDate(
								DateFormat.DB_DATE_FORMAT, _ResultSet.getDate("po_date")));
	    				_pendingRepObj.setOrderQty(_ResultSet.getString("po_order_qty"));
	    				_pendingRepObj.setRecQty(_ResultSet.getString("po_received_qty"));
	    				_pendingRepObj.setUom(_ResultSet.getString("uom_code")+("-")+_ResultSet.getString("uom_name"));
	    				_pendingRep.setSupName(_ResultSet.getString("supplier_name"));
	    				
	    				PendingList.add(_pendingRepObj);
	    			}
	    				_pendingRep.setTotQty(String.valueOf(total));
						_ResultSet.close();
		    			_Statement.close();
		    			
	    		    _Map.put("PendingList", PendingList);
	    		    _Map.put("PendingListSize", PendingList.size());
	    		    _Map.put("showTable",Boolean.TRUE );    		    

					jsp = "PoSupReportPop.jsp";
					
	    			if (null != _Connection && !_Connection.isClosed()) {
	    				Helper.closeConnection(_Connection);
	    			}
	    				getDefaultValues(_Map,request,_pendingRep);
						BindException _BindException = new BindException(_pendingRep,getCommandName(_pendingRep));
						_ModelAndView = getModelViewObjectPopup1(jsp, _Map, request,response);
						_ModelAndView.addAllObjects(_BindException.getModel());

				} catch (Exception e) {
					setSessionValue(request, "HIDDEN_OBJ", null);
					
					_log.error(e.getMessage(), e);
					throw e;
				}
				return _ModelAndView;
			}
	 /**
	  * 
	  * @param request
	  * @param response
	  * @param _PurchaseOrderHdr
	  * @return
	  * @throws Exception
	  */
	 public ModelAndView viewItmDtls(HttpServletRequest request,
				HttpServletResponse response,PendingPOReport _pendingRep) throws Exception {
				ModelAndView _ModelAndView = null;		
				Map<String, Object> _Map = new HashMap<String, Object>();   
				String jsp="";
				Connection _Connection=null;
	    		PreparedStatement _Statement=null;
	    		ResultSet _ResultSet=null;
	    		List<PendingPOReport> PendingList = new ArrayList<PendingPOReport>();
				try {
					clearAllError();	
	    			StringBuilder _Builder=new StringBuilder();
	    			
	    			_Builder.append("select s.supplier_name,im.item_code,im.item_display_name,im.item_id,poHdr.po_no,u.uom_code,u.uom_name," +
	    					"poDtl.po_order_qty,po_received_qty,poHdr.po_date,poDtl.po_order_qty-po_received_qty as balanceQty," +
	    					"poHdr.supplier_id from purchase_order_hdr poHdr,purchase_order_dtl poDtl,item_master im,uom_master u," +
	    					"supplier_master s where poHdr.po_Id=poDtl.po_Hdr_Id and poHdr.supplier_id=s.supplier_id and " +
	    					"im.item_id=? and poDtl.po_item_id=im.item_id and poDtl.po_status not in ('I','D') " +
	    					"and u.uom_id=poDtl.po_item_uom and poHdr.po_status=0");  
						
	    			_Connection =Helper.getReportConnection();
	    			_Statement=_Connection.prepareStatement(_Builder.toString());
	    			_Statement.setLong(1, _pendingRep.getItemId());
	    			_ResultSet =_Statement.executeQuery();
	    			int total=0;
	    			while(_ResultSet.next())
	    			{
	    				PendingPOReport _pendingRepObj =new PendingPOReport();
	    				total +=_ResultSet.getInt(("balanceQty"));
	    				_pendingRepObj.setSupplierName((_ResultSet.getString("supplier_name")));
	    				_pendingRepObj.setBalanceQty((_ResultSet.getString("balanceQty")));
	    				_pendingRepObj.setItemCode((_ResultSet.getString("item_code")));
	    				_pendingRepObj.setSupplierId(_ResultSet.getLong("supplier_id"));
	    				_pendingRepObj.setItemId(_ResultSet.getLong("item_id"));
	    				_pendingRepObj.setPoNo(_ResultSet.getString("po_no"));_pendingRepObj.setPoDateStr(Helper.getStringFromDate(
								DateFormat.DB_DATE_FORMAT, _ResultSet.getDate("po_date")));
	    				_pendingRepObj.setOrderQty(_ResultSet.getString("po_order_qty"));
	    				_pendingRepObj.setRecQty(_ResultSet.getString("po_received_qty"));
	    				_pendingRepObj.setUom(_ResultSet.getString("uom_code")+("-")+_ResultSet.getString("uom_name"));
	    				_pendingRep.setItemName(_ResultSet.getString("item_display_name"));
	    				
	    				PendingList.add(_pendingRepObj);
	    			}
	    				_pendingRep.setTotQty(String.valueOf(total));
						_ResultSet.close();
	    				_Statement.close();
	    				
	    		    _Map.put("PendingList", PendingList);
	    		    _Map.put("PendingListSize", PendingList.size());
	    		    _Map.put("showTable",Boolean.TRUE );    		    

					jsp = "PoItmReportPop.jsp";
					
	    			if (null != _Connection && !_Connection.isClosed()) {
	    				Helper.closeConnection(_Connection);
	    			}
	    				getDefaultValues(_Map,request,_pendingRep);
						BindException _BindException = new BindException(_pendingRep,
								getCommandName(_pendingRep));
						_ModelAndView = getModelViewObjectPopup1(jsp, _Map, request,
								response);
						_ModelAndView.addAllObjects(_BindException.getModel());

				} catch (Exception e) {
					setSessionValue(request, "HIDDEN_OBJ", null);
					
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
				HttpServletRequest request,PendingPOReport _pendingRep) throws Exception {
					_Map.put("groupByList", Helper.getKeyList("common_groupBy", null, null));
			
					List<LabelValue> supplierList=masterManager.getSupplierList();
					Helper.getFirstElement(supplierList, "A");
					_Map.put("supplierList",supplierList);
		}

	public GenericManager<PendingPOReport, Long> getGenericManager() {
		return genericManager;
	}
	public void setGenericManager(
			GenericManager<PendingPOReport, Long> genericManager) {
		this.genericManager = genericManager;
	}
	public static MasterBO getMasterManager() {
		return masterManager;
	}
	public static void setMasterManager(MasterBO masterManager) {
		PendingPOReportController.masterManager = masterManager;
	}
	
}
