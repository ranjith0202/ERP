
<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<link rel="stylesheet" href="<%=contextPath%>/jsp/css/style.css"
	type="text/css" media="screen">
<script type="text/javascript"
	src="<%=contextPath%><fmt:message key="jspath"/>GridController.js"></script>


<script type="text/javascript">
	function approve(value) {

		var confMsg;
		if (value == 'A') {
			confMsg = "Do you want to approve the Account?";
		} else if (value == 'D') {
			confMsg = "Do you want to delete the Account?";
		}

		if (confirm(confMsg)) {
			document.getElementById("methodType").value = value;
			submitForm('approveAccount');
		}

	}
</script>

<form:hidden path="depositId" />
<form:hidden path="methodType" />
<form:hidden path="isApproved" />

<input type="hidden" id="isNotClosed" name="isNotClosed" />
<input type="hidden" id="finalMsg" name="finalMsg" />
<div id="contentInfo">

<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
	<td colspan="4" class="gridHeaderTitle">PURCHASE ORDER</td>
	</tr>
	<tr>
		<td class="labelBg" width="20%"><spring:message code="po.No" /></td>
		<td class="labelInfo" width="30%">${command.poNo}</td>

		<td class="labelBg" width="20%"><spring:message code="po.date" /></td>
		<td class="labelInfo" width="30%">${command.poDateStr}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="po.type" /></td>
		<td class="labelInfo" width="30%">${command.poType}</td>

		<td class="labelBg"><spring:message code="Common.supplier" />
		<td class="labelInfo" width="30%">${command.supplierName}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="billing.to" />
		<td class="labelInfo" width="30%">${command.billingTo}</td>

		<td class="labelBg"><spring:message code="shipping.to" />
		<td class="labelInfo" width="30%">${command.shippingTo}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.supplier" /> <spring:message
			code="Common.refer" /></td>
		<td class="labelInfo" width="30%">${command.supplierRef}</td>

		<td class="labelBg">Other <spring:message code="Common.refer" />
		<td class="labelInfo" width="30%">${command.otherRef}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="dispatch.mode" /></td>
		<td class="labelInfo" width="30%">${command.dispatchMode}</td>

		<td class="labelBg">Other <spring:message code="po.destination"/></td>
		<td class="labelInfo" width="30%">${command.poDistination}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="po.delTerms" /></td>
		<td class="labelInfo" width="30%">${command.deliveryTerms}</td>

		<td class="labelBg"><spring:message code="po.payTerms"/></td>
		<td class="labelInfo" width="30%">${command.paymentTerms}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.createdBy"/></td>
		<td class="labelInfo" width="30%">${command.createdBy}</td>

		<td class="labelBg"><spring:message code="Common.createdTime"/></td>
		<td class="labelInfo" width="30%">${command.createdTime}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.modifyBy"/></td>
		<td class="labelInfo" width="30%">${command.modifyBy}</td>

		<td class="labelBg"><spring:message code="Common.modifyTime"/></td>
		<td class="labelInfo" width="30%">${command.modifyTime}</td>
	</tr>
	<tr>
		<td colspan="4">
		<div>
		<table id="tableID" width="100%" id="large" border="1" cellpadding="5"
			cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
			class="tabTableGridBorder" align="center">
			
			<tr>
				<c:choose>
				<c:when test="${command.poType ne null and command.poType eq 'P'}">
					
					<td class="labelBgBold" align="center" ><spring:message code="Pr.ReqNo" /></td>
				
					<td class="labelBgBold" align="right" width="15%" ><spring:message code="Common.item" /></td>
					<td class="labelBgBold" align="center" ><spring:message code="Common.uom" /></td>
					<td class="labelBgBold" align="center" ><spring:message code="PrRequest.requestQty" /></td>
					<td class="labelBgBold" align="center" ><spring:message code="Common.orderQty" /></td>
					<td class="labelBgBold" align="center" width="12%" ><spring:message code="po.dueDate" /><br> DD/MM/YYYY</td>
					<td class="labelBgBold" align="center"  ><spring:message code="Common.freightType" /></td>
					<td class="labelBgBold" align="center" ><spring:message code="Common.freight" /></td>
					<td class="labelBgBold" align="center" ><spring:message code="Common.discount" /></td>
					<td class="labelBgBold" align="center" ><spring:message code="Common.disAmount" /></td>
					<td class="labelBgBold" align="center" ><spring:message code="Common.rate" /></td>
					<td class="labelBgBold" align="center" ><spring:message code="Common.amount" /></td>
				</c:when>
			<c:otherwise>
				
				
				<td class="labelBgBold" align="right" width="25%"><spring:message code="Common.item" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.uom" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.orderQty" /></td>
				<td class="labelBgBold" align="center" width="12%"><spring:message code="po.dueDate" /><br>
				DD/MM/YYYY</td>
				<td class="labelBgBold" align="center"  ><spring:message code="Common.freightType" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.freight" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.discount" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.disAmount" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.rate" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.amount" /></td>
			</c:otherwise>
		</c:choose>
			</tr>
			<tr>

				<c:forEach items="${pageContainer.purchaseDtlList}" var="poDtlObj"
					varStatus="indexCount">
					
					<tr id=newRowId>
						<c:if
							test="${command.poTypeName ne null and command.poTypeName eq 'P'}">
						
							<td class="labelInfo" align="center">${poDtlObj.prNo}</td>
						</c:if>

						<td class="labelInfo" align="left">${poDtlObj.itemObj.itemCode} <br>
						${poDtlObj.itemObj.itemDisplayName}</td>
						<td class="labelInfo" align="center">${poDtlObj.uomObj.uomName}</td>
						<c:if
							test="${command.poTypeName ne null and command.poTypeName eq 'P'}">

							<td class="labelInfo" align="center">${poDtlObj.poReqQty}</td>
						</c:if>
						<td class="labelInfo" align="center">${poDtlObj.poOrderQty}</td>
						<td class="labelInfo" align="center">${poDtlObj.dueDtStr}</td>
						<td class="labelInfo" align="center">
						
						<c:if test="${poDtlObj.freightType  eq 1}">
						Fixed
						<br></c:if>
						<c:if test="${poDtlObj.freightType  eq 2}">
						%
						</c:if><br>
						${poDtlObj.freightPer} </td>
						<td class="labelInfo" align="right">${poDtlObj.freightAmt}</td>
						<td class="labelInfo" align="center">
						<c:if test="${poDtlObj.discType  eq 1}">
						Fixed
						<br></c:if>
						<c:if test="${poDtlObj.discType  eq 2}">
						%
						</c:if><br>
						${poDtlObj.discPer} </td>
						<td class="labelInfo" align="right">${poDtlObj.discAmt}</td>
						<td class="labelInfo" align="center">${poDtlObj.basic}</td>
						<td class="labelInfo" align="center">${poDtlObj.poItemAmount}</td>

					</tr>
				</c:forEach>
			</tr>

		</table>
		</div>
		</td>
 	<tr valign="top">
			<td colspan="2">
				<table width="100%" border="1" cellpadding="2" cellspacing="0" 
					bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="left">
					<tr>
						<td class="labelBgBoldLeft" width="30%"><spring:message code="Common.noofItem" /></td>	
						<td class="labelInfo" align="center" width="20%">${command.noItems}</td>
						<td class="labelBgBoldLeft" width="30%">Actual Freight Amount</td>
						<td class="labelInfo" align="center" width="10%">${command.totFreightCalc}</td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.totalQty"/></td>
						<td class="labelInfo" align="center">${command.totalQty}</td>
					</tr>
					
				</table>
			</td>
			<td colspan="2">
				<table width="90%" border="1" cellpadding="2" cellspacing="0" 
					bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="left">
					<tr>
						<td class="labelBgBoldLeft" width="72%"><spring:message code="Common.totalAmt"/></td>
						<td class="labelInfo" align="right">${command.totBasic}</td>					
					</tr>
					<c:forEach items="${pageContainer.poTaxDtlList}" var="poTaxDtlObj" varStatus="indexCount2"> 
					<input type="hidden" id="rowHiddenId2_${indexCount2.index}" name="rowHiddenId2_${indexCount2.index}" value="${indexCount2.index}" />
							<input type="hidden" id="taxId_${indexCount2.index}" name="taxId_${indexCount2.index}" value="${poTaxDtlObj.taxId}" />
					<c:if test="${poTaxDtlObj.taxAmount > 0 }">		
					<tr id= "${poTaxDtlObj.taxId}">
					
						<td class="labelBgBoldLeft">${poTaxDtlObj.taxName}</td>
						<td  class="labelInfo" align="right">${poTaxDtlObj.taxAmount}</td>
					</tr>
					</c:if>
					</c:forEach>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.freight"/></td>
						<td class="labelInfo" align="right">${command.totFreightAmt}</td>	
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.disAmount"/></td>
						<td class="labelInfo" align="right">${command.totDiscAmt}</td>	
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.subTot"/></td>
						<td class="labelInfo" align="right">${command.subTotal}	</td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.roundoff"/></td>
						<td class="labelInfo" align="right">${command.roundOf}	</td>					
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.total"/></td>
						<td class="labelInfo" align="right">${command.totalAmount}	</td>
					</tr>
				</table>
			</td>
		</tr>
	<tr>
		<td class="labelInfo" colspan="6" align="center">
		<button type="button" class="button" name="loginButton" id="saveBtnId"
			onclick="approve('A');" title="Save"><spring:message
			code="Button.approval" /></button>
		<button type="button" class="button" name="loginButton"
			onclick="approve('D');" title="Reject" id="deleteBtnId"><spring:message
			code="Button.reject" /></button>

		<button type="button" class="button" name="loginButton"
			onclick="callClose();" title=Close id="clearBtnId"><spring:message
			code="Button.close" /></button>
		</td>
	</tr>
</table>
</div>


<script type="text/javascript">
	var isApproved = document.getElementById("isApproved").value;

	if (isApproved == 'Y') {

		var depId = document.getElementById("depositId").value;
		var authMsg = '${pageContainer.authenticatedMsg}';
		var finalMsg = '${pageContainer.finalMsg}';
		$('#saveBtnId').hide();
		$('#deleteBtnId').hide();
		document.getElementById("finalMsg").value = finalMsg;
		document.getElementById("isNotClosed").value = 'N';
		alert(authMsg);

		window.opener.authParent(depId, 'A', finalMsg);
		self.close();

	} else if (isApproved == 'C') {
		var depId = document.getElementById("depositId").value;
		var authMsg = '${pageContainer.authenticatedMsg}';
		var finalMsg = '${pageContainer.finalMsg}';
		$('#saveBtnId').hide();
		$('#deleteBtnId').hide();
		document.getElementById("finalMsg").value = finalMsg;
		document.getElementById("isNotClosed").value = 'N';
		alert(authMsg);
		window.opener.authParent(depId, 'A', finalMsg);
		self.close();
	}

	function callClose() {

		var isNotClosed = document.getElementById("isNotClosed").value;
		if (isNotClosed == 'Y') {
			var depId = document.getElementById("fdDepositId").value;
			var finalMsg = document.getElementById("finalMsg").value;
			window.opener.authParent(depId, 'A', finalMsg);
			self.close();
		} else {
			window.close();
		}
	}
</script>
