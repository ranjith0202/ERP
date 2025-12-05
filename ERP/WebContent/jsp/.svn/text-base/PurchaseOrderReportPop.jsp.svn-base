<%@ include file="include.jsp"%>

<%
	String contextPath = request.getContextPath();
%>
<link rel="stylesheet" type="text/css" href="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.css">
<script type="text/javascript" src="<%=contextPath%><spring:message code="paginationpath"/>jquery-latest.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.js"></script>
<script type="text/javascript" src="<%=contextPath%><spring:message code="paginationpath"/>jquery.tablesorter.pager.js"></script>
<link href="<%=contextPath%><fmt:message key="stylepath"/>mdp.css" rel="stylesheet" type="text/css" />	
<script type="text/javascript" src="<%=contextPath%><spring:message code="jspath"/>jquery.idTabs.min.js"></script>	
<link rel="stylesheet" href="<%=contextPath%>/jsp/css/style.css" type="text/css" media="screen">
<script type="text/javascript">

	function formClose(){
		window.close();
	}

</script>

<div id="contentInfo">
<table width="100%" border="1" cellpadding="5" cellspacing="0" align="center"
		bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder">
	<tr>		
		<td colspan="4" class="gridHeaderTitle">Purchase Order Details</td>		
	</tr>	
	<tr>
		<td class="labelBg" width="20%"><spring:message code="po.No" /></td>
		<td width="30%">${command.poNo}</td>
		<td class="labelBg" width="20%"><spring:message code="po.date" /></td>
		<td width="30%">${command.poDateStr}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="po.type" /></td>
		<td width="30%">${command.poType}</td>
		<td class="labelBg"><spring:message code="Common.supplier" />
		<td width="30%">${command.supplierName}</td>
	</tr>
	<tr>	
		<td class="labelBg"><spring:message code="billing.to" />
		<td>${command.billingTo}</td>
		
		<td class="labelBg"><spring:message code="shipping.to" />
		<td>${command.shippingTo}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="Common.supplier" /> <spring:message
			code="Common.refer" /></td>
		<td>${command.supplierRef}</td>
		
		<td class="labelBg">Other <spring:message code="Common.refer" />
		<td>${command.otherRef}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="dispatch.mode" /></td>
		<td>${command.dispatchMode}</td>
	
		<td class="labelBg">Other <spring:message code="po.destination"/></td>
		<td>${command.poDistination}</td>
	</tr>
	<tr>
		<td class="labelBg"><spring:message code="po.delTerms" /></td>
		<td>${command.deliveryTerms}</td>

		<td class="labelBg"><spring:message code="po.payTerms"/></td>
		<td>${command.paymentTerms}</td>
	</tr>	
	<tr>
		<td class="labelBg"><spring:message code="Common.status"/></td>
		<td colspan="3"><c:if test="${command.poStatus eq '0'}">Active</c:if>
		<c:if test="${command.poStatus eq '1'}">New</c:if>
		<c:if test="${command.poStatus eq '2'}">Delete</c:if></td>

	</tr>
	<tr>
	<td colspan="4" style="padding:20px;">
		<table width="85%" border="1" cellpadding="5" cellspacing="0" align="center"
		bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" >
		<tr>
					<c:if
						test="${command.poTypeName ne null and command.poTypeName eq 'P'}">
						<td class="labelBgBold" align="center" width="8%"><spring:message code="Pr.ReqNo" /></td>
					</c:if>

						<td class="labelBgBold" align="center" width="14%"><spring:message
							code="item.code" /></td>
						<td class="labelBgBold" align="center" width="25%"><spring:message code="Common.itemname" /></td>
						<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.uom" /></td>
						<c:if test="${command.poTypeName ne null and command.poTypeName eq 'P'}">
						<td class="labelBgBold" align="center" width="8%">Requested<br>  Qty</td>
						</c:if>
						<td class="labelBgBold" align="center" width="8%"><spring:message code="Common.orderQty" /></td>
						<td class="labelBgBold" align="center" width="17%"><spring:message code="po.dueDate" /></td>
						<td class="labelBgBold" align="center" width="5%"><spring:message code="Common.rate" /></td>
						<td class="labelBgBold" align="center" width="10%"><spring:message code="Common.amount" /></td>
			</tr>
		<tr>

				<c:forEach items="${pageContainer.purchaseDtlList}" var="poDtlObj"
					varStatus="indexCount">
					
					<tr id=newRowId>
						<c:if
							test="${command.poTypeName ne null and command.poTypeName eq 'P'}">
						
							<td class="labelInfo" align="center">${poDtlObj.prNo}</td>
						</c:if>

						<td class="labelInfo" align="center">${poDtlObj.itemObj.itemCode}</td>
						<td class="labelInfo" align="center">${poDtlObj.itemObj.itemDisplayName}</td>
						<td class="labelInfo" align="center">${poDtlObj.uomObj.uomName}</td>
						<c:if
							test="${command.poTypeName ne null and command.poTypeName eq 'P'}">

							<td class="labelInfo" align="center">${poDtlObj.poReqQty}</td>
						</c:if>
						<td class="labelInfo" align="center">${poDtlObj.poOrderQty}</td>
						<td class="labelInfo" align="center">${poDtlObj.dueDtStr}</td>
						<td class="labelInfo" align="right">${poDtlObj.basic}</td>
						<td class="labelInfo" align="right">${poDtlObj.poItemAmount}</td>

					</tr>
				</c:forEach>
			</tr>
	  </table>
	  </td>
	  </tr>
			
			<tr valign="top">
			<td colspan="2">
				<table width="100%" border="1" cellpadding="2" cellspacing="0" 
					bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="left">
					<tr>
						<td class="labelBgBoldLeft" width="30%"><spring:message code="Common.noofItem" /></td>	
						<td class="labelInfo" align="center" width="20%">${command.noItems}</td>
						<td class="labelBgBoldLeft" width="30%">Actual Freight Amount</td>
						<td class="labelInfo" align="center" width="10%">${command.totFreightCalc}</td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" ><spring:message code="Common.totalQty"/></td>
						<td class="labelInfo" align="center">${command.totalQty}</td>
					</tr>
					
				</table>
			</td>
			<td colspan="2">
				<table width="83%" border="1" cellpadding="2" cellspacing="0" 
					bordercolor="#b7caf5" bgcolor="#FFFFFF" class="tabTableGridBorder" align="left">
					<tr>
						<td class="labelBgBoldLeft" width="65%">Total Amount</td>
						<td class="labelInfo" align="right">${command.totBasic}</td>					
					</tr>
					<tr>
						<td class="labelBgBoldLeft">Exceise Duty</td>
						<td class="labelInfo" align="right">${command.totExceisDuty}	</td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" >CST</td>
						<td class="labelInfo" align="right">${command.totCst}</td>	
					</tr>
					<tr>
						<td class="labelBgBoldLeft" >VAT</td>
						<td class="labelInfo" align="right">${command.totVat}	</td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" >Freight Amount</td>
						<td class="labelInfo" align="right">${command.totFreightAmt}</td>	
					</tr>
					<tr>
						<td class="labelBgBoldLeft" >Sub Total</td>
						<td class="labelInfo" align="right">${command.subTotal}	</td>
					</tr>
					<tr>
						<td class="labelBgBoldLeft" >Round off</td>
						<td class="labelInfo" align="right">${command.roundOf}	</td>					
					</tr>
					<tr>
						<td class="labelBgBoldLeft" >TOTAL</td>
						<td class="labelInfo" align="right">${command.totalAmount}	</td>
					</tr>
				</table>
			</td>
		</tr>
	  <tr>
	  	<td colspan="6" align="center" >
			<div style="btnPlace">
		    	<button type="button" class="button" name="loginButton"
					onclick="formClose();" title="Close" id="resetBtnId">
				Close</button>
			</div>
		</td>
	 </tr>
 </table>
</div>
	