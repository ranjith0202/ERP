<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">
addTestAreaFields('content',300);
addMandatory('to');
addMandatory('subject');

</script>

<form:hidden path="mailComposeId" />

<div id="contentInfo">
<table width="100%" border="0" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder"> 
			
	<tr>
		<td class="labelBg" width="20%">
			<spring:message	code="MailCompose.to"  var="toToolTip" />${toToolTip}
			 <span class="mandatory">
				 <spring:message code="Common.mandatory" />
			</span>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="toMail" maxlength="50"
				cssClass="textField" title="${toToolTip}"/>
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt"
			  id="toMailerrId"><form:errors path="toMail"/>
			</span>			
		</td>
   </tr>
   <tr>
		<td class="labelBg"><spring:message
			code="MailCompose.cc" var="ccToolTip" />${ccToolTip}		
		    
        </td>
		<td class="labelInfo"><form:input path="ccMail"
			maxlength="50" cssClass="textField" title="${ccToolTip}" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt"
				  id="ccMailerrId"><form:errors path="ccMail"/> 
			</span>
		</td>
   </tr>
   <tr>
		<td class="labelBg"><spring:message
			code="MailCompose.bcc" var="bccToolTip" />${bccToolTip}	
		</td>
		<td class="labelInfo"><form:input path="bccMail"
			maxlength="50" cssClass="textField" title="${bccToolTip}" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="bccMailerrId">
				<form:errors path="bccMail"/>
			</span>
		</td>
   </tr>
	<tr>
		<td class="labelBg"><spring:message
			code="MailCompose.subject" var="subjectToolTip" />${subjectToolTip}	
			<span class="mandatory">
				 <spring:message code="Common.mandatory" />
			</span>
		</td>
		<td class="labelInfo"><form:input path="subject"
			maxlength="100" cssClass="textField" title="${subjectToolTip}" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="subjecterrId">
				<form:errors path="subject"/>
			</span>
		</td>
   </tr>
	<tr>
		<td class="labelBg"><spring:message
			code="MailCompose.content" var="contentToolTip" />${contentToolTip}	
		</td>
		<td class="labelInfo">  <form:textarea path="content"  cols="50"
						  cssClass="" title="${contentToolTip}"/></td>
		<td class="errTD">
			<span class="errorMsgTxt" id="contenterrId">
				<form:errors path="content"/>
			</span>
		</td>
   </tr>
   <tr>
		<td>&nbsp;</td>
	     <td class="labelInfo" colspan="2">
		     <div style="btnPlace">
			      <spring:message code="Button.sendMail" var="saveToolTip" />
			      
				<button type="button" class="button" name="loginButton"
				    id="saveBtnId" onclick="submitForm('save',true);" title="${saveToolTip}">
				    <spring:message code="Button.sendMail" />
				</button>	
				 		 
			</div>
	   </td>
   </tr>	
 </table>
</div>


