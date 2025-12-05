<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/BranchMasterController.js"></script>


<script type="text/javascript">
	
	addMandatoryFields('branchCode');
	addMandatoryFields('branchName');
	addMandatoryFields('address1');
	addMandatoryFields('country');
	addMandatoryFields('state');
	addNumberFields('pinCode');
	addNumberFields('phoneNumber1');
	addNumberFields('faxNumber');
	addEmail('emailId');
	addMandatoryFields('companyId');
	


	function branchLookup() {
		var lookupText = document.getElementById('branchName').value;
		var companyId = document.getElementById('companyId').value;
		
		 if(companyId == '') {
				document.getElementById('companyIderrId').innerHTML = 'Required';
				return false;
			 }
		
		var lookupURL ="lookupMaster.htm?lookupName=BranchMasterLookup&lookupText="+lookupText+"&companyId=" +companyId;
		openLookup(lookupURL, 'branchId', 'branchName'); 
		lookupText = document.getElementById('branchId').value;  
		if (lookupText != "") {
			submitForm('editBranchMasterMethod');
		}
	}	
	
	function changeState(){	
		var countryId = document.getElementById('country').value;
		BranchMasterController.getState(countryId,callbackMethod);
	}

	function callbackMethod(returnData){
		
		var state = document.getElementById('state');
		var checkBoxSize = returnData.length;
		state.options.length=0;
		for (i = 0; i < checkBoxSize; i++) {
			
			var obj = returnData[i];
				if(obj.lableValue == null) {
					obj.lableValue='';
				}
				state.options[i] = new Option(obj.label,obj.lableValue);
		}
	}
	
</script>

<form:hidden path="branchId" /> 

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
	<td class="labelBg"><spring:message code="Common.company"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo">
			<form:select path="companyId" items="${pageContainer.comList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="Company" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="companyIderrId">
				<form:errors path="companyId" />
			</span>
		</td>
		<td class="labelBg" width="20%">
			<spring:message code="Branchmaster.code"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="branchCode"	maxlength="10" cssClass="textField" title="Branch Code" /> <a 
			href="#" onclick="branchLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="BranchMaster.lookuptitle"/>
			height="19" width="19" title="Branch Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" width="7%">	
			<span class="errorMsgTxt" id="branchCodeerrId"><form:errors path="branchCode" /></span>
		</td>
		
		
	</tr>

	<tr>
	<td class="labelBg"  width="20%">
			<spring:message code="BranchMaster.name"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo" width="23%"><form:input path="branchName" maxlength="50"
			cssClass="textField" title="Branch Name" />
		</td>
		<td class="errTD" width="7%">
			<span class="errorMsgTxt" id="branchNameerrId">
				<form:errors	path="branchName" /> 
			</span>
		</td>
		<td class="labelBg"><spring:message code="Common.address1"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo">
			<form:input path="address1" maxlength="50" cssClass="textField" title="Address1" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="address1errId">
				<form:errors path="address1" />
		    </span>
	   </td>
	
		
	</tr>
	<tr>
	<td class="labelBg"><spring:message code="Common.address2"/></td>
		<td class="labelInfo">
			<form:input path="address2" maxlength="50" cssClass="textField" title="Address2"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="add2errId">
				<form:errors path="address2" /> 
			</span>
		</td>
	<td class="labelBg">
		<spring:message code="Common.city"/>
		</td>
		<td class="labelInfo">
			<form:input path="city" maxlength="50" cssClass="textField" title="City"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="cityerrId">
				<form:errors path="city" />
			</span>
		</td>
		
	</tr>

	<tr>
	<td class="labelBg">
		<spring:message code="Common.country"/>
		<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
		</span>
		</td>
		<td class="labelInfo">
			<form:select path="country"	items="${pageContainer.countryList}" itemLabel="label"	itemValue="lableValue"
			 cssClass="selectField" title="Country Name" onchange="changeState();"/>
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="countryerrId">
				<form:errors path="country" />
			</span>
		</td>
		<td class="labelBg">
		<spring:message code="Common.state"/>
		<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
		</span>
		</td>
		<td class="labelInfo">
			<form:select path="state" items="${pageContainer.stateList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="State"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="stateerrId">
				<form:errors path="state" />
			</span>
		</td> 
		
		
	</tr>
	<tr>
	<td class="labelBg">
		<spring:message code="Common.pincode"/>
		</td>
		<td class="labelInfo">
			<form:input path="pinCode" maxlength="6" cssClass="textField" title="Pin Code"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="pinCodeerrId">
				<form:errors path="pinCode" />
			</span>
		</td>
		<td class="labelBg"><spring:message code="Common.phone1"/>
		</td>
		<td class="labelInfo">
			<form:input path="phoneNumber1" maxlength="15" cssClass="textField" title="Phone Number 1"  />
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="phoneNumber1errId">
				<form:errors path="phoneNumber1" />
			</span>
		</td>
		
		
	</tr>
	<tr>
	<td class="labelBg"><spring:message code="Common.phone2"/>
		</td>
		<td class="labelInfo">
			<form:input path="phoneNumber2" maxlength="15" cssClass="textField" title="Phone Number 2"  />
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="phoneNumber2errId">
				<form:errors path="phoneNumber2" />
			</span>
		</td>
		
		<td class="labelBg"><spring:message code="Common.faxno"/></td>
		<td class="labelInfo">
			<form:input path="faxNumber" maxlength="20" cssClass="textField" title="Fax Number"/>
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="faxNumbererrId">
				<form:errors path="faxNumber" />
			</span>
		</td>
	
	
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.emailid"/></td>
		<td class="labelInfo">
			<form:input path="emailId" maxlength="50" cssClass="textField" title="Email Id" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="emailIderrId">
				<form:errors path="emailId" />
			</span>
		</td>
		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td class="labelInfo">
			<form:radiobuttons path="status" items="${pageContainer.statusList}" itemLabel="label"
			itemValue="value" title="Branch Status" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="statuserrId"> 
		    	<form:errors path="status"/>
		    </span>
		</td>

  
    </tr>
	
	
	<tr>
		<td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<spring:message code="Button.save" var="saveToolTip" />	
			<button type="button" class="button" name="loginButton" id="saveBtnId"
					onclick="submitForm('save',true);" title="${saveToolTip}">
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
if('${command.branchId}' == ''){
changeState();
}
</script>