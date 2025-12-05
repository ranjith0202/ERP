<%@ include file="include.jsp"%>
<%
String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=contextPath%><fmt:message key="jspath"/>GridController.js"></script>
	

<script type="text/javascript">
	//array for clearing errMsg while click adddRow
	var gridErrIdList = new Array();
	gridErrIdList.push('poItemCode_');
	gridErrIdList.push('poItemUom_');
	gridErrIdList.push('poOrderQty_');
	gridErrIdList.push('dueDtStr_');
	gridErrIdList.push('basic_');
	gridErrIdList.push('poItemAmount_');
	
	var isAutoGen='${pageContainer.isAutoGen}';
	 if(isAutoGen == 'false'){
	     isAutoGen=false;
	 }else{
	 	isAutoGen=true;
	 }
	 
	 function changeFm(){
			
			var totBasic = document.getElementById('totBasic').value;
			var totTax = 0;
			 var taxDtlSsize = document.getElementById("totalRowCount2").value;
			 for(var j=0;j<taxDtlSsize;j++){
				 
				 totTax += parseFloat(document.getElementById("taxAmount_"+j).value);
			 }
			
			var flag= isFloatValue(document.getElementById('totFreightAmt').value);
			if(!flag){
				document.getElementById('totFreightAmterrId').innerHTML="Invalid Format";
			}
			
			if(flag && document.getElementById('totFreightAmt').value ==''){
				document.getElementById('totFreightAmterrId').innerHTML="";
				document.getElementById('totFreightAmt').value=0;
			}
			var totFreightAmt = document.getElementById('totFreightAmt').value;
			var totDiscFlag = isFloatValue(document.getElementById('totDiscAmt').value);
			
			if(!totDiscFlag ){
				document.getElementById('totDiscAmterrId').innerHTML = "Invalid Format";
			}else if(document.getElementById('totDiscAmt').value == "") {
				document.getElementById('totDiscAmt').value = 0;
			}
			var totDiscount = 0;
			if(totDiscFlag){
				totDiscount = document.getElementById('totDiscAmt').value;
				document.getElementById('totDiscAmterrId').innerHTML = "";
			}
			
			//var netAmount =(parseFloat(totBasic)+parseFloat(totFreightAmt)+parseFloat(totTax))-parseFloat(totDiscount);
			var netAmount =parseFloat(totBasic) - parseFloat(totDiscount) +parseFloat(totFreightAmt)+parseFloat(totTax);
			total = getRoundedQty(netAmount);
			var roundOf = total-parseFloat(netAmount);
			if(flag){
				document.getElementById('totFreightAmterrId').innerHTML="";
				document.getElementById('subTotal').value = getRoundedValue(netAmount);
				document.getElementById('totalAmount').value = total;
				document.getElementById('roundOf').value = getRoundedValue(roundOf);
			}
			
		}	 
	
function save() {
	
	clearAllErrorFields();
	clearAllErrorMessage();
	
	addMandatoryFields('poDateStr');
	addDateFields('poDateStr');
	addMandatoryFields('supplierId');
	addMandatoryFields('billingId');
	addMandatoryFields('shippingId');
	addFloatFields('totDiscAmt');
	addFloatFields('totFreightAmt');
	
	if(isAutoGen){
    	if(!clearFlag && document.getElementById('poId').value ==''){
			addTransNoFields('poNo');
		}
	} else {
		addMandatoryFields('poNo');
	}
	
	var size=document.getElementById("totalRowCount").value;
	var chekedFlag=false;
	
	for(var i=0;i<size;i++) {
		if(document.getElementById("rowHiddenId_"+i) != ""){
	 		
			chekedFlag=true;
			addMandatoryFields('poItemCode_'+i);
			addMandatoryFields('poItemUom_'+i);
			addFloatFields('poOrderQty_'+i);
			addMandatoryFields('poOrderQty_'+i);
			addMandatoryFields('dueDtStr_'+i);
			addDateFields('dueDtStr_'+i);
			addMandatoryFields('basic_'+i);
			addMandatoryFields('poItemAmount_'+i);
			addNumberZeroFields('poOrderQty_'+i);
			if('${command.poType}' != 'P') {
				addLookkpFields('poItemId_'+i,'poItemCode_'+i);
			}
			
			var taxDtlSsize = document.getElementById("totalRowCount2").value;
			for ( var k = 0; k < taxDtlSsize; k++) {
				
				if(document.getElementById('taxAmount_' + k).value > 0){
					$('#'+document.getElementById('taxId_' + k).value).show();
				}else{
					$('#'+document.getElementById('taxId_' + k).value).hide();
				}
				
			}
	   } 	
 	}
	
	if (!chekedFlag) {
		showCustomErrorMsg('atLeast_oneRecord');
		 return false;
	}
	addFloatFields('totFreightAmt');
	submitForm('save',true);
	
}

function print(){
	clearAllErrorMessage();
	clearAllErrorFields();
	addLookkpFields('poId','poNo');
	addMandatoryFields('poNo');
	addDateFields('poDateStr');
	addMandatoryFields('supplierId');
	addMandatoryFields('poDateStr');
	addMandatoryFields('billingId');
	addMandatoryFields('shippingId');
	addFloatFields('totFreightAmt');
	var size=document.getElementById("totalRowCount").value;
	var chekedFlag=false;
	
	for(var i=0;i<size;i++) {
		if(document.getElementById("rowHiddenId_"+i) != ""){
	 		
			chekedFlag=true;
			addMandatoryFields('poItemCode_'+i);
			addMandatoryFields('poItemUom_'+i);
			addMandatoryFields('poOrderQty_'+i);
			addMandatoryFields('dueDtStr_'+i);
			addDateFields('dueDtStr_'+i);
			addMandatoryFields('basic_'+i);
			addMandatoryFields('poItemAmount_'+i);
			
	   } 	
 	}

	if (!chekedFlag) {
		showCustomErrorMsg('atLeast_oneRecord');
		 return false;
	}
	
	submitForm('print',true);
}

	function purchaseOrdLookup() {
	//document.getElementById('poId').value="";
	document.getElementById('totFreightAmt').value="";
		var lookupText;
		if(clearFlag){
			lookupText = '';
		} else {
			lookupText = document.getElementById('poNo').value;
		}
		
		var lookupURL ="lookupMaster.htm?lookupName=PurchaseOrderLookup&lookupText="+lookupText;
		openLookup(lookupURL, 'poId', 'poNo'); 
		lookupText = document.getElementById('poId').value; 
		
		if (lookupText != "") {
			submitForm('edit');
		}
		
	}
	function poTypechange() {
		submitForm('editByPoTypeChange');
	}
	
	
function hidePoType(value) {

	if(value == 'R'){
		$('#addRowBtnId').hide();
	} else {
		$('#addRowBtnId').show();
	}
}	
function clearDt(){
	clearAllErrorFields();
	document.getElementById('deliveryTerms').value='';

}	



function changeVat() {
	var totBasicAmt = 0;
	var totFrieghtAmt = 0;
	var totalQty = 0;
	var itemcount = 0;
	var totFreightCalc = 0;
	
	var subTotAmt = 0;
	var finalTotAmt = 0;
	var roundOffAmt = 0;
	var totTaxAmt = 0;
	
	var taxDtlSsize = document.getElementById("totalRowCount2").value;
	for ( var j = 0; j < taxDtlSsize; j++) {
		document.getElementById('taxAmount_' + j).value = 0;
	}

	var size = document.getElementById("totalRowCount").value;
	
	for ( var i = 0; i < size; i++) {

		if (document.getElementById("rowHiddenId_" + i) != null) {

			if (document.getElementById("poItemId_" + i).value != null
					&& document.getElementById("poItemId_" + i).value != "" 
					&& document.getElementById("poOrderQty_" + i).value !="") {
					
				totBasicAmt += parseFloat(document.getElementById("poItemAmount_" + i).value);
				totFrieghtAmt += parseFloat(document.getElementById("freightAmt_" + i).value);
				if(document.getElementById("freightAmtCalc_" + i).value != ""){
					totFreightCalc += parseFloat(document.getElementById("freightAmtCalc_" + i).value);
				}
				
				totalQty += parseInt(document.getElementById("poOrderQty_"+ i).value);
				itemcount += 1;
				//For Cst Calcuation start
				if(document.getElementById('cstType').value == 2){
					if(document.getElementById('edTaxId_' + i).value == ""){
						document.getElementById('exciesDuty_'+i).value = 0;
					}
				}
				
				if(document.getElementById('cstType').value == 1){
					if(document.getElementById('cstTaxId_' + i).value != ""){
						document.getElementById('cst_' + i).value = (parseFloat(document.getElementById('poItemAmount_'+i).value) * 
						parseFloat(document.getElementById('cstTaxPer_'+i).value)) / 100;
					}
				}else{

					if(document.getElementById('cstTaxId_' + i).value != ""){
						document.getElementById('cst_' + i).value = (parseFloat(document.getElementById('exciesDuty_' + i).value) 
								+ parseFloat(document.getElementById('poItemAmount_'+i).value)) * 
								parseFloat(document.getElementById('cstTaxPer_'+i).value) / 100;
					}
				}
				//Cst Calculation end
				//Vat Calculation Start
				if(document.getElementById('vatType').value == 2){
					if(document.getElementById('edTaxId_' + i).value == ""){
						document.getElementById('exciesDuty_'+i).value = 0;
					}
				}
				
				if(document.getElementById('vatType').value == 1){
					if(document.getElementById('vatTaxId_' + i).value != ""){
						document.getElementById('vat_' + i).value = (parseFloat(document.getElementById('poItemAmount_'+i).value) * 
						parseFloat(document.getElementById('vatTaxPer_'+i).value)) / 100;
					}
				}else{

					if(document.getElementById('vatTaxId_' + i).value != ""){
						document.getElementById('vat_' + i).value = (parseFloat(document.getElementById('exciesDuty_' + i).value) 
								+ parseFloat(document.getElementById('poItemAmount_'+i).value)) * 
								parseFloat(document.getElementById('vatTaxPer_'+i).value) / 100;
					}
				}
				//Vat Calculation End
				
				for ( var j = 0; j < taxDtlSsize; j++) {
				
					if (document.getElementById("rowHiddenId2_" + j) != null) {

						if ((parseInt(document.getElementById("taxId_" + j).value) == parseInt(document
								.getElementById('vatTaxId_' + i).value))) {
							var totVatAmt = parseFloat(document.getElementById('taxAmount_' + j).value)
									+ parseFloat(document.getElementById("vat_" + i).value);
							document.getElementById('taxAmount_' + j).value = getDefaultRoundedValue(totVatAmt);
						}

						if ((parseInt(document.getElementById("taxId_" + j).value) == parseInt(document
								.getElementById('edTaxId_' + i).value))) {
							var totEdAmt = parseFloat(document.getElementById('taxAmount_' + j).value)
									+ parseFloat(document.getElementById("exciesDuty_"+ i).value);
							document.getElementById('taxAmount_' + j).value = getDefaultRoundedValue(totEdAmt);
						}
						if ((parseInt(document.getElementById("taxId_" + j).value) == parseInt(document
								.getElementById('cstTaxId_' + i).value))) {
							var totCstAmt = parseFloat(document.getElementById('taxAmount_' + j).value)
									+ parseFloat(document.getElementById("cst_" + i).value);
							document.getElementById('taxAmount_' + j).value = getDefaultRoundedValue(totCstAmt);
						}
						if(document.getElementById('taxAmount_' + j).value > 0 ){
							$('#'+parseInt(document.getElementById("taxId_" + j).value)).show();
						}else{
							$('#'+parseInt(document.getElementById("taxId_" + j).value)).hide();
						}
					}
				}

			}
		}
	}

	var taxDtlSsize = document.getElementById("totalRowCount2").value;
	for ( var k = 0; k < taxDtlSsize; k++) {
		totTaxAmt += parseFloat(document.getElementById('taxAmount_' + k).value);
		
	}
	subTotAmt = totFrieghtAmt + totBasicAmt + totTaxAmt;
	finalTotAmt = getRoundedQty(subTotAmt);
	roundOffAmt = finalTotAmt - parseFloat(subTotAmt);

	document.getElementById("noItems").value = itemcount;
	document.getElementById("totalQty").value = getRoundedQty(totalQty);
	document.getElementById("totBasic").value = getRoundedValue(totBasicAmt);
	document.getElementById("totFreightAmt").value = getRoundedValue(totFrieghtAmt);
	document.getElementById("totFreightCalc").value = getRoundedValue(totFreightCalc);
	document.getElementById('subTotal').value = getRoundedValue(subTotAmt);
	document.getElementById('roundOf').value = getRoundedValue(roundOffAmt);
	document.getElementById("totalAmount").value = getRoundedQty(finalTotAmt);
	
}


</script>

<form:hidden path="poId"/>
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%"><spring:message code="po.No"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="poNo"	maxlength="20" cssClass="textField" title="PO No" readonly="true"  />
			<a href="#" onclick="purchaseOrdLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="BranchMaster.lookuptitle"/>
			height="19" width="19" title="PO Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt" id="poNoerrId">
			<form:errors path="poNo"/></span>
		</td>
		
		<td class="labelBg" width="20%"><spring:message code="po.date"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="poDateStr" cssClass="textFieldDate" 
					maxlength="10" title="PO Date" />&nbsp;<img
				id="dateImg" width="19" height="19" border="0" align="absmiddle"
				src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
				title="Calendar" /><script type="text/javascript">
										var cal = new Zapatec.Calendar.setup({
											inputField:"poDateStr",
											ifFormat:"%d/%m/%Y",
											button:"dateImg",
											showsTime:false
										});
									</script>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt" id="poDateStrerrId">
			<form:errors path="poDateStr"/></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="po.type"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo">
			<c:choose>
			<c:when  test="${command.poId eq null or command.poId eq ''}">
				<form:radiobuttons path="poType" onclick="poTypechange();"
				items="${pageContainer.poType}" itemLabel="label"
				itemValue="value" title="PO Type" />
			</c:when>
			<c:otherwise>
				<form:hidden path="poType"/>
				<span>
					<c:forEach items="${pageContainer.poType}" var="poTypeObj" varStatus="index">
						<c:if test="${command.poType eq poTypeObj.value}">
							${poTypeObj.label}
						</c:if>
					</c:forEach>
				</span>
			</c:otherwise>
			</c:choose>
			
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="poTypeerrId">
			<form:errors path="poType"/></span>
		</td>
		
		<td class="labelBg"><spring:message code="Common.supplier"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="supplierId" 
			items="${pageContainer.supplierList}" cssClass="selectField"
			itemLabel="label" itemValue="lableValue" title="Supplier" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="supplierIderrId">
			<form:errors path="supplierId"/></span>
		</td>
    </tr>
    <tr>
		<td class="labelBg"><spring:message code="billing.to"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="billingId" items="${pageContainer.branchList}" 
			itemLabel="label" itemValue="lableValue" title="Supplier" cssClass="selectField"/>
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="billingIderrId">
			<form:errors path="billingId"/></span>
		</td>
		
		<td class="labelBg"><spring:message code="shipping.to"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="shippingId" items="${pageContainer.stockAreaList}" 
			itemLabel="label" itemValue="lableValue" title="Supplier" cssClass="selectField"/>
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="shippingIderrId">
			<form:errors path="shippingId"/></span>
		</td>
    </tr>
    <tr>
		<td class="labelBg"><spring:message code="Common.supplier" />
			<spring:message code="Common.refer"/>
		</td>
		<td class="labelInfo"><form:input path="supplierRef" 
			maxlength="50" cssClass="textField" title="supplier Reference" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="supplierReferrId">
			<form:errors path="supplierRef"/></span>
		</td>
		
		<td class="labelBg">Other <spring:message code="Common.refer"/>
		</td>
		<td class="labelInfo"><form:input path="otherRef" 
			maxlength="100" cssClass="textField" title="other Reference" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="otherReferrId">
			<form:errors path="otherRef"/></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="dispatch.mode" /></td>
		<td class="labelInfo"><form:input path="dispatchMode" 
			maxlength="50" cssClass="textField" title="Dispatch Mode" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="dispatchModeerrId">
			<form:errors path="dispatchMode"/></span>
		</td>
		
		<td class="labelBg">Other <spring:message code="po.destination"/></td>
		<td class="labelInfo"><form:input path="poDistination" 
			maxlength="50" cssClass="textField" title="Destination" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="poDistinationerrId">
			<form:errors path="poDistination"/></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="po.delTerms" /></td>
		<td class="labelInfo"><form:input path="deliveryTerms" onclick="clearDt();"
			maxlength="50" cssClass="textField" title="Delivery Terms" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="deliveryTermserrId">
			<form:errors path="deliveryTerms"/></span>
		</td>
		
		<td class="labelBg"><spring:message code="po.payTerms"/></td>
		<td class="labelInfo"><form:input path="paymentTerms" 
			maxlength="50" cssClass="textField" title="Payment Terms" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="paymentTermserrId">
			<form:errors path="paymentTerms"/></span>
		</td>
	</tr>
	<tr>
		<td class="labelBg">VAT For
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="vatType" onchange="changeVat();"
			items="${pageContainer.vatTypeList}" cssClass="selectField"
			itemLabel="label" itemValue="value" title="vatType" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="vatTypeerrId">
			<form:errors path="vatType"/></span>
		</td>
		
		<td class="labelBg">CST For
			<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="cstType" onchange="changeVat();"
			items="${pageContainer.cstTypeList}" cssClass="selectField"
			itemLabel="label" itemValue="value" title="cstType" />
		</td>
		<td class="errTD"><span class="errorMsgTxt" id="cstTypeerrId">
			<form:errors path="cstType"/></span>
		</td>
		
	</tr>
    <tr>
		 <td colspan=6>
	  		 <jsp:include flush="true"	page="PurchaseOrderDtl.jsp" />
	 	</td>
 	</tr>
	<tr id="addRowBtnId">
		<td colspan="6">
			<div style="btnPlace">
				<spring:message code="Button.addRows" var="addToolTip" />
	            <spring:message code="Button.removeRows" var="removToolTip" />
                 <c:if test="${command.poType eq 'N'}">				
                   <button  type="button" class="button" name="button" title="${addToolTip}"
					onclick="addRowIdOldNew();" id="button"><spring:message
					code="Button.addRows" /></button>
					</c:if>
				<button type="button" class="button" name="button" title="${removToolTip}"
					onclick="deleteRow();" id="button"><spring:message
					code="Button.removeRows" /></button>
			</div>
		</td>
	</tr>
	
		 <tr valign="top">
			<td colspan="4">
				<table width="100%"  id="large" border="1" cellpadding="2" cellspacing="0" 
					bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="left">
					<tr>
						<td class="labelBgBoldLeft" width="25%"><spring:message code="Common.noofItem" /></td>	
						<td class="labelInfo"><form:input path="noItems" readonly="true"
							maxlength="10" cssClass="textAmtField" title="No Of Items" /></td>
						<td class="labelBgBoldLeft" >Actual Freight Amount</td>
						<td class="labelInfo" ><form:input path="totFreightCalc" readonly="true"
							maxlength="20" cssClass="textAmtField" title="Total Fright Amount" /></td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.totalQty"/></td>
						<td class="labelInfo" colspan="3"><form:input path="totalQty" readonly="true"
							maxlength="20" cssClass="textAmtField" title="Total Qty" /></td>
					</tr>
					
				</table>
			</td>
			<td colspan="2">
				<table width="88%"  id="large" border="1" cellpadding="2" cellspacing="0" 
					bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="left">
					<tr>
						<td class="labelBgBoldLeft" width="77%"><spring:message code="Common.totalAmt"/></td>
						<td class="labelInfo" colspan="2"><form:input path="totBasic" 
						readonly="true" 
							maxlength="20" cssClass="textAmtField"  /></td>						
					</tr>

					<c:forEach items="${pageContainer.poTaxDtlList}" var="poTaxDtlObj" varStatus="indexCount2"> 
					<input type="hidden" id="rowHiddenId2_${indexCount2.index}" name="rowHiddenId2_${indexCount2.index}" value="${indexCount2.index}" />
							<input type="hidden" id="taxId_${indexCount2.index}" name="taxId_${indexCount2.index}" value="${poTaxDtlObj.taxId}" />
							
					<tr id= "${poTaxDtlObj.taxId}">
					
						<td class="labelBgBoldLeft">${poTaxDtlObj.taxName}</td>
						<td  class="labelInfo" align="center">
						<input type="text"
							name="taxAmount_${indexCount2.index}" 
							id="taxAmount_${indexCount2.index}" class="textAmtField"
							readonly="readonly" value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_CURRENCY_PATTERN}"
							value="${poTaxDtlObj.taxAmount}" />" />
							
						</td>
						
					</tr>
			
					
					</c:forEach>

					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.freight"/></td>
						<td class="labelInfo"><form:input path="totFreightAmt" onkeyup="changeFm();" 
							maxlength="8" cssClass="textAmtField" title="Freight Amount"  /></td>
						<td class="errTD">
						 <span class="errorMsgTxt" id="totFreightAmterrId"></span></td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.disAmount"/></td>
						<td class="labelInfo"><form:input path="totDiscAmt" onkeyup="changeFm();" 
							maxlength="8" cssClass="textAmtField" title="Total Discount Amount"  /></td>
						<td class="errTD">
						 <span class="errorMsgTxt" id="totDiscAmterrId"></span></td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.subTot"/></td>
						<td class="labelInfo" colspan="2"><form:input path="subTotal" readonly="true"
							maxlength="20" cssClass="textAmtField" title="Sub Total" /></td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.roundoff"/></td>
						<td class="labelInfo" colspan="2"><form:input path="roundOf" readonly="true"
							maxlength="20" cssClass="textAmtField" title="roundOf"  /></td>						
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.total"/></td>
						<td class="labelInfo" colspan="2"><form:input path="totalAmount" readonly="true"
							maxlength="20" cssClass="textAmtField" title="Total" /></td>
					</tr>
				</table>
			</td>
		</tr> 
	<tr>
		<td class="labelInfo" colspan="6" align="center">
			<spring:message code="Button.save" var="saveToolTip" />	
			<c:if test="${pageContainer.showSaveButton}">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
					onclick="save();" title="Save">
				<spring:message code="Button.save"/>
			</button>	</c:if>
	
	 		<spring:message code="Button.clear" var="resetToolTip" />
			<c:if test="${pageContainer.showPrintButton}">
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="print();" title="Print"><spring:message code="Button.print" /></button> </c:if>

			<button type="button" class="button" name="loginButton"
					onclick="submitForm('');" title="Reset" id="resetBtnId">
				<spring:message code="Button.reset"/>
			</button>
		</td>
	</tr>
</table>
</div>

<script type="text/javascript">

if(document.getElementById('poId').value == ""){
	var taxDtlSsize = document.getElementById("totalRowCount2").value;
	for ( var k = 1; k <= taxDtlSsize; k++) {
		$('#'+k).hide();
	}
}else{
	var taxDtlSsize = document.getElementById("totalRowCount2").value;
	
	for ( var k = 0; k < taxDtlSsize; k++) {
		if(document.getElementById('taxAmount_' + k).value > 0){
			$('#'+document.getElementById('taxId_'+k).value).show();
		}else{
			$('#'+document.getElementById('taxId_'+k).value).hide();
		}
	}
}

var clearFlag=false;
function clearField(){
	if(clearFlag){
		document.getElementById('poNo').value='';
	}
	clearFlag=false;
}

if('${command.poId}' != ''){
	document.getElementById('poNo').readOnly=true;
	clearFlag=false;
} else {
	 clearFlag='${pageContainer.isAutoGen}';
}

if('${pageContainer.reportSuccessMsg}' == 'Records') {
	showReportPopup();
}




</script>