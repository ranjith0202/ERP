<%@ page language="java" isErrorPage="true"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jstl/fmt_rt"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%
	String contextPath = request.getContextPath();
%>

<html>
<head>
<title>Exception Page</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<meta http-equiv="PRAGMA" content="NO-CACHE">
<link rel="stylesheet" type="text/css"
	href="<%=contextPath%>/jsp/css/popup.css">
</head>
<body>
<form method="post" name="PageForm" enctype="multipart/form-data">
<table class="tableCenter" align="center">
	<tr>
		<td>
		<div class="headText"></div>
		<table border="0" cellspacing="0" cellpadding="5" class="borderTable">
			<tr>
				<td class="formBackground" valign="top">
				<table width="100%" border="0" cellspacing="0" cellpadding="5"
					align="center">
					<tr>
						<td height="350px" style="color: white; font-weight: bold;"
							align="center">
						<div>Security breach. Your not allowed to access the
						application.</div>
						</td>
					</tr>
					<tr>
						<td align="right">
						 
						</td>
					</tr>
				</table>
				</td>
			</tr>
		</table>
		</td>
	</tr>
</table>
</form>
</body>
</html>