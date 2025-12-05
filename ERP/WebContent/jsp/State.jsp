<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">
function stateLookup() {
	
		var lookupText = document.getElementById('stateName').value;
		var countryId = document.getElementById('countryId').value;
		
		 if(countryId == '') {
				document.getElementById('countryIderrId').innerHTML = 'Required';
				return false;
			 }
		
		var lookupURL = "lookupMaster.htm?lookupName=StateLookup&lookupText="+lookupText+ "&countryId="
			+countryId;
		openLookup(lookupURL, 'stateId', 'stateName'); 
		lookupText = document.getElementById('stateId').value;  
		if (lookupText != "") {
			submitForm('editStateMethod');		
	 }
  }	

	function saveState(){
		clearAllErrorFields();
		
		addMandatoryFields('stateName');
		addMandatoryFields('countryId');
		submitForm('save',true);
	}
	
	
	function clearState(){
		clearAllErrorFields();
		document.getElementById('stateName').value='';

	}
</script>

<form:hidden path="stateId" />
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
		<td class="labelBg" width="16%">
			<spring:message code="Country.name" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%">
			<form:select path="countryId"	items="${pageContainer.countryList}" itemLabel="label"	
			itemValue="lableValue" cssClass="selectField" onchange="clearState();" title="Country Name" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="countryIderrId"><form:errors path="countryId" /></span>
		</td>
	</tr>
	
	<tr>
		<td class="labelBg">
			<spring:message	code="State.name" /><span class="mandatory">
			<spring:message	code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo">
			<form:input path="stateName" maxlength="20" cssClass="textField" title="StateName"/>
			<a href="#" onclick="stateLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="State.lookuptitle"/>
			height="19" width="19" title="State Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="stateNameerrId"><form:errors path="stateName" /></span>
		</td>
	</tr>
	
	  <tr>
		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td class="labelInfo">
			<form:radiobuttons path="status" items="${pageContainer.statusList}" itemLabel="label"
			itemValue="value" title="State Status" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="statuserrId"> 
		    	<form:errors path="status"/>
		    </span>
		</td>
    </tr>
	
	
	<tr><td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="saveState()" title="Save">
			<spring:message code="Button.save"/>
		</button>
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message code="Button.reset"/>
		</button>
		</td>
	</tr>

</table>
</div>


