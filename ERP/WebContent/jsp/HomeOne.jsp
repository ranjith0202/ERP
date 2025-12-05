<%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%> 

<div id="contentInfo">        
   <table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
                 
	 <tr>
		<td valign="top"> 
	
		    <c:forEach items="${menuXML}" var="menuObj"> 
					     <c:if test="${pageContainer.curMenuName eq menuObj.headerName}">	
							<table>	
							<tr> 
						   <c:forEach items="${menuObj.subMenuList}" var="subMenuHeader"> 	
								<td valign="top">					 
		                    		<h3>${subMenuHeader.headerName}</h3>
		                    		<table>
									<c:forEach items="${subMenuHeader.fromList}" var="fromObj">
										<tr>
											<td> 
												<a href="javascript:submitFormURLNew('${fromObj.moduleCode}','','${fromObj.moduleUrl}','${fromObj.formId}')">${fromObj.moduleName}</a>
											</td>
                               			</tr>		
									</c:forEach>
									</table>
                				</td>
					      </c:forEach>
						 </tr>
						</table>
					  </c:if>	
			</c:forEach>

		</td>
	 </tr>
	
</table>
</div> 
