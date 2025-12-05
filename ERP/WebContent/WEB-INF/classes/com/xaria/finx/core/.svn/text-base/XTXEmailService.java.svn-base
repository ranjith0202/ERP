package com.xaria.finx.core;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

/**
 * 
 * @author Gunasekaran G
 *
 */
public final class XTXEmailService {

	private boolean debug;
    private int mailProtocol;
    private String mailServer;
    private boolean startTls;
    private String mailPort;
    private boolean authenticate; 
    private String password;
    
    

    public XTXEmailService(int mailProtocol, String mailServer, String mailPort,boolean debug) {
        this.debug = debug;
        this.mailProtocol = mailProtocol;
        this.mailServer = mailServer;
        this.mailPort = mailPort; 
    }
 

    private String getFileContent(String filePath) throws IOException, FileNotFoundException {
        FileInputStream _FileInputStream = new FileInputStream(filePath);
        BufferedReader _Reader = new BufferedReader(new InputStreamReader(_FileInputStream));
        StringBuffer data = new StringBuffer();
        
        for(String s = null; (s = _Reader.readLine()) != null;) {
            data.append(s);
        }
        return data.toString();
    }

    public int getmailProtocol() {
        return mailProtocol;
    }

    public String getMailServer() {
        return mailServer;
    }

    public boolean isDebug() {
        return debug;
    }

    public void sendMail(XTXEmail email) throws Exception {
        Properties _Properties = new Properties();
        
        switch(mailProtocol) {
        case 0: // '\0'
        	_Properties.put("mail.smtp.host", mailServer);
        	_Properties.put("mail.smtp.port", mailPort);
        	
            if(startTls) {
            	_Properties.put("mail.smtp.starttls.enable", "true");
            	_Properties.put("mail.smtp.starttls.required", "true");
            }
            break;

        case 1: // '\001'
        	_Properties.put("mail.pop3.host", mailServer);
            break;

        case 2: // '\002'
        	_Properties.put("mail.imap.host", mailServer);
            break;

        default:
        	_Properties.put("mail.smtp.host", mailServer);
            break;
        }
        
        Session session = null;
        _Properties.put("mail.debug", (new Boolean(debug)).toString());
        
        if(authenticate) {        	
        	_Properties.put("mail.smtp.auth", "true");
        	
            if(email.getFromAddress() == null) {
                throw new RuntimeException("UserId is not specified...");
            }
                
            if(password == null) {
                throw new RuntimeException("Password is not specified...");
            }
            final String fromAdd = email.getFromAddress();
            session = Session.getInstance(_Properties, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(fromAdd, password);
                } 
                final XTXEmailService this$0;  {
                	this$0 = XTXEmailService.this; 
                }
            });
        } else {
            session = Session.getDefaultInstance(_Properties, null);
        }
        
        Message message = new MimeMessage(session);
        String fromId = email.getFromAddress().trim();
        if(fromId.length() == 0) {
            throw new RuntimeException("From address is not specified...");
        }
        
        message.setFrom(new InternetAddress(fromId));
        
        List<String> toAddress = email.getToAddresses();
        InternetAddress addresses[] = new InternetAddress[toAddress.size()];
        Iterator<String> iterator = toAddress.iterator();
        int i = 0;
        
        while(iterator.hasNext()) {
            addresses[i++] = new InternetAddress((String)iterator.next());
        }
        
        if(addresses.length > 0) {
            message.setRecipients(javax.mail.Message.RecipientType.TO, addresses);
        } else   {
        	fromId = "Destination Address is not mentioned...";
            throw new RuntimeException(fromId);
        }
        
        toAddress = email.getReplyToAddresses();
        addresses = new InternetAddress[toAddress.size()];
        iterator = toAddress.iterator();
        i = 0;
        while(iterator.hasNext()) {
            addresses[i++] = new InternetAddress((String)iterator.next());
        }
        
        if(addresses.length > 0) {
            message.setReplyTo(addresses);
        }
        
        List<String> ccAddress = email.getCCAddresses();
        addresses = new InternetAddress[ccAddress.size()];
        iterator = ccAddress.iterator();
        i = 0;
        while(iterator.hasNext())  {
            addresses[i++] = new InternetAddress((String)iterator.next());
        }
        
        if(addresses.length > 0) {
            message.setRecipients(javax.mail.Message.RecipientType.CC, addresses);
        }
        
        List<String> bbAddress = email.getBCCAddresses();
        addresses = new InternetAddress[bbAddress.size()];
        iterator = bbAddress.iterator();
        i = 0;
        
        while(iterator.hasNext())  {
            addresses[i++] = new InternetAddress((String)iterator.next());
        }
        
        if(addresses.length > 0) {
            message.setRecipients(javax.mail.Message.RecipientType.BCC, addresses);
        }
        
        message.setSubject(email.getSubjectValue());
        message.setContent(email.getBodyValue(), email.getContentType());
        message.setSentDate(email.getSendingDate());
        
        List<String>  attachList = email.getAttachments();
        iterator = attachList.iterator();
        FileDataSource filedatasource = null;
        File file = null;
        DataHandler datahandler = null;
        MimeBodyPart bodypart = null;
        MimeMultipart multipart = new MimeMultipart("related");
        BodyPart messageBodyPart = new MimeBodyPart();
        messageBodyPart.setContent(email.getBodyValue(), email.getContentType());
        multipart.addBodyPart(messageBodyPart);
        Boolean multiPart = Boolean.FALSE;
        
        while(iterator.hasNext())  {
            file = new File((String)iterator.next());
            
            System.out.println("...................."+file);
            if(file.exists()) {
                multiPart = Boolean.TRUE;
                filedatasource = new FileDataSource(file);
                datahandler = new DataHandler(filedatasource);
                bodypart = new MimeBodyPart();
                bodypart.setDataHandler(datahandler);
                bodypart.setFileName(file.getName());
                multipart.addBodyPart(bodypart);
            }
        }
        
        if(multiPart.booleanValue()) {
            message.setContent(multipart);
        }
        
        Transport.send(message);
    }

    public void setmailProtocol(int mailProtocol) {
        switch(mailProtocol) {
        case 0: // '\0'
            this.mailProtocol = 0;
            break;

        case 1: // '\001'
            this.mailProtocol = 1;
            break;

        case 2: // '\002'
            this.mailProtocol = 2;
            break;

        default:
            this.mailProtocol = 0;
            break;
        }
    }

    public void setMailServer(String mailServer) {
        this.mailServer = mailServer;
    }

    public boolean isStartTls() {
        return startTls;
    }

    public void setStartTls(boolean startTls) {
        this.startTls = startTls;
    }

    public String getMailPort() {
        return mailPort;
    }

    public void setMailPort(String mailPort) {
        if(mailPort == null)
            this.mailPort = "";
        else
            this.mailPort = mailPort.trim();
    }

    public void setDebug(boolean debug) {
        this.debug = debug;
    }

    public boolean isAuthenticate() {
        return authenticate;
    }

    public void setAuthenticate(boolean authenticate) {
        this.authenticate = authenticate;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    } 

    


}