var defaultFraction=2;
var defaultQtyFraction=0;
var floatRegExp=2;
function getRoundedValue(unRoundVal) {	
	return parseFloat(unRoundVal).toFixed(defaultFraction);
}

function getDefaultRoundedValue(unRoundVal) {	
	return parseFloat(unRoundVal).toFixed(2);
}

function getRoundedQty(unRoundVal) {	
	return parseFloat(unRoundVal).toFixed(defaultQtyFraction);
}

function getRoundedAmount(columnName,thisObj,value){
	var rowObj = thisObj.parentNode.parentNode;	
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
	var id=firstInputElement.value;
	if(isNaN(value)){
		document.getElementById(columnName+id).value=0.00;
	}else{
		document.getElementById(columnName+id).value=getRoundedValue(value);
	}
	
}

function getRoundedAmount1(value,columnName){
		
	document.getElementById(columnName).value=getRoundedValue(value);
}

//Total Amount Calculation
function getTotalAmount(fromColumn,size,toColumName) {
	var numRegExp = floatRegExp;
	var total=0;
	for(var i=0;i<size;i++) {
		if(document.getElementById(fromColumn+i) !=null && document.getElementById(fromColumn+i).value != '' ) {
			if(document.getElementById(fromColumn+i).value == ''){
				document.getElementById(fromColumn+i).value=0;
			}
			
			if(!isNaN(document.getElementById(fromColumn+i).value)){
				total +=parseFloat(document.getElementById(fromColumn+i).value);
			}
			
			if(document.getElementById(fromColumn+i).value == 0){
				document.getElementById(fromColumn+i).value='';
			}
		}
	}
	if(isNaN(total)) {
		document.getElementById(toColumName).value=0.00;
	}else{
		document.getElementById(toColumName).value=getRoundedValue(total);
	}
	
}

//Total Rate Calculation
function getRateCalculation(fromColumn1,fromColumn2,thisObj,toColumn) {
	var rowObj = thisObj.parentNode.parentNode;	
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
	var id=firstInputElement.value;
	var totalRate=0;
	
	if(null != document.getElementById('itemId_'+id) && document.getElementById('itemId_'+id).value != '') {
		
		totalRate=parseFloat((document.getElementById(fromColumn1+id).value)*(document.getElementById(fromColumn2+id).value));	
		document.getElementById(toColumn+id).value=getRoundedValue(totalRate);
	}
}

//Grid Discount Amount Calculation
function getDiscountAmtCalculation(discountColumn,amountColumn,thisObj) {
	
	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
    var id=firstInputElement.value;
    
    var totalDiscAmt=0;
    
    if(document.getElementById(discountColumn+id).value == null && document.getElementById(discountColumn+id).value == ""){
    	
    	document.getElementById(discountColumn+id).value=0;
    
    }
   
     var discountAmt = document.getElementById(amountColumn+id).value*document.getElementById(discountColumn+id).value/100;
     totalDiscAmt=(document.getElementById(amountColumn+id).value)-discountAmt;

     document.getElementById(amountColumn+id).value =getRoundedValue(totalDiscAmt);
	
}

//Normal Discounted Amount and Total AmountCalculation
function getDiscountedAmt(discountColumn,amountColumn,discountedAmt,finalAmount){
	
     var totalDiscAmt=0;
     var discountedAmtValue = document.getElementById(amountColumn).value*document.getElementById(discountColumn).value/100;
     
     totalDiscAmt=(document.getElementById(amountColumn).value)-discountedAmtValue;

     document.getElementById(finalAmount).value =getRoundedValue(totalDiscAmt);
     document.getElementById(discountedAmt).value =getRoundedValue(discountedAmtValue);
	
}

//Total Item Count
function getTotalItemCount(tableId,columnName) {
    var tableObj=document.getElementById(tableId);
	var count=tableObj.rows.length;
	document.getElementById(columnName).value=count-1;
}

//Total Quantity
 function getTotalQty(rowCount,columnName,toColumnName) { 

	 var totalQty=0; 
	 for(var i=0;i<rowCount;i++) {
		 if(document.getElementById('itemId_'+i) !=null && document.getElementById('itemId_'+i).value != '' ) {
	 		 if(document.getElementById(columnName+i).value =='') {
	 			document.getElementById(columnName+i).value=0; 
	 		 }
			 totalQty +=parseFloat(document.getElementById(columnName+i).value);
			
			if(document.getElementById(columnName+i).value == 0){
				document.getElementById(columnName+i).value='';
			}
	    }
	}
	document.getElementById(toColumnName).value=totalQty; 
 }

//Clear Id Value if change the lookup field 

 function clearGridLookupId(thisObj,columnName){
	var rowObj = thisObj.parentNode.parentNode;	
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
	var id=firstInputElement.value;
	document.getElementById(columnName+id).value='';
 }
 
//Dynamic Remove Rows
 function dynamicRemoveRows(tableID,rowCount,columnName,minRows) {

	for(var i=0;i<rowCount;i++) {
		 if(document.getElementById(columnName+i) !=null){
			if(document.getElementById(columnName+i).checked) {

				var table= document.getElementById(tableID);
				var size=table.rows.length;				
				if(size > minRows) {
					var elementObj = document.getElementById(columnName+i);
					var rowObj = elementObj.parentNode.parentNode;
					if(rowObj != null) {	
						 table.deleteRow((rowObj.rowIndex));
					}
				} else {
					alert(getErrorMsg("Can_not_remove_rows_atleast_one_row_should_be_present"));
					document.getElementById(columnName+i).checked=false;
				}
		    }
	    }
	 }
 }
 
//Dynamic Remove Confirmation 
 function dynamicRemoveConfirm(tableID,rowCount,columnName,minRows){
	var checkCount=0;
	for(var i=0;i<rowCount;i++){
		if(null !=document.getElementById(columnName+i)){
			if(document.getElementById(columnName+i).checked) {
				checkCount+=1;
			}
		}
	}
	
	if(checkCount > 0) {
		var conf=confirm(getErrorMsg("Do_you_want_to_remove_selected_row"));
	    if(conf) { 
	    	dynamicRemoveRows(tableID,rowCount,columnName,minRows);
	    }else {
	        return false;
		 }
	} else {
		alert(getErrorMsg("Please_check_the_checkbox_to_remove_row"));
	}
 }

//Remove Rows
 function removeRows(tableID,rowCount,columnName) {

	for(var i=0;i<rowCount;i++) {
		 if(document.getElementById(columnName+i) !=null){
			if(document.getElementById(columnName+i).checked) {

				var table= document.getElementById(tableID);
				var size=table.rows.length;				
				if(size > 2 && rowCount > 1) {
					var elementObj = document.getElementById(columnName+i);
					var rowObj = elementObj.parentNode.parentNode;
					if(rowObj != null) {	
						 table.deleteRow((rowObj.rowIndex));
					}
				} else {
					alert(getErrorMsg("Can_not_remove_rows_atleast_one_row_should_be_present"));
					document.getElementById(columnName+i).checked=false;
				}
		    }
	    }
	 }
 }


 //Remove Confirmation 
 function removeConfirm(tableID,rowCount,columnName){

	var checkCount=0;
	for(var i=0;i<rowCount;i++){
		if(null !=document.getElementById(columnName+i)){
			if(document.getElementById(columnName+i).checked) {				
				checkCount+=1;				
			}
		}
	}
	
	if(checkCount > 0){
		var conf=confirm(getErrorMsg("Do_you_want_to_remove_selected_row"));
	    if(conf) { 	    	
	    	removeRows(tableID,rowCount,columnName);
	    }else {
	        return false;
		 }
	} else {
		alert(getErrorMsg("Please_check_the_checkbox_to_remove_row"));
	}
 }
 
 //internal remove rows
 function internalRemoveRows(tableID,rowCount,columnName,minRows) {

		for(var i=0;i<rowCount;i++) {

			var table= document.getElementById(tableID);
			var size=table.rows.length;

			if(size > minRows) {
				var elementObj = document.getElementById(columnName+i);
				
				if(null != elementObj) {
					var rowObj = elementObj.parentNode.parentNode;
					
					if(rowObj != null) {	
						 table.deleteRow((rowObj.rowIndex));
					}
				}
			}
			
		}
	 }
 
//Purchase Remove Confirmation 
 function purRmvConfirm(tableID,rowCount,columnName,reqIdCol,itemIdCol,uomIdCol,inQtyCol,arrValue){

	var checkCount=0;
	for(var i=0;i<rowCount;i++){
		if(null !=document.getElementById(columnName+i)){
			if(document.getElementById(columnName+i).checked) {
				checkCount+=1;
			}
		}
	}
	
	if(checkCount > 0){
		var conf=confirm(getErrorMsg("Do_you_want_to_remove_selected_row"));
	    if(conf) { 
	    	purRmvRows(tableID,rowCount,columnName,reqIdCol,itemIdCol,uomIdCol,inQtyCol,arrValue);
	    }else {
	        return false;
		 }
	} else {
		alert(getErrorMsg("Please_check_the_checkbox_to_remove_row"));
	}
 }
 //purchase Remove Row
 function purRmvRows(tableID,rowCount,columnName,reqIdCol,itemIdCol,uomIdCol,inQtyCol,arrValue) {

	 	var valArr=new Array();
	 	var valArr=arrValue;
		for(var i=0;i<rowCount;i++) {
			 if(document.getElementById(columnName+i) !=null){
				if(document.getElementById(columnName+i).checked) {

					var table= document.getElementById(tableID);
					var size=table.rows.length;
					
					var reqId=document.getElementById(reqIdCol+i).value;
					var itemId =document.getElementById(itemIdCol+i).value;
					var uomId=document.getElementById(uomIdCol+i).value;
					var inQty=document.getElementById(inQtyCol+i).value;
					
					
					
					if(size > 2) {
						var elementObj = document.getElementById(columnName+i);
						var rowObj = elementObj.parentNode.parentNode;
						if(rowObj != null) {	
							 table.deleteRow((rowObj.rowIndex));
							 
							 if(reqId != null && reqId !=''){
									
									var rowVal=reqId+"_"+itemId+"_"+uomId+"_"+inQty;
									valArr.push(rowVal);
									arrValue=valArr;
								}
						}
					} else {
						alert(getErrorMsg("Can_not_remove_rows_atleast_one_row_should_be_present"));
						document.getElementById(columnName+i).checked=false;
					}
			    }
		    }
		 }
	 }
 
 //Clear Err Msg of New AddedRow
 function clearAddRowErrMsg(fieldIdList,rowId){
		for(var i=0;i<fieldIdList.length;i++){
			if(null != document.getElementById(fieldIdList[i]+rowId+'errId')){
				document.getElementById(fieldIdList[i]+rowId+'errId').innerHTML="";
			}
		}
	}
 //Find duplicate item/Ledger id.
 function checkDuplicateRecord(rowCount,columnName){
	 
	
	 for(var i=0;i<rowCount;i++){
		 
		 if(document.getElementById(columnName+i) !=null && document.getElementById(columnName+i).value !=''){ 
			 var id1=document.getElementById(columnName+i).value;
			 for(var j=i+1;j<rowCount;j++){ 
				if(document.getElementById(columnName+j) !=null) {
				 var id2=document.getElementById(columnName+j).value;
				 	if(parseFloat(id1) == parseFloat(id2)){
						alert(getErrorMsg("This_Id_Code_is_already_selected_Please_verify_id"));
						return true;
					}
				}
			 }
		 }
	 }
	return false;
 }
function checkDuplicateId(rowCount,columnName,rowId){
	 
	var id1=document.getElementById(columnName+rowId).value;
	
	 for(var i=0;i<rowCount;i++) {
		 
		 if(i != rowId && document.getElementById(columnName+i) !=null && 
				 document.getElementById(columnName+i).value !=''){ 
			 var id2=document.getElementById(columnName+i).value;
			
		 	if(parseFloat(id1) == parseFloat(id2)){
				alert(getErrorMsg("This_Id_Code_is_already_selected_Please_verify_id"));
				return true;
			} 
		 }
	 }
	 return false;
 }
 
 function checkEnquiryDupRecord(rowCount,columnName,rowId){
	 
	 for(var i=0;i<rowCount;i++){
		 if(i != rowId && document.getElementById(columnName+i) !=null && 
				 document.getElementById(columnName+i).value !=''){ 
			 var id1=document.getElementById(columnName+i).value;
			 for(var j=i+1;j<rowCount;j++){ 
				if(document.getElementById(columnName+j) !=null) {
				 var id2=document.getElementById(columnName+j).value;
				 	if(parseFloat(id1) == parseFloat(id2)){
						alert(getErrorMsg("This_Id_Code_is_already_selected_Please_verify_id"));
						return true;
					} 
				}
			 }
		 }
	 }
	 return false;
 }
 

 function getErrorMsg(errorCode){
 	return error_dictonary[errorCode];
 }
 
 function checkDuplicateRecord1(rowCount,columnName,columnNameTwo){
	 
	 var duplicateFlag = true;
	 for(var i=0;i<rowCount;i++) {
		if(document.getElementById(columnName+i) !=null) {
			
			 if(document.getElementById(columnName+i).value !=null && document.getElementById(columnName+i).value !=""
				 &&document.getElementById(columnNameTwo+i).value !=null && document.getElementById(columnNameTwo+i).value !=""){
				 
				 var id1=document.getElementById(columnName+i).value;
				 var idTwo1=document.getElementById(columnNameTwo+i).value;
				 for(var j=i+1;j<rowCount;j++){
					 if(document.getElementById(columnName+j) !=null){
						 if(( document.getElementById(columnName+j).value !="") &&
								(document.getElementById(columnNameTwo+j).value !=null && document.getElementById(columnNameTwo+j).value !="")){
						 var id2=document.getElementById(columnName+j).value;
						 var idTwo2=document.getElementById(columnNameTwo+j).value;
						 
						    if((id1 == id2 && idTwo1 == idTwo2)){
								 //alert(getErrorMsg("This_Id_Code_and_UOM_Code_is_already_selected_Please_verify_id_or_UOM"));
							     document.getElementById('itemcode_'+j+'errId').innerHTML ="Duplicate";
								 document.getElementById(columnNameTwo+j+'errId').innerHTML = "Duplicate";
								 duplicateFlag = false;
						    }
						}
					 }
			 }
		 }
		}
   }
	 return duplicateFlag;
 }
 
 //Expense Total Amount Calculation And Total Amount Calculation
 function getFinalNetAmountByExp(expAmount,expenseSize,expTotAmount,salesAmount,discPerc,discAmt,totalAmount){    		
		var xepAmt;
		var expTot=0.0;    		

     var expSize = document.getElementById(expenseSize).value;
    	for(var i=0;i<expSize;i++){    	    	
	        xepAmt = document.getElementById(expAmount+i).value;
	    	if(xepAmt !="" && xepAmt != null){
	    		expTot +=parseFloat(xepAmt);  
	    	}
	    }   	
	    document.getElementById(expTotAmount).value=getRoundedValue(expTot);  

	    finalNetAmount(salesAmount,discPerc,discAmt,totalAmount,expTotAmount);   
	    
		}
   
//Total Sales Amount Calculation From Grid
 function getTotalSalesAmount(gridAmtColumn,size,salesAmount,expAmount,expSize,expTotAmt,discPerc,discAmt,totalAmt){                                                             
 	//var numRegExp =  /^\d*(\.\d{1,2})?$/;																		   
 	var total=0;																								   
 	for(var i=0;i<size;i++){
 		if(document.getElementById(gridAmtColumn+i) !=null){
 			if(document.getElementById(gridAmtColumn+i).value == ''){
 				document.getElementById(gridAmtColumn+i).value=0;
 			} /*else if(! numRegExp.exec(trim(document.getElementById(gridAmtColumn+i).value))) {
 				document.getElementById(gridAmtColumn+i).value=0;
 			}*/
 			total +=parseFloat(document.getElementById(gridAmtColumn+i).value);
 			
 			if(document.getElementById(gridAmtColumn+i).value == 0){
 				document.getElementById(gridAmtColumn+i).value='';
 			}
 		}
 	}
 	document.getElementById(salesAmount).value=getRoundedValue(total);

     finalNetAmount(salesAmount,discPerc,discAmt,totalAmt,expTotAmt);
 }
	 
//Final Net Amount Calculation And Discount Amount Calculation 
 function finalNetAmount(salesAmount,discPerc,discAmt,totalAmount,expTotAmount){
   	 
   	   var totAmount = document.getElementById(salesAmount).value;
   		 if(totAmount != "" && totAmount != null){
   	    	var discountPer = document.getElementById(discPerc).value;
   	    	 if(discountPer != "" && discountPer != null){
   	    		
   	    		getDiscountedAmount(salesAmount,discPerc,discAmt,totalAmount,expTotAmount);
   	    	 } else {
   	    		 document.getElementById(totalAmount).value=totAmount;
   	    	  	 document.getElementById(discPerc).value=0;
   	    	   	 document.getElementById(discAmt).value=0;
   	    	 }
   		 } else {
   			 var expTotAmt = document.getElementById(expTotAmount).value;
   			 if(expTotAmt != "" && expTotAmt != null){
   				 document.getElementById(totalAmount).value =getRoundedValue(expTotAmt);
   			 } else{
   			 document.getElementById(salesAmount).value =0;
   			 document.getElementById(totalAmount).value=0;
   			 }
   		 }
      }      
   
//Discount Amount Calculation and Return Final Net Amount	 
  function getDiscountedAmount(salesAmount,discPerc,discAmt,totalAmount,expTotAmount){
 	 
 	     var totalDiscAmt=0.0,discountAmt=0.0,discountAmt=0.0,discountedAmtValue=0.0;
 	     
 	      salesAmt=document.getElementById(salesAmount).value;
 	      discountAmt=document.getElementById(discPerc).value; 	     
 	     
 	     if(salesAmt !=null && salesAmt !="" && discountAmt !=null && discountAmt !=""){
 	    	
 	      discountedAmtValue = salesAmt*discountAmt/100;
 	     totalDiscAmt=salesAmt-discountedAmtValue;
 	     document.getElementById(discAmt).value =getRoundedValue(discountedAmtValue);
 	    
 	     
 	     var expTotAmt = document.getElementById(expTotAmount).value;
	    	 if(expTotAmt != "" && expTotAmt != null){
				document.getElementById(totalAmount).value=getRoundedValue(totalDiscAmt) + getRoundedValue(expTotAmt);
		 	 } else {
		 		document.getElementById(totalAmount).value=getRoundedValue(totalDiscAmt);
		 	 }    	     
 	     }    	         		
 	}
  
//Find Duplicate Adjustment Account Based on Adjustment Type
  
  function checkDuplicateAdjAcctWithType(rowCount,columnName,adjType){
		 
	 	
	 	 for(var i=0;i<rowCount;i++){
	 		 
	 		 if((document.getElementById(columnName+i) !=null && document.getElementById(columnName+i).value !='')
	 				 && (document.getElementById(adjType+i) !=null && document.getElementById(adjType+i).value !='')){ 
	 			 
	 			 var id1=document.getElementById(columnName+i).value;
	 			 
	 			 var adjtype1=document.getElementById(adjType+i).value;
	 			 
	 			 for(var j=i+1;j<rowCount;j++){ 
	 				 
	 				if((document.getElementById(columnName+j) !=null) && (document.getElementById(adjType+i) !=null )) {
	 					
	 				 var id2=document.getElementById(columnName+j).value;
	 				 var adjtype2=document.getElementById(adjType+j).value;
	 				 
	 				 if(parseFloat(adjtype1) == parseFloat(adjtype2)){
	 					 
	 					 if(parseFloat(id1) == parseFloat(id2)){
	 				 		
	 						alert(getErrorMsg("This_Id_Code_is_already_selected_Please_verify_id"));
	 						return true;
	 						
	 					} else {
	 						return false;
	 					}
	 				 }else{
	 					 
	 					return false;
	 				 }
	 				}
	 			 }
	 		 }
	 	 }
	  }
  
  //----------------------------------------------------------------------------------------------------------------------
 
  