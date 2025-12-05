<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>
<link rel="stylesheet" type="text/css" href="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.css">
<script type="text/javascript" src="<%=contextPath%><spring:message code="paginationpath"/>jquery-latest.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.js"></script>
<link href="<%=contextPath%><fmt:message key="stylepath"/>mdp.css" rel="stylesheet" type="text/css" />	
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>jquery.idTabs.min.js"></script>	

<script type="text/javascript">

	function formClose(){
		window.close();
	}

</script>
<form:hidden path="supplierId"/>
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" align="center"
		bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder">
	<tr>		
		<td colspan="8" class="gridHeaderTitle">Pending PO Report</td>		
	</tr>
	<tr>		
		<td class="labelBgBold"  width="20%">
			<spring:message code="Supplier.name"/></td>
		<td colspan="7">${command.supName}</td>
	</tr>	
	<tr>
	<td class="labelBgBold" align="center" width="15%"><spring:message code="po.No" /></td>
	<td class="labelBgBold" align="center" ><spring:message code="po.date" /></td>
	
	<td class="labelBgBold" align="center" ><spring:message code="item.code" /></td>
		<td class="labelBgBold" align="center" ><spring:message code="Common.itemname" /></td>
		<td class="labelBgBold" align="center" ><spring:message code="Common.uom" /></td>
		<td class="labelBgBold" align="center" ><spring:message code="PrRequest.orderedQty" /></td>
		<td class="labelBgBold" align="center" ><spring:message code="Grn.recQty" /></td>
		<td class="labelBgBold" align="center" ><spring:message code="po.balQty" /></td>
	</tr>
	<c:forEach items="${pageContainer.PendingList }"
							var="PurSize" varStatus="indexCount">
	<tr>
		<td >${PurSize.poNo}</td>
		<td >${PurSize.poDateStr}</td>
		<td >${PurSize.itemCode}</td>
		<td >${PurSize.itemName}</td>
		<td >${PurSize.uom}</td>
		<td align="right">${PurSize.orderQty}</td>
		<td align="right">${PurSize.recQty}</td>
		<td align="right">${PurSize.balanceQty}</td>
	</tr>
	</c:forEach>
	<tr><td colspan="6"></td>		
		<td class="labelBgBold" align="center" ><spring:message code="po.totBalQty" /></td>		
		<td >${command.totQty}</td>
	</tr>
	<tr>
		<td colspan="8" align="center" >
			<div style="btnPlace">
		    	<button type="button" class="button" name="loginButton"
					onclick="formClose();" title="Close" id="resetBtnId">
					Close</button>
			</div>
		</td>
	 </tr>
 </table>
</div>
	