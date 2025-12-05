<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/PurchaseInvController.js">
</script>

<script type="text/javascript"
	src="<%=request.getContextPath()%><fmt:message key="jspath"/>GridController.js">
	
</script>

<script type="text/javascript">
function changeRate(thisObj){
	
	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
   	var id=firstInputElement.value;
   	document.getElementById('rowIndex').value=id;
   	var itemRate = document.getElementById('itemRate_'+id).value;
   	var flag = isFloatValue(document.getElementById('itemRate_'+id).value);
   	if(!flag || itemRate ==''){
   		document.getElementById('itemRate_'+id+'errId').innerHTML = "Invalid Format";
   	}
   	if(flag && itemRate !=''){
   		document.getElementById('itemRate_'+id+'errId').innerHTML ="";
   		var price = document.getElementById('itemRate_'+id).value;
   		var itemId = document.getElementById('itemId_'+id).value;
   		var invQty = document.getElementById('itemInvQty_'+id).value;
   		var freight = 0;
   		
   		PurchaseInvController.calculatePrice(price,itemId,invQty,callBackMethod);
   	}
	
}

function callBackMethod(returnData){
	var id = document.getElementById('rowIndex').value;
	
	 if(null != returnData && returnData != "") {
		 if(returnData[0] != null){
			 document.getElementById('exdutyAmount_'+id).value=trim(returnData[0]);
		 }
		 if(returnData[1] != null){
			 document.getElementById('vatAmount_'+id).value=trim(returnData[1]);
		 }
		 if(returnData[2] != null){
			 document.getElementById('cstAmount_'+id).value=trim(returnData[2]);
		 }
		 if(returnData[3] != null){
			 document.getElementById('basic_'+id).value=trim(returnData[3]);
		 }
	
		 if(returnData[5] != null){
			 document.getElementById('amount_'+id).value=trim(returnData[5]);
		 }
		 getTotalAmtandQty();
	 }
	 
}

function getTotalAmtandQty(){
	 var size=document.getElementById("totalRowCount").value;	
	 var amount=0;
	 var totalAmount=0; 
	 var Qty=0;
	 var itemcount=0;
	 var totalQty=0; 
	 var totBasic=0;
	 var basic=0;
	 var exciesDuty = 0;
	 var totExciesDuty = 0;
	 var cst = 0;
	 var totCst = 0;
	 var vat = 0;
	 var fright = 0;
	 var totVat = 0;
	 var totVat2 = 0;
	 var totFright = 0;
	 var itemRate = 0;
	 var netAmount =0;
	 var roundOf = 0;
	 var subTotal = 0;
	 var discountAmt = 0;
	 var totDeduction = document.getElementById("totDeductAmt").value;
	 if(totDeduction == null || totDeduction ==''){
		 totDeduction =0;
	 }
	 for(var i=0;i<size;i++){
		
		 if(document.getElementById("rowHiddenId_"+i)!=null){
			 
		  if( document.getElementById("itemId_"+i).value != null &&  document.getElementById("itemId_"+i).value != ""){
			  	amount= document.getElementById("amount_"+i).value;
			  	basic= document.getElementById("basic_"+i).value;
			  	exciesDuty= document.getElementById("exdutyAmount_"+i).value;
			  	cst = document.getElementById("cstAmount_"+i).value;
			  	vat = document.getElementById("vatAmount_"+i).value;
			  	//vat2 = document.getElementById("vat2Amount_"+i).value;
			  	Qty= document.getElementById("itemInvQty_"+i).value;
			  	
			    if(basic != null && basic !=""){
				   basic = getRoundedValue(basic);
				   totBasic = totBasic+parseFloat(basic);
			   }
			   if(exciesDuty != null && exciesDuty !=""){
				   exciesDuty = getRoundedValue(exciesDuty);
				   totExciesDuty = totExciesDuty+parseFloat(exciesDuty)
			   }
			   
			   if(cst != null && cst !=""){
				   cst = getRoundedValue(cst);
				   totCst = totCst+parseFloat(cst)
			   }
			   
			   if(vat != null && vat !=""){
				   vat = getRoundedValue(vat);
				   totVat = totVat+parseFloat(vat)
			   }
			
		
			   totalAmount=totVat+totCst+totExciesDuty+totBasic+totVat2;
			   if(document.getElementById('discountPer').value !=''){
				  var discPer = parseFloat(document.getElementById('discountPer').value);
				  discountAmt = discPer * totalAmount /100;
			   }
			   document.getElementById('discountAmt').value = getDefaultRoundedValue(discountAmt);
			   discountAmt = parseFloat(discountAmt);
			   subTotal = totalAmount-discountAmt+parseFloat(totDeduction);
			   
			   netAmount = totalAmount;
			   totalAmount = getRoundedQty(subTotal);
			   roundOf =  totalAmount-parseFloat(subTotal) ;
			}
		}
		 
	}
 document.getElementById("invoiceAmount").value=getRoundedQty(totalAmount);
 document.getElementById("netAmount").value=getRoundedValue(totBasic);
 document.getElementById("totExdutyAmount").value=getRoundedValue(totExciesDuty);
 document.getElementById("totCstAmount").value=getRoundedValue(totCst);
 document.getElementById("totVatAmount").value=getRoundedValue(totVat);
 document.getElementById("subTotal").value=getRoundedValue(subTotal);
 document.getElementById('roundOff').value = getRoundedValue(roundOf);
 document.getElementById('finalAmount').value = getRoundedValue(netAmount);
}

function calDiscountAmt(){
	var finalAmt = document.getElementById('finalAmount').value;
	var discountPer = document.getElementById('discountPer').value;
	if(document.getElementById('discountPer').value !="" && 
			isFloatValue(document.getElementById('discountPer').value)){
		document.getElementById('discountPererrId').innerHTML="";
		var discountAmt = parseFloat(finalAmt) * parseFloat(discountPer) /100;
		document.getElementById('discountAmt').value=getDefaultRoundedValue(discountAmt);
		var totDeductAmt = document.getElementById('totDeductAmt').value;
		var subTotal = parseFloat(finalAmt)+parseFloat(totDeductAmt)-parseFloat(discountAmt);
		document.getElementById('subTotal').value=getDefaultRoundedValue(subTotal);
		var invAmt = getRoundedQty(subTotal);
		var roundOff = parseFloat(invAmt)-parseFloat(subTotal);
		document.getElementById('roundOff').value = getDefaultRoundedValue(roundOff);
		document.getElementById("invoiceAmount").value=getDefaultRoundedValue(invAmt);
	}else{
		document.getElementById('discountPererrId').innerHTML="Invalid Format";
	}
	
}

function caldiscAmtPer(){
	if(document.getElementById('discountAmt').value !="" && 
				isFloatValue(document.getElementById('discountAmt').value)){
		document.getElementById('discountPer').value = '';
		document.getElementById('discountAmterrId').innerHTML="";
		var finalAmt = document.getElementById('finalAmount').value;
		var discountAmt = document.getElementById('discountAmt').value;
		var totDeductAmt = document.getElementById('totDeductAmt').value;
		var subTotal = parseFloat(finalAmt)+parseFloat(totDeductAmt)-parseFloat(discountAmt);
		document.getElementById('subTotal').value=getDefaultRoundedValue(subTotal);
		var invAmt = getRoundedQty(subTotal);
		var roundOff = parseFloat(invAmt)-parseFloat(subTotal);
		document.getElementById('roundOff').value = getDefaultRoundedValue(roundOff);
		document.getElementById("invoiceAmount").value=getDefaultRoundedValue(invAmt);
	}else{
		document.getElementById('discountAmterrId').innerHTML="Invalid Format";
	}
}

</script>
<input type="hidden" id="rowIndex" name="rowIndex"/>
<input type="hidden" name="gridDetlListSize" id="gridDetlListSize" value="${pageContainer.gridDetlListSize}"/>
<input type="hidden" name="totalRowCount" id="totalRowCount" />

 <table width="90%" border="1" id="tableID" cellpadding="3" cellspacing="0" 
 	    bordercolor="#b7caf5" align="center" bgcolor="#FFFFFF" class="tabTableGridBorder">
	<tr>
	  
	    <td class="labelBgBold" align="center"><spring:message code="item.code" /></td>
	    <td class="labelBgBold" align="center" ><spring:message code="item.name" /></td>
	    <td class="labelBgBold" align="center"><spring:message code="item.uom" /></td>
	    <td class="labelBgBold" align="center"><spring:message code="Grn.invoiceQty" /></td>
	    <td class="labelBgBold" align="center"><spring:message code="Common.rate" /></td>
	     <td class="labelBgBold" align="center"><spring:message code="Common.value" /></td>
	    <td class="labelBgBold" align="center"><spring:message code="Common.excise" /></td>
	     <td class="labelBgBold" align="center"><spring:message code="Common.cst" /></td>
	    <td class="labelBgBold" align="center"><spring:message code="Common.vat" /></td>
	    <td class="labelBgBold" align="center"><spring:message code="Common.amount" /></td>
	    
	</tr>
		
    <c:forEach items="${pageContainer.gridDetlList}" var="gridDtlObj" varStatus="indexCount">	
		<tr>	
			
			<td>
				
				<input type="hidden" id="rowHiddenId_${indexCount.index}"
						name="rowHiddenId_${indexCount.index}" value="${indexCount.index}" />
				
				<input type="hidden" id="purchaseInvDtlId_${indexCount.index}"
						name="purchaseInvDtlId_${indexCount.index}" value="${gridDtlObj.purchaseInvDtlId}" />
					
				<input type="hidden" id="itemId_${indexCount.index}"
						name="itemId_${indexCount.index}" value="${gridDtlObj.itemId}" />
		
				<input  type="hidden"  name="uomId_${indexCount.index}" 
						id="uomId_${indexCount.index}" value="${gridDtlObj.uomId}"/>
				
		    ${gridDtlObj.itemObj.itemCode}
		    </td> 
		    <td>
		      ${gridDtlObj.itemObj.itemDisplayName}
		    </td>
		    <td align="center">
		    ${gridDtlObj.uomObj.uomName}
		    </td>
			<td align="center"> 
				<input  type="text"  class="textFieldQty" name="itemInvQty_${indexCount.index}" 
						id="itemInvQty_${indexCount.index}" maxlength="6" readonly="readonly" 
							title="Qty" value="${gridDtlObj.itemInvQty}" "/> 
			</td> 
			
			<td align="right">
				<input  type="text"  class="textAmtField" name="itemRate_${indexCount.index}" 
						id="itemRate_${indexCount.index}" maxlength="6"
							title="Rate" value="${gridDtlObj.itemRate}" onblur="changeRate(this);"/> 
					<span class="errorMsgTxt" id="itemRate_${indexCount.index}errId"></span>
			</td> 
			<td align="right">
			<input  type="text"  class="textAmtField" name="basic_${indexCount.index}" 
						id="basic_${indexCount.index}" maxlength="6" readonly="readonly"
							title="basic Amount" value="${gridDtlObj.basic}" />
			
			</td>
			<td align="right">
			<input  type="text"  class="textAmtField" name="exdutyAmount_${indexCount.index}" 
						id="exdutyAmount_${indexCount.index}" maxlength="6" readonly="readonly"
							title="Exduty Amount" value="${gridDtlObj.exdutyAmount}" /><br>
			<input  type="text"  class="textFieldQty" name="exDutyPer_${indexCount.index}" 
						id="exDutyPer_${indexCount.index}"  maxlength="6" readonly="readonly"
							title="Exduty Per" value="${gridDtlObj.exDutyPer}" /> %
			
			</td>
			<td align="right">
			<input  type="text"  class="textAmtField" name="cstAmount_${indexCount.index}" 
						id="cstAmount_${indexCount.index}" maxlength="6" readonly="readonly"
							title="CST Amount" value="${gridDtlObj.cstAmount}" /><br>
			<input  type="text"  class="textFieldQty" name="cstPer_${indexCount.index}" 
						id="cstPer_${indexCount.index}"  maxlength="6" readonly="readonly"
							title="CST Per" value="${gridDtlObj.cstPer}" /> %
			
			</td>
			<td align="right">
			<input  type="text"  class="textAmtField" name="vatAmount_${indexCount.index}" 
						id="vatAmount_${indexCount.index}" maxlength="6" readonly="readonly"
							title="Vat Amount" value="${gridDtlObj.vatAmount}" /><br>
			<input  type="text"  class="textFieldQty" name="vatPer_${indexCount.index}" 
						id="vatPer_${indexCount.index}"  maxlength="6" readonly="readonly"
							title="VAT Per" value="${gridDtlObj.vatPer}" /> %
			
			</td>
			
			<td align="right"> 
	
				<input  type="text"  class="textAmtField" name="amount_${indexCount.index}" 
						id="amount_${indexCount.index}" title="Amount"
						value="${gridDtlObj.amount}" readonly="readonly"/>
						
			</td>
		</tr>
   </c:forEach>
  <tr>
  		
	  	<td colspan="3"> </td>
	  	<td class="labelBgBoldLeft" ><spring:message code="Common.total" /></td>
		<td class="labelInfo" ><form:input path="netAmount"
						maxlength="10" readonly="true" cssClass="textAmtField" title="Total Value" /></td>
		<td class="labelInfo" ><form:input path="totExdutyAmount"
						maxlength="10" readonly="true" cssClass="textAmtField" title="Total Exduty Amount" /></td>
		<td class="labelInfo" ><form:input path="totVatAmount"
						maxlength="10" readonly="true" cssClass="textAmtField" title="Total Vat" /></td>
		<td class="labelInfo" ><form:input path="totVatAmount2"
						maxlength="10" readonly="true" cssClass="textAmtField" title="Total Vat2" /></td>
		<td class="labelInfo" ><form:input path="totCstAmount"
						maxlength="10" readonly="true" cssClass="textAmtField" title="Total Cst" /></td>
		<td class="labelInfo" align="right" ><form:input path="finalAmount"
					maxlength="10" readonly="true" cssClass="textAmtField" title="Final Amount" /></td>
	</tr>
	<tr>
	<td colspan="8" ></td>
	<td class="labelBgBoldLeft" ><spring:message code="Common.discount" />
	<spring:message code="Common.discountPer" /></td>
	 <td class="labelInfo" align="right">
			    <input type="text" width="5%" id="discountPer" name="discountPer"
		     		   value="<fmt:formatNumber pattern="####0.00" value="${command.discountPer}"/>"
			     	   maxlength="20"  title="${DiscountToolTip}"  class="textFieldQty"
			     	   onkeyup="calDiscountAmt();" />
			     	   <span id="discountPererrId" class="errorMsgTxt"><form:errors
			           path="discountPer"></form:errors></span></td>
	</tr>
	<tr>		           
	<td colspan="8" ></td>
	<td class="labelBgBoldLeft" ><spring:message code="Common.disAmount" /></td>
	 <td class="labelInfo" align="right">
			    <input type="text" width="5%" id="discountAmt" name="discountAmt" maxlength="20"  
			           onkeyup="caldiscAmtPer();"
			           value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_CURRENCY_PATTERN}" value="${command.discountAmt}"/>"
			           title="${DiscountToolTip}" class="textAmtField" /> 
			     <span id="discountAmterrId" class="errorMsgTxt"><form:errors
			           path="discountAmt"></form:errors></span></td>	
	</tr>
	<tr>
	<td colspan="8"> </td>
	<td class="labelBgBoldLeft" ><spring:message code="pi.totChar" /></td>
	<td class="labelInfo" align="right" ><form:input path="totDeductAmt"
					maxlength="10" readonly="true" cssClass="textAmtField" title="Total Charf" /></td>
	</tr>
	
	<tr>
	<td colspan="8"> </td>
	<td class="labelBgBoldLeft" ><spring:message code="Common.subTot" /></td>
	<td class="labelInfo" align="right" ><form:input path="subTotal"
					maxlength="10" readonly="true" cssClass="textAmtField" title="Sub Total" /></td>
	</tr>
	<tr>
	<td colspan="8"> </td>
	<td class="labelBgBoldLeft" ><spring:message code="Common.roundoff" /></td>
	<td class="labelInfo" align="right" ><form:input path="roundOff"
					maxlength="10" readonly="true" cssClass="textAmtField" title="Round off" /></td>
	</tr>
	<tr>
	<td colspan="8"> </td>
	   <td class="labelBgBoldLeft" ><spring:message code="Common.total" /></td>
	<td class="labelInfo" align="right" ><form:input path="invoiceAmount"
					maxlength="10" readonly="true" cssClass="textAmtField" title="Invoice Amount" /></td>
	</tr>
 </table>  

<script type="text/javascript">
if ('${pageContainer.gridDetlListSize}' > 0) {
	
	document.getElementById('totalRowCount').value = '${pageContainer.gridDetlListSize}';
}
</script>
