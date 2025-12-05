<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
 <script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/TransporterRepController.js"></script> 
<script type="text/javascript">

function viewTraDtls(value){
	
	var lookupURL = "transportReport.htm?avoidToken=Y&methodName=viewDtls&transporterId="+value;
	var strFeatures = "width=900,height=570,status=no,resizable=yes,scrollbars=1";
	window.open(lookupURL,'_blank',strFeatures);
}

	function changeState(){	
		var countryId = document.getElementById('country').value;
		if(countryId==''){
			document.getElementById('state').value='';
		}else{
			TransporterRepController.getState(countryId,callbackMethod);
		}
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
<form:hidden path="transporterId" />  
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
	
	<td class="labelBg"  width="20%">
			<spring:message code="Transporter.name"/>
		</td>
		<td class="labelInfo" width="23%"><form:input path="transporterName" maxlength="50"
			cssClass="textField" title="Transporter Name" />
		</td>
		<td class="errTD" width="7%">
			<span class="errorMsgTxt" id="transporterNameerrId">
				<form:errors	path="transporterName" /> 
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
		<spring:message code="Common.state"/>
		</td>
		<td class="labelInfo" >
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
		<td>&nbsp;</td>
		<td class="labelInfo" colspan="2">
			<button type="button" class="button" name="loginButton"
					onclick="submitForm('view');" title="View" id="resetBtnId">
				<spring:message code="Button.view"/>
			</button>
			<button type="button" class="button" name="loginButton"
					onclick="submitForm('generateXl');" title="Export Excel" id="resetBtnId">
				<spring:message code="Button.exportXl"/>
			</button>
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="submitForm('',false);" title="Reset"><spring:message
				code="Button.reset" /></button>
			<%-- <button type="button" class="button" name="loginButton"
					onclick="submitForm('print');" title="View" id="resetBtnId">
				<spring:message code="Button.print"/>
			</button>  --%>
			
		</td>
	</tr><c:if test="${pageContainer.showTable}">
		<c:choose>
		<c:when test="${pageContainer.TransporterListSize ne null and pageContainer.TransporterListSize ne '[]'}">
			<table width="100%" border="1" cellpadding="5" cellspacing="0"
				align="center" bordercolor="#b7caf5" bgcolor="#FFFFFF"
				class="tabTableGridBorder">
	
				<tr>
					<td class="labelBgBold" width="8%"><spring:message code="Common.code" /></td>
					<td class="labelBgBold" ><spring:message code="Common.name" /></td>
					<td class="labelBgBold" ><spring:message code="Common.city" /></td>
					<td class="labelBgBold" ><spring:message code="Common.contactperson" /></td>
					<td class="labelBgBold" ><spring:message code="Common.mobileNo" /></td>
				</tr>
		<c:choose>
		  <c:when test="${pageContainer.TransporterList ne '[]'}"> 
			<c:forEach items="${pageContainer.TransporterList}" var="trObj">
			<tr>   
				<td align="center"><a href="#" onclick="viewTraDtls(${trObj.transporterId})">
					${trObj.transporterCode}</a></td>     
				<td class="lableInfo">${trObj.transporterName }</td>	
				<td class="lableInfo">${trObj.address1 }</td>
				<td class="lableInfo">${trObj.contactPerson }</td>	
				<td class="lableInfo">${trObj.phoneNumber1 }</td>	
			</tr>
			</c:forEach>
		  </c:when>
		<c:otherwise>
		<tr>
			<td colspan="10" align="center" class="mandatory"><spring:message code="Common.norecord" /></td>
		</tr>
		</c:otherwise>
	  </c:choose> 
<tr>
	<td align="center" colspan="10">
		<button type="button" class="button" name="loginButton" id="saveBtnId"
		onclick="submitForm('',false);" title="Back"><spring:message
		code="Button.back" /></button>
	</td>	
</tr>
</table>
</c:when>
</c:choose>
</c:if>
</table>
</div>
<SCRIPT type=text/javascript>
	
	if('${pageContainer.reportSuccessMsg}' == 'Records') {
		showReportPopup();
	}
	
</SCRIPT>
