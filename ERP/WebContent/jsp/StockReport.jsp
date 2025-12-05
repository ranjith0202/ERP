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

	function view(value){
		clearAllErrorFields();
		addMandatoryFields('itemGroup');
		addMandatoryFields('fromDateStr');
		addMandatoryFields('toDateStr');
		addDateFields('fromDateStr');
		addDateFields('toDateStr');
		addLookkpFields('itemGroupId','itemGroup');
		addCompareDateFields('fromDateStr','toDateStr','toDateStr');
		document.getElementById('reportType').value=value;
		submitForm('view',true);
	}
	
	function print(){
		clearAllErrorFields();
		addMandatoryFields('itemGroup');
		addMandatoryFields('fromDateStr');
		addMandatoryFields('toDateStr');
		addDateFields('fromDateStr');
		addDateFields('toDateStr');
		addLookkpFields('itemGroupId','itemGroup');
		submitForm('print',true);
	}

</script>
<form:hidden path="reportType"/>
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		
		<td class="labelBg" width="20%"><spring:message code="Common.fromDate"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo"><form:input path="fromDateStr" 
            cssClass="textFieldDate" title="Date" maxlength="10" />&nbsp;
            <img id="dateImg1" width="19" height="19" border="0" 
				align="absmiddle" src="<%=contextPath%>
			<spring:message code="imagepath"/>cal-ico.gif" title="Calender"/>
					<script type="text/javascript">
						var cal = new Zapatec.Calendar.setup({
							inputField:"fromDateStr",
							ifFormat:"%d/%m/%Y",
							button:"dateImg1",
							showsTime:true
						});
					</script>
		</td>	
		<td class="errTD"><span class="errorMsgTxt" id="fromDateStrerrId"> 
				<form:errors path="fromDateStr"/></span>
		</td>		
		
		<td class="labelBg" width="20%"><spring:message code="Common.toDate"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="toDateStr" cssClass="textFieldDate" 
					maxlength="10" title="To Date" />&nbsp;<img
				id="dateImg" width="19" height="19" border="0" align="absmiddle"
				src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
				title="Calendar" /><script type="text/javascript">
										var cal = new Zapatec.Calendar.setup({
											inputField:"toDateStr",
											ifFormat:"%d/%m/%Y",
											button:"dateImg",
											showsTime:true
										});
									</script>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt" id="toDateStrerrId">
			<form:errors path="toDateStr"/></span>
		</td>
		
	</tr>
	<tr>
			<td class="labelBg"><spring:message	code="item.group"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo"><form:input path="itemGroup" 
				maxlength="50" cssClass="textField" title="Item Group" />
				<a href="#" onclick="itemGroupLookup(this);">
		                   	<img src="<%=contextPath%><spring:message code="imagepath"/>i-ico.gif"
								height="19" width="19" title="Item Group Lookup" alt="Lookup" 
		                   		border="0" align="absmiddle"/></a></td>
		    <td class="errTD" width="7%">
		    <span class="errorMsgTxt" id="itemGrouperrId">
		    <form:errors path="itemGroup"/></span>
		    </td>
		    
		    <td class="labelBg" width="20%"><spring:message code="Common.itemgroupname" /></td>
			<td class="labelInfo"><form:input path="itemGroupName" cssClass="textField" readonly="true"
				title="ItemGroupName" maxlength="50" /></td>
			<td class="errTD" width="7%"><span class="errorMsgTxt" id="itemGroupNameerrId">
				<form:errors path="itemGroupName"></form:errors></span></td>
		    
		</tr>
	
	<tr> 
		<td colspan="4" class="labelInfo" align="center" >
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="view('V')" title="Submit">
			<spring:message code="Button.view"/>
		</button>
		<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="view('E')" title="Submit">
			<spring:message code="Button.exportXl"/>
		</button>
		<!--<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="view('P')" title="Submit">
			<spring:message code="Button.print"/>
		</button>
		--><button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message code="Button.reset"/>
		</button>
		</td>
	</tr>
</table>

<input type="hidden" name="stockListSize" id="stockListSize"
	value="${pageContainer.stockListSize}" />
<form:hidden path="itemGroupId"/>
<c:if test="${pageContainer.showTable}">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder" >
<tr>
	
	
		<DIV class="pager" id="pager" align="right" style="valign: top; padding-right: 10px;">
			<FORM><IMG class=first
				src="<%=contextPath%>/jsp/pagination/first.png"> <IMG class=prev
				src="<%=contextPath%>/jsp/pagination/prev.png"> <INPUT
				class="pagedisplay"> <IMG class=next
				src="<%=contextPath%>/jsp/pagination/next.png"> <IMG class=last
				src="<%=contextPath%>/jsp/pagination/last.png"> <SELECT
				style="display: none;" class=pagesize>
				<OPTION value="10" selected>10</OPTION>
				<OPTION value=20>20</OPTION></SELECT>
			</FORM>
		</DIV>
	
		<table width="100%" border="1" id="large1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
			align="center" bgcolor="#FFFFFF" class="tabTableGridBorder">
			
			<thead>
			  <tr>
				<td class="labelBgBold" width="30%"><spring:message code="item.name"/></td>
				<td class="labelBgBold" ><spring:message code="Common.openStock"/></td>
				<td class="labelBgBold" ><spring:message code="stock.inward"/></td>
				<td class="labelBgBold" ><spring:message code="stock.outward"/></td>
				<td class="labelBgBold" ><spring:message code="stock.close"/></td>
				<td class="labelBgBold" ><spring:message code="item.uom"/></td>
			  </tr>
			</thead>
		<c:choose>
		  <c:when test="${pageContainer.stockList ne '[]'}"> 
			<c:forEach items="${pageContainer.stockList}" var="stockObj">
			<tr>    
			     <td class="lableInfo">${stockObj.itemName }</td>	
			     <td class="lableInfo">${stockObj.openStock}</td>
				<td class="lableInfo">${stockObj.inword}</td>
				<td class="lableInfo">${stockObj.outword}</td>
				<td class="lableInfo">${stockObj.closeStock}</td>
				<td class="lableInfo">${stockObj.uomName}</td>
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

</table>
</c:if>	
</div>

<SCRIPT type=text/javascript>

	$(function() {
		$("#large1").tablesorter({
			widthFixed : true
		}).tablesorterPager({
			container : $("#pager")
		});
	});
	
	if('${pageContainer.reportSuccessMsg}' == 'Records') {
		showReportPopup();
	}
	
</SCRIPT>

