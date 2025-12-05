package com.xaria.finx.core;

 
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 
 * @author Gunasekaran G
 *
 */
public class XTXEmail {

	 	public static final String DEFAULT_CONTENT_TYPE = "text/plain";
	    private String bodyValue;
	    private String subjectValue;
	    private String contentType;
	    private String fromAddress;
	    private Date sendingDate;
	    private List<String> toAddresses;
	    private List<String> ccAddresses;
	    private List<String> bccAddresses;
	    private List<String> attachments;
	    private List<String> replyToAddresses;
	    private Long mailReqID;
	    
    public XTXEmail() {
    	bodyValue = "";
    	subjectValue = "";
        fromAddress = "";
        contentType = "text/plain";
        sendingDate = new Date();
        toAddresses = new ArrayList<String>();
        ccAddresses = new ArrayList<String>();
        bccAddresses = new ArrayList<String>();
        replyToAddresses = new ArrayList<String>();
        attachments = new ArrayList<String>();
    }

    public void addAttachment(String value) {
        if(value != null) {
            attachments.add(value);
        }
    }

    public void addAttachments(List<String> list)    {
        if(list != null) {
            attachments.addAll(list);
        }
    }

    public void addBCCAddress(String value) {
        if(value != null) {
            bccAddresses.add(value);
        }
    }

    public void addBCCAddress(List<String> list) {
        if(list != null) {
            bccAddresses.addAll(list);
        }
    }

    public void addCCAddress(String value) {
        if(value != null) {
            ccAddresses.add(value);
        }
    }

    public void addCCAddress(List<String> list)  {
        if(list != null) {
            ccAddresses.addAll(list);
        }
    }

    public void addReplyToAddress(String value)  {
        if(value != null) {
            replyToAddresses.add(value);
        }
    }

    public void addReplyToAddress(List<String> list) {
        if(list != null) {
            replyToAddresses.addAll(list);
        }
    }

    public void addToAddress(String value) {
        if(value != null) {
            toAddresses.add(value);
        }
    }

    public void addToAddress(List<String> list) {
        if(list != null) {
            toAddresses.addAll(list);
        }
    }

    public List<String> getAttachments() {
        return attachments;
    }

    public List<String> getBCCAddresses() {
        return bccAddresses;
    }

    public String getBodyValue() {
        return bodyValue;
    }

    public List<String> getCCAddresses() {
        return ccAddresses;
    }

    public String getContentType() {
        return contentType;
    }

    public String getFromAddress() {
        return fromAddress;
    }

    public List<String> getReplyToAddresses() {
        return replyToAddresses;
    }

    public Date getSendingDate() {
        return sendingDate;
    }

    public String getSubjectValue() {
        return subjectValue;
    }

    public List<String> getToAddresses() {
        return toAddresses;
    }

    public void setBodyValue(String value) {
        if(value != null) {
            bodyValue = value;
        }
    }

    public void setContentType(String value) {
        if(value != null) {
            contentType = value;
        }
    }

    public void setFromAddress(String value) {
        if(value != null) {
            fromAddress = value;
        }
    }

    public void setSendingDate(Date value) {
        if(value != null) {
            sendingDate = value;
        }
    }

    public void setSubject(String value) {
        if(value != null) {
            subjectValue = value;
        }
    }

	public Long getMailReqID() {
		return mailReqID;
	}

	public void setMailReqID(Long mailReqID) {
		this.mailReqID = mailReqID;
	} 
   
}