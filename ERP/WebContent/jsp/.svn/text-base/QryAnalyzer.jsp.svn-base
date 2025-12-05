 <%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%>
<script type="text/javascript">
addMandatoryFields('query');
addTxtAreaFields('query','5000');
</script>
<div id="contentInfo">
  <table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%" valign="top">
			<spring:message	code="Common.qry"/>	
		    <span class="mandatory">
		    	<spring:message code="Common.mandatory" />
		    </span>
        </td>
		<td class="labelInfo" width="23%">
			<form:textarea path="query"	rows="4" cols="4" cssClass="textareaFieldLarge" title="Query" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="queryerrId"><form:errors path="query"/></span>
		</td>
    </tr>
	
	<tr><td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="submitForm('executeQuery',true);" title="Save">
			<spring:message code="Button.execute"/>
		</button>
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Clear" id="resetBtnId">
			<spring:message code="Button.clear"/>
		</button>
		</td>
	</tr>
  </table>
</div>
