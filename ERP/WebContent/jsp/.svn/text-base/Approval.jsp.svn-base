<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>

<script type="text/javascript"
	src="<%=contextPath%><spring:message code="jspath"/>jquery.idTabs.min.js"></script>
<script>jQuery.noConflict();</script>

<script type="text/javascript">
var successNo='';
function changeBranch(value,busType){

	if(value == 'Y'){		
		if(null != busType && busType != ""){			
			 document.getElementById('busType').value=busType;
			 submitForm("loadApproval");
		}
	}
}

function loadRefresh(busType){

	if(null != busType && busType != ""){		
		 document.getElementById('busType').value=busType;
		 submitForm("loadApproval");
	}	
}
function popupCallRefresh() {
		var businessType = document.getElementById('businessType').value;
		loadRefresh(businessType);
}


function getAccountDetails(depId){
	var businessType=document.getElementById('businessType').value;
	var lookupURL="approval.htm?avoidToken=Y&methodName=accountDetails&depositId="+depId+"&transType=1&businessType="+businessType;
	var strFeatures = "width=900,height=570,status=no,resizable=yes,scrollbars=1";	    
	window.open(lookupURL,'_blank',strFeatures);
	
}

function changeBusinessTypenew(value,busType){ 

    showElementById('branchRowId1');
    showElementById('branchRowId2');
    showElementById('branchRowId3');
	showElementById('refreshRowId');	

	if(value == 'Y'){
		changeBranch(value,busType);
	}
	
}

</script>

<form:hidden path="busType"/>
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
		<td class="labelBg" width="20%"><spring:message
			code="Common.businessType" /> <span class="mandatory"><spring:message
			code="Common.mandatory" /></span></td>
		<td class="labelInfo"><form:select path="businessType"
			items="${pageContainer.BusinessList}" itemLabel="label"
			onchange="changeBusinessTypenew('Y',this.value);" itemValue="Value"
			cssClass="selectField" title="Business Type" /></td>
		<td class="errTD"><span class="errorMsgTxt"
			id="businessTypeerrId"> <form:errors path="businessType">
			</form:errors></span></td>	
			
	    <td class="labelBg" id="branchRowId1" width="20%"><spring:message	code="Common.branchname"/>
	     <span class="mandatory"><spring:message
			code="Common.mandatory" /></span></td>
		<td class="labelInfo" id="branchRowId2"><form:select path="branchId"
			items="${pageContainer.homeBranchList}" itemLabel="label" 
			onchange="changeBranch('Y','${command.businessType}');"
			cssClass="selectField" itemValue="lableValue" title="Branch" /></td>
		<td class="errTD" id="branchRowId3"><span class="errorMsgTxt" id="branchIderrId">
		<form:errors path="branchId" /></span></td>
	</tr>
	<tr id="refreshRowId" style="display: none;">	
		<td colspan="7" align="center">
				<button type="button" align="left" class="button" name="loginButton" id="saveBtnId"
						onclick="loadRefresh('${command.businessType}');" title="Refresh"><spring:message
						code="Button.Refresh" />
				</button>
		</td>	
	</tr>
	
	
	<c:if test="${pageContainer.showTable}">
<tr><td colspan="7" valign="top" >
<table border="0" width="50%" bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="center">
<tr><td colspan="7" align="center" class="labelBgBold">Authorization</td></tr>
	<tr>
		<td  valign="top">
		<table width="100%" border="1" cellpadding="5" cellspacing="0"
			bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder">
			<tr>
				<td class="labelBgBold">${command.busTypeLabel} - Approval</td>
			</tr>
			<c:choose>
				<c:when test="${pageContainer.ApprovalAcctList ne null && pageContainer.ApprovalAcctList ne '[]'}">
					<c:forEach items="${pageContainer.ApprovalAcctList}" var="acctObj" varStatus="indexCount">
						<!--<tr>
							<td ><a id="A_${acctObj.depositId}" href="javascript:getAccountDetails(${acctObj.depositId});">
							${acctObj.depName}
							<c:choose>
							<c:when test="${acctObj.regNo eq '' || acctObj.regNo eq '[]'}">(New)</c:when>							
							<c:otherwise>${acctObj.regNo}</c:otherwise>
							</c:choose>
							</a>
							<span id="ASR_${acctObj.depositId}" class="errorMsgTxt"></span>
							<span id="ASA_${acctObj.depositId}" class="authorizedMsgTxt"></span></td>
						</tr>
						
					-->
					<tr>
							<td ><a id="A_${acctObj.depositId}" href="javascript:getAccountDetails(${acctObj.depositId});">
							${acctObj.depName}
							<c:choose>
							<c:when test="${acctObj.regNo eq '' || acctObj.regNo eq '[]'}">(New)</c:when>							
							<c:otherwise>(${acctObj.regNo})</c:otherwise>
							</c:choose>
							</a>
							<span id="ASR_${acctObj.depositId}" class="errorMsgTxt"></span>
							<span id="ASA_${acctObj.depositId}" class="authorizedMsgTxt"></span></td>
						</tr>
					</c:forEach>
				</c:when>
				<c:otherwise>
					<tr>
						<td class="errorMsgTxt" align="center">No Records Found</td>
					</tr>
				</c:otherwise>
			</c:choose>
		</table>
		</td>
		
	</tr>
 </table>
</td>
</tr> 
	</c:if>
</table>
</div>

<script type="text/javascript">


function authParent(depId,process,msg){

	if(process == 'A'){
		
		if(msg == 'Authorized'){
			$('#A_'+depId).contents().unwrap();
		  document.getElementById('ASA_'+depId).innerHTML ='- '+msg;	  
		  $('ASR_'+depId).hide();
		  
		} else if(msg == 'Rejected'){
			$('#A_'+depId).contents().unwrap();
		  document.getElementById('ASR_'+depId).innerHTML ='- '+msg;
		  $('ASA_'+depId).hide();
		} else {
		  $('#A_'+depId).contents().unwrap();
		  document.getElementById('ASR_'+depId).innerHTML ='- '+msg;
		  $('ASA_'+depId).hide();
		}
		
	} else if(process == 'L') {
					
		if(msg == 'Authorized') {
			$('#L_'+depId).contents().unwrap();
			
			document.getElementById('LSA_'+depId).innerHTML ='- '+msg;	  
			$('LSR_'+depId).hide();
			
		} else if(msg == 'Rejected'){
			$('#L_'+depId).contents().unwrap();
			
			document.getElementById('LSR_'+depId).innerHTML ='- '+msg;
			$('LSA_'+depId).hide();
		} else {
		 	
			document.getElementById('LSR_'+depId).innerHTML ='- '+msg;
		 	$('LSA_'+depId).hide();
		}
		
	} else if(process == 'C') {

		if(msg == 'Authorized') {
			$('#C_'+depId).contents().unwrap();
			
		  	document.getElementById('CSA_'+depId).innerHTML ='- '+msg;	  
		  	$('CSR_'+depId).hide();
		  
		} else if(msg == 'Rejected') {
			$('#C_'+depId).contents().unwrap();
		
			document.getElementById('CSR_'+depId).innerHTML ='- '+msg;
		  	$('CSA_'+depId).hide();
		} else{
		
		  	document.getElementById('CSR_'+depId).innerHTML ='- '+msg;
		  	$('CSA_'+depId).hide();
		}
		
	}else if(process == 'S'){
		
		if(msg == 'Authorized') {
			$('#S_'+depId).contents().unwrap();
			
			document.getElementById('SSA_'+depId).innerHTML ='- '+msg;	  
		  	$('SSR_'+depId).hide();
		  	
		} else if(msg == 'Rejected') {
			$('#S_'+depId).contents().unwrap();
			
			document.getElementById('SSR_'+depId).innerHTML ='- '+msg;
			$('SSA_'+depId).hide();
		} else {
		 	 document.getElementById('SSR_'+depId).innerHTML ='- '+msg;
		  	$('SSA_'+depId).hide();
		}			
		
	}else if(process == 'T'){
		
		if(msg == 'Authorized') {
			
			$('#T_'+depId).contents().unwrap();
			
		  	document.getElementById('TSA_'+depId).innerHTML ='- '+msg;	  
		  	$('TSR_'+depId).hide();
		}else if(msg == 'Rejected') {
			$('#T_'+depId).contents().unwrap();
			
		  	document.getElementById('TSR_'+depId).innerHTML ='- '+msg;
		  	$('TSA_'+depId).hide();
		} else {
			$('#T_'+depId).contents().unwrap();
		  	document.getElementById('TSR_'+depId).innerHTML ='- '+msg;
		  	$('TSA_'+depId).hide();
		}
			
		
	}
}

var isLoadMethod='${pageContainer.isLoadMethod}';

if(isLoadMethod != 'Y'){

	changeBusinessTypenew('N');
}
successNo='${successNo}';
</script>