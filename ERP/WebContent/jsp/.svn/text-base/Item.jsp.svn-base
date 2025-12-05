 <%@ include file="include.jsp"%>
<%String contextPath = request.getContextPath();%>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/ItemController.js"></script>

<script type="text/javascript">
	addMandatoryFields('itemCode');

	var isAutoGen='${pageContainer.isAutoGen}';
	if(isAutoGen == 'false'){
	    isAutoGen=false;
	}else{
		isAutoGen=true;
	}
	
	function itemLookup() {
		
		var lookupText;
		if(clearFlag){
			lookupText = '';
		} else {
			lookupText = document.getElementById('itemCode').value;
		}
		var status=0;
		var lookupURL ="lookupMaster.htm?lookupName=ItemLookup&lookupText="+lookupText+"&status="+status; 
		openLookup(lookupURL, 'itemId', 'itemCode'); 
		//var lookupURL = "itemNewlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText+"&status="+status;
    	//openNavigationLookupForTwoValues(lookupURL,'itemId','itemCode');
		lookupText = document.getElementById('itemId').value;  
		if (lookupText != "") {
			submitForm('editItemMethod');
		}
	}
	
	function clearLook(){
		clearLookupId('itemGroup');
		document.getElementById('itemGroupName').value='';
		document.getElementById('itemGrouperrId').innerHTML = "Fetch from lookup";
	}
	function itemGroupLookup(thisObj) {
		document.getElementById('itemGrouperrId').innerHTML = "";
		var lookupText = document.getElementById('itemGroup').value;
		//var lookupText = document.getElementById('itemGroupName').value;
		var transType = "I";
		var lookupURL = "itemlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText+"&transType="+transType;
		openNavigationLookupForFourValues(lookupURL, 'itemGroupId', 'itemGroup','itemGroupName','');
	}
	
	function changeSubGroup(){	
		var parentGroupId = document.getElementById('itemType').value;
		if(parentGroupId == ''){
			document.getElementById('itemSubType').value='';
		}else{
			ItemController.getSubGroup(parentGroupId,callbackMethod);
		} 
	}
	
	function callbackMethod(returnData){
		
		var itemSubType = document.getElementById('itemSubType');
		var checkBoxSize = returnData.length;
		itemSubType.options.length=0;
		for (i = 0; i < checkBoxSize; i++) {
			
			var obj = returnData[i];
				if(obj.lableValue == null) {
					obj.lableValue='';
				}
				itemSubType.options[i] = new Option(obj.label,obj.lableValue);
		}
	}

	
	
	function saveItem() {
		
		clearAllErrorMessage();
	    clearAllErrorFields();
	    
		//addMandatoryFields('itemCode');
		addMandatoryFields('itemName');
		//addMandatoryFields('itemGroup');
		addMandatoryFields('status');
		addMandatoryFields('UOM');
		//addMandatoryFields('itemGroupName');
		addNumberFields('minQty');
		addNumberFields('maxQty');
		addNumberFields('reOrderQty');
		//addLookkpFields('itemGroupId','itemGroup');
		
		addMandatoryFields('itemType');
		addMandatoryFields('itemSubType');
		
		if(isAutoGen){
	    	if(!clearFlag && document.getElementById('itemId').value ==''){
				addTransNoFields('itemCode');
				
			}
		} else {
			//addMandatoryFields('itemCode');
		} 
		if('${command.itemId}' == ''){
			addMandatoryFields('basicPrise');
			addMandatoryFields('frightAmt');
			addFloatFields('basicPrise');
			addFloatFields('frightAmt');
			addMandatoryFields('freightPer');
			addFloatFields('freightPer');
		}
		submitForm('save',true);
		
	}
	
	function checkNum(thisObj){
		var reQty = document.getElementById('reOrderQty').value;
		var reQtyFlag=isFloatValue(reQty);
		
		if(!reQtyFlag){
			document.getElementById('reOrderQtyerrId').innerHTML="Invalid Format";
			document.getElementById('reOrderQty').value="0";
		}else{
			document.getElementById('reOrderQtyerrId').innerHTML="";
		}
		
		var minQty = document.getElementById('minQty').value;
		var minQtyFlag=isFloatValue(minQty);
		
		if(!minQtyFlag){
			document.getElementById('minQtyerrId').innerHTML="Invalid Format";
			document.getElementById('minQty').value="0";
		}else{
			document.getElementById('minQtyerrId').innerHTML="";
		}
		
		var maxQty = document.getElementById('maxQty').value;
		var maxQtyFlag=isFloatValue(maxQty);
		
		if(!maxQtyFlag){
			document.getElementById('maxQtyerrId').innerHTML="Invalid Format";
			document.getElementById('maxQty').value="0";
		}else{
			document.getElementById('maxQtyerrId').innerHTML="";
		}
		
		var basicPrise = document.getElementById('basicPrise').value;
		var basicPriseFlag=isFloatValue(basicPrise);
		
		if(!basicPriseFlag){
			document.getElementById('basicPriseerrId').innerHTML="Invalid Format";
			document.getElementById('basicPrise').value="0";
		}else{
			document.getElementById('basicPriseerrId').innerHTML="";
		}
		
		var frightAmt = document.getElementById('frightAmt').value;
		var frightAmtFlag=isFloatValue(frightAmt);
		
		if(!frightAmtFlag){
			document.getElementById('frightAmterrId').innerHTML="Invalid Format";
			document.getElementById('frightAmt').value="0";
		}else{
			document.getElementById('frightAmterrId').innerHTML="";
		}
	}
	
	
	function getFreightAmt() {

		if (document.getElementById('basicPrise').value != "") {

			var freightPer = document.getElementById('freightPer').value;
			var freightPerFlag = isFloatValue(freightPer);

			if (!freightPerFlag) {
				document.getElementById('freightPererrId').innerHTML = "Invalid Format";
			} else if (document.getElementById('freightPer').value == "") {
				document.getElementById('freightPererrId').innerHTML = "Required";
			} else {
				document.getElementById('freightPererrId').innerHTML = "";

				if (document.getElementById('freightType1').checked) {
					document.getElementById('frightAmt').value = document.getElementById('freightPer').value;
				} else {

					document.getElementById('frightAmt').value = (parseFloat(document.getElementById('basicPrise').value) * 
							parseFloat(document.getElementById('freightPer').value)) / 100;
				}
			}
		} else {
			document.getElementById('basicPriseerrId').innerHTML = "Required";
		}

	}

	function clearFreightDtls() {
		document.getElementById('freightPer').value = "";
		document.getElementById('frightAmt').value = "";
	}

	function taxChange(value) {
		if (value == 'tax13') {
			if (document.getElementById('tax14').checked) {
				alert("VAT 14.5% is Removed");
				document.getElementById('tax14').checked = false;
			}
		} else if (value == 'tax14') {
			if (document.getElementById('tax13').checked) {
				alert("VAT 5% is Removed");
				document.getElementById('tax13').checked = false;
			}
		}
	}
	
	function goBack() {
		changeBusinessType('itemSearch.htm')
	}	
</script>

<form:hidden path="itemId" />
<form:hidden path="itemGroupId" />
<form:hidden path="itemCode" />
	
<div id="contentInfo">
	<table width="100%" border="1" cellpadding="5" cellspacing="0"
		bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
		
		<!--<tr>
			<td class="labelBg" width="20%"><spring:message	code="item.code"/>
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo" width="25%"><form:input path="itemCode" maxlength="15"  cssClass="textField" readonly="true"
				title="itemCode" />&nbsp;<a href="#" onclick="itemLookup();"><img src="<%=contextPath%><spring:message 
				code="imagepath" />i-ico.gif"<spring:message code="Item.title"/>
				height="19" width="19" title="Item Master Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
			</td>
			<td class="errTD" width="7%"><span class="errorMsgTxt" id="itemCodeerrId">
			<form:errors path="itemCode"></form:errors></span></td>
			
			<td class="labelBg" width="20%"><spring:message code="item.name" />
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo" width="23%"><form:input path="itemName" cssClass="textField" 
				title="itemName" maxlength="100" /></td>
			<td class="errTD" width="7%"><span class="errorMsgTxt" id="itemNameerrId">
				<form:errors path="itemName"></form:errors></span></td>
		</tr>
		--><!--<tr>
			<td class="labelBg" width="20%"><spring:message	code="item.group"/>
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo" width="23%"><form:input path="itemGroup" onkeyup="clearLook();"
				maxlength="50" cssClass="textField" title="Item Group" />
				<a href="#" onclick="itemGroupLookup(this);">
		        	<img src="<%=contextPath%><spring:message code="imagepath"/>i-ico.gif"
					height="19" width="19" title="Department Lookup" alt="Lookup" 
		            border="0" align="absmiddle"/></a></td>
		    <td class="errTD" width="7%">
		    	<span class="errorMsgTxt" id="itemGrouperrId">
		    	<form:errors path="itemGroup"/></span>
		    </td>
		    	
			<td class="labelBg" width="20%"><spring:message code="Common.itemgroupname" />
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo"><form:input path="itemGroupName" readonly="true" cssClass="textField" 
				title="ItemGroupName" maxlength="50" /></td>
			<td class="errTD" width="7%"><span class="errorMsgTxt" id="itemGroupNameerrId">
				<form:errors path="itemGroupName"></form:errors></span></td>
		</tr>
		-->
		<tr >
			<td  class="labelBg" width="20%"><spring:message code="item.name" />
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td  class="labelInfo" width="23%"><form:input path="itemName" cssClass="textField" 
				title="itemName" maxlength="100" /></td>
			<td  class="errTD" width="7%"><span class="errorMsgTxt" id="itemNameerrId">
				<form:errors path="itemName"></form:errors></span></td>
			<td class="labelBg" width="20%"><spring:message	code="item.spec"/></td>
			<td class="labelInfo" width="23%">
				<form:input path="itemSpec"	maxlength="50" cssClass="textField" title="itemSpec" />
			</td>
			<td class="errTD">
				<span class="errorMsgTxt" id="itemSpecerrId"><form:errors path="itemSpec"/></span>
			</td>
		</tr>
		<tr>
			<td class="labelBg"><spring:message code="item.type" />
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
			</td>
			<td class="labelInfo">
				<form:select path="itemType" items="${pageContainer.parentGroupList}" itemLabel="label"
				itemValue="lableValue" cssClass="selectField" title="parentItemGroupId" onchange="changeSubGroup();" />
			</td>
			<td class="errTD">
				<span class="errorMsgTxt" id="itemTypeerrId">
					<form:errors path="itemType" />
				</span>
			</td>
			<td class="labelBg"><spring:message	code="item.subType"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
			</td>
			<td class="labelInfo" >
				<form:select path="itemSubType" items="${pageContainer.subGroupList}" itemLabel="label"
				itemValue="lableValue" cssClass="selectField" title="itemSubType"  />
			</td>
			<td class="errTD">
				<span class="errorMsgTxt" id="itemSubTypeerrId">
					<form:errors path="itemSubType" />
				</span>
			</td> 
		</tr>
		<tr>	
			<td class="labelBg" width="20%"><spring:message	code="item.uom"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo" width="23%"><form:select path="UOM"
				items="${pageContainer.uomList}" itemLabel="label"
				itemValue="lableValue" cssClass="selectField" title="UOM" /></td>
		    <td class="errTD" width="7%">
		    	<span class="errorMsgTxt" id="UOMerrId">
		    	<form:errors path="UOM"/></span>
			</td>
			
			<td class="labelBg" width="20%"><spring:message	code="item.reorder"/></td>
			<td class="labelInfo" width="23%">
				<form:input path="reOrderQty"	maxlength="8" cssClass="textField" title="reOrderQty" onblur="checkNum(this);" />
			</td>
			<td class="errTD">
		    	<span class="errorMsgTxt" id="reOrderQtyerrId"><form:errors path="reOrderQty"/></span>
			</td>
		</tr>
		<tr>
			<td class="labelBg" width="20%"><spring:message	code="item.mini"/>
			</td>
			<td class="labelInfo" width="23%"><form:input path="minQty" cssClass="textField"
				 title="minQty"  maxlength="8" onblur="checkNum(this);" /></td>
		    <td class="errTD" width="7%">
		    	<span class="errorMsgTxt" id="minQtyerrId">
		    	<form:errors path="minQty"/></span>
		   	</td>
		   	<td class="labelBg" width="20%"><spring:message	code="item.max"/></td>
			<td class="labelInfo" width="23%">
				<form:input path="maxQty"	maxlength="8" cssClass="textField"   title="maxQty" onblur="checkNum(this);" />
			</td>
			<td class="errTD">
		    	<span class="errorMsgTxt" id="maxQtyerrId"><form:errors path="maxQty"  /></span>
			</td>
		</tr>
		<tr>	
		</tr>
		 <c:if test="${command.itemId eq null}">
		 <tr>	
			<td class="labelBg" width="20%"><spring:message	code="item.basic"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo" width="23%">
				<form:input path="basicPrise"	maxlength="8"    class="textAmtField" title="Basic"  onblur="checkNum(this);clearFreightDtls();" />
			</td>
			<td class="errTD">
		    	<span class="errorMsgTxt" id="basicPriseerrId"><form:errors path="basicPrise"/></span>
			</td>
		
			<td class="labelBg" width="20%">Freight Type</td>
			<td class="labelInfo">
				<form:radiobuttons path="freightType" items="${pageContainer.freightTypeList}" itemLabel="label"
				itemValue="value" onclick="clearFreightDtls();" title="freightType" />
			</td>
			<td class="errTD">
		    	<span class="errorMsgTxt" id="freightTypeerrId"><form:errors path="freightType"/></span>
			</td>
		</tr>
		<tr>
			<td class="labelBg" width="20%">Freight per/Amount
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
			</td>
			<td class="labelInfo" width="23%"><form:input path="freightPer" class="textAmtField" 
				 title="freightPer" maxlength="8" onblur="getFreightAmt();"  /></td>
		    <td class="errTD" width="7%">
		    	<span class="errorMsgTxt" id="freightPererrId">
		    	<form:errors path="freightPer"/></span>
		   	</td>
		   	
		   	<td class="labelBg" width="20%"><spring:message	code="item.fright"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
			</td>
			<td class="labelInfo" width="23%"><form:input path="frightAmt" class="textAmtField" 
				 title="frightAmt" maxlength="8" readonly="true" onblur="checkNum(this);"  /></td>
		    <td class="errTD" width="7%">
		    	<span class="errorMsgTxt" id="frightAmterrId">
		    	<form:errors path="frightAmt"/></span>
		   	</td>
		   	
		</tr>
		 </c:if>
		<tr>
			<td class="labelBg"><spring:message	code="Common.excise"/> </td>
			
			<td class="labelInfo" ><form:select path="exDutyId" items="${pageContainer.exDutyTaxList}" cssClass="selectField"
			 itemLabel="label" itemValue="lableValue" title="exDutyId" />
			</td>
			<td  class="errTD">
		    	<span class="errorMsgTxt" id="exDutyIderrId"><form:errors path="exDutyId"/></span>
			</td>
			<td class="labelBg"> <spring:message	code="Common.cst"/> </td>
			<td class="labelInfo"><form:select path="cstId" items="${pageContainer.cstTaxList}" cssClass="selectField"
			 itemLabel="label" itemValue="lableValue" title="cstId" />
			</td>
			<td  class="errTD">
		    	<span class="errorMsgTxt" id="cstIderrId"><form:errors path="cstId"/></span>
			</td>
		</tr>
		
		<tr>
			<td class="labelBg"><spring:message	code="Common.vat"/></td>
			<td class="labelInfo" ><form:select path="vatId" items="${pageContainer.vatTaxList}" cssClass="selectField"
			 itemLabel="label" itemValue="lableValue" title="vatId" />
			</td>
			<td  class="errTD">
		    	<span class="errorMsgTxt" id="vatIderrId"><form:errors path="vatId"/></span>
			</td>
		<td  class="labelBg">
				<spring:message code="Common.status"/>
			</td>
			<td  class="labelInfo">
				<form:radiobuttons path="status" items="${pageContainer.statusList}" itemLabel="label"
					itemValue="value" title="Status" />
			</td>
			<td class="errTD">
		    	<span class="errorMsgTxt" id="statuserrId"><form:errors path="status"/></span>
			</td>
		</tr>
		 <tr>
			<td class="labelInfo" colspan="6" align="center">
				<button type="button" class="button" name="loginButton" id="saveBtnId"
					onclick="saveItem();" title="Save">
					<spring:message code="Button.save"/>
				</button>
				<button type="button" class="button" name="loginButton"
					onclick="submitForm('');" title="Clear" id="resetBtnId">
					<spring:message code="Button.reset"/>
				</button>
				<button type="button" class="button" name="loginButton" id="saveBtnId"
					onclick="goBack();" title="Back"><spring:message code="Button.back"/>
				</button>
			</td>
		</tr>
	</table>
</div>
<script type="text/javascript">
if('${command.itemId}' == ''){
	
	changeSubGroup();
}

var clearFlag=false;
function clearField(){
	if(clearFlag){
		document.getElementById('itemCode').value='';
	}
	clearFlag=false;
}

if('${command.itemId}' != ''){
	document.getElementById('itemCode').readOnly=true;
	clearFlag=false;
} else {
	 clearFlag='${pageContainer.isAutoGen}';
}
</script>
