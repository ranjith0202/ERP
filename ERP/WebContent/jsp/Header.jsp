<%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%>
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>Controller.js"></script>
<tr>
    <td height="60" valign="top" id="topBg">    
<div id="contextURL" style="display: none;"><%=request.getContextPath()%></div>
<div id="errorImgID" style="display: none;"><img src="<%=contextPath%><spring:message code="imagepath"/>error-ico.jpg"  width="16" height="16" align="absmiddle"/></div>
   		<table width="100%" border="0" cellspacing="0" cellpadding="2">
          <tr>
            <td width="40%">&nbsp;</td>
            <td class="userDisplay">
<img alt="progress..." src="<%=contextPath%>/jsp/images/busyCursor.gif"	id="progressStatus" title="Please wait..." class="progressStatus"/>

<div><strong>${HOME_BRANCH}</strong> | <strong>${USER_NAME}</strong> | <strong> ${APP_DATE}  <span id="show_time_ID"></span></strong> 
 <a	href="javascript:submitFormURL('',null, 'logout.htm')"><img src="<%=contextPath%>/jsp/images/log-ico.gif" alt="logout" width="27" height="24" border="0" align="absmiddle" /></a>

</div>

<script type="text/javascript"> 

function getDateTime() {
	var now = new Date();
	
	
    var nowDate = new Date();
    var dd = "AM";
    var h = now.getHours();
    if (h >= 12) {
        h = h-12;
        dd = "PM";
    }

    if(h < 10) {
        h="0"+h;
    }
var m = now.getMinutes();
    if(m < 10) {
        m="0"+m;
    }
var s = now.getSeconds();
    if(s < 10) {
       s="0"+s;
    }
    
    document.getElementById('show_time_ID').innerHTML = h+":"+m+":"+s+" "+ dd;
    var t = setTimeout("getDateTime()", 1000);
}
getDateTime();

</script>

</td>
          </tr>
          <c:if test="${PWD_CHANGE_FLAG}">
          <tr>
            <td width="40%">&nbsp;</td>
            <td> 	
			
							 
			
            <div id="colorMenu">
			
			<div id="colortab" class="ddcolortabs">
                <ul>
					<li><a href="#"><span>Support</span></a></li>
                    <li><a href="#"><span>Mail</span></a></li>
                    <li><a href="#" rel="dropmenu1_a"><span>My Favorites</span></a></li>
                    <li><a href="#" rel="dropmenu2_a"><span>Help</span></a></li>	
                </ul>
            </div>

            <!--1st drop down menu -->                                                   
            <div id="dropmenu1_a" class="dropmenudiv_a">
            <c:forEach items="${favouriteMenuXML}" var="fromObj">
				  <a href="javascript:submitFormURLNew('${fromObj.moduleName}','','${fromObj.moduleUrl}','${fromObj.formId}')">${fromObj.moduleName}</a>
			</c:forEach>  
            </div>
            <!--2nd drop down menu -->                                                
            <div id="dropmenu2_a" class="dropmenudiv_a" style="width: 150px;">              
                <!--<a href="#">View Help</a>-->  </div>

			<script type="text/javascript">
            //SYNTAX: tabdropdown.init("menu_id", [integer OR "auto"])
            tabdropdown.init("colortab", 3)
            </script>
            </div>
    		</td>
          </tr>
          </c:if>
        </table>
    </td>
  </tr>
<tr>
    <td valign="top"> 
	<ul id="navigationMain"> 
		<c:forEach items="${menuXML}" var="menuObj"> 
					<li><a href="#" id="${menuObj.headerName}" class="ddmenu"> ${menuObj.headerName}</a>
					<c:choose>
						<c:when test="${menuObj.noOfCols eq 1}">
							<div class="ddmenu_1column">	
						</c:when>
						<c:otherwise>
							<div class="ddmenu_${menuObj.noOfCols}columns">	
						</c:otherwise>
					</c:choose>
									 
					<c:forEach items="${menuObj.subMenuList}" var="subMenuHeader"> 						 
					 <div id="#">
						<div class="column1">
                    		<h3>${subMenuHeader.headerName}</h3>
                    		<ul>
							<c:forEach items="${subMenuHeader.fromList}" var="fromObj">
								<li> <a href="javascript:submitFormURLNew('${fromObj.moduleName}','','${fromObj.moduleUrl}','${fromObj.formId}')">${fromObj.moduleName}</a></li>
							</c:forEach> 
							</ul>
						</div>            
				    </div>
					</c:forEach> 
					</div>
        			</li>
			</c:forEach>
	</ul>
</td>
</tr>
