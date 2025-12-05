package com.xaria.lionerp.report;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import org.apache.log4j.Logger;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.common.Application;
import com.xaria.finx.util.Helper;

public class  BaseJasperReport {

	public String jsperFileName;
	public HttpServletRequest _HttpServletRequest;
	public HttpServletResponse _HttpServletResponse;
	public static Logger _Logger = Logger.getLogger(BaseJasperReport.class.getName());
	public static HashMap<String,Object> parameters = new HashMap<String,Object>();
	public HashMap<String,Object> conditionsMap = new HashMap<String,Object>();

	public static GenericManager<Object, Long> genericManager;
	protected MasterBO masterManager;
	
	public void init()throws Exception {}

	public List<Object> triggerReport(HttpServletRequest
			request,HttpServletResponse response,HashMap<String,Object>
	conditionsMap,String reportName)throws Exception {return null;}



	public static List<Object> callReport(HttpServletRequest
			request,HttpServletResponse response,HashMap<String,Object>
	conditionsMap,String reportName)throws Exception {

		BaseJasperReport _BaseJasperReport =  (BaseJasperReport) Class.forName
											("com.xaria.lionerp.report."+reportName).newInstance();
		try {
			_BaseJasperReport._HttpServletRequest = request;
			_BaseJasperReport._HttpServletResponse = response;
			_BaseJasperReport.conditionsMap = conditionsMap;
			_BaseJasperReport.genericManager = genericManager;
			
			parameters.put("CURRENT_DATE",Helper.getApplicationDateStr());
			parameters.put("CURRENT_TIME",Helper.getCurrentTimeString());
			parameters.put("REPORT_TIME",Helper.getReportTime());
			parameters.put("APP_NAME",Helper.getAppPropertyStr("APP_NAME"));
			parameters.put("SUBREPORT_DIR",Application._ServletContext.getRealPath("/ReportTemplate/")+""+File.separator);

			_BaseJasperReport.init();

		 	List _ArrayList =_BaseJasperReport.triggerReport(request,response,
		 									conditionsMap,reportName);
			_Logger.info("_ArrayList.size()======================"+_ArrayList.size());
			
		 	if(null != _ArrayList && !_ArrayList.isEmpty()) {

				String reportFileName = Application._ServletContext.getRealPath("/ReportTemplate/"+
						_BaseJasperReport.jsperFileName);
				_Logger.info("report file ----->"+reportFileName);
				JasperPrint jasperPrint = JasperFillManager.fillReport(reportFileName,
						parameters,new JRBeanCollectionDataSource(_ArrayList));
				
				 HttpSession _HttpSession = request.getSession(false);
				_HttpSession.setAttribute("JsaperReportObject", jasperPrint);
		 	}
		 	
		    return _ArrayList;

		} catch (JRException e) {
			_Logger.error(e.getMessage(), e);
			throw e;
		}

	}
	
	
	public static List<Object> callReportGroups(HttpServletRequest
			request,HttpServletResponse response,HashMap<String,Object>
	conditionsMap,List<String> reportGroups)throws Exception {

		
		try {
			
			List<JasperPrint> jasperList = new ArrayList<JasperPrint>();
			
			if(reportGroups != null && ! reportGroups.isEmpty()) {
				
				int grouSize = reportGroups.size();
				for(int i=0;i < grouSize; i++) {
					
					BaseJasperReport _BaseJasperReport =  (BaseJasperReport) Class.forName
					("com.xaria.lionerp.report."+reportGroups.get(i)).newInstance();
					
					_BaseJasperReport._HttpServletRequest = request;
					_BaseJasperReport._HttpServletResponse = response;
					_BaseJasperReport.conditionsMap = conditionsMap;
					_BaseJasperReport.genericManager = genericManager;

					parameters.put("REPORT_TIME",Helper.getReportTime());
					parameters.put("APP_NAME",Helper.getAppPropertyStr("APP_NAME"));
					parameters.put("SUBREPORT_DIR",Application._ServletContext.getRealPath("/ReportTemplate/")+""+File.separator);

					_BaseJasperReport.init();

				 	List _ArrayList =_BaseJasperReport.triggerReport(request,response,
				 									conditionsMap,reportGroups.get(i));
;				 	
					_Logger.info("_ArrayList.size()......................."+_ArrayList.size());
					
				 	if(null != _ArrayList && !_ArrayList.isEmpty()) {

						String reportFileName = Application._ServletContext.getRealPath("/ReportTemplate/"+
								_BaseJasperReport.jsperFileName);
						_Logger.info("file nme......................."+reportFileName);
					
						JasperPrint jasperPrint = JasperFillManager.fillReport(reportFileName,
								parameters,new JRBeanCollectionDataSource(_ArrayList));
						
						jasperList.add(jasperPrint);
						
				 	} else {
				 		_Logger.info("file nme......................."+reportGroups.get(i));
				 		request.setAttribute("repName", reportGroups.get(i));
				 		jasperList = new ArrayList<JasperPrint>();
				 		break;
				 	}
				}
				
			}
			
			 HttpSession _HttpSession = request.getSession(false);
			_HttpSession.setAttribute("JsaperReportObjList", jasperList);
				
			List _ArrayList = new ArrayList();
			
			if(jasperList != null && ! jasperList.isEmpty()) {
				_ArrayList.add("Ok");
			} 
			

		    return _ArrayList;

		} catch (JRException e) {
			_Logger.error(e.getMessage(), e);
			throw e;
		}

	}


	
	public static List<Object> callAllReports(HttpServletRequest
			request,HttpServletResponse response,HashMap<String,Object>
	conditionsMap,List<String> reportGroups)throws Exception {

		
		try {
			
			List<JasperPrint> jasperList = new ArrayList<JasperPrint>();
			
			if(reportGroups != null && ! reportGroups.isEmpty()) {
				
				int grouSize = reportGroups.size();
				
				for(int i=0;i < grouSize; i++) {
					
					BaseJasperReport _BaseJasperReport =  (BaseJasperReport) Class.forName
					("com.xaria.lionerp.report."+reportGroups.get(i)).newInstance();
					
					_BaseJasperReport._HttpServletRequest = request;
					_BaseJasperReport._HttpServletResponse = response;
					_BaseJasperReport.conditionsMap = conditionsMap;
					_BaseJasperReport.genericManager = genericManager;

					parameters.put("REPORT_TIME",Helper.getReportTime());
					parameters.put("APP_NAME",Helper.getAppPropertyStr("APP_NAME"));
					parameters.put("SUBREPORT_DIR",Application._ServletContext.getRealPath("/ReportTemplate/")+""+File.separator);

					_BaseJasperReport.init();

				 	List _ArrayList =_BaseJasperReport.triggerReport(request,response,
				 									conditionsMap,reportGroups.get(i));
				 	
					_Logger.info("_ArrayList.size()......................."+_ArrayList.size());
					
				 	if(null != _ArrayList && !_ArrayList.isEmpty()) {

						String reportFileName = Application._ServletContext.getRealPath("/ReportTemplate/"+
								_BaseJasperReport.jsperFileName);
						_Logger.info("file nme......................."+reportFileName);
					
						JasperPrint jasperPrint = JasperFillManager.fillReport(reportFileName,
								parameters,new JRBeanCollectionDataSource(_ArrayList));
						
						jasperList.add(jasperPrint);
						
				 	} 
				}
				
			}
			
			 HttpSession _HttpSession = request.getSession(false);
			_HttpSession.setAttribute("JsaperReportObjList", jasperList);
				
			List _ArrayList = new ArrayList();
			
			if(jasperList != null && ! jasperList.isEmpty()) {
				_ArrayList.add("Ok");
			} 
			

		    return _ArrayList;

		} catch (JRException e) {
			_Logger.error(e.getMessage(), e);
			throw e;
		}

	}
	
	
	
	

	public static Logger get_Logger() {
		return _Logger;
	}



	public static void set_Logger(Logger logger) {
		_Logger = logger;
	}



	public HttpServletRequest get_HttpServletRequest() {
		return _HttpServletRequest;
	}



	public void set_HttpServletRequest(HttpServletRequest httpServletRequest) {
		_HttpServletRequest = httpServletRequest;
	}



	public HttpServletResponse get_HttpServletResponse() {
		return _HttpServletResponse;
	}



	public void set_HttpServletResponse(HttpServletResponse httpServletResponse) {
		_HttpServletResponse = httpServletResponse;
	}



	public HashMap<String, Object> getConditionsMap() {
		return conditionsMap;
	}



	public void setConditionsMap(HashMap<String, Object> conditionsMap) {
		this.conditionsMap = conditionsMap;
	}



	public GenericManager<Object, Long> getGenericManager() {
		return genericManager;
	}



	public void setGenericManager(GenericManager<Object, Long> genericManager) {
		this.genericManager = genericManager;
	}



	public String getJsperFileName() {
		return jsperFileName;
	}



	public void setJsperFileName(String jsperFileName) {
		this.jsperFileName = jsperFileName;
	}



	public HashMap<String, Object> getParameters() {
		return parameters;
	}



	public void setParameters(HashMap<String, Object> parameters) {
		this.parameters = parameters;
	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}


}
