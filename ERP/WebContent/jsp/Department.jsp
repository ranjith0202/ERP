 <%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%>

<script type="text/javascript">

addMandatoryFields('departmentCode');
addMandatoryFields('departmentName');

function departLookup() {
	var lookupText = document.getElementById('departmentName').value;
	var lookupURL ="lookupMaster.htm?lookupName=DepartmentLookup&lookupText="+lookupText+"&status=null"; 
	openLookup(lookupURL, 'deptId', 'departmentName'); 
	lookupText = document.getElementById('deptId').value;  
	if (lookupText != "") {
		submitForm('editDepartMasterMethod');
	}
}

var isAutoGen='${pageContainer.isAutoGen}';
if(isAutoGen == 'false'){
    isAutoGen=false;
}else{
	isAutoGen=true;
}

function save() {
	
	clearAllErrorFields();
	clearAllErrorMessage();
	
	//addMandatoryFields('poNo');
	

	if(isAutoGen){
    	if(!clearFlag && document.getElementById('deptId').value ==''){
			addTransNoFields('departmentCode');
			
		}
	} else {
		addMandatoryFields('departmentCode');
	}
	submitForm('save',true);
}



</script>

<form:hidden path="deptId"/>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>				
		<td class="labelBg" width="20%">
			  <spring:message code="Dept.Code" />
              <span class="mandatory"><spring:message code="Common.mandatory"/></span>
		</td>				
		<td class="labelInfo" width="23%">
				<form:input path="departmentCode" maxlength="20" 
				   cssClass="textField" title="Department Code" readonly="true" /> 
				    <a href="#" onclick="departLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="BankMaster.lookuptitle"/>
			height="19" width="19" title="Department Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
			
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="departmentCodeerrId"><form:errors path="departmentCode"/></span>
		</td>
	</tr>
			  
	<tr>				
		<td class="labelBg">
			<spring:message code="Dept.Name" />
            <span class="mandatory"> <spring:message code="Common.mandatory"/></span>			
		</td>
		<td class="labelInfo">
			<form:input path="departmentName" maxlength="50" cssClass="textField" title="Department Name"/>
			
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="departmentNameerrId"><form:errors path="departmentName"/></span>
		</td>
	</tr>		 
			 
	<tr>
		<td class="labelBg">
			<spring:message	code="Common.status"/>
		</td>
		<td class="labelInfo">
			<form:radiobuttons path="status"
				items="${pageContainer.statusList}" itemLabel="label"
				itemValue="value" title="Status"/>
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="statuserrId"><form:errors path="status"></form:errors></span>
		</td>
	</tr>
			 
	<tr>
		<td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<spring:message code="Button.save" var="saveToolTip" />	
			<button type="button" class="button" name="loginButton" id="saveBtnId"
					onclick="save();" title="${saveToolTip}">
				<spring:message code="Button.save"/>
			</button>	
	
	 		<spring:message code="Button.clear" var="resetToolTip" />
			<button type="button" class="button" name="loginButton"
					onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
				<spring:message code="Button.reset"/>
			</button>
		</td>
	</tr>	
</table>
</div>
<script type="text/javascript">
var clearFlag=false;
function clearField(){
	if(clearFlag){
		document.getElementById('departmentCode').value='';
	}
	clearFlag=false;
}


if('${command.deptId}' != ''){
	document.getElementById('departmentCode').readOnly=true;
	clearFlag=false;
} else {
	 clearFlag='${pageContainer.isAutoGen}';
}
</script>
