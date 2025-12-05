<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/ItemLookupController.js"></script>
<script type="text/javascript"> 
	
  
		
</script>

<input type="hidden" id="rowIndex" name="rowIndex"/>
<input type="hidden" name="gridDetlListSize" id="gridDetlListSize" value="${pageContainer.loginAuditBeanListSize}"/>
<input type="hidden" name="totalRowCount" id="totalRowCount" />

<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder"
	align="center">
	<tr>
		<td class="labelBgBold"><spring:message code="Common.userId" /></td>
		
		<td class="labelBgBold"><spring:message code="Common.loginId"/></td>

		<td class="labelBgBold"><spring:message code="Common.lastLogin" /></td>

		<td class="labelBgBold"><spring:message code="Common.lastLogOut"  /></td>
</tr>

	
		
   <c:forEach items="${pageContainer.loginAuditBeanList}" var="gridDtlObj" varStatus="indexCount">
	
	<tr>	
		
		<td class="gridLabelInfo">${gridDtlObj.userId}</td> 
		<td class="gridLabelInfo">${gridDtlObj.userName}</td> 
		
		<td class="gridLabelInfo">${gridDtlObj.logIn}</td>
		<td class="gridLabelInfo"> ${gridDtlObj.logOut}</td> 

	</tr>
   </c:forEach>
	
  </table>  

