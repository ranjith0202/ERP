<%@ include file="include.jsp"%>
<%
	String contextPath = request.getContextPath();
%>
<link href="<%=contextPath%><fmt:message key="stylepath"/>mdp.css"
	rel="stylesheet" type="text/css" />
<script type="text/javascript"
	src="<%=request.getContextPath()%>/dwr/interface/ItemGroupController.js"></script>

<script type="text/javascript">
addMandatoryFields('itemGroupNameDesc');


var parentName=new Array();
var parentId=new Array();
var firstSec=new Array();
var count=0;
var check=0;

	function fetchSubGroupList(value,checkValue) {
		check=checkValue;
		document.getElementById('groupid').value = value;
		ItemGroupController.getItemGroupList(value,
				callBackSubGroupMethod);

	}

	function callBackSubGroupMethod(returnData) {
		if(returnData !=null){
			$('#gropNameEditTrue').show();
			$('#gropNameEditFalse').hide();
			document.getElementById('itemGroupNameerrId').innerHTML="";
		var yearSelect = document.getElementById('itemGroupName');
		var checkBoxSize = returnData.length;
		yearSelect.options.length = 0;
		
		document.getElementById('size').value = checkBoxSize;
		
		for (i = 0; i < checkBoxSize; i++) {
			var obj = returnData[i];
			if(i==0){
				
				if(check == 0){
				parentName[count]=obj.parentName;
				parentId[count]=obj.parentItemId;
				count++;
				var lableNamee=document.getElementById('showGroupLable').innerHTML;
				lableNamee=lableNamee+"<a href=\"javascript:fetchSubGroupList('"+obj.parentItemId+"','"+1+"')\">"+obj.parentName+"--></a>";
				document.getElementById('showGroupLable').innerHTML=lableNamee;
				
				
			} else {
					var name='';
					for(j=0;j<count;j++){
						name=name+"<a href=\"javascript:fetchSubGroupList('"+parentId[j]+"','"+1+"')\">"+parentName[j]+"--></a>";
						if(obj.parentItemId==parentId[j]){
							document.getElementById('showGroupLable').innerHTML=name;
							count=(j)+1;
							break;
						}
					}
				}	
			}
		
			if (i > 0) {
				document.getElementById('parentItemGrpId').value = obj.parentItemId;
				document.getElementById('itemLevel').value = obj.itemLevel;
				document.getElementById('itemGrpCode').value = obj.itemGroupCode;
			}
			
			if (obj.lableValue == null) {
				obj.lableValue = "";
			}
			yearSelect.options[i] = new Option(obj.label, obj.lableValue);
		}
		}else{
			document.getElementById('itemGroupNameerrId').innerHTML="Sup Group Not Applicable for this Group";
			$('#gropNameEditTrue').hide();
			$('#gropNameEditFalse').show();
		}
	}
	
	function itemGroupLookup(thisObj) {
		
		var lookupText = document.getElementById('groupCode').value;
		var lookupURL = "itemlookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText;
		openNavigationLookupForFourValues(lookupURL, 'itemGroupId', 'groupCode','','');
	}
	
	//function itemGroupLookup(thisObj) {
		
	//	var lookupText = document.getElementById('groupCode').value;
	//	var lookupURL = "lookupMaster.htm?lookupName=ItemGroupLookup&lookupText="+lookupText;
	//	openNavigationLookupForFourValues(lookupURL, 'itemGroupId', 'groupCode','','');
	//}
	
</script>

<input type="hidden" name="itemLevel" id="itemLevel" value="1"/>
<input type="hidden" name="parentItemGrpId" id="parentItemGrpId" value="0"/>
<input type="hidden" name="itemGrpCode" id="itemGrpCode" />
<input type="hidden" name="groupid" id="groupid" value="0"/>

<input type="hidden" name="itemGroupId" id="itemGroupId" />
<input type="hidden" name="size" id="size" value="${pageContainer.size}"/>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder">
	
	<tr>
	  	<td class="labelBg" width="20%">Item Group Path</td>
	  	<td colspan="2" id="showGroupLable">&nbsp;</td>
	</tr>
	
		<!--<tr>
				<td class="labelBg">GROUP CODE</td>
				<td class="labelInfo"><form:input path="groupCode"
					cssClass="textField" maxlength="20" title="${groupToolTip}" />&nbsp;
					<a href="#" onclick="itemGroupLookup(this);">
                   	<img src="<%=contextPath%><spring:message code="imagepath"/>i-ico.gif"
						height="19" width="19" title="Department Lookup" alt="Lookup" 
                   		border="0" align="absmiddle"/></a></td> 
				<td class="errTD" >
				    <span class="errorMsgTxt" id="groupCodeerrId"><form:errors
					      path="groupCode"></form:errors> 
					</span>
				</td>
			</tr>

	--><tr>
		<td class="labelBg" width="20%"><spring:message
				code="ItemGroup.groupHead" var="grpToolTip"/>${grpToolTip}
				<span class="mandatory"><spring:message
					code="Common.mandatory" /></span>
		</td>
		
		<td class="labelInfo" width="23%"><form:select path="itemGroupName" onchange="fetchSubGroupList(this.value,0);"
		    items="${pageContainer.itemGroupList}" itemLabel="label"
		    itemValue="lableValue"  cssClass="selectField" title="${grpToolTip}" />
		</td>	
		
		<td class="errTD"><span class="errorMsgTxt" id="itemGroupNameerrId"> <form:errors
					path="itemGroupName"></form:errors></span>
		</td>
	 </tr>

	 <tr id="gropNameEditTrue">
		<td class="labelBg"><spring:message
				code="ItemGroup.descEng" var="engToolTip"/>${engToolTip}
				<span class="mandatory"><spring:message
					code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo"><form:input
				path="itemGroupNameDesc" maxlength="49" cssClass="textField"
				title="${engToolTip}" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="itemGroupNameDescerrId"><form:errors
					path="itemGroupNameDesc"></form:errors></span>
		</td>
	 </tr>
	 
	 <tr id="gropNameEditFalse">
		<td class="labelBg"><spring:message
				code="ItemGroup.descEng" var="engToolTip"/>${engToolTip}
				<span class="mandatory"><spring:message
					code="Common.mandatory" /></span>
		</td>
		<td class="labelInfo"><form:input
				path="itemGroupNameDesc" maxlength="20" readonly="true" cssClass="textField"
				title="${engToolTip}" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="itemGroupNameDescerrId"><form:errors
					path="itemGroupNameDesc"></form:errors></span>
		</td>
	 </tr>

	 <tr>
		<td class="labelBg"><spring:message
					code="ItemGroup.subGroup" var="subToolTip"/>${subToolTip}</td>
		<td class="labelInfo"><form:radiobuttons path="hasChildItemGroup"
			items="${pageContainer.subGroupApplicable}" itemLabel="label"
			itemValue="value" title="${subToolTip}" /></td>
		<td class="errTD"><span class="errorMsgTxt" id="hasChildItemGrouperrId"> <form:errors
					path="hasChildItemGroup"></form:errors></span></td>
	 </tr>
	  <tr>
			<td>&nbsp;</td>
			<td class="labelInfo" colspan="2">
				<jsp:include flush="true" page="XTMasterButtonControl.jsp" />
			</td>
	</tr>
</table>
</div>
<script type="text/javascript">
	$('#gropNameEditTrue').show();
	$('#gropNameEditFalse').hide();
</script>
