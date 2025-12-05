<%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%>

<script type="text/javascript">

clearAllErrorFields();
addMandatoryFields('userName');
addLookkpFields('userId','userName');

function userUpdateLookup() {
	var lookupText = document.getElementById('userName').value;
	var lookupURL = "lookupMaster.htm?lookupName=UserMasterLookup&lookupText="+lookupText+"&status=null";
	openLookup(lookupURL, 'userId', 'userName');
	lookupText = document.getElementById('userId').value;
	if (lookupText != "") {
		submitForm('editUserMethod');
	
	}
}

</script>

<form:hidden path="userId" />
<form:hidden path="userType" />
<form:hidden path="reasonForLock" />

<div id="contentInfo">
  <table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%"><spring:message	code="Common.loginId"/>	
		    <span class="mandatory"><spring:message code="Common.mandatory" />
		    </span></td>
		<td class="labelInfo" width="23%">
			<form:input path="userName"	maxlength="50" cssClass="textField" title="Login Id" />
            <a href="#" onclick="userUpdateLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="User.lookup"/>
			height="19" width="19" title="User Lookup" alt="Lookup"	border="0" align="absmiddle" /></a></td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="userNameerrId"><form:errors path="userName"/></span></td>
    </tr>
    <tr>
    	<td class="labelBg">
			<spring:message code="Common.currentStatus" var="statusToolTip" />${statusToolTip}</td>
		<td align="left" colspan="2">
				<c:if test="${command.currentStatus eq 0}"><spring:message code="Common.inact"/></c:if>
				<c:if test="${command.currentStatus eq 1}"><spring:message code="Common.act"/></c:if>
		</td>
	</tr>
	<tr>
		<td class="labelBg">
			<spring:message code="Common.status"/></td>
		<td class="labelInfo">
			<form:radiobuttons path="status" items="${pageContainer.userStatus}" itemLabel="label"
			itemValue="value" title="Status" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="statuserrId"><form:errors path="status"/></span>
		</td>
    </tr>
	<tr>
		<td class="labelBg" width="20%">
			<spring:message	code="Common.remarks" var="remarksToolTip" />${remarksToolTip}	
        </td>
		<td class="labelInfo" width="23%">
			<form:textarea path="remarks" title="Remarks" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="remarkserrId"><form:errors path="remarks"/></span>
		</td>
    </tr>
	<tr><td>&nbsp;</td>
	  
		<td class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="submitForm('save',false);" title="Save">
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
