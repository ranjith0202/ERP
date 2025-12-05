
function showLookup(thisObj) {
	if(thisObj == 'M') {
		document.getElementById('lookupRow').style.display = 'block';
	} else {
		submitForm('');
	}

}



function memberLookupTransferor() {
	var lookupText = document.getElementById('transferorFolioNo').value;
	if(lookupText == '') {
		lookupText ='%'
	}

	if(trim(lookupText).length < 3){
		document.getElementById('transferorFolioNo'+'errId').innerHTML = "Atleast 3 character required.";
		return;
	}

	var lookupURL="lookupMaster.htm?lookupName=MemberLookup&lookupText="+lookupText;
	openLookup(lookupURL,'transferorMemberId','transferorFolioNo');

	lookupText = document.getElementById('transferorMemberId').value;
	if(lookupText != "") {
		submitForm('editTransferorMethod');
	}
}

function memberLookupTransferee() {
	var lookupText = document.getElementById('transfereeFolioNo').value;
	if(lookupText == '') {
		lookupText ='%'
	}

	if(trim(lookupText).length < 3){
		document.getElementById('transfereeFolioNo'+'errId').innerHTML = "Atleast 3 character required.";
		return;
	}

	var lookupURL="lookupMaster.htm?lookupName=MemberLookup&lookupText="+lookupText;
	openLookup(lookupURL,'transfereeMemberId','transfereeFolioNo');

	lookupText = document.getElementById('transfereeMemberId').value;
	if(lookupText != "") {
		submitForm('editTransfeeMethod');
	}
}


function memberLookup() {
	var lookupText = document.getElementById('memberFolioNo').value;
	if(lookupText == '') {
		lookupText ='%'
	}

	if(trim(lookupText).length < 3){
		document.getElementById('memberFolioNo'+'errId').innerHTML = "Atleast 3 character required.";
		return;
	}

	var lookupURL="lookupMaster.htm?lookupName=MemberLookup&lookupText="+lookupText;
	openLookup(lookupURL,'memberId','memberFolioNo');

	lookupText = document.getElementById('memberId').value;
	if(lookupText != "") {
		submitForm('editMemberMethod');
	}
}

function submitOper(oper,field) {
	document.getElementById('operationType').value = oper;

	if(oper == 'S' || oper == 'A' || oper == 'R') {

        

		if(checkAtLeastOneCerti(field)) {
			return;
		}

	}

	submitForm('saveMethod',true);

}

function checkAtLeastOneCerti(field) {

		var checkBoxSize = document.getElementById('checkBoxLength').value;
		var ok = 0;
		for (i = 0; i < checkBoxSize; i++) {
			obj = document.getElementById(field+i);
			if(obj != null && obj.checked) {
				ok = 1;
			    break;
		    }
		}

		if(ok == 0) {
			showCustomErrorMsg('ChequeDD_req');
			return true;
		} else {
			return false;
		}
}

function checkAllMethod(field,thisObj) {

	var checkBoxSize = document.getElementById('checkBoxLength').value;

	if(thisObj.checked) {
		for (i = 0; i < checkBoxSize; i++) {
			obj = document.getElementById(field+i);
			if(obj != null) {
				document.getElementById(field+i).checked = true ;
			}
		}
	} else {
		for (i = 0; i < checkBoxSize; i++) {
			obj = document.getElementById(field+i);
			if(obj != null) {
				document.getElementById(field+i).checked = false ;
			}
		}
	}

	calCountShare(field);

}

function calCountShare(field) {
		var checkBoxSize = document.getElementById('checkBoxLength').value;
		var countShare = 0;
		for (i = 0; i < checkBoxSize; i++) {

			obj = document.getElementById(field+i);
			if(obj != null && obj.checked) {
				if(null != document.getElementById('shareCount'+i)) {

				    //Fetch from share HTML table
					countShare += parseInt(trim(document.getElementById('shareCount'+i).innerHTML));
				}
			}
		}


		obj = document.getElementById('shareCount');

		if(obj != null) {
			obj.value = countShare;
		}
}

function checkMethod(field) {

	if(null != document.getElementById('checkBoxLength')) {
		var checkBoxSize = document.getElementById('checkBoxLength').value;
		for (i = 0; i < checkBoxSize; i++) {

			obj = document.getElementById(field+i);

			if(obj != null) {
				if(obj.checked) {
					document.getElementById('checkAll').checked = true ;
			    } else {
				    document.getElementById('checkAll').checked = false ;
				    break;
			    }
		    }
		}

		calCountShare(field);
	}
}
