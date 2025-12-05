<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function saveMethod(){ 
	clearAllErrorFields();
	addMandatoryFields('minLengthStr');
	addNumberFields('minLengthStr');
	addNumberZeroFields('minLengthStr');
	addNumberFields('forcePwdChangeStr');
	addNumberZeroFields('forcePwdChangeStr');
	addNumberFields('userMaxStr');
	addNumberZeroFields('userMaxStr');
	addNumberFields('pwdNonRepStr');
	addNumberZeroFields('pwdNonRepStr');
	addNumberFields('loginAttemphStr');
	addNumberZeroFields('loginAttemphStr');
	
	submitForm('save',true);	
 }
 
</script>

<form:hidden path="userSecSettingsId" />
<form:hidden path="securityType" />

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width=25%><spring:message
			code="UserSecurity.minLengthPwd"/></td>
		<td class="labelInfo" width=20%><form:input path="minLengthStr"
			maxlength="1" cssClass="textFieldTiny" title="Minimum Password Length" /> </td>
		<td class="errTD"><span class="errorMsgTxt"
			id="minLengthStrerrId"><form:errors path="minLengthStr"></form:errors></span></td>
    </tr>
    <tr>
		<td class="labelBg"><spring:message
			code="UserSecurity.specialChar" var ="specialCharToolTip" />${specialCharToolTip}</td>
        <td colspan="2"><form:checkboxes path="specialChar"items="${pageContainer.yesList}" itemLabel="label"
			  itemValue="value" title="${specialCharToolTip}" /></td>		
   </tr>      
    <tr>
		<td class="labelBg"><spring:message
			code="UserSecurity.numericalChar" var ="numericalCharToolTip" />${numericalCharToolTip}</td>
		<td colspan="2"><form:checkboxes path="numericalChar"
			items="${pageContainer.yesList}" itemLabel="label"
			itemValue="value" title="${numericalCharToolTip}" /></td>		
   </tr>
   <tr>
		<td class="labelBg"><spring:message
			code="UserSecurity.alphaChar" var ="alphaCharToolTip" />${alphaCharToolTip}</td>
		<td colspan="2"><form:checkboxes path="alphaChar" items="${pageContainer.yesList}" itemLabel="label"
	         itemValue="value" title="${alphaCharToolTip}" /></td>		
   </tr>
   <tr>
		<td class="labelBg"><spring:message
			code="UserSecurity.upperCase" var ="upperCaseToolTip" />${upperCaseToolTip}</td>
		<td colspan="2"><form:checkboxes path="upperCase" items="${pageContainer.yesList}" itemLabel="label"
            itemValue="value" title="${upperCaseToolTip}" /></td>		
   </tr>    
   <tr>
		<td class="labelBg"><spring:message
			code="UserSecurity.lowerCase" var ="lowerCaseToolTip" />${lowerCaseToolTip}</td>
		<td colspan="2"><form:checkboxes path="lowerCase" items="${pageContainer.yesList}" itemLabel="label"
            itemValue="value" title="${lowerCaseToolTip}"  /></td>		
   </tr>
   <tr>
		<td class="labelBg"><spring:message
			code="UserSecurity.pwdContain" var ="pwdContainToolTip" />${pwdContainToolTip}</td>
		<td colspan="2"><form:checkboxes path="pwdContain" items="${pageContainer.yesList}" itemLabel="label"
            itemValue="value" title="${pwdContainToolTip}" /></td>		
   </tr>
   <tr>
		<td class="labelBg"><spring:message
			code="UserSecurity.forcePwdChange" var ="forcePwdChangeToolTip" />${forcePwdChangeToolTip}</td>
		<td class="labelInfo"><form:input path="forcePwdChangeStr"
			maxlength="4" cssClass="textFieldTiny" title="${forcePwdChangeToolTip}"  /> </td>
		<td class="errTD"><span class="errorMsgTxt"
			id="forcePwdChangeStrerrId"><form:errors path="forcePwdChangeStr"></form:errors></span></td>
   </tr>
   <tr>
		<td class="labelBg"><spring:message
			code="UserSecurity.userMax" var ="userMaxToolTip" />${userMaxToolTip}</td>
		<td class="labelInfo"><form:input path="userMaxStr" maxlength="4"
			 cssClass="textFieldTiny" title="${userMaxToolTip}"  /> </td>
		<td class="errTD"><span class="errorMsgTxt"
			id="userMaxStrerrId"><form:errors path="userMaxStr"></form:errors></span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message
			code="UserSecurity.pwdNonRep" var ="pwdNonRepToolTip" />${pwdNonRepToolTip}</td>
		<td class="labelInfo"><form:input path="pwdNonRepStr" maxlength="4"
			 cssClass="textFieldTiny" title="${pwdNonRepToolTip}"  /> </td>
		<td class="errTD"><span class="errorMsgTxt"
			id="pwdNonRepStrerrId"><form:errors path="pwdNonRepStr"></form:errors></span></td>
   </tr>
   <tr>      
		<td class="labelBg"><spring:message
			code="UserSecurity.loginAttemph" var ="loginAttemphToolTip" />${loginAttemphToolTip}</td>
		<td class="labelInfo"><form:input path="loginAttemphStr" maxlength="4"
			 cssClass="textFieldTiny" title="${loginAttemphToolTip}"  /> </td>
		<td class="errTD"><span class="errorMsgTxt"
			id="loginAttemphStrerrId"><form:errors path="loginAttemphStr"></form:errors></span></td>
  </tr>
  <tr>
		<td>&nbsp;</td>
		<td class="labelInfo" colspan="2" >
		<div style="btnPlace">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="saveMethod('');" title="Save"><spring:message
				code="Button.save" /></button>
			<button type="button" class="button" name="loginButton" onclick="submitForm('');"
				  title="Clear" id="resetBtnId"><spring:message
				code="Button.clear" /></button>
		</div>
		</td>
	</tr>
</table>
</div>
