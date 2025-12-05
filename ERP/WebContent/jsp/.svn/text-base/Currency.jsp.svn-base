 <%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%>

<script type="text/javascript">
addMandatoryFields('currencyCode');

function currencyLookup() {
	var lookupText = document.getElementById('currencyCode').value;
	var lookupURL ="lookupMaster.htm?lookupName=CurrencyLookup&lookupText="+lookupText+"&status=null"; 
	openLookup(lookupURL, 'currencyId', 'currencyCode'); 
	lookupText = document.getElementById('currencyId').value;  
	if (lookupText != "") {
		submitForm('editCurrencyMethod');
	}
}
function saveCurrency() {
	
	clearAllErrorMessage();
    clearAllErrorFields();
    
	addMandatoryFields('currencyCode');
	addMandatoryFields('currencyName');
	addMandatoryFields('fractionName');
	addMandatoryFields('decimals');
	addNumberFields('decimals');
	addMandatoryFields('status');
	 submitForm('save',true);

	
}


</script>





<form:hidden path="currencyId" />
	
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
	
	
<tr>
<td class="labelBg" width="20%"><spring:message	code="Currency.Code"/>
	<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
<td class="labelInfo" width="23%"><form:input path="currencyCode" cssClass="textField" 
	title="currencyCode" maxlength="5"/>
	<a href="#" onclick="currencyLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="Currency.lookuptitle"/>
			height="19" width="19" title="Currency Master Lookup" alt="Lookup"	border="0" align="absmiddle" /></a></td>
<td class="errTD" width="7%"><span class="errorMsgTxt" id="currencyCodeerrId">
<form:errors path="currencyCode"></form:errors></span></td>

<td class="labelBg" width="20%"><spring:message code="Currency.Name" />
	<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
<td class="labelInfo" width="23%"><form:input path="currencyName" cssClass="textField" 
	title="currencyName" maxlength="50"/></td>
<td class="errTD" width="7%"><span class="errorMsgTxt" id="currencyNameerrId">
	<form:errors path="currencyName"></form:errors></span></td>
</tr>
</tr>
	<tr>
	<td class="labelBg" width="20%"><spring:message	code="Currency.fraction"/>
	<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
	<td class="labelInfo" width="23%"><form:input path="fractionName" cssClass="textField"
	 title="FractionName" maxlength="50"/></td>
    <td class="errTD" width="7%">
    <span class="errorMsgTxt" id="fractionNameerrId">
    <form:errors path="fractionName"/></span>
   </td>
	
		
	<td class="labelBg" width="20%"><spring:message	code="Currency.decimals"/><span class="mandatory">
	<spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo" width="23%">
	<form:input path="decimals"	maxlength="8" cssClass="textField" title="decimals" />
</td>
<td class="errTD">
    <span class="errorMsgTxt" id="decimalserrId"><form:errors path="decimals"/></span>
</td></tr>
 <tr>
	<td class="labelBg" width="20%"><spring:message	code="Currency.isdefault"/></td>
	 <td class="labelInfo">
	<form:radiobuttons path="isDefault" items="${pageContainer.isDefaultList}" itemLabel="label"
		itemValue="value" title="Currency isDefault" />
	</td>
	<td class="errTD">
    <span class="errorMsgTxt" id="isDefaulterrId"><form:errors path="isDefault"/></span>
</td>
	
		
	<td class="labelBg">
	<spring:message code="Common.status"/>
</td>
<td class="labelInfo">
	<form:radiobuttons path="status" items="${pageContainer.statusList}" itemLabel="label"
	itemValue="value" title="Bank Status" />
</td>
<td class="errTD">
    <span class="errorMsgTxt" id="statuserrId"><form:errors path="status"/></span>
</td>
	
 </tr>
 <tr><td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="saveCurrency();" title="Save">
			<spring:message code="Button.save"/>
		</button>
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Clear" id="resetBtnId">
			<spring:message code="Button.reset"/>
		</button>
		</td>
	</tr>
	
  
	
</table>
</div>


