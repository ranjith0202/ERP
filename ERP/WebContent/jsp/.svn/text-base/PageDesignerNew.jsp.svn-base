<%@ taglib prefix="Jsptemplate" uri="http://www.xariatech.com/layout"%>
<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<html>
<link rel="stylesheet" type="text/css"
	href="<%=contextPath%><fmt:message key="stylepath"/>print.css">

<link rel="shortcut icon" href="<%=contextPath%><fmt:message key="imagepath" />cms-fav.ico" type="image/x-icon" />

<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>Controller.js"></script>
<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>jquery-1_7_1.js"></script>

<link rel="stylesheet" href="<%=contextPath%>/jsp/css/popupnew.css"  type="text/css" media="screen">


<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>jquery.idTabs.min.js"></script>

<script type='text/javascript' src='<%=contextPath%>/dwr/engine.js'></script>

<link rel="stylesheet" type="text/css" href="<%=contextPath%><fmt:message key="stylepath"/>dcmegamenu.css">
<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>jquery.hoverIntent.minified.js"></script>
<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>jquery.dcmegamenu.1.3.3.js"></script>

<link rel="stylesheet" type="text/css" href="<%=contextPath%><fmt:message key="stylepath"/>skins/green.css">

<link rel="stylesheet" type="text/css" href="<%=contextPath%><fmt:message key="stylepath"/>aqua.css">
<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>utils.js"></script>
<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>calendar.js"></script>
<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>calendar-setup.js"></script>
<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>calendar-en.js"></script>

<link rel="stylesheet" type="text/css"
	href="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.css">
<script type="text/javascript"
	src="<%=contextPath%><spring:message code="paginationpath"/>jquery-latest.js"></script>
<script type="text/javascript"
	src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.js"></script>
<script type="text/javascript"
	src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.js"></script>

<head>
<title>&nbsp;FINX&nbsp;</title>

</head>
<div id="contextURL" style="display: none;"><%=request.getContextPath()%></div>
<body>
<table width="100%" height="100%" border="0" cellspacing="0"
	cellpadding="0" align="center">
	

	<tr height="80%">
		<td bgcolor="#dcf0f9" width="100%" valign="top" colspan="2">
		<div style="vertical-align: top;"><%@ include
			file="PopUpErrorMsg.jsp"%> <form:form
			method="post" name="PageForm" enctype="multipart/form-data"
			autocomplete="off">
			<input type="hidden" name="successNo" id="successNo"
				value="${successNo}" />
			<input type="hidden" name="methodName" id="methodName" />
			<Jsptemplate:get name="viewJsp" />
		</form:form></div>
		</td>
	</tr>
	
</table>
</body>
</html>




