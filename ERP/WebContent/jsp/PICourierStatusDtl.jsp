<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>


	
<script>

</script>

<input type="hidden" id="rowIndex" name="rowIndex"/>
<input type="hidden" name="invoiceListSize" id="invoiceListSize" value="${pageContainer.invoiceListSize}"/>
<input type="hidden" name="totalRowCount" id="totalRowCount" />

<table id="tableID" width="100%" border="1" align="center" cellpadding="3" cellspacing="0"	class="tabTableGridBorder" >
    <tr>
		<td width="3%" class="labelBgBold"><input type="checkbox" name="selectAll"  title="All" id="selectAll" 
			value="A" onclick="selectAllRow();" /><spring:message code="Common.all" />
		</td>
		<td class="labelBgBold" >Grn No</td>
		<td class="labelBgBold" >Grn Date</td>
		<td class="labelBgBold" >Supplier</td>
		<td class="labelBgBold" >Invoice No</td>
		<td class="labelBgBold" >Invoice Date</td>
		<td class="labelBgBold" >Invoice Amount</td>
		<td class="labelBgBold" >Invoice Copy</td>
		<td class="labelBgBold" >Remarks</td>
		<td class="labelBgBold" >Grn Courier Status</td>
		<td class="labelBgBold" width="12%" >Grn Courier Date</td>
	 </tr>
	 
	   <c:forEach items="${pageContainer.invoiceList}" var="invoiceObj" varStatus="indexCount">

	<tr id="newRowId">
		<td class="gridLabelInfo">
	 		<input type="hidden" id="rowHiddenId_${indexCount.index}" name="rowHiddenId_${indexCount.index}" value="${indexCount.index}" />
			
			<input type="hidden" id="purInvId_${indexCount.index}" name="purInvId_${indexCount.index}"  value="${invoiceObj.purInvId}"/>
			<input  type="checkbox"  name="select_${indexCount.index}"	title="select" id="select_${indexCount.index}" 
			onclick="selectRow('${indexCount.index}');"/><br />
			 <span class="errorMsgTxt" id="select_${indexCount.index}errId"></span>
			 
		</td> 			
		<td class="labelInfo">${invoiceObj.grnNo }</td>	
	    <td class="labelInfo">${invoiceObj.grnDateStr}</td>
		<td class="labelInfo" align="left" width="15%">${invoiceObj.supplierName}</td>
		<td class="labelInfo">${invoiceObj.invRefNo}</td>
		<td class="labelInfo">${invoiceObj.invDateStr}</td>
		<td class="labelInfo">${invoiceObj.invAmount}</td>
		<td class="labelInfo">
			<input type="text" name="invCopy_${indexCount.index}" title="Inv Copy" 
				id="invCopy_${indexCount.index}"  class="textFieldMedium"  maxlength="10"
				 value="${invoiceObj.invCopy}" />	
		<span class="errorMsgTxt" id="invCopy_${indexCount.index}errId"></span>
		</td>
		<td class="labelInfo">
			<input type="text" name="remarks_${indexCount.index}" title="remarks" 
				id="remarks_${indexCount.index}"  class="textFieldMedium"  maxlength="10"
				 value="${invoiceObj.remarks}" />	
		<span class="errorMsgTxt" id="remarks_${indexCount.index}errId"></span>
		</td>
		<td class="labelInfo">
			
				<select name="grnCourierStatus2_${indexCount.index}" id="grnCourierStatus2_${indexCount.index}" 
			    class="selectFieldUom"  title="UOM"  >
			    <c:forEach items="${pageContainer.grnCourierList}" var="gridCourierObj" 
			    varStatus="indexCountValue">
				<option value='${gridCourierObj.value}'>${gridCourierObj.label}</option>
						</c:forEach>
			    </select>	
			     <script type="text/javascript">
			    if('${invoiceObj.grnCourierStatus2}' !=''){
		    	 document.getElementById('grnCourierStatus2_${indexCount.index}').value='${invoiceObj.grnCourierStatus2}';
			    }
			   
				</script>
			<span class="errorMsgTxt" id="grnCourierStatus2_${indexCount.index}errId"></span>
		</td>
		<td  class="labelInfo" align="center">
		<input  name="courierDateStr_${indexCount.index}"
				id="courierDateStr_${indexCount.index}"
				value="${invoiceObj.courierDateStr}"
				class="textFieldDate" maxlength="10" title="Courier Date" />&nbsp;<img
				id="dateImg3_${indexCount.index}" width="19" height="19"
				border="0" align="absmiddle"
				src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
				title="Calendar" /><script type="text/javascript">
							var cal = new Zapatec.Calendar.setup({
								inputField : "courierDateStr_${indexCount.index}",
								ifFormat : "%d/%m/%Y",
								button : "dateImg3_${indexCount.index}",
								showsTime : false
							});
						</script><br />
				<span class="errorMsgTxt" id="courierDateStr_${indexCount.index}errId" ></span>
		</td>
      </tr>
     </c:forEach>
</table>



<script type="text/javascript"> 
var cloneIncrement=1;
var tagName="";
var updateSize=document.getElementById('invoiceListSize').value;
if(updateSize > 0){	
	cloneIncrement=updateSize;
}

document.getElementById('totalRowCount').value=cloneIncrement;

function deleteRow() {	
	var rowCount = document.getElementById('totalRowCount').value;
	removeConfirm('tableID',rowCount,'select_');
}




function selectAllRow(){
	var itemCount = 0;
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
function selectRow(rowId){
	itemCount =0;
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
	//	itemCount =document.getElementById('noItems').value;
		document.getElementById('selectAll').checked = false;
		
	}
}



</script> 
