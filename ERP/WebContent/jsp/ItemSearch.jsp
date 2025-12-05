<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
 <script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/ItemSearchController.js"></script> 
<script type="text/javascript">

	function changeSubGroup(){	
		var parentGroupId = document.getElementById('parentItemId').value;
		if(parentGroupId == ''){
			document.getElementById('itemGroupId').value='';
			
		}else{
			ItemSearchController.getSubGroup(parentGroupId,callbackMethod);
		} 
	}
	
	function callbackMethod(returnData){
		
		var itemGroupId = document.getElementById('itemGroupId');
		var checkBoxSize = returnData.length;
		itemGroupId.options.length=0;
		for (i = 0; i < checkBoxSize; i++) {
			
			var obj = returnData[i];
				if(obj.lableValue == null) {
					obj.lableValue='';
				}
				itemGroupId.options[i] = new Option(obj.label,obj.lableValue);
		}
	}

	function goToItem(){
		changeBusinessType('item.htm');
	}
</script> 
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
	<td class="labelInfo" colspan="6" align="right">
	
		<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="goToItem();" title="Reset"><spring:message
				code="Button.add" /></button>
	</td>
	</tr>
	<tr>
	
		<td class="labelBg"><spring:message code="item.type" />
		</td>
		<td class="labelInfo">
			<form:select path="parentItemId" items="${pageContainer.parentGroupList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="parentItemId" onchange="changeSubGroup();" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="parentItemIderrId">
				<form:errors path="parentItemId" />
			</span>
		</td>
		
			<td class="labelBg" width="20%"><spring:message	code="item.name"/></td>
			<td class="labelInfo" width="23%">
				<form:input path="itemName"	 cssClass="textField"   title="item Name"  />
			</td>
			<td class="errTD">
		    	<span class="errorMsgTxt" id="itemNameerrId"><form:errors path="itemName"  /></span>
			</td>
		
	</tr>
 	<tr>
 		<td class="labelBg"><spring:message	code="item.subType"/>
		</td>
		<td class="labelInfo" >
			<form:select path="itemGroupId" items="${pageContainer.subGroupList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="itemGroupId"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="itemGroupIderrId">
				<form:errors path="itemGroupId" />
			</span>
		</td> 
		
		<td  class="labelBg">
				<spring:message code="Common.status"/>
			</td>
			<td  class="labelInfo">
				<form:radiobuttons path="status" items="${pageContainer.statusList}" itemLabel="label"
					itemValue="value" title="Status" />
			</td>
			<td colspan="1" class="errTD">
		    	<span class="errorMsgTxt" id="statuserrId"><form:errors path="status"/></span>
			</td>
			
 	</tr>
	
	<tr>
		
		<td class="labelInfo" colspan="6" align="center">
			<button type="button" class="button" name="loginButton"
					onclick="submitForm('viewItem');" title="View" id="resetBtnId">
				<spring:message code="Button.search"/>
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
				<td class="labelBgBold" width="15%"><spring:message code="item.type"/></td>
				<td class="labelBgBold" ><spring:message code="item.subType"/></td>
				<td class="labelBgBold" ><spring:message code="item.name"/></td>
				<td class="labelBgBold" ><spring:message code="item.uom"/></td>
				<td class="labelBgBold" ><spring:message code="item.basic"/></td>
				<td class="labelBgBold" ><spring:message code="item.fright"/></td>
				<td class="labelBgBold" ><spring:message code="Common.status"/></td>
				<td class="labelBgBold" ><spring:message code="Common.edit" /></td>
			  </tr>
			</thead>
		
		<c:choose>
		  <c:when test="${pageContainer.itemGroupList ne '[]'}"> 
			<c:forEach items="${pageContainer.itemGroupList}" var="itemObj">
				<input type="hidden" name="itemGroupListSize" id="itemGroupListSize"
	           value="${pageContainer.itemGroupListSize}" />
			<tr>
				<td class="lableInfo">${itemObj.sno }</td>
				<td class="lableInfo">${itemObj.parentName }</td>	
				<td class="lableInfo">${itemObj.subTypeName }</td>
				<td class="lableInfo">${itemObj.itemName }</td>		
				<td class="lableInfo" align="center">${itemObj.uomName }</td>	
				<td class="lableInfo" align="right">${itemObj.basicPrise }</td>
				<td class="lableInfo" align="right">${itemObj.frightAmt }</td>
				<td class="lableInfo"><c:if test="${itemObj.status eq '1'}">Active</c:if>
					<c:if test="${itemObj.status eq '0'}">Inactive</c:if> 
				</td>
				<td class="labelInfo" align="center">&nbsp;&nbsp;
			
					<a href="item.htm?avoidToken=Y&methodName=editItemMethod&itemId=${itemObj.itemId}"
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

