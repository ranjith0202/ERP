<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>

<script type="text/javascript">

clearAllErrorFields();
addMandatoryFields('relationshipName');

function saveRelationship(){
	submitForm('saveRelationMaster',true);
}

function relationshipLookup() {
	var lookupText = document.getElementById('relationshipName').value;
	var lookupURL = "lookupMaster.htm?lookupName=RelationshipMasterLookup&lookupText="+lookupText; 
	openLookup(lookupURL, 'relationshipId', 'relationshipName'); 
	lookupText = document.getElementById('relationshipId').value;  
	if (lookupText != "") {
		submitForm('editRelationShip');		
	}
}

</script>

<form:hidden path="relationshipId"/>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">	
	<tr>
		<td class="labelBg" width="20%"><spring:message code="Relation.name"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo" width="23%"><form:input path="relationshipName"	maxlength="20"
			 cssClass="textField" title="Relationship Name"/> 
			 <a href="#" onclick="relationshipLookup();">
			 <img src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
			 <spring:message code="Relation.lookuptitle"/> height="19" width="19" 
			 title="Relationship Lookup" alt="Lookup"	border="0" align="absmiddle" /></a></td>
		<td class="errTD"><span class="errorMsgTxt" id="relationshipNameerrId">
			<form:errors path="relationshipName" /></span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td class="labelInfo"><form:radiobuttons path="status" items="${pageContainer.statusList}" 
			itemLabel="label" itemValue="value" title="Status" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="statuserrId">
		    <form:errors path="status"/></span></td>
    </tr>	
	<tr>
		<td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="saveRelationship();" title="Save">
			<spring:message code="Button.save"/>
		    </button>
		    <button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="clear" id="resetBtnId">
			<spring:message code="Button.clear"/>
		    </button>		
		</td>
	</tr>
 </table>
</div>