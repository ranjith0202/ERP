<%@ include file="include.jsp"%>
<%String contextPathNew = request.getContextPath();%>
<div>
   	<table width="100%" border="0">
	<tr>
	<td><b>
<marquee behavior="scroll" scrollamount="5" >
<script language="JavaScript1.2">
var path = '<%=contextPathNew%>';
var message = "${pageContainer.broadCast}";
var neonbasecolor="#CC6600";
var neontextcolor="#FFCC33";
var neontextcolor2="#CC9933";
var flashspeed=50;						// speed of flashing in milliseconds
var flashingletters=6;						// number of letters flashing in neontextcolor
var flashingletters2=3;			// number of letters flashing in neontextcolor2 (0 to disable)
var flashpause=0;
///No need to edit below this line/////

var n=0
if (document.all||document.getElementById){
	document.write('<font color="'+neonbasecolor+'">')
for (m=0;message.length > m;m++)
document.write('<span class="broadcastMessageStyle" id="neonlight'+m+'">'+message.charAt(m)+'</span>')
document.write('</font>')
}
else
document.write(message)

function crossref(number){
var crossobj=document.all? eval("document.all.neonlight"+number) : document.getElementById("neonlight"+number)
return crossobj
}

function neon(){

//Change all letters to base color
if (n==0){
for (m=0;message.length>m;m++)
crossref(m).style.color=neonbasecolor
}

//cycle through and change individual letters to neon color
if(crossref(n)!=null)
crossref(n).style.color=neontextcolor

if (n>flashingletters-1) crossref(n-flashingletters).style.color=neontextcolor2 
if (n>(flashingletters+flashingletters2)-1) crossref(n-flashingletters-flashingletters2).style.color=neonbasecolor


if (message.length-1 > n )
n++
else{
n=0
clearInterval(flashing)
setTimeout("beginneon()",flashpause)
return
}
}

function beginneon(){
if (document.all||document.getElementById)
flashing=setInterval("neon()",flashspeed)
}
beginneon() 
 
</script></marquee></b>
</td>
	</tr>
	<tr>
		<td class="errorMsgHeader">
		<div id="errorMsgDisplay" >		
		<c:if test="${pageError}">
			<c:forEach items="${errorList}" var="error">
				<div align="center"><img src="<%=contextPathNew%><fmt:message key="imagepath" />error-ico.jpg"  width="16" height="16" align="absmiddle" />&nbsp; ${error}</div>
			</c:forEach>
		</c:if> 
		<c:if test="${!pageError && pageContainer.successMsg ne null}">
			<div class="errorMsgDisplay">
			<span class="successMsg"><img src="<%=contextPathNew%><fmt:message key="imagepath" />successImg.gif" />&nbsp; ${pageContainer.successMsg}</span></div>
		</c:if></div>
		</td>		
	</tr>
</table>
</div>
