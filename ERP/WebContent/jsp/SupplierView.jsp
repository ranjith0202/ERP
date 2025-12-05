<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/SupplierRepController.js"></script>

<script type="text/javascript">

function viewSupDtls(value){
	
	var lookupURL = "supplierReport.htm?avoidToken=Y&methodName=viewDtls&supplierId="+value;
	var strFeatures = "width=900,height=570,status=no,resizable=yes,scrollbars=1";
	window.open(lookupURL,'_blank',strFeatures);
}

function changeState(){	
	var countryId = document.getElementById('country').value;
	SupplierRepController.getState(countryId,callbackMethod);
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
		SupplierRepController.getCity(stateId,callbackMethod2);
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


function exportXl(){
	clearAllErrorFields();
	//addMandatoryFields('itemGroup');
	//addLookkpFields('itemGroupId','itemGroup');
	submitForm('generateXl',true);
}

</script>
<form:hidden path="supplierId"/>
	<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
	<td class="labelBg"  width="20%">
			<spring:message code="Supplier.name"/>
		</td>
		<td class="labelInfo" width="23%"><form:input path="supplierName" maxlength="50"
			cssClass="textField" title="Supplier Name" />
		</td>
		<td class="errTD" width="7%">
			<span class="errorMsgTxt" id="supplierNameerrId">
				<form:errors	path="supplierName" /> 
			</span>
		</td>
		
		<td class="labelBg">
		<spring:message code="Common.country"/>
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
    <!--<td class="labelBg">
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

    
		-->
		
		<td class="labelBg">
		<spring:message code="Common.state"/>
		</td>
		<td class="labelInfo" >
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
		<td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton"
					onclick="submitForm('view');" title="View" id="resetBtnId">
				<spring:message code="Button.view"/>
			</button>
			
		<!--  <button type="button" class="button" name="loginButton"
					onclick="submitForm('print');" title="View" id="resetBtnId">
				<spring:message code="Button.print"/>
			</button> -->
			
			 <button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="exportXl('');" title="Print"><spring:message
				code="Button.exportXl" />
			</button>
			
			<spring:message code="Button.clear" var="resetToolTip" />
				<button type="button" class="button" name="loginButton"
					onclick="submitForm('');" title="${resetToolTip}" id="resetBtnId">
				<spring:message code="Button.reset"/>
			</button>	
			
		</td>
	</tr>

<c:if test="${pageContainer.showTable}">
 <tr>
	<td colspan="6" >
	
		<table width="100%" border="1" id="large1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
			align="center" bgcolor="#FFFFFF" class="tabTableGridBorder">
			
			<thead>
			  <tr>
			  		<td class="labelBgBold" width="8%"><spring:message code="Common.code" /></td>
					<td class="labelBgBold" ><spring:message code="Common.name" /></td>
					<td class="labelBgBold" ><spring:message code="Common.city" /></td>
					<td class="labelBgBold" ><spring:message code="Common.contactperson" /></td>
					<td class="labelBgBold" ><spring:message code="Common.mobileNo" /></td>
			  </tr>
			</thead>
		
		<c:choose>
		  <c:when test="${pageContainer.SupplierList ne '[]'}"> 
			<c:forEach items="${pageContainer.SupplierList}" var="spObj">
			<input type="hidden" name="SupplierListSize" id="SupplierListSize"
	        value="${pageContainer.SupplierListSize}" />
			<tr>      
				<td align="center"><a href="#" onclick="viewSupDtls(${spObj.supplierId})">
					${spObj.supplierCode}</a></td>        
				<td class="labelInfo" align="center">${spObj.supplierName}</td>	
				<td class="lableInfo">${spObj.address1 }</td>
				<td class="lableInfo">${spObj.contactPerson }</td>	
				<td class="lableInfo">${spObj.phoneNumber1 }</td>		
			</tr>
			</c:forEach>
		  </c:when>
		<c:otherwise>
		<tr>
			<td colspan="6" align="center" class="mandatory"><spring:message code="Common.norecord" /></td>
		</tr>
		</c:otherwise>
	  </c:choose> 
	</table>
  </td>
</tr>
<tr>
	<td align="center" colspan="6">
		<button type="button" class="button" name="loginButton" id="saveBtnId"
		onclick="submitForm('',false);" title="Back"><spring:message
		code="Button.back" /></button>
	</td>	
</tr>
</c:if>
</table>
</div>
<SCRIPT type=text/javascript>

changeState();
	
	if('${pageContainer.reportSuccessMsg}' == 'Records') {
		showReportPopup();
	}
	
</SCRIPT>
