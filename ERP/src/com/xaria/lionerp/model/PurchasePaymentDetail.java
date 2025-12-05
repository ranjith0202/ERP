package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;

import com.xaria.finx.bean.PurchaseErrMsgBean;
import com.xaria.finx.common.DateFormat;
import com.xaria.finx.util.Helper;


/**
 * 
 * @author Pushparaj S
 *
 */

public class PurchasePaymentDetail implements Serializable,Comparable<PurchasePaymentDetail> {
	
	private static final long serialVersionUID = 1L;
	private java.lang.Long purchasePaymentDetailId;
	private Long purchasePaymentHdrId;
	private Long invoiceId;
	private String invoiceNo;
	private Double invoiceAmount=0.0;
	private String invoiceDateString;
	private Date invoiceDate;
	private Long days;
	private Date dueDate;
	private String dueDateString;
	private Double paidAmount;
	private Double balanceAmount=0.0;
	private Double invoiceDiscountAmount=0.0;
	private Double payAmount=0.0;
	
	//private PurchasePaymentHdr pPmtHdrObj;
	private PurchaseInvoiceHdr pInvHdrObj;
	
	protected PurchaseErrMsgBean purchaseErrMsgBean;
	
	public java.lang.Long getPurchasePaymentDetailId() {
		return purchasePaymentDetailId;
	}

	public void setPurchasePaymentDetailId(java.lang.Long purchasePaymentDetailId) {
		this.purchasePaymentDetailId = purchasePaymentDetailId;
	}

	public Long getPurchasePaymentHdrId() {
		return purchasePaymentHdrId;
	}

	public void setPurchasePaymentHdrId(Long purchasePaymentHdrId) {
		this.purchasePaymentHdrId = purchasePaymentHdrId;
	}

	public Long getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Long invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public Double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(Double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public String getInvoiceDateString() {
		return invoiceDateString;
	}

	public void setInvoiceDateString(String invoiceDateString) {
		this.invoiceDateString = invoiceDateString;
	}

	public Date getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
		try {
			if(invoiceDate!= null) {
				setInvoiceDateString(Helper.getStringFromUtilDate(DateFormat.DB_DATE_FORMAT, invoiceDate));
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Long getDays() {
		return days;
	}

	public void setDays(Long days) {
		this.days = days;
	}

	

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
		try {
			if(dueDate!= null) {
				setDueDateString(Helper.getStringFromUtilDate(DateFormat.DB_DATE_FORMAT, dueDate));
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Double getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public Double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(Double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public Double getInvoiceDiscountAmount() {
		return invoiceDiscountAmount;
	}

	public void setInvoiceDiscountAmount(Double invoiceDiscountAmount) {
		if (null != invoiceDiscountAmount) {
			this.invoiceDiscountAmount = invoiceDiscountAmount;
		} else {
			this.invoiceDiscountAmount = null;
		}
	}

	public Double getPayAmount() {
		return payAmount;
	}

	public void setPayAmount(Double payAmount) {
		this.payAmount = payAmount;
	}

	/*public PurchasePaymentHdr getpPmtHdrObj() {
		return pPmtHdrObj;
	}

	public void setpPmtHdrObj(PurchasePaymentHdr pPmtHdrObj) {
		this.pPmtHdrObj = pPmtHdrObj;
	}*/

	public PurchaseInvoiceHdr getpInvHdrObj() {
		return pInvHdrObj;
	}

	public void setpInvHdrObj(PurchaseInvoiceHdr pInvHdrObj) {
		this.pInvHdrObj = pInvHdrObj;
	}

	public String getDueDateString() {
		return dueDateString;
	}

	public void setDueDateString(String dueDateString) {
		if (null != dueDateString) {
			this.dueDateString = dueDateString.trim();
		} else {
			this.dueDateString = null;
		}
	}

	
	public int compareTo(PurchasePaymentDetail arg0) {
		// TODO Auto-generated method stub
		return 1;
	}

	public PurchaseErrMsgBean getPurchaseErrMsgBean() {
		return purchaseErrMsgBean;
	}

	public void setPurchaseErrMsgBean(PurchaseErrMsgBean purchaseErrMsgBean) {
		if (null != purchaseErrMsgBean) {
			this.purchaseErrMsgBean = purchaseErrMsgBean;
		} else {
			this.purchaseErrMsgBean = null;
		}
	}

}
