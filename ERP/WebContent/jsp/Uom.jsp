<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>


<script type="text/javascript">

	function uomLookup(){
		var lookupText=document.getElementById("uomCode").value;
		var lookupURL="lookupMaster.htm?lookupName=UomLookup&lookupText="+lookupText+"&status=null"; 
		openLookup(lookupURL,'uomId','');
		
		lookupText = document.getElementById('uomId').value;
		if(lookupText != "") {
				submitForm('editUomMethod');
			}
	}
	
	clearAllErrorFields();
	addMandatoryFields('uomCode');
	addMandatoryFields('uomName');
	
</script>

<form:hidden path="uomId" />

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
		<tr>
			<td class="labelBg" width="20%"><spring:message code="Uom.code" />
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo" width="23%"><form:input path="uomCode" title="UOM Code"
				maxlength="5"  cssClass="textField" />
				&nbsp;<a href="#" onclick="uomLookup();"><img
				src="<%=contextPath%><spring:message code="imagepath" />i-ico.gif"
				height="19" width="19" title="Occupation Master Lookup" alt="Lookup" border="0" align="absmiddle" /></a></td>
			<td class="errTD" width="47%"><span class="errorMsgTxt" id="uomCodeerrId"><form:errors
				path="uomCode"></form:errors></span></td>
		</tr>
		<tr>
			<td class="labelBg"><spring:message code="Uom.name" />
				<span class="mandatory"><spring:message code="Common.mandatory" /></span></td>
			<td class="labelInfo"><form:input path="uomName" cssClass="textField" 
				maxlength="30" title="Description"/></td>
			<td class="errTD"><span class="errorMsgTxt" id="uomNameerrId"><form:errors
				path="uomName"></form:errors></span></td>
		</tr>
		<tr>
			<td class="labelBg"><spring:message code="Common.status" /></td>
			<td class="labelInfo"><form:radiobuttons path="uomStatus"
				items="${pageContainer.statusList}" itemLabel="label"
				itemValue="value" title="Status"/></td>
			<td class="errTD"><span class="errorMsgTxt"
				id="uomStatuserrId"><form:errors path="uomStatus" /></span></td>
		</tr>
		<tr>
			<td>&nbsp;&nbsp;</td>
			<td colspan=3>
			<button type="button" class="button" name="loginButton" title="Save"
				onclick="submitForm('saveUomMethod',true);"><spring:message
				code="Button.save" /></button>
			<button type="button" class="button" name="resetButton" title="Clear"
				onclick="submitForm('');"><spring:message
				code="Button.reset" /></button>
			</td>
		</tr>
	</table>
</div>