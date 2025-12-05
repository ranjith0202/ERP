<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function itemGroupLookup(thisObj) {
	var lookupText = document.getElementById('itemGroupName').value;
	var lookupText = document.getElementById('itemGroup').value;

	var lookupURL = "itemlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText;
	openNavigationLookupForFourValues(lookupURL, 'itemGroupId', 'itemGroup','itemGroupName','');
	$('#dtlList').hide();

}

function clearValues(){
	clearLookupId('itemGroup');
	document.getElementById('itemGroupName').value='';
	$('#dtlList').hide();
}


function clearLook(){
	clearLookupId('itemGroup');
	document.getElementById('itemGrouperrId').innerHTML = "Fetch from lookup";
	$('#dtlList').hide();

}

	function doSubmit(){
		clearAllErrorFields();
		addMandatoryFields('stockAreaId');
		addMandatoryFields('itemGroup');

		submitForm('viewItemStock',true);
	}

	function saveItemOpenStock(){
		
		clearAllErrorFields();
		addMandatoryFields('itemGroup');

		var selectFlag=true;
		var nameRegExp = /^\d*(\.\d{1,2})?$/;
		for(var i=0;i<size;i++){
				addMandatoryFields('effDateStr_'+i);
				addDateFields('effDateStr_'+i);
				addMandatoryFields('openingStock_'+i);
				addFloatFields('openingStock_'+i);

		}
		submitForm('saveItemOpenStock',true);
	}

	 size='${pageContainer.itemstockListSize}';
</script>
<form:hidden path="itemGroupId" />
<input type="hidden" name="itemstockListSize" id="itemstockListSize"
	value="${pageContainer.itemstockListSize}" />
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
		<td class="labelBg" width="2%">
			<spring:message code="Common.stockarea" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="2%">
			<form:select path="stockAreaId"	items="${pageContainer.stockAreaList}" itemLabel="label"	itemValue="lableValue"
			 onchange="clearValues()" cssClass="selectField" title="Stock Area" />
		</td>
		<td class="errTD" width="7%">
			<span class="errorMsgTxt" id="stockAreaIderrId"><form:errors path="stockAreaId" /></span>
		</td>
	</tr>
	
	<tr>
			<td class="labelBg"><spring:message	code="item.group"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo"><form:input path="itemGroup" readonly="true"
				maxlength="50" cssClass="textField" title="Item Group" onkeyup="clearLook();"/>
				<a href="#" onclick="itemGroupLookup(this);">
		                   	<img src="<%=contextPath%><spring:message code="imagepath"/>i-ico.gif"
								height="19" width="19" title="Item Group Lookup" alt="Lookup" 
		                   		border="0" align="absmiddle"/></a></td>
		    <td class="errTD" >
		    <span class="errorMsgTxt" id="itemGrouperrId"><form:errors path="itemGroup"/></span>
		    </td>
		    </tr>
		    <tr>
		    	<td class="labelBg"><spring:message code="Common.itemgroupname" />
			<td class="labelInfo"><form:input path="itemGroupName" cssClass="textField" 
				title="ItemGroupName" maxlength="50"  readonly="true" /></td>
			<td class="errTD" width="7%"><span class="errorMsgTxt" id="itemGroupNameerrId">
				<form:errors path="itemGroupName"></form:errors></span></td>
		</tr>
	
	<!--<tr>
		<td class="labelBg" width="16%">
			<spring:message code="Common.itemgroup" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%">
			<form:select path="itemGroupId"	items="${pageContainer.itemGroupList}" itemLabel="label"	itemValue="lableValue"
			 cssClass="selectField" title="Item Group" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="itemGroupIderrId"><form:errors path="itemGroupId" /></span>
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
<tr id="dtlList">
	<td colspan="6" align="center">
		<table width="95%" id="large" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
			bgcolor="#FFFFFF" class="tabTableGridBorder">
<br>
			<tr>
				<td class="labelBgBold" width="10%" align="center"><spring:message code="item.group"/></td>
				<td class="labelBgBold" width="10%" align="center"><spring:message code="item.name"/></td >
				<td class="labelBgBold" width="10%" align="center"><spring:message code="Common.effectiveDt"/></td >
				<td class="labelBgBold" width="10%" align="center"><spring:message code="Uom.name"/></td >
				<td class="labelBgBold" width="10%" align="center"><spring:message code="Common.openStock"/></td >
			</tr>
		
				<c:choose>
				<c:when	test="${pageContainer.itemstockList ne null and pageContainer.itemstockList ne '[]'}">
				<c:forEach items="${pageContainer.itemstockList}" var="itemStockObj" varStatus="indexCount">

							<input type="hidden" id="rowHiddenId_${indexCount.index}"
							name="rowHiddenId_${indexCount.index}" value="${indexCount.index}" /> 
							
							<input type="hidden" id="itemId_${indexCount.index}"
							name="itemId_${indexCount.index}" value="${itemStockObj.itemId}" /> 
							
							<input type="hidden" id="itemGroupId_${indexCount.index}"
							name="itemGroupId_${indexCount.index}" value="${itemStockObj.itemGroupId}" /> 
							
							<input type="hidden" id="stockAreaId_${indexCount.index}"
							name="stockAreaId_${indexCount.index}" value="${itemStockObj.stockAreaId}" /> 

					<tr>
							<td>${itemStockObj.itemGroupName} </td>
							<td>${itemStockObj.itemName} </td>


							<td id="chqClearHide_${indexCount.index}" class="labelInfo" align="center"><input type="text"
											name="effDateStr_${indexCount.index}"
											id="effDateStr_${indexCount.index}"
											value="${itemStockObj.effDateStr}"
											class="textFieldDate" maxlength="10" title="Eeffective Date" />&nbsp;<img
											id="dateImg_${indexCount.index}" width="19" height="19"
											border="0" align="absmiddle"
											src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
											title="Calendar" /><script type="text/javascript">
														var cal = new Zapatec.Calendar.setup({
															inputField : "effDateStr_${indexCount.index}",
															ifFormat : "%d/%m/%Y",
															button : "dateImg_${indexCount.index}",
															showsTime : false
														});
													</script><br />
											<span class="errorMsgTxt" id="effDateStr_${indexCount.index}errId" />
											</span>
						</td>
						
						<td>${itemStockObj.itemUomName} </td>

						<td  title="${codeNameToolTip}" align="center">
							<input type="text" id="openingStock_${indexCount.index}"" name="openingStock_${indexCount.index}"" 
		 							class="textAmtField" maxlength="6" value="${itemStockObj.openingStock}" />
								<span class="errorMsgTxt" id="openingStock_${indexCount.index}errId">
								</span>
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
<c:if test="${pageContainer.itemstockListSize > 0 }">
	<tr>
		<td class="labelInfo"  align="center" colspan="6">
			<div style="btnPlace">
				<spring:message code="Button.save" var="saveToolTip" />
					<spring:message code="Button.clear" var="resetToolTip" />
						<spring:message code="Button.view" var="viewToolTip" />
						<button type="button" class="button" name="loginButton" id="saveBtnId"
							onclick="saveItemOpenStock();" title="${saveToolTip}">
							<spring:message	code="Button.save" />
						</button>
			</div>
		</td>
	</tr>
</c:if>
		</table>
			
	</td>
</tr>


</c:if>
</table>
</div>


