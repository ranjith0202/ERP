<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=request.getContextPath()%><fmt:message key="jspath"/>GridController.js">
	
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/ItemRateController.js">
</script>

<script type="text/javascript">


   	function changeFreight(thisObj){
   		
   		var rowObj = thisObj.parentNode.parentNode;
   		var firstCell = rowObj.cells[0];
   	    var allElements = firstCell.getElementsByTagName('input');
   		var firstInputElement = allElements[0];
   	   	var id=firstInputElement.value;
   	   
   	   	document.getElementById('rowIndex').value=id;
   	   
   	 	var basicAmount = document.getElementById('basicAmount_'+id).value;
   	 	var frightAmount =document.getElementById('freightAmt_'+id).value;
   	 	var freighType = document.getElementById('freightType_'+id).value;
   	 	var ferightPer = document.getElementById('frieghtPer_'+id).value;
   	 	var exciseDty = document.getElementById('exciseDty_'+id).value;
   	 	var cst = document.getElementById('cst_'+id).value;
   	 	var vat = document.getElementById('vat_'+id).value;
   	 	if(ferightPer == ''){
   	 		ferightPer = 0;
   	 	}
   	 	if(isFloatValue(ferightPer)){
	   	 	if(freighType == 1){
	   	  		frightAmount =  ferightPer;
	   	  	}else{
	   	  		frightAmount = parseFloat(basicAmount) * parseFloat(ferightPer) / 100;
	   	  	}
   		 document.getElementById('freightAmt_'+id).value = getRoundedValue(frightAmount);
   		 var itemRate = parseFloat(exciseDty) + parseFloat(cst) + parseFloat(vat) + parseFloat(basicAmount) + parseFloat(frightAmount);
	   	 document.getElementById('itemRate_'+id).value = getRoundedValue(itemRate);
	   	 
   	 	}else{
   	 		document.getElementById('frieghtPer_'+id+'errId').innerHtml = "Invalid Format";
   	 	}
   	
   	}
	
	


function changeBasic(thisObj){
	
	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
   	var id=firstInputElement.value;
   
   	document.getElementById('rowIndex').value=id;
   
 	var basicAmount = document.getElementById('basicAmount_'+id).value;
 	var frightAmount =document.getElementById('freightAmt_'+id).value;
 	
  	var basicflag =isFloatValue(basicAmount);
  	
  	var frightflag =isFloatValue(frightAmount);
  	
	if(!basicflag){
	       document.getElementById('basicAmount_'+id+'errId').innerHTML="Should be a number";
	       document.getElementById('basicAmount_'+id).value='';
	 }
	if(!frightflag){
		
		 document.getElementById('freightAmt_'+id+'errId').innerHTML="Should be a number";
	       document.getElementById('freightAmt_'+id).value='0';
	}
	
	var itemId="${command.itemRateId}";
	var basicPrice = document.getElementById('basicAmount_'+id).value;
	var frightPrice = document.getElementById('freightAmt_'+id).value;
	var frieghtPer = document.getElementById('frieghtPer_'+id).value;
	var freightType = document.getElementById('freightType_'+id).value;
	if(frightAmount == ''){
		document.getElementById('freightAmt_'+id).value=0;
	}
	if(frieghtPer == ''){
		 document.getElementById('frieghtPer_'+id).value = 0 ;
	}
	if(basicPrice==''){
		document.getElementById('basicAmount_'+id+'errId').innerHTML="Required";
	}
	
	frieghtPer = document.getElementById('frieghtPer_'+id).value;
	frightPrice = document.getElementById('freightAmt_'+id).value;
	if(basicflag && frightflag && basicPrice !=""){
		document.getElementById('basicAmount_'+id+'errId').innerHTML="";
		document.getElementById('freightAmt_'+id+'errId').innerHTML="";
		ItemRateController.calculatePrice(basicPrice,itemId,frightPrice,frieghtPer,freightType,callbackMethod);
	}
	
	
}

function callbackMethod(returnData){
	var id = document.getElementById('rowIndex').value;
	 if(null != returnData && returnData != "") {
		 if(returnData[0] != null){
			 document.getElementById('exciseDty_'+id).value=trim(returnData[0]);
		 }
		 if(returnData[1] != null){
			 document.getElementById('vat_'+id).value=trim(returnData[1]);
		 }
		 if(returnData[2] != null){
			 document.getElementById('cst_'+id).value=trim(returnData[2]);
		 }
		 if(returnData[3] != null){
			 document.getElementById('vat2_'+id).value=trim(returnData[3]);
		 }
		 
		 if(returnData[4] != null){
			 document.getElementById('freightAmt_'+id).value=trim(returnData[4]);
		 }
		 
		 document.getElementById('itemRate_'+id).value=trim(returnData[5]);
	 }
}

function checkMaxQtr(thisObj){
	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
   	var id=firstInputElement.value;
   
   	document.getElementById('rowIndex').value=id;
   	
	var  minQty =parseFloat(document.getElementById('minQty_'+id).value);
 	
 	var maxQty =parseFloat(document.getElementById('maxQty_'+id).value);
 	
 	if(minQty > maxQty){
 		 document.getElementById('maxQty_'+id+'errId').innerHTML="Max Qty should no be Lessthen Min Qty";
 		document.getElementById('maxQty_'+id).value="";
 	}
 	if(minQty<maxQty){
 		document.getElementById('maxQty_'+id+'errId').innerHTML="";
 	}
}

function saveItemRtRequest(){
			
		clearAllErrorFields();
debugger;
		var size=document.getElementById("totalRowCount").value;
		var chekedFlag=false;
		addMandatoryFields('effDateStr');
		addDateFields('effDateStr');
		for(var i=0;i<size;i++) {
			addMandatoryFields('basicAmount_'+i);
			//addFloatFields('basicAmount_'+i);
			addNumberZeroFields('basicAmount_'+i);
			addNumberZeroFields('minQty_'+i);
			addNumberZeroFields('maxQty_'+i);
			addMandatoryFields('uomId_'+i);
			addMandatoryFields('minQty_'+i);
			addNumberFields('minQty_'+i);
			addMandatoryFields('maxQty_'+i);
			addNumberFields('maxQty_'+i);
			addMandatoryFields('itemRate_'+i);
			addFloatFields('basicAmount_'+i);
			addFloatFields('freightAmt_'+i);
			addFloatFields('frieghtPer_'+i)
			addFloatFields('itemRate_'+i);
	 	}
		
		if (size == 0) {
			showCustomErrorMsg('atLeast_oneRecord');
			 return false;
		}
		
		submitForm('saveItemRtRequest',true);
	}
	
function backItemRtRequest() {
	clearAllErrorFields();
	document.getElementById('itemRateId').value='';
	submitForm('viewItemStock',true);
}


function clearFreightDtl(thisObj){
	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
	var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
	var indexID = firstInputElement.value;
	document.getElementById('rowIndex').value = indexID;
	var freightAmt = document.getElementById('freightAmt_'+indexID).value;
	if(freightAmt == ""){
		freightAmt = 0;
	}
	if(document.getElementById('basicAmount_'+indexID).value == ""){
		document.getElementById('basicAmount_'+indexID).value == 0;
	}
	var itemRate = document.getElementById('itemRate_'+indexID).value;
	itemRate = parseFloat(itemRate)-parseFloat(freightAmt);
	document.getElementById('itemRate_'+indexID).value = itemRate;
	document.getElementById('frieghtPer_'+indexID).value = "";
	document.getElementById('freightAmt_'+indexID).value = "";
	
}

</script>

<form:hidden path="itemGroupId"  value="${command.itemGroupId}"/>
<form:hidden path="itemRateId" value="${command.itemRateId}"/>
<form:hidden path="itemId" value="${command.itemId}"/>
<form:hidden path="itemGroupNameVal" value="${command.itemGroupObj.itemGroupCode}"/>
<input type="hidden" name="oldEffectDate" id="oldEffectDate" value="${command.effDateStr}"/>
<input type="hidden" name="itemRateDtlListSize" id="itemRateDtlListSize" value="${command.dtlListSize}"/>
<input type="hidden" name="totalRowCount" id="totalRowCount" />
<input type="hidden" name="addedAlready" id="addedAlready" />
<input type="hidden" id="rowIndex" name="rowIndex"/>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" 
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
	
	<tr>
	  	<td class="labelBg" width="20%">Item Group Path</td>
	  	<td colspan="2">${command.itemGroupObj.itemGroupNameDesc}</td>
	</tr>
	
	<tr>
		<td class="labelBg" width="16%">
			<spring:message code="Common.itemname" /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%">${command.itemMasterObj.itemName}</td>
		<td class="errTD">
			<span class="errorMsgTxt" id="itemNameerrId"><form:errors path="itemName" /></span>
		</td>
	</tr>	
	
	<tr>
		<td class="labelBg" width="16%">
			<spring:message code="Common.effectiveDt"  /> 
			<span	class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%" id="chqClearHide">
			<input type="text" name="effDateStr" id="effDateStr" value="${command.effDateStr}"
				class="textFieldDate" maxlength="10" title="Effective Date" />&nbsp;<img
				id="dateImg1" width="19" height="19"
				border="0" align="absmiddle" src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
				title="Calendar" />
				<script type="text/javascript">
					var cal = new Zapatec.Calendar.setup({
						inputField : "effDateStr",
						ifFormat : "%d/%m/%Y",
						button : "dateImg1",
						showsTime : false
					});
				</script>				
	     </td>
	     <td class="errTD">
			<span class="errorMsgTxt" id="effDateStrerrId"><form:errors path="effDateStr" /></span>
		</td>
	   </tr>
	
	<tr>
	<td colspan="3">
	<table width="100%"  id="tableID"  border="1" cellpadding="5" cellspacing="0" 
			bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder">
		<tr>
			<td width="5%" class="labelBgBold"><input type="checkbox" name="selectAll"  title="All" id="selectAll" 
			value="A" onclick="selectAllRow();" /><spring:message code="Common.all" />
		</td>
		<td class="labelBgBold" align="center"><spring:message code="Common.basic" /></td>
		<td class="labelBgBold" align="center"><spring:message code="Common.uom" /></td>
		<td class="labelBgBold" align="center"><spring:message code="Common.minqty" /></td>
		<td class="labelBgBold" align="center"><spring:message code="Common.maxqty" /></td>
		<!--<td class="labelBgBold" align="center"><spring:message code="tax.exDuty" /></td>
		<td class="labelBgBold" align="center"><spring:message code="tax.cst" /> </td>
		<td class="labelBgBold" align="center"><spring:message code="tax.vat" /> </td>
		<td class="labelBgBold" align="center"><spring:message code="tax.vat2" /> </td>
		-->
		<c:forEach items="${pageContainer.taxGroupList}" var="taxGroupObj" varStatus="indexCount2">
						<td class="labelBgBold" align="center" width="10%"> ${taxGroupObj.taxName}</td>
					 </c:forEach>
		<td class="labelBgBold" align="center">Freight Type</td>
		<td class="labelBgBold" align="center">Freight Per</td>
		<td class="labelBgBold" align="center"><spring:message code="Common.freight" /></td>
		<td class="labelBgBold" align="center"><spring:message code="Common.rate" /></td>
	</tr>

	<c:forEach items="${command.itemRateDtlList}" var="gridDtlObj" varStatus="indexCount">
	  <tr id="newRowId">
	  <td class="gridLabelInfo">
	 		<input type="hidden" id="rowHiddenId_${indexCount.index}" name="rowHiddenId_${indexCount.index}" 
	 			value="${indexCount.index}" />
	 	
			<input type="hidden" id="rateHdrId_${indexCount.index}" name="rateHdrId_${indexCount.index}" 
				value="${gridDtlObj.rateHdrId}"/>
			<input type="hidden" id="rateDtlId_${indexCount.index}" name="rateDtlId_${indexCount.index}" 
				value="${gridDtlObj.rateDtlId}"/>
			<input  type="checkbox"  name="select_${indexCount.index}"	title="${ciToolTip}" 
			 id="select_${indexCount.index}" value="R" onclick="selectRow('${indexCount.index}');"/><br />
			 <span class="errorMsgTxt" id="select_${indexCount.index}errId"></span>
			 
		</td> 	
	  <td class="gridLabelInfo">
			<input type="text" name="basicAmount_${indexCount.index}" title="Basic Amount" maxlength="10" 
				id="basicAmount_${indexCount.index}" value="${gridDtlObj.basicAmount}"  class="textAmtField" 
				onblur="changeBasic(this)";  />	
		<span class="errorMsgTxt" id="basicAmount_${indexCount.index}errId"></span>
		</td>
		<td  class="labelInfo" align="center">
					<select name="uomId_${indexCount.index}" 
						title="uomId"  id="uomId_${indexCount.index}" class="selectField">
						
					<c:forEach items="${pageContainer.uomList}" var="uomObj" varStatus="index">
						<option  value='${uomObj.lableValue}'>${uomObj.label}</option>
					</c:forEach>
					</select>
						
					<span class="errorMsgTxt" id="uomId_${indexCount.index}errId"></span>
				</td>
				
				<script type="text/javascript">
				if('${gridDtlObj.uomId}'!=''){
					document.getElementById('uomId_'+${indexCount.index}).value = '${gridDtlObj.uomId}';
				}
				</script>

		<td class="gridLabelInfo">
			<input type="text" name="minQty_${indexCount.index}" title="minimum Quantity" maxlength="10" 
				id="minQty_${indexCount.index}" value="${gridDtlObj.minQty}" class="textFieldTiny" />	
		<span class="errorMsgTxt" id="minQty_${indexCount.index}errId"></span>
		</td>	
		<td class="gridLabelInfo">
			<input type="text" name="maxQty_${indexCount.index}" title="Max Quantity" maxlength="10" 
				id="maxQty_${indexCount.index}" value="${gridDtlObj.maxQty}" onchange="checkMaxQtr(this)"; class="textFieldTiny" />	
		<span class="errorMsgTxt" id="maxQty_${indexCount.index}errId"></span>
		</td>
			
		
		<td class="gridLabelInfo">
			<input type="text" name="exciseDty_${indexCount.index}" title="Excise Duty" maxlength="10" style="background-color: lightgray;"
				id="exciseDty_${indexCount.index}" value="${gridDtlObj.exciseDty}" readonly="true"  class="textAmtField" />	
		<span class="errorMsgTxt" id="exciseDty_${indexCount.index}errId"></span>
		</td>
		
		<td class="gridLabelInfo">
			<input type="text" name="cst_${indexCount.index}" title="CST" maxlength="10" style="background-color: lightgray;"
				id="cst_${indexCount.index}" value="${gridDtlObj.cst}" readonly="true"  class="textAmtField" />	
		<span class="errorMsgTxt" id="cst_${indexCount.index}errId"></span>
		</td>
		
		<td class="gridLabelInfo">
			<input type="text" name="vat_${indexCount.index}" title="VAT" maxlength="10" style="background-color: lightgray;"
				id="vat_${indexCount.index}" value="${gridDtlObj.vat}" readonly="true"  class="textAmtField" />	
		<span class="errorMsgTxt" id="vat_${indexCount.index}errId"></span>
		</td>
		
		<td  class="gridLabelInfo" align="center">
			<select name="freightType_${indexCount.index}" 
				title="freightType"  id="freightType_${indexCount.index}" class="selectField" onchange="clearFreightDtl(this);">
				
			<c:forEach items="${pageContainer.freightTypeList}" var="freightTypeObj" varStatus="index" >
				<option  value='${freightTypeObj.value}'>${freightTypeObj.label}</option>
			</c:forEach>
			</select>
				
			<span class="errorMsgTxt" id="freightType_${indexCount.index}errId"></span>
		</td>
		
		<script type="text/javascript">
		if('${gridDtlObj.freightType}'!=''){
			document.getElementById('freightType_'+${indexCount.index}).value = '${gridDtlObj.freightType}';
		}
		</script>
		
		<td class="gridLabelInfo">
			<input type="text" name="frieghtPer_${indexCount.index}" title="frieghtPer" maxlength="8" 
				id="frieghtPer_${indexCount.index}" value="${gridDtlObj.frieghtPer}" onchange=changeFreight(this) ; class="textAmtField" />	
			<span class="errorMsgTxt" id="frieghtPer_${indexCount.index}errId"></span>
		</td>
		
		<td class="gridLabelInfo">
			<input type="text" name="freightAmt_${indexCount.index}" title="Freight Amt" maxlength="8" 
				id="freightAmt_${indexCount.index}" value="${gridDtlObj.freightAmt}" 
				readonly="readonly" onchange=changeFreight(this) ; class="textAmtField" />	
			<span class="errorMsgTxt" id="freightAmt_${indexCount.index}errId"></span>
		</td>
		
		<td class="gridLabelInfo">
			<input type="text" name="itemRate_${indexCount.index}" title="Item Rate" maxlength="10" style="background-color: lightgray;"
				id="itemRate_${indexCount.index}" value="${gridDtlObj.itemRate}" readonly="true" class="textAmtField" />	
		<span class="errorMsgTxt" id="itemRate_${indexCount.index}errId"></span>
		</td>	
		</tr>
		
		</c:forEach>
	</table>
	</td>
	</tr>
	
	<tr>
	<td colspan="3">
	<table width="100%" border="0" cellpadding="5" cellspacing="0">
	<tr>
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
	</tr>
	
	<tr>
		<td class="labelInfo"  align="center">
			<div style="btnPlace">
				<spring:message code="Button.save" var="saveToolTip" />
					<spring:message code="Button.clear" var="resetToolTip" />
					<c:if test="${pageContainer.showPrint}">
						<spring:message code="Button.view" var="viewToolTip" />
						<button type="button" class="button" name="loginButton" id="saveBtnId"
							onclick="saveItemRtRequest();" title="${saveToolTip}">
							<spring:message	code="Button.save" />
						</button></c:if>
							<spring:message code="Button.clear" var="resetToolTip" />
						<button type="button" class="button" name="loginButton"
							onclick="backItemRtRequest();" title="${resetToolTip}" id="resetBtnId">
						<spring:message code="Button.reset"/>
					</button>	
			</div>
		</td>
	</tr>
			
 	</table>
	</td>
	</tr>
</table>
</div>

<script type="text/javascript">
var cloneIncrement=1;
var tagName="";
var updateSize=document.getElementById('itemRateDtlListSize').value;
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
           		$(this).attr('value',cloneIncrement);
           		$(this).attr('disabled',false);
             }else if(($(this).attr('name')) == ('requestByName_'+cloneIncrement) ||  
            		 ($(this).attr('name')) == ('requestBy_'+cloneIncrement)) {
            		
               		
             } else {
          	   $(this).attr('value','');
             }

          }
         
         if(this.tagName == 'OPTION'){
             
             if(($(this).attr('uTag')) == ('uom')) {
 				$(this).remove(this.tagName);
 			}
 	    }

      if(this.tagName == 'SPAN') {
    	  
    	  if(($(this).attr('ID')) == ('rateHdrId_'+cloneIncrement)) {
    		  
    		  $(this).attr('id',currentId);
    		  $(this).attr('innerHTML',"");
    		 
           } else {
        	   $(this).attr('id',currentId+'errId');
           }
    	  
        	
         }

   }).end().appendTo("#tableID");
	 
	
	 //clear new row err msg
	 cloneIncrement++;    
    document.getElementById("totalRowCount").value=cloneIncrement; 
    
  }
document.getElementById('totalRowCount').value=cloneIncrement;


function deleteRow() {	
	
	var rowCount = document.getElementById('totalRowCount').value;
	removeConfirm('tableID',rowCount,'select_');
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
</script> 

