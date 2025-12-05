<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>
<script type="text/javascript">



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
 				orderQty = parseFloat(document.getElementById("grnOrderQty_"+i).value);
 				Qty = parseFloat(document.getElementById('grnRecdQty_'+i).value);
 			   
 			  if(Qty>orderQty){
 				 document.getElementById("grnRecdQty_"+i+"errId").innerHTML ="Receive Qty Grater than Order Qty";
 				 document.getElementById("grnRecdQty_"+i).value='';
  				
  			   }else{
  				 document.getElementById("grnRecdQty_"+i+"errId").innerHTML ="";
  			   }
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
<input type="hidden" id="rowIndex" name="rowIndex" />
<input type="hidden" id="totalRowCount" name="totalRowCount" />
<input type="hidden" name="grnDtlListSize" id="grnDtlListSize"
	value="${pageContainer.grnDtlListSize}" />

<div>
<table id="tableID" width="90%" id="large" border="1" cellpadding="5"
	cellspacing="0" bordercolor="#b7caf5" bgcolor="#FFFFFF"
	class="tabTableGridBorder" align="center">
	<tr>

		<td class="labelBgBold" align="center" width="7%"> <input type="checkbox"
			 name="selectAll" title="select" id="selectAll" value="A" onclick="selectAllRow();" />
		<spring:message code="Common.all" /></td>
		<td class="labelBgBold" align="center" width="8%"><spring:message code="po.No" /></td>
		<td class="labelBgBold" align="center" width="14%"><spring:message code="item.code" /></td>
		<td class="labelBgBold" align="center" width="30%"><spring:message code="Common.itemname" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.uom" /></td>
		<td class="labelBgBold" align="center" width="8%"><spring:message code="PrRequest.orderedQty" /></td>
		<td class="labelBgBold" align="center" width="13%"><spring:message code="Common.stockarea" /></td>
		<td class="labelBgBold" align="center" width="5%"><spring:message code="Grn.invoiceQty" /></td>
		<td class="labelBgBold" align="center" width="5%"><spring:message code="Grn.recQty" /></td>
		<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.Dep" /></td>

	</tr>

	<c:forEach items="${pageContainer.grnDtlList}" var="grnDtlObj"
		varStatus="indexCount">
		
		<tr>

			<td class="labelInfo" align="center"><input type="hidden" id="rowHiddenId_${indexCount.index}"
				name="rowHiddenId_${indexCount.index}" value="${indexCount.index}" />
			<input type="hidden" id="grnItemId_${indexCount.index}" name="grnItemId_${indexCount.index}" value="${grnDtlObj.grnItemId}" />
			
			<input type="hidden" id="grnDtlId_${indexCount.index}" name="grnDtlId_${indexCount.index}" value="${grnDtlObj.grnDtlId}" />
			<input type="hidden" id="grnHdrId_${indexCount.index}" name="grnHdrId_${indexCount.index}" value="${grnDtlObj.grnHdrId}" />
			<input type="hidden" id="poItemId_${indexCount.index}" name="poItemId_${indexCount.index}" value="${grnDtlObj.grnHdrId}" />
			<input type="hidden" id="poItemUom_${indexCount.index}" name="poItemUom_${indexCount.index}" value="${grnDtlObj.poItemUom}" />
			<input type="hidden" id="poRef_${indexCount.index}" name="poRef_${indexCount.index}" value="${grnDtlObj.poRef}" /> 
			<input type="hidden" id="prePoRecQty_${indexCount.index}" name="prePoRecQty_${indexCount.index}" value="${grnDtlObj.prePoRecQty}" />
			<input type="hidden" id="dbPoRecQty_${indexCount.index}" name="dbPoRecQty_${indexCount.index}" value="${grnDtlObj.dbPoRecQty}" />
			<input type="hidden" id="poDtlId_${indexCount.index}" name="poDtlId_${indexCount.index}" value="${grnDtlObj.poDtlId}" />
			
			<input type="checkbox" name="select_${indexCount.index}" title="select" id="select_${indexCount.index}" 
				   onclick="selectRow('${indexCount.index}');" value="S" />
			</td>
			<td>
				<%-- <input name="poNo_${indexCount.index}" id="poNo_${indexCount.index}" value="${grnDtlObj.poNo}" 
					   readonly="readonly" /><br /> --%>
					 ${grnDtlObj.poNo}
					 <span class="errorMsgTxt" id="poNo_${indexCount.index}errId"></span>
			</td>

			<td class="labelInfo">
				<%-- <input name="itemCode_${indexCount.index}" id="itemCode_${indexCount.index}"
				       value="${grnDtlObj.itemCode}" readonly="readonly" /><br /> --%>
				      ${grnDtlObj.itemCode}
			</td>
			
			<td class="labelInfo">
				<%-- <input name="itemName_${indexCount.index}" id="itemName_${indexCount.index}"
				       value="${grnDtlObj.itemName}" readonly="readonly" /><br /> --%>
				     ${grnDtlObj.itemName}
			</td>
			<td class="gridLabelInfo">
				<%-- <input name="uom_${indexCount.index}" id="uom_${indexCount.index}" 
					   value="${grnDtlObj.uom}" readonly="readonly" /><br /> --%>
					 ${grnDtlObj.uom}
			</td>

			<td class="labelInfo">
				<input name="grnOrderQty_${indexCount.index}" id="grnOrderQty_${indexCount.index}" readonly="readonly"
				      class="textAmtField" value="<fmt:formatNumber pattern="######.00"value="${grnDtlObj.grnOrderQty}" />" /><br />
			</td>

			<td class="labelInfo" align="center">
				<select name="stockAreaId_${indexCount.index}" title="Department" id="stockAreaId_${indexCount.index}" class="selectField">

				<c:forEach items="${pageContainer.stockAreaList}" var="stockObj"	varStatus="index">
					<option value='${stockObj.lableValue}'>${stockObj.label}</option>
				</c:forEach>
			  </select>
					 <script type="text/javascript">
						document.getElementById('stockAreaId_${indexCount.index}').value = '${grnDtlObj.stockAreaId}';
					</script> 
					<span class="errorMsgTxt" id="stockAreaId_${indexCount.index}errId"></span>
			</td>
			
			<td class="labelInfo">
			<c:if test="${command.grnId eq null || command.grnId eq '' }">
				 <input type="text" name="grnInvQty_${indexCount.index}" title="Invoice Quantity" class="textAmtField" 
					   id="grnInvQty_${indexCount.index}" maxlength="10"
					   value="<fmt:formatNumber pattern="######.00" value="${grnDtlObj.grnOrderQty}" />" />
			 </c:if>	
			<c:if test="${command.grnId ne null }">		   
					  <input name="grnInvQty_${indexCount.index}" class="textFieldTiny"  id="grnInvQty_${indexCount.index}"  
				       value="<fmt:formatNumber pattern="######.00"value="${grnDtlObj.grnInvQty}" />" /><br />
			 </c:if>	
			   <span class="errorMsgTxt" id="grnInvQty_${indexCount.index}errId"></span>
			</td>
 
			<td class="labelInfo">
				<input type="text" name="grnRecdQty_${indexCount.index}" id="grnRecdQty_${indexCount.index}" class="textAmtField"
					   value="<fmt:formatNumber pattern="######.00" value="${grnDtlObj.grnRecdQty}" />" 
					   maxlength="10" onkeyup="changeTotal();"/>
			<span class="errorMsgTxt" id="grnRecdQty_${indexCount.index}errId"></span>
			</td>

			<td class="labelInfo" align="center">
				<select name="grnDeptId_${indexCount.index}" title="Department" id="grnDeptId_${indexCount.index}" class="selectField">

				<c:forEach items="${pageContainer.departmentList}" var="depObj"	varStatus="index">
					<option value='${depObj.lableValue}'>${depObj.label}</option>
				</c:forEach>
			  </select>
					 <script type="text/javascript">
						document.getElementById('grnDeptId_${indexCount.index}').value = '${grnDtlObj.grnDeptId}';
					</script> 
					<span class="errorMsgTxt" id="grnDeptId_${indexCount.index}errId"></span>
			</td>

		</tr>
	</c:forEach>
</table>
</div>

<script type="text/javascript">

	if ('${pageContainer.grnDtlListSize}' > 0) {
		
		document.getElementById('totalRowCount').value = '${pageContainer.grnDtlListSize}';
	}
	

var k = 1;
var tagName="";
var gridSize=document.getElementById('grnDtlListSize').value;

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
document.getElementById('selectAll').checked = true;
selectAllRow();
</script>