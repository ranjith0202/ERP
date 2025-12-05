<%@ include file="include.jsp"%>
<c:set var="rightsObj" value="${pageContainer.rightsBean}"></c:set>
<div style="btnPlace">
	<spring:message code="Button.save" var="saveToolTip" />
	<spring:message code="Button.clear" var="resetToolTip" />
	
		<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="submitForm('save',true);" title="${saveToolTip}">
			<spring:message code="Button.save"/>
		</button>
	
 
	<button type="button" class="button" name="loginButton"
			onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
		<spring:message code="Button.reset"/>
	</button>
	
</div>