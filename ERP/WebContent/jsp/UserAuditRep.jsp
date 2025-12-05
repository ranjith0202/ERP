<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function UserAduitRepLookup() {
	var lookupText = document.getElementById('userName').value;
	var lookupURL = "lookupMaster.htm?lookupName=UserMasterLookup&lookupText="+ lookupText+"&status=1";
	openLookup(lookupURL, 'userId', 'userName');
	lookupText = document.getElementById('userId').value;
	
}
addMandatoryFields('fromDateString');
addMandatoryFields('toDateString');
addDateFields('fromDateString');
addDateFields('toDateString');
addCheckBoxFields('userValue',5);
addLookkpFields('userId','userName');

function generateReport(operType) {
	
	document.getElementById('operType').value=operType;
	submitForm('generateReport',true);
}


</script>
<form:hidden path="userValue"/>
<form:hidden path="operType"/>
<form:hidden path="userId"/>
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
		<td class="labelBg"><spring:message
			code="Common.toDate" var="alerttoToolTip" />${alerttoToolTip} <span
			class="mandatory"> *</span>
		</td>
		<td class="labelInfo"><form:input path="toDateString"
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
		<td class="errTD"><span class="errorMsgTxt"
			id="toDateStringerrId"><form:errors path="toDateString"></form:errors></span></td>
	</tr>
	<tr>
		<td class="labelBg" ><spring:message code="Common.loginId"  />
		</td>
		<td class="labelInfo" ><form:input path="userName" maxlength="25"
			cssClass="textFieldMedium" title="${userNameToolTip}" onchange ="clearLookupId('userId');"/>
			<a href="#" onclick="UserAduitRepLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="UserAduitRep.title"/>
			height="19" width="19" title="User Aduit Rep Lookup" alt="Lookup"	border="0" align="absmiddle" /></a> 
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="userNameerrId">
		<form:errors path="userName" /></span>
		</td>
	</tr>
	<tr height="80px;">
		<td class="labelBg" >
			<spring:message code="Home.act"/>
			<span class="mandatory"> *</span>
		</td>
		<td class="labelInfo">
			<input type="checkbox" name="userValue" id="userValue1" value="1"/>User Creation<br /> 
			<input type="checkbox" name="userValue" id="userValue2" value="2"/>User Update<br /> 
			<input type="checkbox" name="userValue" id="userValue3" value="3"/>User Active/Inactive<br /> 
			<input type="checkbox" name="userValue" id="userValue4" value="4"/>Reset Password<br /> 
			<input type="checkbox" name="userValue" id="userValue5" value="5"/>Change Password<br /> 
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="userValueerrId">
				<form:errors path="userValue" />
			</span>
		</td>
	</tr>

	<tr>
		<td class="labelInfo">&nbsp;</td>
		<td class="labelInfo" colspan="2">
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

var userValue =document.getElementById("userValue").value;
var splitedTag = userValue.split(',');
for(var i=1;i<=splitedTag.length+1;i++){
	 if(splitedTag[i] != null){	 
	   if(document.getElementById("userValue1").value == splitedTag[i]){
		   document.getElementById("userValue1").checked=true;
	   }
	   if(document.getElementById("userValue2").value == splitedTag[i]){
		   document.getElementById("userValue2").checked=true;
	   }
	   if(document.getElementById("userValue3").value == splitedTag[i]){
		   document.getElementById("userValue3").checked=true;
	   }
	   if(document.getElementById("userValue4").value == splitedTag[i]){
		   document.getElementById("userValue4").checked=true;
	   }
	   if(document.getElementById("userValue5").value == splitedTag[i]){
		   document.getElementById("userValue5").checked=true;
	   } 
	 }   	  
}
document.getElementById("userValue").value ="";

if('${pageContainer.reportSuccessMsg}' == 'Records') {
	showReportPopup();
}

</script>