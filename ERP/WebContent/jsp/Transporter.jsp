<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/TransporterController.js"></script>
<script type="text/javascript">
	
	addMandatoryFields('transporterCode');
	addMandatoryFields('transporterName');
	addMandatoryFields('address1');
	addMandatoryFields('defaultCurrency');
	addMandatoryFields('country');
	addMandatoryFields('state');
	addFloatFields('creditLimit',2);
	addNumberFields('pinCode');
	addEmail('emailId');
	addMandatoryFields('mobileNo');
	addNumberFields('mobileNo');

	function transporterLookup() {
		var lookupText = document.getElementById('transporterName').value;
		var lookupURL ="lookupMaster.htm?lookupName=TransporterLookup&lookupText="+lookupText+"&status=null"; 
		openLookup(lookupURL, 'transporterId', 'transporterName'); 
		lookupText = document.getElementById('transporterId').value;  
		if (lookupText != "") {
			submitForm('editTransporterMethod');
		}
	}	
	
	function changeState(){	
		var countryId = document.getElementById('country').value;
		TransporterController.getState(countryId,callbackMethod);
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
	
	function checkNum(thisObj){
		var cl = document.getElementById('creditLimit').value;
		var flag=isFloatValue(cl);
		if(!flag){
			document.getElementById('creditLimiterrId').innerHTML="Invalid Format";
			document.getElementById('creditLimit').value="0";
		}else{
			document.getElementById('creditLimiterrId').innerHTML="";
		}
		
	}
	
</script>

<form:hidden path="transporterId" /> 

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%">
			<spring:message code="Transporter.code"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="transporterCode"	maxlength="10" cssClass="textField" title="Transporter Code" /> 
			<a 
			href="#" onclick="transporterLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="Transporter.title"/>
			height="19" width="19" title="Transporter Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" width="7%">	
			<span class="errorMsgTxt" id="transporterCodeerrId"><form:errors path="transporterCode" /></span>
		</td>
		
		<td class="labelBg"  width="20%">
			<spring:message code="Transporter.name"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo" width="23%"><form:input path="transporterName" maxlength="50"
			cssClass="textField" title="Transporter Name" />
		</td>
		<td class="errTD" width="7%">
			<span class="errorMsgTxt" id="transporterNameerrId">
				<form:errors	path="transporterName" /> 
			</span>
		</td>
	</tr>

	<tr>
		<td class="labelBg"><spring:message code="Common.address1"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo">
			<form:input path="address1" maxlength="100" cssClass="textField" title="Address1" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="address1errId">
				<form:errors path="address1" />
		    </span>
	   </td>
	
		<td class="labelBg"><spring:message code="Common.address2"/></td>
		<td class="labelInfo">
			<form:input path="address2" maxlength="100" cssClass="textField" title="Address2"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="add2errId">
				<form:errors path="address2" /> 
			</span>
		</td>
	</tr>
	<tr>
	<td class="labelBg">
		<spring:message code="Common.city"/>
		</td>
		<td class="labelInfo">
			<form:input path="city" maxlength="25" cssClass="textField" title="City"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="cityerrId">
				<form:errors path="city" />
			</span>
		</td>
		
		<td class="labelBg">
		<spring:message code="Common.country"/>
		<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
		</span>
		</td>
		<td class="labelInfo">
			<form:select path="country" items="${pageContainer.countryList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="Country" onchange="changeState();" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="countryerrId">
				<form:errors path="country" />
			</span>
		</td>
	</tr>

	<tr>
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
	</tr>
	<tr>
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
		
		<td class="labelBg"><spring:message code="Common.mobileNo"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo">
			<form:input path="mobileNo" maxlength="11" cssClass="textField" title="Mobile Number"  />
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="mobileNoerrId">
				<form:errors path="mobileNo" />
			</span>
		</td>
		
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.faxno"/></td>
		<td class="labelInfo">
			<form:input path="faxNumber" maxlength="25" cssClass="textField" title="Fax Number"/>
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="faxNumbererrId">
				<form:errors path="faxNumber" />
			</span>
		</td>
	
		<td class="labelBg"><spring:message code="Common.emailid"/></td>
		<td class="labelInfo">
			<form:input path="emailId" maxlength="50" cssClass="textField" title="Email Id" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="emailIderrId">
				<form:errors path="emailId" />
			</span>
		</td>
	</tr>
	<tr>
	<td class="labelBg"><spring:message code="Common.contactperson"/></td>
		<td class="labelInfo">
			<form:input path="contactPerson" maxlength="50" cssClass="textField" title="Contact Person" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="contactPersonerrId">
				<form:errors path="contactPerson" />
			</span>
		</td>
		
		<td class="labelBg"><spring:message code="Common.cpdesign"/></td>
		<td class="labelInfo">
			<form:input path="contactPersonDesig" maxlength="50" cssClass="textField" title="Contact Person Designation" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="contactPersonDesigerrId">
				<form:errors path="contactPersonDesig" />
			</span>
		</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.creditlimit"/></td>
		<td class="labelInfo">
			<form:input path="creditLimit" maxlength="6" cssClass="textField" onblur="checkNum(this);" title="Credit Limit" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="creditLimiterrId">
				<form:errors path="creditLimit" />
			</span>
		</td>
		
	<td class="labelBg"><spring:message code="Company.currency"/>
	<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
		</span>
	</td>
		<td class="labelInfo">
			<form:select path="defaultCurrency" items="${pageContainer.defList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="Default Currency" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="defaultCurrencyerrId">
				<form:errors path="defaultCurrency" />
			</span>
		</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.lstno"/></td>
		<td class="labelInfo">
			<form:input path="lSTNo" maxlength="25" cssClass="textField" title="LST No" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="lSTNoerrId">
				<form:errors path="lSTNo" />
			</span>
		</td>
		
		<td class="labelBg"><spring:message code="Common.cstno"/></td>
		<td class="labelInfo">
			<form:input path="cSTNo" maxlength="25" cssClass="textField" title="CST No"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="cSTNoerrId">
				<form:errors path="cSTNo" />
			</span>
		</td>  
	</tr>
	<tr>
	<td class="labelBg"><spring:message code="Common.tinno"/></td>
		<td class="labelInfo">
			<form:input path="tINNo" maxlength="25" cssClass="textField" title="TIN No" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="tINNoerrId">
				<form:errors path="tINNo" />
			</span>
		</td>
		
		<td class="labelBg"><spring:message code="Common.panno"/></td>
		<td class="labelInfo">
			<form:input path="panNo" maxlength="25" cssClass="textField" title="PAN No" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="panNoerrId">
				<form:errors path="panNo" />
			</span>
		</td>
		
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td class="labelInfo"  colspan="4">
			<form:radiobuttons path="status" items="${pageContainer.statusList}" itemLabel="label"
			itemValue="value" title="Status" />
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
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	
</table>
</div>
<script type="text/javascript">
if('${command.transporterId}' == ''){
changeState();
}
</script>