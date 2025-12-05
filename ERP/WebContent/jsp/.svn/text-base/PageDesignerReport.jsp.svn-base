<%@ taglib prefix="Jsptemplate" uri="http://www.xariatech.com/layout"%>
<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
String userLang = (String) request.getSession().getAttribute("USER_LANG");
%>
<html>
<head>
<script type="text/javascript"	src="<%=contextPath%><fmt:message key="jspath"/>jquery-1_7_1.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>Controller.js"></script>
<link rel="stylesheet" type="text/css"
	href="<%=contextPath%><fmt:message key="stylepath"/>print.css">
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/popup.css"  type="text/css" media="screen">
<link rel="shortcut icon" href="<%=contextPath%><fmt:message key="imagepath" />cms-fav.ico"	type="image/x-icon" />	
<title>&nbsp;FINX&nbsp;</title>
</head>
<body>

<table width="100%" height="100%" cellspacing="0" cellpadding="0"
	border="0">

	<tr valign="top"> 
		<td colspan="2">
		<form:form method="post" name="PageForm" enctype="multipart/form-data"
					autocomplete="off">
		<input type="hidden" name="successNo" id="successNo"
						value="${successNo}" />
					<input type="hidden" name="methodName" id="methodName" />
					<input type="hidden" name="formName" id="formName" />
					<input type="hidden" name="formId" id="formId" />
		<Jsptemplate:get name="viewJsp" />
		</form:form>
</td>
	</tr>
</table>

</body>
</html>


