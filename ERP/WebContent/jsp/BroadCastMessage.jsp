<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">
clearAllErrorFields();	
	
function saveMsg(value){
	document.getElementById('broadCastStatus').value=value;
	addMandatoryFields('message');
	
	submitForm('save',true);
}
</script>

<form:hidden path="broadCasdId" />
<form:hidden path="broadCastStatus" />

<div id="contentInfo">
<table width="100%" border="0" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
    <tr>
		<td class="labelBg" width="20%"><spring:message
			code="BroadCast.status"  var="statusToolTip"/>${statusToolTip}</span>
		</td>
		<td>
			<c:choose>
			  <c:when test="${command.broadCastStatus eq 'B'}"><spring:message code="BroadCast.brCasting" />
			</c:when>
			<c:otherwise>
			  <spring:message code="BroadCast.ideal" />
			</c:otherwise>
			</c:choose>
		</td>
	         
	</tr>
 	
	<tr>
		<td class="labelBg" width="20%"><spring:message
			code="BroadCast.message" var="messageToolTip" />${messageToolTip}</td>
		<td class="labelInfo" width="23%"><form:textarea path="message" cssClass="textField"
			 maxlength="100" title="${messageToolTip}" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="messageerrId"> <form:errors
			path="message"></form:errors></span></td>
	</tr>
	<tr>
	<td></td>	
	<td colspan="2">
		<div style="btnPlace" >
			    <spring:message code="Button.broadCast" var="broadCastToolTip" />
			    <spring:message code="Button.stop" var="stopToolTip" />
			<c:choose>
			  <c:when test="${command.broadCastStatus ne 'B'}">
				<button type="button" class="button" name="loginButton"
					id="saveBtnId" onclick="saveMsg('B');"
					title="${broadCastToolTip}"><spring:message
					code="Button.broadCast" /></button>
			</c:when>
			<c:otherwise>
				<button type="button" class="button" name="loginButton"
					onclick="saveMsg('I');"  title="${stopToolTip}" id="resetBtnId">
					<spring:message code="Button.stop" /></button>
			</c:otherwise>
			</c:choose>
			</div>
	</td>
	
	</tr>
</table>
</div>
	
