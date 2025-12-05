<%@ taglib prefix="fmt" uri="http://java.sun.com/jstl/fmt_rt"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%
	String contextPath = request.getContextPath();
%>

<html>
<head>

<script type="text/javascript"	src="<%=contextPath%><fmt:message key="jspath"/>jquery-flexi.js"></script> 
<link rel="stylesheet" type="text/css" href="<%=contextPath%><fmt:message key="stylepath"/>/flexigrid/flexigrid.css" />
<script type="text/javascript" src="<%=contextPath%><fmt:message key="jspath"/>flexigrid.js"></script>

<%= request.getAttribute("pageCodescript") %>

 <SCRIPT type=text/javascript charset=utf-8>


function test(com, grid) {
	if (com == 'Delete') {
		
		if( $('.trSelected',grid).length>0){
		if(confirm('Delete ' + jQuery('.trSelected', grid).length + ' items?')){
			 var  id ="";
		     for(var i=0;i<jQuery('.trSelected',grid).length;i++){
		        id += "id="+jQuery('.trSelected',grid).find("td:first").eq(i).text()+"&";
		      }
		alert(id)
		      window.location.href="employeeSetUp.do?dispatch=delete&id="+id+"date="+new Date().getTime(); 
		}
		}else {
			alert('Select Item to delete');
			}
	} else if (com == 'Add') {
		window.location.href="employeeSetUp.do?dispatch=setUpForInsertOrUpdate";   
	}
}

function procMe(celDiv,companyId) { 
    $(celDiv).click( function(){ 
       var id = $(this).parent().siblings().children().html();
       var name = $(this).parent().siblings().next().children().html();
       var code = $(this).parent().siblings().next().next().children().html();
      // var code = $(this).parent().siblings().next().children().html();
       var lookupObj = new Object();
		lookupObj.idValue = id; //document.getElementById('masterObjId' + selectedId).value;
		lookupObj.idTextValue = name;
		lookupObj.idTextCode = code; //document
				//.getElementById('masterObjTextValue' + selectedId).value;
		window.returnValue = lookupObj;
		self.close();
	}) 
  //process rowData here 
} 
</SCRIPT>
</head>
<body>

<div id="flex1" ></div>
 

</body>
</html>


