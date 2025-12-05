<%@ taglib prefix="fmt" uri="http://java.sun.com/jstl/fmt_rt"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<%
	String contextPath = request.getContextPath();
%>

<html>
<head>
<script type='text/javascript' src='<%=contextPath%>/dwr/engine.js'></script>
<link rel="stylesheet"	href="<%=contextPath%><fmt:message key="stylepath"/>popup.css">
<script type="text/javascript"	src="<%=contextPath%><fmt:message key="jspath"/>jquery-1_7_1.js"></script>
<script src="<%=contextPath%><fmt:message key="jspath"/>jquery.dataTables.min.js"></script>
<script type="text/javascript"	src="<%=contextPath%>/dwr/interface/ItemMasterLookupController.js"></script>
</head>

<body>
<div id="arrowImgID" style="display: none;"><img src="<%=contextPath%><spring:message code="imagepath"/>arrow_popup.jpg"  width="25" height="20" align="absmiddle"/></div>
<input type="hidden" name="itemLevel" id="itemLevel" />
<input type="hidden" name="groupCodeOnly" id="groupCodeOnly" value="${pageContainer.groupCodeOnly}"/>
<input type="hidden" name="status" id="status" value="${pageContainer.status}"/>
<table width="98%" border="1" cellpadding="5" cellspacing="0"
	bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder" align="center" >
	<tr>
		<td colspan="2" class="secHead">
			<spring:message code="ItemLookup.title" />
		</td>
	</tr>

	<tr>
		<td class="labelBg" width="25%"><spring:message	code="ItemLookup.path"/></td>
		<td class="labelInfo" id="showNavigationLable">${paymentObj.paymentRef}</td>
	</tr>

	<tr>
		<td class="labelBg" width="25%"><spring:message	code="ItemGroup.code"/></td>
		<td class="labelInfo"><input type="text" name="groupCode" id="groupCode" value="${pageContainer.itemGroupCode}"
		 onchange="fetchItemGroupList(this.value,null);"  class="textFieldAmount"  />
		<span class="errorTxt" id="groupCode"></span></td>
	</tr>

	<tr>
		<td colspan="2">
			<table width="98%" border="1" cellpadding="5" cellspacing="0"
				bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableBorder" align="center" id=ItemTableId>
				<tr>
					<th class="labelBg"><spring:message code="Common.itemCode" /></th>
					<th class="labelBg"><spring:message code="ItemLookup.name" /></th>
					<th class="labelBg""><spring:message code="ItemLookup.level" /></th>
				</tr>
			</table>
		</td>
	</tr>

</table>
</body>
</html>


<script type="text/javascript">

	function fetchItemGroupList(code,level) {
		ItemMasterLookupController.getItemGroupListByCode(code,level,addNewItemRow);
	}
	var itemId = null;
	function addNewItemRow(returnData) {
		var checkBoxSize = returnData.length;
		var table = document.getElementById('ItemTableId');
		var rowsArray = table.rows;
		var rowCount = table.rows.length; 
		
		if(table != null && rowCount > 1) { 
			for(var i=rowCount;1<i;i--) { 
				 table.deleteRow(rowsArray[i-1].rowIndex); 
			}
		}
		var rowCount = 1;
		
		if(checkBoxSize == 0){
			var row = table.insertRow(rowCount);
			var cell1 = row.insertCell(0);
			cell1.innerHTML='No Items found';
			document.getElementById('showNavigationLable').innerHTML='';	
		} else {	
			
				var obj1 =returnData[0];
				
				getParentPath(obj1.parentItemId,obj1.itemLevel);
				
				if(obj1.subGroup == null) {
					var level = parseInt(document.getElementById('itemLevel').value)+1;		
					var subgroup=null;
					
				for (i = 0; i < checkBoxSize; i++) {
					var obj =returnData[i];
					var row = table.insertRow(rowCount);
					var cell1 = row.insertCell(0);
					
						cell1.innerHTML="<a href=\"javascript:addByOnClick('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+level+"','"+subgroup+"','"+obj.label+"')\">"+obj.itemGroupCode+"</a>";
						
						var cell2 = row.insertCell(1);
						cell2.innerHTML="<a href=\"javascript:addByOnClick('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+level+"','"+subgroup+"','"+obj.label+"')\">"+obj.label+"</a>";
			
			        rowCount++;
				}
			} else {
				
				document.getElementById('itemLevel').value=obj1.itemLevel;
				var subGroupValue=obj1.subGroup;
				
				for (i = 0; i < checkBoxSize; i++) {
					var obj =returnData[i];
					var row = table.insertRow(rowCount);
					var cell1 = row.insertCell(0);
					
					if(obj.subGroup == '0' ) {
						obj.subGroup=null;
					}
						cell1.innerHTML="<a href=\"javascript:addByOnClick('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+obj.itemLevel+"','"+obj.subGroup+"','"+obj.label+"')\">"+obj.itemGroupCode+"</a>";
						
						var cell2 = row.insertCell(1);
						cell2.innerHTML="<a href=\"javascript:addByOnClick('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+obj.itemLevel+"','"+obj.subGroup+"','"+obj.label+"')\">"+obj.label+"</a>";
		
						var cell3 = row.insertCell(2);
		    		    cell3.innerHTML="<a href=\"javascript:addByOnClick('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+obj.itemLevel+"','"+obj.subGroup+"','"+obj.label+"')\">"+obj.itemLevel+"</a>";
			
					
					
					
	    		  
	        	rowCount++;
				}
			}
		}
	}
	
	function addNewItemRow2(returnData) {
		var checkBoxSize = returnData.length;
		var table = document.getElementById('ItemTableId');
		var rowsArray = table.rows;
		var rowCount = table.rows.length; 
		
		if(table != null && rowCount > 1) { 
			for(var i=rowCount;1<i;i--) { 
				 table.deleteRow(rowsArray[i-1].rowIndex); 
			}
		}
		var rowCount = 1;
		
		if(checkBoxSize == 0){
			var row = table.insertRow(rowCount);
			var cell1 = row.insertCell(0);
			cell1.innerHTML='No Items found';
			document.getElementById('showNavigationLable').innerHTML='';	
		} else {	
			
				var obj1 =returnData[0];
				
				getParentPath(obj1.parentItemId,obj1.itemLevel);
				
				if(obj1.subGroup == null) {
					var level = parseInt(document.getElementById('itemLevel').value)+1;		
					var subgroup=null;
					
				for (i = 0; i < checkBoxSize; i++) {
					var obj =returnData[i];
					var row = table.insertRow(rowCount);
					var cell1 = row.insertCell(0);
					
						cell1.innerHTML="<a href=\"javascript:loadItem('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+level+"','"+subgroup+"','"+obj.label+"')\">"+obj.itemGroupCode+"</a>";
						
						var cell2 = row.insertCell(1);
						cell2.innerHTML="<a href=\"javascript:loadItem('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+level+"','"+subgroup+"','"+obj.label+"')\">"+obj.label+"</a>";
			
			        rowCount++;
				}
			} else {
				
				document.getElementById('itemLevel').value=obj1.itemLevel;
				var subGroupValue=obj1.subGroup;
				
				for (i = 0; i < checkBoxSize; i++) {
					var obj =returnData[i];
					var row = table.insertRow(rowCount);
					var cell1 = row.insertCell(0);
					
						cell1.innerHTML="<a href=\"javascript:loadItem('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+obj.itemLevel+"','"+obj.subGroup+"','"+obj.label+"')\">"+obj.itemGroupCode+"</a>";
						
						var cell2 = row.insertCell(1);
						cell2.innerHTML="<a href=\"javascript:loadItem('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+obj.itemLevel+"','"+obj.subGroup+"','"+obj.label+"')\">"+obj.label+"</a>";
		
						var cell3 = row.insertCell(2);
		    		    cell3.innerHTML="<a href=\"javascript:loadItem('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+obj.itemLevel+"','"+obj.subGroup+"','"+obj.label+"')\">"+obj.itemLevel+"</a>";
			
	        	rowCount++;
				}
			}
		}
	}
	
	
	function addByOnClick(id,code,level,subGroup,name) {
		
		var groupOnly =document.getElementById("groupCodeOnly").value;
		
		if(subGroup == 0 && groupOnly == 'Y') { // There is no sub group
			passCodeToMainwindow(id,code,name,level);
		} else if(subGroup ==0 && groupOnly == '') { // There is no sub group
			
			callAddItemList(id);
		
		}else if(subGroup == 'null'){   
		
			callAddAllItemList(id);
			
			
		}else if(subGroup == 'null' && id != 'null'){   
			
			callAddAllItemList(id);
			
			
		}
		else if(subGroup ==1 && groupOnly == '') { 
			callAddItemList(id);
		}else {
			document.getElementById('groupCode').value=code;
			fetchItemGroupList(code,level);
		}
	}
	
	function loadItem(id,code,level,subGroup,name){
		passCodeToMainwindow(id,code,name,level);
	}
	
	function getParentPath(itemId) {
		ItemMasterLookupController.getParentItemGroupNavigationt(itemId,showNavigationPath);
	}
	function showNavigationPath(returnData) {
		var checkBoxSize = returnData.length;
		var lableNamee='';
		var arrowImg = document.getElementById('arrowImgID');
		for (var i = (checkBoxSize-1); i >=0 ; i--) {
				var obj = returnData[i];
				if(i==0) {
				lableNamee=lableNamee+"<a href=\"javascript:passCodeToMainwindow('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+obj.itemLevel+"','"+obj.subGroup+"','"+obj.label+"')\">"+obj.label+"</a>";
				}
				else {
					lableNamee=lableNamee+"<a href=\"javascript:addByOnClick('"+obj.lableValue+"','"+obj.itemGroupCode+"','"+obj.itemLevel+"','"+obj.subGroup+"','"+obj.label+"')\">"+obj.label+"</a>  "+arrowImg.innerHTML;
					lableNamee=lableNamee+"   ";
				}
		}
		document.getElementById('showNavigationLable').innerHTML=lableNamee;
	}
	function passCodeToMainwindowByLoad(id,code,level,subGroup,name){
		passCodeToMainwindow(id,code,name,level);
	}
	function passCodeToMainwindow(valueID,valueCode,valueName,valueLevel){
		document.getElementById('groupCode').value=valueCode;
		var lookupObj = new Object();
		lookupObj.idValue = valueID;
		lookupObj.idCodeValue = valueCode;
		lookupObj.idNameValue = valueName;
		lookupObj.idLevelValue = valueLevel;
		window.returnValue = lookupObj;
		self.close();
		return false;
	}
	
	function callAddItemList(id) {
		ItemMasterLookupController.getItemListByGroup(id,addNewItemRow);
	}
	
	function callAddAllItemList(id) {
		var status=document.getElementById('status').value;
		ItemMasterLookupController.getItemMaster(id,status,addNewItemRow2);
	}
	
	fetchItemGroupList(document.getElementById('groupCode').value,null);
</script>
