
<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function viewPoDtls(value){
	var lookupURL = "purchaseOrderReport.htm?avoidToken=Y&methodName=viewDtls&poId="+value;
	var strFeatures = "width=900,height=570,status=no,resizable=yes,scrollbars=1";	   
	window.open(lookupURL,'_blank',strFeatures);
}
function view(){
	clearAllErrorFields();
	addDateFields('fromDateStr');
	addDateFields('toDateStr');
	addCompareDateFields('fromDateStr','toDateStr','toDateStr');
	if(document.getElementById('fromDateStr').value !=''){
		addMandatoryFields('toDateStr');
	}else{
		document.getElementById('fromDateStrerrId').innerHTML="";
	}
	if(document.getElementById('toDateStr').value !=''){
		addMandatoryFields('fromDateStr');
	}else{
		document.getElementById('toDateStrerrId').innerHTML="";
	}
	
	submitForm('view',true);
}

</script>
<form:hidden path="poId"/>

<div id="contentInfo">

 <table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">

	<tr>
		<td class="labelBg" width="20%"><spring:message code="po.No"/>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="poNo"	maxlength="20" cssClass="textField" title="PO No" />
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt" id="poNoerrId">
			<form:errors path="poNo"/></span>
		</td>
		
		<td class="labelBg"><spring:message code="Common.supplier"/></td>
		<td class="labelInfo"><form:select path="supplierId" 
			items="${pageContainer.supplierList}" cssClass="selectField"
			itemLabel="label" itemValue="lableValue" title="Supplier" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="supplierIderrId">
			<form:errors path="supplierId"/></span>
		</td>
	</tr>
	<tr>
		
		<td class="labelBg" width="20%"><spring:message code="Common.fromDate"/>
		</td>
		<td class="labelInfo"><form:input path="fromDateStr" 
            cssClass="textFieldDate" title="Date" maxlength="10" />&nbsp;
            <img id="dateImg1" width="19" height="19" border="0" 
				align="absmiddle" src="<%=contextPath%>
			<spring:message code="imagepath"/>cal-ico.gif" title="Calender"/>
					<script type="text/javascript">
						var cal = new Zapatec.Calendar.setup({
							inputField:"fromDateStr",
							ifFormat:"%d/%m/%Y",
							button:"dateImg1",
							showsTime:true
						});
					</script>
		</td>	
		<td class="errTD"><span class="errorMsgTxt" id="fromDateStrerrId"> 
				<form:errors path="fromDateStr"/></span>
		</td>		
		
		<td class="labelBg" width="20%"><spring:message code="Common.toDate"/>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="toDateStr" cssClass="textFieldDate" 
					maxlength="10" title="To Date" />&nbsp;<img
				id="dateImg" width="19" height="19" border="0" align="absmiddle"
				src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
				title="Calendar" /><script type="text/javascript">
										var cal = new Zapatec.Calendar.setup({
											inputField:"toDateStr",
											ifFormat:"%d/%m/%Y",
											button:"dateImg",
											showsTime:true
										});
									</script>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt" id="toDateStrerrId">
			<form:errors path="toDateStr"/></span>
		</td>
		
	</tr>
	<tr>
		<td colspan="6" align="center">
			
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="view()" title="Submit">
			<spring:message code="Button.view"/>
			</button><%-- 
			<button type="button" class="button" name="loginButton"
				onclick="submitForm('generateXl');" title="Export Excel" id="resetBtnId">
				<spring:message code="Button.exportXl"/>
			</button> --%>
		</td>
	</tr>

	<c:if test="${pageContainer.showTable}">
		<c:choose>
		<c:when test="${pageContainer.PurchaseOrderListSize ne null and pageContainer.PurchaseOrderListSize ne '[]'}">
			<table width="100%" border="1" cellpadding="5" cellspacing="0"
				align="center" bordercolor="#b7caf5" bgcolor="#FFFFFF"
				class="tabTableGridBorder">
				<tr class="secHead">
					<td class="labelBg" align="center" width="15%"><spring:message
						code="po.No" /></td>
					<td class="labelBg" align="center" width="15%"><spring:message
						code="po.date" /></td>
					<td class="labelBg" align="center" width="15%"><spring:message
						code="Common.supplier" /></td>
					<td class="labelBg" align="center" width="15%"><spring:message
						code="Common.noofItem" /></td>
					<td class="labelBg" align="center" width="15%"><spring:message
						code="po.type" /></td>
					<td class="labelBg" align="center" width="15%"><spring:message
						code="Common.status" /></td>
				</tr>
				<c:choose>
				 <c:when test="${pageContainer.PurchaseOrderList ne '[]'}"> 
				<c:forEach items="${pageContainer.PurchaseOrderList }"
							var="PurchaseOrderListSize" varStatus="indexCount">
		
					<tr>
						<td  align="center"><a href="#" onclick="viewPoDtls(${PurchaseOrderListSize.poId})">
							${PurchaseOrderListSize.poNo}</a></td>
						<td  align="center">${PurchaseOrderListSize.poDateStr}</td>
						<td  align="left">${PurchaseOrderListSize.supplierName}</td>
						<td  align="left">${PurchaseOrderListSize.noItems}</td>
						<td  align="left"><c:if test="${PurchaseOrderListSize.type eq 'N'}">New</c:if>
						<c:if test="${PurchaseOrderListSize.type eq 'P'}">From Purchase Request</c:if>
						</td>
						<td align="left"><c:if test="${PurchaseOrderListSize.poStatus eq '0'}">Active</c:if>
										<c:if test="${PurchaseOrderListSize.poStatus eq '1'}">New</c:if>
										<c:if test="${PurchaseOrderListSize.poStatus eq '2'}">Delete</c:if></td>
					</tr>
			</c:forEach>
			</c:when>
		<c:otherwise>
		<tr>
			<td colspan="10" align="center" class="mandatory"><spring:message code="Common.norecord" /></td>
		</tr>
		</c:otherwise>
		</c:choose>
<tr>
	<td align="center" colspan="10">
		<button type="button" class="button" name="loginButton" id="saveBtnId"
		onclick="submitForm('',false);" title="Reset"><spring:message
		code="Button.reset" /></button>
	</td>	
</tr>
</table>
</c:when>
</c:choose>
</c:if>
</table>
</div>
 
<script type="text/javascript">

if('${pageContainer.reportSuccessMsg}' == 'Records') {
	showReportPopup();
}

</script>