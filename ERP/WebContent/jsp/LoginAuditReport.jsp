<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function LoginAduitRepLookup() {
		
	var lookupText = document.getElementById('userName').value;
	var branchId = document.getElementById('branchId').value;
	var lookupURL = "lookupMaster.htm?lookupName=UserMasterLookup&lookupText="+lookupText+"&status=null&branchId="+branchId;
	openLookup(lookupURL, 'userId', 'userName');
	lookupText = document.getElementById('userId').value; 
}

addMandatoryFields('fromDateString');
addMandatoryFields('toDateString');
addDateFields('fromDateString');
addDateFields('toDateString');
addLookkpFields('userId','userName'); 

function generateReport(oprType) {
	document.getElementById('oprType').value=oprType;
	submitForm('generateReport',true);
}

</script>

<form:hidden path="userId"/>
<form:hidden path="oprType"/>

<input type="hidden" name="LoginAuditReportListSize" id="LoginAuditReportListSize"
	value="${pageContainer.LoginAuditReportListSize}" />

<div id="contentInfo">
 <table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%"><spring:message
			code="Common.fromDate" var="alertfromToolTip" />${alertfromToolTip}
		<span class="mandatory"> *</span>
		</td>
		<td class="labelInfo" width="23%"><form:input
			path="fromDateString" maxlength="10" cssClass="textFieldDate"
			title="${alertfromToolTip}" /> <img id="dateImge" border="0"
			src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
			var cal = new Zapatec.Calendar.setup({
				inputField : "fromDateString",
				ifFormat : "%d/%m/%Y",
				button : "dateImge",
				showsTime : true
			});
			</script>
		</td>
		<td class="errTD"><span class="errorMsgTxt"
			id="fromDateStringerrId"><form:errors path="fromDateString"></form:errors></span>
		</td>
	</tr>

	<tr>
		<td class="labelBg" ><spring:message
			code="Common.toDate" var="alerttoToolTip" />${alerttoToolTip} <span
			class="mandatory"> *</span>
		</td>
		<td class="labelInfo" ><form:input path="toDateString"
			maxlength="10" cssClass="textFieldDate" title="${alerttoToolTip}" />
		<img id="dateImge1" border="0"
			src="<%= contextPath %><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
			var cal = new Zapatec.Calendar.setup({
				inputField : "toDateString",
				ifFormat : "%d/%m/%Y",
				button : "dateImge1",
				showsTime : true
				});
		</script></td>
		<td class="errTD" ><span class="errorMsgTxt"
			id="toDateStringerrId"><form:errors path="toDateString"></form:errors></span></td>
	</tr>
	<tr>
		<td class="labelBg" width="20%">
			<spring:message code="Common.branchname" />
		</td>
		<td class="labelInfo" width="23%">
			<form:select path="branchId" items="${pageContainer.branchList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="Branch"/>
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="branchIderrId"><form:errors path="branchId" /></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg" ><spring:message code="Common.loginId" var="userNameToolTip" />${userNameToolTip}
		</td>
		<td class="labelInfo" ><form:input path="userName" maxlength="25"
			cssClass="textFieldMedium" title="${userNameToolTip}" onchange ="clearLookupId('userId');"/>
			<a href="#" onclick="LoginAduitRepLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="LoginAduitRep.title"/>
			height="19" width="19" title="Login Aduit Rep Lookup" alt="Lookup"	border="0" align="absmiddle" /></a> 
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="userNameerrId">
		<form:errors path="userName" /></span>
		</td>
	</tr>
	<tr>
	<tr><td>&nbsp;</td>
	<td colspan="2" >
		<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="generateReport('PDF');" title="Print"><spring:message
				code="Button.exportPdf" />
		</button>
		<button type="button" class="button" name="loginButton"
			onclick="submitForm('');" title="Clear" id="resetBtnId">
		<spring:message code="Button.clear" />
		</button>
	</td>
	</tr>
 </table>	
 </div>	
 
<script type="text/javascript">

if('${pageContainer.reportSuccessMsg}' == 'Records') {
	showReportPopup();
}

</script>