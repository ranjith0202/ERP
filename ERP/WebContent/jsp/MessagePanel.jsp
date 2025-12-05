<%@ include file="include.jsp" %>
<div id="errPanel" class="errorTxt" align="center">
	<c:forEach items="${errorList}" var="error">
		<span>${error}</span>
		<br />
	</c:forEach>
</div>

