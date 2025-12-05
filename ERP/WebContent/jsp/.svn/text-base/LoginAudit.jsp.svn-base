<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<script type="text/javascript">



function userMasterLookup() {
	var lookupText = document.getElementById('userName').value; 
	var lookupURL = "lookupMaster.htm?lookupName=UserMasterLookup&lookupText="+lookupText;
	openLookup(lookupURL, 'userId', 'userName');
	lookupText = document.getElementById('userId').value;
}


function changeShowType(value){
	clearAllErrorFields();
	 if(value == 'P') {
		$('#showType').show();
		addMandatoryFields('userName');
	}else {
		$('#showType').hide();
	}
}
function viewLogin() {
	addMandatoryFields('fromDateString');
	addDateFields('fromDateString'); 
	addMandatoryFields('toDateString');
	addDateFields('toDateString'); 
	 
	submitForm('viewLogin',true);
}
</script>


<form:hidden path="userId"/>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
		<td class="labelBg" width="15%">
			<spring:message code="Common.fromDate" var="fromDateToolTip"/>${fromDateToolTip}
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="15%">
			<form:input path="fromDateString" cssClass="textFieldDate" 
					maxlength="10" title="${fromDateToolTip}" />&nbsp;<img
				id="dateImg1" width="19" height="19" border="0" align="absmiddle"
				src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
				title="Calendar" /><script type="text/javascript">
											var cal = new Zapatec.Calendar.setup({
												inputField:"fromDateString",
												ifFormat:"%d/%m/%Y",
												button:"dateImg1",
												showsTime:false
											});
										</script></td>
		<td class="errTD" width="15%"> 
			<span class="errorMsgTxt" id="fromDateStringerrId">
				<form:errors path="fromDateString"></form:errors>
			</span>
		</td>
			
		<td class="labelBg" width="15%">
			<spring:message code="Common.toDate" var="toDateToolTip"/>${toDateToolTip} 
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="15%">
			<form:input path="toDateString"	cssClass="textFieldDate" 
					maxlength="10" title="${toDateToolTip}" />&nbsp;<img
					id="dateImg2" width="19" height="19" border="0" align="absmiddle"
					src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
					title="Calendar" /><script type="text/javascript">
											var cal = new Zapatec.Calendar.setup({
												inputField:"toDateString",
												ifFormat:"%d/%m/%Y",
												button:"dateImg2",
												showsTime:false
											});
										</script>
		</td>
		<td class="errTD" width="15%"> 
			<span class="errorMsgTxt" id="toDateStringerrId">
				<form:errors path="toDateString"></form:errors>
			</span>
		</td>
	</tr>	
	<tr>
		<td class="labelBg" width="10%">
			<spring:message code="Common.showType" var="showTypeToolTip"/>${showTypeToolTip} 
		</td>
		<td class="labelInfo" width="10%">
			
			<form:select path="loginType" items="${pageContainer.itemTypeList}" 
				itemLabel="label" itemValue="value" 
				cssClass="selectField" title="${showTypeToolTip}" onchange="changeShowType(this.value)"/>
		</td>
		<td class="errTD" width="10%" colspan="4">
			<span class="errorMsgTxt" id="loginTypeerrId">
				<form:errors path="loginType"></form:errors>
			</span>
		</td>
	</tr>
	<tr id="showType">
    	<td class="labelBg">
    		<spring:message	code="Common.loginId" var="empCodeToolTip" />${empCodeToolTip} 
    		<span class="mandatory"><spring:message code="Common.mandatory" /></span>
    	</td>
		<td class="labelInfo" >
		 	<form:input path="userName" maxlength="25%" cssClass="textField" 
		 		title="${empCodeToolTip}" /> <a
				href="#" onclick="userMasterLookup();"><img
				src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
				<spring:message code="Employee.lookuptitle" var="lookuptitleToolTip"></spring:message>
				height="19" width="19" title="${lookuptitleToolTip}" alt="Lookup"
				border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="userNameerrId">
				<form:errors path="userName"></form:errors>
			</span>
		</td>
</tr>


	<tr>
	   <td class="labelInfo" colspan=6 align="center">
		<div style="btnPlace">
				<button type="button" class="button" name="loginButton"
					id="saveBtnId" onclick="viewLogin();" title="Submit">
				<spring:message code="Button.viewReport" /></button>

				<button type="button" class="button" name="loginButton"
					id="saveBtnId" onclick="callReport('E');" title="Submit">
				<spring:message code="Button.exportXl" /></button>
				<button type="button" class="button" name="loginButton"
					id="saveBtnId" onclick="callReport('P');" title="Submit">
				<spring:message code="Button.exportPdf" /></button>
		</div>
		</td>
    </tr>
    <c:if test="${pageContainer.showTable}">
	<tr>
		<td colspan="6">
           	<jsp:include flush="true" page="LoginAuditDtl.jsp" />
           </td>
   	</tr>
   	
	
</c:if>
<c:if test="${pageContainer.showNoDataTable}">
	<tr>
		<td colspan="6" align="center" class="mandatory"><spring:message code="Common.norecord" /></td>
	</tr>
</c:if>
</table>
</div>		
<script type="text/javascript">
changeShowType('${pageContainer.showLoginType}');
</script>
