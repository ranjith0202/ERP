<%@ page language="java" isErrorPage="true"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jstl/fmt_rt"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%
	String contextPath = request.getContextPath();
%>


<%@page import="com.xaria.finx.common.Application"%>
<%@page import="com.xaria.finx.core.XTXEmail"%>
<%@page import="com.xaria.finx.core.XTXEmailService"%>
<%@page import="java.io.StringReader"%>
<%@page import="java.io.PrintWriter"%>
<%@page import="java.io.StringWriter"%>
<%@page import="java.util.Date"%>
<%@page import="com.xaria.finx.util.Helper"%><html>
<head>
<title>Exception Page</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<meta http-equiv="PRAGMA" content="NO-CACHE">
<link rel="stylesheet" type="text/css"
	href="<%=contextPath%><fmt:message key="stylepath"/>popup.css">

<script type="text/javascript">
function submitFormURL(operation,url) {
 document.forms["PageForm"].action=url;
 document.forms["PageForm"].submit();
}
</script>
</head>
<body>
<form method="post" name="PageForm" enctype="multipart/form-data">
<%
try {
if(Helper.getAppPropertyBoolean("EXCEPTION_AUTO_EMAIL")) {


	XTXEmail _Email = new XTXEmail();

	StringWriter errors = new StringWriter();
	exception.printStackTrace(new PrintWriter(errors));
	 

	_Email.setBodyValue(errors.toString());
	_Email.setSubject("Exception in FINX Application at: "+ new Date());
	_Email.setFromAddress("gunatesting2g@gmail.com");
	_Email.addToAddress("gunafirst@gmail.com");  



	XTXEmailService _EmailService = new  XTXEmailService(0,"smtp.gmail.com","587",Boolean.TRUE);
	_EmailService.setStartTls(Boolean.TRUE);
	_EmailService.setAuthenticate(Boolean.TRUE);
	_EmailService.setPassword("testing123$");	 
	_EmailService.sendMail(_Email);
}
} catch(Exception e) {
	e.printStackTrace();
}

HttpSession _HttpSession =  request.getSession(false);  
if(null != _HttpSession) {
	_HttpSession.invalidate();
}
//Application.userSessionMap.remove(_HttpSession.getAttribute("USER_ID"));
%>
<div class="usualDiv">
		<table width="100%" border="0" cellpadding="8" cellspacing="0">
			<tr>
				<td class="pageTitlePopup"></td>
			</tr>
			<tr class="rowColor">
				<td height="150px" style="color: white; font-weight: bold;"
					align="center">
				<div>Application error. Please verify your operation is
				completed or not.</div>
				</td>
			</tr>
			<tr class="rowColor">
				<td align="right">
				<button type="button" class="buttonPopup" name="loginButton"
					onclick="submitFormURL('','login.htm');" title="Login">Login</button>
				</td>
			</tr>
		</table>
</div>

</form>
</body>
</html>