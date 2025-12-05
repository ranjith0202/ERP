
<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/PurchaseOrderController.js"></script>

<script type="text/javascript">
	function itemLookup(thisObj) {

		var rowObj = thisObj.parentNode.parentNode;
		var firstCell = rowObj.cells[0];
		var allElements = firstCell.getElementsByTagName('input');
		var firstInputElement = allElements[0];
		var id = firstInputElement.value;
		document.getElementById('rowIndex').value = id;

		var lookupText = document.getElementById('poItemCode_'+id).value;
		var status = 1;
		var lookupURL ="lookupMaster.htm?lookupName=ItemLookup&lookupText="+lookupText+"&status="+status; 
		openLookup(lookupURL, 'poItemId_' + id,'poItemCode_' + id); 
		/*var lookupURL = "itemNewlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="
				+ lookupText + "&status=" + status;
		openNavigationLookupForTwoValues(lookupURL, 'poItemId_' + id,'poItemCode_' + id);*/
		lookupText = document.getElementById('poItemId_' + id).value;
		var duplicateItemFlag = checkDuplicateId(cloneIncrement, 'poItemId_', id);

		if (lookupText != "" && !duplicateItemFlag) {
			fetchItemCode(lookupText);
		} else {
			document.getElementById('poItemId_' + id).value = "";
			document.getElementById('poItemCode_' + id).value = "";
			document.getElementById('poItemName_' + id).innerHTML = "";
			document.getElementById('poItemUom_' + id).value = "";
			document.getElementById('basic_' + id).value = "";

			document.getElementById('poOrderQty_' + id).value = '';
			document.getElementById('poItemAmount_' + id).value = '';
		}

	}

	function fetchItemCode(poItemId) {

		PurchaseOrderController.getItemCode(poItemId, callbackMethod);

	}

	function callbackMethod(returnData) {

		var indexID = document.getElementById('rowIndex').value;
		document.getElementById('poItemId_' + indexID).value = returnData.itemId;
		document.getElementById('poItemCode_' + indexID).value = returnData.itemCode;
		document.getElementById('poItemName_' + indexID).innerHTML = returnData.itemDisplayName;
		document.getElementById('poItemUom_' + indexID).value = returnData.UOM;
		document.getElementById('basic_' + indexID).value = returnData.itemRate;

		document.getElementById('poOrderQty_' + indexID).value = 0;
		document.getElementById('poItemAmount_' + indexID).value = 0;
		document.getElementById('freightAmt_' + indexID).value = 0;
		document.getElementById('exciesDuty_'+indexID).value = 0;
		document.getElementById('cst_'+indexID).value = 0;
		document.getElementById('vat_'+indexID).value = 0;
		
		document.getElementById('dueDtStr_' + indexID).value = document.getElementById('poDateStr').value;
		
		getTotalAmtandQty();
	}

	function calculation(thisObj) {

		var rowObj = thisObj.parentNode.parentNode;
		var firstCell = rowObj.cells[0];
		var allElements = firstCell.getElementsByTagName('input');
		var firstInputElement = allElements[0];
		var id = firstInputElement.value;

		document.getElementById('rowIndex').value = id;
		var itemId = document.getElementById('poItemId_' + id).value;
		var item = document.getElementById('poOrderQty_' + id).value;
		var flag = isIntValue(item);
		if (!flag) {
			document.getElementById('poOrderQty_' + id + 'errId').innerHTML = "Should be a number";
			document.getElementById('poOrderQty_' + id).value = '0';
		}else{
			document.getElementById('poOrderQty_' + id + 'errId').innerHTML ="";
		}

		if ((itemId == null || itemId == "")) {

			alert("Please Select valid item from Lookup.");

			document.getElementById('poOrderQty_' + id).value = '';

			document.getElementById('poItemAmount_' + id).value = '';
			document.getElementById('"dueDtStr' + id).value = '';
		}else if (document.getElementById('poOrderQty_' + id).value != "" && flag) {
			var poItemId = document.getElementById('poItemId_' + id).value;
			var poItemUom = document.getElementById('poItemUom_' + id).value;
			var qty = document.getElementById('poOrderQty_' + id).value;

			PurchaseOrderController.getItemQtyRate(poItemUom, poItemId, qty,callbackMethod2);
		}
			
	}

	function callbackMethod2(returnData) {
		var id = document.getElementById('rowIndex').value;
		if (null != returnData && returnData != "") {

			var amtVal = trim(returnData[0]);
			document.getElementById('poItemAmount_' + id).value = amtVal;

			document.getElementById('poItemRate_' + id).value = trim(returnData[1]);
			document.getElementById('basic_' + id).value = trim(returnData[2]);
			document.getElementById('freightAmt_' + id).value = trim(returnData[3]);
			document.getElementById('freightAmtCalc_' + id).value = trim(returnData[3]);
			if (trim(returnData[5]) != "0") {
				 
				var edPer = trim(returnData[4]);
				var edID = trim(returnData[5]);
				document.getElementById('edTaxId_' + id).value = parseInt(edID);
				document.getElementById('edTaxPer_' + id).value = edPer;
				document.getElementById('exciesDuty_' + id).value = (parseFloat(amtVal) * parseFloat(edPer)) / 100;
			}

			if (trim(returnData[7]) != "0") {
				var cstPer = trim(returnData[6]);
				var cstID = trim(returnData[7]);
				document.getElementById('cstTaxId_' + id).value = parseInt(cstID);
				document.getElementById("cstTaxPer_" + id).value = cstPer;
				
				if(document.getElementById('cstType').value == 1){
					
					document.getElementById('cst_' + id).value = (parseFloat(amtVal) * parseFloat(cstPer)) / 100;
				}else{
					if(document.getElementById('exciesDuty_'+id).value == ""){
						document.getElementById('exciesDuty_'+id).value = 0;
					}
						document.getElementById('cst_' + id).value = (parseFloat(document.getElementById('exciesDuty_' + id).value) 
								+ parseFloat(amtVal)) * parseFloat(cstPer) / 100;
				}
				
				//document.getElementById('cst_' + id).value = (parseFloat(amtVal) * parseFloat(cstPer)) / 100;
			}

			if (trim(returnData[9]) != "0") {
				
				var vatPer = trim(returnData[8]);
				var vatID = trim(returnData[9]);
				document.getElementById('vatTaxId_' + id).value = parseInt(vatID);
				document.getElementById("vatTaxPer_" + id).value = vatPer;
				
				
			if(document.getElementById('vatType').value == 1){
					
					document.getElementById('vat_' + id).value = (parseFloat(amtVal) * parseFloat(vatPer)) / 100;
				}else{
					if(document.getElementById('exciesDuty_'+id).value == ""){
						document.getElementById('exciesDuty_'+id).value = 0;
					}
						document.getElementById('vat_' + id).value = (parseFloat(document.getElementById('exciesDuty_' + id).value) 
								+ parseFloat(amtVal)) * parseFloat(vatPer) / 100;
				}
				
				//document.getElementById('vat_' + id).value = (parseFloat(amtVal) * parseFloat(vatPer)) / 100;
				
			}
			
			document.getElementById('freightType_'+id).value = trim(returnData[12]);
			document.getElementById('freightPer_'+id).value = trim(returnData[11]);
			document.getElementById('discAmt_'+id).value = 0;
			document.getElementById('discPer_'+id).value = 0;
			getTotalAmtandQty();

		} else {
			alert("Item Rate not fixed for given Order Qty.");

			document.getElementById('poOrderQty_' + id).value = '';
			document.getElementById('poItemRate_' + id).value = '';
			document.getElementById('poItemAmount_' + id).value = '';
			document.getElementById('basic_' + id).value = '';
			
		}

	}

	function getTotalAmtandQty() {
		var vatTaxId = "";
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

	function fetchItemRate(thisObj) {

		var rowObj = thisObj.parentNode.parentNode;
		var firstCell = rowObj.cells[0];
		var allElements = firstCell.getElementsByTagName('input');
		var firstInputElement = allElements[0];
		var indexID = firstInputElement.value;
		document.getElementById('rowIndex').value = indexID;

		var poItemId = document.getElementById('poItemId_' + indexID).value;
		var poItemUom = document.getElementById('poItemUom_' + indexID).value;

		PurchaseOrderController.getItemRate(poItemUom, poItemId,callbackMethod1);

	}
	function callbackMethod1(returnData1) {

		var indexID = document.getElementById('rowIndex').value;
		document.getElementById('basic_' + indexID).value = returnData1;
		document.getElementById('poOrderQty_' + indexID).value = 0;
		document.getElementById('poItemAmount_' + indexID).value = 0;
		document.getElementById('freightAmt_' + indexID).value = 0;
		document.getElementById('discAmt_' + indexID).value = 0;
		getTotalAmtandQty();
	}
	
	function changeFreightDtl(thisObj) {
		var freightAmount = 0;
		var rowObj = thisObj.parentNode.parentNode;
		var firstCell = rowObj.cells[0];
		var allElements = firstCell.getElementsByTagName('input');
		var firstInputElement = allElements[0];
		var indexID = firstInputElement.value;
		document.getElementById('rowIndex').value = indexID;
		var freightAmount = document.getElementById('freightAmt_'+indexID).value;
		var orderQty = document.getElementById('poOrderQty_'+indexID).value;
		var basic =  document.getElementById('basic_'+indexID).value;
		var flag =isFloatValue(document.getElementById('freightPer_'+indexID).value);
		if(orderQty != ""){
			if(!flag){
				document.getElementById('freightPer_'+indexID+'errId').innerHTML = "Invalid Format";
				document.getElementById('freightPer_'+indexID).value = 0 ;
			}else{
				document.getElementById('freightPer_'+indexID).innerHTML = "";
			}
			if(document.getElementById('freightPer_'+indexID).value == ''){
				document.getElementById('freightPer_'+indexID).value = 0 ;
			}
			
			if(orderQty != ""){
				if(document.getElementById('freightType_'+indexID).value == 1){
					//Amount 
					var newFreightAmount = parseFloat(document.getElementById('freightPer_'+indexID).value);
					
					freightAmount = parseFloat(newFreightAmount) * parseFloat(orderQty);
				}else if(document.getElementById('freightType_'+indexID).value == 2){
					//Percentage
					var newFreightAmount = parseFloat(document.getElementById('freightPer_'+indexID).value);
					freightAmount = parseFloat(basic)*parseFloat(newFreightAmount) * parseFloat(orderQty)/100;

				}
			}else{
				document.getElementById('poOrderQty_'+indexID+'errId').innerHTML = "Required";
			}
			
			document.getElementById("freightAmt_"+indexID).value =  getRoundedValue(freightAmount);
			if(document.getElementById("freightAmt_"+indexID).value != ""){
				changeFreightHdr();
			}
		}else{
			document.getElementById('poOrderQty_'+indexID+'errId').innerHTML = "Required";
			document.getElementById('freightPer_'+indexID).value = 0;
		}
		
		
		
	} 
	function clearFreightDtl(thisObj){
		var rowObj = thisObj.parentNode.parentNode;
		var firstCell = rowObj.cells[0];
		var allElements = firstCell.getElementsByTagName('input');
		var firstInputElement = allElements[0];
		var indexID = firstInputElement.value;
		document.getElementById('rowIndex').value = indexID;
		
		document.getElementById('freightPer_'+indexID).value = "0";
		document.getElementById('freightAmt_'+indexID).value = "0";
		changeFreightHdr();
	}
	
	function clearDiscDtl(thisObj){
		var rowObj = thisObj.parentNode.parentNode;
		var firstCell = rowObj.cells[0];
		var allElements = firstCell.getElementsByTagName('input');
		var firstInputElement = allElements[0];
		var indexID = firstInputElement.value;
		document.getElementById('rowIndex').value = indexID;
		
		document.getElementById('discPer_'+indexID).value = "";
		document.getElementById('discAmt_'+indexID).value = "";
		changeFreightHdr();
	}
	
	function changeFreightHdr() {
		
		var subTotAmt = 0;
		var finalTotAmt = 0;
		var roundOffAmt = 0;
		var totTaxAmt = 0;
		var totFrieghtAmt = 0;
		var totBasicAmt = document.getElementById("totBasic").value;
		var totDiscAmt = 0;
		
		var size = document.getElementById("totalRowCount").value;
		for ( var i = 0; i < size; i++) {
			if (document.getElementById("rowHiddenId_" + i) != null && 
					document.getElementById("freightAmt_" + i).value != "") {
				totFrieghtAmt += parseFloat(document.getElementById("freightAmt_" + i).value);
			}
			if (document.getElementById("rowHiddenId_" + i) != null && 
					document.getElementById("discAmt_" + i).value != "") {
				totDiscAmt += parseFloat(document.getElementById("discAmt_" + i).value);
			}
		}
		
		var taxDtlSsize = document.getElementById("totalRowCount2").value;
		for ( var k = 0; k < taxDtlSsize; k++) {
			totTaxAmt += parseFloat(document.getElementById('taxAmount_' + k).value);
		}
		
		//subTotAmt = (parseFloat(totFrieghtAmt) + parseFloat(totBasicAmt) + parseFloat(totTaxAmt))-parseFloat(totDiscAmt);
		subTotAmt = parseFloat(totBasicAmt) - parseFloat(totDiscAmt) + (parseFloat(totFrieghtAmt) +  parseFloat(totTaxAmt));
		finalTotAmt = getRoundedQty(subTotAmt);
		roundOffAmt = finalTotAmt - parseFloat(subTotAmt);
		document.getElementById("totFreightAmt").value = getRoundedValue(totFrieghtAmt);
		//document.getElementById("totFreightCalc").value = getRoundedValue(totFrieghtAmt);
		document.getElementById('subTotal').value = getRoundedValue(subTotAmt);
		document.getElementById('roundOf').value = getRoundedValue(roundOffAmt);
		document.getElementById("totalAmount").value = getRoundedQty(finalTotAmt);
		document.getElementById('totDiscAmt').value = getRoundedValue(totDiscAmt);
	}
	
	
function changeDiscountDtl(thisObj) {
		var discAmount = 0;
		var rowObj = thisObj.parentNode.parentNode;
		var firstCell = rowObj.cells[0];
		var allElements = firstCell.getElementsByTagName('input');
		var firstInputElement = allElements[0];
		var indexID = firstInputElement.value;
		document.getElementById('rowIndex').value = indexID;
		//var orderQty = document.getElementById('poOrderQty_'+indexID).value;
		//var basic =  document.getElementById('basic_'+indexID).value;
		var flag =isFloatValue(document.getElementById('discPer_'+indexID).value);
		
		if(!flag){
			document.getElementById('discPer_'+indexID+'errId').innerHTML = "Invalid Format";
			document.getElementById('discPer_'+indexID).value = 0 ;
		}else{
			document.getElementById('discPer_'+indexID).innerHTML = "";
		}
		
		if(document.getElementById('discPer_'+indexID).value == ''){
			document.getElementById('discPer_'+indexID).value = 0 ;
		}
		
		if(document.getElementById('poOrderQty_'+indexID).value != ""){
			if(document.getElementById('discType_'+indexID).value == 1){
				//Amount 
				var newdiscAmount = parseFloat(document.getElementById('discPer_'+indexID).value);
				
				discAmount = parseFloat(newdiscAmount) * parseFloat(document.getElementById('poOrderQty_'+indexID).value);
			}else if(document.getElementById('discType_'+indexID).value == 2){
				//Percentage
				var newdiscAmount = parseFloat(document.getElementById('discPer_'+indexID).value);
				discAmount = parseFloat(document.getElementById('basic_'+indexID).value) * 
					parseFloat(newdiscAmount) * parseFloat(document.getElementById('poOrderQty_'+indexID).value)/100;
			}
		}else{
			document.getElementById('poOrderQty_'+indexID+'errId').innerHTML = "Required";
			document.getElementById('discPer_'+indexID).value = 0;
		}
		
		
		document.getElementById("discAmt_"+indexID).value = getRoundedValue(discAmount);
		if(document.getElementById("discAmt_"+indexID).value != ""){
			changeFreightHdr();
		}
		
	} 
	
	function clearGridLookup(thisObj){
		var rowObj = thisObj.parentNode.parentNode;
		var firstCell = rowObj.cells[0];
		var allElements = firstCell.getElementsByTagName('input');
		var firstInputElement = allElements[0];
		var indexID = firstInputElement.value;
		document.getElementById('rowIndex').value = indexID;
		document.getElementById('poItemId_'+indexID).value = "";
	}
	
	
</script>


<input type="hidden" id="rowIndex" name="rowIndex" />
<input type="hidden" name="totalRowCount" id="totalRowCount" />
<input type="hidden" name="purchaseDtlListSize" id="purchaseDtlListSize"
	value="${pageContainer.purchaseDtlListSize}" />

<input type="hidden" id="rowIndex2" name="rowIndex2" />
<input type="hidden" name="totalRowCount2" id="totalRowCount2" />
<input type="hidden" name="poTaxDtlListSize" id="poTaxDtlListSize"
	value="${pageContainer.poTaxDtlListSize}" />

<div>
<table id="tableID" width="100%" id="large" border="1" cellpadding="5"
	cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
	class="tabTableGridBorder" align="center">

	<tr>

		<c:choose>
			<c:when test="${command.poType ne null and command.poType eq 'P'}">
				<td class="labelBgBold" align="center" ><input type="checkbox" name="selectAll" 
				title="select" id="selectAll" value="A" onclick="selectAllRow();" /> <spring:message code="Common.all" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Pr.ReqNo" /></td>
			
				<td class="labelBgBold" align="right" width="15%" ><spring:message code="Common.item" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.uom" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="PrRequest.requestQty" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.orderQty" /></td>
				<td class="labelBgBold" align="center" width="12%" ><spring:message code="po.dueDate" /><br> DD/MM/YYYY</td>
				<td class="labelBgBold" align="center"  ><spring:message code="Common.freightType" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.freight" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.discount" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.disAmount" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.rate" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.amount" /></td>
			</c:when>
			<c:otherwise>
				<td class="labelBgBold" align="center"><input
					type="checkbox" name="selectAll" title="select" id="selectAll"
					value="A" onclick="selectAllRow();" /> <spring:message code="Common.all" /></td>
				
				<td class="labelBgBold" align="right" width="17%"><spring:message code="Common.item" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.uom" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.orderQty" /></td>
				<td class="labelBgBold" align="center" width="12%"><spring:message code="po.dueDate" /><br>
				DD/MM/YYYY</td>
				<td class="labelBgBold" align="center"  ><spring:message code="Common.freightType" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.freight" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.discount" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.disAmount" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.rate" /></td>
				<td class="labelBgBold" align="center" ><spring:message code="Common.amount" /></td>
			</c:otherwise>
		</c:choose>

	</tr>

	<c:forEach items="${pageContainer.purchaseDtlList}"
		var="purchaseOrderDtlObj" varStatus="indexCount">
		<tr id=newRowId>

			<td class="labelInfo" align="center">
				<input type="hidden"id="rowHiddenId_${indexCount.index}"
					name="rowHiddenId_${indexCount.index}" value="${indexCount.index}" />
				<input type="hidden" id="poItemId_${indexCount.index}" name="poItemId_${indexCount.index}"
					value="${purchaseOrderDtlObj.poItemId}" /> 
				<input type="hidden" id="prDtlId_${indexCount.index}" name="prDtlId_${indexCount.index}"
					value="${purchaseOrderDtlObj.prDtlId}" /> 
				<input type="hidden" id="prHdrId_${indexCount.index}" name="prHdrId_${indexCount.index}"
					value="${purchaseOrderDtlObj.prHdrId}" /> 
				<input type="hidden" id="poItemRate_${indexCount.index}" name="poItemRate_${indexCount.index}"
					value="${purchaseOrderDtlObj.poItemRate}" /> 
				<input type="hidden" id="exciesDuty_${indexCount.index}" name="exciesDuty_${indexCount.index}"
					value="${purchaseOrderDtlObj.exciesDuty}" /> 
				<input type="hidden" id="cst_${indexCount.index}" name="cst_${indexCount.index}"
					value="${purchaseOrderDtlObj.cst}" />
				 <input type="hidden" id="vat_${indexCount.index}" name="vat_${indexCount.index}"
					value="${purchaseOrderDtlObj.vat}" /> 
				<input type="hidden" id="edTaxId_${indexCount.index}" name="edTaxId_${indexCount.index}"
					value="${purchaseOrderDtlObj.edTaxId}" /> 
				<input type="hidden" id="cstTaxId_${indexCount.index}"
					name="cstTaxId_${indexCount.index}" value="${purchaseOrderDtlObj.cstTaxId}" /> 
				<input type="hidden" id="vatTaxId_${indexCount.index}" name="vatTaxId_${indexCount.index}"
					value="${purchaseOrderDtlObj.vatTaxId}" />
				<input type="hidden" id="edTaxPer_${indexCount.index}" name="edTaxPer_${indexCount.index}"
					value="${purchaseOrderDtlObj.edTaxPer}" /> 
				<input type="hidden" id="cstTaxPer_${indexCount.index}" name="cstTaxPer_${indexCount.index}"
					value="${purchaseOrderDtlObj.cstTaxPer}" />
				<input type="hidden" id="vatTaxPer_${indexCount.index}" name="vatTaxPer_${indexCount.index}"  
					value="${purchaseOrderDtlObj.vatTaxPer}"/>	
				<input type="hidden" id="prNo_${indexCount.index}" name="prNo_${indexCount.index}" 
					value="${purchaseOrderDtlObj.prNo}" /> 
				<input type="hidden" id="freightAmtCalc_${indexCount.index}"
					name="freightAmtCalc_${indexCount.index}" value="${purchaseOrderDtlObj.freightAmtCalc}" /> 
				<input type="checkbox" name="select_${indexCount.index}" title="select" id="select_${indexCount.index}" 
					onclick="selectRow('${indexCount.index}');" value="S" />
			</td>
			<c:if test="${command.poType ne null and command.poType eq 'P'}">
				<td class="labelInfo" align="center" ><span
					id="prNo_${indexCount.index}" xttag="prNoTag">${purchaseOrderDtlObj.prNo}</span>
				</td>
			</c:if>

			<td class="labelInfo" align="left"><input type="text" name="poItemCode_${indexCount.index}" 
				title="Item Code" id="poItemCode_${indexCount.index}" class="textFieldMedium" 
				value="${purchaseOrderDtlObj.itemObj.itemCode}" xttag="itemLookupTag"
				<c:if test="${command.poType ne null and command.poType eq 'P'}"></c:if> />
				<a href="#" xttag="itemLookupIconTag"
				<c:if test="${command.poType ne null and command.poType eq 'P'}">style='display: none;' </c:if>
				onkeyup="clearGridLookup(this);" onclick="itemLookup(this);"><img
				src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
				<spring:message code="BranchMaster.lookuptitle"/> height="19"
				width="19" title="PO Lookup" alt="Lookup" border="0"
				align="absmiddle" /></a>
			<span class="errorMsgTxt" id="poItemCode_${indexCount.index}errId"></span><br>
			<span id="poItemName_${indexCount.index}"
				xttag="poNameTag">${purchaseOrderDtlObj.itemObj.itemDisplayName}
			</span>
			</td>

			<td class="labelInfo" align="center"><select name="poItemUom_${indexCount.index}" title="UOM"
				id="poItemUom_${indexCount.index}" class="selectField"
				xttag="itemUomTag" onchange="fetchItemRate(this);">
				<br />
				<c:forEach items="${pageContainer.uomList}" var="uomObj"
					varStatus="index">
					<option value='${uomObj.lableValue}'>${uomObj.label}</option>
				</c:forEach>
			</select> 
			 <script type="text/javascript">
				if ('${purchaseOrderDtlObj.poItemUom}' != '') {
					document.getElementById('poItemUom_${indexCount.index}').value = '${purchaseOrderDtlObj.poItemUom}';
				}
			</script> 
			<span class="errorMsgTxt" id="poItemUom_${indexCount.index}errId"></span>
			</td>

			<c:if test="${command.poType ne null and command.poType eq 'P'}">
				<td class="labelInfo" align="center"><input type="text"
					name="poReqQty_${indexCount.index}" maxlength="8" readonly="true"
					title="Request Qty" id="poReqQty_${indexCount.index}"
					class="textAmtFieldTiny"
					value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_QTY_PATTERN}"
						value="${purchaseOrderDtlObj.poReqQty}" />" /><br />
				<span class="errorMsgTxt" id="poReqQty_${indexCount.index}errId"></span>
				</td>
			</c:if>

			<td class="labelInfo" align="center"><input type="text"
				name="poOrderQty_${indexCount.index}" maxlength="8"
				title="PO Order Qty" id="poOrderQty_${indexCount.index}"
				class="textAmtFieldTiny" onblur="calculation(this);"
				value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_QTY_PATTERN}"
						value="${purchaseOrderDtlObj.poOrderQty}" />" /><br />
			<span class="errorMsgTxt" id="poOrderQty_${indexCount.index}errId"></span>
			</td>
			<td class="labelInfo" align="center"><input
				name="dueDtStr_${indexCount.index}"
				id="dueDtStr_${indexCount.index}" class="textFieldDate"
				maxlength="10" title="Due Date"
				value="${purchaseOrderDtlObj.dueDtStr}" />&nbsp;<img
						id="dateImg_${indexCount.index}" width="19" height="19" border="0" align="absmiddle"
						src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
						title="Calendar" /><script type="text/javascript">
												var cal = new Zapatec.Calendar.setup({
													inputField:"dueDtStr_${indexCount.index}",
													ifFormat:"%d/%m/%Y",
													button:"dateImg_${indexCount.index}",
													showsTime:false
												});
											</script>
					<br />
			<span class="errorMsgTxt" id="dueDtStr_${indexCount.index}errId">
			${purchaseOrderDtlObj.errMsgDueDate}</span></td>
			
			<td class="labelInfo" align="center">
			<select name="freightType_${indexCount.index}" title="freightType"
				id="freightType_${indexCount.index}" class="selectField"
				 onchange="clearFreightDtl(this);">
				<c:forEach items="${pageContainer.frieghtTypeList}" var="freightObj"
					varStatus="index">
					<option value='${freightObj.value}'>${freightObj.label}</option>
				</c:forEach>
			</select> 
			 <script type="text/javascript">
				if ('${purchaseOrderDtlObj.freightType}' != '') {
					document.getElementById('freightType_${indexCount.index}').value = '${purchaseOrderDtlObj.freightType}';
				}
			</script> <br>
		
			<input name="freightPer_${indexCount.index}" maxlength="5" title="Enter Freight Amount or Percentage Per Pc"
					id="freightPer_${indexCount.index}"  class="textAmtFieldTiny" onblur="changeFreightDtl(this);"
					value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_CURRENCY_PATTERN}" 
					value="${purchaseOrderDtlObj.freightPer}" />" />
				<span class="errorMsgTxt" id="freightPer_${indexCount.index}errId"></span>				    
	   </td>
			
			<td class="labelInfo" align="center">
				<input name="freightAmt_${indexCount.index}" maxlength="10" title="Freight Amt"
					id="freightAmt_${indexCount.index}"  class="textAmtFieldTiny" readonly="readonly" 
					value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_CURRENCY_PATTERN}" 
					value="${purchaseOrderDtlObj.freightAmt}" />" />
				<span class="errorMsgTxt" id="freightAmt_${indexCount.index}errId"></span></td>
				
			<td class="labelInfo" >
			<select name="discType_${indexCount.index}" title="discType"
				id="discType_${indexCount.index}" class="selectField"
				 onchange="clearDiscDtl(this);">
				<c:forEach items="${pageContainer.discountTypeList}" var="discObj"
					varStatus="index">
					<option value='${discObj.value}'>${discObj.label}</option>
				</c:forEach>
			</select> 
			 <script type="text/javascript">
				if ('${purchaseOrderDtlObj.discType}' != '') {
					document.getElementById('discType_${indexCount.index}').value = '${purchaseOrderDtlObj.discType}';
				}
			</script> <br>
			
			<input name="discPer_${indexCount.index}" maxlength="5" title="Enter Discount Amount or Percentage Per Pc"
					id="discPer_${indexCount.index}"  class="textAmtFieldTiny" onblur="changeDiscountDtl(this);"
					value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_CURRENCY_PATTERN}" 
					value="${purchaseOrderDtlObj.discPer}" />" />
				<span class="errorMsgTxt" id="discPer_${indexCount.index}errId"></span>				    
	   </td>
			
			<td class="labelInfo" align="center">
				<input name="discAmt_${indexCount.index}" maxlength="10" title="Discount Amt"
					id="discAmt_${indexCount.index}"  class="textAmtFieldTiny" readonly="readonly" 
					value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_CURRENCY_PATTERN}" 
					value="${purchaseOrderDtlObj.discAmt}" />" />
				<span class="errorMsgTxt" id="discAmt_${indexCount.index}errId"></span></td>
				
				
			<td class="labelInfo" align="center">
				<input name="basic_${indexCount.index}" maxlength="10" title="PO Item Rate"
					id="basic_${indexCount.index}" readonly="readonly" class="textAmtFieldTiny"
					value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_CURRENCY_PATTERN}" 
					value="${purchaseOrderDtlObj.basic}" />" />
				<span class="errorMsgTxt" id="basic_${indexCount.index}errId"></span></td>
			
			<td class="labelInfo" align="center">
				<input type="text" name="poItemAmount_${indexCount.index}" title="PO Item Amount" 
					id="poItemAmount_${indexCount.index}" class="textAmtField" readonly="true"
					value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_CURRENCY_PATTERN}"
					value="${purchaseOrderDtlObj.poItemAmount}" />" /><br />
				<span class="errorMsgTxt" id="poItemAmount_${indexCount.index}errId"></span>
			</td>
		</tr>
	</c:forEach>
</table>
</div>


<script type="text/javascript">


var cloneIncrement=1;
var tagName="";
var updateSize=document.getElementById('purchaseDtlListSize').value;
if(updateSize > 0){	
	cloneIncrement=updateSize;
}
function addRowIdOldNew() {
	
	 $("#newRowId").clone().find("input,span,img,select,script,option").each(function() {       

		 currentId=this.id;
         var splitedTag = currentId.split('_');
         $(this).attr('id',splitedTag[0] +"_"+cloneIncrement);
         $(this).attr('name',splitedTag[0] +"_"+cloneIncrement);
         currentId=this.id;

         if(this.tagName == 'INPUT') {
             
             if(($(this).attr('name')) == ('rowHiddenId_'+cloneIncrement)) {
           		$(this).attr('value',cloneIncrement);
             } else if(($(this).attr('name')) == ('select_'+cloneIncrement)) {
            	 
           		$(this).attr('disabled',false);
             }else if(($(this).attr('name')) == ('dueDtStr_'+cloneIncrement)) {
               		
             } else {
          	   $(this).attr('value','');
             }
          }
         
		if(this.tagName == 'SELECT'){
             
			$(this).attr('name',currentId);
			
 	    }
         
         if(this.tagName == 'OPTION'){
             
             if(($(this).attr('uTag')) == ('uom')) {
            	 
 			}
             
 	    }

      if(this.tagName == 'SPAN') {
    	  if(($(this).attr('ID')) == ('poItemName_'+cloneIncrement)) {
           } else {
        	   $(this).attr('id',currentId+'errId');
        	   $(this).attr('innerHTML',"");
           }
           
         }

   }).end().appendTo("#tableID");
	 
	  var cal = new Zapatec.Calendar.setup( {
			inputField : "dueDtStr_"+cloneIncrement,
			ifFormat : "%d/%m/%Y",
			button : "dateImg_"+cloneIncrement,
			showsTime : true }); 
	 
	 document.getElementById("poItemName_"+cloneIncrement).innerHTML=""; 
	 
	 //clear new row err msg
	 clearAddRowErrMsg(gridErrIdList,cloneIncrement);
	 cloneIncrement++;    
	 
    document.getElementById("totalRowCount").value=cloneIncrement; 
    
        
    
  }
document.getElementById('totalRowCount').value=cloneIncrement;
document.getElementById("totalRowCount2").value = document
.getElementById("poTaxDtlListSize").value;

function deleteRow() {	
	
	var rowCount = document.getElementById('totalRowCount').value;
	removeConfirm('tableID',rowCount,'select_');
	getTotalAmtandQty();
	changeFreightHdr();
}

	function selectRow(rowId) {

		if (document.getElementById('select_' + rowId).checked) {

			var rowCount = document.getElementById('totalRowCount').value;
			document.getElementById('selectAll').checked = true;
			for ( var i = 0; i < rowCount; i++) {
				if (null != document.getElementById('select_' + i)) {
					if (document.getElementById('select_' + i).checked) {

					} else {
						document.getElementById('selectAll').checked = false;
					}
				}
			}
		} else {
			document.getElementById('selectAll').checked = false;
		}
	}

	function selectAllRow() {
		var rowCount = document.getElementById('totalRowCount').value;
		if (document.getElementById('selectAll').checked) {
			for ( var i = 0; i < rowCount; i++) {
				if (null != document.getElementById('select_' + i)) {
					document.getElementById('select_' + i).checked = true;
				}
			}
		} else {
			for ( var i = 0; i < rowCount; i++) {
				if (null != document.getElementById('select_' + i)) {
					document.getElementById('select_' + i).checked = false;
				}
			}
		}
	}
</script>