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
import com.xaria.lionerp.model.Transporter;
import com.xaria.xtx.xlReport.XtXLCell;
import com.xaria.xtx.xlReport.XtXLGenerator;
import com.xaria.xtx.xlReport.XtXLRow;


/**
 * 
 * @author Beer
 */

public class TransporterRepController extends BaseController {
	protected static MasterBO masterManager;
	protected GenericManager<Transporter, Long> tranManager;	
	protected static Logger _log = Logger.getLogger(TransporterRepController.class);	
	
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response) 
		throws Exception {
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();   
		try {
			clearAllError();
			Transporter _Transporter = new Transporter();
			
			
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request,_Transporter);
			BindException _BindException = new BindException(_Transporter,
					getCommandName(_Transporter));
			_ModelAndView = getModelViewObject("TransporterView.jsp", _Map,request,response);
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
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param _Transporter
	 * @return
	 * @throws Exception
	 */
	 public ModelAndView view(HttpServletRequest request,
	    		HttpServletResponse response,Transporter _Transporter) throws Exception {
	    		ModelAndView _ModelAndView = null;				
	    		Map<String, Object> _Map = new HashMap<String, Object>();
	    		Connection _Connection=null;
	    		PreparedStatement _Statement=null;
	    		ResultSet _ResultSet=null;
	    		
	    		try {
	    			clearAllError();	
	    			List<String> valueList = new ArrayList<String>();
	    			StringBuilder _Builder = new StringBuilder();
	    			
	    			List<Transporter> TransporterList = new ArrayList<Transporter>();
	    			_Builder.append("SELECT *,state_name,country_name,currency_name from" +
	    								" state_master d,country_master c,currency_master b,transporter_master a " +
	    								" where a.state_id=d.state_id and a.country_id=c.country_id and " +
	    								" a.default_currency_id=b.currency_id ");  
	    			if(null != _Transporter.getTransporterName() && !_Transporter.getTransporterName().equals("")){
	    				_Builder.append(" AND transporter_name like ?");
	    				valueList.add(_Transporter.getTransporterName().trim()+"%");
	    			}
	    			if(null != _Transporter.getCountry() && !_Transporter.getCountry().equals("")){
	    				_Builder.append(" AND a.country_id =?");
	    				valueList.add(_Transporter.getCountry().trim());
	    			}
	    			if(null != _Transporter.getCity() && !_Transporter.getCity().equals("")){
	    				_Builder.append(" AND city like ?");
	    				valueList.add(_Transporter.getCity().trim()+"%");
	    			}
	    			if(null != _Transporter.getState() && !_Transporter.getState().equals("")){
	    				_Builder.append(" AND a.state_id =?");
	    				valueList.add(_Transporter.getState().trim());
	    			}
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
	    				Transporter _Transporter2 =new Transporter();
	    				
	    				_Transporter2.setTransporterId((_ResultSet.getLong("transporter_id")));
	    				_Transporter2.setTransporterCode((_ResultSet.getString("transporter_code")));
	    				_Transporter2.setTransporterName((_ResultSet.getString("transporter_name")));
	    				_Transporter2.setAddress1((_ResultSet.getString("city")));
	    				_Transporter2.setContactPerson((_ResultSet.getString("contact_person")));
	    				_Transporter2.setPhoneNumber1((_ResultSet.getString("mobile_no")));
	    				
	    				TransporterList.add(_Transporter2);
	    				
	    			}
	    	
	    				_ResultSet.close();
	    				_Statement.close();
	    				
	    		    _Map.put("TransporterList", TransporterList);
	    		    _Map.put("TransporterListSize", TransporterList.size());
	    		    _Map.put("showTable",Boolean.TRUE );    		    
	    			
	    			if (null != _Connection && !_Connection.isClosed()) {
	    				Helper.closeConnection(_Connection);
	    			}
	    			getDefaultValues(_Map,request,_Transporter);
	    			List<LabelValue> stateList = getState(String.valueOf(_Transporter.getCountry()));
	    	   		_Map.put("stateList",stateList);
	    			BindException _BindException = new BindException(_Transporter,
	    					getCommandName(_Transporter));			
	    			_ModelAndView = getModelViewObject("TransporterView.jsp", _Map,request,response);			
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
	/* public ModelAndView print(HttpServletRequest request,
	    		HttpServletResponse response,Transporter _Transporter) throws Exception {
	    		ModelAndView _ModelAndView = null;				
	    		Map<String, Object> _Map = new HashMap<String, Object>();
	    		Connection _Connection=null;
	    		PreparedStatement _Statement=null;
	    		ResultSet _ResultSet=null;
	    		
	    		try {
	    			clearAllError();	
	    			String _Builder="";
	    			List<Transporter> TransporterList = new ArrayList<Transporter>();
	    			_Builder="SELECT *,state_name,country_name,currency_name from " +
	    					" state_master d,country_master c,currency_master b,transporter_master a " +
	    					" where a.state_id=d.state_id and a.country_id=c.country_id and a.default_currency_id=b.currency_id";  
	    			_Connection =Helper.getReportConnection();
	    			_Statement=_Connection.prepareStatement(_Builder.toString());
	    			_ResultSet =_Statement.executeQuery();
	    			while(_ResultSet.next())
	    			{
	    				Transporter _Transporter2 =new Transporter();
	    				
	    				_Transporter2.setTransporterCode((_ResultSet.getString("transporter_code")));
	    				_Transporter2.setTransporterName((_ResultSet.getString("transporter_name")));
	    				_Transporter2.setAddress1((_ResultSet.getString("address1")+" "+
	    						_ResultSet.getString("address2")+""+_ResultSet.getString("city")+" "
	    						+_ResultSet.getString("pincode")+" "
	    						+_ResultSet.getString("country_name")+" "
	    						+_ResultSet.getString("state_name")));
	    				_Transporter2.setDefaultCurrencyName((_ResultSet.getString("currency_name")));
	    				_Transporter2.setPhoneNumber1((_ResultSet.getString("telephone_no")+" "
	    	    				+_ResultSet.getString("mobile_no")+" "+_ResultSet.getString("fax_no")+" "+_ResultSet.getString("email_id")+" "+
	    	    						_ResultSet.getString("contact_person")+" "+_ResultSet.getString("contact_person_designation")));
	    			
	    				_Transporter2.setCreditLimit((_ResultSet.getFloat("credit_limit")));
	    				
	    				_Transporter2.setlSTNo((_ResultSet.getString("lst_no")));
	    				_Transporter2.setcSTNo((_ResultSet.getString("cst_no")));
	    				_Transporter2.settINNo((_ResultSet.getString("tin_no")));
	    				_Transporter2.setPanNo((_ResultSet.getString("pan_no")));
	    				
	    				TransporterList.add(_Transporter2);
	    				
	    			}
	    				_Transporter.setTitle("TRANSPORTER REPORT");
	    				_ResultSet.close();
	    				_Statement.close();
	    				
	    				HashMap<String, Object> conditionsMap = new HashMap<String, Object>();
	    				conditionsMap.put("TITLE", _Transporter.getTitle());
	    				request.setAttribute("TransporterList", TransporterList);
	    				
	    				if (!BaseJasperReport.callReport(request, response,
	    						conditionsMap, "TransporterReport").isEmpty()) {
	    					_Map.put("reportSuccessMsg", "Records");
	    				} else {
	    					addErrorMessage(Helper.getDynamicMessage("Common.norecord",null));
	    				}
	    			
	    			if (null != _Connection && !_Connection.isClosed()) {
	    				Helper.closeConnection(_Connection);
	    			}
	    			getDefaultValues(_Map,request,_Transporter);
	    			BindException _BindException = new BindException(_Transporter,
	    					getCommandName(_Transporter));			
	    			_ModelAndView = getModelViewObject("TransporterView.jsp", _Map,request,response);			
	    			_ModelAndView.addAllObjects(_BindException.getModel());
	    		} catch (Exception e) {
	    			_log.error(e.getMessage(), e); throw e;
	    		}
	    		
	    		return _ModelAndView;
	    	}*/
	 /**
		 * 
		 * @param request
		 * @param response
		 * @param _Transporter
		 * @return
		 * @throws Exception
		 */ 
	 public ModelAndView generateXl(HttpServletRequest request,
	    		HttpServletResponse response,Transporter _Transporter) throws Exception {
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
	    			List<String> valueList = new ArrayList<String>();
	    			StringBuilder _Builder= new StringBuilder();
	    			
	    			String currDateStr = Helper.getCurrentDateString();
	    			_Builder.append("SELECT *,state_name,country_name,currency_name from" +
							" state_master d,country_master c,currency_master b,transporter_master a " +
							" where a.state_id=d.state_id and a.country_id=c.country_id and " +
							" a.default_currency_id=b.currency_id ");  
						if(null != _Transporter.getTransporterName() && !_Transporter.getTransporterName().equals("")){
							_Builder.append(" AND transporter_name like ?");
							valueList.add(_Transporter.getTransporterName().trim()+"%");
						}
						if(null != _Transporter.getCountry() && !_Transporter.getCountry().equals("")){
							_Builder.append(" AND a.country_id =?");
							valueList.add(_Transporter.getCountry().trim());
						}
						if(null != _Transporter.getCity() && !_Transporter.getCity().equals("")){
							_Builder.append(" AND city like ?");
							valueList.add(_Transporter.getCity().trim()+"%");
						}
						if(null != _Transporter.getState() && !_Transporter.getState().equals("")){
							_Builder.append(" AND a.state_id =?");
							valueList.add(_Transporter.getState().trim());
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
	    				
	    				xtXLRow = new XtXLRow();
	    				xtXLCellList = new ArrayList<XtXLCell>();
	    				xtXLCellList.add(new XtXLCell("",Boolean.FALSE));
	    				xtXLRow.setXlCells(xtXLCellList);
	    				xtXLRowList.add(xtXLRow);
	    				
	    				xtXLRow = new XtXLRow();
	    				xtXLCellList = new ArrayList<XtXLCell>();
	    				xtXLCellList.add(new XtXLCell("TRANSPORTER REPORT AS ON "+currDateStr,Boolean.FALSE));
	    				xtXLRow.setXlCells(xtXLCellList);
	    				xtXLRowList.add(xtXLRow);
	    				
	    				xtXLRow = new XtXLRow();
	    				xtXLCellList = new ArrayList<XtXLCell>();
	    				xtXLCellList.add(new XtXLCell("",Boolean.FALSE));
	    				xtXLRow.setXlCells(xtXLCellList);
	    				xtXLRowList.add(xtXLRow);
	    				
					   xtXLCellList = new ArrayList<XtXLCell>(); 
					   xtXLRow = new XtXLRow();
					   xtXLCellList.add(new XtXLCell("Transporter Code"));
					   xtXLCellList.add(new XtXLCell("Transporter Name"));
					   xtXLCellList.add(new XtXLCell("Address"));
					   xtXLCellList.add(new XtXLCell("Contact Details"));
					   xtXLCellList.add(new XtXLCell("Default Currency"));
					   xtXLCellList.add(new XtXLCell("Credit Limit"));
					   xtXLCellList.add(new XtXLCell("LST No"));
					   xtXLCellList.add(new XtXLCell("CST No"));
					   xtXLCellList.add(new XtXLCell("TIN No"));
					   xtXLCellList.add(new XtXLCell("PAN No"));
					   

					   xtXLRow.setXlCells(xtXLCellList);
				   	   xtXLRowList.add(xtXLRow);
	    			
	    			while(_ResultSet.next()){
	    				 xtXLRow = new XtXLRow();
						 xtXLCellList = new ArrayList<XtXLCell>(); 
	    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("transporter_code")));
	    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("transporter_name")));
	    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("address1")+" "+(_ResultSet.getString("address2"))
	    						 +" "+(_ResultSet.getString("city")) +" "+(_ResultSet.getString("pincode"))
	    						 +" "+(_ResultSet.getString("country_name"))+" "+(_ResultSet.getString("state_name"))));
	    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("telephone_no")+" "+(_ResultSet.getString("mobile_no"))));
	    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("currency_name")));
	    				 xtXLCellList.add(new XtXLCell(_ResultSet.getString("credit_limit")));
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
	    							getSession(request), headNameList, xtXLRowList, " Transporter_Report", "_en");
	    					
	    				} else {
	    					addErrorMessage(Helper.getDynamicMessage("Common.norecord",	null));
	    				}
	    			if (null != _Connection && !_Connection.isClosed()) {
	    				Helper.closeConnection(_Connection);
	    			}
	    			BindException _BindException = new BindException(_Transporter,
	    					getCommandName(_Transporter));			
	    			_ModelAndView = getModelViewObject("TransporterView.jsp", _Map,request,response);			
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
	  * @param _SupplierHdr
	  * @return
	  * @throws Exception
	  */
	 public ModelAndView viewDtls(HttpServletRequest request,
				HttpServletResponse response,Transporter _Transporter) throws Exception {
				ModelAndView _ModelAndView = null;		
				Map<String, Object> _Map = new HashMap<String, Object>();   
				String jsp="";
				try {
					clearAllError();				
				
					String transporterId= request.getParameter("transporterId");
					Transporter _transId = tranManager.get(Transporter.class, Long.valueOf(transporterId));
					
						_Transporter.setTransporterCode(_transId.getTransporterCode());
						_Transporter.setTransporterName(_transId.getTransporterName());
						_Transporter.setAddress1(_transId.getAddress1());
						_Transporter.setAddress2(_transId.getAddress2());
						_Transporter.setCity(_transId.getCity());
						_Transporter.setStateName(_transId.getStaObj().getStateName());
						_Transporter.setCountry(_transId.getCountryObj().getCountryName());
						_Transporter.setPinCode(_transId.getPinCode());
						_Transporter.setPhoneNumber1(_transId.getPhoneNumber1());
						_Transporter.setMobileNo(_transId.getMobileNo());
						_Transporter.setFaxNumber(_transId.getFaxNumber());
						_Transporter.setEmailId(_transId.getEmailId());
						_Transporter.setContactPerson(_transId.getContactPerson());
						_Transporter.setContactPersonDesig(_transId.getContactPersonDesig());
						_Transporter.setCreditLimit(_transId.getCreditLimit());
						_Transporter.setDefaultCurrency(_transId.getCurObj().getCurrencyName());
						_Transporter.setlSTNo(_transId.getlSTNo());
						_Transporter.setcSTNo(_transId.getcSTNo());
						_Transporter.settINNo(_transId.gettINNo());
						_Transporter.setPanNo(_transId.getPanNo());
						_Transporter.setStatus(_transId.getStatus());
						
			    		jsp="TransporterReportPop.jsp";
			    		
			    		
			    		getDefaultValues(_Map,request,_Transporter);
						BindException _BindException = new BindException(_Transporter,
								getCommandName(_Transporter));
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
				HttpServletRequest request,Transporter _Transporter) throws Exception {		
			
			List<LabelValue> countryList = masterManager.getCountryList();
			Helper.getFirstElement(countryList, "C");
			_Map.put("countryList", countryList);
			
			List<LabelValue> stateList = masterManager.getCurStateList(_Transporter.getTransporterId());
			Helper.getFirstElement(stateList, "C");
			_Map.put("stateList", stateList);
			
		}
	
		public static MasterBO getMasterManager() {
			return masterManager;
		}

		public static void setMasterManager(MasterBO masterManager) {
			TransporterRepController.masterManager = masterManager;
		}
		public GenericManager<Transporter, Long> getTranManager() {
			return tranManager;
		}
		public void setTranManager(GenericManager<Transporter, Long> tranManager) {
			this.tranManager = tranManager;
		}
		
		
}
