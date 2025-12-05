<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%><script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/UserMasterController.js"></script>


<script type="text/javascript">

function saveUser() {
	
	clearAllErrorFields();
	clearAllErrorMessage();
	
	addMandatoryFields('userName');
	addMandatoryFields('shortName');
	addMandatoryFields('userType');
	addMandatoryFields('roleId');
	addMandatoryFields('homeBranch');
	addMandatoryFields('companyId');
	
	if((document.getElementById("userId").value == null) || (document.getElementById("userId").value == '')) {		
		addMandatoryFields('password');
		addMandatoryFields('cnPassword');
		addPwdFields('password','cnPassword');
	}
	
	if((document.getElementById("userId").value == null) || (document.getElementById("userId").value == '')) {
		document.getElementById('password').value=document.getElementById('newPasswordTemp').value;
		document.getElementById('cnPassword').value=document.getElementById('confirmPasswordTemp').value;
		document.getElementById('newPasswordTemp').value='';
		document.getElementById('confirmPasswordTemp').value='';
	}	
	submitForm('save',true);
}
	
function userMasterLookup() {
	var lookupText = document.getElementById('userName').value;
	var lookupURL = "lookupMaster.htm?lookupName=UserMasterLookup&lookupText="+ lookupText+"&status=1";
	openLookup(lookupURL, 'userId', 'userName');
	lookupText = document.getElementById('userId').value;
	if (lookupText != "") {
		submitForm('editUserMethod');
	}
}

function changeBranch(){	
	var companyId = document.getElementById('companyId').value;
	UserMasterController.getBranch(companyId,callbackMethod);
}

function callbackMethod(returnData){
	
	var branch = document.getElementById('homeBranch');
	var checkBoxSize = returnData.length;
	branch.options.length=0;
	for (i = 0; i < checkBoxSize; i++) {
		
		var obj = returnData[i];
			if(obj.lableValue == null) {
				obj.lableValue='';
			}
			branch.options[i] = new Option(obj.label,obj.lableValue);
	}
}
</script>

<form:hidden path="password"/>
<form:hidden path="cnPassword"/>
<form:hidden path="userId" />
<form:hidden path="oldRoleId"/>
<form:hidden path="pwdStatus" />
<form:hidden path="visitOnce"/>

<input type="hidden" name="branchListSize" id="branchListSize" 
       value="${pageContainer.branchListSize}" />
<div id="contentInfo">
<table width="100%" border="2" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg"   width="25%"><spring:message
			code="Common.loginId"/><span class="mandatory"> 
			<spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo" width="25%"><form:input path="userName" cssClass="textField"
			maxlength="20" title="Login Id" /> <a
			href="#" onclick="userMasterLookup();"><img
			src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"			
			height="19" width="19" alt="Lookup" 
			title="User Lookup" border="0" align="absmiddle" /></a></td>
		<td  class="errTD"><span class="errorMsgTxt"
			id="userNameerrId"> <form:errors
			path="userName"></form:errors></span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message
			code="Common.userName"/></td>
		<td class="labelInfo"><form:input path="shortName" cssClass="textField"
			maxlength="20" title="Username" /></td>
		<td class="errTD"><span class="errorMsgTxt"
			id="shortNameerrId"><form:errors
			path="shortName"></form:errors></span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message
			code="User.type" /></td>
		<td class="labelInfo"><form:select path="userType" onchange="userTypeDrop(this.value);"
			items="${pageContainer.userTypeList}" itemLabel="label"
			itemValue="value" cssClass="selectField" title="User Type" /></td>
		<td  class="errTD"><span class="errorMsgTxt"  id="userTypeerrId"><form:errors
			path="userType"></form:errors> </span></td>
	</tr>	
	<tr>
		<td class="labelBg"><spring:message
			code="RoleMaster.title"/><span class="mandatory"> 
			<spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="roleId"
			items="${pageContainer.staffRoleList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="Role" /></td>
		<td class="errTD"><span class="errorMsgTxt"
			id="roleIderrId"><form:errors path="roleId"></form:errors></span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message
			code="Common.company"/><span class="mandatory"> 
			<spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="companyId"
			items="${pageContainer.companyList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="companyId"  onchange="changeBranch();"/></td>
		<td class="errTD"><span class="errorMsgTxt"  id="companyIderrId"><form:errors
			path="companyId"></form:errors> </span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message
			code="Common.homeBranch"/><span class="mandatory"> 
			<spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="homeBranch"
			items="${pageContainer.defaultBranchList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="Home Branch" /></td>
		<td class="errTD"><span class="errorMsgTxt"  id="homeBrancherrId"><form:errors
			path="homeBranch"></form:errors> </span></td>
	</tr>		
	<tr>
		<td class="labelBg"><spring:message	code="Common.status"/></td>
		<td class="labelInfo"><form:radiobuttons path="status"
			items="${pageContainer.userstatus}" itemLabel="label"
			itemValue="value"  title="Status" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="statuserrId"> <form:errors
			path="status"></form:errors></span></td>
	</tr>

	<c:if test="${command.userId eq null}">
	 <tr>
		<td class="labelBg"><spring:message
			code="Common.password"/><span class="mandatory"> 
			<spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:password path="newPasswordTemp" cssClass="textField"
			maxlength="12" title="Password" />
			<c:if test="${command.passwordErr ne null and command.passwordErr ne '[]'}">
				<br /><span class="errorMsgTxt"
				id="passworderrId">${command.passwordErr}</span>
			</c:if>
		</td>
		<td class="errTD"><span class="errorMsgTxt"
			id="passworderrId"></span></td>
	</tr>	
	<tr>
		<td class="labelBg"><spring:message
			code="ChangePwd.confirm"/><span class="mandatory"> 
			<spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:password path="confirmPasswordTemp" cssClass="textField"
			maxlength="12" title="Confirm Password" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="cnPassworderrId"> <form:errors
			path="cnPassword"></form:errors></span></td>
	</tr>
  </c:if> 	
	<tr>
		<td>&nbsp;</td>
		<td class="labelInfo" colspan="6">
			<button type="button" class="button" name="loginButton"
				id="saveBtnId" onclick="saveUser();" title="Save "><spring:message
				code="Button.save" /></button>
			
			<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Reset" id="resetBtnId"><spring:message
				code="Button.reset" /></button>
		</td>
    </tr>
    <c:if test="${pageContainer.passwordMsgListSize > 0}">
	<tr>
		<td colspan="6">
			<b>Password Guidelines:</b><br/>
			<c:set value="0" var="next" />
			<c:forEach items="${pageContainer.passwordMsgList}" var="pwdObj" varStatus="index">
			${index.count}. ${pwdObj} <br/>
			</c:forEach>
		</td>	
	</tr>
	</c:if>
</table>
</div>
