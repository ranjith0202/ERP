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
import com.xaria.lionerp.lookup.bean.GridBean;
import com.xaria.lionerp.lookup.bean.GridEvent;
import com.xaria.lionerp.lookup.bean.UserMasterLookupBean;
import com.xaria.finx.util.Helper;

public class UserMasterLookup extends BaseLookup {
	
	String USER_LANGUAGE="";

	public void populateGridHeadersAndColumn(HttpServletRequest _Request,GenericManager genericManager,
		HttpServletResponse _Response,Template VM_Template,Map<String,Object> vmParams) throws Exception {		
		List<GridBean> gridDisplyaColumn = new ArrayList<GridBean>(); 
		Map<String,String> gridExtraParams = new HashMap<String, String>(); 
		List<LabelValue> searchColumnsNames = new ArrayList<LabelValue>(2);
		String status = _Request.getParameter("status");
		String branchId = _Request.getParameter("branchId");
		
		gridExtraParams = gridBaseParams;
		gridExtraParams.put("dataUrl", "lookupMaster.htm?lookupName=UserMasterLookup"+paramURL+status+"&branchId="+branchId);
		gridExtraParams.put("searchColumn", "userName");
		gridExtraParams.put("sortname", "userName");
		gridExtraParams.put("title", Helper.getDisplayMessage("User.lookup"));
		
		Template _Template = VM_Template; 

		gridDisplyaColumn.add(new GridBean((""),"userId","145","true","true",new GridEvent(),"center"));
		gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("User.login"),"userName",
				firstCol,"false","true",new GridEvent("process","procMe"),"left"));
		gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("User.type"),"userType",
				firstCol,"false","true",new GridEvent("process","procMe"),"left"));
		gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("Common.status"),"userStatus",
				thirdCol,"false","true",new GridEvent("process","procMe"),"center"));
		
		gridExtraParams.put("defaultSearch", Helper.getDisplayMessage("Common.userName"));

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
		String searchCondition = "",orderBy="userName";					
		Map<String, Object> hqlParamMap = new HashMap<String, Object>();
		
		if (pageNumber != null && rowsPerPage != null) {
			if(null == searchParamValue) {
				searchParamValue = "";
			} 
			
			String status = _Request.getParameter("status");
		
			if(SEARCH_NEED.equals(searchNeeded)) {
				searchCondition += " where roleId <> 1 and "+searchParamName+" like :searchParamValue ";
				hqlParamMap.put("searchParamValue", searchParamValue+"%");
			}
			
			/*int checkStatus=1;			
			if(status != null && !"null".equalsIgnoreCase(status)) {
				searchCondition += " and status= :statusParam";
				hqlParamMap.put("statusParam", checkStatus);
			}*/
			
			if(null != _Request.getParameter("branchId") && !"null".equals(_Request.getParameter("branchId")) 
					&& !"".equals(_Request.getParameter("branchId"))) {
				
				int branchId = 0;
				
				branchId = Integer.parseInt(_Request.getParameter("branchId"));
				
				if(branchId > 0 && !"null".equals(branchId)){
					searchCondition += " and homeBranch = '" + branchId + "'";
				}
			}
			
			
			
			
			String fetchQry = "select new com.xaria.lionerp.lookup.bean.UserMasterLookupBean(userId,"
				+ "userName,userType,status)"
				+ " from  UserMaster "+searchCondition+" order by "+orderBy +" " +sortorder;
			
			String countQry = "select count(userId)  from  UserMaster "+searchCondition;
	
			List<UserMasterLookupBean> _GridList = (ArrayList<UserMasterLookupBean>) genericManager
				.getLookUpList(fetchQry,hqlParamMap,Integer.parseInt(pageNumber),Integer.parseInt(rowsPerPage));
	
			long totalCount = genericManager.getLookUpTotalCount(countQry,hqlParamMap);

			if (_GridList.size() > 0) {
				int totalSize = _GridList.size();
				for (int i = 0; i < totalSize; i++) {
					UserMasterLookupBean user = _GridList.get(i);
					if(user.getUserType().equals('A')){
						user.setUserTypeLabel("Admin");
					}else if(user.getUserType().equals('M')){
						user.setUserTypeLabel("Manager");
					}else {
						user.setUserTypeLabel("Branch User");
					}
					buffer.append("{cell:['"+user.getUserId()
							+ " ','"
							+ user.getUserName()
							+ "','"
							+ user.getUserTypeLabel()
							+ "','"
							+ (Helper.getKeyDesc("common_status", String.valueOf(user.getStatus())))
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