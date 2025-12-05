<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/CityController.js"></script>
	
<script type="text/javascript">
function cityLookup() {
	
		var lookupText = document.getElementById('cityName').value;
		var countryId = document.getElementById('countryId').value;
		var stateId = document.getElementById('stateId').value;
		 if(stateId == '') {
				document.getElementById('stateIderrId').innerHTML = 'Required';
				return false;
			 }
		var lookupURL = "lookupMaster.htm?lookupName=CityLookup&lookupText="+lookupText+ "&stateId="
			+stateId;
		openLookup(lookupURL, 'cityId', 'cityName'); 
		lookupText = document.getElementById('cityId').value;  
		if (lookupText != "") {
			submitForm('editCityMethod');		
	 }
  }	

	function saveState(){
		clearAllErrorFields();
		
		addMandatoryFields('cityName');
		addMandatoryFields('countryId');
		addMandatoryFields('stateId');
		submitForm('save',true);
	}
	function changeState(){	
		var countryId = document.getElementById('countryId').value;
		CityController.getState(countryId,callbackMethod);
	}

	function callbackMethod(returnData){
		
		var state = document.getElementById('stateId');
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
	
	function clearState(){
		clearAllErrorFields();
		document.getElementById('cityName').value='';

	}
</script>

<form:hidden path="cityId" />
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
		<td class="labelBg" width="16%">
			<spring:message code="Country.name" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%">
			<form:select path="countryId"	items="${pageContainer.countryList}" itemLabel="label"	
			itemValue="lableValue" cssClass="selectField" onchange="changeState();" title="Country Name" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="countryIderrId"><form:errors path="countryId" /></span>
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
			<form:select path="stateId" items="${pageContainer.stateList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" onchange="clearState();" title="StateId"  />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="stateIderrId">
				<form:errors path="stateId" />
			</span>
		</td> 
	</tr>
	<tr>
		<td class="labelBg">
			<spring:message	code="Common.city" /><span class="mandatory">
			<spring:message	code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo">
			<form:input path="cityName" maxlength="20" cssClass="textField" title="StateName"/>
			<a href="#" onclick="cityLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="State.lookuptitle"/>
			height="19" width="19" title="City Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" >
			<span class="errorMsgTxt" id="cityNameerrId"><form:errors path="cityName" /></span>
		</td>
	</tr>
	
	  <tr>
		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td class="labelInfo">
			<form:radiobuttons path="status" items="${pageContainer.statusList}" itemLabel="label"
			itemValue="value" title="State Status" />
		</td>
		<td class="errTD">
		    <span class="errorMsgTxt" id="statuserrId"> 
		    	<form:errors path="status"/>
		    </span>
		</td>
    </tr>
	
	
	<tr><td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="saveState()" title="Save">
			<spring:message code="Button.save"/>
		</button>
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message code="Button.reset"/>
		</button>
		</td>
	</tr>

</table>
</div>

<script type="text/javascript">
if('${command.cityId}' == ''){
changeState();
}
</script>
