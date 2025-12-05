<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/SupplierRepController.js"></script>

<script type="text/javascript">

function clearValues() {
	clearAllErrorMessage();
	clearAllErrorFields();
	
	submitForm('clearValues',true);
}
function viewSupDtls(value){
	var lookupURL = "pendingPOReport.htm?avoidToken=Y&methodName=viewDtls&supplierId="+value;
	var strFeatures = "width=900,height=570,status=no,resizable=yes,scrollbars=1";	   
	window.open(lookupURL,'_blank',strFeatures);
}
function viewItemDtls(value){
	var lookupURL = "pendingPOReport.htm?avoidToken=Y&methodName=viewItmDtls&itemId="+value;
	var strFeatures = "width=900,height=570,status=no,resizable=yes,scrollbars=1";	   
	window.open(lookupURL,'_blank',strFeatures);
}

</script>

	<div id="contentInfo">
		<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
			bgcolor="#FFFFFF" class="tabTableBorder">
	
			<tr>
				<td class="labelBg"><spring:message code="Common.supplier"/></td>
				<td class="labelInfo"><form:select path="supplierId" 
					items="${pageContainer.supplierList}" cssClass="selectField"
					itemLabel="label" itemValue="lableValue" title="Supplier" />
				</td>
			</tr>

			<tr>
				<td class="labelBg"  width="7%"><spring:message code="Common.itemname"/></td>
				<td class="labelInfo" width="23%"><form:input path="itemName" maxlength="50"
					cssClass="textField" title="Item Name" /></td>
				<td class="errTD" width="7%"><span class="errorMsgTxt" id="itemNameerrId">
						<form:errors path="itemName" /> 
					</span>
				</td>
			</tr>

			<tr>
				<td class="labelBg"  width="7%"><spring:message code="po.No"/></td>
				<td class="labelInfo" width="23%"><form:input path="poNo" maxlength="50"
					cssClass="textField" title="Po No" />
				</td>
				<td class="errTD" width="7%"><span class="errorMsgTxt" id="poNoerrId">
						<form:errors path="poNo" /> 
					</span>
				</td>
			</tr>
	
			<tr>
				<td class="labelBg"  width="7%"><spring:message code="Common.groupBy"/></td>
				<td class="labelInfo" width="23%"><form:radiobuttons path="groupBy"	items="${pageContainer.groupByList}" itemLabel="label"
					itemValue="value" onclick="clearValues();" title="Group By" />
				</td>
				<td class="errTD" width="7%"><span class="errorMsgTxt" id="groupByerrId">
						<form:errors	path="groupBy" /> 
					</span>
				</td>
			</tr>
	
			<tr>
				<td>&nbsp;</td>
				<td class="labelInfo" colspan="2">
					<button type="button" class="button" name="loginButton"
						onclick="submitForm('view');" title="View" id="resetBtnId">
						<spring:message code="Button.view"/>
					</button>
			
					<spring:message code="Button.clear" var="resetToolTip" />
					<button type="button" class="button" name="loginButton"
						onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
					<spring:message code="Button.reset"/>
					</button>	
				</td>
			</tr>

<c:if test="${pageContainer.showTable}">
 <tr>
	<td colspan="6" >
		<table width="80%" border="1" id="large1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
			align="center" bgcolor="#FFFFFF" class="tabTableGridBorder" >
			<thead>
			  <tr>
			  	<c:if test="${command.groupBy eq '1'}">
			  		<td class="labelBgBold" width="20%"><spring:message code="Supplier.name" /></td>
					<td class="labelBgBold" ><spring:message code="Common.city" /></td>
					<td class="labelBgBold" ><spring:message code="Common.mobileNo" /></td>
					<td class="labelBgBold" >Balance Qty</td>
				</c:if>
				<c:if test="${command.groupBy eq '2'}">
					<td class="labelBgBold" width="20%"><spring:message code="Common.itemCode" /></td>
					<td class="labelBgBold" ><spring:message code="Common.itemName" /></td>
					<td class="labelBgBold" >Balance Qty</td>
				</c:if>
			</tr>
		   </thead>
			<c:choose>
				<c:when test="${pageContainer.PendingList ne '[]'}"> 
					<c:forEach items="${pageContainer.PendingList}" var="spObj">
						<input type="hidden" name="PendingListSize" id="PendingListSize"
	        				value="${pageContainer.PendingListSize}" />
						<tr>
							<c:if test="${command.groupBy eq '1'}">      
								<td class="labelInfo" align="left"><a href="#" onclick="viewSupDtls(${spObj.supplierId})">
									${spObj.supplierName}</a></td>
								<td class="labelInfo" align="left">${spObj.city}</td>
								<td class="labelInfo" align="left">${spObj.mobileNo}</td>	
								<td class="lableInfo" align="right">${spObj.balanceQty }</td>
							</c:if>	
							<c:if test="${command.groupBy eq '2'}">   
								<td class="labelInfo" align="left"><a href="#" onclick="viewItemDtls(${spObj.itemId})">
									${spObj.itemCode}</a></td>   
								<td class="labelInfo" align="left">${spObj.itemName}</td>
								<td class="lableInfo" align="right">${spObj.balanceQty }</td>
							</c:if>	
						</tr>
					</c:forEach>
		  	</c:when>
			<c:otherwise>
				<tr>
					<td colspan="6" align="center" class="mandatory"><spring:message code="Common.norecord" /></td>
				</tr>
			</c:otherwise>
	  	</c:choose> 
	</table>
  </td>
</tr>
<tr>
	<td align="center" colspan="6">
		<button type="button" class="button" name="loginButton" id="saveBtnId"
			onclick="submitForm('',false);" title="Back"><spring:message
			code="Button.back" /></button>
	</td>	
</tr>
</c:if>
</table>
</div>
<SCRIPT type=text/javascript>

	$(function() {
		$("#large1").tablesorter({
			widthFixed : true
		}).tablesorterPager({
			container : $("#pager")
		});
	});
	
	if('${pageContainer.reportSuccessMsg}' == 'Records') {
		showReportPopup();
	}
	
</SCRIPT>
