<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/CompanyController.js"></script>

<script type="text/javascript">

	clearAllErrorFields();
	
	addMandatoryFields('companyCode');
	addMandatoryFields('companyName');
	addMandatoryFields('shortName');
	addDateFields('regsnDateString');
	addMandatoryFields('regsnDateString');
	addMandatoryFields('bookBeginDateString');
	addDateFields('bookBeginDateString');
	addMandatoryFields('countryId');
	addMandatoryFields('state');
	addMandatoryFields('currencyId');
	addMandatoryFields('officeAdd1');
	addTxtAreaFields('officeAdd1','50');
	addTxtAreaFields('officeAdd2','50');
	addEmail('email');
	addNumberFields('postalCode');
	
	function companyMasterLookup() {
		var lookupText = document.getElementById('companyCode').value;
		var lookupURL = "lookupMaster.htm?lookupName=CompanyLookup&lookupText="+lookupText; 
		openLookup(lookupURL, 'companyId', 'companyCode'); 
		lookupText = document.getElementById('companyId').value;  
		if (lookupText != "") {
			submitForm('editCompanyMethod');		
		}
	}


	function changeState(){	
		var countryId = document.getElementById('countryId').value;
		CompanyController.getState(countryId,callbackMethod);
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

<form:hidden path="companyId"/>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
		bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
    <tr>
		 <td class="labelBg" width="20%"><spring:message code="Company.companyCode" />
	        <span class="mandatory" ><spring:message code="Common.mandatory" /></span>
		 </td>
		 <td class="labelInfo" width="23%"><form:input path="companyCode"
			  maxlength="20" cssClass="textField" title="Company Code"/>&nbsp;
			  <a href="#" onclick="companyMasterLookup();"><img
			  src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
			  <spring:message	code="Company.lookuptitle" />
			  height="19" width="19" title="Company Lookup" alt="Lookup"
			  border="0" align="absmiddle" /></a>
		</td>
	    <td class="errTD" width="7%" colspan="4">
		     <span class="errorMsgTxt" id="companyCodeerrId">
		     <form:errors path="companyCode"/></span>
		</td>
    </tr>
	<tr>
		 <td class="labelBg" width="20%"><spring:message code="Company.companyName" />
	       <span class="mandatory" ><spring:message code="Common.mandatory" /></span></td>
		 <td class="labelInfo" width="23%"><form:input path="companyName"
				maxlength="100" cssClass="textField" title="Company Name"/></td>
	    <td class="errTD" width="7%"><span class="errorMsgTxt" id="companyNameerrId"> 
		     	<form:errors path="companyName"/></span></td>
		     	
		<td class="labelBg" width="20%"><spring:message	code="Company.shortName" />
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		 </td>					 
		 <td class="labelInfo" width="23%"><form:input path="shortName" cssClass="textField" 
				maxlength="25" title="Company Short Name" /></td>
		 <td class="errTD" width="7%"><span class="errorMsgTxt" id="shortNameerrId"> 
		        <form:errors path="shortName"/></span>
		 </td>
	</tr>	
	 
	 <tr>
		 <td class="labelBg"><spring:message code="Common.address1" /> 
				<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		 </td>
		 <td class="labelInfo"><form:input path="officeAdd1" 
		 	cssClass="textField" title="Office Address" maxlength="100"/></td>
		 <td class="errTD"><span class="errorMsgTxt" id="officeAdd1errId"> 
		     	<form:errors path="officeAdd1"/></span>
		 </td>
			
		 <td class="labelBg"><spring:message code="Common.address2" /></td>
		 <td class="labelInfo"><form:input path="officeAdd2" maxlength="50"
		 	cssClass="textField" title="Office Address 2" />
		 </td>
		 <td class="errTD"><span class="errorMsgTxt" id="officeAdd2errId"> 
		      	<form:errors path="officeAdd2"/></span>
		 </td>					
	</tr>	
	<tr>
		<td class="labelBg"><spring:message	code="Common.city" />   
		</td>
		<td class="labelInfo"><form:input path="city" 
			cssClass="textField" maxlength="50" title="City" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="cityerrId"> 
		    	<form:errors path="city"/></span>
		</td>

		<td class="labelBg"><spring:message code="Common.country"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo"><form:select path="countryId"	
			items="${pageContainer.countryList}" itemLabel="label"	itemValue="lableValue"
			 cssClass="selectField" title="Country Name" onchange="changeState();"/>
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="countryIderrId">
				<form:errors path="countryId" /></span>
		</td>
	</tr>		
	<tr>
		<td class="labelBg"><spring:message code="Common.state"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /> 
		</span>
		</td>
		<td class="labelInfo"><form:select path="state" 
			items="${pageContainer.stateList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="State"  />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="stateerrId">
				<form:errors path="state" /></span>
		</td> 

	    <td class="labelBg"><spring:message	code="Common.pincode" /></td>
		<td class="labelInfo"><form:input path="postalCode" cssClass="textField"
					maxlength="6" title="Pincode" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="postalCodeerrId"> 
		    	<form:errors path="postalCode"/></span>
		</td>
	</tr>	
	<tr>
		<td class="labelBg"><spring:message	code="Common.phone1" /></td>
		<td class="labelInfo"><form:input path="phoneNo1" cssClass="textField"
					maxlength="15" title="Phone No" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="phoneNo1errId"> 
		    	<form:errors path="phoneNo1"/></span>
		</td>
					
		<td class="labelBg"><spring:message	code="Common.phone2" /></td>
		<td class="labelInfo"><form:input path="phoneNo2" cssClass="textField"
					maxlength="15" title="Phone No 2" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="phoneNo2errId">
				 <form:errors path="phoneNo2"/></span>
		</td>
	</tr>	
	<tr>
		<td class="labelBg"><spring:message code="Common.faxno" /></td>
		<td class="labelInfo"><form:input path="faxNo" cssClass="textField"
			maxlength="20" title="Fax" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="faxNoerrId"> 
		    	<form:errors path="faxNo"/></span>
		</td>
					
		<td class="labelBg"><spring:message	code="Common.emailid" /></td>
		<td class="labelInfo"><form:input path="email" cssClass="textField"
			maxlength="50" title="Email ID" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="emailerrId"> 
		    	<form:errors path="email"/></span></td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Company.website" /></td>
		<td class="labelInfo"><form:input path="webSite" cssClass="textField"	
			maxlength="50" title="Website" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="webSiteerrId">
				<form:errors path="webSite"/></span></td>	

		<td class="labelBg"><spring:message code="Company.currency"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo">
			<form:select path="currencyId" items="${pageContainer.defList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField" title="Default Currency" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="currencyIderrId">
				<form:errors path="currencyId" />
			</span>
		</td>
	 </tr>	
	 <tr>
		<td class="labelBg"><spring:message	code="Company.regsnNo" /></td>
		<td class="labelInfo"><form:input path="regsnNo" cssClass="textField"
					maxlength="25" title="Registration No" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="regsnNoerrId"> 
		    	<form:errors path="regsnNo"/></span>
		</td>
		
		<td class="labelBg"><spring:message	code="Company.regsnDate" />
			    <span class="mandatory"><spring:message code="Common.mandatory" /></span>
			<br />
			<spring:message code="Common.dateformat" />
		</td>
		<td class="labelInfo"><form:input path="regsnDateString" 
            cssClass="textFieldDate" title="Date" maxlength="10" />&nbsp;
            <img id="dateImg1" width="19" height="19" border="0" 
				align="absmiddle" src="<%=contextPath%>
			<spring:message code="imagepath"/>cal-ico.gif" title="Calender"/>
					<script type="text/javascript">
						var cal = new Zapatec.Calendar.setup({
							inputField:"regsnDateString",
							ifFormat:"%d/%m/%Y",
							button:"dateImg1",
							showsTime:true
						});
					</script>
		</td>	
		<td class="errTD"><span class="errorMsgTxt" id="regsnDateStringerrId"> 
				<form:errors path="regsnDateString"/></span>
		</td>		
	</tr>
	<tr>
		<td class="labelBg"><spring:message	code="Common.lstno" /></td>
		<td class="labelInfo"><form:input path="lstNo" cssClass="textField"
			maxlength="25" title="LST No" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="lstNoerrId"> 
		    	<form:errors path="lstNo"/></span>
		</td>

		<td class="labelBg"><spring:message	code="Common.cstno" /></td>
		<td class="labelInfo"><form:input path="cstNo" cssClass="textField"
			maxlength="25" title="CST No" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="cstnoerrId"> 
		    	<form:errors path="cstNo"/></span>
		</td>
	</tr>	
	<tr>
		<td class="labelBg"><spring:message	code="Common.tinno" /></td>
		<td class="labelInfo"><form:input path="tinNo" cssClass="textField"
			maxlength="25" title="TIN No" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="tinNoerrId"> 
		    	<form:errors path="tinNo"/></span></td>

		<td class="labelBg"><spring:message	code="Common.panno" /></td>
		<td class="labelInfo"><form:input path="panNo" cssClass="textField"
			maxlength="10" title="PAN No" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="panNoerrId"> 
		    	<form:errors path="panNo"/></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message	code="Company.bookBeginDate" /> 
				<span class="mandatory"><spring:message code="Common.mandatory" /></span>
				<br />
		     <spring:message code="Common.dateformat" />
		</td>
		<td class="labelInfo">
			<form:input path="bookBeginDateString" cssClass="textFieldDate"
					 maxlength="10" title="Date" />&nbsp;
				<img id="dateImg2" width="19" height="19" border="0" 
				align="absmiddle" src="<%=contextPath%>
				<spring:message code="imagepath"/>cal-ico.gif" title="Calender"/>
				<script type="text/javascript">
							var cal = new Zapatec.Calendar.setup({
								inputField:"bookBeginDateString",
								ifFormat:"%d/%m/%Y",
								button:"dateImg2",
								showsTime:true
							});
				</script>
		</td>		
		<td class="errTD">
			<span class="errorMsgTxt" id="bookBeginDateStringerrId"> 
				<form:errors path="bookBeginDateString"/></span>
		</td>

		<td class="labelBg"><spring:message code="Common.status" /></td>
		<td class="labelInfo"><form:radiobuttons path="status" items="${pageContainer.statusList}" 
			itemLabel="label" itemValue="value" title="${statusToolTip}" />
		</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="statuserrId"> 
				<form:errors path="status"/>
			</span>
		</td>
	</tr>	
	<tr align="center">
		
		<td class="labelInfo" colspan="6" >
		  <jsp:include flush="true" page="XTMasterButtonControl.jsp" />
		</td>
	</tr>			
 </table>
</div>

<script type="text/javascript">

	if('${command.companyId}' == ''){
		changeState();
	}

</script>
