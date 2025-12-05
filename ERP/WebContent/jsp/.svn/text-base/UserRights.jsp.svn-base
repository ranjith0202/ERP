<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<link href="<%=contextPath%><fmt:message key="stylepath"/>mdp.css"
	rel="stylesheet" type="text/css" />
<script type="text/javascript"
	src="<%=contextPath%><spring:message code="jspath"/>jquery.idTabs.min.js"></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/UserRightsController.js"></script>

<script type="text/javascript">

function userLookup() {
	var lookupText = document.getElementById('userName').value; 
	var lookupURL = "lookupMaster.htm?lookupName=UserMasterLookup&lookupText="+lookupText;
	openLookup(lookupURL, 'userId', 'userName');
}
function fromUserLookup() {
	var lookupText = document.getElementById('fromUserName').value; 
	var lookupURL = "lookupMaster.htm?lookupName=UserMasterLookup&lookupText="+lookupText;
	openLookup(lookupURL, 'fromUserId', 'fromUserName');
	lookupText = document.getElementById('fromUserId').value;
	
}
function toUserLookup() {
	var lookupText = document.getElementById('toUserName').value; 
	var lookupURL = "lookupMaster.htm?lookupName=UserMasterLookup&lookupText="+lookupText;
	openLookup(lookupURL, 'toUserId', 'toUserName');
	lookupText = document.getElementById('toUserId').value;
}

addMandatoryFields('userName');
function rightsType(value){
	clearAllErrorFields();
	if(value=='S'){
		showElementById('moduleWiseId');
		showElementById('screenWiseId');
		hideElementById('userWiseId');
		hideElementById('userViewBtnId');
		showElementById('screenViewBtnId');
		showElementById('userShowId');
		hideElementById('ScreenShowId');
		hideElementById('screenSaveBtnId');
		addMandatoryFields('screenId');
		document.getElementById('userName').value = "";
		//document.getElementById('moduleId').value = "";
		document.getElementById("userNameerrId").innerHTML = "";
		document.getElementById("moduleIderrId").innerHTML = "";
		addMandatoryFields('moduleId');
		removeMandatoryFields('userName');
	} else{
		addMandatoryFields('userName');
		addMandatoryFields('moduleId');
		document.getElementById("moduleIderrId").innerHTML = "";
		document.getElementById("screenIderrId").innerHTML = "";
		showElementById('moduleWiseId');
		showElementById('userWiseId');
		hideElementById('screenWiseId');
		showElementById('userViewBtnId');
		hideElementById('screenViewBtnId');
		hideElementById('userShowId');
		hideElementById('userSaveBtnId');
		showElementById('ScreenShowId');
	}
	
}
function Clonning(){

	clearAllErrorFields();
	addMandatoryFields('fromUserName');
	addMandatoryFields('toUserName');
	var size=0;
	var moduleSize='${pageContainer.modListSize}';
	for(var i=0;i<=moduleSize;i++){
		if((document.getElementById('modulesIds'+i)) !=null){
			if(document.getElementById('modulesIds'+i).checked){
			size+=1;	
		}
	}
	}
	addOneModuleReqFields(size);
	 document.getElementById("screenIderrId").innerHTML = "";
	 document.getElementById('screenId').value = "";
	
	submitForm('saveUserRightsClonning',true);
}

 // Tittle Add  delete print view  JavaScript
function addAll(value){
	 

	if(value=='S'){
	var formSize='${pageContainer.formListSize}';
	} else {
		var formSize='${pageContainer.userDtlListSize}';
	}
	
	if((document.getElementById('add').checked== true)){
		for(var i=0;i<=formSize;i++){
			if((document.getElementById('addFlagId_'+i)) !=null){
				document.getElementById('addFlagId_'+i).checked = true;
			}
		}
	} else {
		for(var i=0;i<=formSize;i++){
			if((document.getElementById('addFlagId_'+i)) !=null){
				document.getElementById('addFlagId_'+i).checked = false;
			}
		}
	}
	
}

//Tittle Add  delete print view  JavaScript
function addAllModule(){
	var moduleSize='${pageContainer.modListSize}';
	if(document.getElementById('add').checked){
		for(var i=0;i<=moduleSize;i++){
			if((document.getElementById('modulesIds'+i)) !=null){
				document.getElementById('modulesIds'+i).checked = true;
			}
		}
	} else {
		for(var i=0;i<=moduleSize;i++){
			if((document.getElementById('modulesIds'+i)) !=null){
				document.getElementById('modulesIds'+i).checked = false;
			}
		}
	}
	
}


function checkAllModule(){
	var moduleSize='${pageContainer.modListSize}';
	var size=0;

	for(var i=0;i<=moduleSize;i++){
			if((document.getElementById('modulesIds'+i)) !=null){
				if(document.getElementById('modulesIds'+i).checked){
					size +=1;	
			}
		}
	}

	if(size == moduleSize){
		document.getElementById('add').checked = true;
	} else {
		document.getElementById('add').checked = false;
	}
}


function deleteAll(value){
	
	if(value=='S'){
		var formSize='${pageContainer.formListSize}';
		} else {
			var formSize='${pageContainer.userDtlListSize}';
		}
	
	if((document.getElementById('delete').checked== true)){
		for(var i=0;i<=formSize;i++){
			if((document.getElementById('deleteFlagId_'+i)) !=null){
				document.getElementById('deleteFlagId_'+i).checked = true;
			}
		}
	} else {
		for(var i=0;i<=formSize;i++){
			if((document.getElementById('deleteFlagId_'+i)) !=null){
				document.getElementById('deleteFlagId_'+i).checked = false;
			}
		}
	}
}
function viewAll(value){
	
	if(value=='S'){
		var formSize='${pageContainer.formListSize}';
		} else {
			var formSize='${pageContainer.userDtlListSize}';
		}
	
	if((document.getElementById('view').checked== true)){
		for(var i=0;i<=formSize;i++){
			if((document.getElementById('viewFlagId_'+i)) !=null){
				document.getElementById('viewFlagId_'+i).checked = true;
			}
		}
	} else {
		for(var i=0;i<=formSize;i++){
			if((document.getElementById('viewFlagId_'+i)) !=null){
				document.getElementById('viewFlagId_'+i).checked = false;
			}
		}
	}
	
}
function updateAll(value){
	
	if(value=='S'){
		var formSize='${pageContainer.formListSize}';
		} else {
			var formSize='${pageContainer.userDtlListSize}';
		}
	
	if((document.getElementById('update').checked== true)){
		for(var i=0;i<=formSize;i++){
			if((document.getElementById('printFlagId_'+i)) !=null){
				document.getElementById('printFlagId_'+i).checked = true;
			}
		}
	} else {
		for(var i=0;i<=formSize;i++){
			if((document.getElementById('printFlagId_'+i)) !=null){
				document.getElementById('printFlagId_'+i).checked = false;
			}
		}
	}
	
}
// End

// In Grid Particular cell unchecked that time in Title wiil be Uncheck
function unCheckeAdd(value){
	
	var addInc=0;
	var addForm=0;
	if(value=='S'){
		var formSize='${pageContainer.formListSize}';
		} else {
			var formSize='${pageContainer.userDtlListSize}';
		}
	for(var i=0;i<=formSize;i++){
		
		if((document.getElementById("addFlagId_"+i)) !=null){
			addInc++;
		if(document.getElementById('addFlagId_'+i).checked){
			addForm++;
		}
		}
		}
	
	if( addInc == addForm){
		
		document.getElementById('add').checked =true;
		
	}else {
		document.getElementById('add').checked =false;
		
	}
 }
function unCheckeView(value){
	var viewInc=0;
	var viewForm=0;
	if(value=='S'){
		var formSize='${pageContainer.formListSize}';
		} else {
			var formSize='${pageContainer.userDtlListSize}';
		}
	for(var i=0;i<=formSize;i++){
		
		if((document.getElementById("viewFlagId_"+i)) !=null){
			viewInc++;
		if(document.getElementById('viewFlagId_'+i).checked){
			viewForm++;
		}
		}
		}
	
	if( viewInc == viewForm){
		
		document.getElementById('view').checked =true;
		
	}else {
		document.getElementById('view').checked =false;
		
	}
 }
function unCheckeUpdate(value){
	var updateInc=0;
	var updateForm=0;
	if(value=='S'){
		var formSize='${pageContainer.formListSize}';
		} else {
			var formSize='${pageContainer.userDtlListSize}';
		}
	for(var i=0;i<=formSize;i++){
		
		if((document.getElementById("printFlagId_"+i)) !=null){
			updateInc++;
		if(document.getElementById('printFlagId_'+i).checked){
			updateForm++;
		}
		}
		}
	
	if( updateInc == updateForm){
		
		document.getElementById('update').checked =true;
		
	}else {
		document.getElementById('update').checked =false;
		
	}
 }
function unCheckeDelete(value){
	var deleteInc=0;
	var deleteForm=0;
	if(value=='S'){
		var formSize='${pageContainer.formListSize}';
		} else {
			var formSize='${pageContainer.userDtlListSize}';
		}
	for(var i=0;i<=formSize;i++){
		
		if((document.getElementById("deleteFlagId_"+i)) !=null){
			deleteInc++;
		if(document.getElementById('deleteFlagId_'+i).checked){
			deleteForm++;
		}
		}
		}
	
	if( deleteInc == deleteForm){
		
		document.getElementById('delete').checked =true;
		
	}else {
		document.getElementById('delete').checked =false;
		
	}
 }
// End

function fetchScreenList(thisObj) {
	
	if(thisObj.value != '') {
		
		UserRightsController.getScreenList(thisObj.value,callBackMethodtest);
	}
}
function callBackMethodtest(returnData) {
	var screen=document.getElementById('screenId');
	var checkBoxSize = returnData.length;
	screen.options.length=0;
	for (i = 0; i < checkBoxSize; i++) {
		var obj = returnData[i];

		if(obj.lableValue == null) {
			obj.lableValue = "";
		}
		screen.options[i] = new Option(obj.label,obj.lableValue);
	}
	
}	

function unCheckeAll(index){
	
	
	if((document.getElementById("unCheckId_"+index).checked)){
		
		document.getElementById("addFlagId_"+index).checked =true;
		document.getElementById("viewFlagId_"+index).checked =true;
		document.getElementById("printFlagId_"+index).checked =true;
		document.getElementById("deleteFlagId_"+index).checked =true;
	} else {
		document.getElementById("addFlagId_"+index).checked =false;
		document.getElementById("viewFlagId_"+index).checked =false;
		document.getElementById("printFlagId_"+index).checked =false;
		document.getElementById("deleteFlagId_"+index).checked =false;
	}
}
</script>
<form:hidden path="userId" />
<form:hidden path="fromUserId" />
<form:hidden path="toUserId" />
<form:hidden path="userRightsId" />

<input type="hidden" name="formListSize" id="formListSizeId"
	value="${pageContainer.formListSize}" />
<input type="hidden" name="userDtlListSize"
	value="${pageContainer.userDtlListSize}" />
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">

	<tr>
		<td colspan="3">
		<div class="usual">
		<ul class="idTabs" style="padding-bottom: 15px">
			<li><a href="#Assign"><spring:message code="EmployeeScAcc.assigning" /></a></li>
			<li><a href="#Clone"><spring:message code="EmployeeScAcc.clonning" /></a></li>
		</ul>

		<div id="Assign">

		<table width="100%" border="3" cellpadding="4" cellspacing="0"
			bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
			

			<tr>
				<td class="labelBg" width="20%"><spring:message
					code="Common.type" var="otToolTip" />${otToolTip}</td>
				<td class="labelInfo" width="23%"><form:radiobutton path="userRightType"
													
													value="S" onclick="rightsType(this.value);"
													 /><spring:message
					code="EmployeeScAcc.screenWise" />
				<form:radiobutton path="userRightType"
													
													value="U" onclick="rightsType(this.value)"
													 /><spring:message
					code="EmployeeScAcc.userWise" /> 	 </td>						 
													
				<td class="errTD" ><span class="errorMsgTxt"
					id="userRightTypeerrId"> <form:errors path="userRightType"></form:errors></span></td>
			</tr>



			<tr id="userWiseId">
				<td class="labelBg" width="20%"><spring:message
					code="Common.user" var="ReferenceCodeToolTip" />${ReferenceCodeToolTip}</td>
				<td class="labelInfo" width="23%"><form:input path="userName"
					onclick="clearField();" maxlength="20" cssClass="textField"
					title="${ReferenceCodeToolTip}" /> <a href="#"
					onclick="userLookup();"><img
					src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
					<spring:message
			      code="SalesQuatation.lookuptitle" var="lookuptitleToolTip"/>
					height="19" width="19" title="${lookuptitleToolTip}" alt="Lookup"
					border="0" align="absmiddle" /></a></td>
				<td class="errTD"><span id="userNameerrId" class="errorMsgTxt"><form:errors
					path="userName"></form:errors></span></td>
			</tr>
			<tr id="moduleWiseId">
				<td class="labelBg"><spring:message code="FormMaster.module"
					var="WarehouseToolTip" />${WarehouseToolTip} <span
					class="mandatory"><spring:message code="Common.mandatory" /></span></td>
				<td class="labelInfo"><form:select path="moduleId"
					onchange="fetchScreenList(this);"
					items="${pageContainer.moduleList}" itemLabel="label"
					itemValue="lableValue" cssClass="selectField"
					title="${CurrencyToolTip}" /></td>
				<td class="errTD"><span class="errorMsgTxt" id="moduleIderrId"><form:errors
					path="moduleId"></form:errors></span></td>
			</tr>
			<tr id="screenWiseId">
				<td class="labelBg"><spring:message code="Common.screen"
					var="WarehouseToolTip" />${WarehouseToolTip} <span
					class="mandatory"><spring:message code="Common.mandatory" /></span></td>
				<td class="labelInfo"><form:select path="screenId"
					items="${pageContainer.screenList}" itemLabel="label"
					itemValue="lableValue" cssClass="selectField"
					title="${CurrencyToolTip}" /></td>
				<td class="errTD"><span class="errorMsgTxt" id="screenIderrId"><form:errors
					path="screenId"></form:errors></span></td>
			</tr>


			<tr id="userViewBtnId">
				<td>&nbsp;</td>
				<td colspan="2" align="left"><spring:message code="Button.view"
					var="saveToolTip" />

				<button type="button" class="button" name="loginButton"
					id="viewBtnId" onclick="submitForm('viewScreensMethod',true);"
					title="${saveToolTip}"><spring:message code="Button.view" /></button>
				</td>
			</tr>
			<tr id="screenViewBtnId">
				<td>&nbsp;</td>
				<td colspan="2" align="left"><spring:message code="Button.view"
					var="saveToolTip" />

				<button type="button" class="button" name="loginButton" id="viewId"
					onclick="submitForm('viewUsersMethod',true);"
					title="${saveToolTip}"><spring:message code="Button.view" /></button>
				</td>
				
				
				<c:if test="${pageContainer.showTable}">
					<tr id="ScreenShowId">
						<td colspan="3">


						<table width="60%" align="center" border="3" cellpadding="8"
							cellspacing="1" bordercolor="#000" bgcolor="#FFFFFF"
							class="tabTableBorder">
							<tr class="pageTitle">
								<td><spring:message code="Common.sno" /></td>
								<td><spring:message code="FormMaster.screenName" /></td>
								<td><spring:message code="FormMaster.add" /> <input
									type="checkbox" name="add" id="add" onclick="addAll('S');" /></td>
								<td><spring:message code="FormMaster.update" /> <input
									type="checkbox" name="update" id="update" onclick="updateAll('S');"
									onclick="updateAll();" /></td>
								<td><spring:message code="Common.delete" /> <input
									type="checkbox" name="delete" id="delete" onclick="deleteAll('S');"
									onclick="deleteAll();" /></td>
								<td><spring:message code="FormMaster.view" /> <input
									type="checkbox" name="view" id="view" onclick="viewAll('S');" />
								</td>
								<td align="center"><spring:message code="Common.select" />
								</td>
							</tr>
							<c:choose>
								<c:when
									test="${pageContainer.formList ne '[]' and pageContainer.formList ne null}">
									<c:forEach items="${pageContainer.formList}" var="formObj"
										varStatus="indexCount">

										<tr>

											<input type="hidden" id="rowHiddenId_${indexCount.index}"
												name="rowHiddenId_${indexCount.index}"
												value="${indexCount.index}" /></input>
											<input type="hidden" id="userRightsHdrId"
												name="userRightsHdrId" value="${formObj.userRightsHdrId}"></input>
											<input type="hidden" id="userRightsDtlId_${indexCount.index}"
												name="userRightsDtlId_${indexCount.index}"
												value="${formObj.userRightsDtlId}"></input>
											<input type="hidden" id="formId_${indexCount.index}"
												name="formId_${indexCount.index}" value="${formObj.formId}" />
											<input type="hidden" id="userId_${indexCount.index}"
												name="userId_${indexCount.index}" value="${formObj.userId}" />

											<td>${indexCount.count}</td>

											<td>${formObj.formName} </td>
											<td>
											
											<input type="checkbox"
												name="addFlag_${indexCount.index}"
												id="addFlagId_${indexCount.index}"
												onclick="unCheckeAdd('S');" value="1"
												<c:if test="${formObj.addFlag =='1'}">checked="true"</c:if> />



											</td>
											<td> 
												<input type="checkbox" name="printFlag_${indexCount.index}"
													id="printFlagId_${indexCount.index}" onclick="unCheckeUpdate('S');"
													 value="1"
													<c:if test="${formObj.printFlag =='1'}">checked="true"</c:if> />
										
								 </td>
											<td> 
												<input type="checkbox" name="deleteFlag_${indexCount.index}"
													id="deleteFlagId_${indexCount.index}" onclick="unCheckeDelete('S');"
													 value="1"
													<c:if test="${formObj.deleteFlag =='1'}">checked="true"</c:if> />
										
								 </td>
											<td> 
												<input type="checkbox" name="viewFlag_${indexCount.index}"
													id="viewFlagId_${indexCount.index}"
													onclick="unCheckeView('S');" value="1"
													<c:if test="${formObj.viewFlag =='1'}">checked="true"</c:if> /> 
										
								 </td>
								 			<td> 
												<input type="checkbox" name="unCheck_${indexCount.index}"
													id="unCheckId_${indexCount.index}" onclick="unCheckeAll('${indexCount.index}');"
													 <c:if test="${formObj.addFlag =='1' && formObj.printFlag =='1' && formObj.deleteFlag =='1' && formObj.viewFlag =='1'}">
													 	 checked="true"
													 </c:if> value="1" /><spring:message code="EmployeeScAcc.uncheck"/>  
													 
													
										
											 </td>
										</tr>
										
									</c:forEach>
								</c:when>
								<c:otherwise>
									<tr>
										<td colspan="6" align="center" class="errorTxt">
										<spring:message code="Common.norecord"/></td>
									</tr>
								</c:otherwise>
							</c:choose>
						</table>

						</td>
					</tr>
					<c:if
						test="${pageContainer.formList ne '[]' and pageContainer.formList ne null}">
						<tr id="screenSaveBtnId">

							<td colspan="3" align="center"><spring:message
								code="Button.save" var="saveToolTip" /> <spring:message
								code="Button.clear" var="resetToolTip" />

							<button type="button" class="button" name="loginButton"
								id="saveBtnId" onclick="submitForm('saveScreensByUser',true);"
								title="${saveToolTip}"><spring:message
								code="Button.save" /></button>

							<button type="button" class="button" name="loginButton"
								onclick="submitForm('');" title="${resetToolTip}"
								id="resetBtnId"><spring:message code="Button.clear" /></button>
							</td>
						</tr>
					</c:if>
				</c:if>
	
				<!--<jsp:include flush="true" page="UserWiseScreenAccess.jsp" />-->
		</table>

		</div>
		<div id="Clone">

		<table width="100%" border="1" cellpadding="5" cellspacing="0"
			bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">

			<tr>
				<td class="labelBg" width="20%"><spring:message
					code="EmployeeScreenAccess.fromUser" var="ReferenceCodeToolTip" />${ReferenceCodeToolTip}</td>
				<td class="labelInfo" width="23%"><form:input
					path="fromUserName" onclick="clearField();" maxlength="20"
					cssClass="textField" title="${ReferenceCodeToolTip}" /> <a href="#"
					onclick="fromUserLookup();"><img
					src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
					<spring:message
			code="SalesQuatation.lookuptitle" var="lookuptitleToolTip"/>
					height="19" width="19" title="${lookuptitleToolTip}" alt="Lookup"
					border="0" align="absmiddle" /></a></td>
				<td class="errTD"><span id="fromUserNameerrId"
					class="errorMsgTxt"><form:errors path="fromUserName"></form:errors></span></td>
			</tr>
			<tr>
				<td class="labelBg" ><spring:message
					code="EmployeeScreenAccess.toUser" var="ReferenceCodeToolTip" />${ReferenceCodeToolTip}</td>
				<td class="labelInfo" ><form:input path="toUserName"
					onclick="clearField();" maxlength="20" cssClass="textField"
					title="${ReferenceCodeToolTip}" /> <a href="#"
					onclick="toUserLookup();"><img
					src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
					<spring:message
			code="SalesQuatation.lookuptitle" var="lookuptitleToolTip"/>
					height="19" width="19" title="${lookuptitleToolTip}" alt="Lookup"
					border="0" align="absmiddle" /></a></td>
				<td class="errTD"><span id="toUserNameerrId"
					class="errorMsgTxt"><form:errors path="toUserName"></form:errors></span></td>
			</tr>
			
		<tr>
			<td class="labelBg" valign="top"  rowspan="6" ><spring:message code="FormMaster.module"/></td>
				<td><input type="checkbox" name="add" id="add" onclick="addAllModule();" />
		 	<spring:message code="Common.allModules" /><c:set var="newRow" value="1" /> 
		 	<!--<div style="max-height: 200px;overflow: auto;padding-bottom: 5px;">
		<table width="70%" border="1" cellpadding="5" cellspacing="0"
		bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder">
		 	--><c:forEach	items="${pageContainer.modList}" var="moduleObj"
					varStatus="indexCount">

					<c:if test="${newRow eq 1}">
						<tr>
						<td ><input type="checkbox"
						name="modulesIds${indexCount.index}" onclick="checkAllModule();" id="modulesIds${indexCount.index}"					
						value="${moduleObj.moduleId}" />${moduleObj.moduleName}
					</c:if>
					<td/>

					<c:set var="newRow" value="${newRow+1}" />
					<c:if test="${newRow eq 2}">
						<c:set var="newRow" value="1" />
					</c:if>
				</c:forEach></td>
				
				<c:if
					test="${pageContainer.modList ne '[]' and pageContainer.modList ne null}">
		<tr>
				<td>&nbsp;</td>
				<td colspan="2" align="left">
				 <spring:message code="Button.save" var="saveToolTip" />
			      <spring:message code="Button.clear" var="resetToolTip" />
			      
				<button type="button" class="button" name="loginButton"
							id="saveBtnId" onclick="Clonning();"
							title="${saveToolTip}"><spring:message
							code="Button.save" /></button>

				<button type="button" class="button" name="loginButton"
							onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId"><spring:message
							code="Button.clear" /></button>
			</td>
			</tr>
		  </c:if>
				</table>
				</div>
			
				
				
				
					
		</table>
	</div>
	
						
<script type="text/javascript">
	rightsType('${command.userRightType}');
	unCheckeUpdate();
	unCheckeAdd();
	unCheckeDelete();
	unCheckeView();
</script>