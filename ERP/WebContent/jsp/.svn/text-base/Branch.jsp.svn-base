<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function saveBranch() {
	clearAllErrorFields();
	addMandatoryFields('branchCode');
	addMandatoryFields('branchName');
	addMandatoryFields('address1');
	addMandatoryFields('smsoBranchCode');
	addMandatoryFields('pinCode');
	addMandatoryFields('phoneNumber');
	addEmail('emailId');
	submitForm('save',true);
 }

function branchLookup() {
	var lookupText = document.getElementById('branchCode').value;
	var lookupURL = "lookupMaster.htm?lookupName=BranchLookup&lookupText="+lookupText+"&status=null"; 
	openLookup(lookupURL, 'branchId', 'branchCode'); 
	lookupText = document.getElementById('branchId').value;  
	if (lookupText != "") {
		submitForm('editBranchMethod');		
	}
}	

</script>

<form:hidden path="branchId" /> 
<form:hidden path="accBranchCode" /> 

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%">
			<spring:message code="Branch.code"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="branchCode"	maxlength="20" cssClass="textField" title="Branch Code" /> <a 
			href="#" onclick="branchLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="BranchMaster.lookuptitle"/>
			height="19" width="19" title="Branch Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD">	
			<span class="errorMsgTxt" id="branchCodeerrId"><form:errors path="branchCode" /></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg" >
			<spring:message code="BranchMaster.name"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo"><form:input path="branchName" maxlength="50"
			cssClass="textField" title="Branch Name" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="branchNameerrId">
				<form:errors	path="branchName" /> 
			</span>
		</td>
	</tr>
	<tr>
		<td class="labelBg" >
			<spring:message code="BranchShort.name"/>
			<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo"><form:input path="smsoBranchCode" maxlength="10"
			cssClass="textField" title="Branch Short Code" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="smsoBranchCodeerrId">
				<form:errors path="smsoBranchCode" /> 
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
	</tr>
    <tr>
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
		<td class="labelBg"><spring:message code="Common.address3"/></td>
		<td class="labelInfo">
			<form:input path="address3" maxlength="100" cssClass="textField" title="Address3"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="add3errId">
				<form:errors path="address3" />
			</span>
		</td>
	</tr>
	<tr>
		<td class="labelBg">
		<spring:message code="Common.pincode"/>
		<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
		</span>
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
		<td class="labelBg"><spring:message code="Employee.phoneNo"/>
		<span class="mandatory">
				<spring:message code="Common.mandatory" /> 
			</span>
		</td>
		<td class="labelInfo">
			<form:input path="phoneNumber" maxlength="15" cssClass="textField" title="Phone Number"  />
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="phoneNumbererrId">
				<form:errors path="phoneNumber" />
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
	</tr>
	<!--<tr>
		<td class="labelBg">
			<spring:message code="BankMaster.code"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo">
			<form:input path="smsoBranchCode" maxlength="20" cssClass="textField" title="Smso Branch Code" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="smsoBranchCodeerrId">
				<form:errors path="smsoBranchCode" />
			</span>
		</td>
	</tr>
    --><tr>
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
	
	
	<tr><td>&nbsp;</td>
		<td colspan="2"  class="labelInfo" >
			<div style="btnPlace">
			<button type="button" class="button" name="loginButton"
			id="saveBtnId" onclick="saveBranch();" title="Save">
			<spring:message code="Button.save" /></button>
		    <button type="button" class="button" name="loginButton"
			onclick="submitForm('');" title="Clear" id="resetBtnId">
			<spring:message	code="Button.clear" /></button>
			</div>
		  	</td>
		</tr>
</table>
</div>