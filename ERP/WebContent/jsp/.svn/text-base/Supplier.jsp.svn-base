<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/SupplierController.js"></script>

<script type="text/javascript">

	addMandatoryFields('supplierCode');
	addMandatoryFields('supplierName');
	addMandatoryFields('address1');
	addMandatoryFields('defaultCurrency');
	addMandatoryFields('country');
	addMandatoryFields('state');
	addNumberFields('pinCode');
	addMandatoryFields('mobileNo');
	addNumberFields('mobileNo');
	addFloatFields('creditLimit',2);
	addEmail('emailId');
	addMandatoryFields('city')
	function supplierLookup() {
		var lookupText = document.getElementById('supplierName').value;
		var lookupURL ="lookupMaster.htm?lookupName=SupplierLookup&lookupText="+lookupText+"&status=null"; 
		openLookup(lookupURL, 'supplierId', 'supplierName'); 
		lookupText = document.getElementById('supplierId').value;  
		if (lookupText != "") {
			submitForm('editSupplierMethod');
		}
	}	

	function changeState(){	
		var countryId = document.getElementById('country').value;
		SupplierController.getState(countryId,callbackMethod);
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
	
	function changeCity() {
	//	var countryId = document.getElementById('country').value;
		var stateId = document.getElementById('state').value;
		if(stateId == ''){
			document.getElementById('stateerrId').innerHTML="Requirde";
			document.getElementById('city').value="";
		}
		if(stateId != ''){
			SupplierController.getCity(stateId,callbackMethod2);
		}
	} 
	
	function callbackMethod2(returnData){
		
		var city = document.getElementById('city');
		var checkBoxSize = returnData.length;
		city.options.length=0;
		for (i = 0; i < checkBoxSize; i++) {
			
			var obj = returnData[i];
				if(obj.lableValue == null) {
					obj.lableValue='';
				}
				city.options[i] = new Option(obj.label,obj.lableValue);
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

<form:hidden path="supplierId" /> 

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%">
			<spring:message code="Supplier.code"/>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="supplierCode"	readonly="true" maxlength="10" cssClass="textField" title="Supplier Code" /> 
			<a 
			href="#" onclick="supplierLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="Supplier.lookuptitle"/>
			height="19" width="19" title="Supplier Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" width="7%">	
			<span class="errorMsgTxt" id="supplierCodeerrId"><form:errors path="supplierCode" /></span>
		</td>
		
		<td class="labelBg"  width="20%">
			<spring:message code="Supplier.name"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo" width="23%"><form:input path="supplierName" maxlength="50"
			cssClass="textField" title="Supplier Name" />
		</td>
		<td class="errTD" width="7%">
			<span class="errorMsgTxt" id="supplierNameerrId">
				<form:errors	path="supplierName" /> 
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
		<spring:message code="Common.address3"/>
		</td>
		<td class="labelInfo">
			<form:input path="address3" maxlength="30" cssClass="textField" title="Address3"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="address3errId">
				<form:errors path="address3" />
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
			itemValue="lableValue" cssClass="selectField" title="Country" onchange="changeState();"/>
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
			itemValue="lableValue" cssClass="selectField" title="State" onchange="changeCity();" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="stateerrId">
				<form:errors path="state" />
			</span>
		</td> 
		
		<td class="labelBg">
		<spring:message code="Common.city"/>
		<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
		</span>
		</td>
		<td class="labelInfo">
			<form:select path="city" items="${pageContainer.cityList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="city"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="cityerrId">
				<form:errors path="city" />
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
		
	
		<td class="labelBg"><spring:message code="Common.faxno"/></td>
		<td class="labelInfo">
			<form:input path="faxNumber" maxlength="25" cssClass="textField" title="Fax Number"/>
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
	
	<td class="labelBg"><spring:message code="Common.contactperson"/></td>
		<td class="labelInfo">
			<form:input path="contactPerson" maxlength="50" cssClass="textField" title="Contact Person" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="contactPersonerrId">
				<form:errors path="contactPerson" />
			</span>
		</td>
	</tr>
	<tr>	
		<td class="labelBg"><spring:message code="Common.cpdesign"/></td>
		<td class="labelInfo">
			<form:input path="contactPersonDesig" maxlength="50" cssClass="textField" title="Contact Person Designation" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="contactPersonDesigerrId">
				<form:errors path="contactPersonDesig" />
			</span>
		</td>
	
		<td class="labelBg"><spring:message code="Common.creditlimit"/></td>
		<td class="labelInfo">
			<form:input path="creditLimit" maxlength="6" cssClass="textField" onblur="checkNum(this)" title="Credit Limit" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="creditLimiterrId">
				<form:errors path="creditLimit" />
			</span>
		</td>
	</tr>
	<tr>	
		<td class="labelBg"><spring:message code="Common.defaultcurrency"/>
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
	
		<td class="labelBg"><spring:message code="Common.lstno"/></td>
		<td class="labelInfo">
			<form:input path="lSTNo" maxlength="25" cssClass="textField" title="LST No" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="lSTNoerrId">
				<form:errors path="lSTNo" />
			</span>
		</td>
	</tr>
	<tr>	
		<td class="labelBg"><spring:message code="Common.cstno"/></td>
		<td class="labelInfo">
			<form:input path="cSTNo" maxlength="25" cssClass="textField" title="CST No" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="cSTNoerrId">
				<form:errors path="cSTNo" />
			</span>
		</td>
	
	<td class="labelBg"><spring:message code="Common.tinno"/></td>
		<td class="labelInfo">
			<form:input path="tINNo" maxlength="25" cssClass="textField" title="TIN No" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="tINNoerrId">
				<form:errors path="tINNo" />
			</span>
		</td>
	</tr>
	<tr>	
		<td class="labelBg"><spring:message code="Common.panno"/></td>
		<td class="labelInfo">
			<form:input path="panNo" maxlength="10" cssClass="textField" title="PAN No" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="panNoerrId">
				<form:errors path="panNo" />
			</span>
		</td>
		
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
		<td class="labelInfo"  align="center" colspan="6">
			<div style="btnPlace">
				<spring:message code="Button.save" var="saveToolTip" />
					<spring:message code="Button.clear" var="resetToolTip" />
						<spring:message code="Button.view" var="viewToolTip" />
						
						<button type="button" class="button" name="loginButton" id="saveBtnId"
							onclick="submitForm('save',true);" title="${saveToolTip}">
							<spring:message	code="Button.save" />
						</button>
						
						<spring:message code="Button.clear" var="resetToolTip" />
				<button type="button" class="button" name="loginButton"
					onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
				<spring:message code="Button.reset"/>
			</button>	
			</div>
		</td>
	</tr>
</table>
</div>
<script type="text/javascript">
if('${command.supplierId}' == ''){
changeState();
}
</script>