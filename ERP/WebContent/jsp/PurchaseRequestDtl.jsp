<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/PurchaseRequestController.js"></script>
	
<script>

function itemLookup(thisObj) {
	
	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
	var id=firstInputElement.value;
    document.getElementById('rowIndex').value=id;
	
	var lookupText = "";
	var status=1;
	var lookupURL = "itemNewlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText+"&status="+status;
   
	openNavigationLookupForTwoValues(lookupURL,'prItemId_'+id,'itemCode_'+id);
	lookupText = document.getElementById('prItemId_'+id).value;  
	
	var duplicateItemFlag =checkDuplicateId(cloneIncrement,'prItemId_',id);
	
	if (lookupText != "" && !duplicateItemFlag) {
		fetchItemCode(lookupText);
	}else{
		document.getElementById('prItemId_'+id).value = "";
		document.getElementById('itemCode_'+id).value = "";
	}
	
	getTotalNumberOfItems()
	getTotalQty('prRequestQty_');
}

	function fetchItemCode(prItemId) {
	
		PurchaseRequestController.getItemCode(prItemId,callBackMethod);
		
	}

	function callBackMethod(returnData) {
		
		var indexID = document.getElementById('rowIndex').value;
		
		document.getElementById('prItemId_'+indexID).value = returnData.itemId;
		document.getElementById('itemName_'+indexID).innerHTML=returnData.itemDisplayName;
		document.getElementById('prItemUom_'+indexID).value=returnData.UOM;

}


</script>

<input type="hidden" id="rowIndex" name="rowIndex"/>
<input type="hidden" name="gridDetlListSize" id="gridDetlListSize" value="${pageContainer.gridDetlListSize}"/>
<input type="hidden" name="totalRowCount" id="totalRowCount" />
<input type="hidden" name="addedAlready" id="addedAlready" />

<div style="padding-bottom: 5px; width: 1280px; max-width: 2000px; max-height: 420px;overflow: auto;" >
<table id="tableID" width="100%" border="1" align="center" cellpadding="3" cellspacing="0"	class="tabTableGridBorder" >
    <tr>
		<td width="5%" class="labelBgBold"><input type="checkbox" name="selectAll"  title="All" id="selectAll" 
			value="A" onclick="selectAllRow();" /><spring:message code="Common.all" />
		</td>
		<td class="labelBgBold">
			<spring:message code="Common.itemCode" />
		</td>
		<td class="labelBgBold">
			<spring:message code="Common.itemName" />
		</td>
		<td class="labelBgBold" >
			<spring:message code="Common.uom" />
		</td>
		
		<td class="labelBgBold" >
			<spring:message code="PrRequest.requestQty"/>
		</td>
		<c:if test="${null ne command.isPoRaised and command.isPoRaised}">
			<td class="labelBgBold" >
				<spring:message code="PrRequest.orderedQty"/>
			</td>
		</c:if>
		<td class="labelBgBold">
			<spring:message code="PrRequest.requestBy" />
		</td>
		<td class="labelBgBold">
			<spring:message code="PrRequest.requestDate" />
		</td>
		<td class="labelBgBold">
			<spring:message code="PrRequest.reason"/>
		</td>
		
	 </tr>
	 
	   <c:forEach items="${pageContainer.gridDetlList}" var="gridDtlObj" varStatus="indexCount">

	<tr id="newRowId">
		<td class="gridLabelInfo">
	 		<input type="hidden" id="rowHiddenId_${indexCount.index}" name="rowHiddenId_${indexCount.index}" value="${indexCount.index}" />
			<input type="hidden" id="prItemId_${indexCount.index}" name="prItemId_${indexCount.index}" value="${gridDtlObj.prItemId}"/>
			<input type="hidden" id="prDtlId_${indexCount.index}" name="prDtlId_${indexCount.index}"  value="${purchaseOrderDtlObj.prDtlId}"/>
			<input  type="checkbox"  name="select_${indexCount.index}"	title="select" id="select_${indexCount.index}" 
			onclick="selectRow('${indexCount.index}');"/><br />
			 <span class="errorMsgTxt" id="select_${indexCount.index}errId"></span>
			 
		</td> 		
		<td class="gridLabelInfo" >			   	       

			<input type="text" name="itemCode_${indexCount.index}"  id="itemCode_${indexCount.index}" title="Item Code"
					value="${gridDtlObj.itemCode}" readonly="readonly" class="textFieldTiny"  maxlength="10"/>
					<a href="#" onclick="itemLookup(this);"><img src="<%=contextPath%><spring:message code="imagepath" />
					i-ico.gif" height="19" width="19" title="Item Lookup" alt="Lookup" border="0" align="absmiddle" /> </a><br />
					
			<span class="errorMsgTxt" id="itemCode_${indexCount.index}errId">${gridDtlObj.purchaseErrMsgBean.errMsgitemCode}</span>				
		</td>

 			<td  class="labelInfo" width="20%"> 
				<span id="itemName_${indexCount.index}" xttag="itemNameTag">${gridDtlObj.itemName}</span>
	       	</td>
 		<td class="gridLabelInfo">
			
				<select name="prItemUom_${indexCount.index}" id="prItemUom_${indexCount.index}" 
			    class="selectFieldUom"  title="UOM"  >
			    <c:forEach items="${pageContainer.uomList}" var="gridUOMObj" 
			    varStatus="indexCountValue">
				<option value='${gridUOMObj.lableValue}'>${gridUOMObj.label}</option>
						</c:forEach>
			    </select>	
			    
			    <script type="text/javascript">
			    if('${gridDtlObj.prItemUom}' !=''){
		    	 document.getElementById('prItemUom_${indexCount.index}').value='${gridDtlObj.prItemUom}';
			    }
			   
				</script>
			
			<span class="errorMsgTxt" id="prItemUom_${indexCount.index}errId">${gridDtlObj.purchaseErrMsgBean.errMsgItemUom}</span>
		</td>

		 <td class="gridLabelInfo">
			<input type="text" name="prRequestQty_${indexCount.index}" title="Requested Quantity" 
				id="prRequestQty_${indexCount.index}"  class="textAmtField"  maxlength="10"
				onkeyup="getTotalQty('prRequestQty_');" value="<fmt:formatNumber pattern="##.00" value="${gridDtlObj.prRequestQty}" />"/>	
		<span class="errorMsgTxt" id="prRequestQty_${indexCount.index}errId">${gridDtlObj.purchaseErrMsgBean.errMsgQty}</span>
		</td>	  
	
		<c:if test="${null ne command.isPoRaised and command.isPoRaised}">
			<td class="gridLabelInfo">
				<input type="text" name="prOrderedQty_${indexCount.index}" title="Ordered Quantity" 
					id="prOrderedQty_${indexCount.index}"  class="textAmtField" 
					value="<fmt:formatNumber pattern="##.##" value="${gridDtlObj.prOrderQty}" />"/> 
					 
			</td>	
		</c:if>
		
		<td class="gridLabelInfo">
			 <input type="text" id="prItemRequestBy_${indexCount.index}" name="prItemRequestBy_${indexCount.index}" title="Request By" 
				 maxlength="50" value="${gridDtlObj.prItemRequestBy}" class="textFieldTiny" />
			<span class="errorMsgTxt" id="prItemRequestBy_${indexCount.index}errId">${gridDtlObj.purchaseErrMsgBean.errMsgrequestByName}</span>
		</td> 
		
		<td class="gridLabelInfo">
			<input type="text" name="prRequiredDateStr_${indexCount.index}" title="Required Date" 
				id="prRequiredDateStr_${indexCount.index}"	value="${gridDtlObj.prRequiredDateStr}" 
				class="textFieldDate" />&nbsp;<img id="dateImg_${indexCount.index}" border="0"
				src="<%=contextPath%><fmt:message key="imagepath"/>cal-ico.gif" title="Calendar" align="absmiddle"/> 
					<script type="text/javascript">
						var cal = new Zapatec.Calendar.setup( {
						inputField : "prRequiredDateStr_${indexCount.index}",
						ifFormat : "%d/%m/%Y",
						button : "dateImg_${indexCount.index}",
						showsTime : true });
					</script><br />
			<span class="errorMsgTxt" id="prRequiredDateStr_${indexCount.index}errId">${gridDtlObj.purchaseErrMsgBean.errMsgrequestDate}</span>
		</td>  
		
		<td class="gridLabelInfo">
			<input type="text" name="prItemReason_${indexCount.index}" title="${prrnToolTip}"  id="prItemReason_${indexCount.index}"
				value="${gridDtlObj.prItemReason}" class="textFieldMedium" maxlength="50"/><br />
			<span class="errorMsgTxt" id="prItemReason_${indexCount.index}errId">${gridDtlObj.purchaseErrMsgBean.errMsgrequestReason}</span>
		</td>
      </tr>
     </c:forEach>
</table>
</div>

<table width="100%" border="0" cellpadding="5" cellspacing="0">
	<tr>
	
	<c:choose>
		<c:when test="${null eq command.isPoRaised || !command.isPoRaised}">
			<td width="20%">
				 <div>
				 	<spring:message code="Button.addRows" var="addToolTip" />
		        	<spring:message code="Button.removeRows" var="removToolTip" />
			
					<button type="button" class="button" name="button" title="${addToolTip}"
						onclick="addRowIdOldNew();" id="button">
					<spring:message	code="Button.addRows" />
					</button>
					<button type="button" class="button" name="button" title="${removToolTip}"
					onclick="deleteRow();"id="button">
					<spring:message code="Button.removeRows" />
					</button>
		 		 </div>
 			</td>
 			
 			<td class="labelBgBoldLeft" width="10%"><spring:message
			code="Common.noofItem" var="noiToolTip" />${noiToolTip}</td>
			<td class="labelInfo" width="10%"><form:input path="noItems"
				readonly="true" maxlength="20" cssClass="textAmtField"
				title="${noiToolTip}" /> 
				<span class="errorMsgTxt" id="noItemserrId"><form:errors
				path="noItems"></form:errors></span></td>		
						
			<td class="labelBgBoldLeft" width="10%"><spring:message code="Common.totalQty" var="tqtyToolTip" />${tqtyToolTip}</td>	
			<td class="labelInfo" width="10%"><input type="text" id="totalQty" name="totalQty" readonly="true" 
				value="<fmt:formatNumber pattern="##.00" value="${command.totalQty}" />" 
				maxlength="20" title="${tqtyToolTip}" class="textAmtField" />
				<span class="errorMsgTxt" id="totalQtyerrId"><form:errors
				path="totalQty"></form:errors></span></td>
		
		</c:when>
		<c:otherwise>
		
			<td class="labelBgBoldLeft" width="10%"><spring:message
			code="Common.noofItem" var="noiToolTip" />${noiToolTip}</td>
			<td class="labelInfo" width="10%"><form:input path="noItems"
				readonly="true" maxlength="20" cssClass="textAmtField"
				title="${noiToolTip}" /> 
				<span class="errorMsgTxt" id="noItemserrId"><form:errors
				path="noItems"></form:errors></span></td>		
						
			<td class="labelBgBoldLeft" width="10%"><spring:message code="Common.totalReqestedQty" var="tqtyToolTip" />${tqtyToolTip}</td>	
			<td class="labelInfo" width="10%"><input type="text" id="totalQty" name="totalQty" readonly="true" 
				value="<fmt:formatNumber pattern="##.00" value="${command.totalQty}" />" 
				maxlength="20" title="${tqtyToolTip}" class="textAmtField" />
				<span class="errorMsgTxt" id="totalQtyerrId"><form:errors
				path="totalQty"></form:errors></span></td>
				
				
		 <td class="labelBgBoldLeft" width="10%"><spring:message code="Common.totalOrderedQty" var="totalOrderedQtyToolTip" />${totalOrderedQtyToolTip}</td>	
			<td class="labelInfo" width="10%"><input type="text" id="totalOrderedQty" name="totalOrderedQty" readonly="true" 
				value="<fmt:formatNumber pattern="##.00" value="${command.totalOrderedQty}" />" 
				maxlength="20" title="${tqtyToolTip}" class="textAmtField" />
				<span class="errorMsgTxt" id="totalOrderedQtyerrId"></td>
		</c:otherwise>
	</c:choose>
 		
 		
 		
 		
	</tr>
 </table>
<script type="text/javascript"> 
var cloneIncrement=1;
var tagName="";
var updateSize=document.getElementById('gridDetlListSize').value;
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
           		//$(this).attr('value',cloneIncrement);
           		$(this).attr('disabled',false);
             }else if(($(this).attr('name')) == ('prItemRequestBy_'+cloneIncrement)
            		 || ($(this).attr('name')) == ('prRequiredDateStr_'+cloneIncrement)) {
            		
               		
             } else {
          	   $(this).attr('value','');
             }
          }
         
		if(this.tagName == 'SELECT'){
             
			$(this).attr('name',currentId);
			
 	    }
         
         if(this.tagName == 'OPTION'){
             
             if(($(this).attr('uTag')) == ('uom')) {
 				//$(this).remove(this.tagName);
 			}
             
 	    }

      if(this.tagName == 'SPAN') {
    	  if(($(this).attr('ID')) == ('itemName_'+cloneIncrement)) {
           } else {
        	   $(this).attr('id',currentId+'errId');
        	   $(this).attr('innerHTML',"");
           }
           
         }

   }).end().appendTo("#tableID");
	 
	 var cal = new Zapatec.Calendar.setup( {
			inputField : "prRequiredDateStr_"+cloneIncrement,
			ifFormat : "%d/%m/%Y",
			button : "dateImg_"+cloneIncrement,
			showsTime : true });
	 
	 document.getElementById("itemName_"+cloneIncrement).innerHTML=""; 
	 
	 //clear new row err msg
	 clearAddRowErrMsg(gridErrIdList,cloneIncrement);
	 cloneIncrement++;    
	 
    document.getElementById("totalRowCount").value=cloneIncrement; 
    
        
    
  }
document.getElementById('totalRowCount').value=cloneIncrement;
getTotalNumberOfItems();

function deleteRow() {	
	
	var rowCount = document.getElementById('totalRowCount').value;
	removeConfirm('tableID',rowCount,'select_');
	//document.getElementById('noItems').value=0;
	getTotalNumberOfItems();
	getTotalQty('prRequestQty_');
}

function getTotalNumberOfItems(){
	
	var itemCount = 0;
	var rowCount = document.getElementById('totalRowCount').value;
	
	for(var i=0;i<rowCount;i++) {
				
		if((null != document.getElementById("rowHiddenId_"+i) && document.getElementById("rowHiddenId_"+i).value != "")
				&& (null != document.getElementById("prItemId_"+i) && document.getElementById("prItemId_"+i).value != "")){
			
			itemCount = parseFloat(itemCount) + parseFloat(1);
		}
	}
	document.getElementById('noItems').value = itemCount
}



function selectAllRow(){
	var itemCount = 0;
	var rowCount = document.getElementById('totalRowCount').value;
	if(document.getElementById('selectAll').checked){
		for(var i=0;i<rowCount;i++) {
			if(null !=document.getElementById('select_'+i)){
				document.getElementById('select_'+i).checked = true;
				if(document.getElementById('prItemId_'+i).value !="" && document.getElementById('prItemId_'+i).value !=null){
					itemCount +=1;
					
				}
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
function selectRow(rowId){
	itemCount =0;
	if(document.getElementById('select_'+rowId).checked){
		
		var rowCount = document.getElementById('totalRowCount').value;
		document.getElementById('selectAll').checked = true;
		for(var i=0;i<rowCount;i++) {
			if(null !=document.getElementById('select_'+i)) {
				if(document.getElementById('select_'+i).checked){
					if(document.getElementById('prItemId_'+i).value !="" && document.getElementById('prItemId_'+i).value !=null){
						itemCount +=1;
						
					}
				} else {
					document.getElementById('selectAll').checked = false;
					
				}
			}
			
		}
		
	} else {
	//	itemCount =document.getElementById('noItems').value;
		document.getElementById('selectAll').checked = false;
		if(document.getElementById('prItemId_'+rowId).value !="" && document.getElementById('prItemId_'+rowId).value !=null){
			itemCount -=1;
			
		}
	}
}



</script> 
