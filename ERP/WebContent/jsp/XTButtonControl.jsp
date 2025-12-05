<%@ include file="include.jsp"%>
<c:set var="rightsObj" value="${pageContainer.rightsBean}"></c:set>
<div style="btnPlace">
	<spring:message code="Button.save" var="saveToolTip" />
	<spring:message code="Button.clear" var="resetToolTip" />
	<c:if test="${rightsObj.addRights}">
		<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="submitForm('save',true);" title="${saveToolTip}">
			<spring:message code="Button.save"/>
		</button>
	</c:if>
	
	<c:if test="${rightsObj.viewRights}">
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
			<spring:message code="Button.view"/>
		</button>
	</c:if>
	
	<c:if test="${rightsObj.deleteRights}">
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
			<spring:message code="Button.delete"/>
		</button>
	</c:if>
	
	<c:if test="${rightsObj.printRights}">
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
			<spring:message code="Button.print"/>
		</button>
	</c:if>
	
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
			<spring:message code="Button.clear"/>
		</button>
	
</div>