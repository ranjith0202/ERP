package com.xaria.lionerp.lookup;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.velocity.Template;

import com.xaria.finx.bo.GenericManager;

/**
 * 
 * @author Gunasekaran
 * 15-Nov-2012
 *
 */
public abstract class  BaseLookup {

	/* Don't do - changes or added new*/
	public final String SEARCH_NEED="true";
	public final String paramURL="&methodName=populateGridData&checkBoxNeeded=false&searchNeeded=true&status=";
	
	public final String paramURLTrans = "&methodName=populateGridData&checkBoxNeeded=false&searchNeeded=true&transCode=";
	public final String firstCol="150",secondCol="200",thirdCol="207";	
	public static Map<String,String> gridBaseParams = new HashMap<String, String>();  
	/* Don't do - changes or added new*/
	
	
	static {
		gridBaseParams.put("checkBoxNeeded", "N");
		gridBaseParams.put("gridButtonNeeded", "false");
		gridBaseParams.put("searchNeeded", "true");
		gridBaseParams.put("sortorder", "asc");
	}
	
	
	public Logger _log = Logger.getLogger(BaseLookup.class);
	
	/**
	 * Displaying grid headers and column names
	 * @param _Request
	 * @param genericManager
	 * @param resp
	 * @throws Exception
	 */
	public void  populateGridHeadersAndColumn(HttpServletRequest _Request,
			GenericManager genericManager,HttpServletResponse resp,Template VM_Template,Map<String,Object> vmParams) throws Exception {
	}
	
	/**
	 * Rendering grid data's
	 * @param _Request
	 * @param genericManager
	 * @param resp
	 * @throws Exception
	 */
	public void  populateGridData(HttpServletRequest _Request,
			GenericManager genericManager,HttpServletResponse resp,Map<String, String> basicValues) throws Exception {
		
	}
	public String fetchUserLanguage(HttpServletRequest request) {  
		HttpSession session = request.getSession(false); 
		return "_" +(String) session.getAttribute("USER_LANG");
		
	}
}
