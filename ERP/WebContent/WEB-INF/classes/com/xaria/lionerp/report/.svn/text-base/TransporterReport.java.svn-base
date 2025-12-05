package com.xaria.lionerp.report;

import java.util.HashMap;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TransporterReport extends BaseJasperReport{

	public void init() throws Exception {
		jsperFileName = "Transporter_Report.jasper";
		parameters.put("APPLICATION_NAME","Finx");
	}
	
	public List<Object> triggerReport(HttpServletRequest request, HttpServletResponse response,
		 HashMap<String, Object> conditionsMap, String reportName) throws Exception {
		
		 parameters.put("TITLE", conditionsMap.get("TITLE"));
	 
		 List<Object> _List = (List<Object>) request.getAttribute("TransporterList");
		 
		return _List;

	}
}
