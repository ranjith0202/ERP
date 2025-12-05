<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>

<script type="text/javascript">

addMandatoryFields('deductionName');
 
function deductionLookup() {
	document.getElementById('percentage').value='';
	var lookupText = document.getElementById('deductionName').value;
	var lookupURL = "lookupMaster.htm?lookupName=DeductionMasterLookup&lookupText="+lookupText+"&status=null"; 
	openLookup(lookupURL, 'deductionId', 'deductionName'); 
	lookupText = document.getElementById('deductionId').value;  
	if (lookupText != "") {
		submitForm('editDeductionMethod');		
	}
}	

function typeMethod(value){
		if(value == 2){
		$('#per1').show();
		}else{
			$('#per1').hide();
	}
}

function changeType(value){
	if(value == 2){
		addMandatoryFields('deductionName');
		addMandatoryFields('percentage');
		addFloatFields('percentage');
	}else{
		clearAllErrorFields();
		clearAllErrorMessage();
		document.getElementById('percentage').value='';
		
}
}

</script>

<form:hidden path="deductionId" /> 
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
		<td class="labelBg" width="23%"><spring:message code="charges.name"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /> </span></td>
		<td class="labelInfo" width="23%"><form:input path="deductionName" maxlength="50"
			cssClass="textField" title="Deduction Name" /> <a href="#" onclick="deductionLookup();"><img src="<%=contextPath%>
				<spring:message code="imagepath" />i-ico.gif"<spring:message code="Deduction.lookuptitle"/>
			height="19" width="19" title="Deduction Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="deductionNameerrId">
			<form:errors	path="deductionName" /></span>
		</td>
	</tr>
	
	 <tr>
		<td class="labelBg" ><spring:message code="Common.type"/></td>
		<td class="labelInfo">
			<form:radiobuttons path="type" items="${pageContainer.typeList}" itemLabel="label"
			itemValue="value" onclick="typeMethod(this.value);changeType(this.value);" title="Type" />
		</td>
		<td class="errTD" id="per1">
		<form:input path="percentage" maxlength="5"
			cssClass="textFieldQty" title="Percentage Value" />
			<span class="errorMsgTxt" id="percentageerrId">
			<form:errors path="percentage" /></span>
		</td>
</tr>

    <tr>
		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td class="labelInfo">
			<form:radiobuttons path="status" items="${pageContainer.statusList}" itemLabel="label"
			itemValue="value" title="Country Status" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="statuserrId"> 
		    	<form:errors path="status"/>
		    </span>
		</td>
    </tr>
	
	
	<tr><td>&nbsp;</td>
		<td colspan="2"  class="labelInfo" >
			<div style="btnPlace">
			<button type="button" class="button" name="loginButton"
			id="saveBtnId" onclick="submitForm('save',true);" title="${saveToolTip}">
			<spring:message code="Button.save" /></button>
		    <button type="button" class="button" name="loginButton"
			onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message	code="Button.reset" /></button>
			</div>
		  	</td>
		</tr>
</table>
</div>
<script type="text/javascript">
typeMethod('${command.type}');
changeType('${command.type}');
</script>