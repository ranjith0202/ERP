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
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.Supplier;
import com.xaria.lionerp.report.BaseJasperReport;
import com.xaria.xtx.xlReport.XtXLCell;
import com.xaria.xtx.xlReport.XtXLGenerator;
import com.xaria.xtx.xlReport.XtXLRow;
/**
 * 
 * @author Beer
 */

public class SupplierRepController extends BaseController {
	protected static MasterBO masterManager;
	protected GenericManager<Supplier, Long> supManager;	
	protected static Logger _log = Logger.getLogger(SupplierRepController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			Supplier _Supplier = new Supplier();
			getDefaultValues(_Map,request,_Supplier);
			BindException _BindException = new BindException(_Supplier,
					getCommandName(_Supplier));
			_ModelAndView = getModelViewObject("SupplierView.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		
		return _ModelAndView;
	}
	
	/**
	 * 
	 * @param countryId
	 * @return
	 * @throws Exception
	 */
	 public List<LabelValue> getState(String countryId) throws Exception {	
			
			if(countryId != null && countryId.trim().length() > 0) {
				
				List<LabelValue> stateList = masterManager.getCurStateList(Long.valueOf(countryId));
				Helper.getFirstElement(stateList, "C");
				return stateList;
		}	
			
		return null; 
	}
	
	 public List<LabelValue> getCity(String stateId) throws Exception {	
			
			if(stateId != null && stateId.trim().length() > 0) {
				
				List<LabelValue> cityList = masterManager.getCityList(Long.valueOf(stateId));
				Helper.getFirstElement(cityList, "C");
				return cityList;
		}	
			
		return null; 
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
		    		HttpServletResponse response,Supplier _Supplier) throws Exception {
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
		    			StringBuilder _Builder=new StringBuilder();
		    			List<Object> valueList = new ArrayList<Object>();
		    			String curdate=Helper.getCurrentDateString();
		    			
		    			
		    			_Builder.append("SELECT *,state_name,country_name,currency_name,city_name as city from " +
		    					" state_master d,country_master c,currency_master b,supplier_master a,city_master e " +
		    					" where a.state_id=d.state_id and a.country_id=c.country_id and " +
		    					"a.default_currency_id=b.currency_id and a.city_id=e.city_id");  
		    			
		    			if(_Supplier.getCountry() != null && !_Supplier.getCountry().equals("")){
		    				_Builder.append(" AND a.country_id=?");
		    				valueList.add(_Supplier.getCountry());
		    			}
		    			
		    			if(_Supplier.getState() != null && !_Supplier.getState().equals("")){
		    				_Builder.append(" AND a.state_id=? ");
		    				valueList.add(_Supplier.getState());

		    			}
		    			
		    			if(_Supplier.getSupplierName() != null && !_Supplier.getSupplierName().equals("")){
		    				_Builder.append(" AND a.supplier_name like ?");
		    				valueList.add(_Supplier.getSupplierName().trim()+"%");
		    			}
		    			
		    			if(_Supplier.getCity() != null && !_Supplier.getCity().equals("")){
		    				_Builder.append(" AND a.city_id = ?");
		    				valueList.add(_Supplier.getCity());
		    			}
		    			
		    			_Connection =Helper.getReportConnection();
		    			_Statement=_Connection.prepareStatement(_Builder.toString());
		    		
		    			int index = 1;
		    			for (Object object : valueList) {
		    				_Statement.setObject(index, object);
		    				index ++;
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
						   xtXLCellList.add(new XtXLCell("SUPPLIER REPORT AS ON " +curdate,Boolean.FALSE));
						   xtXLRow.setXlCells(xtXLCellList);
						   xtXLRowList.add(xtXLRow);
							
						   xtXLCellList = new ArrayList<XtXLCell>(); 
						   xtXLRow = new XtXLRow();
						   xtXLCellList.add(new XtXLCell(""));
						   xtXLRow.setXlCells(xtXLCellList);
					   	   xtXLRowList.add(xtXLRow);
					   	   
					   	
						   xtXLCellList = new ArrayList<XtXLCell>(); 
						   xtXLRow = new XtXLRow();
						   xtXLCellList.add(new XtXLCell("Supplier Code"));
						   xtXLCellList.add(new XtXLCell("Supplier Name"));
						   xtXLCellList.add(new XtXLCell("Address"));
						   xtXLCellList.add(new XtXLCell("Default Currency"));
						   xtXLCellList.add(new XtXLCell("Contact Details"));
						   xtXLCellList.add(new XtXLCell("Credit Limit"));
						   xtXLCellList.add(new XtXLCell("LST No"));
						   xtXLCellList.add(new XtXLCell("CST No"));
						   xtXLCellList.add(new XtXLCell("TIN No"));
						   xtXLCellList.add(new XtXLCell("PAN No"));
						   xtXLRow.setXlCells(xtXLCellList);
					   	   xtXLRowList.add(xtXLRow);
					   	String address = "";   
					   	String contactDtl = "";
		    			while(_ResultSet.next()){
		    				 xtXLRow = new XtXLRow();
							 xtXLCellList = new ArrayList<XtXLCell>(); 
		    				 
		    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("supplier_code")));
		    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("supplier_name")));
		    				 
		    				 address = _ResultSet.getString("address1")+" "+
	    						_ResultSet.getString("address2")+" "+_ResultSet.getString("city")+" "
	    						+_ResultSet.getString("pincode")
	    						+_ResultSet.getString("country_name")+
	    						_ResultSet.getString("state_name");
		    				 
		    				 address = address.replaceAll("null", "");
		    				
		    				 xtXLCellList.add(new XtXLCell(address));
		    				/* xtXLCellList.add(new XtXLCell(_ResultSet.getString("address1")+" "+
		    						_ResultSet.getString("address2")+" "+_ResultSet.getString("city")+" "
		    						+_ResultSet.getString("pincode")+" "+System.getProperty("line.separator")+" "
		    						+_ResultSet.getString("country_name")+" "+System.getProperty("line.separator")+
		    						_ResultSet.getString("state_name")));*/
		    				 
		    				 
		    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("currency_name")));
		    				contactDtl = _ResultSet.getString("telephone_no")+" "
		    				+_ResultSet.getString("mobile_no")+" "+_ResultSet.getString("fax_no")+" "+_ResultSet.getString("email_id")+" "+
    						_ResultSet.getString("contact_person")+" "+_ResultSet.getString("contact_person_designation");
		    				contactDtl = contactDtl.replaceAll("null", "");
		    				/* xtXLCellList.add(new XtXLCell(_ResultSet.getString("telephone_no")+" "
		    				+_ResultSet.getString("mobile_no")+" "+_ResultSet.getString("fax_no")+" "+_ResultSet.getString("email_id")+" "+
		    						_ResultSet.getString("contact_person")+" "+_ResultSet.getString("contact_person_designation")));*/
		    				
		    				 xtXLCellList.add(new XtXLCell(contactDtl));
		    				 xtXLCellList.add(new XtXLCell(String.valueOf(_ResultSet.getDouble("credit_limit"))));
		    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("lst_no")));
		    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("cst_no")));
		    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("tin_no")));
		    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("pan_no")));
		    			
		    				 xtXLRow.setXlCells(xtXLCellList);
		    				 xtXLRowList.add(xtXLRow);
		    			}
		    	
		    				_ResultSet.close();
		    				_Statement.close();
		    				
		    				
		    				if(xtXLRowList.size() > 0 && null!= xtXLRowList) {
		    					XtXLGenerator.generateXLReport(request, response,
		    							getSession(request), headNameList, xtXLRowList, " Supplier_Report", "_en");
		    					
		    				} else {
		    					addErrorMessage(Helper.getDynamicMessage("Common.norecord",	null));
		    				}
		    			if (null != _Connection && !_Connection.isClosed()) {
		    				Helper.closeConnection(_Connection);
		    			}
		    			BindException _BindException = new BindException(_Supplier,
		    					getCommandName(_Supplier));			
		    			_ModelAndView = getModelViewObject("SupplierView.jsp", _Map,request,response);			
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
		    				
	 
	/**
	 * 
	 * @param request
	 * @param response
	 * @param _Transporter
	 * @return
	 * @throws Exception
	 */
	 public ModelAndView view(HttpServletRequest request,
	    		HttpServletResponse response,Supplier _Supplier) throws Exception {
	    		ModelAndView _ModelAndView = null;				
	    		Map<String, Object> _Map = new HashMap<String, Object>();
	    		Connection _Connection=null;
	    		PreparedStatement _Statement=null;
	    		ResultSet _ResultSet=null;
	    		List<Supplier> SupplierList = new ArrayList<Supplier>();
	    		
	    		try {
	    			clearAllError();	
	    			StringBuilder _Builder=new StringBuilder();
	    			List<Object> valueList = new ArrayList<Object>();
	    			
	    			
	    			_Builder.append("SELECT *,state_name,country_name,currency_name,city_name as city from " +
	    					" state_master d,country_master c,currency_master b,supplier_master a,city_master e " +
	    					" where a.state_id=d.state_id and a.country_id=c.country_id and" +
	    					" a.default_currency_id=b.currency_id and a.city_id=e.city_id");  
	    			
	    			if(_Supplier.getCountry() != null && !_Supplier.getCountry().equals("")){
	    				_Builder.append(" AND a.country_id=?");
	    				valueList.add(_Supplier.getCountry());
	    			}
	    			
	    			if(_Supplier.getState() != null && !_Supplier.getState().equals("")){
	    				_Builder.append(" AND a.state_id=? ");
	    				valueList.add(_Supplier.getState());

	    			}
	    			
	    			if(_Supplier.getSupplierName() != null && !_Supplier.getSupplierName().equals("")){
	    				_Builder.append(" AND a.supplier_name like ?");
	    				valueList.add(_Supplier.getSupplierName().trim()+"%");
	    			}
	    			
	    			if(_Supplier.getCity() != null && !_Supplier.getCity().equals("")){
	    				_Builder.append(" AND a.city_id = ?");
	    				valueList.add(_Supplier.getCity());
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
	    				Supplier _SupplierObj =new Supplier();
	    				
	    				_SupplierObj.setSupplierId((_ResultSet.getLong("supplier_id")));
	    				_SupplierObj.setSupplierCode((_ResultSet.getString("supplier_code")));
	    				_SupplierObj.setSupplierName((_ResultSet.getString("supplier_name")));
	    				_SupplierObj.setAddress1((_ResultSet.getString("city")));
	    				_SupplierObj.setContactPerson((_ResultSet.getString("contact_person")));
	    				_SupplierObj.setPhoneNumber1((_ResultSet.getString("mobile_no")));
	    				
	    				SupplierList.add(_SupplierObj);
	    				
	    			}
	    	
	    				_ResultSet.close();
	    				_Statement.close();
	    				
	    		    _Map.put("SupplierList", SupplierList);
	    		    _Map.put("SupplierListSize", SupplierList.size());
	    		    _Map.put("showTable",Boolean.TRUE );    		    
	    			
	    			if (null != _Connection && !_Connection.isClosed()) {
	    				Helper.closeConnection(_Connection);
	    			}
	    			getDefaultValues(_Map,request,_Supplier);
	    			List<LabelValue> stateList = getState(String.valueOf(_Supplier.getCountry()));
	    	   		_Map.put("stateList",stateList);
	    	   		List<LabelValue> cityList = getCity(String.valueOf(_Supplier.getState()));
	    	   		_Map.put("cityList",cityList);
	    			BindException _BindException = new BindException(_Supplier,
	    					getCommandName(_Supplier));			
	    			_ModelAndView = getModelViewObject("SupplierView.jsp", _Map,request,response);			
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
	 public ModelAndView print(HttpServletRequest request,
	    		HttpServletResponse response,Supplier _Supplier) throws Exception {
	    		ModelAndView _ModelAndView = null;				
	    		Map<String, Object> _Map = new HashMap<String, Object>();
	    		Connection _Connection=null;
	    		PreparedStatement _Statement=null;
	    		ResultSet _ResultSet=null;
	    		List<Supplier> SupplierList = new ArrayList<Supplier>();
	    		
	    		try {
	    			
	    			clearAllError();	
	    			String _Builder="";
	    			
	    			_Builder="SELECT *,state_name,country_name,currency_name,city_name as city from " +
	    					" state_master d,country_master c,currency_master b,supplier_master a,city_master e " +
	    					" where a.state_id=d.state_id and a.country_id=c.country_id and" +
	    					" a.default_currency_id=b.currency_id and a.city_id=e.city_id";  
	    			
	    			_Connection =Helper.getReportConnection();
	    			_Statement=_Connection.prepareStatement(_Builder.toString());
	    			
	    			_ResultSet =_Statement.executeQuery();
	    			
	    			while(_ResultSet.next())
	    			{
	    				Supplier _SupplierObj =new Supplier();
	    				
	    				_SupplierObj.setSupplierCode((_ResultSet.getString("supplier_code")));
	    				_SupplierObj.setSupplierName((_ResultSet.getString("supplier_name")));
	    				_SupplierObj.setAddress1((_ResultSet.getString("address1")+" "+
	    						_ResultSet.getString("address2")+""+_ResultSet.getString("city")+" "
	    						+_ResultSet.getString("pincode")+" "+System.getProperty("line.separator")+" "
	    						+_ResultSet.getString("country_name")+" "+System.getProperty("line.separator")+
	    						_ResultSet.getString("state_name")));
	    			
	    				_SupplierObj.setDefaultCurrency((_ResultSet.getString("currency_name")));
	    			
	    				_SupplierObj.setPhoneNumber1((_ResultSet.getString("telephone_no")+" "
	    				+_ResultSet.getString("mobile_no")+" "+_ResultSet.getString("fax_no")+" "+_ResultSet.getString("email_id")+" "+
	    						_ResultSet.getString("contact_person")+" "+_ResultSet.getString("contact_person_designation")));
	    			
	    				_SupplierObj.setCreditLimit((_ResultSet.getFloat("credit_limit")));
	    				
	    				_SupplierObj.setlSTNo((_ResultSet.getString("lst_no")));
	    				_SupplierObj.setcSTNo((_ResultSet.getString("cst_no")));
	    				_SupplierObj.settINNo((_ResultSet.getString("tin_no")));
	    				_SupplierObj.setPanNo((_ResultSet.getString("pan_no")));
	    				
	    				SupplierList.add(_SupplierObj);
	    				
	    			}
	    			
	    			
	    				_Supplier.setTitle("SUPPLIER REPORT");
	    				_ResultSet.close();
	    				_Statement.close();
	    				
	    				HashMap<String, Object> conditionsMap = new HashMap<String, Object>();
	    				conditionsMap.put("TITLE", _Supplier.getTitle());
	    				request.setAttribute("SupplierList", SupplierList);
	    				
	    				if (!BaseJasperReport.callReport(request, response,
	    						conditionsMap, "SupplierReport").isEmpty()) {
	    					_Map.put("reportSuccessMsg", "Records");
	    				} else {
	    					addErrorMessage(Helper.getDynamicMessage("Common.norecord",null));
	    				}
	    			
	    			if (null != _Connection && !_Connection.isClosed()) {
	    				Helper.closeConnection(_Connection);
	    			}
	    		   
	    			BindException _BindException = new BindException(_Supplier,
	    					getCommandName(_Supplier));			
	    			_ModelAndView = getModelViewObject("SupplierView.jsp", _Map,request,response);			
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
	  * @param _SupplierHdr
	  * @return
	  * @throws Exception
	  */
	 public ModelAndView viewDtls(HttpServletRequest request,
				HttpServletResponse response,Supplier _Supplier) throws Exception {
				ModelAndView _ModelAndView = null;		
				Map<String, Object> _Map = new HashMap<String, Object>();   
				String jsp="";
				try {
					clearAllError();				
				
					String supplierId= request.getParameter("supplierId");
					Supplier _Supplirer = supManager.get(Supplier.class, Long.valueOf(supplierId));
					
						_Supplier.setSupplierCode(_Supplirer.getSupplierCode());
						_Supplier.setSupplierName(_Supplirer.getSupplierName());
						_Supplier.setAddress1(_Supplirer.getAddress1());
						_Supplier.setAddress2(_Supplirer.getAddress2());
						_Supplier.setCity(_Supplirer.getCityObj().getCityName());
						_Supplier.setStateName(_Supplirer.getStaObj().getStateName());
						_Supplier.setCountry(_Supplirer.getCountryObj().getCountryName());
						_Supplier.setPinCode(_Supplirer.getPinCode());
						_Supplier.setPhoneNumber1(_Supplirer.getPhoneNumber1());
						_Supplier.setMobileNo(_Supplirer.getMobileNo());
						_Supplier.setFaxNumber(_Supplirer.getFaxNumber());
						_Supplier.setEmailId(_Supplirer.getEmailId());
						_Supplier.setContactPerson(_Supplirer.getContactPerson());
						_Supplier.setContactPersonDesig(_Supplirer.getContactPersonDesig());
						_Supplier.setCreditLimit(_Supplirer.getCreditLimit());
						_Supplier.setDefaultCurrency(_Supplirer.getCurObj().getCurrencyName());
						_Supplier.setlSTNo(_Supplirer.getlSTNo());
						_Supplier.setcSTNo(_Supplirer.getcSTNo());
						_Supplier.settINNo(_Supplirer.gettINNo());
						_Supplier.setPanNo(_Supplirer.getPanNo());
						_Supplier.setStatus(_Supplirer.getStatus());
						
			    		jsp="SupplierReportPop.jsp";
			    		
			    		
			    		getDefaultValues(_Map,request,_Supplier);
						BindException _BindException = new BindException(_Supplier,
								getCommandName(_Supplier));
						_ModelAndView = getModelViewObjectPopup1(jsp, _Map,request,response);
						_ModelAndView.addAllObjects(_BindException.getModel());
						
									
				} catch (Exception e) {			
					setSessionValue(request,"HIDDEN_OBJ", null);			
					/*if(null != _Connection && !_Connection.isClosed()) {
						Helper.closeConnection(_Connection);
					}*/
					_log.error(e.getMessage(), e);throw e;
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
				HttpServletRequest request,Supplier _Supplier) throws Exception {

			List<LabelValue> countryList = masterManager.getCountryList();
			Helper.getFirstElement(countryList, null);
			_Map.put("countryList", countryList);
			
			List<LabelValue> stateList = masterManager.getCurStateList(_Supplier.getSupplierId());
			Helper.getFirstElement(stateList, "C");
			_Map.put("stateList", stateList);
			
			List<LabelValue> cityList = masterManager.getCityList(_Supplier.getSupplierId());
			Helper.getFirstElement(cityList, "C");
			_Map.put("cityList", cityList);
		}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		SupplierRepController.masterManager = masterManager;
	}

	public GenericManager<Supplier, Long> getSupManager() {
		return supManager;
	}

	public void setSupManager(GenericManager<Supplier, Long> supManager) {
		this.supManager = supManager;
	}

	

}
