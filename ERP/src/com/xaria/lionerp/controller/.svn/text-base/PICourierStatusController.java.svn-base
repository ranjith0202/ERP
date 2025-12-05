package com.xaria.lionerp.controller;

/**
 * 
 * @author Ranjith	 
 *
 */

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
import com.xaria.finx.common.XtObjectFactory;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.PICourierStatus;
import com.xaria.lionerp.model.PICourierStatusDtl;
import com.xaria.lionerp.model.PurchaseInvoiceHdr;

public class PICourierStatusController extends BaseController {
    protected static Logger _log = Logger.getLogger(PICourierStatusController.class);   
    protected static MasterBO masterManager;   
    protected GenericManager<PurchaseInvoiceHdr, Long> genericManager;
    private ServicesBO serviceManager;	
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
			PICourierStatus _PICourierStatus = new PICourierStatus();
			_PICourierStatus.setFromDateStr(Helper.getCurrentDateString());
			_PICourierStatus.setToDateStr(Helper.getCurrentDateString());
			_PICourierStatus.setGrnCourierStatus(1l);
			getDefaultValues(_Map, true, request);
			BindException _BindException = new BindException(_PICourierStatus,
					getCommandName(_PICourierStatus));
			
			_ModelAndView = getModelViewObject("PICourierStatus.jsp", _Map, request, response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
    }
   
    public void getDefaultValues(Map<String, Object> _Map,
			Boolean isLoadMethod, HttpServletRequest request) throws Exception {
    	List<LabelValue> supplierList = masterManager.getSupplierList();
		Helper.getFirstElement(supplierList, "A");
		_Map.put("supplierList", supplierList);
		_Map.put("grnCourierList",Helper.getKeyList("grn_courier", null, null));
		if (isLoadMethod) {
			_Map.put("showTable", Boolean.FALSE);
		} 

	}
  
    public ModelAndView view(HttpServletRequest request,
			HttpServletResponse response, PICourierStatus _PICourierStatus)
			throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		
		try {
			clearAllError();
			

			if (null != _PICourierStatus.getFromDateStr()
					&& _PICourierStatus.getFromDateStr().trim().length() > 0) {
				_PICourierStatus.setFromDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT,
						_PICourierStatus.getFromDateStr()));
			}
			if (null != _PICourierStatus.getToDateStr()
					&& _PICourierStatus.getToDateStr().trim().length() > 0) {
				_PICourierStatus.setToDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT,
						_PICourierStatus.getToDateStr()));
			}

			List<PICourierStatusDtl> dtlList = new ArrayList<PICourierStatusDtl>();

			PICourierStatusDtl _DtlView = new PICourierStatusDtl();
			
			Map<String, Object> _hqlParam = new HashMap<String, Object>();
			
			StringBuilder dtlQry = new StringBuilder(" from  PurchaseInvoiceHdr where status=1 " );
			_hqlParam.put("piCorierStatusParam",_PICourierStatus.getGrnCourierStatus());
			dtlQry.append(" and piCourierStatus =:piCorierStatusParam");
			_hqlParam.put("fromDateParam",_PICourierStatus.getFromDate());
			_hqlParam.put("toDateParam",_PICourierStatus.getToDate());
			dtlQry.append(" and  purInvDate between :fromDateParam and :toDateParam ");
			
			if(_PICourierStatus.getSupplierId() != null){
				_hqlParam.put("supIdParam",_PICourierStatus.getSupplierId());
				dtlQry.append(" and supplierId =:supIdParam");
			}
			
			List<PurchaseInvoiceHdr> invoiceList = genericManager.getRecordsHQLRaw(dtlQry.toString(), _hqlParam);
			for (PurchaseInvoiceHdr _PurchaseInvoiceHdr : invoiceList) {
				
				_DtlView = new PICourierStatusDtl();
				_DtlView.setPurInvId(_PurchaseInvoiceHdr.getPurInvId());
				_DtlView.setGrnNo(_PurchaseInvoiceHdr.getGrnObj().getGrnNo());
				_DtlView.setGrnDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
						_PurchaseInvoiceHdr.getGrnObj().getGrnDate()));
				_DtlView.setSupplierName(_PurchaseInvoiceHdr.getSuppObj().getSupplierName());
				_DtlView.setInvRefNo(_PurchaseInvoiceHdr.getRefNo());
				_DtlView.setInvDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
						_PurchaseInvoiceHdr.getPurInvDate()));
				_DtlView.setInvAmount(_PurchaseInvoiceHdr.getInvoiceAmount());
				_DtlView.setGrnCourierStatus2(_PurchaseInvoiceHdr.getPiCourierStatus());
				if(null != _PurchaseInvoiceHdr.getCourierDate()){
					_DtlView.setCourierDateStr(Helper.getStringFromDate(DateFormat.DB_DATE_FORMAT,
							_PurchaseInvoiceHdr.getCourierDate()));
				}else{
					_DtlView.setCourierDateStr(Helper.getCurrentDateString());
				}
				_DtlView.setInvCopy(_PurchaseInvoiceHdr.getInvoiceCopy());
				_DtlView.setRemarks(_PurchaseInvoiceHdr.getRemarks());
				dtlList.add(_DtlView);
			}

			if (dtlList.size() > 0) {

					_Map.put("invoiceList", dtlList);
					_Map.put("invoiceListSize", dtlList.size());
					_Map.put("showTable", Boolean.TRUE);
				 
			} else {
				addErrorMessage(Helper.getDynamicMessage("Common.norecord",null));
			}
			getDefaultValues(_Map, false, request);
			BindException _BindException = new BindException(_PICourierStatus,
					getCommandName(_PICourierStatus));
			_ModelAndView = getModelViewObject("PICourierStatus.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		
		return _ModelAndView;
	}
    
    public ModelAndView save(HttpServletRequest request,HttpServletResponse response,
    		PICourierStatus _PICourierStatus) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();	
		String succMsg = "piCourieUpdate";
		try {
			clearAllError();
			
			int size = Integer.valueOf(request.getParameter("totalRowCount"));
    		XtObjectFactory _Factory = new XtObjectFactory();
    		List<String> gridErrorList = new ArrayList<String>();
    		List<Object> objectArrayList =_Factory.createObjects("com.xaria.lionerp.model.PICourierStatusDtl",request, 0, size, gridErrorList);
			
    		List<PICourierStatusDtl> pICourierDtlList = new ArrayList<PICourierStatusDtl>();
    		PICourierStatusDtl _PICourierStatusDtl = null;
    		
    		for (Object object : objectArrayList) {
    			_PICourierStatusDtl= (PICourierStatusDtl)object;
    			_PICourierStatusDtl.setCourierDate(Helper.getDateFromString(DateFormat.DB_DATE_FORMAT, _PICourierStatusDtl.getCourierDateStr()));
    			pICourierDtlList.add(_PICourierStatusDtl);
    		}
			
			//Call Method - for savePrRequest _PurchaseRequestHdr
			Boolean isSuccess = serviceManager.updatePICourierStatus(pICourierDtlList);
    		if(isSuccess){
    			_Map = new HashMap<String, Object>();
    			_Map.put("successMsg",Helper.getDynamicMessage(succMsg,
    					 new String[]{}));
    		}
			//Call method - getDefaultValues
			getDefaultValues(_Map,false,request);
			BindException _BindException = new BindException(_PICourierStatus,
					getCommandName(_PICourierStatus));
			_ModelAndView = getModelViewObject("PICourierStatus.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		
		return _ModelAndView;
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		PICourierStatusController.masterManager = masterManager;
	}

	public GenericManager<PurchaseInvoiceHdr, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(
			GenericManager<PurchaseInvoiceHdr, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}

	
   
}