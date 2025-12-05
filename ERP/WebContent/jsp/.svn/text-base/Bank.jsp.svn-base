 <%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%>

<script type="text/javascript">

addMandatoryFields('bankName');

function bankLookup() {
	var lookupText = document.getElementById('bankName').value;
	var lookupURL ="lookupMaster.htm?lookupName=BankLookup&lookupText="+lookupText+"&status=null"; 
	openLookup(lookupURL, 'bankId', 'bankName'); 
	lookupText = document.getElementById('bankId').value;  
	if (lookupText != "") {
		submitForm('editBankMethod');
	}
}
</script>

<form:hidden path="bankId" />

<div id="contentInfo">
  <table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%">
			<spring:message	code="Fdm.chequeBank"/>	
		    <span class="mandatory">
		    	<spring:message code="Common.mandatory" />
		    </span>
        </td>
		<td class="labelInfo" width="23%">
			<form:input path="bankName"	maxlength="50" cssClass="textField" title="Bank Name" />
            <a href="#" onclick="bankLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="BankMaster.lookuptitle"/>
			height="19" width="19" title="Bank Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="bankNameerrId"><form:errors path="bankName"/></span>
		</td>
    </tr>
	<tr>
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
				onclick="submitForm('save',true);" title="Save">
			<spring:message code="Button.save"/>
		</button>
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Clear" id="resetBtnId">
			<spring:message code="Button.clear"/>
		</button>
		</td>
	</tr>
  </table>
</div>
