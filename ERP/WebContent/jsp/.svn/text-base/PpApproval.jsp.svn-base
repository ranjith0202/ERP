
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
		<td colspan="4" class="gridHeaderTitle">PURCHASE PAYMENT</td>
	</tr>
	<tr>
		<td class="labelBg" width="20%"><spring:message
			code="Pur.PayRefNo" /></td>
		<td class="labelInfo" width="30%">${command.purchasePaymentRefNo}</td>

		<td class="labelBg" width="20%"><spring:message
			code="Common.date" /></td>
		<td class="labelInfo" width="30%">${command.purchasePaymentDateString}</td>

	</tr>
	<tr>
		<td class="labelBg" width="20%"><spring:message
			code="Common.supplier" /></td>
		<td class="labelInfo" width="30%">${command.supplierName}</td>

		<td class="labelBg" width="20%"><spring:message
			code="Common.totalPayAmount" /></td>
		<td class="labelInfo" width="30%">${command.totalPayAmount}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.createdBy" /></td>
		<td class="labelInfo" width="30%">${command.createdBy}</td>

		<td class="labelBg"><spring:message code="Common.createdTime" /></td>
		<td class="labelInfo" width="30%">${command.createdTime}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.modifyBy" /></td>
		<td class="labelInfo" width="30%">${command.modifyBy}</td>

		<td class="labelBg"><spring:message code="Common.modifyTime" /></td>
		<td class="labelInfo" width="30%">${command.modifyTime}</td>
	</tr>

	<tr>
		<td colspan="4">
		<div>
		<table id="tableID" width="90%" id="large" border="1" cellpadding="5"
			cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
			class="tabTableGridBorder" align="center">

			<tr>
				<td class="labelBgBold" align="center" width="10%"><spring:message
					code="Pi.InvNo" /></td>
				<td class="labelBgBold" align="center" width="10%"><spring:message
					code="Grn.inDate" /></td>
				<td class="labelBgBold" align="center" width="10%"><spring:message
					code="po.dueDate" /></td>
				<td class="labelBgBold" align="center" width="10%"><spring:message
					code="Common.invoiceAmount" /></td>
				<td class="labelBgBold" align="center" width="10%"><spring:message
					code="Common.paidAmount" /></td>
				<td class="labelBgBold" align="center" width="10%"><spring:message
					code="Common.balAmount" /></td>
				<td class="labelBgBold" align="center" width="10%"><spring:message
					code="Common.payAmount" /></td>


			</tr>
			<tr>

				<c:forEach items="${pageContainer.ppDtlList}" var="puInDtlObj"
					varStatus="indexCount">

					<tr id=newRowId>
						<td class="labelInfo" align="center">${puInDtlObj.pInvHdrObj.purInvNo}</td>
						<td class="labelInfo" align="center">${puInDtlObj.invoiceDateString}</td>
						<td class="labelInfo" align="center">${puInDtlObj.dueDateString}</td>
						<td class="labelInfo" align="center">${puInDtlObj.invoiceAmount}</td>
						<td class="labelInfo" align="right">${puInDtlObj.paidAmount}</td>
						<td class="labelInfo" align="right">${puInDtlObj.balanceAmount}</td>
						<td class="labelInfo" align="right">${puInDtlObj.payAmount}</td>
					</tr>
				</c:forEach>
			</tr>

		</table>
		</div>
		</td>
	</tr>
	<tr>
		<td colspan="6">
		<table width="20%" id="large" border="1" cellpadding="5"
			cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
			class="tabTableGridBorder" align="left">
			<tr>
				<td class="labelBg" width="10%"><spring:message
					code="Common.totalAmt" /></td>
				<td class="labelInfo" width="10%" align="center">${command.totalAmount}</td>
			</tr>
		</table>
		</td>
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
