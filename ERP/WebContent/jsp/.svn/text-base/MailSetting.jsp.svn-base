<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">
clearAllErrorFields();
addMandatoryFields('eMailSupport');
addMandatoryFields('server');
addMandatoryFields('port');
addMandatoryFields('startTls');
addMandatoryFields('senderId');
addMandatoryFields('emailToId');
addMandatoryFields('emailCcId');
addMandatoryFields('emailPcId');
addMandatoryFields('password');

</script>

<form:hidden path="mailSettingId" />

<div id="contentInfo">
<table width="100%" border="0" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder"> 
			

   <tr>
   
   <td class="labelBg"><spring:message
			code="MailSetting.eMailSupport" /></td>
		<td class="labelInfo"><form:radiobuttons path="eMailSupport"
			items="${pageContainer.otApplicable}" itemLabel="label"
			itemValue="value" title=" eMailSupport" /></td>
		<td class="errTD"><span class="errorMsgTxt"  id="eMailSupporterrId"> <form:errors
			path="eMailSupport"></form:errors></span></td>
		</tr>
   
   
   
   <tr>
		<td class="labelBg"><spring:message
			code="MailSetting.server" var="serverToolTip" />${serverToolTip}		
		    
        </td>
		<td class="labelInfo"><form:input path="server"
			maxlength="50" cssClass="textField" title="${serverToolTip}" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt"
				  id="servererrId"><form:errors path="server"/> 
			</span>
		</td>
   </tr>
   <tr>
		<td class="labelBg"><spring:message
			code="MailSetting.port" var="portToolTip" />${portToolTip}	
		</td>
		<td class="labelInfo"><form:input path="port"
			maxlength="50" cssClass="textField" title="${portToolTip}" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="porterrId">
				<form:errors path="port"/>
			</span>
		</td>
   </tr>

   
     <tr>
   
   <td class="labelBg"><spring:message
			code="MailSetting.startTls" /></td>
		<td class="labelInfo"><form:radiobuttons path="startTls"
			items="${pageContainer.otApplicable}" itemLabel="label"
			itemValue="value" title=" startTls" /></td>
		<td class="errTD"><span class="errorMsgTxt"  id="startTlserrId"> <form:errors
			path="startTls"></form:errors></span></td>
		</tr>
	
   
   
   
   
	<tr>
		<td class="labelBg"><spring:message
			code="MailSetting.senderId" var="senderIdToolTip" />${senderIdToolTip}
			<span class="mandatory">
				 <spring:message code="Common.mandatory" />
			</span>	
		</td>
		<td class="labelInfo">  <form:input path="senderId"  
					maxlength="100" cssClass="" title="${senderIdToolTip}"/></td>
		<td class="errTD">
			<span class="errorMsgTxt" id="senderIderrId">
				<form:errors path="senderId"/>
			</span>
		</td>
   </tr>
   
   	<tr>
		<td class="labelBg"><spring:message
			code="MailSetting.emailToId" var="emailToIdToolTip" />${emailToIdToolTip}	
			<span class="mandatory">
				 <spring:message code="Common.mandatory" />
			</span>
		</td>
		<td class="labelInfo">  <form:input path="emailToId"  
						maxlength="100" cssClass="" title="${emailToIdToolTip}"/></td>
		<td class="errTD">
			<span class="errorMsgTxt" id="emailToIderrId">
				<form:errors path="emailToId"/>
			</span>
		</td>
   </tr>
   
   
   	<tr>
		<td class="labelBg"><spring:message
			code="MailSetting.emailCcId" var="emailCcIdToolTip" />${emailCcIdToolTip}	
			<span class="mandatory">
				 <spring:message code="Common.mandatory" />
			</span>
		</td>
		<td class="labelInfo">  <form:input path="emailCcId"  
					maxlength="100" cssClass="" title="${emailCcIdToolTip}"/></td>
		<td class="errTD">
			<span class="errorMsgTxt" id="emailCcIderrId">
				<form:errors path="emailCcId"/>
			</span>
		</td>
   </tr>
   
   	<tr>
		<td class="labelBg"><spring:message
			code="MailSetting.emailPcId" var="emailPcIdToolTip" />${emailPcIdToolTip}
					<span class="mandatory">
				 <spring:message code="Common.mandatory" />
			</span>	
		</td>
		<td class="labelInfo">  <form:input path="emailPcId"  
					maxlength="100"	cssClass="" title="${emailPcIdToolTip}"/></td>
		<td class="errTD">
			<span class="errorMsgTxt" id="emailPcIderrId">
				<form:errors path="emailPcId"/>
			</span>
		</td>
   </tr>
   
   	<tr>
		<td class="labelBg"><spring:message
			code="MailSetting.password" var="passwordToolTip" />${passwordToolTip}	
					<span class="mandatory">
				 <spring:message code="Common.mandatory" />
			</span>	
		</td>
		<td class="labelInfo">  <form:input path="password"  
						maxlength="100"  cssClass="" title="${passwordToolTip}"/></td>
		<td class="errTD">
			<span class="errorMsgTxt" id="passworderrId">
				<form:errors path="password"/>
			</span>
		</td>
   </tr>
   
<tr>
		<td>&nbsp;</td>
		  <td class="labelInfo" colspan=2>
		    <div style="btnPlace">
            <spring:message	code="Button.save" var="saveToolTip" />
			<spring:message	code="Button.clear" var="resetToolTip" />
		     <button type="button" class="button" name="loginButton" id="saveBtnId"
			  onclick="submitForm('save',true);" title="${saveToolTip}">${saveToolTip}</button>
		      <button type="button" class="button" name="loginButton"
			   onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">${resetToolTip}</button>
		   </div>
		</td>
	</tr>	
 </table>
</div>


