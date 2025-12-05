 <%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/GrnWithoutPoController.js"></script>
	
<script type="text/javascript">

function ckeckReceivedQty(thisObj){
	
	var rowObj = thisObj.parentNode.parentNode;
	
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
   	var id=firstInputElement.value;
   	
   	document.getElementById('rowIndex').value=id;
   var receivedQty=document.getElementById('grnRecdQty_'+id).value;
   var flag= isIntValue(receivedQty);
   if(!flag){
	   document.getElementById('grnRecdQty_'+id+'errId').innerHTML="Should be a Number";
   }
}


function itemLookup(thisObj) { 
	
    var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
    var id=firstInputElement.value;
    document.getElementById('rowIndex').value=id;
    
  	var lookupText ="";
  	var status=1;
  	var lookupURL = "itemNewlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText+"&status="+status;
    openNavigationLookupForFourValues(lookupURL,'grnItemId_'+id,'itemCode_'+id,'itemName_'+id,'poItemUom_'+id);
	lookupText = document.getElementById('grnItemId_'+id).value;
		
	 if (lookupText != "" ) {
		fetchItemCode(lookupText);
	} 
	
     var duplicateItemFlag =checkDuplicateId(k,'grnItemId_',id);
	
	if (lookupText != "" && !duplicateItemFlag) {
		fetchItemCode(lookupText);
	}else{
		document.getElementById('grnItemId_'+id).value = "";
		document.getElementById('itemCode_'+id).value = "";
		document.getElementById('itemName_'+id).value = "";
	} 
	
}

function fetchItemCode(itemId) {
	GrnWithoutPoController.getItemCode(itemId,callbackMethod);
}

function callbackMethod(returnData){

	var indexID = document.getElementById('rowIndex').value;
	document.getElementById('grnItemId_'+indexID).value = returnData.itemId;
	document.getElementById('itemName_'+indexID).innerHTML=returnData.itemDisplayName;
	document.getElementById('poItemUom_'+indexID).value=returnData.UOM;
}


function itemNoChange(thisObj) {
	
	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
    var indexID = firstInputElement.value;
	
	document.getElementById('grnItemId_'+indexID).value = '';
	document.getElementById('itemName_'+indexID).innerHTML= '';

	document.getElementById('poItemUom_'+indexID).value='';
	document.getElementById("grnRecdQty_"+indexID).value = '';
	document.getElementById("grnInvQty_"+indexID).value = '';
	document.getElementById('stockAreaId_'+indexID).value = '';
	changeTotal();
	
}

function changeTotal(){
	
	 var size=document.getElementById("totalRowCount").value;
	 var amount=0;
	 var totalAmount=0; 
	 var Qty=0;
	 var itemcount=0;
	 var totalQty=0; 
	 var orderQty = 0;
 	for(var i=0;i<size;i++){
 		
 		 if(document.getElementById("rowHiddenId_"+i)!=null){
 			 
 			if( document.getElementById("grnRecdQty_"+i).value != null && 
 					document.getElementById("grnRecdQty_"+i).value != ""){
 				Qty = parseInt(document.getElementById('grnRecdQty_'+i).value);
 			   
 			
 				if(Qty != null && Qty != ""){
 		    		totalQty=totalQty+parseFloat(Qty);
 			  }
 			itemcount+=1;
 	 		}
 		 }
 		
	}
 document.getElementById("noItems").value=itemcount;
 document.getElementById("totalQty").value=getRoundedQty(totalQty);
 
}

</script>


<input type="hidden" id="rowIndex" name="rowIndex"/>
<input type="hidden" name="totalRowCount" id="totalRowCount" />
<input type="hidden" name="grnDtlListSize" id="grnDtlListSize"
	   value="${pageContainer.grnDtlListSize}" />

<div>
	<table id="tableID" width="90%"  id="large" border="1" cellpadding="5" cellspacing="0" 
			bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="center">
		
		<tr>
					<td class="labelBgBold" align="center" width="7%"><input type="checkbox" name="selectAll" 
						title="select" id="selectAll" value="A" onclick="selectAllRow();" />
						<spring:message code="Common.all" /></td>
					
					<td class="labelBgBold" align="center" width="14%"><spring:message code="item.code" /></td>
					<td class="labelBgBold" align="center" width="30%"><spring:message code="Common.itemname" /></td>
					<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.uom" /></td>
					<td class="labelBgBold" align="center" width="13%"><spring:message code="Common.stockarea" /></td>
					<td class="labelBgBold" align="center" width="5%"><spring:message code="Grn.invoiceQty" /></td>
					<td class="labelBgBold" align="center" width="5%"><spring:message code="Grn.recQty" /></td>
		</tr>
		
		<c:forEach items="${pageContainer.grnDtlList}" var="grnDtlListObj" varStatus="indexCount"> 
			<tr id=newRowId>
			
				<td class="labelInfo" align="center">
					<input type="hidden" id="rowHiddenId_${indexCount.index}" name="rowHiddenId_${indexCount.index}" value="${indexCount.index}" />
					<input type="hidden" id="grnItemId_${indexCount.index}" name="grnItemId_${indexCount.index}" value="${grnDtlListObj.grnItemId}" />
					<input type="hidden" id="grnHdrId_${indexCount.index}" name="grnHdrId_${indexCount.index}" value="${grnDtlListObj.grnHdrId}" />
					<input type="hidden" id="grnDtlId_${indexCount.index}" name="grnDtlId_${indexCount.index}" value="${grnDtlListObj.grnDtlId}" />
					<input type="checkbox" name="select_${indexCount.index}"  title="select" id="select_${indexCount.index}" 
					       onclick="selectRow('${indexCount.index}');" value="S"/>
				</td>

				<td  class="labelInfo" align="center">
					<input  type="text"  name="itemCode_${indexCount.index}" readonly="readonly"  
					title="Item Code"  id="itemCode_${indexCount.index}" class="textFieldTiny" onchange="itemNoChange(this);"
					value="${grnDtlListObj.itemObj.itemCode}" xttag="itemLookupTag" />
					<a href="#" xttag="itemLookupIconTag"  
						 onclick="itemLookup(this);"><img src="<%=contextPath%><spring:message 
						code="imagepath" />i-ico.gif"<spring:message code="BranchMaster.lookuptitle"/>
						height="19" width="19" title="PO Lookup" alt="Lookup"	border="0" align="absmiddle" /></a><br />
				    <span class="errorMsgTxt" id="itemCode_${indexCount.index}errId"></span>
				</td>
				
				<td  class="labelInfo" align="left"> 
				<span id="itemName_${indexCount.index}" xttag="poNameTag">${grnDtlListObj.itemObj.itemDisplayName}
	       	</span>
				
				</td>
				<td  class="labelInfo" align="center">
					<select name="poItemUom_${indexCount.index}" 
						title="UOM"  id="poItemUom_${indexCount.index}" class="selectField" xttag="itemUomTag" "><br />
					<c:forEach items="${pageContainer.uomList}" var="uomObj" varStatus="index">
						<option  value='${uomObj.lableValue}'>${uomObj.label}</option>
					</c:forEach>
					</select>
						
					<script type="text/javascript">
						if('${grnDtlListObj.poItemUom}' != '') {
						  	document.getElementById('poItemUom_${indexCount.index}').value='${grnDtlListObj.poItemUom}';
						}
					</script>	
						
					<span class="errorMsgTxt" id="poItemUom_${indexCount.index}errId"></span>
				</td>
				<td class="labelInfo" align="center">
				<select name="stockAreaId_${indexCount.index}" title="Stock Area" id="stockAreaId_${indexCount.index}" class="selectField">

				<c:forEach items="${pageContainer.stockAreaList}" var="stockObj"	varStatus="index">
					<option value='${stockObj.lableValue}'>${stockObj.label}</option>
				</c:forEach>
			  </select>
					 <script type="text/javascript">
					 if('${grnDtlListObj.stockAreaId}' != '') {
						document.getElementById('stockAreaId_${indexCount.index}').value = '${grnDtlListObj.stockAreaId}';
					 }
					</script> 
					<span class="errorMsgTxt" id="stockAreaId_${indexCount.index}errId"></span>
			</td>
			<td class="labelInfo">
			<c:if test="${command.grnId eq null || command.grnId eq '' }">
				 <input type="text" name="grnInvQty_${indexCount.index}" title="Invoice Quantity" class="textAmtField" 
					   id="grnInvQty_${indexCount.index}" maxlength="10"
					   value="<fmt:formatNumber pattern="######.00" value="${grnDtlListObj.grnInvQty}" />" />
			 </c:if>	
			<c:if test="${command.grnId ne null }">		   
					  <input name="grnInvQty_${indexCount.index}" class="textAmtField"  id="grnInvQty_${indexCount.index}"  
				       value="<fmt:formatNumber pattern="######.00"value="${grnDtlListObj.grnInvQty}" />" /><br />
			 </c:if>	
			   <span class="errorMsgTxt" id="grnInvQty_${indexCount.index}errId"></span>
			</td>
 
			<td class="labelInfo">
				<input type="text" name="grnRecdQty_${indexCount.index}" id="grnRecdQty_${indexCount.index}" class="textAmtField"
					   value="<fmt:formatNumber pattern="######.00" value="${grnDtlListObj.grnRecdQty}" />" 
					   maxlength="8" onkeyup="changeTotal();" onblur="ckeckReceivedQty(this)"/>
			<span class="errorMsgTxt" id="grnRecdQty_${indexCount.index}errId"></span>
			</td>
			</tr>
		</c:forEach>
	</table>
</div>

<script type="text/javascript">

var k = 1;
var tagName="";
var gridSize=document.getElementById('grnDtlListSize').value;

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
	      
           if(($(this).attr('name')) == ('rowHiddenId_'+k)) 
            {
         	   $(this).attr('value',k);
            } else if(($(this).attr('name')) == ('select_'+k)){
         	   $(this).attr('value','S');
         	  
            } else{
        	   $(this).attr('value','');
            }
           	if(($(this).attr('xttag')) == 'itemLookupTag') { 
				 $(this).attr('readonly',true);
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
		if(this.tagName == 'A') {        	
      		if(($(this).attr('xttag')) == 'itemLookupIconTag') {       
				$(this).show();
            } 
       }
		
		if(this.tagName == 'SELECT') {
			if(($(this).attr('xttag')) == 'itemUomTag') {       
				$(this).show();
            } 
		 }
    }).end().appendTo("#tableID");

   if(document.getElementById("itemUom_"+k) != null) {
    	document.getElementById("itemUom_"+k).innerHTML="";
    }
   
   document.getElementById("itemName_"+k).innerHTML="";
  //clear new row err msg
    clearAddRowErrMsg(gridErrIdList,k);
    k++;    
    document.getElementById("totalRowCount").value=k;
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