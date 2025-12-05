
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
import com.xaria.lionerp.lookup.bean.BranchMasterLookupBean;

/**
 * 
 * Inba
 *
 */

public class BranchMasterLookup extends BaseLookup {

	public void populateGridHeadersAndColumn(HttpServletRequest _Request,
		GenericManager genericManager, HttpServletResponse _Response,Template VM_Template,
		Map<String,Object> vmParams) throws Exception {
		Template _Template = VM_Template; 
		List<GridBean> gridDisplyaColumn = new ArrayList<GridBean>(); 
		Map<String,String> gridExtraParams = new HashMap<String, String>();  
		List<LabelValue> searchColumnsNames = new ArrayList<LabelValue>(2);
		
		gridExtraParams = gridBaseParams;
		String status = _Request.getParameter("status");
		String companyId = _Request.getParameter("companyId");
		gridExtraParams.put("title", Helper.getDisplayMessage("BranchMaster.lookuptitle"));
		gridExtraParams.put("dataUrl", "lookupMaster.htm?lookupName=BranchMasterLookup"+paramURL+status+"&companyId="+companyId);
		gridExtraParams.put("searchColumn", "branchName");    
		gridExtraParams.put("sortname", "branchName"); 
		
			gridDisplyaColumn.add(new GridBean("","branchId",
					"0","true","true",new GridEvent(),"center"));
			gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("Company.companyName"),"companyName",
					firstCol,"false","true",new GridEvent("process","procMe"),"left"));
			gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("Fdm.branchName"),"branchName",
					secondCol,"false","true",new GridEvent("process","procMe"),"left"));
			gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("Common.status"),"status",
					secondCol,"false","true",new GridEvent("process","procMe"),"left"));
			
			gridExtraParams.put("defaultSearch", Helper.getDisplayMessage("Fdm.branchName"));
			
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
	public void populateGridData(HttpServletRequest _Request,
		GenericManager genericManager, HttpServletResponse _Response,Map<String, String> basicValues)
		throws Exception { 		
		StringBuffer buffer = new StringBuffer(300); 
		String rowsPerPage = basicValues.get("rowsPerPage");
		String pageNumber = basicValues.get("pageNumber");
		String searchParamValue = basicValues.get("searchParamValue").trim(); 
		String searchParamName = basicValues.get("searchParamName").trim(); 
		String sortorder = basicValues.get("sortorder");   
		String searchNeeded = basicValues.get("searchNeeded"); 
		String orderBy = "branchName";
		
		Map<String, Object> hqlParamMap = new HashMap<String, Object>();

		if (pageNumber != null && rowsPerPage != null) {

			if(null == searchParamValue) {
				searchParamValue = "";
			} 
			 
			String searchCondition ="";
			
            String status = _Request.getParameter("status");
            Long companyId =null;
            
			if(SEARCH_NEED.equals(searchNeeded)) {
				searchCondition += " where  "+searchParamName+" like :searchParamValue ";
				hqlParamMap.put("searchParamValue", searchParamValue+"%");
			}  
			  if(null != _Request.getParameter("companyId") && !("null").equals(_Request.getParameter("companyId"))) {
					
	        	   companyId = Long.valueOf(_Request.getParameter("companyId"));
	            	searchCondition += " and companyId in("+companyId+") ";
	            }
			  
			  String fetchQry = "select new com.xaria.lionerp.lookup.bean.BranchMasterLookupBean(branchId,"
						+ "companyObj.companyName,branchName,status) from  BranchMaster "+searchCondition+" order by "+orderBy +" " +sortorder;
			
						
			String countQry = "select count(branchId) from  BranchMaster "+searchCondition;  
			
			List<BranchMasterLookupBean> _GridList = (ArrayList<BranchMasterLookupBean>) genericManager
					.getLookUpList(fetchQry, hqlParamMap,Integer.parseInt(pageNumber),Integer
									.parseInt(rowsPerPage));
			
			long totalCount = genericManager.getLookUpTotalCount(countQry,hqlParamMap);

			if (_GridList.size() > 0) {
				int totalSize = _GridList.size();
				
				for (int i = 0; i < totalSize; i++) {
					BranchMasterLookupBean _BranchMasterLookup = _GridList.get(i);					
					buffer
					.append("{cell:['"+_BranchMasterLookup.getBranchId()
							+ " ','"
							+ _BranchMasterLookup.getCompanyName()
							+ " ','"
							+ _BranchMasterLookup.getBranchName()
							+ " ','"
							+ Helper.getKeyDesc("common_status", _BranchMasterLookup.getStatus().toString())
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
