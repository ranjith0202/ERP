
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
	<td colspan="4" class="gridHeaderTitle">PURCHASE INVOICE</td>
	</tr>
	<tr>
		<td class="labelBg" width="20%"><spring:message code="Pi.InvNo" /></td>
		<td class="labelInfo" width="30%">${command.purInvNo}</td>

		<td class="labelBg" width="20%"><spring:message code="Common.supplier" /></td>
		<td class="labelInfo" width="30%">${command.supplierName}</td>
	</tr>
	<tr>
		<td class="labelBg" width="20%"><spring:message code="Grn.no" /></td>
		<td class="labelInfo" width="30%">${command.grnNo}</td>

		<td class="labelBg" width="20%"><spring:message code="Grn.inDate" /></td>
		<td class="labelInfo" width="30%">${command.purInvDateStr}</td>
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
		<table id="tableID" width="90%" id="large" border="1" cellpadding="5"
			cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
			class="tabTableGridBorder" align="center">
			
			<tr>
				   <td class="labelBgBold" align="center"><spring:message code="item.code" /></td>
				    <td class="labelBgBold" align="center"><spring:message code="item.name" /></td>
				    <td class="labelBgBold" align="center"><spring:message code="item.uom" /></td>
				    <td class="labelBgBold" align="center"><spring:message code="Grn.invoiceQty" /></td>
				    <td class="labelBgBold" align="center"><spring:message code="Common.rate" /></td>
				    <td class="labelBgBold" align="center"><spring:message code="Common.value" /></td>
				    <td class="labelBgBold" align="center"><spring:message code="Common.excise" /></td>
	     			<td class="labelBgBold" align="center"><spring:message code="Common.cst" /></td>
	    			<td class="labelBgBold" align="center"><spring:message code="Common.vat" /></td>
				    <td class="labelBgBold" align="center"><spring:message code="Common.amount" /></td>
			</tr>
			<tr>

				<c:forEach items="${pageContainer.purchaseInvDtList}" var="puInDtlObj"
					varStatus="indexCount">
					
					<tr id=newRowId>
					 	<td class="labelInfo" align="left">${puInDtlObj.itemObj.itemCode}</td>
						<td class="labelInfo" align="left">${puInDtlObj.itemObj.itemDisplayName}</td>
						<td class="labelInfo" align="center">${puInDtlObj.uomObj.uomName}</td>
						<td class="labelInfo" align="center">${puInDtlObj.itemInvQty}</td>
						<td class="labelInfo" align="right">${puInDtlObj.itemRate}</td>
						<td class="labelInfo" align="right">${puInDtlObj.basic}</td>
						<td class="labelInfo" align="right">${puInDtlObj.exdutyAmount}<br>
						${puInDtlObj.exDutyPer}% </td>
						<td class="labelInfo" align="right">${puInDtlObj.cstAmount}<br>
						${puInDtlObj.cstPer}%</td>
						<td class="labelInfo" align="right">${puInDtlObj.vatAmount}<br>
						${puInDtlObj.vatPer}%</td>
						<td class="labelInfo" align="right">${puInDtlObj.amount}</td>
					</tr>
				</c:forEach>
			</tr>
			<tr>
			  	<td colspan="4"> </td>
	  			<td class="labelBgBoldLeft" ><spring:message code="Common.total" /></td>
	  			<td class="labelInfo" align="right">${command.netAmount}</td>
	  			<td class="labelInfo" align="right">${command.totExceisDuty}</td>
	  			<td class="labelInfo" align="right">${command.totCst}</td>
	  			<td class="labelInfo" align="right">${command.totVatAmount}</td>
	  			<td class="labelInfo" align="right">${command.finalAmount}</td>
			</tr>
			<tr>
				<td colspan="8"> </td>
				<td class="labelBgBoldLeft" ><spring:message code="Common.discount" />
					<spring:message code="Common.discountPer" /></td>
				<td class="labelInfo" align="right">${command.discountPer}</td>
			</tr>
			<tr>
				<td colspan="8"> </td>
				<td class="labelBgBoldLeft" ><spring:message code="Common.disAmount" /></td>
				<td class="labelInfo" align="right">${command.discountAmt}</td>
			</tr>
			<tr>
				<td colspan="8"> </td>
				<td class="labelBgBoldLeft" ><spring:message code="pi.totChar" /></td>
				<td class="labelInfo" align="right">${command.totDeductAmt}</td>
			</tr>
			<tr>
				<td colspan="8"> </td>
				<td class="labelBgBoldLeft" ><spring:message code="Common.subTot" /></td>
				<td class="labelInfo" align="right">${command.subTotal}</td>
			</tr>
			<tr>
				<td colspan="8"> </td>
				<td class="labelBgBoldLeft" ><spring:message code="Common.roundoff" /></td>
				<td class="labelInfo" align="right">${command.roundOff}</td>
			</tr>
			<tr>
				<td colspan="8"> </td>
				<td class="labelBgBoldLeft" ><spring:message code="Common.total" /></td>
				<td class="labelInfo" align="right">${command.totalAmount}</td>
			</tr>
		</table>
		</div>
		</td></tr>
		<tr>
		<td colspan="6">
		<table width="90%" id="large" border="1" cellpadding="5"
			cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
			class="tabTableGridBorder" align="center">
			<tr>
				<td class="labelBg" width="14%"><spring:message code="Common.noofItem" /></td>
				<td class="labelInfo" align="center">${command.noItems}</td>
				<td class="labelBg" width="14%"><spring:message code="Common.totalQty" /></td>
				<td class="labelInfo" align="center">${command.totQty}</td>
			</tr>
		</table>
		</td>
	</tr>
		<tr>
			<td class="labelBg" width="20%"><spring:message code="pi.chargesApp" /></td>
			<td class="labelInfo" width="30%">${command.deductApplicable}</td>
	
		</tr>
			<c:if test="${command.deductApplicable ne null and command.deductApplicable eq 'Yes'}">
		<tr>
		<td colspan="4">
		<div>
		<table id="tableID" width="50%" id="large" border="1" cellpadding="5"
			cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
			class="tabTableGridBorder" align="left">
			
			<tr>
						<td class="labelBgBold" align="center" width="30%"><spring:message code="pi.charges"/></td>
						<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.perc"/></td>
						<td class="labelBgBold" align="center" width="20%"><spring:message code="Common.amount"/></td>
			</tr>
			<tr>

				<c:forEach items="${pageContainer.purchaseInvDedtList}" var="puInDedObj"
					varStatus="indexCount">
					
					<tr id=newRowId>
					 	<td class="labelInfo" align="left">${puInDedObj.deductObj.deductionName}</td>
						<td class="labelInfo" align="center">${puInDedObj.deductionPer}</td>
						<td class="labelInfo" align="right">${puInDedObj.duductAmount}</td>
					</tr>
				</c:forEach>
			</tr>

		</table>
		</div>
		</td>
		</tr>
		</c:if>
		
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
