<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/GrnController.js"></script>
<script type="text/javascript"
	src="<%=contextPath%><fmt:message key="jspath"/>GridController.js"></script>
	

<script type="text/javascript">
	//array for clearing errMsg while click adddRow
	var gridErrIdList = new Array();
	gridErrIdList.push('grnInvQty_');
	gridErrIdList.push('grnRecdQty_');
	gridErrIdList.push('grnDeptId_');
	gridErrIdList.push('stockAreaId_');
	
	var isAutoGen='${pageContainer.isAutoGen}';
	 if(isAutoGen == 'false'){
	     isAutoGen=false;
	 }else{
	 	isAutoGen=true;
	 }
function save() {
	
	clearAllErrorFields();
	clearAllErrorMessage();
	
	//addMandatoryFields('poNo');
	addMandatoryFields('transportId');
	addMandatoryFields('supplierId');
	addDateFields('invDateStr');
	addDateFields('dcDateStr');
	addDateFields('grnDateStr');
	//addNumberFields('inspectedby');
	addMandatoryFields('grnDateStr');
	addMandatoryFields('invDateStr');
	addMandatoryFields('dcDateStr');
	
	if(isAutoGen){
    	if(!clearFlag && document.getElementById('grnId').value ==''){
    		
			//addTransNoFields('grnNo');
		}
	} else {
		addMandatoryFields('grnNo');
	}
		var size=document.getElementById("totalRowCount").value;
		var chekedFlag=false;
		
		for(var i=0;i<size;i++) {
			if(document.getElementById("rowHiddenId_"+i) != ""){
		 		
				chekedFlag=true;
				addMandatoryFields('grnInvQty_'+i);
				addFloatFields('grnInvQty_'+i);
				addMandatoryFields('grnRecdQty_'+i);
				addFloatFields('grnRecdQty_'+i);
				addMandatoryFields('grnDeptId_'+i);
				addMandatoryFields('stockAreaId_'+i);
				addNumberZeroFields('grnRecdQty_'+i);
				addMandatoryFields('poNo_'+i);
		   } 	
	 	}
	
	submitForm('save',true);
}
	

function changeSupplier(supplierId){
	clearAllErrorFields();
	
	addMandatoryFields('supplierId');
	submitForm('view',true);
}


function grnLookup() {
	
	var lookupText;
	if(clearFlag){
		lookupText = '';
	} else {
		lookupText = document.getElementById('grnNo').value;
	}
	var grnType = document.getElementById('grnType').value;
	
	var lookupURL ="lookupMaster.htm?lookupName=GrnLookup&lookupText="+lookupText+"&grnType="+grnType;
	openLookup(lookupURL, 'grnId', 'grnNo'); 
	lookupText = document.getElementById('grnId').value; 
	
	if (lookupText != "") {
		submitForm('edit');
	}
	
}

</script>

<form:hidden path="grnId" />
<form:hidden path="grnType" />
<input type="hidden" name="grnDtlListSize" id="grnDtlListSize" value="${pageContainer.grnDtlListSize}"/>
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%"><spring:message code="Grn.no" /> </td>
		<td class="labelInfo" width="23%"><form:input path="grnNo"
			readonly="true" maxlength="20" cssClass="textField" title="GRN No"  /> <a href="#" onclick="grnLookup();"><img
			src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
			<spring:message code="Grn.lookuptitle"/> height="19" width="19"
			title="GRN Lookup" alt="Lookup" border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt" id="grnNoerrId"> <form:errors path="grnNo" /></span>
		</td>

		<td class="labelBg" width="20%"><spring:message code="Grn.date" var="alertfromToolTip" />${alertfromToolTip}
		</td>
		<td class="labelInfo" width="23%"><form:input path="grnDateStr"
			maxlength="10" cssClass="textFieldDate" title="${alertfromToolTip}" />
		<img id="dateImge0" border="0" width="19" height="19" border="0" align="absmiddle"
			src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
			var cal = new Zapatec.Calendar.setup({
				inputField : "grnDateStr",
				ifFormat : "%d/%m/%Y",
				button : "dateImge0",
				showsTime : false
			});
			</script>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="grnDateStrerrId"><form:errors path="grnDateStr"></form:errors></span>
		</td>
	</tr>

	<tr>
		<td class="labelBg"><spring:message code="Common.supplier" /> <span
			class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo"><form:select path="supplierId" items="${pageContainer.supplierList}" cssClass="selectField"
			onchange="changeSupplier(this.value);" itemLabel="label" itemValue="lableValue" title="Supplier" />
		</td>
		<td class="errTD" colspan="4"><span class="errorMsgTxt" id="supplierIderrId"> <form:errors path="supplierId" /></span></td>
	</tr>

	<tr>
		<td class="labelBg"><spring:message code="Grn.inNo" /></td>
		<td class="labelInfo"><form:input path="invNo" maxlength="20"
			cssClass="textField" title="Invoice No" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="invNoerrId">
		<form:errors path="invNo" /></span></td>

		<td class="labelBg" width="20%"><spring:message code="Grn.inDate"
			var="alertfromToolTip" />${alertfromToolTip}</td>
		<td class="labelInfo" width="23%"><form:input path="invDateStr"
			maxlength="10" cssClass="textFieldDate" title="${alertfromToolTip}" />
		<img id="dateImge1" border="0" width="19" height="19" border="0"
			align="absmiddle"
			src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
			var cal = new Zapatec.Calendar.setup({
				inputField : "invDateStr",
				ifFormat : "%d/%m/%Y",
				button : "dateImge1",
				showsTime : false
			});
			</script></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="invDateStrerrId"><form:errors path="invDateStr"></form:errors></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Grn.dcNo" /></td>
		<td class="labelInfo"><form:input path="dcNo" maxlength="20"
			cssClass="textField" title="DC No" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="dcNoerrId">
		<form:errors path="dcNo" /></span></td>

		<td class="labelBg" width="20%"><spring:message code="Grn.dcDate"
			var="alertfromToolTip" />${alertfromToolTip}</td>
		<td class="labelInfo" width="23%"><form:input path="dcDateStr"
			maxlength="10" cssClass="textFieldDate" title="${alertfromToolTip}" />
		<img id="dateImge2" border="0" width="19" height="19" border="0"
			align="absmiddle"
			src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
			var cal = new Zapatec.Calendar.setup({
				inputField : "dcDateStr",
				ifFormat : "%d/%m/%Y",
				button : "dateImge2",
				showsTime : false
			});
			</script></td>
		<td class="errTD" width="7%"><span class="errorMsgTxt"
			id="dcDateStrerrId"><form:errors path="dcDateStr"></form:errors></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.Transporter" /><span
			class="mandatory"> <spring:message code="Common.mandatory" />
		</span></td>
		<td class="labelInfo"><form:select path="transportId"
			items="${pageContainer.transporterList}" cssClass="selectField"
			itemLabel="label" itemValue="lableValue" title="Transporter" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="transportIderrId">
		<form:errors path="transportId" /></span></td>

		<td class="labelBg"><spring:message code="Common.vehicleNo" /></td>
		<td class="labelInfo"><form:input path="vechicleNo"
			maxlength="20" cssClass="textField" title="Vechicle No" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="vechicleNoerrId">
		<form:errors path="vechicleNo" /></span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.receivedBy" /></td>
		<td class="labelInfo"><form:input path="receivedBy"
			maxlength="20" cssClass="textField" title="Received By" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="receivedByerrId">
		<form:errors path="receivedBy" /></span></td>
		<td class="labelBg"><spring:message code="Common.receivedTime" /></td>
		<td class="labelInfo"><form:input path="receivedTime"
			maxlength="20" cssClass="textField" title="Received Time" /></td>
		<td class="errTD"><span class="errorMsgTxt"
			id="receivedTimeerrId"> <form:errors path="receivedTime" /></span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.inspecBy" /></td>
		<td class="labelInfo"><form:input path="inspectedby"
			maxlength="20" cssClass="textField" title="Inspected By" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="inspectedbyerrId">
		<form:errors path="inspectedby" /></span></td>

		<td class="labelBg"><spring:message code="Common.inspecTime" /></td>
		<td class="labelInfo"><form:input path="inspectedtime"
			maxlength="20" cssClass="textField" title="Inspected Time" /></td>
		<td class="errTD"><span class="errorMsgTxt"
			id="inspectedtimeerrId"> <form:errors path="inspectedtime" /></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.remarks" /></td>
		<td class="labelInfo"><form:input path="remarks" maxlength="20"
			cssClass="textField" title="Remarks" /></td>
		<td class="errTD" colspan="4"><span class="errorMsgTxt"
			id="remarkserrId"> <form:errors path="remarks" /></span></td>
	</tr>
	<tr>
		<td colspan=6><jsp:include flush="true" page="GrnDtl.jsp" /></td>
	</tr>
	<tr>
		<td colspan="6">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<button type="button" class="button" name="button" title="${removToolTip}"
					onclick="deleteRow();" id="button"><spring:message
					code="Button.removeRows" /></button>
		</td>
	</tr>
	<tr>
		<td colspan="6">
		<table width="90%" id="large" border="1" cellpadding="5"
			cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
			class="tabTableGridBorder" align="center">

			<tr>
				<td class="labelBgBoldLeft"><spring:message code="Common.noofItem" /></td>
				<td class="labelInfo"><form:input path="noItems" maxlength="20" readonly="true"
					cssClass="textAmtField" title="No Of Items" /></td>
				<td class="errTD"><span class="errorMsgTxt" id="noItemserrId">
				<form:errors path="noItems" /></span></td>

				<td class="labelBgBoldLeft"><spring:message code="Common.totalQty" /></td>
				<td class="labelInfo"><form:input path="totalQty"
					maxlength="20" readonly="true" cssClass="textAmtField" title="Total Qty" /></td>
				<td class="errTD"><span class="errorMsgTxt" id="totalQtyerrId">
				<form:errors path="totalQty" /></span></td>

			</tr>

		</table>
		</td>
	</tr>
	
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
if(('${command.grnStatus}')=='0'){
	document.getElementById('supplierId').disabled=true;
}
/*getTotalAmtandQty();*/
</script>