<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<%@ taglib prefix="Jsptemplate" uri="http://www.xariatech.com/layout"%>
<Jsptemplate:insert template="PageDesignerHome.jsp">
<Jsptemplate:put name="headerJsp" content="Header.jsp"></Jsptemplate:put> 
<Jsptemplate:put name="errorJsp" content="ErrorMsg.jsp"></Jsptemplate:put>
<Jsptemplate:put name="viewJsp" content="${viewJsp}"></Jsptemplate:put> 
</Jsptemplate:insert>
