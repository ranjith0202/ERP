var regExp= /^\d*(\\d{1,2})?$/;

function getFinalAmountCal(index,expOperType,expAmt,netAmt){
	var returnAmount=0.0;

	if(expAmt != null && expAmt != ""){

		if(expOperType == '43'){
			returnAmount=parseFloat(netAmt)+parseFloat(expAmt);
		}else if(expOperType == '45'){
			returnAmount=parseFloat(netAmt)-parseFloat(expAmt);
		}else if(expOperType == '42'){
			returnAmount=parseFloat(netAmt)*parseFloat(expAmt);
		}else{
			returnAmount=parseFloat(netAmt)/parseFloat(expAmt);
		}
	}
	return returnAmount;

}


function getEditExpReturnAmt(index,totAmt,salesAmt,finalAmt){
	var expTotalAmt=0.0;
	var expTotal = document.getElementById("expTotAmount").value;
    var expType=document.getElementById("expression"+index+"Type").value;
    var expOperType=document.getElementById("expOper"+index+"Type").value;
	var expAmt=document.getElementById("exprssion"+index+"Amount").value;

	if(expType == 'N'){
		   var netAmt=document.getElementById(totAmt).value;
		   document.getElementById("expense"+index+"Amount").value=getRoundedValue(getFinalAmountCal(index,expOperType,expAmt,netAmt));
		   expTotalAmt +=parseFloat(document.getElementById("expense"+index+"Amount").value);
		   
		}else{
			var salesAmnt=document.getElementById(salesAmt).value;
			document.getElementById("expense"+index+"Amount").value=getRoundedValue(getFinalAmountCal(index,expOperType,expAmt,salesAmnt));
			expTotalAmt +=parseFloat(document.getElementById("expense"+index+"Amount").value);
		}
	
	document.getElementById("expTotAmount").value=getRoundedValue(expTotalAmt);
	getTotalExpAmount(totAmt,finalAmt);
	
}

function getTotalExpAmount(totalAmt,finalAmt){

	  var size=5;
	  var expTotalAmt=0.0;
	  
	  for(var i=1;i<=size;i++){
		  
		  if(document.getElementById("expense"+i+"Amount") != null){
			  
			  if(!floatRegExp.exec(trim(document.getElementById("expense"+i+"Amount").value))){
				  document.getElementById("expense"+i+"Amount").value =0.0;
			  }

		      if(document.getElementById("expense"+i+"Amount").value != null && document.getElementById("expense"+i+"Amount").value != ""){
		          expTotalAmt += parseFloat(document.getElementById("expense"+i+"Amount").value);
		      }
		  }
		}
	  document.getElementById("expTotAmount").value=getRoundedValue(expTotalAmt);

	  getFinalAmountFrmExpAmt('expTotAmount',totalAmt,finalAmt);
	}

function getExpenseDetails(totalAmt,salesAmt,i,expTotalAmt){
	
	if(document.getElementById("formula"+i+"Type") != null){
		
		   var formulaType=document.getElementById("formula"+i+"Type").value;
		   var expType=document.getElementById("expression"+i+"Type").value;
		   var expOperType=document.getElementById("expOper"+i+"Type").value;
		   var expAmt=document.getElementById("exprssion"+i+"Amount").value;
		   var fixedAmt=document.getElementById("fixed"+i+"Amount").value;
		  
		   if(formulaType == 'E'){
			   if(expType == 'N'){
				   var netAmt=document.getElementById(totalAmt).value;
				   document.getElementById("expense"+i+"Amount").value=getRoundedValue(getFinalAmountCal(i,expOperType,expAmt,netAmt));
				   expTotalAmt +=parseFloat(document.getElementById("expense"+i+"Amount").value);
				   
				}else{		
					var salesAmnt=document.getElementById(salesAmt).value;
					document.getElementById("expense"+i+"Amount").value=getRoundedValue(getFinalAmountCal(i,expOperType,expAmt,salesAmnt));
					expTotalAmt +=parseFloat(document.getElementById("expense"+i+"Amount").value);
				}
			  }else{
				  if(fixedAmt != null && fixedAmt !=""){
					  document.getElementById("expense"+i+"Amount").value=getRoundedValue(fixedAmt);
					  expTotalAmt +=parseFloat(document.getElementById("expense"+i+"Amount").value);
				  }
			}
	    }
	
	    return expTotalAmt;
  }
	


function getTotalNetAmtNew(totalAmt,salesAmt,finalAmt){ 

	  var size=5;
	  var expTotalAmt=0.0;

	  for(var i=1;i<=size;i++){
		  
		  if(i==1){
			  expTotalAmt = getExpenseDetails(totalAmt,salesAmt,i,expTotalAmt);
		  }
		  if(i==2){
					  
			  expTotalAmt = getExpenseDetails(totalAmt,salesAmt,i,expTotalAmt);
		  }
		  if(i==3){
			  expTotalAmt = getExpenseDetails(totalAmt,salesAmt,i,expTotalAmt);
		  }
		  if(i==4){
			  expTotalAmt = getExpenseDetails(totalAmt,salesAmt,i,expTotalAmt);
		  }
		  if(i==5){
			  expTotalAmt = getExpenseDetails(totalAmt,salesAmt,i,expTotalAmt);
		   }
	  }

	  document.getElementById("expTotAmount").value=getRoundedValue(expTotalAmt);
	  getFinalAmountFrmExpAmt("expTotAmount",totalAmt,finalAmt);
	}


function getFinalAmountFrmExpAmt(expTotalAmt,totalAmt,finalAmt){

    var totalAmtValue = document.getElementById(totalAmt).value;
    var expTotalAmtValue = document.getElementById(expTotalAmt).value;
    var finalTotalAmt =0;
    
    if(expTotalAmtValue !=null){
		if(expTotalAmtValue == ''){
			expTotalAmtValue=0;
		} else if(expTotalAmtValue == null) {
			expTotalAmtValue=0;
		}
		finalTotalAmt = parseFloat(totalAmtValue) + parseFloat(expTotalAmtValue);
	}
    if(document.getElementById(finalAmt) != null){
    	
    	document.getElementById(finalAmt).value = getRoundedValue(finalTotalAmt);
    }
	
	
	if(document.getElementById('netAmount') != null){
		document.getElementById('netAmount').value = getRoundedValue(finalTotalAmt);
		getRounOffAmount(finalAmt,'roundOff','netAmount');
		
	}
}


function getDiscountedAmountIn(amountColumn,discountColumn,discountedAmt,totAmount,expTotAmount,finalAmount){

    var totalDiscAmt=0;
    if(document.getElementById(discountColumn) !=null){
    	
			if(document.getElementById(discountColumn).value == ''){
				document.getElementById(discountColumn).value=getRoundedQty(0.0);
				
			}else if(!floatRegExp.exec(trim(document.getElementById(discountColumn).value))){
				
				document.getElementById(discountColumn).value=getRoundedQty(0.0);
			}
		}
    var discountedAmtValue = document.getElementById(amountColumn).value*document.getElementById(discountColumn).value/100;
    totalDiscAmt=(document.getElementById(amountColumn).value)-discountedAmtValue;
    document.getElementById(discountedAmt).value =getRoundedValue(discountedAmtValue);
    document.getElementById(totAmount).value =getRoundedValue(totalDiscAmt);
	getFinalAmountFrmExpAmt(expTotAmount,totAmount,finalAmount);
}

//Grid Discount Amount Calculation
function getDiscountAmtCalculationIn(discountColumn,amountColumn,thisObj,qty,rate){	
	
	var rowObj = thisObj.parentNode.parentNode;
	var firstCell = rowObj.cells[0];
	var allElements = firstCell.getElementsByTagName('input');
    var firstInputElement = allElements[0];
	var id=firstInputElement.value;
    var totalDiscAmt=0;
    var totalRate=0;
    var discountAmt=0;  
    totalRate=parseFloat((document.getElementById(qty+id).value)*(document.getElementById(rate+id).value));  
    if(document.getElementById(discountColumn+id) !=null){
			if(document.getElementById(discountColumn+id).value == ''){
				document.getElementById(discountColumn+id).value=getRoundedQty(0);
			} 			
			discountAmt = totalRate*document.getElementById(discountColumn+id).value/100;
		}
   if(document.getElementById("discountAmount_"+id) != null){ 	
    	document.getElementById("discountAmount_"+id).value=getRoundedValue(discountAmt);
    }
    if(document.getElementById("discountAmountTwo_"+id) != null){
    	document.getElementById("discountAmountTwo_"+id).value=getRoundedValue(discountAmt);
    }  
    totalDiscAmt=parseFloat(totalRate)-discountAmt;
    document.getElementById(amountColumn+id).value =getRoundedValue(totalDiscAmt);
   
}


function getTotalSalesAmountIn(gridAmtColumn,size,salesAmount,discPerc,discAmt,totalAmt,finalAmt){  							
	var total=0;	
 	for(var i=0;i<size;i++){
 		if(document.getElementById(gridAmtColumn+i) !=null){
 			if(document.getElementById(gridAmtColumn+i).value == ''){
 				document.getElementById(gridAmtColumn+i).value=getRoundedValue(0.0);
 			} else if(! floatRegExp.exec(trim(document.getElementById(gridAmtColumn+i).value))) {
 				document.getElementById(gridAmtColumn+i).value=getRoundedValue(0.0);
 			}
 			total +=parseFloat(document.getElementById(gridAmtColumn+i).value);
 			
 		}
 	}
 	document.getElementById(salesAmount).value=getRoundedValue(total);
 	document.getElementById(totalAmt).value=getRoundedValue(total);
 	getTotalNetAmtNew(totalAmt,salesAmount,finalAmt);
 	getDiscountedAmountIn(salesAmount,discPerc,discAmt,totalAmt,'expTotAmount',finalAmt);	
 	
 }

function getRateCalculation1(fromColumn1,fromColumn2,thisObj,toColumn,discPer){
	
	var rowObj = thisObj.parentNode.parentNode;	
	var firstCell = rowObj.cells[0];
    var allElements = firstCell.getElementsByTagName('input');
	var firstInputElement = allElements[0];
	var id=firstInputElement.value;
	var totalRate=0;

	if(document.getElementById(fromColumn1+id) != null && document.getElementById(fromColumn2+id) != null){
		
		if(document.getElementById(fromColumn1+id).value == ''){
			
			document.getElementById(fromColumn1+id).value =getRoundedValue(0.0);
			
		}
		/*else if(!regExp.exec(trim(document.getElementById(fromColumn1+id).value))){
			
			document.getElementById(fromColumn1+id).value =getRoundedValue(0.0);
			
		}*/
		if(document.getElementById(fromColumn2+id).value == ''){
			
			document.getElementById(fromColumn2+id).value =getRoundedValue(0.0);
		}
		
		/*else if(!regExp.exec(trim(document.getElementById(fromColumn2+id).value))){
			
			document.getElementById(fromColumn2+id).value =getRoundedValue(0.0);
			
		}*/
		
		totalRate=parseFloat((document.getElementById(fromColumn1+id).value)*(document.getElementById(fromColumn2+id).value));	
		document.getElementById(toColumn+id).value=getRoundedValue(totalRate);
		
		
		
		if(document.getElementById('netAmountTwo_'+id) !=  null){		
			document.getElementById('netAmountTwo_'+id).value = getRoundedValue(totalRate);
		}
		if(document.getElementById('netAmount_'+id) !=  null){
			
			document.getElementById('netAmount_'+id).value = getRoundedValue(totalRate);
			getDiscountAmtCalculationIn(discPer,'netAmount_',thisObj,fromColumn1,fromColumn2);	
		}else{
			
			getDiscountAmtCalculationIn(discPer,toColumn,thisObj,fromColumn1,fromColumn2);
		}
	}
}
function getTotalQty1(rowCount,columnName,toColumnName) {
	
	 var Qty=0;
	 var totalQty=0; 
	 for(var i=0;i<rowCount;i++) {
	 	 if(document.getElementById(columnName+i) !=null){
	 		 if(! floatRegExp.exec(trim(document.getElementById(columnName+i).value)) ||
	 		 	(document.getElementById(columnName+i).value =='')) {
	 			document.getElementById(columnName+i).value=0; 
	 		 }
			 totalQty +=parseFloat(document.getElementById(columnName+i).value);
			
			/*if(document.getElementById(columnName+i).value == 0){
				document.getElementById(columnName+i).value='';
			}*/
	    }
	}	
	document.getElementById(toColumnName).value=totalQty; 
}

function getTotalItemCount1(tableId,columnName) {
    var tableObj=document.getElementById(tableId);
	var count=tableObj.rows.length;
	document.getElementById(columnName).value=count-1;
}


function taxAmountCalc(thisObj,taxId,itemAmt,k,saleAmt,discPer,discAmt,totAmt,finalAmt,expTotAmt,type,netAmount){


	 var id = commonElementValueMethods(thisObj);
	 var amtTotal=0.0;
	 var gridSize=k;
	 getTotalSalesAmountIn(netAmount,gridSize,saleAmt,discPer,discAmt,totAmt,finalAmt);
	 for(var i=0;i<gridSize;i++){
		 
		 getGridDiscAmt('itemDiscountPer_','netAmount_',i,'itemQty_','itemRate_');
		 for(var j=1;j<=5;j++){
			 
			 var gridAmt=0.0;
			 if(document.getElementById("tax"+j+"Percentage_"+i) != null || document.getElementById("tax"+j+"Amount_"+i) != null){
				 
				 var netAmt =document.getElementById(netAmount+i).value;
				 if(type == 'P'){
					 if(document.getElementById("tax"+j+"Percentage_"+i) != null){
						 var total =0.0;
						 if(document.getElementById("tax"+j+"Percentage_"+i).value == ""){
							 document.getElementById("tax"+j+"Percentage_"+i).value = getRoundedQty(0.0);
						 }else if(document.getElementById("tax"+j+"Percentage_"+i).value == null){
							 document.getElementById("tax"+j+"Percentage_"+i).value = getRoundedQty(0.0);
						 }
						 if((id == i) && (taxId == j)){				 
							 var taxPerc = document.getElementById("tax"+j+"Percentage_"+i).value;
							 var amt= document.getElementById(itemAmt+i).value;
							 total =parseFloat(amt)*parseFloat(taxPerc)/100;
							 document.getElementById("tax"+j+"Amount_"+i).value=getRoundedValue(total);	 
						 }else{
							 
							  if(document.getElementById("tax"+j+"Amount_"+i).value == null){
								 document.getElementById("tax"+j+"Amount_"+i).value = getRoundedValue(0.0);
							  }
							 
							 total=getRoundedValue(document.getElementById("tax"+j+"Amount_"+i).value);	 
						 } 	
						 
						 gridAmt = parseFloat(netAmt) + parseFloat(total);
						 document.getElementById(netAmount+i).value =getRoundedValue(gridAmt);
						 
					 }
					 
					} else{
						if(document.getElementById("tax"+j+"Amount_"+i) != null){
						   if((id == i) && (taxId == j)){
								 document.getElementById("tax"+j+"Percentage_"+i).value =getRoundedValue(0.0);
							 }else{
								 
								 if(document.getElementById("tax"+j+"Percentage_"+i).value == null){
									 
									 document.getElementById("tax"+j+"Percentage_"+i).value = getRoundedQty(0.0);
								 }
								 
								 document.getElementById("tax"+j+"Percentage_"+i).value =getRoundedValue(document.getElementById("tax"+j+"Percentage_"+i).value);
							 }
							if(document.getElementById("tax"+j+"Amount_"+i).value == ""){
								 document.getElementById("tax"+j+"Amount_"+i).value = getRoundedValue(0.0);
							 }else if(document.getElementById("tax"+j+"Amount_"+i).value == null){
								 
								 document.getElementById("tax"+j+"Amount_"+i).value = getRoundedValue(0.0);
							 }
							gridAmt = parseFloat(netAmt) + parseFloat(document.getElementById("tax"+j+"Amount_"+i).value);
							document.getElementById(netAmount+i).value =getRoundedValue(gridAmt);
						}
				      }				   
				     }	
			       }
		 
		 amtTotal = parseFloat(amtTotal) + parseFloat(document.getElementById(netAmount+i).value);
		 }
		 var SalAmt = document.getElementById(saleAmt).value;
		 var finAmt=parseFloat(amtTotal);
		 document.getElementById(saleAmt).value=getRoundedValue(finAmt);

		 getTotalNetAmtNew(totAmt,saleAmt,finalAmt);
		 getDiscountedAmountIn(saleAmt,discPer,discAmt,totAmt,expTotAmt,finalAmt);
	 }

function taxAmountCalcInvoice(thisObj,taxId,itemAmt,k,saleAmt,discPer,discAmt,totAmt,finalAmt,expTotAmt,type,netAmount){
	

	 var id = commonElementValueMethods(thisObj);
	 var amtTotal=0.0;
	 var gridSize=k;
	 getTotalSalesAmountIn(netAmount,gridSize,saleAmt,discPer,discAmt,totAmt,finalAmt);
	 for(var i=0;i<gridSize;i++){
		 
		 getGridDiscAmt('itemDiscountPerTwo_','netAmountTwo_',i,'itemQtyTwo_','itemRateTwo_');
		 
		 for(var j=1;j<=5;j++){		 
			 var gridAmt=0.0;
			 if(document.getElementById("tax"+j+"PercentageTwo_"+i) != null || document.getElementById("tax"+j+"AmountTwo_"+i) != null){			 
				 var netAmt =document.getElementById(netAmount+i).value;
				 if(type == 'P'){
					 if(document.getElementById("tax"+j+"PercentageTwo_"+i) != null){
						 var total =0.0;
						 if(document.getElementById("tax"+j+"PercentageTwo_"+i).value == ""){
							 document.getElementById("tax"+j+"PercentageTwo_"+i).value = getRoundedQty(0.0);
						 }else if(document.getElementById("tax"+j+"PercentageTwo_"+i).value == null){
							 
							 document.getElementById("tax"+j+"PercentageTwo_"+i).value = getRoundedQty(0.0);
						 }
						 if((id == i) && (taxId == j)){				 
							 var taxPerc = document.getElementById("tax"+j+"PercentageTwo_"+i).value;
							 var amt= document.getElementById(itemAmt+i).value;
							 total =parseFloat(amt)*parseFloat(taxPerc)/100;
							 document.getElementById("tax"+j+"AmountTwo_"+i).value=getRoundedValue(total);	 
						 }else{	 
							 total=getRoundedValue(document.getElementById("tax"+j+"AmountTwo_"+i).value);	 
						 } 	 
						 
						 gridAmt = parseFloat(netAmt) + parseFloat(total);		 
						 document.getElementById(netAmount+i).value =getRoundedValue(gridAmt);
					 
				    }
				   } else{
					   if(document.getElementById("tax"+j+"AmountTwo_"+i) != null){
					   
						   if((id == i) && (taxId == j)){
								 document.getElementById("tax"+j+"PercentageTwo_"+i).value =getRoundedValue(0.0);
							 }else{
								 if(document.getElementById("tax"+j+"PercentageTwo_"+i).value == null){
									 
									 document.getElementById("tax"+j+"PercentageTwo_"+i).value = getRoundedQty(0.0);
								 }
								 
								 document.getElementById("tax"+j+"PercentageTwo_"+i).value =getRoundedValue(document.getElementById("tax"+j+"PercentageTwo_"+i).value);
							 }
							if(document.getElementById("tax"+j+"AmountTwo_"+i).value == ""){
								 document.getElementById("tax"+j+"AmountTwo_"+i).value = getRoundedValue(0.0);
								 
							 }else if(document.getElementById("tax"+j+"AmountTwo_"+i).value == null){
								 
								 document.getElementById("tax"+j+"AmountTwo_"+i).value = getRoundedValue(0.0);
							 }
							
							gridAmt = parseFloat(netAmt) + parseFloat(document.getElementById("tax"+j+"AmountTwo_"+i).value);
							document.getElementById(netAmount+i).value =getRoundedValue(gridAmt);
							
					     }
				   }
				 }	
			}
		 
		 amtTotal = parseFloat(amtTotal) + parseFloat(document.getElementById(netAmount+i).value);
	     }
		 var SalAmt = document.getElementById(saleAmt).value;
		 var finAmt=parseFloat(amtTotal);
		 document.getElementById(saleAmt).value=getRoundedValue(finAmt);

		 getTotalNetAmtNew(totAmt,saleAmt,finalAmt);
		 getDiscountedAmountIn(saleAmt,discPer,discAmt,totAmt,expTotAmt,finalAmt);
	 }



function calHdrTaxAmtCalcul(id,type,expTotAmt,taxTotAmt,totAmt,finalAmt){

	 var amtTotal=0.0;
	 getFinalAmountFrmExpAmt(expTotAmt,totAmt,finalAmt);
	 for(var j=1;j<=5;j++){
	
			 if(document.getElementById("tax"+j+"Percentage") != null || document.getElementById("tax"+j+"Amount") != null){
					if(type == 'P'){	
						if(document.getElementById("tax"+j+"Percentage") != null){
							if(document.getElementById("tax"+j+"Percentage").value == ""){
								 document.getElementById("tax"+j+"Percentage").value = getRoundedQty(0.0);
							 }else if(document.getElementById("tax"+j+"Percentage").value == null){
								 document.getElementById("tax"+j+"Percentage").value = getRoundedQty(0.0);
							 }
							 var total =0.0;
							 if(id == j){
								 var taxPerc = document.getElementById("tax"+j+"Percentage").value;
								 var amt= document.getElementById("totalAmount").value;
								 total=parseFloat(amt)*parseFloat(taxPerc)/100;
							 }else{
								 if(document.getElementById("tax"+j+"Amount").value == null){
									 document.getElementById("tax"+j+"Amount").value = getRoundedValue(0.0);
								 }
								 total = document.getElementById("tax"+j+"Amount").value;
							 }
							 document.getElementById("tax"+j+"Amount").value=getRoundedValue(total);
							 amtTotal = parseFloat(amtTotal) + parseFloat(total);
						}
					  }else{
						  
						  if(document.getElementById("tax"+j+"Amount").value != null){

							  if(document.getElementById("tax"+j+"Amount").value == ""){
									 document.getElementById("tax"+j+"Amount").value =getRoundedValue(0.0);
								 }else if(document.getElementById("tax"+j+"Amount").value == null){
									 document.getElementById("tax"+j+"Amount").value = getRoundedValue(0.0);
								 }
								 if(id == j){
									 document.getElementById("tax"+j+"Percentage").value = getRoundedValue(0);
								 }else{
									 if(document.getElementById("tax"+j+"Percentage").value == null){
										 document.getElementById("tax"+j+"Percentage").value = getRoundedQty(0.0);
									 }
									 document.getElementById("tax"+j+"Percentage").value =getRoundedValue(document.getElementById("tax"+j+"Percentage").value);
								 }
								 if(document.getElementById("tax"+j+"Amount").value == null){
									 document.getElementById("tax"+j+"Amount").value = getRoundedValue(0.0);
								 }
								 amtTotal = parseFloat(amtTotal) + parseFloat(document.getElementById("tax"+j+"Amount").value);
							  }
					     }
			       }
			}
	 document.getElementById(taxTotAmt).value = getRoundedValue(amtTotal);
	 getFinalAmtWithTaxExp(expTotAmt,taxTotAmt,totAmt,finalAmt);
	
   }
	
function getFinalAmtWithTaxExp(expTotalAmt,taxTotAmt,totalAmt,finalAmt){

   var totalAmtValue = document.getElementById(totalAmt).value;
   var finalTotalAmt =0;
   
   if(document.getElementById(expTotalAmt) !=null && document.getElementById(taxTotAmt) != null){
   	 var expTotalAmtValue = document.getElementById(expTotalAmt).value;
   	 var taxTotAmtValue = document.getElementById(taxTotAmt).value;
       
		if(expTotalAmtValue == '' && taxTotAmtValue == ''){
			
			expTotalAmtValue=getRoundedValue(0);
			taxTotAmtValue =getRoundedValue(0);
			
		} else if((expTotalAmtValue == null) && (taxTotAmtValue == null)) {
			
			expTotalAmtValue=getRoundedValue(0);
			taxTotAmtValue =getRoundedValue(0);
		}
		finalTotalAmt = parseFloat(totalAmtValue) + parseFloat(expTotalAmtValue) + parseFloat(taxTotAmtValue);
	}
	document.getElementById(finalAmt).value = getRoundedValue(finalTotalAmt);

}
function getRounOffAmount(finalAmount,roundOff,netAmount){
	   var invAmt =document.getElementById(finalAmount).value;
	   var roundOffAmt = 0.0;
	   var netAmt = 0.0;
	   if(document.getElementById(roundOff).value == ''){	   
		   document.getElementById(roundOff).value =getRoundedValue(0.0);
	   }else if(document.getElementById(roundOff).value == null){
		   document.getElementById(roundOff).value =getRoundedValue(0.0);
	   }
	   roundOffAmt =document.getElementById(roundOff).value;
	   netAmt = parseFloat(invAmt) - parseFloat(roundOffAmt);
       document.getElementById(netAmount).value =getRoundedValue(netAmt);
}

function getGridDiscAmt(discountColumn,amountColumn,id,qty,rate){	

    var totalDiscAmt=0;
    var totalRate=0;
    var discountAmt=0;  
    totalRate=parseFloat((document.getElementById(qty+id).value)*(document.getElementById(rate+id).value));  
    if(document.getElementById(discountColumn+id) !=null){
			if(document.getElementById(discountColumn+id).value == ''){
				document.getElementById(discountColumn+id).value=getRoundedQty(0.0);
			} 			
			discountAmt = totalRate*document.getElementById(discountColumn+id).value/100;
		}
   if(document.getElementById("discountAmount_"+id) != null){ 	
    	document.getElementById("discountAmount_"+id).value=getRoundedValue(discountAmt);
    }
    if(document.getElementById("discountAmountTwo_"+id) != null){
    	document.getElementById("discountAmountTwo_"+id).value=getRoundedValue(discountAmt);
    }  
    totalDiscAmt=parseFloat(totalRate)-discountAmt;
    document.getElementById(amountColumn+id).value =getRoundedValue(totalDiscAmt);
   
}

function getTaxDefaultValues(rowIndex){
	if(document.getElementById('tax1Percentage_'+rowIndex) != null ){
		 document.getElementById('tax1Percentage_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax1Amount_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);
	}
	if(document.getElementById('tax2Percentage_'+rowIndex) != null ){
		 document.getElementById('tax2Percentage_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax2Amount_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);				
	}
	if(document.getElementById('tax3Percentage_'+rowIndex) != null ){
		 document.getElementById('tax3Percentage_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax3Amount_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);	
	}
	if(document.getElementById('tax4Percentage_'+rowIndex) != null ){
		 document.getElementById('tax4Percentage_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax4Amount_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);
	}
	if(document.getElementById('tax5Percentage_'+rowIndex) != null ){
		 document.getElementById('tax5Percentage_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax5Amount_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);
	}
}
function getNewRowTaxValues(rowIndex){

	if(document.getElementById('tax1Name_'+rowIndex) != null ){
		document.getElementById('tax1Name_'+rowIndex).value = document.getElementById('tax1Name_0').value;
	}
	if(document.getElementById('tax2Name_'+rowIndex) != null ){
		document.getElementById('tax2Name_'+rowIndex).value = document.getElementById('tax2Name_0').value;	
	}
	if(document.getElementById('tax3Name_'+rowIndex) != null ){
		document.getElementById('tax3Name_'+rowIndex).value = document.getElementById('tax3Name_0').value;
	}
	if(document.getElementById('tax4Name_'+rowIndex) != null ){
		document.getElementById('tax4Name_'+rowIndex).value = document.getElementById('tax4Name_0').value;
	}
	if(document.getElementById('tax5Name_'+rowIndex) != null ){
		document.getElementById('tax5Name_'+rowIndex).value = document.getElementById('tax5Name_0').value;
	}
}

function getTaxDefaultValuesTwo(rowIndex){
	if(document.getElementById('tax1PercentageTwo_'+rowIndex) != null ){
		 document.getElementById('tax1PercentageTwo_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax1AmountTwo_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);
	}
	if(document.getElementById('tax2PercentageTwo_'+rowIndex) != null ){
		 document.getElementById('tax2PercentageTwo_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax2AmountTwo_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);				
	}
	if(document.getElementById('tax3PercentageTwo_'+rowIndex) != null ){
		 document.getElementById('tax3PercentageTwo_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax3AmountTwo_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);	
	}
	if(document.getElementById('tax4PercentageTwo_'+rowIndex) != null ){
		 document.getElementById('tax4PercentageTwo_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax4AmountTwo_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);
	}
	if(document.getElementById('tax5PercentageTwo_'+rowIndex) != null ){
		 document.getElementById('tax5PercentageTwo_'+rowIndex).value = parseFloat(0.0).toFixed(2);
		 document.getElementById('tax5AmountTwo_'+rowIndex).value = parseFloat(0.0).toFixed(defaultFraction);
	}
}
function getNewRowTaxValuesTwo(rowIndex){

	if(document.getElementById('tax1NameTwo_'+rowIndex) != null ){
		document.getElementById('tax1NameTwo_'+rowIndex).value = document.getElementById('tax1NameTwo_0').value;
	}
	if(document.getElementById('tax2NameTwo_'+rowIndex) != null ){
		document.getElementById('tax2NameTwo_'+rowIndex).value = document.getElementById('tax2NameTwo_0').value;	
	}
	if(document.getElementById('tax3Name_'+rowIndex) != null ){
		document.getElementById('tax3Name_'+rowIndex).value = document.getElementById('tax3NameTwo_0').value;
	}
	if(document.getElementById('tax4NameTwo_'+rowIndex) != null ){
		document.getElementById('tax4NameTwo_'+rowIndex).value = document.getElementById('tax4NameTwo_0').value;
	}
	if(document.getElementById('tax5NameTwo_'+rowIndex) != null ){
		document.getElementById('tax5NameTwo_'+rowIndex).value = document.getElementById('tax5NameTwo_0').value;
	}
}
