<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>


<script type="text/javascript">

function roleMasterLookup(){
var lookupText=document.getElementById('roleCode').value;
var lookupURL="lookupMaster.htm?lookupName=RoleMasterLookup&lookupText="+lookupText;
openLookup(lookupURL,'roleId','');
lookupText=document.getElementById('roleId').value;

if(lookupText!="")
		{
		submitForm('editRoleMasterMethod');
		}
}

function saveRoll(){
	clearAllErrorFields();
	addMandatoryFields('roleCode');
	addMandatoryFields('roleDesc');
	
	var selectFlag=true;
	
	for(var i=1;i<=size;i++){
		if(document.getElementById('screenName'+i).checked){
			selectFlag=false;
		}
	}
	
	if(selectFlag){
		 showCustomErrorMsg('Role_Screen');
		 return false;
	}
	submitForm('save',true);
}
function selectAll() {
	
	if(document.getElementById('checkAll').checked){
		for(var i=1;i<=size;i++){
			document.getElementById('screenName'+i).checked = true;
		}
	} else {
		for(var i=1;i<=size;i++){
			document.getElementById('screenName'+i).checked = false;
		}
	}
}



function chekedAll(){
	var j=0;
	for(var i=1;i<=size;i++){
		if(document.getElementById('screenName'+i).checked){
			j++;
		}
	}
	if(size == j){
		document.getElementById('checkAll').checked =true;
	}else {
		document.getElementById('checkAll').checked =false;
	}
}

size='${pageContainer.screenListNewSize}';

</script>



<form:hidden path="roleId" />
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
		<tr>
			<td class="labelBg" ><spring:message code="Role.code" /> <span
				class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo" colspan="2"><form:input path="roleCode" maxlength="20"
					cssClass="textField" title="Role Code" /> <a href="#"
				onclick="roleMasterLookup();"><img
					src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
					<spring:message code="User.lookup" var="lookupToolTip"></spring:message>
					height="19" width="19" alt="Lookup" title="${lookupToolTip}"
					border="0" align="absmiddle" /></a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<span class="errorMsgTxt" id="roleCodeerrId">
					<form:errors path="roleCode"></form:errors>
			</span></td>
			
		</tr>
		<tr>
				<td class="labelBg"><spring:message	code="Role.Description" />
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
				<td class="labelInfo" colspan="2"><form:input path="roleDesc" maxlength="45"
					cssClass="textField" title="Role Description" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					&nbsp;&nbsp;&nbsp;&nbsp;
				<span class="errorMsgTxt" id="roleDescerrId"><form:errors
					path="roleDesc"></form:errors></span></td>
			</tr>
			<TR >

				<td class="labelBg"><spring:message code="Common.status" /></td>
				<td class="labelInfo" colspan="2"><form:radiobuttons path="roleStatus"
					items="${pageContainer.statusList}" itemLabel="label"
				itemValue="value" title="Status" />
				<span class="errorMsgTxt" id="roleStatuserrId"
					> <form:errors path="roleStatus"></form:errors></span></td>
			</TR>
			
			<tr>
			<td class="labelBg" valign="top">
				<spring:message code="Common.screens" />
			</td>
			<td>
			<table width="100%" border="0" cellpadding="8" cellspacing="0"
				align="center" class="tabTableGridBorder">
				<tr class="rowTwo">
					<td class="secHead" colspan="4"><input Type="Checkbox" name="checkAll"
						id="checkAll" onclick="selectAll();" > All</td>
				</tr>
				<c:choose>
					<c:when
						test="${pageContainer.screenListNew ne '[]' and pageContainer.screenListNew ne null}">
						
						<c:set var="newRow" value="1"/>
						
						<c:forEach items="${pageContainer.screenListNew}" var="stdObj"
							varStatus="indexCount">
							
							<c:if test="${newRow eq 1}">
								<tr class="labelInfo">
							</c:if>
								<td class="labelInfo" width="10%"><input Type="Checkbox" name="screenName" onclick="chekedAll();"
									id="screenName${indexCount.count}" value="${stdObj.lableValue}"
									<c:if test="${stdObj.isTrue}">checked="checked"</c:if> /></td>
								<td class="labelInfo">${stdObj.label}</td>
								
							<c:set var="newRow" value="${newRow+1}" />
								
							<c:if test="${newRow eq 3}">
							 </tr>
							<c:set var="newRow" value="1" />
							</c:if>
						</c:forEach>
					</c:when>
				</c:choose>
			
</table>
</td>
<td  class="errTD"></td>
</tr>


<tr >
					
					<td align="center" colspan="3">
					<button type="button" class="button" name="loginButton"
						id="saveBtnId" onclick="saveRoll();" title="Save "><spring:message
						code="Button.save" /></button>

					<button type="button" class="button" name="loginButton"
						onclick="submitForm('');" title="Reset" id="resetBtnId"><spring:message
						code="Button.reset" /></button>
					</td>
				</tr>
</table>
</div>
		
<script type="text/javascript">
chekedAll();
</script>