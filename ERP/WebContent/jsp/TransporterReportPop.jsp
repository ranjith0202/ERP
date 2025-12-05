<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>
<link rel="stylesheet" type="text/css" href="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.css">
<script type="text/javascript" src="<%=contextPath%><spring:message code="paginationpath"/>jquery-latest.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.js"></script>
<link href="<%=contextPath%><fmt:message key="stylepath"/>mdp.css" rel="stylesheet" type="text/css" />	
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>jquery.idTabs.min.js"></script>	

<script type="text/javascript">

	function formClose(){
		window.close();
	}

</script>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" align="center"
		bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder">
	<tr>		
		<td colspan="4" class="gridHeaderTitle">Transporter Detail</td>		
	</tr>	
	<tr>
		<td class="labelBg" width="20%">
			<spring:message code="Transporter.code"/></td>
		<td width="30%">${command.transporterCode}</td>
		<td class="labelBg" width="20%">
		<spring:message code="Transporter.name"/></td>
		<td width="30%">${command.transporterName}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.address1"/></td>
		<td width="30%">${command.address1}</td>
		
		<td class="labelBg"><spring:message code="Common.address2"/></td>
		<td width="30%">${command.address2}</td>
	</tr>
	<tr>
		<td class="labelBg">
		<spring:message code="Common.city"/></td>
		<td width="30%">${command.city}</td>
		
		<td class="labelBg">
		<spring:message code="Common.country"/></td>
		<td width="30%">${command.country}</td>
	</tr>
	<tr>
		<td class="labelBg">
		<spring:message code="Common.state"/></td>
		<td width="30%">${command.stateName}</td>
		
		<td class="labelBg">
		<spring:message code="Common.pincode"/></td>
		<td width="30%">${command.pinCode}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.phone1"/>
		</td>
		<td width="30%">${command.phoneNumber1}</td>
		
		<td class="labelBg"><spring:message code="Common.mobileNo"/></td>
		<td width="30%">${command.mobileNo}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.faxno"/></td>
		<td width="30%">${command.faxNumber}</td>
		
		<td class="labelBg"><spring:message code="Common.emailid"/></td>
		<td width="30%">${command.emailId}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.contactperson"/></td>
		<td width="30%">${command.contactPerson}</td>
		
		<td class="labelBg"><spring:message code="Common.cpdesign"/></td>
		<td width="30%">${command.contactPersonDesig}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.creditlimit"/></td>
		<td width="30%">${command.creditLimit}</td>
		
		<td class="labelBg"><spring:message code="Company.currency"/></td>
		<td width="30%">${command.defaultCurrency}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.lstno"/></td>
		<td width="30%">${command.lSTNo}</td>
		
		<td class="labelBg"><spring:message code="Common.cstno"/></td>
		<td width="30%">${command.cSTNo}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.tinno"/></td>
		<td width="30%">${command.tINNo}</td>
		
		<td class="labelBg"><spring:message code="Common.panno"/></td>
		<td width="30%">${command.panNo}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td width="30%" colspan="3">
		<c:if test="${command.status eq '1'}" >Active</c:if>
		<c:if test="${command.status eq '0'}" >Inactive</c:if></td>
		
	</tr>
	
	<tr>
	  	<td colspan="6" align="center" >
			<div style="btnPlace">
		    	<button type="button" class="button" name="loginButton"
					onclick="formClose();" title="Close" id="resetBtnId">
				Close</button>
			</div>
		</td>
	 </tr>
 </table>
</div>
	