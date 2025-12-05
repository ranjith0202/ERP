<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=contextPath%><fmt:message key="jspath"/>GridController.js"></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/PurchaseInvController.js">
</script>
	

<script type="text/javascript">
	//array for clearing errMsg while click adddRow
	var gridErrIdList = new Array();
	var chekedDedFlag=false;
	gridErrIdList.push('deductId_');
	gridErrIdList.push('duductAmount_');
	gridErrIdList.push('deductionPer_');
	var isAutoGen='${pageContainer.isAutoGen}';
	 if(isAutoGen == 'false'){
	     isAutoGen=false;
	 }else{
	 	isAutoGen=true;
	 }

function grnLookup() {
	
	var lookupText;
	if(clearFlag){
		lookupText = '';
	} else {
		lookupText = document.getElementById('grnNo').value;
	}
	if(document.getElementById('supplierId').value == ''){
		document.getElementById('supplierIderrId').innerHTML="Required";
	}
	var supplierId = document.getElementById('supplierId').value;
	if(supplierId !=''){
		document.getElementById('supplierIderrId').innerHTML=" ";
		var lookupURL ="lookupMaster.htm?lookupName=PurchaseInvGrnLookup&lookupText="+lookupText+"&supplierId="+supplierId;
		openLookup(lookupURL, 'grnId', 'grnNo'); 
		lookupText = document.getElementById('grnId').value; 
		
		if (lookupText != "") {
			
			submitForm('editGrn');
		}
	}
	
	
}

function showDeductionList(value){
	if(value==1){
		$('#deductDtl').show();
		$('#deductDtl2').show();
		$('#deductDtlAdd').show();
		chekedDedFlag = true;
	}else{
		chekedDedFlag = false;
		$('#deductDtl').hide();
		$('#deductDtl2').hide();
		$('#deductDtlAdd').hide();
		
		var finalAmt = document.getElementById('finalAmount').value;
		document.getElementById('subTotal').value=finalAmt;
		
		document.getElementById('totDeductAmt').value=0;
		document.getElementById('totDeductCalc').value=0;
		document.getElementById('invoiceAmount').value=getRoundedQty(finalAmt);
		var roundOff = parseFloat(document.getElementById('invoiceAmount').value) - parseFloat(document.getElementById('subTotal').value);
		document.getElementById('roundOff').value=getDefaultRoundedValue(roundOff);
		var size = document.getElementById('totalRowCountDet').value;
		PurchaseInvController.clearDedutionList(size,callBackMethodDeduction);
		
	}
}

function callBackMethodDeduction(returnData){
	var checkBoxSize = returnData.length;
	var obj;
	
	 for(var i=0;i<checkBoxSize;i++){
		
	 	obj = returnData[i];
	 	
		document.getElementById('deductId_'+i).value=obj.deductId;
		document.getElementById('duductAmount_'+i).value=obj.duductAmount;
		document.getElementById('deductionPer_'+i).value=obj.deductionPer;
		
	}
	 chekedDedFlag = false;

}

function changeSupplier(){
	
	clearLookup('grnId','grnNo');
	}

function save(){
	
	clearAllErrorFields();
	clearAllErrorMessage();
	
	if(chekedDedFlag ){
		var dedSize=document.getElementById("totalRowCountDet").value;

		for(var i=0;i<dedSize;i++) {
			if(document.getElementById("rowHiddenIdDed_"+i) != ""){
				chekedFlag=true;
				addMandatoryFields('deductId_'+i);
				addMandatoryFields('duductAmount_'+i);
				addNumberZeroFields('duductAmount_'+i);
				addFloatFields('duductAmount_'+i);
				addFloatFields('deductionPer_'+i);
			}
		}
		if (!chekedFlag) {
			showCustomErrorMsg('atLeast_oneRecord');
			 return false;
		}
	}
	if('${command.grnId}' != ''){
		var size=document.getElementById("totalRowCount").value;
		
		for(var i=0;i<size;i++) {
			if(document.getElementById("rowHiddenId_"+i) != ""){
				
				addMandatoryFields('itemRate_'+i);
				addNumberZeroFields('itemRate_'+i);
				addFloatFields('itemRate_'+i);
			}
		}
	}
	
	addMandatoryFields('refNo');
	addMandatoryFields('purInvDateStr');
	addDateFields('purInvDateStr');
	addLookkpFields('grnId','grnNo');
	addMandatoryFields('grnNo');
	addMandatoryFields('supplierId');
	addMandatoryFields('paymentMode');
	addFloatFields('discountPer');
	addFloatFields('discountAmt');
	addNumberZeroFields('discountPer');
	//addNumberZeroFields('discountAmt');
	if(document.getElementById('paymentMode').value == 'E'){
		addMandatoryFields('creditDays');
		addNumberZeroFields('creditDays');
	}
	addNumberFields('creditDays');
	submitForm('save',true);
	
}

function piLookup(){
	document.getElementById('creditDays').value="";
	var lookupText;
	if(clearFlag){
		lookupText = '';
	} else {
		lookupText = document.getElementById('purInvNo').value;
	}
	var lookupURL ="lookupMaster.htm?lookupName=PurchaseInvLookup&lookupText="+lookupText;
	openLookup(lookupURL, 'purInvId', 'purInvNo'); 
	lookupText = document.getElementById('purInvId').value; 
	if (lookupText != "") {
		
		submitForm('editPi');
	}
	
}

function changePaymntMode(thisObj){
	if(document.getElementById('paymentMode').value !='E'){
		document.getElementById('creditDays').value=0;
		document.getElementById('creditDays').readOnly= true;
	}else{
		document.getElementById('creditDays').readOnly= false;
	}
}


</script>

<form:hidden path="grnId" />
<form:hidden path="purInvId"/>
<input type="hidden" name="gridDetlListSize" id="gridDetlListSize" value="${pageContainer.gridDetlListSize}"/>
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
	
		<td class="labelBg" ><spring:message code="Pi.InvNo" /> </td>
		<td class="labelInfo" ><form:input path="purInvNo"
			readonly="true" maxlength="20" cssClass="textField" title="Purchase Inv No"  /> <a href="#" onclick="piLookup();"><img
			src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
			<spring:message code="Grn.lookuptitle"/> height="19" width="19"
			title="PI Lookup" alt="Lookup" border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt" id="purInvNoerrId"> <form:errors path="purInvNo" /></span>
		</td>
	</tr>
	<tr>
	<td class="labelBg"><spring:message code="pi.refNo" />
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:input path="refNo"
			maxlength="20" cssClass="textField" title="Invoice Ref. No." /></td>
		<td class="errTD" ><span id="refNoerrId" class="errorMsgTxt"><form:errors
			path="refNo"></form:errors></span></td>
	
	</tr>
	<tr>
		<td class="labelBg" width="5%"><spring:message code="Common.supplier" /> <span
			class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="5%"><form:select path="supplierId" items="${pageContainer.supplierList}" cssClass="selectField"
			 itemLabel="label" itemValue="lableValue" onchange="changeSupplier()"  title="Supplier" />
		</td>
		<td class="errTD" ><span class="errorMsgTxt" id="supplierIderrId"> <form:errors path="supplierId" /></span></td>
	</tr>
	
	<tr>
	
		<td class="labelBg" ><spring:message code="Grn.no" /> </td>
		<td class="labelInfo" ><form:input path="grnNo"
			readonly="true" maxlength="10" cssClass="textField" title="GRN No"  /> <a href="#" onclick="grnLookup();"><img
			src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
			<spring:message code="Grn.lookuptitle"/> height="19" width="19"
			title="GRN Lookup" alt="Lookup" border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt" id="grnNoerrId"> <form:errors path="grnNo" /></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg" ><spring:message code="Grn.inDate"
			var="alertfromToolTip" />${alertfromToolTip}
		</td>
		<td class="labelInfo" ><form:input path="purInvDateStr"
			maxlength="10" cssClass="textFieldDate" title="${alertfromToolTip}" />
		<img id="dateImge0" border="0" width="19" height="19" border="0" align="absmiddle"
			src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
			var cal = new Zapatec.Calendar.setup({
				inputField : "purInvDateStr",
				ifFormat : "%d/%m/%Y",
				button : "dateImge0",
				showsTime : false
			});
			</script>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="purInvDateStrerrId"><form:errors path="purInvDateStr"></form:errors></span>
		</td>
	</tr>
	<tr>
	<td class="labelBg"><spring:message code="Common.paymentMode" var="pmodeToolTip" />${pmodeToolTip}
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="paymentMode"
			items="${pageContainer.paymentModeList}" itemLabel="label"
			itemValue="value" title="${pmodeToolTip}" cssClass="selectField" onchange="changePaymntMode(this);" />
		<td class="errTD" ><span class="errorMsgTxt" id="paymentModeerrId"> <form:errors
			path="paymentMode"></form:errors></span></td>
	</tr>
	<tr>
	<td class="labelBg"><spring:message code="PInvoice.creditDays" var="crdayToolTip" />${crdayToolTip}
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:input path="creditDays"
			maxlength="3" cssClass="textField" title="${crdayToolTip}" onblur="cheeckNum()" /></td>
		<td class="errTD" ><span id="creditDayserrId" class="errorMsgTxt"><form:errors
			path="creditDays"></form:errors></span></td>
	
	</tr>
	
    <c:if test="${command.grnId ne null }">

	<tr>
		<td colspan=6><jsp:include flush="true" page="PurchaseInvDtl.jsp" /></td>
	</tr>
	
	<tr>
		<td colspan="6">
		<table width="90%" id="large" border="1" cellpadding="5"
			cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
			class="tabTableGridBorder" align="center">
			<tr>
				<td class="labelBg"><spring:message code="Common.noofItem" /></td>
				<td class="labelInfo"><form:input path="totalItems" maxlength="20" readonly="true"
					cssClass="textField" title="No Of Items" /></td>
				<td class="errTD"><span class="errorMsgTxt" id="totalItemserrId">
				<form:errors path="totalItems" /></span></td>

				<td class="labelBg"><spring:message code="Common.totalQty" /></td>
				<td class="labelInfo"><form:input path="totalQty"
					maxlength="20" readonly="true" cssClass="textField" title="Total Qty" /></td>
				<td class="errTD"><span class="errorMsgTxt" id="totalQtyerrId">
				<form:errors path="totalQty" /></span></td>
			</tr>
		</table>
		</td>
	</tr>
	  <tr>
		<td class="labelBg">
			<spring:message code="pi.chargesApp" />
		</td>
		<td class="labelInfo">
			<form:radiobuttons path="deductApplicable"  
			items="${pageContainer.deductApplicableList}" itemLabel="label"
			itemValue="value" onclick="showDeductionList(this.value)"  title="Deduct Applicable" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="deductApplicableerrId"><form:errors path="deductApplicable"/></span>
		</td>
    </tr>	
	<tr id="deductDtl">
	
		<td colspan=6><jsp:include flush="true" page="PurchaseInvDeductDtl.jsp" /></td>
	
	</tr>
	
	 <tr id="deductDtlAdd">
		<td colspan="6">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		 <button  type="button" class="button" name="button" title="${addToolTip}"
					onclick="addRowIdOldNew();" id="button"><spring:message
					code="Button.addRows" /></button>
			<button type="button" class="button" name="button" title="${removToolTip}"
					onclick="deleteRow();" id="button"><spring:message
					code="Button.removeRows" /></button>
	</tr>
	<tr id="deductDtl2">
		<td class="labelBgBoldLeft" ><spring:message code="pi.totChar" /></td>
		<td class="labelInfo" align="left" ><form:input path="totDeductCalc"
			maxlength="10" readonly="true" cssClass="textAmtField" title="Total Deduct Amount" /></td>
	</tr>
</c:if>
	
	<tr align="center">
		<td class="labelInfo" colspan="6"><spring:message
			code="Button.save" var="saveToolTip" />
		<c:if test="${pageContainer.showSaveButton}">
		   <button type="button" class="button" name="loginButton" id="saveBtnId"
					onclick="save();" title="Save">
				<spring:message code="Button.save"/>
			</button>
		</c:if>
		<spring:message code="Button.clear" var="resetToolTip" />
		<button type="button" class="button" name="loginButton" onclick="submitForm('');" 
				title="${resetToolTip}" id="resetBtnId"> 
				<spring:message code="Button.reset" />
		</button>
		</td>
	</tr>
</table>
</div>

<script type="text/javascript">
var clearFlag=false;
function clearField(){
	if(clearFlag){
		document.getElementById('grnNo').value='';
	}
	clearFlag=false;
}

if('${command.grnId}' != ''){
	document.getElementById('grnNo').readOnly=true;
	clearFlag=false;
} else {
	 clearFlag='${pageContainer.isAutoGen}';
}

if('${command.deductApplicable}' == 1 ){
	showDeductionList(1);
}else{
	showDeductionList(0);
}
</script>