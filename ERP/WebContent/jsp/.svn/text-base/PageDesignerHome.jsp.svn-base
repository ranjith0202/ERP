<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<%@ taglib prefix="Jsptemplate" uri="http://www.xariatech.com/layout"%>
<%@ include file="include.jsp"%>
<%@page import="java.util.Locale"%>
<% String contextPath = request.getContextPath(); 
%>
<html>
<head>
<link rel="shortcut icon" href="<%=contextPath%><spring:message code="imagepath" />erp-fav.ico" type="image/x-icon" />
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/style.css"  type="text/css" media="screen">
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/menu.css"  type="text/css" media="screen">
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/pro_drop_1.css"  type="text/css" media="screen">
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/menu_style.css" type="text/css" media="screen, projection">
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/ddcolortabs.css" type="text/css" />  
<link rel="stylesheet" type="text/css" href="<%=contextPath%><spring:message code="stylepath"/>aqua.css">

<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>dropdowntabs.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>jquery-1.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>jquery-1_7_1.js"></script>
<script type='text/javascript' src='<%=contextPath%>/dwr/engine.js'></script> 
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>Controller.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>CalendarValidations.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>properties/messages.properties.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>utils.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>calendar.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>calendar-setup.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>calendar-en.js"></script>

<!-- Pagination Code - Begin -->

<link rel="stylesheet" type="text/css"
	href="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.css">
<script type="text/javascript"
	src="<%=contextPath%><spring:message code="paginationpath"/>jquery-latest.js"></script>
<script type="text/javascript"
	src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.js"></script>
<script type="text/javascript"
	src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.js"></script>

<!-- Pagination Code - End -->

<title>&nbsp;XT-ERP&nbsp;</title> 
</head>
<body onfocus="onBlurCall()" onblur="onBlurCall()">
<div id="logo"><img src="<%=contextPath%>/jsp/images/liondateslogo.png" alt="Lion Dates" height="62" border="0" align="absmiddle" /></div>
<table width="100%"  height="100%" border="0" cellspacing="0" cellpadding="0">  
<Jsptemplate:get name="headerJsp" />
 
  <tr>

	<td id="content" valign="top">

<div class="pageTitleBg">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td style="width:30%" class="pageTitle">${formName}</td>
		<td><Jsptemplate:get name="errorJsp"/></td>
	</tr>
</table>
</div>
		<form:form method="post" name="PageForm" enctype="multipart/form-data"
					autocomplete="off">
					<input type="hidden" name="successNo" id="successNo"
						value="${successNo}" />
					<input type="hidden" name="methodName" id="methodName" />
					<input type="hidden" name="formName" id="formName" />
					<input type="hidden" name="formId" id="formId" />
					<input type="hidden" name="currencyFraction" id="currencyFraction" value="${pageContainer.DEFAULT_CURRENCY_FRACTION}"/>
					<input type="hidden" id="finYearStartDateString" name="finYearStartDateString" value="${FIN_YEAR_START_DATE_STRING}"/>
					<input type="hidden" id="finYearEndDateString" name="finYearEndDateString" value="${FIN_YEAR_END_DATE_STRING}"/>
					<input type="hidden" id="homeBranchId" name="homeBranchId" value="${HOME_BRANCH_ID}"/>
					<Jsptemplate:get name="viewJsp" />
		</form:form> 
	</td>
  </tr>  
<tr id="footer">
    <td><table width="100%" border="0" cellspacing="0" cellpadding="15">
  <tr id="footer">
    <td>Copyright © 2016 | <strong>XTERP</strong></td>
    <td align="right">Powered By <strong>Xaria Technologies</strong></td>
  </tr>
</table>
</td>
</tr>

</table> 

</body>
</html>




