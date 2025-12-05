var mandatoryFields = new Array();
var numberFields = new Array();
var floatFields = new Array();
var decimalSize = new Array();
var characterFields = new Array();
var dateFields = new Array();
var dropDownFields = new Array();
var pwdField = new Array();
var cfmpwdField = new Array();
var errorFlag = false;
var errorIdString = '';
var emailFields = new Array();
var lookupIdField = new Array();
var lookupTxtField = new Array();
var txtAreaField = new Array();
var txtAreaMax = new Array();
var disableBtn = new Array();
var firstCharFields = new Array();
var maxFields = new Array();
var maxValues = new Array();
var amountField = new Array();
var amountMatchField = new Array();
var localFields = new Array();
var localFieldsValues = new Array();
var transNoFields = new Array();
var compareDateFields=new Array();
var timeFields = new Array();
var dateFormat='%d/%m/%Y';
var excelClick=false;
var globalFlag = true;
var oneRowReqFlag = false;
var twoRowReqFlag = false;
var moduleReqFlag = false;
var numberZeroFields = new Array();
var numberMultipleFields = new Array();
var enquireTxtFields = new Array();
var enquireIdFields = new Array();
var interestFields = new Array();
var checkBoxFields = new Array();
var checkBoxSize = new Array();
var fileObj='';

function getProperty(propertyName) {
    return my_dictionary[propertyName];
};

document.onkeydown = keyListener;


//key detection function
function keyListener(e) { 
	
  if (!e) {
      e = window.event;
  }
   
  if (e.keyCode == 116) { //F5 
  // alert("For security reasons. F5 is not allowed.")
  //	return false;
  } 
  
} 

//Lock Right click in all browser
document.oncontextmenu = function(){	
	// alert("For security reasons. Right click is not allowed.")
	//return false;
 };

//Lock text selection all text boxes, etc., in all browser
//document.onselectstart= function() {return false;}; 


 	
			
function changeBusinessType(urlType) {	
		submitFormURL('','',urlType);		
}


function showProgressImg() { 
	
	var elem=document.getElementById('progressStatus')
	if(elem!=undefined)
	{
		//alert(11)
		contextpath = trim(document.getElementById('contextURL').innerHTML);  
		
	document.getElementById('progressStatus').style.visibility="visible";
	setTimeout('document.images["progressStatus"].src = "'+contextpath+'/jsp/images/busyCursor.gif"',1000);
	}
}
function hideProgressImg()
{
	 
	var elem=document.getElementById('progressStatus')
	if(elem!=undefined)
	{
		document.getElementById('progressStatus').style.visibility="hidden"
	}
}
function getErrorMsg(errorCode){
	return error_dictonary[errorCode];
}

function getErrorMsgWithValue(errorCode,value){
	return error_dictonary[errorCode]+value;
}

function showCustomErrorMsgWithValue(errorCode,value) {
	
	errorImg = document.getElementById("errorImgID");
	document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+'&nbsp;'+getErrorMsgWithValue(errorCode,value);
}

function delconfirm() { 
	var conf=confirm("Do you want to delete?");
    if(conf) { 
	     return true;
	 } else {
       return false;
	 }
}

function getErrorImg() {
	errorImg = document.getElementById("errorImgID");
	if(errorImg != null) {
		return errorImg.innerHTML;
	} else {
		return "";
	}

}

function submitFormUpload(operation,booleanFlag) {
	//document.forms["PageForm"].enctype="multipart/form-data";
	 submitForm(operation,booleanFlag);
}

function showErrorMsg() {
	errorImg = document.getElementById("errorImgID");
	document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg('pageErrorMsg');
}

function showCustomErrorMsg(errorCode) {
	errorImg = document.getElementById("errorImgID");
	document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+'&nbsp;'+getErrorMsg(errorCode);
}

function notShowErrorMsg() {
	errorImg = '';
	document.getElementById("errorMsgDisplay").innerHTML='';
}


function submitFormLogin(operation) { 
	
	if(validationCheck()) {	 
		//showProgressImg();
		document.getElementById("methodName").value=operation;			
 		document.forms["PageForm"].submit();
	} 
} 

function submitForm(operation,booleanFlag) { 

	 if(booleanFlag) {
		if(globalFlag) {
			if(validationCheck()) {				
				//showProgressImg();
				var length = disableBtn.length; 
				for(i=0; i < length;i++ ) {
					if((obj = document.getElementById(disableBtn[i])) != null) {
						obj.disabled='disabled'; 
						
					}
				} 
				document.getElementById("methodName").value=operation;			
		 		document.forms["PageForm"].submit();
			} else {
				if(oneRowReqFlag) {
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_row_required_errmsg");
				} else if(twoRowReqFlag) {
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("two_row_required_errmsg");
				} else if(moduleReqFlag){
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_module_required_errmsg");
				}else {
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg('pageErrorMsg');
				}
				
			}
		} else {
			if(oneRowReqFlag){
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_row_required_errmsg");
			} else if(twoRowReqFlag){
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("two_row_required_errmsg");
			} else if(moduleReqFlag){
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_module_required_errmsg");
			} else {
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg('pageErrorMsg');
			}
		}

	 } else {
		 //showProgressImg();
	 	document.getElementById("methodName").value=operation;
	 	document.forms["PageForm"].submit();
	 }
}


function submitUploadForm(operation,booleanFlag) { 

	 if(booleanFlag) {
		if(globalFlag) {
			if(validationCheck()) {
				
				//showProgressImg();
				
				var length = disableBtn.length; 
				for(i=0; i < length;i++ ) {
					if((obj = document.getElementById(disableBtn[i])) != null) {
						obj.disabled='disabled'; 
						
					}
				} 
				document.getElementById("methodName").value=operation;	
				document.PageForm.enctype= "multipart/form-data";
				document.PageForm.encoding= "multipart/form-data";
		 		document.forms["PageForm"].submit();
			} else {
				if(oneRowReqFlag){
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_row_required_errmsg");
				} else if(twoRowReqFlag){
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("two_row_required_errmsg");
				} else if(moduleReqFlag){
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_module_required_errmsg");
				}else {
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg('pageErrorMsg');
				}
				
			}
		} else {
			if(oneRowReqFlag){
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_row_required_errmsg");
			} else if(twoRowReqFlag){
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("two_row_required_errmsg");
			} else if(moduleReqFlag){
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_module_required_errmsg");
			}else {
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg('pageErrorMsg');
			}
		}

	 } else {
		// showProgressImg();
	 	document.getElementById("methodName").value=operation;
	 	document.PageForm.enctype= "multipart/form-data";
		document.PageForm.encoding= "multipart/form-data";
	 	document.forms["PageForm"].submit();
	 }
}


 

function submitFormURL(formName,operation,url) {

	//showProgressImg();
	
	///alert(formName +"...."+operation+"...."+url)
//var projectPath = document.getElementById("contextURL").value;
  document.getElementById("methodName").value=operation;
  document.getElementById("formName").value=formName;

 document.forms["PageForm"].action=url;
 document.forms["PageForm"].submit();
}

 

function submitDynamicForm(operation,booleanFlag,url) { 

	 if(booleanFlag) {
		if(globalFlag) {
			if(validationCheck()) {				
				//showProgressImg();
				var length = disableBtn.length; 
				for(i=0; i < length;i++ ) {
					if((obj = document.getElementById(disableBtn[i])) != null) {
						obj.disabled='disabled'; 
						
					}
				} 
				document.getElementById("methodName").value=operation;			
		 		document.forms["PageForm"].submit();
			} else {
				if(oneRowReqFlag) {
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_row_required_errmsg");
				} else if(twoRowReqFlag) {
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("two_row_required_errmsg");
				} else if(moduleReqFlag){
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_module_required_errmsg");
				}else {
					errorImg = document.getElementById("errorImgID"); 
					document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg('pageErrorMsg');
				}
				
			}
		} else {
			if(oneRowReqFlag){
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_row_required_errmsg");
			} else if(twoRowReqFlag){
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("two_row_required_errmsg");
			} else if(moduleReqFlag){
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg("one_module_required_errmsg");
			} else {
				errorImg = document.getElementById("errorImgID"); 
				document.getElementById("errorMsgDisplay").innerHTML=errorImg.innerHTML+getErrorMsg('pageErrorMsg');
			}
		}

	 } else {
		 //showProgressImg();
	 	document.getElementById("methodName").value=operation;
	 	document.forms["PageForm"].action=url;
	 	document.forms["PageForm"].submit();
	 }
}


function submitFormURLSecond(operation) {

	
  document.getElementById("methodName").value=operation;
  document.forms["PageForm"].submit();
  
}

function submitFormURLNew(formName,operation,url,formId) {

	//showProgressImg();
	
	///alert(formName +"...."+operation+"...."+url)
//var projectPath = document.getElementById("contextURL").value;
  document.getElementById("methodName").value=operation;
  document.getElementById("formName").value=formName;
  document.getElementById("formId").value=formId;

 document.forms["PageForm"].action=url;
 document.forms["PageForm"].submit();
}

function callRedirectURL(url,operation,parameters) {
	//showProgressImg();
	var successNo=document.getElementById("successNo").value;
	window.location=url+'?methodName='+operation+'&successNo='+successNo+'&'+parameters;
}

function showTransPrint(url,operation,paramVal) { 
	url=url+'?methodName='+operation+'&successNum=0'+paramVal; 
	
 
	var strFeatures = "dialogWidth:" + 715 + "px;" + "dialogHeight:" + 444 + "px;" +
	                         "status:no;resizable:no;scroll:yes;";
	window.showModalDialog(url,window,strFeatures);  
	
}

function showTransPrintNew(url,operation,paramVal) { 
	url=url+'?methodName='+operation+'&successNum=0'+paramVal; 
	
 
	var strFeatures = "dialogWidth:" + 800 + "px;" + "dialogHeight:" + 444 + "px;" +
	                         "status:no;resizable:no;scroll:yes;";
	window.showModalDialog(url,window,strFeatures);  
	
	
	
}

function callRedirectURL3(url,operation,parameters,parameters1,parameters2) {
	//showProgressImg();
	var successNo=document.getElementById("successNo").value;
	window.location=url+'?methodName='+operation+'&successNo='+successNo+'&'+parameters+'&'+parameters1+'&'+parameters2;
}

function setValue(elementName,value) {
 document.getElementById(elementName).value=value;
}

function clearLookup(elementName) {
 document.getElementById(elementName).value="";
}

function addOneRowReqFields(value){
	oneRowReqFlag = false;
	globalFlag = true;
	
	if(value == 0){
		oneRowReqFlag = true;
		globalFlag = false;
	} 
	return oneRowReqFlag;
}

function addOneModuleReqFields(value){
	moduleReqFlag = false;
	globalFlag = true;
	if(value == 0){
		moduleReqFlag = true;
		globalFlag = false;
	} 
	return moduleReqFlag;
}

function addTwoRowReqFields(value){
	twoRowReqFlag = false;
	globalFlag = true;
	
	if(value < 2){
		twoRowReqFlag = true;
		globalFlag = false;
	} 
	return twoRowReqFlag;
}



function addFile(file) {
	fileObj=file;
}


function addEvent(el, eType, fn, uC) {
	if (el.addEventListener) {
	el.addEventListener(eType, fn, uC);
	return true;
	} else if (el.attachEvent) {
	return el.attachEvent('on' + eType, fn);
	} else {
	el['on' + eType] = fn;
	}
} 

function excelClicked()
	{
		excelClick=true;
	}
function onBlurCall()
{
	if(excelClick)
	{
		hideProgressImg();
		 
	}
	
	
}

function openLookup(url,elementId,elementCode) {
	var returnValue;
	var strFeatures = "dialogWidth:" + 615 + "px;" + "dialogHeight:" + 444 + "px;" +
	                         "status:no;resizable:no;scroll:yes;";
	returnValue = window.showModalDialog(url+"&methodName=populateParsedVelocityGrid",window,strFeatures); 
	if(returnValue != undefined) {
		document.getElementById(elementId).value=returnValue.idValue;
		if(elementCode != '') {
			document.getElementById(elementCode).value=returnValue.idTextValue;
		}
		//elementObj = document.getElementById(elementCode); 
		
		//elementObj.focus();
	}
}

function openMemberLookup(url,elementId,elementCode) {
	var returnValue;
	var strFeatures = "dialogWidth:" + 615 + "px;" + "dialogHeight:" + 444 + "px;" +
	                         "status:no;resizable:no;scroll:yes;";
	returnValue = window.showModalDialog(url+"&methodName=populateParsedVelocityGrid",window,strFeatures); 
	if(returnValue != undefined) {
		document.getElementById(elementId).value=returnValue.idValue;
		if(elementCode != '') {
			document.getElementById(elementCode).value=returnValue.idTextValue;
		}
		//elementObj = document.getElementById(elementCode); 
		
		//elementObj.focus();
	}
}

/*function openNavigationLookupForFourValues(url,elementId,elementCode,elementName) {

	var returnValue;
	var strFeatures = "dialogWidth:" + 600 + "px;" + "dialogHeight:" + 478 + "px;" +
	                         "status:no;resizable:no;scroll:yes;";
	returnValue = window.showModalDialog(url+"&methodName=populateParsedVelocityGrid",window,strFeatures); 
	//returnValue = window.showModalDialog(url,window,strFeatures); 
	if(returnValue != undefined) {
		document.getElementById(elementId).value=returnValue.idValue;
		
		if(elementCode != '') {
			document.getElementById(elementCode).value=returnValue.idTextValue;
		} if(elementName != '') {
			document.getElementById(elementName).value=returnValue.idTextCode;
		} 	
			
	}
}*/


function openNavigationLookupForFourValues(url,elementId,elementCode,elementName,elementLevel) {

	var returnValue;
	var strFeatures = "dialogWidth:" + 600 + "px;" + "dialogHeight:" + 478 + "px;" +
	                         "status:no;resizable:no;scroll:yes;";
	returnValue = window.showModalDialog(url,window,strFeatures); 
	if(returnValue != undefined) {
		document.getElementById(elementId).value=returnValue.idValue;
		
		if(elementCode != '') {
			document.getElementById(elementCode).value=returnValue.idCodeValue;
		} if(elementName != '') {
			document.getElementById(elementName).value=returnValue.idNameValue;
		} if(elementLevel != '') {
			document.getElementById(elementLevel).value=returnValue.idLevelValue;
		}	
			
	}
}

function acOpenNavigationLookupForFourValues(url,elementId,elementCode,elementName,elementLevel) {

	var returnValue;
	var strFeatures = "dialogWidth:" + 600 + "px;" + "dialogHeight:" + 478 + "px;" +
	                         "status:no;resizable:no;scroll:yes;";
	returnValue = window.showModalDialog(url,window,strFeatures); 
	if(returnValue != undefined) {
		document.getElementById(elementId).value=returnValue.idValue;
		
		if(elementCode != '') {
			document.getElementById(elementCode).value=returnValue.idCodeValue;
		} if(elementName != '') {
			document.getElementById(elementName).value=returnValue.idNameValue;
		} if(elementLevel != '') {
			document.getElementById(elementLevel).value=returnValue.idLevelValue;
		}	
			
	}
}
function openNavigationLookupForTwoValues(url,elementId,elementCode) {
	var returnValue;
	var strFeatures = "dialogWidth:" + 600 + "px;" + "dialogHeight:" + 478 + "px;" +
	                         "status:no;resizable:no;scroll:yes;";
	returnValue = window.showModalDialog(url,window,strFeatures); 
	if(returnValue != undefined) {
		document.getElementById(elementId).value=returnValue.idValue;
		if(elementCode != '') {
			document.getElementById(elementCode).value=returnValue.idCodeValue;
		}
}
}
function openLookupReport(url) {
	var strFeatures = "dialogWidth:" + 800 + "px;" + "dialogHeight:" + 380 + "px;" +
	                         "status:yes;resizable:yes;scroll:yes;";
	window.showModalDialog(url,window,strFeatures);


}
 
function clearLookup(elementId,elementCode) {
	var objId = document.getElementById(elementId); 
	if(objId != null) {
		objId.value='';
	}
	
	var objCode = document.getElementById(elementCode); 
	if(objCode != null) {
		objCode.value='';
	}
	
}

function clearInputValue(elementId) {
	var objId = document.getElementById(elementId); 
	if(objId != null) {
		objId.value='';
	} 
	
}



function clearTableData() {
	 var objTab = document.getElementById('tableDataRowId');

	 if(objTab != null) {
		 objTab.style.display = 'none';
	 }
 }

function trim(str) {
	 return str.replace(/^\s+|\s+$/g, '');
}

function isEmpty(elementId) {
	var objTab = document.getElementById(elementId);
	 if(objTab != null) {
		 if(trim(objTab.value) == ''){
			return true;
		 } else {
		 	return false;
		 }
	 }
	return false;
}

function isNotEmpty(elementId) {
	var objTab = document.getElementById(elementId);
	 if(objTab != null) {
		 if(trim(objTab.value) != ''){
			return true;
		 } else {
		 	return false;
		 }
	 }
	return false;
}

function isNotNullObj(elementId) {
	var objTab = document.getElementById(elementId);
	 if(objTab != null) {
		return true;
	  } else {
		 return false;
	  }

	return false;
}

 function validationCheck() {
   errorIdString = '';
   var mandatoryFieldsCheckFlag = mandatoryFieldsCheck();
   var characterFieldsCheckFlag = characterFieldsCheck();
   var numberFieldsCheckFlag = numberFieldsCheck();
   var floatFieldsCheckFlag = floatFieldsCheck();
   var dateFieldsCheckFlag = dateFieldsCheck();
   var passwordFieldCheckFlag = pwdFieldsCheck();
   var dropDownFieldsFlag = dropCheck();
   var emailFieldsCheckFlag = emailCheck();
   var lookupFieldsCheckFlag = lookupCheck();
   var txtAreaFieldsCheckFlag = txtAreaFieldsCheck(); 
   var firstCharFieldsCheckFlag =firstCharFieldsCheck();
   var maxFieldsCheckFlag = maxFieldsCheck(); 
   var amountFieldsMatchCheckFlag = amountFieldsMatchCheck(); 
   var transNoFieldsCheckFlag = transNoFieldsCheck();
   var compareDateFlag = compareDate();
   var fileCheckFlag = validateFile();
   var timeFieldsCheckFlag = timeFieldsCheck();
   var numberZeroFieldsCheckFlag = numberZeroFieldsCheck();
   var numberMultipleFieldsCheckFlag = numberMultipleFieldsCheck();
   var interestFieldsCheckFlag = interestFieldsCheck();
    var checkBoxFieldsCheckFlag = checkBoxFieldsCheck();
    var enquireFieldCheckFlag = enquireCheck();
   
   if (mandatoryFieldsCheckFlag || characterFieldsCheckFlag || numberFieldsCheckFlag || floatFieldsCheckFlag
		 || dateFieldsCheckFlag || dropDownFieldsFlag || passwordFieldCheckFlag || emailFieldsCheckFlag
		 || lookupFieldsCheckFlag || txtAreaFieldsCheckFlag || firstCharFieldsCheckFlag || maxFieldsCheckFlag
		 || amountFieldsMatchCheckFlag || transNoFieldsCheckFlag || compareDateFlag || fileCheckFlag || timeFieldsCheckFlag
		 || numberZeroFieldsCheckFlag || interestFieldsCheckFlag || checkBoxFieldsCheckFlag || numberMultipleFieldsCheckFlag
		 || enquireFieldCheckFlag) {
	   return false;
   } else {
	   	return true;
   }
 }


 function validateFile() {
 	
 	var errorChk=false;
 	if(fileObj!='')	{
 		var file=document.getElementById(fileObj);
 		
 		if(file!=null && trim(file.value)!='') {
 			if(!((file.value.indexOf("\\")==2 && file.value.indexOf(":")==1) || file.value.indexOf("\\")==0)) 
 			{ 
 					  errorChk = true;
 					 errorIdString += fileObj;
 					 document.getElementById(fileObj+'errId').innerHTML = getErrorMsg("Invalid_format"); 
 			} else {
 				document.getElementById(fileObj+'errId').innerHTML = "";
 				clearFieldsMsg(fileObj);
 			}
 		
 				
 		}
 	}
 	return errorChk;	
 }

 function addCompareDateFields(fromDate,toDate,exactDate) {
 	compareDateFields[compareDateFields.length] = fromDate;
 	compareDateFields[compareDateFields.length] = toDate; 
 	compareDateFields[compareDateFields.length] = exactDate; 
 }

 function compareDate(){
	 
		var errorChk = false;
	 	for(var dateInx=0;dateInx<compareDateFields.length;dateInx++){
	 		
	 		var fromdate=document.getElementById(compareDateFields[dateInx]);
	 		var todate=document.getElementById(compareDateFields[(dateInx+1)]);
	 		var exactdate=document.getElementById(compareDateFields[(dateInx+2)]);
	 		var fromdateFormat=false;
	 		var todateFormat=false;
	 		var exactdateFormat=false;
	 		if(fromdate != null) {
	 		   fromdateFormat=assign_format(fromdate.value,dateFormat,'',fromdate);
	 		}
	 		if(todate != null) {
	 		   todateFormat=assign_format(todate.value,dateFormat,'',todate);
	 		}
	 		
	 		if(exactdate != null) {
	 			exactdateFormat=assign_format(exactdate.value,dateFormat,'',exactdate);
	  		}
	 		if(fromdate!=null && todate!=null && exactdate != null && fromdateFormat && todateFormat && exactdateFormat){
	 			
	 		   if(!compareDates(fromdate.value,dateFormat,fromdate,exactdate.value,dateFormat,exactdate)) { 
	 			   
	 				 errorIdString += compareDateFields[dateInx];
					 errorChk = true;
					 document.getElementById(compareDateFields[(dateInx+2)]+'errId').innerHTML = "Date should not before - "+fromdate.value;
					 
				}else if(!compareDates(exactdate.value,dateFormat,exactdate,todate.value,dateFormat,todate)) { 
	 				 errorIdString += compareDateFields[dateInx];
					 errorChk = true;
					 document.getElementById(compareDateFields[(dateInx+2)]+'errId').innerHTML = "Date should not after - "+todate.value;
					 
				}else {
					 document.getElementById(compareDateFields[(dateInx+2)]+'errId').innerHTML = "";
					 clearFieldsMsg(compareDateFields[dateInx]);
					 errorChk = false;
				} 
	 		}
	 		
	 		dateInx=dateInx+2;
	     }
	     return errorChk;
	 }

function dateFieldsCheck() {
	var length = dateFields.length;
	var dateRegExp = /^\d{1,2}(\/)\d{1,2}(\/)\d{4}$/;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		if((obj = document.getElementById(dateFields[i])) != null) {
			 value = trim(obj.value);
 			if(value != null && value != '' && (errorIdString.indexOf(dateFields[i]) == -1)) {
				if( ! dateRegExp.exec(value)) {
					  errorChk = true;
					 errorIdString += dateFields[i];
					 document.getElementById(dateFields[i]+'errId').innerHTML = getErrorMsg("Invalid_format");
				} else {
					document.getElementById(dateFields[i]+'errId').innerHTML = "";
					clearFieldsMsg(dateFields[i]);
				}
			}
		}
	}
	return errorChk;
}

function timeFieldsCheck() {
	var length = timeFields.length;
	var timeRegExp=/^([01]\d|2[0-3]):([0-5]\d)$/;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		if((obj = document.getElementById(timeFields[i])) != null) {
			 value = trim(obj.value);
 			if(value != null && value != '' && (errorIdString.indexOf(timeFields[i]) == -1)) {
				if( ! timeRegExp.exec(value)) {
					 errorChk = true;
					 errorIdString += timeFields[i];
					 document.getElementById(timeFields[i]+'errId').innerHTML = getErrorMsg("Invalid_format");
				} else {
					document.getElementById(timeFields[i]+'errId').innerHTML = "";
					clearFieldsMsg(timeFields[i]);
				}
			}
		}
	}
	return errorChk;
}

function characterFieldsCheck() {
	var length = characterFields.length; 
	var nameRegExp = /^[a-zA-Z0-9_\/. ]+$/ ;

	var errorChk = false;

	for(i=0; i < length;i++ ) {

		if((obj = document.getElementById(characterFields[i])) != null) {

			 if((trim(obj.value) != '') && (errorIdString.indexOf(characterFields[i]) == -1)) {
				if( ! nameRegExp.exec(trim(obj.value))) {
				 errorIdString += characterFields[i];
				 errorChk = true;
				 document.getElementById(characterFields[i]+'errId').innerHTML = getErrorMsg("Characters_numbers_only");
				} else {
					document.getElementById(characterFields[i]+'errId').innerHTML = "";
					clearFieldsMsg(characterFields[i]);
				}
			}
		}
	}

	return errorChk;
 }


function firstCharFieldsCheck() {
	var length = firstCharFields.length; 
	var nameRegExp = /^[a-zA-Z]+$/ ;

	var errorChk = false;

	for(i=0; i < length;i++ ) {

		if((obj = document.getElementById(firstCharFields[i])) != null) {
			 if((trim(obj.value) != '') && (errorIdString.indexOf(firstCharFields[i]) == -1)) {
				var firstChar = (trim(obj.value)).charAt(0); 
				
				if( ! nameRegExp.exec(firstChar)) {
				 errorIdString += firstCharFields[i];
				 errorChk = true;
				 document.getElementById(firstCharFields[i]+'errId').innerHTML = getErrorMsg("first_letter_should_be_alphabet");
				} else {
					document.getElementById(firstCharFields[i]+'errId').innerHTML = "";
					clearFieldsMsg(firstCharFields[i]);
				}
			}
		}
	}

	return errorChk;
 }


 function numberFieldsCheck() {
	var length = numberFields.length;
	var nameRegExp =  /^\d+$/;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		if((obj = document.getElementById(numberFields[i])) != null) {
			 if((trim(obj.value) != '') && (errorIdString.indexOf(numberFields[i]) == -1)) {
				if( ! nameRegExp.exec(trim(obj.value))) {
				 errorIdString += numberFields[i];
				 errorChk = true;
				 document.getElementById(numberFields[i]+'errId').innerHTML = getErrorMsg("Should_be_a_number");
				} else {
					document.getElementById(numberFields[i]+'errId').innerHTML = "";
					clearFieldsMsg(numberFields[i]);
				}
			}
		}
	}
	return errorChk;
 }

 
 function numberZeroFieldsCheck() {
		var length = numberZeroFields.length;
		var errorChk = false;
		for(i=0; i < length;i++ ) {
			if((obj = document.getElementById(numberZeroFields[i])) != null) {
				 if((trim(obj.value) != '') && (errorIdString.indexOf(numberZeroFields[i]) == -1)) {
					if( trim(obj.value) <= 0) {
					 errorIdString += numberZeroFields[i];
					 errorChk = true;
					 document.getElementById(numberZeroFields[i]+'errId').innerHTML = "Greater than zero";
					} else {
						document.getElementById(numberZeroFields[i]+'errId').innerHTML = "";
						clearFieldsMsg(numberZeroFields[i]);
					}
				}
			}
		}
		return errorChk;
	 }
 
 function numberMultipleFieldsCheck() {
		var length = numberMultipleFields.length;
		
		var errorChk = false;
		
		for(i=0; i < length;i++ ) {
			
			if((obj = document.getElementById(numberMultipleFields[i])) != null) {
				
				 if((trim(obj.value) != '') && (errorIdString.indexOf(numberMultipleFields[i]) == -1)) {
					if(parseFloat(trim(obj.value) % 1000) != 0) {
					 errorIdString += numberMultipleFields[i];
					 errorChk = true;
					 document.getElementById(numberMultipleFields[i]+'errId').innerHTML = "Should be multiples of 1000 ";
					} else {
						document.getElementById(numberMultipleFields[i]+'errId').innerHTML = "";
						clearFieldsMsg(numberMultipleFields[i]);
						
					}
				}
			}
		}
		return errorChk;
	 }
 
  function floatFieldsCheck() {
	var floatRegExp= /^\d*(\.\d{1,2})?$/;
	var length = floatFields.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		if((obj = document.getElementById(floatFields[i])) != null) {
			var decSize = decimalSize[i];
			
			if(decSize == 3) {
				floatRegExp= /^\d*(\.\d{1,3})?$/;
			} else if(decSize == 4) {
				floatRegExp= /^\d*(\.\d{1,4})?$/;
			}
			if((trim(obj.value) != '') && (errorIdString.indexOf(floatFields[i]) == -1)) {
				if( ! floatRegExp.exec(trim(obj.value))) {
				 errorIdString += floatFields[i];
				 errorChk = true;
				 document.getElementById(floatFields[i]+'errId').innerHTML = getErrorMsg("Invalid_format");
				} else {
					document.getElementById(floatFields[i]+'errId').innerHTML = "";
					clearFieldsMsg(floatFields[i]);
				}
			}
		}
	}
	return errorChk;
 }
  
  
  function floatFieldsCheckOld() {

	var length = floatFields.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		if((obj = document.getElementById(floatFields[i])) != null) {
			if((trim(obj.value) != '') && (errorIdString.indexOf(floatFields[i]) == -1)) {
				if( ! floatRegExp.exec(trim(obj.value))) {
				 errorIdString += floatFields[i];
				 errorChk = true;
				 document.getElementById(floatFields[i]+'errId').innerHTML = getErrorMsg("Invalid_format");
				} else {
					document.getElementById(floatFields[i]+'errId').innerHTML = "";
					clearFieldsMsg(floatFields[i]);
				}
			}
		}
	}
	return errorChk;
 }



function dropCheck() {
	var length = dropDownFields.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {

		if((obj = document.getElementById(dropDownFields[i])) != null) {
			if((trim(obj.value) == "") )//&& (errorIdString.indexOf(dropDownFields[i]) == -1) )
			{
				 errorChk = true;
				 errorIdString += dropDownFields[i];
				 errorAlertMsg += dropDownMsgFields[i] ;
			} else {
				clearFieldsMsg(dropDownFields[i]);
			}
		}
	}

	return errorChk;
 }


function mandatoryFieldsCheck() {
	var length = mandatoryFields.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {

		if((obj = document.getElementById(mandatoryFields[i])) != null) {
			if((trim(obj.value) == '') && (errorIdString.indexOf(mandatoryFields[i]) == -1) ) {
				 errorChk = true;
				 errorIdString += mandatoryFields[i];
				 document.getElementById(mandatoryFields[i]+'errId').innerHTML = getErrorMsg("Required");
			} else {
				document.getElementById(mandatoryFields[i]+'errId').innerHTML = "";
				clearFieldsMsg(mandatoryFields[i]);
			}
		}
	}

	return errorChk;
 }

function transNoFieldsCheck() {
	var length = transNoFields.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {

		if((obj = document.getElementById(transNoFields[i])) != null) {
			if((trim(obj.value) != '') && (errorIdString.indexOf(transNoFields[i]) == -1) ) {
				 errorChk = true;
				 errorIdString += transNoFields[i];
				 document.getElementById(transNoFields[i]+'errId').innerHTML = getErrorMsg("auto_number");
			} else {
				document.getElementById(transNoFields[i]+'errId').innerHTML = "";
				clearFieldsMsg(transNoFields[i]);
			}
		}
	}

	return errorChk;
 }

function txtAreaFieldsCheck() { 
	
	var length = txtAreaField.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		var maxLen = txtAreaMax[i];
		if((obj = document.getElementById(txtAreaField[i])) != null) { 
			
			if(((trim(obj.value)).length > maxLen) && (errorIdString.indexOf(txtAreaField[i]) == -1) ) {
				 errorChk = true;
				 errorIdString += txtAreaField[i];
				 document.getElementById(txtAreaField[i]+'errId').innerHTML = getErrorMsg("Exceeds")+maxLen+getErrorMsg("characters");
			} else if(errorIdString.indexOf(txtAreaField[i]) == -1){
				document.getElementById(txtAreaField[i]+'errId').innerHTML = "";
				clearFieldsMsg(txtAreaField[i]);
			}
		}
	}

	return errorChk;
 }

 function lookupCheck() {
	var length = lookupIdField.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {

		if((obj = document.getElementById(lookupIdField[i])) != null) {
			var objTxt = document.getElementById(lookupTxtField[i]);

           if(trim(obj.value) != '' || trim(objTxt.value) != '') {
				if((trim(obj.value) == '' && trim(objTxt.value) != '') &&
				       (errorIdString.indexOf(lookupTxtField[i]) == -1) ) {
					 errorChk = true;
					 errorIdString += lookupTxtField[i];
					 document.getElementById(lookupTxtField[i]+'errId').innerHTML = getErrorMsg("Fetch_from_lookup");
				} else {
					document.getElementById(lookupTxtField[i]+'errId').innerHTML = "";
					clearFieldsMsg(lookupTxtField[i]);
				}
			}
		}
	}

	return errorChk;
 }
 function enquireCheck() {
		var length = enquireIdFields.length;
		var errorChk = false;
		for(i=0; i < length;i++ ) {

			if((obj = document.getElementById(enquireIdFields[i])) != null) {
				var objTxt = document.getElementById(enquireTxtFields[i]);
	           if(trim(obj.value) != '' || trim(objTxt.value) != '') {
					if((trim(obj.value) == '' && trim(objTxt.value) != '') &&
					       (errorIdString.indexOf(enquireTxtFields[i]) == -1) ) {
						 errorChk = true;
						 errorIdString += enquireTxtFields[i];
						 document.getElementById(enquireTxtFields[i]+'errId').innerHTML = getErrorMsg("Fetch_from_enquire");
						 
					} else {
						document.getElementById(enquireTxtFields[i]+'errId').innerHTML = "";
						clearFieldsMsg(enquireTxtFields[i]);
					}
				}
			}
		}

		return errorChk;
	 }


function pwdFieldsCheck() {
	var length = pwdField.length;
	var length1 = cfmpwdField.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		var obj = document.getElementById(pwdField[i]);
		var obj1 = document.getElementById(cfmpwdField[i]);
		if(obj != null && obj1 != null && (errorIdString.indexOf(pwdField[i]) == -1)) {
			if(trim(obj.value) != trim(obj1.value)) {
				 errorChk = true;
				 errorIdString += pwdField[i];
				 document.getElementById(cfmpwdField[i]+'errId').innerHTML = getErrorMsg("Mismatch_password");
			} else {
				document.getElementById(cfmpwdField[i]+'errId').innerHTML = "";
				clearFieldsMsg(pwdField[i]);
			}
		}
    }
	return errorChk;
 }

function emailCheck() {
	var length=emailFields.length;
	var errorChk=false;
	var atcharpresent=false;
	var dotpresent=false;
	var emailPattern = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,4}$/;

	 for(i=0;i<length;i++) {
		  var obj =  trim(document.getElementById(emailFields[i]).value);
			if(obj != "")	{
				//alert(emailPattern.test(obj))
			     if(! emailPattern.test(obj)) {
					errorChk = true;
					errorIdString += emailFields[i];
					document.getElementById(emailFields[i]+'errId').innerHTML = getErrorMsg("Invalid_Email_id");
				 } else {
			    	 document.getElementById(emailFields[i]+'errId').innerHTML = "";
				 	clearFieldsMsg(emailFields[i]);
			     }
			}

	 }
  return errorChk;
}

function maxFieldsCheck() { 
	
	var length = maxFields.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		var maxLen = maxValues[i];
		if((obj = document.getElementById(maxFields[i])) != null && (trim(obj.value) != '')) { 
			
			//alert(parseFloat(trim(obj.value)) +"....."+parseFloat(maxLen)+"..."+(trim(obj.value) > maxLen));
			if( (parseFloat(trim(obj.value)) > parseFloat(maxLen)) && (errorIdString.indexOf(maxFields[i]) == -1) ) {
				 errorChk = true;
				 errorIdString += maxFields[i];
				 document.getElementById(maxFields[i]+'errId').innerHTML = getErrorMsg("Exceeds")+maxLen+"";
			} else if(errorIdString.indexOf(maxFields[i]) == -1){
				document.getElementById(maxFields[i]+'errId').innerHTML = "";
				clearFieldsMsg(maxFields[i]);
			}
		}
	}

	return errorChk;
 }

function amountFieldsMatchCheck() {
	var length = amountField.length;
	var length1 = amountMatchField.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		var obj = document.getElementById(amountField[i]);
		var obj1 = document.getElementById(amountMatchField[i]);
		if(obj != null && obj1 != null && (errorIdString.indexOf(amountField[i]) == -1)) {
			if(trim(obj.value) != trim(obj1.value)) {
				 errorChk = true;
				 errorIdString += amountField[i];
				 document.getElementById(amountMatchField[i]+'errId').innerHTML = getErrorMsg("Total_Amount_Mismatch");
			} else {
				document.getElementById(amountMatchField[i]+'errId').innerHTML = "";
				clearFieldsMsg(amountField[i]);
			}
		}
    }
	return errorChk;
 }

function localFieldsCheck() { 
	var length = localFields.length;
	var length1 = localFieldsValues.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		var obj = document.getElementById(localFields[i]);
		var flagValue =  localFieldsValues[i];
		if(obj != null) {
			if(flagValue) {
				 errorChk = true;				
				 //errorIdString += ajaxFields[i];
			} else { 
				//clearFieldsMsg(ajaxFields[i]);
			}
		}
    }
	return errorChk;
 }

function interestFieldsCheck() {
	var length = interestFields.length;
	//var timeRegExp=/^(1[0-1]\d|2[0-9]\d|3[0-9]\d).(1[0-9]\d|2[0-9]\d)$/;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		if((obj = document.getElementById(interestFields[i])) != null) {
			 value = trim(obj.value);
 			if(value != null && value != '' && (errorIdString.indexOf(interestFields[i]) == -1)) {
				if( value > 100) {
					 errorChk = true;
					 errorIdString += interestFields
					 [i];
					 document.getElementById(interestFields[i]+'errId').innerHTML = getErrorMsg("Invalid_format");
				} else {
					document.getElementById(interestFields[i]+'errId').innerHTML = "";
					clearFieldsMsg(interestFields[i]);
				}
			}
		}
	}
	return errorChk;
}

function checkBoxFieldsCheck() {
	var length = checkBoxFields.length;
	var errorChk = false;
	var checkFlag =true;
	
	for(i=0; i < length;i++ ) {
		var checSize = checkBoxSize[i];
		for(var k=1;k<=checSize;k++){				
			if(document.getElementById(checkBoxFields[i]+k) != null) {				
				if(document.getElementById(checkBoxFields[i]+k).checked){
					
					checkFlag =false;
				}
			}
		}
		if(checkFlag){
			errorChk =true;
			errorIdString += checkBoxFields[i];
			document.getElementById(checkBoxFields[i]+'errId').innerHTML = getErrorMsg("Required");
		}else{
			document.getElementById(checkBoxFields[i]+'errId').innerHTML = "";
			clearFieldsMsg(checkBoxFields[i]);
		}
	}
	return errorChk;
 }

function txtAreaFieldsCheck() { 
	
	var length = txtAreaField.length;
	var errorChk = false;
	for(i=0; i < length;i++ ) {
		var maxLen = txtAreaMax[i];
		if((obj = document.getElementById(txtAreaField[i])) != null) { 
			
			if(((trim(obj.value)).length > maxLen) && (errorIdString.indexOf(txtAreaField[i]) == -1) ) {
				 errorChk = true;
				 errorIdString += txtAreaField[i];
				 document.getElementById(txtAreaField[i]+'errId').innerHTML = getErrorMsg("Exceeds")+maxLen+getErrorMsg("characters");
			} else if(errorIdString.indexOf(txtAreaField[i]) == -1){
				document.getElementById(txtAreaField[i]+'errId').innerHTML = "";
				clearFieldsMsg(txtAreaField[i]);
			}
		}
	}

	return errorChk;
 }

 function addSplCharFields(fieldId) {
	 characterFields.push(fieldId);
 }
 
 function addFirstCharFields(fieldId) {
	 firstCharFields.push(fieldId);
 }
 
 
 function addDisableBtn(fieldId) {
	 disableBtn.push(fieldId);
 }
 
 
 function isFloatValue(value) {//check float value
		var floatRegExp= /^\d*(\.\d{1,2})?$/;
		
		if(floatRegExp.exec(value)) {
			return true;
		}
		return false;
 }

 function isIntValue(value) {//check integer value
	 var nameRegExp =  /^\d+$/;
	 
	 if(nameRegExp.exec(value)){
		 return true;
	 }
	 return false;
 }
 
 
 function removeSplCharFields(fieldId) {

		var length = characterFields.length;
		for(i=0; i < length;i++ ) {
			if(characterFields[i] == fieldId) {
				characterFields[i] = '';
			}
		}
	}

function addEmail(fieldId) {
	 emailFields.push(fieldId);

 }

function addMandatoryFields(fieldId) {
	 mandatoryFields.push(fieldId);
}


function addCheckBoxFields(fieldId,size) {
	 checkBoxFields.push(fieldId);
	 checkBoxSize.push(size);
}

function addTxtAreaFields(fieldId,maxSzie) {
	txtAreaField.push(fieldId);
	txtAreaMax.push(maxSzie);  
}

function addFloatFields(fieldId,decSize) {
	 floatFields.push(fieldId);	 
	 decimalSize.push(decSize);	 
} 

 function addLookkpFields(fieldId,fieldTxt) {
	 lookupIdField.push(fieldId);
	 lookupTxtField.push(fieldTxt);
 }

 function addEnquireFields(fieldId,fieldTxt) {
	 enquireIdFields.push(fieldId);	
	 enquireTxtFields.push(fieldTxt);
 }


 function hideElementById(fieldId) {
		$('#'+fieldId).hide();
	}

	function showElementById(fieldId) {
		
		$('#'+fieldId).show();
	}

	function hideElementByClass(fieldId) {
		$('.'+fieldId).hide();
	}

	function showElementByClass(fieldId) {
		$('.'+fieldId).show();
	}

function inVisibleElement(fieldId) {
	var objTab = document.getElementById(fieldId);
	 if(objTab != null) {
		  objTab.style.visibility='hidden';
	 }
}

function visibleElement(fieldId) {
	var objTab = document.getElementById(fieldId);
	 if(objTab != null) {
		  objTab.style.visibility='visible';
	 }
}

function removeMandatoryFields(fieldId) {

	var length = mandatoryFields.length;
	for(i=0; i < length;i++ ) {
		if(mandatoryFields[i] == fieldId) {
			mandatoryFields[i] = '';
		}
	}
}

function removeFloatFields(fieldId) {
	var length = floatFields.length;
	for(i=0; i < length;i++ ) {
		if(floatFields[i] == fieldId) {
			floatFields[i] = '';
		}
	}
}





function addDateFields(fieldId) {
	 dateFields.push(fieldId);
 }

function addNumberFields(fieldId) {
	 numberFields.push(fieldId);
}

function addNumberZeroFields(fieldId) {
	 numberZeroFields.push(fieldId);
}

function addNumberMultipleField(fieldId) {
	numberMultipleFields.push(fieldId);
}

function addDropDownFields(fieldId) {
	 dropDownFields.push(fieldId);
 }

function addPwdFields(fieldId1,fieldId2) {
	 pwdField.push(fieldId1);
	 cfmpwdField.push(fieldId2);
 }
function addMaxFields(fieldId,maxSzie) {
	maxFields.push(fieldId);
	maxValues.push(maxSzie);  
}

function addAmtFieldsCheck(fieldId1,fieldId2) {
	amountField.push(fieldId1);
	amountMatchField.push(fieldId2);
}

function addLocalFields(fieldId,fieldValue) {
	localFields.push(fieldId);
	localFieldsValues.push(fieldValue); 
}

function clearFieldsMsg(idValue) {
	 errorIdString = errorIdString.replace(idValue);
}

function addTransNoFields(fieldId) {
	transNoFields.push(fieldId);
}
function addTimeFields(fieldId) {
	timeFields.push(fieldId);
}

function addInterestFields(fieldId) {
	interestFields.push(fieldId);
}

function clearAllErrorFields() {
  mandatoryFields = new Array();
  numberFields = new Array();
  floatFields = new Array();
  characterFields = new Array();
  dateFields = new Array();
  dropDownFields = new Array();
  pwdField = new Array();
  cfmpwdField = new Array();
  errorFlag = false;
  errorIdString = '';
  lookupIdField = new Array();
  lookupTxtField = new Array();
  enquireTxtFields = new Array();
  enquireIdFields = new Array();
  txtAreaField = new Array();
  txtAreaMax = new Array();
  firstCharFields = new Array();
  maxFields = new Array();
  maxValues = new Array();
  amountField = new Array();
  amountMatchField = new Array();
  localFields = new Array();
  localFieldsValues = new Array();
  transNoFields = new Array();
  timeFields = new Array();
  interestFields = new Array();
  numberZeroFields = new Array();
  numberMultipleFields = new Array();
  checkBoxFields = new Array();
  checkBoxSize = new Array();
} 

function clearAllErrorMessage(){
	
	var size = mandatoryFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(mandatoryFields[i]+'errId')) {
			document.getElementById(mandatoryFields[i]+'errId').innerHTML = "";			
		}
	}

	var size = numberFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(numberFields[i]+'errId')) {
			document.getElementById(numberFields[i]+'errId').innerHTML = "";			
		}
	}

	var size = characterFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(characterFields[i]+'errId')) {
			document.getElementById(characterFields[i]+'errId').innerHTML = "";			
		}
	}

	var size = dateFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(dateFields[i]+'errId')) {
			document.getElementById(dateFields[i]+'errId').innerHTML = "";			
		}
	}

	var size = dropDownFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(dropDownFields[i]+'errId')) {
			document.getElementById(dropDownFields[i]+'errId').innerHTML = "";			
		}
	}

	var size = pwdField.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(pwdField[i]+'errId')) {
			document.getElementById(pwdField[i]+'errId').innerHTML = "";			
		}
	}

	var size = cfmpwdField.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(cfmpwdField[i]+'errId')) {
			document.getElementById(cfmpwdField[i]+'errId').innerHTML = "";			
		}
	}

	var size = emailFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(emailFields[i]+'errId')) {
			document.getElementById(emailFields[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = txtAreaField.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(txtAreaField[i]+'errId')) {
			document.getElementById(txtAreaField[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = maxFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(maxFields[i]+'errId')) {
			document.getElementById(maxFields[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = amountField.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(amountField[i]+'errId')) {
			document.getElementById(amountField[i]+'errId').innerHTML = "";			
		}
	}

	var size = amountMatchField.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(amountMatchField[i]+'errId')) {
			document.getElementById(amountMatchField[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = localFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(localFields[i]+'errId')) {
			document.getElementById(localFields[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = transNoFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(transNoFields[i]+'errId')) {
			document.getElementById(transNoFields[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = interestFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(interestFields[i]+'errId')) {
			document.getElementById(interestFields[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = numberZeroFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(numberZeroFields[i]+'errId')) {
			document.getElementById(numberZeroFields[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = lookupTxtField.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(lookupTxtField[i]+'errId')) {
			document.getElementById(lookupTxtField[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = enquireTxtFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(enquireTxtFields[i]+'errId')) {
			document.getElementById(enquireTxtFields[i]+'errId').innerHTML = "";			
		}
	}
	
	var size = checkBoxFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(checkBoxFields[i]+'errId')) {
			document.getElementById(checkBoxFields[i]+'errId').innerHTML = "";			
		}
	}
	var size = numberMultipleFields.length;
	for(i=0; i < size;i++ ) {
		if(null != document.getElementById(numberMultipleFields[i]+'errId')) {
			document.getElementById(numberMultipleFields[i]+'errId').innerHTML = "";			
		}
	}
	

}

function isEqual(firstId,secId) {
       value1 = trim(document.getElementById(firstId).value);
       value2 = trim(document.getElementById(secId).value);
       if((value1 != '' && value2 != '') && value2 == value1) {
       		return true;
       }
	return false;
}
function isTwoEmpty(firstId,secId) {
       value1 = trim(document.getElementById(firstId).value);
       value2 = trim(document.getElementById(secId).value);
       if(value2 == '' && value1 == '') {
       		return true;
       }
	return false;
}

function showMsg(rowId) {
	hideElement(rowId);
	document.getElementById('errPanel').innerHTML=getErrorMsg("Select_from_lookup_for_existing_transaction");
}

function showReportPopup() { 
	
	var fullPath =  trim(document.getElementById('contextURL').innerHTML) + '/reportServlet';
	var popUp = window.open(fullPath,'_blank','toolbar=no,scrollbars=yes,resizable=yes,location=no'); 
	
	if (popUp == null || typeof(popUp)=='undefined') { 	
	 	alert('Warning Message: Currently pop-up is blocked in your browser. Please allow pop-up or contact system administrator.'); 
	 } else { 	
	 	popUp.focus();
	 }	 
}

function markReadOnly(elementId) {
	$('#'+elementId).attr('readonly',true);
}

function unMarkReadOnly(elementId) {
	$('#'+elementId).attr('readonly',false);
}


//Clear Id Value if change the lookup field 

function clearLookupId(columnName){
	
	document.getElementById(columnName).value='';
}