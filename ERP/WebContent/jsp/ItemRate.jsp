<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function itemGroupLookup(thisObj) {
	
	var lookupText = document.getElementById('itemGroupNameVal').value;
	var lookupURL = "itemlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText;
	openNavigationLookupForFourValues(lookupURL, 'itemGroupId', 'itemGroupNameVal','itemGroupName','');
}
function clearLook(){
	clearLookupId('itemGroupNameVal');
	document.getElementById('itemGroupNameValerrId').innerHTML = "Fetch from lookup";
}
	function doSubmit(){
		clearAllErrorFields();
		addMandatoryFields('itemGroupNameVal');
		submitForm('viewItemStock',true);
	}
	
	function goNxtPg(hdrId,itemId) {
		debugger;
		if(hdrId !='' && hdrId !=null) {
			document.getElementById('itemRateId').value = hdrId;
		}
		document.getElementById('itemId').value = itemId;
		submitForm('goItemSetting');
	}


</script>

<form:hidden path="itemGroupId" value="${command.itemGroupId}"/>
<form:hidden path="itemRateId" />
<form:hidden path="itemId"/>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	

		<tr>
			<td class="labelBg" width="20%"><spring:message	code="Common.itemgroup"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo"><form:input path="itemGroupNameVal" 
				maxlength="50" cssClass="textField" onkeyup="clearLook();" title="Item Group" />
				<a href="#" onclick="itemGroupLookup(this);">
		                   	<img src="<%=contextPath%><spring:message code="imagepath"/>i-ico.gif"
								height="19" width="19" title="Item Group Lookup" alt="Lookup" 
		                   		border="0" align="absmiddle"/></a></td>
		    <td class="errTD" width="7%">
		    <span class="errorMsgTxt" id="itemGroupNameValerrId">
		    <form:errors path="itemGroupNameVal"/></span>
		    </td>
		    
		    <td class="labelBg" width="20%"><spring:message code="Common.itemgroupname" />
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo"><form:input path="itemGroupName" readonly="true" cssClass="textField" 
				title="ItemGroupName" maxlength="50" /></td>
			<td class="errTD" width="7%"><span class="errorMsgTxt" id="itemGroupNameerrId">
				<form:errors path="itemGroupName"></form:errors></span></td>
		</tr>
		<!--<td class="labelInfo" width="23%">
			<form:input path="itemGroupNameVal" maxlength="50"
					cssClass="textField" title="Item Group Name" />	
			<a 
			href="#" onclick="itemGroupLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="Itemrate.lookuptitle"/>
			height="19" width="19" title="Supplier Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
	
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="itemGroupNameValerrId"><form:errors path="itemGroupNameVal" /></span>
		</td>
	</tr>	
	
	
	--><tr><td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="doSubmit()" title="Submit">
			<spring:message code="Button.submit"/>
		</button>
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message code="Button.reset"/>
		</button>
		</td>
	</tr>
	
	<c:if test="${pageContainer.showTable}"> 
<tr>
	<table width="100%"  id="tableID"  border="1" cellpadding="5" cellspacing="0" 
			bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder">
		<tr>
		<td class="labelBgBold" align="center" width="10%"><spring:message code="item.code"/></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.itemname" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.effectiveDt" /></td>
	<!-- 	<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.uom" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.minqty" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.maxqty" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.rate" /></td> 
		<td class="labelBgBold" align="center" width="10%"></td>-->
	</tr>

 <c:choose>
	<c:when	test="${pageContainer.itemRateDtlList ne null and pageContainer.itemRateDtlList ne '[]'}">

	<c:forEach items="${pageContainer.itemRateDtlList}" var="gridDtlObj" varStatus="indexCount">
	  <tr id="newRowId">
	  	<td class="gridLabelInfo">${gridDtlObj.itemCode}</td>	  
	 	<td class="gridLabelInfo">${gridDtlObj.itemName}</td>  		
		<td class="labelInfo" align="center">${gridDtlObj.effDateStr}</td> 
		<td class="labelInfo" align="center">
			<table width="100%"  id="tableID"  border="1" cellpadding="5" cellspacing="0" 
			bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder">
				<tr>
					<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.basic" /></td>
					<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.uom" /></td>
					<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.minqty" /></td>
					<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.maxqty" /></td>
					
					<c:forEach items="${pageContainer.taxGroupList}" var="taxGroupObj" varStatus="indexCount2">
						<td class="labelBgBold" align="center" width="10%"> ${taxGroupObj.taxName}</td>
					 </c:forEach>
					<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.freight" /></td>
					<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.rate" /></td>
					
					<td rowspan="${gridDtlObj.dtlListSize}">
						<button type="button" class="button" name="loginButton" id="addBtnId"
						onclick="goNxtPg('${gridDtlObj.itemRateId}','${gridDtlObj.itemId}');" title="Add">
						<spring:message code="Button.add"/>
						</button>
					</td>
				</tr>
				 <c:choose>
					<c:when	test="${gridDtlObj.itemRateDtlList ne null and gridDtlObj.itemRateDtlList ne '[]'}">
	
				<c:forEach items="${gridDtlObj.itemRateDtlList}" var="rateDtlObj" varStatus="index">
					<tr>
						<td align="right">${rateDtlObj.basicAmount}</td>
						<td>${rateDtlObj.uomCode}-${rateDtlObj.uomName}</td>
						<td align="center">${rateDtlObj.minQty}</td>
						<td align="center">${rateDtlObj.maxQty}</td>
						
						<td align="right">${rateDtlObj.exciseDty}</td>
						<td align="right">${rateDtlObj.cst}</td>
						<td align="right">${rateDtlObj.vat}</td>
						<td align="right">${rateDtlObj.freightAmt}</td>
						<td align="right">${rateDtlObj.itemRate}</td>
					</tr>
				</c:forEach>
				</c:when>
				<c:otherwise>
					<tr>
						<td class="errorMsgTxt" align="center" colspan="4"><spring:message code="Common.norecord" /></td>
					</tr>
				</c:otherwise>
			</c:choose>
			</table>
		</td>

			
		</tr>
	
		</c:forEach>
		</c:when>
				<c:otherwise>
					<tr>
						<td class="errorMsgTxt" align="center" colspan="9"><spring:message code="Common.norecord" /></td>
					</tr>
				</c:otherwise>
			</c:choose>
	</table>
	</tr> 
	</c:if>
</table>
</div>


