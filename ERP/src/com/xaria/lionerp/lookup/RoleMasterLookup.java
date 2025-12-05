package com.xaria.lionerp.lookup;

import java.io.PrintWriter;
import java.io.StringWriter;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.lookup.bean.GridBean;
import com.xaria.finx.lookup.bean.GridEvent;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.lookup.bean.RoleMasterLookupBean;
public class RoleMasterLookup extends BaseLookup {

	String USER_LANGUAGE="";

	public void populateGridHeadersAndColumn(HttpServletRequest _Request,
			GenericManager genericManager, HttpServletResponse _Response,Template VM_Template,Map<String,Object> vmParams)
			throws Exception 
		
	{
		
		List<GridBean> gridDisplyaColumn = new ArrayList<GridBean>(); 
		Map<String,String> gridExtraParams = new HashMap<String, String>(); 
		List<LabelValue> searchColumnsNames = new ArrayList<LabelValue>(2);
		String status = _Request.getParameter("status");
		//&lookupText=+_Request.getParameter("lookupText")
		gridExtraParams = gridBaseParams;
		gridExtraParams.put("dataUrl", "lookupMaster.htm?lookupName=RoleMasterLookup"+paramURL);
		gridExtraParams.put("searchColumn", "roleCode");
		gridExtraParams.put("sortname", "roleCode");
		gridExtraParams.put("title", Helper.getDisplayMessage("RoleMaster.title"));
		
		Template _Template = VM_Template; 

			gridDisplyaColumn.add(new GridBean((""),"userId","145","true","true",new GridEvent(),"center"));
			gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("Role.code"),"roleCode",
					firstCol,"false","true",new GridEvent("process","procMe"),"left"));
			gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("Role.Description"),"roleDesc",
					secondCol,"false","true",new GridEvent("process","procMe"),"left"));
			gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("Common.status"),"roleStatus",
					thirdCol,"false","true",new GridEvent("process","procMe"),"left"));
			
			gridExtraParams.put("defaultSearch", Helper.getDisplayMessage("Role.code"));
			searchColumnsNames.add(new LabelValue(Helper.getDisplayMessage("Role.Description"),"roleDesc"));

		
		
		/* create a context and add data */
		VelocityContext context = new VelocityContext(); 
		context.put("gridColumnDetails", gridDisplyaColumn);
		context.put("gridExtraParams", gridExtraParams);
		context.put("searchColumnsNames", searchColumnsNames);
		context.put("vmParams", vmParams);
		/* now render the template into a StringWriter */
		StringWriter writer = new StringWriter();
		_Template.merge(context, writer); 
		_Request.setAttribute("pageCodescript", writer.toString());
	}
	
	/**
	 * Rendering grid data's
	 * @param _Request
	 * @param genericManager
	 * @param resp
	 * @throws Exception
	 */
	public void populateGridData(HttpServletRequest _Request,GenericManager genericManager,
		HttpServletResponse _Response,Map<String, String> basicValues) throws Exception	{ 

		StringBuffer buffer = new StringBuffer(300); 
		String rowsPerPage = basicValues.get("rowsPerPage");
		String pageNumber = basicValues.get("pageNumber");
		String searchParamValue = basicValues.get("searchParamValue").trim(); 
		String searchParamName = basicValues.get("searchParamName").trim(); 
		String sortorder = basicValues.get("sortorder");   
		String searchNeeded = basicValues.get("searchNeeded"); 
		String searchCondition = "",orderBy="roleCode";		
		Map<String, Object> hqlParamMap = new HashMap<String, Object>();
		
		if (pageNumber != null && rowsPerPage != null) {
			
			if(null == searchParamValue) {
				searchParamValue = "";
			} 
		
			if(SEARCH_NEED.equals(searchNeeded)) {
				searchCondition += " where  roleId != 1 and "+searchParamName+" like :searchParamValue ";
				hqlParamMap.put("searchParamValue", searchParamValue+"%");
			}
			
			String fetchQry = "select new com.xaria.lionerp.lookup.bean.RoleMasterLookupBean(roleId,"
				+ "roleCode,roleDesc,roleStatus)"
				+ " from  RoleMaster "+searchCondition+" order by "+orderBy +" " +sortorder;
			
			String countQry = "select count(roleId)  from  RoleMaster "+searchCondition;
			
			List<RoleMasterLookupBean> _GridList = (ArrayList<RoleMasterLookupBean>) genericManager
				.getLookUpList(fetchQry,hqlParamMap,Integer.parseInt(pageNumber),Integer
							.parseInt(rowsPerPage));
	
			long totalCount = genericManager.getLookUpTotalCount(countQry,hqlParamMap);

			if (_GridList.size() > 0) {
				int totalSize = _GridList.size();
				for (int i = 0; i < totalSize; i++) {		
					RoleMasterLookupBean user = _GridList.get(i);
					buffer.append("{cell:['"+user.getRoleId()
						+ " ','"
						+ user.getRoleCode()
						+ "','"
						+ user.getRoleDesc()
						+ "','"
						+ (Helper.getKeyDesc("common_status", String.valueOf(user.getRoleStatus())))
						+ "']},");
				}
			}
		
			if (buffer != null && buffer.length() > 0) {
				int len = buffer.length();
				buffer.deleteCharAt(--len);
			}
			
			PrintWriter out = _Response.getWriter();
			_Response.setContentType("application/json");
			out.println("{");
			out.println("page: " + pageNumber + ",");
			out.println("total: " + totalCount + ",");
			out.println("rows: [");  
			out.println(buffer.toString()); 
			out.println("]}");
			out.close();
		}
	}
}
