<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function itemGroupLookup(thisObj) {
	
	var lookupText = document.getElementById('groupCode').value;
	var lookupURL = "itemlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText;
	openNavigationLookupForFourValues(lookupURL, 'itemGroupId', 'groupCode','itemGroupName','');
}

	function view(){
		clearAllErrorFields();
		addMandatoryFields('groupCode');
		addLookkpFields('itemGroupId','groupCode');
		submitForm('view',true);
	}
	
	function print(){
		clearAllErrorFields();
		addMandatoryFields('groupCode');
		addLookkpFields('itemGroupId','groupCode');
		submitForm('print',true);
	}

</script>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
			<td class="labelBg"><spring:message	code="item.group"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo"><form:input path="groupCode" 
				maxlength="50" cssClass="textField" title="Item Group" />
				<a href="#" onclick="itemGroupLookup(this);">
		                   	<img src="<%=contextPath%><spring:message code="imagepath"/>i-ico.gif"
								height="19" width="19" title="Item Group Lookup" alt="Lookup" 
		                   		border="0" align="absmiddle"/></a></td>
		    <td class="errTD" width="7%">
		    <span class="errorMsgTxt" id="groupCodeerrId">
		    <form:errors path="groupCode"/></span>
		    </td>
		    
		    <td class="labelBg" width="20%"><spring:message code="Common.itemgroupname" />
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo"><form:input path="itemGroupName" cssClass="textField" 
				title="ItemGroupName" maxlength="50" /></td>
			<td class="errTD" width="7%"><span class="errorMsgTxt" id="itemGroupNameerrId">
				<form:errors path="itemGroupName"></form:errors></span></td>
		    
		</tr>
	
	<tr> <td colspan="2" >
		<td  class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="view()" title="Submit">
			<spring:message code="Button.view"/>
		</button>
		<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="print()" title="Submit">
			<spring:message code="Button.print"/>
		</button>
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message code="Button.reset"/>
		</button>
		</td>
	</tr>
</table>

<input type="hidden" name="itemGroupListSize" id="itemGroupListSize"
	value="${pageContainer.itemGroupListSize}" />
<form:hidden path="itemGroupId"/>

<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder" >
<tr>
	
	<td colspan="6" > <b>Item Report</b>
<br />
		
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
		</DIV><br />
	
		<table width="100%" border="1" id="large1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
			align="center" bgcolor="#FFFFFF" class="tabTableGridBorder">
			
			<thead>
			  <tr>
				
				<td class="labelBgBold" ><spring:message code="item.code" /></td>
				<td class="labelBgBold" ><spring:message code="item.name"/></td>
				<td class="labelBgBold" ><spring:message code="item.spec"/></td>
				<td class="labelBgBold" ><spring:message code="item.uom"/></td>
				<td class="labelBgBold" ><spring:message code="item.mini"/></td>
				<td class="labelBgBold" ><spring:message code="item.max"/></td>
			  </tr>
			</thead>
		<c:choose>
		  <c:when test="${pageContainer.itemGroupList ne '[]'}"> 
			<c:forEach items="${pageContainer.itemGroupList}" var="itemObj">
			<tr>    
			          <td class="lableInfo">${itemObj.groupCode }</td>	
				<%-- <td class="lableInfo">${itemObj.itemCode }</td>	
				<td class="lableInfo">${itemObj.itemName }</td>	
				<td class="lableInfo">${itemObj.itemSpec}</td>	
				<td class="lableInfo">${itemObj.uomName }</td>	
				<td class="lableInfo">${itemObj.minQty }</td>	
				<td class="lableInfo">${itemObj.maxQty }</td>	 --%>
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

