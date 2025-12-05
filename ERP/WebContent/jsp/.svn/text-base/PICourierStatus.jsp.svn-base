<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<script type="text/javascript"
	src="<%=contextPath%><fmt:message key="jspath"/>GridController.js"></script>
	
<script type="text/javascript">



	function view(){
		clearAllErrorFields();
		addMandatoryFields('fromDateStr');
		addMandatoryFields('toDateStr');
		addDateFields('fromDateStr');
		addDateFields('toDateStr');
		
		submitForm('view',true);
	}
	
	function save(){
		clearAllErrorFields();
		var size = document.getElementById('totalRowCount').value;
		for(var i=0;i<size;i++){
			addMandatoryFields('courierDateStr_'+i);
			addDateFields('courierDateStr_'+i);
		}
		
		submitForm('save',true);
	}

</script>
<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	<tr>
		
		<td class="labelBg" width="20%"><spring:message code="Common.fromDate"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo"><form:input path="fromDateStr" 
            cssClass="textFieldDate" title="Date" maxlength="10" />&nbsp;
            <img id="dateImg1" width="19" height="19" border="0" 
				align="absmiddle" src="<%=contextPath%>
			<spring:message code="imagepath"/>cal-ico.gif" title="Calender"/>
					<script type="text/javascript">
						var cal = new Zapatec.Calendar.setup({
							inputField:"fromDateStr",
							ifFormat:"%d/%m/%Y",
							button:"dateImg1",
							showsTime:true
						});
					</script>
		</td>	
		<td class="errTD"><span class="errorMsgTxt" id="fromDateStrerrId"> 
				<form:errors path="fromDateStr"/></span>
		</td>		
		
		<td class="labelBg" width="20%"><spring:message code="Common.toDate"/>
			<span class="mandatory"><spring:message code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo" width="23%">
			<form:input path="toDateStr" cssClass="textFieldDate" 
					maxlength="10" title="To Date" />&nbsp;<img
				id="dateImg" width="19" height="19" border="0" align="absmiddle"
				src="<%=contextPath%><spring:message code="imagepath"/>cal-ico.gif"
				title="Calendar" /><script type="text/javascript">
										var cal = new Zapatec.Calendar.setup({
											inputField:"toDateStr",
											ifFormat:"%d/%m/%Y",
											button:"dateImg",
											showsTime:true
										});
									</script>
		</td>
		<td class="errTD" width="7%"><span class="errorMsgTxt" id="toDateStrerrId">
			<form:errors path="toDateStr"/></span>
		</td>
		
	</tr>
	<tr>
		<td class="labelBg" width="5%"><spring:message code="Common.supplier" /> 
		</td>
		<td class="labelInfo" width="5%"><form:select path="supplierId" items="${pageContainer.supplierList}" cssClass="selectField"
			 itemLabel="label" itemValue="lableValue" onchange="changeSupplier()"  title="Supplier" />
		</td>
		<td class="errTD" ><span class="errorMsgTxt" id="supplierIderrId"> <form:errors path="supplierId" /></span></td>
	
		<td class="labelBg"  width="7%">Grn Courier Status</td>
				<td class="labelInfo" width="23%"><form:radiobuttons path="grnCourierStatus"	items="${pageContainer.grnCourierList}" itemLabel="label"
					itemValue="value" onclick="clearValues();" title="Grn Courier Status" />
				</td>
				<td class="errTD" width="7%"><span class="errorMsgTxt" id="grnCourierStatuserrId">
						<form:errors	path="grnCourierStatus" /> 
					</span>
				</td>
		<c:if test="${pageContainer.showTable}">
	<tr>
		<td  colspan="6">
		<jsp:include flush="true" page="PICourierStatusDtl.jsp" />
		</td>
	</tr>
	<tr>
		<td>
			<button type="button" class="button" name="button" title="${removToolTip}"
			onclick="deleteRow();"id="button">
			<spring:message code="Button.removeRows" />
			</button>
		
		</td>
	</tr>
</c:if>	
	<tr> 
		<td colspan="4" class="labelInfo" align="center" >
			<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="view()" title="Submit">
			<spring:message code="Button.view"/>
		</button>
		<c:if test="${pageContainer.showTable}">
		<button type="button" class="button" name="loginButton" id="saveBtnId"
				onclick="save()" title="Submit">
			<spring:message code="Button.save"/>
		</button>
		</c:if>
		<button type="button" class="button" name="loginButton"
				onclick="submitForm('');" title="Reset" id="resetBtnId">
			<spring:message code="Button.reset"/>
		</button>
		</td>
	</tr>
</table>
</div>

