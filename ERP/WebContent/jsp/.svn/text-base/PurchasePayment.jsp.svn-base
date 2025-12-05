<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=contextPath%><fmt:message key="jspath"/>GridController.js"></script>



<script type="text/javascript">
	var checkTotal;
	function totalCheck() {

		var totPaymentAmtHdr = document.getElementById('totalPayAmount').value;
		var totalAmount = document.getElementById('totalAmount').value;
		totPaymentAmtHdr = parseFloat(totPaymentAmtHdr);
		totalAmount = parseFloat(totalAmount);
		if (totPaymentAmtHdr - totalAmount == 0) {
			checkTotal = 'true';
			document.getElementById('totalAmounterrId').innerHTML = "";
		} else {
			checkTotal = 'false';
			document.getElementById('totalAmounterrId').innerHTML = "Total Amount Should Be Equal To Total Pay Amount";
		}
	}
	function save() {
		clearAllErrorFields();
		clearAllErrorMessage();

		if ('${command.purSupplierId}' != '') {
			var size = document.getElementById("totalRowCount").value;

			for ( var i = 0; i < size; i++) {
				if (document.getElementById("rowHiddenId_" + i) != "") {

					addMandatoryFields('payAmount_' + i);
					addFloatFields('payAmount_' + i);
					addNumberZeroFields('payAmount_' + i);
				}
			}
		}

		addMandatoryFields('purchasePaymentRefNo');
		addMandatoryFields('purchasePaymentDateString');
		addDateFields('purchasePaymentDateString');
		addMandatoryFields('purSupplierId');
		addMandatoryFields('paymentMode');
		addMandatoryFields('totalPayAmount');
		addMandatoryFields('totalAmount');
		addFloatFields('totalPayAmount');
		addAmtFieldsCheck('totalPayAmount', 'totalAmount');
		addNumberZeroFields('totalPayAmount');

		if (document.getElementById('paymentMode').value == 'Q') {
			addMandatoryFields('chequeNo');
			addNumberFields('chequeNo');
			addMandatoryFields('bankName');
			addMandatoryFields('branchName');
			addMandatoryFields('chequeDateString');
			addDateFields('chequeDateString');
		}
		submitForm('save', true);
	}

	function ppLookup() {
		document.getElementById('totalPayAmount').value = '0.0';
		document.getElementById('purchasePaymentId').value = "";
		var lookupText;
		if (clearFlag) {
			lookupText = '';
		} else {
			lookupText = document.getElementById('purchasePaymentRefNo').value;
		}
		var lookupURL = "lookupMaster.htm?lookupName=PurchasePayLookup&lookupText="
				+ lookupText;
		openLookup(lookupURL, 'purchasePaymentId', 'purchasePaymentRefNo');
		lookupText = document.getElementById('purchasePaymentId').value;
		if (lookupText != "") {
			submitForm('editPp');
		}

	}

	function changeSupplier(supplierId) {
		clearAllErrorFields();

		if (supplierId == '') {
			document.getElementById('purSupplierIderrId').innerHTML = "Required";
		} else {
			addMandatoryFields('supplierId');
			document.getElementById('totalPayAmount').value = '0.0';
			submitForm('view', true);
		}
	}

	function payMode(value) {
		clearAllErrorFields();
		clearAllErrorMessage();
		if (value == 'Q') {
			showElementById('chequeId');
			showElementById('chequeNameId');
		} else {
			document.getElementById('chequeNo').value = '';
			document.getElementById('bankName').value = '';
			document.getElementById('branchName').value = '';
			document.getElementById('chequeDateString').value = '';
			hideElementById('chequeId');
			hideElementById('chequeNameId');
		}
	}
</script>
<form:hidden path="purchasePaymentId" />
<input type="hidden" name="purPayDtlListSize" id="purPayDtlListSize"
	value="${pageContainer.purPayDtlListSize}" />

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>

		<td class="labelBg" width="20%"><spring:message
			code="Pur.PayRefNo" /></td>
		<td class="labelInfo" width="23%"><form:input
			path="purchasePaymentRefNo" maxlength="20" cssClass="textField"
			readonly="true" title="Purchase Pay Ref No" /> <a href="#"
			onclick="ppLookup();"><img
			src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
			<spring:message code="PurPay.lookuptitle"/> height="19" width="19"
			title="PP Lookup" alt="Lookup" border="0" align="absmiddle" /></a></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="purchasePaymentRefNoerrId"> <form:errors
			path="purchasePaymentRefNo" /></span></td>

		<td class="labelBg" width="20%"><spring:message
			code="Common.date" var="alertfromToolTip" />${alertfromToolTip}</td>
		<td class="labelInfo" width="23%"><form:input
			path="purchasePaymentDateString" maxlength="10"
			cssClass="textFieldDate" title="${alertfromToolTip}" /> <img
			id="dateImge0" border="0" width="19" height="19" border="0"
			align="absmiddle"
			src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
				var cal = new Zapatec.Calendar.setup({
					inputField : "purchasePaymentDateString",
					ifFormat : "%d/%m/%Y",
					button : "dateImge0",
					showsTime : false
				});
			</script></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="purchasePaymentDateStringerrId"><form:errors
			path="purchasePaymentDateString"></form:errors></span></td>
	</tr>

	<tr>
		<td class="labelBg" width="5%"><spring:message
			code="Common.supplier" /> <span class="mandatory"><spring:message
			code="Common.mandatory" /></span></td>
		<td class="labelInfo" width="5%"><form:select
			path="purSupplierId" items="${pageContainer.supplierList}"
			cssClass="selectField" itemLabel="label" itemValue="lableValue"
			onchange="changeSupplier(this.value);" title="Supplier" /></td>
		<td class="errTD"><span class="errorMsgTxt"
			id="purSupplierIderrId"> <form:errors path="purSupplierId" /></span></td>

		<td class="labelBg" width="20%"><spring:message
			code="Common.totalPayAmount" /></td>
		<td class="labelInfo" width="23%"><form:input
			path="totalPayAmount" maxlength="20" cssClass="textField"
			title="Total Pay Amount" /></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="totalPayAmounterrId"> <form:errors path="totalPayAmount" /></span>
		</td>
	</tr>

	<tr>
		<td class="labelBg"><spring:message code="Common.moPay" /> <span
			class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo"><form:select path="paymentMode"
			items="${pageContainer.paymentList}" itemLabel="label"
			itemValue="Value" cssClass="selectField"
			onchange="payMode(this.value);" title="Payment Mode" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="paymentModeerrId">
		<form:errors path="paymentMode">
		</form:errors></span></td>

		<td class="labelBg" width="20%"><spring:message
			code="Common.remarks" /></td>
		<td class="labelInfo" width="23%"><form:input path="remarks"
			maxlength="50" cssClass="textField" title="Remarks" /></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="remarkserrId"> <form:errors path="remarks" /></span></td>
	</tr>

	<tr style="display: none;" id="chequeId">

		<td class="labelBg" width="20%"><spring:message
			code="Common.chequeNo" /></td>
		<td class="labelInfo" width="23%"><form:input path="chequeNo"
			maxlength="20" cssClass="textField" title="Cheque No" /></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="chequeNoerrId"> <form:errors path="chequeNo" /></span></td>

		<td class="labelBg" width="20%"><spring:message
			code="Common.chequeDate" var="alertfromToolTip" />${alertfromToolTip}
		</td>
		<td class="labelInfo" width="23%"><form:input
			path="chequeDateString" maxlength="10" cssClass="textFieldDate"
			title="${alertfromToolTip}" /> <img id="dateImge1" border="0"
			width="19" height="19" border="0" align="absmiddle"
			src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
				var cal = new Zapatec.Calendar.setup({
					inputField : "chequeDateString",
					ifFormat : "%d/%m/%Y",
					button : "dateImge1",
					showsTime : false
				});
			</script></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="chequeDateStringerrId"><form:errors
			path="chequeDateString"></form:errors></span></td>

	</tr>
	<tr style="display: none;" id="chequeNameId">

		<td class="labelBg" width="20%"><spring:message
			code="Common.bankName" /></td>
		<td class="labelInfo" width="23%"><form:input path="bankName"
			maxlength="20" cssClass="textField" title="Bank Name" /></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="bankNameerrId"> <form:errors path="bankName" /></span></td>

		<td class="labelBg" width="20%"><spring:message
			code="Fdm.branchName" /></td>
		<td class="labelInfo" width="23%"><form:input path="branchName"
			maxlength="20" cssClass="textField" title="Branch Name" /></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="branchNameerrId"> <form:errors path="branchName" /></span></td>
	</tr>

	<c:if test="${pageContainer.showTable}">

		<tr>

			<td colspan=6><jsp:include flush="true"
				page="PurchasePayDtl.jsp" /></td>

		</tr>

		<tr>
			<td colspan="6">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<button type="button" class="button" name="button"
				title="${removToolTip}" onclick="deleteRow();" id="button"><spring:message
				code="Button.removeRows" /></button>
			</td>
		</tr>

		<tr>
			<td colspan="6">
			<table width="90%" id="large" border="1" cellpadding="5"
				cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
				class="tabTableGridBorder" align="center">

				<tr>
					<td class="labelBgBoldLeft"><spring:message
						code="Common.totalAmt" /></td>
					<td class="labelInfo"><form:input path="totalAmount"
						maxlength="20" readonly="true" cssClass="textAmtField"
						title="Total Amount" /></td>
					<td class="errTD"><span class="errorMsgTxt"
						id="totalAmounterrId"> <form:errors path="totalAmount" /></span></td>

				</tr>
			</table>
			</td>
		</tr>

	</c:if>


	<tr align="center">
		<td class="labelInfo" colspan="6"><spring:message
			code="Button.save" var="saveToolTip" /> <c:if
			test="${pageContainer.showSaveButton}">
			<button type="button" class="button" name="loginButton"
				id="saveBtnId" onclick="save();" title="Save"><spring:message
				code="Button.save" /></button>
		</c:if> <spring:message code="Button.clear" var="resetToolTip" />
		<button type="button" class="button" name="loginButton"
			onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
		<spring:message code="Button.reset" /></button>
		</td>
	</tr>

</table>
</div>

<script type="text/javascript">
	var clearFlag = false;
	function clearField() {
		if (clearFlag) {
			document.getElementById('purchasePaymentRefNo').value = '';
		}
		clearFlag = false;
	}

	if ('${command.purchasePaymentId}' != '') {
		document.getElementById('purchasePaymentRefNo').readOnly = true;
		clearFlag = false;
	} else {
		clearFlag = '${pageContainer.isAutoGen}';
	}
	payMode('${command.paymentMode}');

	if (('${command.status}') == '1') {
		document.getElementById('purSupplierId').disabled = true;
	}
</script>

