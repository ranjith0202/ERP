<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<link href="<%=contextPath%><fmt:message key="stylepath"/>mdp.css"
	rel="stylesheet" type="text/css" />
	
<script type="text/javascript"
	src="<%=contextPath%><fmt:message key="jspath"/>GridController.js"></script>
	
<script type="text/javascript">
var gridErrIdList = new Array();
gridErrIdList.push('itemCode_');
gridErrIdList.push('prItemRequestBy_');
gridErrIdList.push('prItemReason');
gridErrIdList.push('prRequiredDateStr_');
gridErrIdList.push('prItemUom_');

var isAutoGen='${pageContainer.isAutoGen}';
if(isAutoGen == 'false'){
    isAutoGen=false;
}else{
	isAutoGen=true;
}

function purchaseLookup() {
	
	var lookupText;
	if(clearFlag){
		lookupText = '';
	} else {
		lookupText = document.getElementById('prNo').value;
	}
	
	var lookupURL = "lookupMaster.htm?lookupName=PurchaseReqLookup&lookupText="+lookupText+"&status=null"; 
	openLookup(lookupURL, 'prId', 'prNo'); 
	lookupText = document.getElementById('prId').value;  
	if (lookupText != "") {
		submitForm('editPurchaseReqMethod');		
	}
}

function savePR() {
	clearAllErrorFields();
	addMandatoryFields('prDateStr');
	addDateFields('prDateStr');
	addMandatoryFields('prDeptId');
	addMandatoryFields('branchId');
	
	var size=document.getElementById("totalRowCount").value;
	
	var oneItemRequired = true;
	
	for(var i=0;i<=size;i++) {
		if( null != document.getElementById("rowHiddenId_"+i) && document.getElementById("rowHiddenId_"+i).value != ""){
			
			oneItemRequired = false;
	 		
			addMandatoryFields('itemCode_'+i);
			addLookkpFields('prItemId_'+i,'itemCode_'+i);
			addMandatoryFields('prItemUom_'+i);
			addMandatoryFields('prRequestQty_'+i);
			addFloatFields('prRequestQty_'+i);
			addMandatoryFields('prRequiredDateStr_'+i);
			addDateFields('prRequiredDateStr_'+i);
			//addTxtAreaFields('prItemReason_','50');
			addMandatoryFields('prItemRequestBy_'+i);
			addNumberZeroFields('prRequestQty_'+i);
			if(isAutoGen){
		    	if(!clearFlag && document.getElementById('prId').value ==''){
					addTransNoFields('prNo');
				}
			} else {
				addMandatoryFields('prNo');
			}
		} 	
 	}
	
	if(oneItemRequired){
		addOneRowReqFields(0);
	}
	
	submitForm('save',true);
	
 }
 
function getTotalQty(field) {
	
	var gridSize = document.getElementById('totalRowCount').value;
	var totalQty = 0;
	for(var i=0;i<gridSize;i++) {
			
		if((null != document.getElementById("rowHiddenId_"+i) && document.getElementById("rowHiddenId_"+i).value != "")){
			
			if((null != document.getElementById("prItemId_"+i) && document.getElementById("prItemId_"+i).value != "") 
					&& null != document.getElementById("prRequestQty_"+i) && document.getElementById("prRequestQty_"+i).value != ""){
				
				var qty = document.getElementById("prRequestQty_"+i).value;
				
				if(isNaN(qty)){
					qty = 0;
				}
				totalQty = parseFloat(totalQty) + parseFloat(qty);
			}
		}
	}
	document.getElementById("totalQty").value = parseFloat(totalQty).toFixed(2); 
}



</script>

<form:hidden path="prId" />
<form:hidden path="prStatus" />
<form:hidden path="poStatus" />
<input type="hidden" name="gridDetlListSize"	id="gridDetlListSize"
	value="${pageContainer.gridDetlListSize}" />

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" bordercolor="#b7caf5" 
	bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		<td class="labelBg" width="20%">
			<spring:message code="Purchase.ReqNo"/><span class="mandatory">
			<spring:message code="Common.mandatory" /> </span></td>
		<td class="labelInfo" width="23%">
			<form:input path="prNo"	maxlength="20" cssClass="textField" title="Purchase Request No"
			 readonly="true"/>
			<a href="#" onclick="purchaseLookup();"><img src="<%=contextPath%><spring:message 
			code="imagepath" />i-ico.gif"<spring:message code="PurchaseReq.lookuptitle"/>
			height="19" width="19" title="Puchase Lookup" alt="Lookup"	border="0" align="absmiddle" /></a>
		</td>
		<td class="errTD" width="7%">	
			<span class="errorMsgTxt" id="prNoerrId"><form:errors path="prNo" /></span>
		</td>
		
		<td class="labelBg" width="20%"><spring:message code="Purchase.ReqDate"
			var="alertfromToolTip" />${alertfromToolTip}<span class="mandatory">
			<spring:message code="Common.mandatory" /> </span> </td>
		<td class="labelInfo" width="23%"><form:input path="prDateStr"
			maxlength="10" cssClass="textFieldDate" title="${alertfromToolTip}" />
			<img id="dateImge0" border="0"
			width="19" height="19" border="0" align="absmiddle"
			src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
			title="Calendar" /> <script type="text/javascript">
			var cal = new Zapatec.Calendar.setup({
				inputField : "prDateStr",
				ifFormat : "%d/%m/%Y",
				button : "dateImge0",
				showsTime : false
			});
			</script></td>
		<td class="errTD"  width="7%"><span class="errorMsgTxt"
			id="prDateStrerrId"><form:errors path="prDateStr"></form:errors></span></td>
	</tr>
	
	<tr>
		<td class="labelBg"><spring:message code="Common.Dep" /><span class="mandatory">
			<spring:message code="Common.mandatory" /> </span>
			</td>
		<td class="labelInfo" ><form:select path="prDeptId"
			items="${pageContainer.departmentList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField"  title="Department" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="prDeptIderrId"><form:errors
			path="prDeptId" /></span></td>
	
		<td class="labelBg" >
			<spring:message code="Purchase.Rem"/></td>
		<td class="labelInfo">
			<form:input path="prRemarks" maxlength="40" cssClass="textField" title="Remarks" />
		</td>
		<td class="errTD">	
			<span class="errorMsgTxt" id="prRemarkserrId"><form:errors path="prRemarks" /></span>
		</td>
	</tr>
	
	<tr>
		<td class="labelBg" ><spring:message code="Common.branchname" />
			</td>
		<td class="labelInfo" ><form:select path="branchId"
			items="${pageContainer.branchList}" itemLabel="label"
			itemValue="lableValue" cssClass="selectField"  title="Branch" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="branchIderrId"><form:errors
			path="branchId" /></span></td>
			
	<c:choose>
		<c:when test="${null ne command.isPoRaised && command.isPoRaised}">
			<td class="labelBg" ><spring:message code="Common.approvedBy" /></td>
			<td class="labelInfo">${command.approvedByStr}</td>
			<td class="errTD"></td>
		</c:when>
		<c:otherwise>
			<td colspan="3"></td>
		</c:otherwise>
	</c:choose>
	</tr>
	
	<c:if test="${null ne command.isPoRaised && command.isPoRaised}">
		<tr>
			<td class="labelBg" ><spring:message code="Common.approvedDate" /></td>
			<td class="labelInfo">${command.approvedTimeStr}</td>
			<td class="errTD" colspan="4"></td>
		</tr>
	</c:if>

	<tr>
	<td  colspan="6">
	<jsp:include flush="true" page="PurchaseRequestDtl.jsp" />
	</td>
	</tr>
	
		<tr>
			<td>&nbsp;</td>
			
			<td class="labelInfo" colspan="2">
			
				<c:choose>
					<c:when test="${null eq command.isPoRaised || !command.isPoRaised}">
						<spring:message code="Button.save" var="saveToolTip" />	
						<button type="button" class="button" name="loginButton" id="saveBtnId"
								onclick="savePR();" title="Save">
							<spring:message code="Button.save"/>
						</button>	
					</c:when>
				<c:otherwise>
						<spring:message code="PrRequest.close" var="saveToolTip" />	
						<button type="button" class="button" name="loginButton" id="closeBtnId"
								onclick="submitForm('closePR',true);" title="Close PR">
							<spring:message code="PrRequest.close"/>
						</button>	
				</c:otherwise>
				</c:choose>
		
		 		<spring:message code="Button.clear" var="resetToolTip" />
					<button type="button" class="button" name="loginButton"
						onclick="submitForm('');" title="Reset" id="resetBtnId">
					<spring:message code="Button.reset"/>
				</button>
			</td>
		</tr>
</table>
</div>

<script type="text/javascript">

var clearFlag=false;
function clearField(){
	if(clearFlag){
		document.getElementById('prNo').value='';
	}
	clearFlag=false;
}

if('${command.prId}' != ''){
	document.getElementById('prNo').readOnly=true;
	clearFlag=false;
} else {
	 clearFlag='${pageContainer.isAutoGen}';
}
getTotalAmtandQty();

if('${pageContainer.reportSuccessMsg}' == 'Records') {
	showReportPopup();
}
</script>
