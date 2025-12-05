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

function checkAmount(thisObj){
	
	var rowObj = thisObj.parentNode.parentNode;
	
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
   	var id=firstInputElement.value;
   	
   	document.getElementById('rowIndexDeduct').value=id;
   var amount=document.getElementById('duductAmount_'+id).value;
   if(amount<=0){
	  document.getElementById('duductAmount_'+id+'errId').innerHTML="Grater than Zero";
   }
   document.getElementById('deductionPer_'+id).value="";
}

function checkdetectPer(thisObj){
	
	var rowObj = thisObj.parentNode.parentNode;
	
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
   	var id=firstInputElement.value;
   	
   	document.getElementById('rowIndexDeduct').value=id;
   var amount=document.getElementById('deductionPer_'+id).value;
   var flag = isFloatValue(document.getElementById('deductionPer_'+id).value);
   var ckeckDeductId =document.getElementById('deductId_'+id).value;
   if(amount <=0 || !flag ){
	  document.getElementById('deductionPer_'+id+'errId').innerHTML="Invalid Format";
   }
   if(flag && document.getElementById('deductionPer_'+id).value !=''
		   && amount>0 && ckeckDeductId != ""){
	   document.getElementById('deductionPer_'+id+'errId').innerHTML="";
	   var totalBasic = document.getElementById('netAmount').value;
	   var deductAmt = parseFloat(totalBasic) * parseFloat(amount) /100;
	   document.getElementById('duductAmount_'+id).value=getDefaultRoundedValue(deductAmt);
	   getTotalDeductAmt();
   }
  
}

function changeDeduction(thisObj){
	
	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
   	var id=firstInputElement.value;
   	document.getElementById('rowIndexDeduct').value=id;
  
   	var duplicateItemFlag =checkDuplicateId(k,'deductId_',id);
   	if(duplicateItemFlag){
   		document.getElementById('deductId_'+id).value="";
   	}
   	document.getElementById('deductId_'+id+'errId').innerHTML="";
  	document.getElementById('duductAmount_'+id).value='';
  	document.getElementById('deductionPer_'+id).value='';
  	var deductId=document.getElementById('deductId_'+id).value;
  	var totalBasic = document.getElementById('netAmount').value;
  	if(deductId !=""){
  		PurchaseInvController.getDeductionDtls(deductId,totalBasic,callbackgetDeduct);
  	}
  	
}

function callbackgetDeduct(returnData){
	var id = document.getElementById('rowIndexDeduct').value;
	 if(null != returnData && returnData != "") {
		 document.getElementById('deductionPer_'+id+'errId').innerHTML="";
		 document.getElementById('duductAmount_'+id+'errId').innerHTML="";
		 document.getElementById('deductionPer_'+id).value=getDefaultRoundedValue(trim(returnData[0]));
		 document.getElementById('duductAmount_'+id).value=getDefaultRoundedValue(trim(returnData[1]));
		
		 
	 }else{
		 document.getElementById('duductAmount_'+id).value="0";
	 }
	 getTotalDeductAmt();
}

function calculation(thisObj) { 
 	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
   	var id=firstInputElement.value;
   
   	document.getElementById('rowIndexDeduct').value=id;
   	var itemId=document.getElementById('deductId_'+id).value;
   	var item =document.getElementById('duductAmount_'+id).value;
  	var flag =isFloatValue(item);
	if(!flag){
	       document.getElementById('duductAmount_'+id+'errId').innerHTML="Invalid Format";
	 }
   	
    if(document.getElementById('duductAmount_'+id).value != '' && flag ){
    	document.getElementById('duductAmount_'+id+'errId').innerHTML="";
    	
   	if(itemId ==null || itemId ==""){
   		
        alert("Please Select valid deduction from Drop down.");

    	document.getElementById('duductAmount_'+id).value='';
		
   	}
   	getTotalDeductAmt();
}
}
function getTotalDeductAmt(){
	 var size=document.getElementById("totalRowCountDet").value;	
	 var amount=0;
	 var totalAmount=0; 
	 var totalDeductAmt=0;
	 var finalAmt =0;
	 var discountAmt = 0;
	 var subTotal = 0;
		 for(var i=0;i<size;i++){
			
			  if(document.getElementById("rowHiddenIdDed_"+i)!=null){
			  if( document.getElementById("deductId_"+i).value != null &&  document.getElementById("deductId_"+i).value != ""){
				  
					  amount= document.getElementById("duductAmount_"+i).value;
					 
					  totalDeductAmt = parseFloat(totalDeductAmt)+parseFloat(amount);  
					  
				}
			  
			}
				 
		 }

	 document.getElementById('totDeductAmt').value=getDefaultRoundedValue(totalDeductAmt);
	 document.getElementById('totDeductCalc').value=getDefaultRoundedValue(totalDeductAmt);
	 finalAmt = document.getElementById('finalAmount').value;
	 finalAmt = parseFloat(finalAmt);
	
	 discountAmt = parseInt(document.getElementById('discountAmt').value);
	 discountAmt = parseFloat(discountAmt);
	 if(isNaN(discountAmt)){
		 discountAmt=0;
	 }
	 subTotal = finalAmt-discountAmt+totalDeductAmt;
	 document.getElementById('subTotal').value=getDefaultRoundedValue(subTotal);
	 totalAmount=subTotal;
	 netAmount = totalAmount;
	 totalAmount = getRoundedQty(netAmount);
	 roundOf =  totalAmount-parseFloat(netAmount) ;
	 document.getElementById('roundOff').value = getRoundedValue(roundOf);
	 document.getElementById("invoiceAmount").value=getRoundedQty(totalAmount);
}
</script>
<input type="hidden" id="rowIndexDeduct" name="rowIndexDeduct"/>
<input type="hidden" name="totalRowCountDet" id="totalRowCountDet" />
<input type="hidden" name="deductListSize" id="deductListSize"
	   value="${pageContainer.deductListSize}" />

<div>
	<table id="tableDedID" width="50%"  id="large" border="1" cellpadding="5" cellspacing="0" 
			bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="left">
		<tr>
					<td class="labelBgBold" align="center" width="10%"><input type="checkbox" name="selectAll" 
						title="select" id="selectAll" value="A" onclick="selectAllRow();" />
						<spring:message code="Common.all" /></td>
					<td class="labelBgBold" align="center" width="40%"><spring:message code="pi.charges"/></td>
					<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.perc"/></td>
					<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.amount"/></td>
		</tr>
		
		<c:forEach items="${pageContainer.deductList}" var="deductListObj" varStatus="indexCount"> 
			<tr id=newRowId>
			
				<td class="labelInfo" align="center">
					<input type="hidden" id="rowHiddenIdDed_${indexCount.index}" name="rowHiddenIdDed_${indexCount.index}" value="${indexCount.index}" />
					<input type="checkbox" name="select_${indexCount.index}"  title="select" id="select_${indexCount.index}" 
					       onclick="selectRow('${indexCount.index}');" value="S"/>
				</td>

				<td  class="labelInfo" align="center">
					<select name="deductId_${indexCount.index}" 
						title="DeductName"  id="deductId_${indexCount.index}" class="selectField" xttag="itemUomTag" onchange="changeDeduction(this)"><br />
					<c:forEach items="${pageContainer.deductionList}" var="deductObj" varStatus="index">
						<option  value='${deductObj.lableValue}'>${deductObj.label}</option>
					</c:forEach>
					</select>
					
					<script type="text/javascript">
						if('${deductListObj.deductId}' != '') {
						  	document.getElementById('deductId_${indexCount.index}').value='${deductListObj.deductId}';
						}
					</script>	
						
					<span class="errorMsgTxt" id="deductId_${indexCount.index}errId"></span>
				</td>
				
				<td  class="labelInfo" align="center">
					<input type="text"  name="deductionPer_${indexCount.index}"  maxlength="5" 
						title="Deduction Percentage"  id="deductionPer_${indexCount.index}" class="textAmtField" 
						 onblur="checkdetectPer(this)";
						value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_QTY_PATTERN}"
						value="${deductListObj.deductionPer}" />" /><br />
					    <span class="errorMsgTxt" id="deductionPer_${indexCount.index}errId"></span>
				</td>
				
				<td  class="labelInfo" align="center">
					<input type="text"  name="duductAmount_${indexCount.index}"  maxlength="15" 
						title="Deduction Amount"  id="duductAmount_${indexCount.index}" class="textAmtField" 
						 onkeyup="calculation(this);" onchange="checkAmount(this)";
						value="<fmt:formatNumber pattern="####${pageContainer.DEFAULT_QTY_PATTERN}"
						value="${deductListObj.duductAmount}" />" /><br />
					    <span class="errorMsgTxt" id="duductAmount_${indexCount.index}errId"></span>
				</td>
				
			</tr>
		</c:forEach>
		
	</table>
</div>

<script type="text/javascript">

var k = 1;
var tagName="";
var gridSize=document.getElementById('deductListSize').value;

if(gridSize > 0)
  {	
	 k=gridSize;
  }

function addRowIdOldNew() {

    $("#newRowId").clone().find("input,a,span,img,select,option,script").each(function() {
    	
    	currentId=this.id;
    	
        var splitedTag = currentId.split('_');
        $(this).attr('id',splitedTag[0] +"_"+k);
        $(this).attr('name',splitedTag[0] +"_"+k);
        currentId=this.id;
    	
        if(this.tagName == 'INPUT') {
	     
           if(($(this).attr('name')) == ('rowHiddenIdDed_'+k)) 
            {
         	   $(this).attr('value',k);
            } else if(($(this).attr('name')) == ('select_'+k)){
         	   $(this).attr('value','S');
         	  
            } else{
        	   $(this).attr('value','');
            }
           	if(($(this).attr('xttag')) == 'itemLookupTag') { 
				 $(this).attr('readonly',false);
			}
         }
        
        if(this.tagName == 'SPAN') {
        	
        	if(($(this).attr('xttag')) == 'prNoTag' ||
        			($(this).attr('xttag')) == 'poNameTag' ||
        			($(this).attr('xttag')) == 'uomSpanTag' ) {
            } else {
	        	$(this).attr('id',currentId+'errId');
            }
        }
		
		if(this.tagName == 'SELECT') {
			
			if(($(this).attr('xttag')) == 'itemUomTag') {       
				$(this).show();
            } 
		 }
    }).end().appendTo("#tableDedID");

  //clear new row err msg
    clearAddRowErrMsg(gridErrIdList,k);
    
    k++;    
    document.getElementById("totalRowCountDet").value=k;
    
}

document.getElementById("totalRowCountDet").value=k;


function deleteRow() {	
	
	var rowCount = document.getElementById('totalRowCountDet').value;
	removeConfirm('tableDedID',rowCount,'select_');

	getTotalDeductAmt();
}

function selectRow(rowId){

	if(document.getElementById('select_'+rowId).checked){
		
		var rowCount = document.getElementById('totalRowCountDet').value;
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
	var rowCount = document.getElementById('totalRowCountDet').value;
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