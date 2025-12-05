<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function saveCountry() {
	addMandatoryFields('countryCode');
	addMandatoryFields('countryName');
	addMandatoryFields('currencyId');
	addMandatoryFields('defaultCountry');
	submitForm('save',true);
 }
 
function countryLookup() {
	
	var lookupText = document.getElementById('countryCode').value;
	var lookupURL = "lookupMaster.htm?lookupName=CountryLookup&lookupText="+lookupText+"&status=null"; 
	openLookup(lookupURL, 'countryId', 'countryCode'); 
	lookupText = document.getElementById('countryId').value;  
	if (lookupText != "") {
		submitForm('editCountryMethod');		
	}
}	


</script>

<form:hidden path="countryId" /> 
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%"><spring:message code="Country.code"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo" width="23%">
			<form:input path="countryCode"	maxlength="5" cssClass="textField" title="Country Code" /> 
			<a href="#" onclick="countryLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="Country.lookuptitle"/>
			height="19" width="19" title="Country Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD">	
			<span class="errorMsgTxt" id="countryCodeerrId"><form:errors path="countryCode" /></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg" ><spring:message code="Country.name"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /> </span></td>
		<td class="labelInfo"><form:input path="countryName" maxlength="50"
			cssClass="textField" title="Country Name" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="countryNameerrId">
			<form:errors	path="countryName" /></span>
		</td>
	</tr>
	
	
	<tr>
		<td class="labelBg">
			<spring:message code="Common.currency" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo">
			<form:select path="currencyId"	items="${pageContainer.currencyList}" itemLabel="label"	itemValue="lableValue"
			 cssClass="selectField" title="Currency" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="currencyIderrId"><form:errors path="currencyId" /></span>
		</td>
	</tr>
	
	<tr>
		<td class="labelBg">
			<spring:message code="Common.defaultcountry" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo">
			<form:radiobuttons path="defaultCountry"	items="${pageContainer.isDefaultList}" itemLabel="label"	itemValue="value"
			 title="Default Country" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="defaultCountryerrId"><form:errors path="defaultCountry" /></span>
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
			id="saveBtnId" onclick="saveCountry();" title="Save">
			<spring:message code="Button.save" /></button>
		    <button type="button" class="button" name="loginButton"
			onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message	code="Button.reset" /></button>
			</div>
		  	</td>
		</tr>
</table>
</div>