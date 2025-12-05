<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>
 

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">	
	<tr>
		<td class="labelBg" width="20%">Reload Second Level Cache</td>
		<td class="labelInfo" width="23%"><button type="button" class="button" name="loginButton"
				onclick="submitForm('reloadSecondLevelCache',false);" title="Reload Second Level Cache" id="resetBtnId">
Reload Second Level Cache
			</button>
	</td>
		<td class="errTD"></span></td>
	</tr>
	<tr>
		<td class="labelBg">Reference Data</td>
		<td class="labelInfo">
		
<c:forEach items="${pageContainer.referenceList}" var="refData">
<form:checkbox path="reloadReferenceData" label="${refData}" value="${refData}"/> </br>
</c:forEach>
		
		</td>
		<td class="errTD"></td>
    </tr>	
	<tr>
		<td>&nbsp;</td>
		<td class="labelInfo" colspan="2"> 
		    <button type="button" class="button" name="loginButton"
				onclick="submitForm('reloadReferenceData',false);" title="clear" id="resetBtnId">
			Reload Reference Data
		    </button>		
		</td>
	</tr>
 </table>
</div>