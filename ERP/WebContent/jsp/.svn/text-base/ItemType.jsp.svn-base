<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function saveItemGroup() {
	clearAllErrorFields();
	clearAllErrorMessage();
	addMandatoryFields('itemGroupNameDesc');
	submitForm('save',true);
 }

function searchBtn() {
	submitForm('searchMethod',true);
 }


</script>

<form:hidden path="itemGroupId" />
<form:hidden path="itemGroupCode" /> 
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
		<td class="labelBg" width="20%"><spring:message code="item.type"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /> </span></td>
		<td class="labelInfo" width="20%"><form:input path="itemGroupNameDesc" maxlength="50"
			cssClass="textField" title="Item Group Name Desc" />
		</td>
		<td class="errTD" width="10%"><span class="errorMsgTxt" id="itemGroupNameDescerrId">
			<form:errors	path="itemGroupNameDesc" /></span>
		</td>

		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td class="labelInfo">
			<form:radiobuttons path="itemGroupStatus" items="${pageContainer.statusList}" itemLabel="label"
			itemValue="value" title="Item Group Status" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="itemGroupStatuserrId"> 
		    	<form:errors path="itemGroupStatus"/>
		    </span>
		</td>
    </tr>
	
	
	<tr>
		<td colspan="6" align="center" class="labelInfo" >
			<div style="btnPlace">
			<button type="button" class="button" name="loginButton"
			id="saveBtnId" onclick="saveItemGroup();" title="Save">
			<spring:message code="Button.save" /></button>
			<button type="button" class="button" name="loginButton"
			onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message	code="Button.reset" /></button>
		
		<button type="button" class="button" name="loginButton"
			id="searchBtnId" onclick="searchBtn();" title="Search">
			<spring:message code="Button.search" /></button>
			</div>
</td>
</tr>


<tr>
	<td colspan="6" align="center">
<table width="80%" border="1" id="large" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
			align="center" bgcolor="#FFFFFF" class="tabTableGridBorder">

			<thead>
			  <tr>
				<td class="labelBgBold" width="20%"><spring:message code="item.type" /></td>
				<td class="labelBgBold" width="20%"><spring:message code="Common.status" /></td>
				<td class="labelBgBold" width="10%"><spring:message code="Common.edit" /></td>
				<!--<td class="labelBgBold" width="10%"><spring:message code="Common.delete" /></td>
			  --></tr>
			</thead>
		
		<c:choose>
		  <c:when test="${pageContainer.itemGroupList ne '[]'}">
			<c:forEach items="${pageContainer.itemGroupList}" var="itemGroupObj" varStatus="indexCount" >
			<tr>
				<td class="labelInfo" align="left">${itemGroupObj.itemGroupNameDesc}</td>
				<td  align="center"><c:if test="${itemGroupObj.itemGroupStatus eq 1}">Active</c:if>
						<c:if test="${itemGroupObj.itemGroupStatus eq 0}">In-Active</c:if></td>
				<td class="labelInfo" align="center">&nbsp;&nbsp;
					<a href="itemType.htm?avoidToken=Y&methodName=editItemTypeMethod&itemGroupId=${itemGroupObj.itemGroupId}"
					title="Edit"><img src="<%=contextPath%><fmt:message key="imagepath" />edit-icon.png"
					height="15px" width="15px" alt="Lookup" border="0" /></a></td>
							<!-- For Delete Purpose-->
				<!--<td class="labelInfo" align="center">&nbsp;&nbsp;
					<a href="itemType.htm?avoidToken=Y&methodName=deleteMethod&itemGroupId=${itemGroupObj.itemGroupId}"
					title="Edit">Delete</a></td>
				
			--></tr>
			</c:forEach>
		  </c:when>
		<c:otherwise>
		<tr>
			<td colspan="6" align="center" class="mandatory"><spring:message
				code="Common.norecord" /></td>
		</tr>
		</c:otherwise>
	  </c:choose>
	</table>
</td>
</tr>
		
</table>
</div>
	