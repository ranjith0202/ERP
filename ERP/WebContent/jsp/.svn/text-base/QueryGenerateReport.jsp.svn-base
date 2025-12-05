 <%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%>

<script type="text/javascript">

function view(){
	clearAllErrorMessage();
	clearAllErrorFields();
	addMandatoryFields('branchId');
	addMandatoryFields('fromDateStr');
	addDateFields('fromDateStr');
	submitForm('view',true);
}

function exportXl(){
	clearAllErrorMessage();
	clearAllErrorFields();
	addMandatoryFields('branchId');
	addMandatoryFields('fromDateStr');
	addDateFields('fromDateStr');
	submitForm('exportXL',true);
}
function print(){
	clearAllErrorMessage();
	clearAllErrorFields();
	addMandatoryFields('branchId');
	addMandatoryFields('fromDateStr');
	addDateFields('fromDateStr');
	submitForm('print',true);
}

</script>

<div id="contentInfo">
  <table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td  class="labelBg" width="20%"><spring:message code="Common.branchname"/>
				<span class="mandatory"><spring:message code="Common.mandatory" />
		</span></td>
	
		<c:if test="${pageContainer.showAllBranch}">
			<td class="labelInfo" width="23%">
				<form:select path="branchId" items="${pageContainer.branchList}" itemLabel="label"
				itemValue="lableValue" cssClass="selectField" title="Branch" />
			</td>
		</c:if>
		<c:if test="${!pageContainer.showAllBranch}">
			<td class="labelInfo" width="23%">
				<form:select path="branchId" items="${pageContainer.homeBranchList}" itemLabel="label"
				itemValue="lableValue" cssClass="selectField" title="Branch" />
			</td>
		</c:if>
		<td class="errTD"><span class="errorMsgTxt"id="branchIderrId">
			<form:errors path="branchId"/></span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Sd.accNoApp"/></td>
		<td class="labelInfo"><form:radiobuttons path="sd" items="${pageContainer.sdList}"
			itemLabel="label" itemValue="value" title="SD" />
		</td>
	</tr>
	<tr>
		
		<td class="labelBg"><spring:message code="Common.fromDate" />
		<span class="mandatory"> <spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:input path="fromDateStr"
			maxlength="10" cssClass="textFieldDate" title="From Date" /> <img
			id="dateImge1" border="0" width="19" height="19" border="0"
			align="absmiddle"
			src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
			var cal = new Zapatec.Calendar.setup( {
				inputField : "fromDateStr",
				ifFormat : "%d/%m/%Y",
				button : "dateImge1",
				showsTime : false
			});
		</script></td>
		<td class="errTD"><span class="errorMsgTxt"
			id="fromDateStrerrId"> <form:errors path="fromDateStr" /></span></td>
	</tr>
	<tr><td>&nbsp;</td>
		<td class="labelInfo" colspan="6">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="view()";" title="View"><spring:message code="Button.view"/>
			</button>
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="exportXl();" title="ExportXL">
			<spring:message code="Button.exportXl"/></button>
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="print();" title="Print"><spring:message
				code="Button.print" /></button> 
			<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Clear" id="resetBtnId">
			<spring:message code="Button.clear"/>
		</button>
		</td>
	</tr>
	<tr>
		<td colspan="4">
			<c:if test="${pageContainer.showTable}"> 
				<table width="100%" border="1" cellpadding="1" cellspacing="0"
					bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="center" >	
				<tr>
					<td>
							<DIV class="pager" id="pager" align="right" style="valign: top; padding-right: 10px;">
					<FORM><IMG class=first
						src="<%=contextPath%>/jsp/pagination/first.png"> <IMG class=prev
						src="<%=contextPath%>/jsp/pagination/prev.png"> <INPUT
						class="pagedisplay" > <IMG class=next
						src="<%=contextPath%>/jsp/pagination/next.png"> <IMG class=last
						src="<%=contextPath%>/jsp/pagination/last.png"> <SELECT
						style="display: none;" class=pagesize>
						<OPTION value="10" selected>10</OPTION>
						<OPTION value=20>20</OPTION>
					</SELECT></FORM>
					</DIV><br /></td></tr>
				<tr><td colspan="6"> 
						<table width="90%"  id="large" border="1" cellpadding="5" cellspacing="0" 
							bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="center"><br />
						<thead><tr>
							<c:if test="${pageContainer.showBranch}">
							<td class="labelBgBold" width="20%"><spring:message code="Common.branchname"/></td></c:if>
							<td class="labelBgBold" width="20%"><spring:message code="Sd.accNoApp"/></td>
							<td class="labelBgBold" width="20%"><spring:message code="Fdm.name1"/></td>
							<td class="labelBgBold" width="20%"><spring:message code="Fdm.balAmt"/></td>
							<td class="labelBgBold" width="20%"><spring:message code="QueryGen.lastDate"/></td>
							
							<c:if test="${pageContainer.showStatus}">
								<td class="labelBgBold"><spring:message code="Common.status"/></td></c:if>
							</tr>
						</thead>
						<c:choose>
							<c:when test="${pageContainer.sdViewList ne '[]'}">
								<c:forEach items="${pageContainer.sdViewList}"
									var="sdViewListObj">
								<tr>
									<c:if test="${pageContainer.showBranch}">
									<td class="labelInfo" align="left">${sdViewListObj.viewBranchId}</td></c:if>
									<td class="labelInfo" align="center">${sdViewListObj.viewSdNo}</td>
									<td class="labelInfo" align="left">${sdViewListObj.depName}</td>
									<td class="labelInfo" align="right">${sdViewListObj.viewAvailBal}</td>
									<td class="labelInfo" align="center">${sdViewListObj.viewLastTrs}</td>
									<c:if test="${pageContainer.showStatus}">
									<td class="labelInfo" align="center">${sdViewListObj.statusLab}</td></c:if>
								</tr>
								</c:forEach>
							</c:when>
						<c:otherwise>
							<tr>
								<td colspan="11" align="center" class="mandatory">
									<spring:message code="Common.norecord" /></td>
							</tr>
						</c:otherwise>
						</c:choose>
					</table>
				 </td>
				</tr>	
			</table>
			</c:if>
	
		</td>
	</tr>
 </table>
</div>

<SCRIPT type=text/javascript>

if('${pageContainer.reportSuccessMsg}' == 'Records') {
	showReportPopup();
}

	$(function() {
		$("#large").tablesorter({
			widthFixed : true
		}).tablesorterPager({
			container : $("#pager")
		});
	});
</SCRIPT>