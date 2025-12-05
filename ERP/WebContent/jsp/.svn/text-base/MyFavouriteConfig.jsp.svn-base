<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<script type="text/javascript">

function saveMyFavour(){
	
	clearAllErrorFields();
	
	var formSize ='${pageContainer.myFavouriteConfigDtlsListSize}';
	
		
		for(var j=1;j<=formSize;j++){
			
			if(document.getElementById('userViewId_'+j) != null ){
				
				if(document.getElementById('userViewId_'+j).checked){
					
						addMandatoryFields('displayOrder_'+j);
						addNumberFields('displayOrder_'+j);
				
				}	
			}
		 }
	
	submitForm('save',true);
}

function editCheck(value) {
	
	if(document.getElementById('userViewId_'+value).checked) {
		
		document.getElementById("displayOrder_"+value).readOnly=false;
		} else if(!document.getElementById('userViewId_'+value).checked){
			
			document.getElementById("displayOrder_"+value).readOnly=true;
			document.getElementById('displayOrder_'+value).value="";
		}
	}
	

function rowCount(value) {
	var count=0;
	var formSize ='${pageContainer.myFavouriteConfigDtlsListSize}';
	
		
		for(var j=1;j<=formSize;j++){
			
			if(document.getElementById('userViewId_'+j) !=null) {
				if(document.getElementById('userViewId_'+j).checked){
					
					count +=1;
					if(count>=11) {
						alert('Maximum 10 screens are allowed');
						document.getElementById('userViewId_'+value).checked = false;
						document.getElementById('displayOrder_'+value).readOnly=true;
						break;
					}
				}
			}
	}
}

function showDiv(moduleId){
	var moduleSize='${pageContainer.moduleListSize}';
	for(var i=1;i<=moduleSize;i++){
		if(moduleId == i){
			$('#'+i).show();
		} else {
			$('#'+i).hide();
		}
	}

}

function displayOrder(value) {
	
	var formSize ='${pageContainer.myFavouriteConfigDtlsListSize}';
	var k=0;

		for(var j=1;j<=formSize-1;j++){
			
			var order = document.getElementById('displayOrder_'+j).value;
			
			if(order!=null) {
				
				if(order > 10) {
					//alert('Display order [ '+value+' ] please try to enter below 10 ');
					alert('please try to enter below 10 ');
					document.getElementById('displayOrder_'+j).value="";
					exit;
				}
				
				if(document.getElementById('displayOrder_'+j).value == value) {
					k++;
				}
				if(k > 1) {
						alert('Display order [ '+value+' ] already selected, please try to another order');
						document.getElementById('displayOrder_'+j).value="";
						exit;
				}
			
			}
		}
}

</script>

<form:hidden path="favouriteId"/>

<input type="hidden" id="formListSize" name="formListSize" value="${pageContainer.myFavouriteConfigDtlsListSize}">
<div id="contentInfo">
  <table width="100%" border="1" cellpadding="5" cellspacing="0"
	  bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	  
	  <tr>
		<td colspan="3">
				<div class="usual">
						
	<table width="100%" border="1" cellpadding="5" cellspacing="0"
		bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder"> 
			<tr>
			<th class="secHead" ><spring:message code="Common.select"/></th>
			<th class="secHead" align="left">
				   <spring:message code="Role.Screen"/>
			</th>
			<th class="secHead" align="left">
				   <spring:message code="Common.displayOrder"/>
			</th>
			<th class="secHead" ><spring:message code="Common.select"/></th>
			<th class="secHead" align="left">
				   <spring:message code="Role.Screen"/>
			</th>
			<th class="secHead" align="left">
				   <spring:message code="Common.displayOrder"/>
			</th>
			</tr>
    							
    	<c:set var="newRow" value="1"/>						
		<c:forEach items="${pageContainer.myFavouriteConfigDtlsList}" var="favourObj"
		varStatus="indexCount">
		
		<c:if test="${newRow eq 1}">
		<tr>
		</c:if>
			<td width="2%">
			<input type="hidden" id="favouriteId${indexCount.count}" name="favouriteId${indexCount.count}" value="${favourObj.favouriteId}">
			<input type="hidden" id="roleId${indexCount.count}" name="roleId${indexCount.count}" value="${favourObj.roleId}">
			<input type="checkbox" name="userView_${indexCount.count}" 	id="userViewId_${indexCount.count}"
			value="userViewId_${favourObj.formId}" onclick="editCheck('${indexCount.count}');rowCount('${indexCount.count}');"
			<c:if test="${favourObj.displayOrder ne null}">checked="checked"</c:if> 
				/>${userViewObj.label}
			</td>
			
		<td width="20%">
		<input type="hidden" name="formId${indexCount.count}" id="formId${indexCount.count}" value="${favourObj.formId}" />
			${favourObj.formName}
		</td>
		<td width="20%">
		<input type="text" name="displayOrder_${indexCount.count}" readonly="readonly"
					id="displayOrder_${indexCount.count}" value="${favourObj.displayOrder}" 
					onchange="displayOrder(this.value,'${indexCount.count}');"
					style="width:20%" maxlength="2"/>
					
			<script type="text/javascript">
			if(${favourObj.displayOrder} != null && ${favourObj.displayOrder}!=""){
				document.getElementById("displayOrder_"+${indexCount.count}).readOnly=false;
			}
			</script>
					<span class="errorMsgTxt" id="displayOrder_${indexCount.count}errId"></span>
		</td>
		
		<c:set var="newRow" value="${newRow+1}" />
		<c:if test="${newRow eq 3}">
							 </tr>
							<c:set var="newRow" value="1" />
							</c:if>
		
	</c:forEach>
	 </table>
	 </div>
   									

	</td>

	</tr>
			
	<tr>
		<td class="labelInfo" colspan=10 align="center">
		<div class="btnPlace" align="center">
	       <spring:message code="Button.save" var="saveToolTip" />
	         <spring:message code="Button.clear" var="restToolTip" />
	       		<button type="button" class="button" name="loginButton"	id="saveBtnId" 
						onclick="saveMyFavour();" title="${saveToolTip}">
						<spring:message	code="Button.save" /></button>
				<button type="button" class="button" name="loginButton"	onclick="submitForm('');" 
						title="clear" id="clearBtnId">
						<spring:message code="Button.clear" /></button>
				
			</div>
			</td>
</tr>
<tr>
	<td colspan="3">
	<b>My Favourite Guidelines:</b><br/>
		<c:set value="0" var="next" />
		<c:forEach items="${pageContainer.myFavMsgList}" var="myFavObj" varStatus="index">
		${index.count}. ${myFavObj} <br/>
		</c:forEach>
	</td>	
	</tr>
			
  	</table>	
  <br />
</div>

<script type="text/javascript">
showDiv(1);
</script>