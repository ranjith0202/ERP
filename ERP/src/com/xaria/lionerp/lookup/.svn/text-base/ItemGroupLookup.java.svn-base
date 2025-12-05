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
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.lookup.bean.GridBean;
import com.xaria.lionerp.lookup.bean.GridEvent;
import com.xaria.lionerp.lookup.bean.ItemGroupLookupBean;


public class ItemGroupLookup extends BaseLookup {

	String USER_LANGUAGE="ENGLISH";
	public void populateGridHeadersAndColumn(HttpServletRequest _Request,
			GenericManager genericManager, HttpServletResponse _Response,Template VM_Template,Map<String,Object> vmParams)
			throws Exception {
		
		
		List<GridBean> gridDisplyaColumn = new ArrayList<GridBean>(); 
		Map<String,String> gridExtraParams = new HashMap<String, String>(); 
		//USER_LANGUAGE = fetchUserLanguage(_Request);
		
		
		
		Template _Template = VM_Template; 
		
		
			gridDisplyaColumn.add(new GridBean("","ItemGroupId",
					"0","true","true",new GridEvent(),"center"));
			gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("ItemGroup.code"),"itemGroupCode",
					"190","false","true",new GridEvent("process","procMe"),"left"));
			gridDisplyaColumn.add(new GridBean(Helper.getDisplayMessage("Item.groupName"),"itemGroupNameEng",
					"150","false","true",new GridEvent("process","procMe"),"left"));
				
		String status = _Request.getParameter("statusType") ;
		
		_log.info("Status............................>"+_Request.getParameter("statusType"));
		
		gridExtraParams.put("dataUrl", "lookupMaster.htm?lookupName=ItemGroupLookup&methodName=populateGridData&checkBoxNeeded="+false+"&statusType="+status);
		gridExtraParams.put("checkBoxNeeded", "N");
		gridExtraParams.put("gridButtonNeeded", "false");
		gridExtraParams.put("searchColumn", "itemGroupCode");
		gridExtraParams.put("sortname", "itemGroupCode");
		gridExtraParams.put("sortorder", "asc");
		gridExtraParams.put("title", "Item Group Code");
		
		/*create a context and add data */
		VelocityContext context = new VelocityContext(); 
		context.put("gridColumnDetails", gridDisplyaColumn);
		context.put("gridExtraParams", gridExtraParams);
		
		/* now render the template into a StringWriter */
		StringWriter writer = new StringWriter();
		_Template.merge(context, writer); 
		_Request.setAttribute("pageCodescript", writer.toString());
	}
	
	public void populateGridData(HttpServletRequest _Request,
			GenericManager genericManager, HttpServletResponse _Response,Map<String, String> basicValues)
			throws Exception { 
		
		
		StringBuffer buffer = new StringBuffer(300); 
		String rowsPerPage = basicValues.get("rowsPerPage");
		String pageNumber = basicValues.get("pageNumber");
		String searchParamValue = basicValues.get("searchParamValue"); 
		String searchParamName = basicValues.get("searchParamName"); 
		String sortorder = basicValues.get("sortorder");   
		String searchParamValue1 = basicValues.get("searchParamValue1"); 
		String searchParamName1 = basicValues.get("searchParamName1"); 
		String searchNeeded = basicValues.get("searchNeeded");
		USER_LANGUAGE = fetchUserLanguage(_Request);
		Map<String, Object> hqlParamMap = new HashMap<String, Object>();
		
		if (pageNumber != null && rowsPerPage != null) {

			if(null == searchParamValue) {
				searchParamValue = "";
			}
			
          String nameSubQry = "",orderBy="itemGroupCode";
			
			
				nameSubQry = "itemGroupNameEng";
			
			String searchCondition = "";
			if(SEARCH_NEED.equals(searchNeeded)) {
				searchCondition += " and  "+searchParamName+" like :searchParamValue ";
				hqlParamMap.put("searchParamValue", searchParamValue+"%");
			}
			
          String status=_Request.getParameter("statusType");
			
          _log.info("status-------------------->"+status);
			
          String statusSubQry = "";
          
			 if(!"".equals(status) && status.trim().length()>0 ){
				 statusSubQry =" AND itemGroupStatus = "+status;
				
			 }
			 
			 _log.info("statusSubQry-------------------->"+statusSubQry);
			
			String fetchQry = "select new com.xaria.erp.lookup.bean.ItemGroupLookupBean(ItemGroupId,"
				+ " itemGroupCode,"+nameSubQry+")"
				+ " from  ItemGroup "+searchCondition+" where "+searchParamName1+" ="+ searchParamValue1+" "+statusSubQry+" order by "+orderBy+" " + sortorder;
			
			_log.info("fetchQry............................>"+fetchQry);
			String countQry = "select count(ItemGroupId) "
				+ "from  ItemGroup  "+searchCondition+" where "+searchParamName1+" ="+ searchParamValue1+" "+statusSubQry+" order by "+orderBy+" " + sortorder; 
			
			
			_log.info("countQry............................>"+countQry);
				
				
			
			List<ItemGroupLookupBean> _GridList = (ArrayList<ItemGroupLookupBean>) genericManager
					.getLookUpList(fetchQry,hqlParamMap, Integer.parseInt(pageNumber),Integer
									.parseInt(rowsPerPage));
			_log.info("_GridList............................>"+_GridList);
			long totalCount = genericManager.getLookUpTotalCount(countQry,hqlParamMap);
			  

			if (_GridList.size() > 0) {
				int totalSize = _GridList.size();
				
				for (int i = 0; i < totalSize; i++) {

					ItemGroupLookupBean itemGrp = _GridList.get(i);
					
					buffer
					.append("{cell:['"+itemGrp.getItemGroupId()
							+ " ','"
							+ itemGrp.getItemGroupCode()
							+ "','"
							+ itemGrp.getItemGroupNameEng()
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
