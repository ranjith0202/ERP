<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript">

function changeTotal(){
	 var size=document.getElementById("totalRowCount").value;
	 var amount=0;
	 var totalAmount=0; 
	 var Amt=0;
	 var totAmt=0; 
	 var balAmt=0;
 	for(var i=0;i<size;i++){
 		
 		 if(document.getElementById("rowHiddenId_"+i)!=null){
 			 
 			if( document.getElementById("payAmount_"+i).value != null && 
 					document.getElementById("payAmount_"+i).value != ""){
 				balAmt = parseFloat(document.getElementById("balanceAmount_"+i).value);
 				Amt = parseFloat(document.getElementById('payAmount_'+i).value);
 			   
 			  if(Amt>balAmt){
 				 document.getElementById("payAmount_"+i+"errId").innerHTML ="Balance Amount Should Not Greater than Pay Amount";
 				 document.getElementById("payAmount_"+i).value='';
  				
  			   }else{
  				 document.getElementById("payAmount_"+i+"errId").innerHTML ="";
  			   }
 				if(Amt != null && Amt != ""){
 					totAmt=totAmt+parseFloat(Amt);
 			  }
 	 		}
 		 }
 		
	}
 document.getElementById("totalAmount").value=getRoundedQty(totAmt);
 
}

</script>

<input type="hidden" id="rowIndex" name="rowIndex" />
<input type="hidden" name="totalRowCount" id="totalRowCount" />
<input type="hidden" name="purPayDtlListSize" id="purPayDtlListSize"
	value="${pageContainer.purPayDtlListSize}" />

<div>
<table id="tableID" width="100%" id="large" border="1" cellpadding="5"
	cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
	class="tabTableGridBorder">

	<tr>

		<td class="labelBgBold" align="center" width="5%"><input
			type="checkbox" name="selectAll" title="select" id="selectAll"
			value="A" onclick="selectAllRow();" /> <spring:message
			code="Common.all" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message
			code="Pi.InvNo" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message
			code="Grn.inDate" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message
			code="po.dueDate" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message
			code="Common.invoiceAmount" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message
			code="Common.paidAmount" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message
			code="Common.balAmount" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message
			code="Common.payAmount" /></td>

	</tr>

	<c:forEach items="${pageContainer.purPayDtlList}" var="purPayObj"
		varStatus="indexCount">

		<tr>

			<td class="labelInfo" align="center"><input type="hidden"
				id="rowHiddenId_${indexCount.index}"
				name="rowHiddenId_${indexCount.index}" value="${indexCount.index}" />
			<input type="hidden" id="invoiceId_${indexCount.index}"
				name="invoiceId_${indexCount.index}" value="${purPayObj.invoiceId}" />
			<input type="checkbox" name="select_${indexCount.index}"
				title="select" id="select_${indexCount.index}"
				onclick="selectRow('${indexCount.index}');" value="S" /></td>
			<td>${purPayObj.invoiceNo}</td>
			<td align="center"><input class="textFieldDate"
				name="invoiceDateString_${indexCount.index}"
				id="invoiceDateString_${indexCount.index}" maxlength="10"
				readonly="readonly" title="Invoice Date"
				value="${purPayObj.invoiceDateString}" /></td>
			<td align="center"><input class="textFieldDate"
				name="dueDateString_${indexCount.index}"
				id="dueDateString_${indexCount.index}" maxlength="10"
				readonly="readonly" title="Due Date"
				value="${purPayObj.dueDateString}" /></td>
			<td align="right"><input class="textAmtField"
				name="invoiceAmount_${indexCount.index}"
				id="invoiceAmount_${indexCount.index}" maxlength="10"
				readonly="readonly" title="Invoice Amount"
				value="${purPayObj.invoiceAmount}" /></td>
			<td align="right"><input class="textAmtField"
				name="paidAmount_${indexCount.index}"
				id="paidAmount_${indexCount.index}" maxlength="10"
				readonly="readonly" title="Paid Amount"
				value="${purPayObj.paidAmount}" /></td>

			<td align="right"><input class="textAmtField"
				name="balanceAmount_${indexCount.index}"
				id="balanceAmount_${indexCount.index}" maxlength="10"
				readonly="readonly" title="Bal Amount"
				value="${purPayObj.balanceAmount}" /></td>
			<td class="labelInfo" align="right"><input type="text"
				name="payAmount_${indexCount.index}"
				id="payAmount_${indexCount.index}" class="textAmtField"
				value="<fmt:formatNumber pattern="######0.00" value="${purPayObj.payAmount}" />"
				maxlength="10" onkeyup="changeTotal();" /> <span class="errorMsgTxt"
				id="payAmount_${indexCount.index}errId"></span></td>

		</tr>
	</c:forEach>
</table>
</div>

<script type="text/javascript">

	if ('${pageContainer.purPayDtlListSize}' > 0) {
		
		document.getElementById('totalRowCount').value = '${pageContainer.purPayDtlListSize}';
	}
	

var k = 1;
var tagName="";
var gridSize=document.getElementById('purPayDtlListSize').value;

if(gridSize > 0)
  {	
	 k=gridSize;
  }


document.getElementById("totalRowCount").value=k;

function deleteRow() {	
	
	var rowCount = document.getElementById('totalRowCount').value;
	removeConfirm('tableID',rowCount,'select_');
	changeTotal();
}

function selectRow(rowId){

	if(document.getElementById('select_'+rowId).checked){
		
		var rowCount = document.getElementById('totalRowCount').value;
		document.getElementById('selectAll').checked = true;
		for(var i=0;i<rowCount;i++) {
			if(null !=document.getElementById('select_'+i)) {
				if(document.getElementById('select_'+i).checked){
					
				} else {
					document.getElementById('selectAll').checked = false;
				}
			}
		}
	} else {
		document.getElementById('selectAll').checked = false;
	}
}

function selectAllRow(){
	var rowCount = document.getElementById('totalRowCount').value;
	if(document.getElementById('selectAll').checked){
		for(var i=0;i<rowCount;i++) {
			if(null !=document.getElementById('select_'+i)){
				document.getElementById('select_'+i).checked = true;
			}
		}
	} else {
		for(var i=0;i<rowCount;i++) {
			if(null !=document.getElementById('select_'+i)){
				document.getElementById('select_'+i).checked = false;
			}
		}
	}
}

</script>
