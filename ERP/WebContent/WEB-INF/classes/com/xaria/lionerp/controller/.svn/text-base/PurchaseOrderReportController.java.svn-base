package com.xaria.lionerp.controller;

import java.sql.Connection;
import java.sql.Date;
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
import com.xaria.lionerp.model.PurchaseOrderDtl;
import com.xaria.lionerp.model.PurchaseOrderHdr;
import com.xaria.lionerp.model.PurchaseOrderInfo;
import com.xaria.lionerp.model.PurchaseReqHdr;


/**
 * 
 * @author Inba
 */

public class PurchaseOrderReportController extends BaseController {
	protected static MasterBO masterManager;
	protected GenericManager<PurchaseOrderHdr, Long> poHdrManager;	
	protected GenericManager<PurchaseReqHdr, Long> purchaseRequestManager;
	protected static Logger _log = Logger.getLogger(PurchaseOrderReportController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			PurchaseOrderInfo _purHdr = new PurchaseOrderInfo();
			
			
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_purHdr);
			BindException _BindException = new BindException(_purHdr,
					getCommandName(_purHdr));
			_ModelAndView = getModelViewObject("PurchaseOrderReport.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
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
	    		HttpServletResponse response,PurchaseOrderInfo _purHdr) throws Exception {
	    		ModelAndView _ModelAndView = null;				
	    		Map<String, Object> _Map = new HashMap<String, Object>();
	    		Connection _Connection=null;
	    		PreparedStatement _Statement=null;
	    		ResultSet _ResultSet=null;
	    		
	    		try {
	    			clearAllError();	
	    			List<String> valueList = new ArrayList<String>();
	    			Date  fromDate = null;
					Date toDate = null;
					if(_purHdr.getFromDateStr().trim().length() > 0 &&
							_purHdr.getToDateStr().trim().length() > 0 ) {
						 fromDate = Helper.getDateParameter(_purHdr.getFromDateStr());
						 toDate = Helper.getDateParameter(_purHdr.getToDateStr());
					}
	    			//Date appDate = Helper.getApplicationDate();
	    			StringBuilder _Builder = new StringBuilder();
	    			
	    			List<PurchaseOrderInfo> PurchaseOrderList = new ArrayList<PurchaseOrderInfo>();
	    			_Builder.append("SELECT p.po_id,p.po_no,date_format(p.po_date,'%d-%m-%Y') as po_date,p.po_type," +
	    					"p.supplier_id,p.no_items,s.supplier_name,p.po_status FROM purchase_order_hdr p,supplier_master s " +
	    					" where s.supplier_id=p.supplier_id ");  
	    			if(null != _purHdr.getPoNo() && !_purHdr.getPoNo().equals("")){
	    				_Builder.append(" AND po_no =?");
	    				valueList.add(_purHdr.getPoNo().trim());
	    			}
	    			if(null != _purHdr.getSupplierId() && !_purHdr.getSupplierId().equals("")){
	    				_Builder.append(" AND p.supplier_id =?");
	    				valueList.add(String.valueOf(_purHdr.getSupplierId()));
	    			}
	    			if(null != _purHdr.getFromDateStr() && !_purHdr.getFromDateStr().equals("")){
	    				_Builder.append(" AND po_date between ? AND ?");
	    				valueList.add(fromDate.toString());
						valueList.add(toDate.toString());
	    			}
	    			_Builder.append(" order by p.po_id");
	    			//_Statement=_Connection.prepareStatement(_Builder.toString());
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
	    				PurchaseOrderInfo _purchaseOrderHdr =new PurchaseOrderInfo();
	    				_purchaseOrderHdr.setPoId(_ResultSet.getLong("po_id"));
	    				_purchaseOrderHdr.setPoNo((_ResultSet.getString("p.po_no")));
	    				_purchaseOrderHdr.setPoDateStr((_ResultSet.getString("po_date")));
	    				_purchaseOrderHdr.setSupplierName((_ResultSet.getString("s.supplier_name")));
	    				_purchaseOrderHdr.setNoItems(_ResultSet.getInt("p.no_items"));
	    				_purchaseOrderHdr.setType(_ResultSet.getString("p.po_type"));
	    				_purchaseOrderHdr.setPoStatus(_ResultSet.getInt("p.po_status"));
	    				PurchaseOrderList.add(_purchaseOrderHdr);
	    				
	    			}
	    	
	    				_ResultSet.close();
	    				_Statement.close();
	    				
	    		    _Map.put("PurchaseOrderList", PurchaseOrderList);
	    		    _Map.put("PurchaseOrderListSize", PurchaseOrderList.size());
	    		    _Map.put("showTable",Boolean.TRUE );    		    
	    			
	    			if (null != _Connection && !_Connection.isClosed()) {
	    				Helper.closeConnection(_Connection);
	    			}
	    			getDefaultValues(_Map,request,_purHdr);
	    			BindException _BindException = new BindException(_purHdr,
	    					getCommandName(_purHdr));			
	    			_ModelAndView = getModelViewObject("PurchaseOrderReport.jsp", _Map,request,response);			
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
				HttpServletResponse response,PurchaseOrderInfo _purHdr) throws Exception {
				ModelAndView _ModelAndView = null;		
				Map<String, Object> _Map = new HashMap<String, Object>();   
				String jsp="";
				try {
					clearAllError();

					String depId = request.getParameter("poId");
						PurchaseOrderHdr _poHdr = poHdrManager.get(
								PurchaseOrderHdr.class, Long.valueOf(depId));

						List<PurchaseOrderDtl> poDtlList = new ArrayList<PurchaseOrderDtl>();

						PurchaseOrderInfo _poInfo = new PurchaseOrderInfo();
						_poInfo.setDepositId(_poHdr.getPoId());
						_poInfo.setPoId(_poHdr.getPoId());
						_poInfo.setPoNo(_poHdr.getPoNo());
						_poInfo.setPoDateStr(Helper.getStringFromDate(
								DateFormat.DB_DATE_FORMAT, _poHdr.getPoDate()));
						_poInfo.setSupplierName(_poHdr.getSuppObj().getSupplierName());
						_poInfo.setBillingTo(_poHdr.getBillingObj().getBranchName());
						_poInfo.setShippingTo(_poHdr.getShipObj().getStockAreaName());
						_poInfo.setSupplierRef(_poHdr.getSupplierRef());
						_poInfo.setOtherRef(_poHdr.getOtherRef());
						_poInfo.setDispatchMode(_poHdr.getDispatchMode());
						_poInfo.setPoDistination(_poHdr.getPoDistination());
						_poInfo.setDeliveryTerms(_poHdr.getDeliveryTerms());
						_poInfo.setPaymentTerms(_poHdr.getPaymentTerms());
						_poInfo.setPoTypeName(_poHdr.getPoType().toString());
						_poInfo.setPoType(Helper.getKeyDesc("po_type", _poHdr.getPoType().toString()));
						_poInfo.setNoItems(_poHdr.getNoItems());
						_poInfo.setTotalQty(_poHdr.getTotalQty());
						_poInfo.setTotalAmount(_poHdr.getTotalAmount());
						_poInfo.setPoStatus(_poHdr.getPoStatus());
						_poInfo.setTotExceisDuty(_poHdr.getTotExceisDuty());
						_poInfo.setTotCst(_poHdr.getTotCst());
						_poInfo.setTotVat(_poHdr.getTotVat());
						_poInfo.setTotalAmount(_poHdr.getTotalAmount());
						_poInfo.setTotFreightAmt(_poHdr.getTotFreightAmt());
						_poInfo.setTotFreightCalc(_poHdr.getTotFreightCalc());
						_poInfo.setTotBasic(_poHdr.getTotBasic());
						_poInfo.setRoundOf(_poHdr.getRoundOf());
						_poInfo.setSubTotal(_poHdr.getSubTotal());
						//_Connection = Helper.getReportConnection();
						PurchaseReqHdr _prh = new PurchaseReqHdr();
						for (PurchaseOrderDtl _poDtl : _poHdr.getPurchaseOrderDtlList()) {
							if (_poDtl.getPrDtlId() != null) {
								_prh = new PurchaseReqHdr();
								_prh = purchaseRequestManager.get(PurchaseReqHdr.class,_poDtl.getPrHdrId() );
								_poDtl.setPrNo(_prh.getPrNo());
								
							}
							
							_poDtl.setDueDtStr(Helper.getStringFromDate(
									DateFormat.DB_DATE_FORMAT, _poDtl.getDueDt()));
							
							poDtlList.add(_poDtl);
						}
						
						_Map.put("purchaseDtlList", poDtlList);
						_Map.put("purchaseDtlListSize", poDtlList.size());

						jsp = "PurchaseOrderReportPop.jsp";

						//getDefaultValues(_Map, Boolean.FALSE, request);
						getDefaultValues(_Map,request,_purHdr);
						BindException _BindException = new BindException(_poInfo,
								getCommandName(_poInfo));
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
				HttpServletRequest request,PurchaseOrderInfo _purHdr) throws Exception {		
			
			List<LabelValue> supplierList=masterManager.getSupplierList();
			Helper.getFirstElement(supplierList, "C");
			_Map.put("supplierList",supplierList);
			
		}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		PurchaseOrderReportController.masterManager = masterManager;
	}

	public GenericManager<PurchaseOrderHdr, Long> getPoHdrManager() {
		return poHdrManager;
	}

	public void setPoHdrManager(GenericManager<PurchaseOrderHdr, Long> poHdrManager) {
		this.poHdrManager = poHdrManager;
	}

	public GenericManager<PurchaseReqHdr, Long> getPurchaseRequestManager() {
		return purchaseRequestManager;
	}

	public void setPurchaseRequestManager(GenericManager<PurchaseReqHdr, Long> purchaseRequestManager) {
		this.purchaseRequestManager = purchaseRequestManager;
	}
	
}
