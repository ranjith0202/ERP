<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">
clearAllErrorFields();
addMandatoryFields('oldPassword');
addMandatoryFields('newPassword');
addMandatoryFields('confirmPassword');

function callSave() {
	document.getElementById('oldPassword').value=document.getElementById('oldPasswordTemp').value;
	document.getElementById('newPassword').value=document.getElementById('newPasswordTemp').value;
	document.getElementById('confirmPassword').value=document.getElementById('confirmPasswordTemp').value;
	document.getElementById('oldPasswordTemp').value=''; 
	document.getElementById('newPasswordTemp').value='';
	document.getElementById('confirmPasswordTemp').value='';   	
	submitForm('save',true);
}

</script>

<div id="contentInfo"> 

<form:hidden path="oldPassword"/>
<form:hidden path="newPassword"/>
<form:hidden path="confirmPassword"/>

<table width="100%" border="1" cellpadding="5" cellspacing="0"
		bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>			
		<td  class="labelBg" width="20%"><spring:message code="Common.loginId" 
		     var="oldpasswordToolTip"/>${oldpasswordToolTip}</td>    
		<td class="labelInfo" width="23%">${pageContainer.userName}</td>		
	</tr>
	<tr>			
		<td  class="labelBg" width="20%"><spring:message code="ChangePwd.oldpwd" 
		     var="oldpasswordToolTip"/>${oldpasswordToolTip} 
		    <span class="mandatory">
		    	<spring:message code="Common.mandatory" />
			</span> </td>
		<td class="labelInfo" width="23%"><form:password  path="oldPasswordTemp" maxlength="12"
			 cssClass="textField" title="${oldpasswordToolTip}" /> </td>
		<td class="errTD"><span class="errorMsgTxt"
			id="oldPassworderrId"><form:errors
			path="oldPassword"></form:errors></span></td>
	</tr>
	<tr>             
		<td class="labelBg"><spring:message code="ChangePwd.newpassword" 
		     var="newpasswordToolTip" />${newpasswordToolTip} 
			<span class="mandatory">
				<spring:message code="Common.mandatory" />
			</span> </td>
		<td class="labelInfo"><form:password  path="newPasswordTemp" maxlength="12"
			cssClass="textField" title="${newpasswordToolTip}" /></td>
		<td class="errTD"><span class="errorMsgTxt"
			id="newPassworderrId"><form:errors
			path="newPassword"></form:errors>${command.newPasswordErr}</span></td>
	</tr>	
	<tr>
		<td class="labelBg"><spring:message code="ChangePwd.confirm"
		     var="confirmToolTip" />${confirmToolTip}
			<span class="mandatory">
				<spring:message code="Common.mandatory" />
			</span> </td>
		<td class="labelInfo"><form:password  path="confirmPasswordTemp" maxlength="12"
			cssClass="textField" title="${confirmToolTip}" /></td>
		<td class="errTD"><span class="errorMsgTxt"
			id="confirmPassworderrId"><form:errors
			path="confirmPassword"></form:errors></span></td>
	</tr>
	<tr>
		<td>&nbsp;</td>
	    <td class="labelInfo" colspan="2">
		    <div style="btnPlace">
            	<spring:message	code="Button.save" var="saveToolTip" />
				<spring:message	code="Button.clear" var="resetToolTip" />
				
		     	<button type="button" class="button" name="loginButton" id="saveBtnId"
			 		 onclick="callSave();" title="${saveToolTip}">${saveToolTip}
			 	</button>
		      	<button type="button" class="button" name="loginButton"
			   		onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">${resetToolTip}
			   	</button>
		   </div>
		</td>
	</tr>
	<c:if test="${pageContainer.passwordMsgListSize > 0}">
	<tr>
		<td colspan="3">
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


