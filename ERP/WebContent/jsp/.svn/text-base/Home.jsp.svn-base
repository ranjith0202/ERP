 <%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%> 
<input type="hidden" name="curMenuName" id="curMenuName"/>
<div id="contentInfo">        
   <div class="tabCol4">
       <table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
                 
			 <tr>
				<td class="labelBg" width="20%"><spring:message code="Common.loginId" /></td>
				<td> ${USER_NAME} </td>
			 </tr>
			 
			<tr>				
				<td class="labelBg"><spring:message code="User.type" /> </td>
				<c:choose>
					<c:when test="${USER_TYPE eq 'A'}"><td>Admin</td></c:when>
					<c:otherwise><td>Branch User</td></c:otherwise>
	            </c:choose>
			</tr>
			
			<tr>				
				<td class="labelBg"><spring:message code="Common.userRole" /> </td>
				<td> ${pageContainer.roleCode}</td>
			</tr>		    
			
			<tr>				
				<td class="labelBg"><spring:message code="Common.homeBranch" /> </td>
				<td> ${pageContainer.homeBranchName}</td>
			</tr>
			
			 <tr>
				<td class="labelBg"><spring:message code="Common.lastLogin" /> </td>
				<td> ${pageContainer.LAST_LOGIN}</td>
			</tr>
			
			<!--<tr>
				<td class="labelBg"><spring:message code="Common.lastLogin" /> </td>
				<td> <img src='<%=contextPath%>/imgServlet?id=${pageContainer.roleCode}' height="100" width="100" /></td>
			</tr>-->
			
     		<!--<tr>
			   <td colspan="2">
				   <table width="100%" border="1" cellpadding="5" cellspacing="0"
							 bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
					   <c:set  var="newrow" value="1" />
					  
						<c:forEach items="${menuXML}" var="menuObj">
						<c:if test="${newrow eq 1}">
						 
							<tr>
							</c:if>
							
							<td><a href="#" onclick="goMenu('${menuObj.headerName}')" > ${menuObj.headerName}</a></td>
							<c:set var="newrow" value="${newrow+1}" />
							<c:if test="${newrow eq 3}">
							
							 <c:set  var="newrow" value="1" />
							
							 </c:if>
						</c:forEach>
						
						 
					</table>
			  </td>
           </tr>
     --></table>
   </div> 
</div>
                 
<script type="text/javascript">
function goMenu(menuName) {
document.getElementById('curMenuName').value=menuName;
	submitForm('goMenu',false);
}
</script>