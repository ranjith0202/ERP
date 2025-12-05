<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<link href="<%=contextPath%><fmt:message key="stylepath"/>mdp.css"
	rel="stylesheet" type="text/css" />


<script type="text/javascript">

	function view(){
		removeMandatoryFields('parentItemGroupId');
		addMandatoryFields('parentItemGroupId');
		submitForm('viewItem',true);
	}
	function save(){
		addMandatoryFields('itemGroupNameDesc');
		addMandatoryFields('parentItemGroupId');
		submitForm('save',true);
	}
</script>
<form:hidden path="itemGroupId" />
<form:hidden path="itemGroupCode" />

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
		<tr>
		<td class="labelBg" width="20%"><spring:message
				code="item.type" var="grpToolTip"/>${grpToolTip}
				<span class="mandatory"><spring:message
					code="Common.mandatory" /></span>
		</td>
		
		<td class="labelInfo" width="23%"><form:select path="parentItemGroupId" 
		    items="${pageContainer.itemGroupList}" itemLabel="label"
		    itemValue="lableValue"  cssClass="selectField" title="${grpToolTip}" />
		</td>	
		
		<td class="errTD"><span class="errorMsgTxt" id="parentItemGroupIderrId"> <form:errors
					path="parentItemGroupId"></form:errors></span>
		</td>
	 </tr>
	

	 <tr>
		<td class="labelBg"><spring:message
				code="item.subType" var="engToolTip"/>${engToolTip}
				<span class="mandatory"><spring:message
					code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo"><form:input
				path="itemGroupNameDesc" maxlength="49" cssClass="textField"
				title="${engToolTip}" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="itemGroupNameDescerrId"><form:errors
					path="itemGroupNameDesc"></form:errors></span>
		</td>
	 </tr>
	 
	
	<tr>
		<td  class="labelBg">
		<spring:message code="Common.status"/><span class="mandatory">
		<spring:message code="Common.mandatory" /></span>
		</td>
		<td  class="labelInfo">
			<form:radiobuttons path="itemGroupStatus" items="${pageContainer.statusList}" itemLabel="label"
				itemValue="value" title="Status" />
		</td>
		<td colspan="1" class="errTD">
	    	<span class="errorMsgTxt" id="itemGroupStatuserrId"><form:errors path="itemGroupStatus"/></span>
		</td>
	</tr>
	
	  <tr>
			<td>&nbsp;</td>
			<td class="labelInfo" colspan="2">
				
			<button type="button" class="button" name="loginButton"
					onclick="view()" title="View" id="resetBtnId">
				<spring:message code="Button.search"/>
			</button>
			
			<button type="button" class="button" name="loginButton"
					onclick="save();" title="Save" id="resetBtnId">
				<spring:message code="Button.save"/>
			</button>
			
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="submitForm('',false);" title="Reset"><spring:message
				code="Button.reset" /></button>
			</td>
	</tr>
	
	
	<c:if test="${pageContainer.showTable}">
<tr>
	<td colspan="6" >
		<table width="100%" border="1" id="large1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
			align="center" bgcolor="#FFFFFF" class="tabTableGridBorder">
			
			<thead>
			  <tr>
			  	<td class="labelBgBold" ><spring:message code="Common.slno"/></td>
			  	<!-- <td class="labelBgBold" ><spring:message code="ItemGroup.code"/></td> -->
				<td class="labelBgBold" ><spring:message code="item.type"/></td>
				<td class="labelBgBold" ><spring:message code="item.subType"/></td>
				<td class="labelBgBold" ><spring:message code="Common.status"/></td>
				<td class="labelBgBold" ><spring:message code="Common.edit" /></td>
			  </tr>
			</thead>
		
		<c:choose>
		  <c:when test="${pageContainer.itemGroupListView ne '[]'}"> 
			<c:forEach items="${pageContainer.itemGroupListView}" var="itemObj">
				<input type="hidden" name="itemGroupListViewSize" id="itemGroupListViewSize"
	           value="${pageContainer.itemGroupListViewSize}" />
			<tr>
				<td class="lableInfo">${itemObj.sno }</td>
				<!-- <td class="lableInfo">${itemObj.itemGroupCode }</td> -->	
				<td class="lableInfo">${itemObj.parentName }</td>	
				<td class="lableInfo">${itemObj.itemGroupNameDesc }</td>	
				
				<td class="lableInfo"><c:if test="${itemObj.itemGroupStatus eq '1'}">Active</c:if>
					<c:if test="${itemObj.itemGroupStatus eq '0'}">Inactive</c:if> 
				</td>
				<td class="labelInfo" align="center">&nbsp;&nbsp;
			
					<a href="itemGroupNew.htm?avoidToken=Y&methodName=editItemGroup&itemGroupId=${itemObj.itemGroupId}"
					title="Edit"><img src="<%=contextPath%><fmt:message key="imagepath" />edit-icon.png"
					height="15px" width="15px" alt="Lookup" border="0" /></a></td>
			</tr>
			</c:forEach>
		  </c:when>
		<c:otherwise>
		<tr>
			<td colspan="6" align="center" class="mandatory"><spring:message code="Common.norecord" /></td>
		</tr>
		</c:otherwise>
	  </c:choose> 
	</table>
  </td>
</tr>
</c:if>
	
</table>
</div>

