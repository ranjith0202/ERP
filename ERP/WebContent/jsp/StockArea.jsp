<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/StockAreaController.js"></script>
<script type="text/javascript">

function saveStock() {
	clearAllErrorFields();
	addMandatoryFields('stockAreaCode');
	addMandatoryFields('stockAreaName');
	addMandatoryFields('address1');
	addMandatoryFields('country');
	addMandatoryFields('branchId');
	addMandatoryFields('state');
	addNumberFields('pinCode');
	addNumberFields('phoneNO1');
	

	submitForm('save',true);
 }

function changeState(){	
	var countryId = document.getElementById('country').value;
	StockAreaController.getState(countryId,callbackMethod);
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

function stockLookup() {
	
	var lookupText = document.getElementById('stockAreaCode').value;
	var lookupURL = "lookupMaster.htm?lookupName=StockAreaLookup&lookupText="+lookupText+"&status=null"; 
	openLookup(lookupURL, 'stockAreaId', 'stockAreaCode'); 
	lookupText = document.getElementById('stockAreaId').value;  
	if (lookupText != "") {
		submitForm('editStockAreaMethod');		
	}
}	

</script>

<form:hidden path="stockAreaId" /> 
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%"><spring:message code="StockArea.code"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /> 	</span>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="stockAreaCode"	maxlength="10" cssClass="textField" title="StockArea Code" />  
			<a href="#" onclick="stockLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="StockArea.lookuptitle"/>
			height="19" width="19" title="StockArea Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD">	
			<span class="errorMsgTxt" id="stockAreaCodeerrId"><form:errors path="stockAreaCode" /></span>
		</td>
	
		<td class="labelBg" ><spring:message code="StockArea.name"/>
		<span class="mandatory"><spring:message code="Common.mandatory" /> </span>
		</td>
		<td class="labelInfo"><form:input path="stockAreaName" maxlength="50"
			cssClass="textField" title="StockArea Name" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="stockAreaNameerrId">
				<form:errors	path="stockAreaName" /> 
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
			<form:input path="address1" maxlength="50" cssClass="textField" title="Address1" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="address1errId">
				<form:errors path="address1" />
		    </span>
	   </td>
	
		<td class="labelBg"><spring:message code="Common.address2"/></td>
		<td class="labelInfo">
			<form:input path="address2" maxlength="50" cssClass="textField" title="Address2"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="add2errId">
				<form:errors path="address2" /> 
			</span>
		</td>
	</tr>
	
	<tr>
		<td class="labelBg"><spring:message code="Common.city"/></td>
		<td class="labelInfo">
			<form:input path="city" maxlength="50" cssClass="textField" title="City"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="cityerrId">
				<form:errors path="city" /> 
			</span>
		</td>
		<td class="labelBg" width="16%">
			<spring:message code="Common.branchname" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%">
			<form:select path="branchId"	items="${pageContainer.branchList}" itemLabel="label"	itemValue="lableValue"
			 cssClass="selectField" title="Branch Name" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="branchIderrId"><form:errors path="branchId" /></span>
		</td>
	</tr>
	
	<tr>
		<td class="labelBg" >
			<spring:message code="Common.country" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo">
			<form:select path="country"	items="${pageContainer.countryList}" itemLabel="label"	itemValue="lableValue"
			 cssClass="selectField" title="Country Name" onchange="changeState();"/>
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="countryerrId"><form:errors path="country" /></span>
		</td>
	
		<td class="labelBg" >
			<spring:message code="Common.state" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo">
			<form:select path="state"	items="${pageContainer.stateList}" itemLabel="label"	itemValue="lableValue"
			 cssClass="selectField" title="State" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="stateerrId"><form:errors path="state" /></span>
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
			<form:input path="phoneNO1" maxlength="11" cssClass="textField" title="Phone Number"  />
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="phoneNO1errId">
				<form:errors path="phoneNO1" />
			</span>
		</td>
	<tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.phone2"/>
		</td>
		<td class="labelInfo">
			<form:input path="phoneNO2" maxlength="15" cssClass="textField" title="Phone Number2"  />
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="phoneNO2errId">
				<form:errors path="phoneNO2" />
			</span>
		</td>
	
		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td class="labelInfo">
			<form:radiobuttons path="status" items="${pageContainer.statusList}" itemLabel="label"
			itemValue="value" title="Status" />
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
			id="saveBtnId" onclick="saveStock();" title="Save">
			<spring:message code="Button.save" /></button>
		    <button type="button" class="button" name="loginButton"
			onclick="submitForm('');" title="Clear" id="resetBtnId">
			<spring:message	code="Button.reset" /></button>
			</div>
		  	</td>
		</tr>
</table>
</div>
<script type="text/javascript">
if('${command.stockAreaId}' == ''){
changeState();
}
</script>
