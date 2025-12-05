package com.xaria.lionerp.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.xaria.erp.accounting.common.XTDirPath;
import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.common.Application;
import com.xaria.lionerp.lookup.BaseLookup;



/**
 *
 * @author Guna
 *
 */
public class LookupController extends MultiActionController {

	private static Logger _log = Logger.getLogger(LookupController.class);

	protected GenericManager<Object, Long> genericManager;

	public GenericManager<Object, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(GenericManager<Object, Long> genericManager) {
		this.genericManager = genericManager;
	}

	 
	public ModelAndView loadMethod(HttpServletRequest _Request,
			HttpServletResponse _Response) throws Exception {

		ModelAndView _ModelAndView = null;
		try {  
			_log.info("...........lookup load method.......");
			_Response.setHeader("cache-control", "no-cache");
			_Response.setHeader("cache-control", "no-store");
			_Response.setHeader("pragma", "no-cache");
			_Response.setDateHeader("expires", 0); 
			 _ModelAndView = new ModelAndView("LookupMaster");
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}

		return _ModelAndView;
	}
	
	/**
	 * Rendering grid records to the appropriate grid
	 * @param _Request
	 * @param _Response
	 * @throws Exception
	 */
	public ModelAndView populateGridData(HttpServletRequest _Request,
			HttpServletResponse _Response) throws Exception {		 
		ModelAndView _ModelAndView = null;
		try {
			String className = _Request.getParameter("lookupName");
			_log.info("...........className......."+className);
			/*Object _Object = Class.forName("com.xaria.finx.lookup." + className)
					.newInstance();*/
			
			String dirName=_Request.getParameter("dirName");
			String path="";
			_log.info("ssss..."+dirName);
				if(!"".equals(dirName) && !"null".equals(dirName) && null !=dirName) {
					path=XTDirPath.getDirPath(dirName.charAt(0));
				} else {
					path="com.xaria.lionerp.";
				}
				
				//System.out.println(path);
			
			_log.info(".....com.xaria.erp."+path+"lookup."+className);
			Object _Object = Class.forName(path+"lookup."+className)
			.newInstance();
			
			BaseLookup _BaseLookup = (BaseLookup) _Object; 
			_log.info("Thuuuuuuuuuuuuu..."+ _Request.getParameter("q")); 
			HttpSession _HttpSession = _Request.getSession(false);
			String rowsPerPage = _Request.getParameter("rp");
			String pageNumber = _Request.getParameter("page");
			String searchParamValue = _Request.getParameter("query");
			Object sessLookupValue = _HttpSession.getAttribute("lookupText");
			String searchParamName = _Request.getParameter("qtype");
			String sortorder = _Request.getParameter("sortorder");
			String checkBoxNeeded = _Request.getParameter("checkBoxNeeded"); 
			String searchNeeded = _Request.getParameter("searchNeeded");
			String isEditMode = _Request.getParameter("isEdit");

			if(null != sessLookupValue && sessLookupValue.toString().trim().length() > 0) {   
				searchParamValue = String.valueOf(sessLookupValue);
			}
			
			if(_Request.getParameter("query") != null && _Request.getParameter("query").trim().length() > 0) {
				searchParamValue = _Request.getParameter("query");
			}
			
			Map<String, String> basicValues = new HashMap<String, String>(); 
			basicValues.put("rowsPerPage", rowsPerPage);
			basicValues.put("pageNumber", pageNumber);
			basicValues.put("searchParamValue", searchParamValue);
			basicValues.put("sortorder", sortorder);
			basicValues.put("searchParamName", searchParamName);
			basicValues.put("checkBoxNeeded", checkBoxNeeded); 
			basicValues.put("searchNeeded", searchNeeded);
			basicValues.put("isEditMode",isEditMode);			
			
			_log.info("QQQQQQ..."+ _Request.getParameter("q")); 
			_log.info("lookupText..."+ _Request.getParameter("lookupText"));
			_log.info("query..."+ _Request.getParameter("query"));
			
			_log.info("rowsPerPage : " + rowsPerPage); 	 
			_log.info("pageNumber : " + pageNumber);  
			_log.info("lookupText : " + _Request.getParameter("lookupText"));
			_log.info("searchParamValue : " + searchParamValue);   
			_log.info("From Session : "+_HttpSession.getAttribute("lookupText")); 
			_log.info("searchParamName : " + searchParamName);
			_log.info("sortorder : " + sortorder);
			_log.info("====== Checkbox Neede Param : "+checkBoxNeeded);
			
			 _BaseLookup.populateGridData(_Request,genericManager,_Response,basicValues);
			 _ModelAndView = new ModelAndView("LookupMaster");
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
		 
	}
	 
	 
	public ModelAndView populateParsedVelocityGrid(HttpServletRequest _Request,
			HttpServletResponse _Response) throws Exception {
		ModelAndView _ModelAndView = null;		 
		try {			
			String className = _Request.getParameter("lookupName");
			//Object _Object = Class.forName("com.xaria.finx.lookup." + className).newInstance();
			
			String dirName=_Request.getParameter("dirName");
			String path="";
			_log.info("ssss..."+dirName);
				if(!"".equals(dirName) && !"null".equals(dirName) && null !=dirName) {
					path=XTDirPath.getDirPath(dirName.charAt(0));
				} else {
					path="com.xaria.lionerp.";
				}
				
			Object _Object = Class.forName(path+"lookup." + className).newInstance();
			
			BaseLookup _BaseLookup = (BaseLookup) _Object;
			Map<String, Object> _Map = new HashMap<String, Object>();
			Map<String, Object> vmParams = new HashMap<String, Object>();
			
			 HttpSession _HttpSession = _Request.getSession(false);	
			 _BaseLookup.populateGridHeadersAndColumn(_Request,
					genericManager,_Response,Application.VM_Template,vmParams);	
			 
			 if(null != _Request.getParameter("lookupText")){		 
				 _HttpSession.setAttribute("lookupText", _Request.getParameter("lookupText"));
			 }
			 _HttpSession.setAttribute("dirName", _Request.getParameter("dirName"));
			 _ModelAndView = new ModelAndView("LookupMaster");
			_ModelAndView.addObject("pageContainer", _Map);
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}

		return _ModelAndView;
	}
}
