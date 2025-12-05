package com.xaria.finx.core;

public class EmailTester {
public static void main(String[] args) throws Exception {
	
	XTXEmail _Email = new XTXEmail();
	
	_Email.setBodyValue("Body.................");
	_Email.setSubject("Mail from Guna...................");
	_Email.setFromAddress("gunatesting2g@gmail.com");
	_Email.addToAddress("gunatesting2g@gmail.com"); 
	_Email.addAttachment("F:\\Testingmail.txt");
	_Email.addAttachment("F:\\01-JSF-Intro.pdf");
	
	
	
	XTXEmailService _EmailService = new  XTXEmailService(0,"smtp.gmail.com","587",Boolean.TRUE);
	_EmailService.setStartTls(Boolean.TRUE);
	_EmailService.setAuthenticate(Boolean.TRUE);
	_EmailService.setPassword("testing123$");	 
	_EmailService.sendMail(_Email);
	
 
	}
}
