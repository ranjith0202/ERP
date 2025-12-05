<%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<%@ taglib prefix="Jsptemplate" uri="http://www.xariatech.com/layout"%>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link rel="shortcut icon"
	href="<%=contextPath%><fmt:message key="imagepath" />cms-fav.ico"
	type="image/x-icon" />
<link rel="stylesheet" type="text/css"
	href="<%=contextPath%><fmt:message key="stylepath"/>login-box.css">
<script type="text/javascript"
	src="<%=contextPath%><fmt:message key="jspath"/>Controller.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>CalendarValidations.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>properties/messages.properties.js"></script>
<script type='text/javascript' src='<%=contextPath%>/dwr/engine.js'></script>

<script type="text/javascript">
	
	
	addMandatoryFields('loginId'); 
	

	document.onkeydown = keyListenerLogin;

	//key detection function
	function keyListenerLogin(e) { 
		
	  if (!e) {
	      e = window.event;
	  }
	  if (e.keyCode == 13) {  
		  if(null != document.getElementById('loginBtn')) {
			  document.getElementById('loginBtn').click();
		  }
	  } 
	  
	} 

	 

    function callLogin() {
    	document.getElementById('userTempPassworderrId').innerHTML='';
    	document.getElementById('userPassword').value=document.getElementById('userTempPassword').value;
    	document.getElementById('userTempPassword').value='';    	
    	submitFormLogin('loginMethod');
    	document.getElementById('loginId').focus();
    }            	
	
</script>

<title>XT-ERP</title>
</head>
<body>

<div id="errorMsgDisplay"></div>
<div id="errorImgID" style="display: none;"><img
	src="<%=contextPath%><fmt:message key="imagepath" />errorImg.png" /></div>

<form:form method="post" name="PageForm" autocomplete="off"> 
<input type="password" name="userPassword" id="userPassword" style="display:none" />
	<!-- Login Box Code Begin -->
	<div align="center" style="padding-top: 60px;">
	<div id="login-box"><br />
	<br /> <br />
	<br /> <br />
	<br />
	<table width="80%" border="0" align="left" cellspacing="1" cellpadding="2">
		<tr>
			<td class="lable" width="40%"><spring:message code="Common.loginId" />:</td>
			<td align="left" width="24%"><form:input path="loginId" autocomplete="off"
				cssClass="form-login" size="30" maxlength="30" title="Username"  onselect="clearPass()"/>
			</td>
			<td><span class="errorMsg"   id="loginIderrId"><form:errors path="loginId"/></span></td>
		</tr>

		<tr>
			<td class="lable"><spring:message code="Common.password" />:</td>
			<td align="left"><form:password path="userTempPassword"
				autocomplete="off" cssClass="form-login" size="30" title="Password"
				maxlength="30" />  <input type="hidden"
				name="methodName" id="methodName" /> <input type="hidden"
				name="successNo" id="successNo" value="${successNo}" /></td>
			<td><span class="errorMsg"  id="userTempPassworderrId"><form:errors
				path="userTempPassword"/></span></td>
		</tr>
		<tr>
			
			<td align="center" colspan="3"><img
				src="<%=contextPath%><fmt:message key="imagepath" />login-btn.png"
				alt="Login" border="0" width="103" height="42" id="loginBtn"
				onclick="callLogin();" />

<c:set var="errMsg" value=""/>
<c:forEach items="${errorList}" var="error">
							<center><span class="errorMsg">${error}</span></center>
<c:set var="errMsg" value="${error}"/>
		</c:forEach>

</td>
		</tr>



	</table>
	</div>

	
		
	</div>
	</form:form>
	<!-- Login Box Code End -->




	<!-- Footer Code Begin -->
	<div id="footer">
	<table width="100%" border="0" cellspacing="0" cellpadding="5">
		<tr>
			<td align="left">Copyright © 2016 | <strong>XTERP</strong>
			</td>
			<td align="right">Powered By <strong>Xaria Technologies</strong></td>
		</tr>
	</table>
	</div>
	<!-- Footer Code End -->
</body>
</html>

<script type="text/javascript">
if('Invalid Password' == '${errMsg}') {
	document.getElementById('userTempPassword').focus();
} else if('Invalid User Name' == '${errMsg}') {
		document.getElementById('loginId').focus(); 
} else {
	 if(document.getElementById('loginId').value != '') {
		document.getElementById('userTempPassword').focus();
	} else {
		document.getElementById('loginId').focus();
	}
}

</script>


