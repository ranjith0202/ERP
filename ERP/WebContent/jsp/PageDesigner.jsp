<%@ taglib prefix="Jsptemplate" uri="http://www.xariatech.com/layout"%>
<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<html>

<head>
<link rel="shortcut icon" href="<%=contextPath%><fmt:message key="imagepath" />cms-fav.ico" type="image/x-icon" />

<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>Controller.js"></script>
<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>jquery-1_7_1.js"></script>

<link rel="stylesheet" href="<%=contextPath%>/jsp/css/style.css"  type="text/css" media="screen">
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/menu.css"  type="text/css" media="screen">
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/pro_drop_1.css"  type="text/css" media="screen">
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/menu_style.css" type="text/css" media="screen, projection">
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/ddcolortabs.css" type="text/css" />  
<link rel="stylesheet" type="text/css" href="<%=contextPath%><spring:message code="stylepath"/>aqua.css">

<link href="<%=contextPath%><fmt:message key="stylepath"/>site.css" rel="stylesheet" type="text/css" />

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

<title>&nbsp;FINX&nbsp;</title>

</head>
<body onfocus="onBlurCall()" onblur="onBlurCall()">
<table width="100%" height="100%" border="0" cellspacing="0"
	cellpadding="0" align="center">
	<tr>
		<td valign="top" colspan="2"></td>
	</tr>

	<tr height="80%">
		<td bgcolor="#dcf0f9" width="100%" valign="top" colspan="2">
		<div style="vertical-align: top;"><%@ include
			file="ErrorMsg.jsp"%> <form:form
			method="post" name="PageForm" enctype="multipart/form-data"
			autocomplete="off">
			<input type="hidden" name="successNo" id="successNo"
				value="${successNo}" />
			<input type="hidden" name="methodName" id="methodName" />
			<Jsptemplate:get name="viewJsp" />
		</form:form></div>
		</td>
	</tr>
	<!-- Footer Code Begin -->
	<tr>
		<td valign="top" colspan="2">
		<table width="100%" border="0" cellspacing="0" cellpadding="5">
			<tr id="footer">
				<td align="left">&nbsp;</td>
				<td align="right">Powered By <strong>Xaria
				Technologies</strong></td>
			</tr>
		</table>
		</td>
	</tr>
	<!-- Footer Code End -->
</table>
</body>
</html>




