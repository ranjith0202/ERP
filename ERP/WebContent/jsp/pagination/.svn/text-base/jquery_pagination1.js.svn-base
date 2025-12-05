$(document).ready(function(){
		//alert('ssss');
	//Display Loading Image
	function Display_Load()
	{
	
//ert(action);	
	    $("#loading").fadeIn(900,0);
		//$("#loading").html("<img src='images/load.jpg' />");
	}
	//Hide Loading Image
	function Hide_Load()
	{
		$("#loading").fadeOut('slow');
	};
	
	var lookingFor = getQueryVariable("lookingFor");
	var ageStart = getQueryVariable("agefrom");
	var ageEnd = getQueryVariable("ageto");
	var isPhoto = getQueryVariable("isPhoto");
	var horoscopematch = getQueryVariable("horoscopematch");
	var education=getQueryVariable("education");
	var occupation=getQueryVariable("occupation");
	var sevvai=getQueryVariable("sevvai");
	var rahu=getQueryVariable("rahu");

	var religion = getQueryVariable("religion");
	var caste = getQueryVariable("caste");
	var agefrom = getQueryVariable("agefrom");
	var ageto = getQueryVariable("ageto");
	var gender = getQueryVariable("gender");
		

	var flag=1;
   //Default Starting Page Results
  
	$("#SubSubNavigation li:first").css({'color' : '#FF0084'}).css({'border' : 'none'});
	
	Display_Load();
	var link;
	
		
		


		link="Newsearchafterlogin1.php?page=1&gender="+gender+"&agefrom="+agefrom+"&ageto="+ageto+"&religion="+religion+"&caste="+caste+"&flag="+flag+"&horoscopematch="+horoscopematch+"&education="+education+"&occupation="+occupation+"&sevvai="+sevvai+"&rahu="+rahu;	//alert(link);

	
	

	//alert(link);
	$("#content").load(link, Hide_Load());



	//Pagination Click
	$("#SubSubNavigation li").click(function(){
			
		Display_Load();
		
		//.css({'padding' : '3px'}).css({'fontWeight' : 'bold'})
		//CSS Styles
		$("#SubSubNavigation li")		
		
		.css({'color' : '#0063DC'})
		.css({'fontSize' : '11px'})
		.css({'fontWeight' : 'normal'});
		
		$(this)
		.css({'fontColor' : '#fffa94'})
		.css({'border' : 'none'})
		.css({'fontSize' : '14px'})
		.css({'fontWeight' : 'bold'});

		//Loading Data
		var pageNum = this.id;
		//alert('--------'+flag)
		var link;

	

		link="Newsearchafterlogin1.php?page="+pageNum+"&gender="+gender+"&agefrom="+ageStart+"&ageto="+ageEnd+"&religion="+religion+"&caste="+caste+"&flag="+flag+"&horoscopematch="+horoscopematch+"&education="+education+"&occupation="+occupation+"&sevvai="+sevvai+"&rahu="+rahu;	//alert(link);



		//alert(link);

		$("#content").load(link, Hide_Load());
	});
	
	function getQueryVariable(variable)
{
var query = window.location.search.substring(1);
var vars = query.split("&");
for (var i=0;i<vars.length;i++)
{
var pair = vars[i].split("=");
if (pair[0] == variable)
{
return pair[1];
}
}
} 
});