<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function itemGroupLookup(thisObj) {
	
	var lookupText = document.getElementById('itemGroup').value;
	var lookupURL = "itemlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText;
	openNavigationLookupForFourValues(lookupURL, 'itemGroupId', 'itemGroup','itemGroupName','');
}

	function view(){
		clearAllErrorFields();
		//addMandatoryFields('itemGroup');
		//addLookkpFields('itemGroupId','itemGroup');
		submitForm('viewItem',true);
	}
	

	function clearLook(){
		clearLookupId('itemGroup');
		document.getElementById('itemGrouperrId').innerHTML = "Fetch from lookup";
	}
	
	
	function exportXl(){
		clearAllErrorFields();
		//addMandatoryFields('itemGroup');
		//addLookkpFields('itemGroupId','itemGroup');
		submitForm('generateXl',true);
	}

</script>
<form:hidden path="itemGroupId"/>
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
			<td class="labelBg"><spring:message	code="item.group"/></td>
			<td class="labelInfo"><form:input path="itemGroup" 
				maxlength="50" cssClass="textField" title="Item Group" onkeyup="clearLook();" />
				<a href="#" onclick="itemGroupLookup(this);">
		                   	<img src="<%=contextPath%><spring:message code="imagepath"/>i-ico.gif"
								height="19" width="19" title="Item Group Lookup" alt="Lookup" 
		                   		border="0" align="absmiddle"/></a></td>
		    <td class="errTD" width="7%">
		    <span class="errorMsgTxt" id="itemGrouperrId">
		    <form:errors path="itemGroup"/></span>
		    </td>
		    
		    <td class="labelBg" width="20%"><spring:message code="Common.itemgroupname" /></td>
			<td class="labelInfo"><form:input path="itemGroupName" cssClass="textField" 
				title="ItemGroupName" maxlength="50" readonly="true"/></td>
			<td class="errTD" width="7%"><span class="errorMsgTxt" id="itemGroupNameerrId">
				<form:errors path="itemGroupName"></form:errors></span></td>
		    
		</tr>
	
	<tr>
		<td  class="labelInfo" align="center" colspan="2">&nbsp;
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="view()" title="Submit">
			<spring:message code="Button.view"/>
		</button>
		<!-- <button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="print()" title="Submit">
			<spring:message code="Button.print"/>
		</button> -->
		<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="exportXl('');" title="Print"><spring:message
				code="Button.exportXl" />
		</button>
		
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message code="Button.reset"/>
		</button>
		</td>
	</tr>


<c:if test="${pageContainer.showTable}">
<tr>
	<td colspan="6" >
		<table width="100%" border="1" id="large1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
			align="center" bgcolor="#FFFFFF" class="tabTableGridBorder">
			
			<thead>
			  <tr>
				<td class="labelBgBold" ><spring:message code="ItemGroup.code"/></td>
				<td class="labelBgBold" width="20%"><spring:message code="item.code" /></td>
				<td class="labelBgBold" ><spring:message code="Common.itemgroupname"/></td>
				<td class="labelBgBold" ><spring:message code="item.name"/></td>
				<td class="labelBgBold" ><spring:message code="item.uom"/></td>
				<td class="labelBgBold" ><spring:message code="item.basic"/></td>
				<td class="labelBgBold" ><spring:message code="item.fright"/></td>
				<td class="labelBgBold" ><spring:message code="Common.status"/></td>
				
			  </tr>
			</thead>
		
		<c:choose>
		  <c:when test="${pageContainer.itemGroupList ne '[]'}"> 
			<c:forEach items="${pageContainer.itemGroupList}" var="itemObj">
				<input type="hidden" name="itemGroupListSize" id="itemGroupListSize"
	           value="${pageContainer.itemGroupListSize}" />
			<tr>              
				<td class="lableInfo">${itemObj.itemGroup }</td>	
				<td class="lableInfo">${itemObj.itemCode }</td>	
				<td class="lableInfo">${itemObj.itemGroupName }</td>
				<td class="lableInfo">${itemObj.itemName }</td>		
				<td class="lableInfo" align="center">${itemObj.uomName }</td>	
				<td class="lableInfo">${itemObj.basicPrise }</td>
				<td class="lableInfo">${itemObj.frightAmt }</td>
				<td class="lableInfo"><c:if test="${itemObj.status eq '1'}">Active</c:if>
					<c:if test="${itemObj.status eq '0'}">Inactive</c:if> 
				</td>
				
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

<SCRIPT type=text/javascript>

	if('${pageContainer.reportSuccessMsg}' == 'Records') {
		showReportPopup();
	}
	
</SCRIPT>

