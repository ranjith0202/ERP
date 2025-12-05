	var errPanel='err';
	var inputTextBoxId = null;
	
	function alertMsg(message) {
		if(inputTextBoxId != null) {
			document.getElementById(inputTextBoxId+errPanel).innerHTML=message;
		}
	}
	
	function alertMsgWithId(message,fromDate_input_id) { 
		if(fromDate_input_id != null && fromDate_input_id != undefined) {
			id = fromDate_input_id.id;
			document.getElementById(id+errPanel).innerHTML=message;
		}
	}
	
	 
	
	function clearAlertMsgWithId(inputTextBoxId) {		
		if(inputTextBoxId != null) {				 
			//document.getElementById(inputTextBoxId+errPanel).innerHTML = '';
		}
	} 
	function clearAlertMsg() {		
		if(inputTextBoxId != null) {				 
			//document.getElementById(inputTextBoxId+errPanel).innerHTML = '';
		}
	}
	
	
	function assign_format(dtval,dtformat,from_val,input_id)
	{
		inputTextBoxId = null;
		if(input_id != null && input_id != undefined) {	
			inputTextBoxId = input_id.id;
		}		
		clearAlertMsg();
		
		var dateformat ="";
		dtval = trim(dtval);
		if(dtformat=="%d/%m/%Y")
		{
			dateformat ="d/M/yyyy";
		}
		else if(dtformat=="%m-%d-%Y")
		{
			dateformat ="M-d-yyyy";
		}
		else if(dtformat=="%d-%m-%y")
		{
			dateformat ="d-M-yy";
		}
		else if(dtformat=="%m-%d-%y")
		{
			dateformat ="M-d-yy";
		}
		else if(dtformat=="%d/%m/%Y")
		{
			dateformat ="d/M/yyyy";
		}
		else if(dtformat=="%m/%d/%Y")
		{
			dateformat ="M/d/yyyy";
		}
		else if(dtformat=="%d/%m/%y")
		{
			dateformat ="d/M/yy";
		}
		else if(dtformat=="%m/%d/%y")
		{
			dateformat ="M/d/yy";
		}
		else if(dtformat=="%Y/%m/%d")
		{
			dateformat ="yyyy/M/d";
		}
		else if(dtformat=="%Y-%m-%d")
		{
			dateformat ="yyyy-M-d";
		}
		else if(dtformat=="%d-%b-%Y")
		{
			dateformat ="d-MMM-yyyy";
		}
		else if(dtformat=="%d-%b-%y")
		{
			dateformat ="d-MMM-yy";
		}
		else
		{
			dateformat ="";
		}
		
		if(from_val=="compare")
		{
			return getDateFromFormat(dtval,dateformat);
		} 
		
		return isDate(dtval,dateformat);
	}

var MONTH_NAMES=new Array('January','February','March','April','May','June','July','August','September','October','November','December','Jan','Feb','Mar','Apr','May','Jun','Jul','Aug','Sep','Oct','Nov','Dec');
var DAY_NAMES=new Array('Sunday','Monday','Tuesday','Wednesday','Thursday','Friday','Saturday','Sun','Mon','Tue','Wed','Thu','Fri','Sat');
function LZ(x) {return(x<0||x>9?"":"0")+x}


function isDate(val,format) {
	var date=getDateFromFormat(val,format);
	if (date==0) {
		return false;
	}
	return true;
}



function getDateFromFormat(val,format) {
	val=val+"";
	format=format+"";
	var i_val=0;
	var i_format=0;
	var c="";
	var token="";
	var token2="";
	var x,y;
	var now=new Date();
	var year=now.getYear();
	var month=now.getMonth()+1;
	var date=1;
	var hh=now.getHours();
	var mm=now.getMinutes();
	var ss=now.getSeconds();
	var ampm="";
	
	while (i_format < format.length) {
		// Get next token from format string
		c=format.charAt(i_format);
		token="";
		
		while ((format.charAt(i_format)==c) && (i_format < format.length)) {
			token += format.charAt(i_format++);
			}
		
		// Extract contents of value based on format token
		if (token=="yyyy" || token=="yy" || token=="y") {
			if (token=="yyyy") { x=4;y=4; }
			if (token=="yy")   { x=2;y=2; }
			if (token=="y")    { x=2;y=4; }
			year=_getInt(val,i_val,x,y);
			if (year==null) { 
				//alertMsg("Invalid year"); 
				return 0; }
			i_val += year.length;
			if (year.length==2) {
				if (year > 70) { year=1900+(year-0); }
				else { year=2000+(year-0); }
				}
			}
		else if (token=="MMM"||token=="NNN")
		{
			month=0;
			for (var i=0; i<MONTH_NAMES.length; i++) 
			{
				var month_name=MONTH_NAMES[i];
				if (val.substring(i_val,i_val+month_name.length).toLowerCase()==month_name.toLowerCase()) 
				{	
					if (token=="MMM"||(token=="NNN"&&i>11)) 
					{
						month=i+1;
						if (month>12)
						{ month -= 12; }
						i_val += month_name.length;
						break;
					}
				}
			}
			if ((month < 1)||(month>12))
			{
				//alertMsg("Invalid month");
				return 0;
			}
		}
		else if (token=="EE"||token=="E"){
			for (var i=0; i<DAY_NAMES.length; i++) {
				var day_name=DAY_NAMES[i];
				if (val.substring(i_val,i_val+day_name.length).toLowerCase()==day_name.toLowerCase()) {
					i_val += day_name.length;
					break;
					}
				}
			}
		else if (token=="MM"||token=="M")
		{
			month=_getInt(val,i_val,token.length,2);
			if(month==null)
			{
				return 0;
			}
			if((month<1)||(month>12))
			{
				//alertMsg("Invalid month"); 
				return 0;
			}
			i_val+=month.length;
		}
		else if (token=="dd"||token=="d")
		{
			date=_getInt(val,i_val,token.length,2);
			if(date==null)
			{
				return 0;
			}
			if((date<1)||(date>31))
			{
				//alertMsg("Invalid date"); 
				return 0;
			}
			i_val+=date.length;
		}
		else if (token=="hh"||token=="h")
		{
			hh=_getInt(val,i_val,token.length,2);
			if(hh==null)
			{
				return 0;
			}
			if((hh<1)||(hh>12))
			{
				//alertMsg("invalid hours"); 
				return 0;
			}
			i_val+=hh.length;
		}
		else if (token=="HH"||token=="H") 
		{
			hh=_getInt(val,i_val,token.length,2);
			if(hh==null)
			{
				return 0;
			}
			if((hh<0)||(hh>23))
			{
				//alertMsg("invalid hours"); 	
				return 0;
			}
			i_val+=hh.length;
		}
		else if (token=="KK"||token=="K") 
		{
			hh=_getInt(val,i_val,token.length,2);
			if(hh==null)
			{
				return 0;
			}
			if((hh<0)||(hh>11))
			{
				//alertMsg("invalid hours"); 
				return 0;
			}
			i_val+=hh.length;
		}
		else if (token=="kk"||token=="k") 
		{
			hh=_getInt(val,i_val,token.length,2);
			if(hh==null)
			{
				return 0;
			}
			if((hh<1)||(hh>24))
			{
				//alertMsg("invalid hours"); 
				return 0;
			}
			i_val+=hh.length;hh--;
		}
		else if (token=="mm"||token=="m")
		{
			mm=_getInt(val,i_val,token.length,2);
			if(mm==null)
			{
				return 0;
			}
			if((mm<0)||(mm>59))
			{
				//alertMsg("invalid minutes");
				return 0;
			}
			i_val+=mm.length;}
		else if (token=="ss"||token=="s")
		{
			ss=_getInt(val,i_val,token.length,2);
			if(ss==null||(ss<0)||(ss>59))
			{
				//alertMsg("invalid seconds");
				return 0;
			}
			i_val+=ss.length;
		}
		else if (token=="a")
		{
			if (val.substring(i_val,i_val+2).toLowerCase()=="am")
			{
				ampm="AM";
			}
			else if (val.substring(i_val,i_val+2).toLowerCase()=="pm")
			{	
				ampm="PM";
			}
			else 
			{
				//alertMsg("invalid am/pm"); 
				return 0;
			}
			i_val+=2;}
		else {
			if (val.substring(i_val,i_val+token.length)!=token) 
			{
				//alertMsg("Invalid date format"); 
				return 0;
			}
			else {i_val+=token.length;}
		     }
		}
	// If there are any trailing characters left in the value, it doesn't match
	if (i_val != val.length) 
	{
		//alertMsg("Invalid date format"); 
		 return 0;
	}
	// Is date valid for month?
	if (month==2) {
		// Check for leap year
		if ( ( (year%4==0)&&(year%100 != 0) ) || (year%400==0) ) { // leap year
			if (date > 29){
				//alertMsg("invalid date");  
				return 0; }
			}
		else { if (date > 28) {
			//alertMsg("invalid date");
			return 0; } }
		}
	if ((month==4)||(month==6)||(month==9)||(month==11)) {
		
		if (date > 30) {
			//alertMsg("invalid date");
			return 0; }
		}
	// Correct hours value
	if (hh<12 && ampm=="PM") { hh=hh-0+12; }
	else if (hh>11 && ampm=="AM") { hh-=12; }
	var newdate=new Date(year,month-1,date,hh,mm,ss);	
	return newdate.getTime();
	}


function _getInt(str,i,minlength,maxlength) {
	
	for (var x=maxlength; x>=minlength; x--) 
	{
		var token=str.substring(i,i+x);
		if (token.length < minlength) { return null; }
		if (_isInteger(token)) 
		{	
			 return token; 
		}
	}
	//alertMsg("Invalid date format");
	return null;
	}

function _isInteger(val) {
	var digits="1234567890";
	for (var i=0; i < val.length; i++) 
	{
		if (digits.indexOf(val.charAt(i))==-1) 
		{	
			return false; 
		}
	}
	return true;
	}

function compareDates(date1,dateformat1,fromDate_input_id,date2,dateformat2,toDate_input_id){

	
	fromDate_input_id = document.getElementById(fromDate_input_id);
	toDate_input_id = document.getElementById(toDate_input_id);
	
	var returnFlag = true; 
	if (trim(date1) == '') { 
		//alertMsgWithId("Required",fromDate_input_id);
		returnFlag =  false;
	} else {
		//alertMsgWithId("",fromDate_input_id);
	}
	
	if (trim(date2) == '') {
		//alertMsgWithId("Required",toDate_input_id);
		returnFlag =  false;
	} else {
		//alertMsgWithId("",toDate_input_id);
	}
	
	var d1=assign_format(date1,dateformat1,"compare",fromDate_input_id);
	if(d1==0)
	{
		//alertMsgWithId("From date is required",fromDate_input_id);
		returnFlag =  false;
	}
	
	var d2=assign_format(date2,dateformat2,"compare",toDate_input_id);
	if (d2==0) 
	{
		//alertMsgWithId("To date is required",toDate_input_id);
		returnFlag =  false;
	}
	else if (d1 > d2) 
	{
		//alertMsgWithId("From date is greater than to date",fromDate_input_id);
		returnFlag =  false;
	}
	
	return returnFlag;
}
 