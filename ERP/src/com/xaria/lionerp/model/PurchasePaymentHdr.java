package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;
import java.util.SortedSet;

import com.xaria.finx.common.DateFormat;
import com.xaria.finx.util.Helper;

/**
 * 
 * @author Pushparaj S
 *
 */

public class PurchasePaymentHdr implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private java.lang.Long purchasePaymentId;
	private String purchasePaymentRefNo;
	private String purchasePaymentDateString;
	private Date purchasePaymentDate;
	private Long purSupplierId;
	private String supplierCode;
	private String supplierName;
	private String remarks;
	private Double totalAmount=0.0;
	private Double totalPayAmount=0.0;
	private Float totalDiscountPer=0f;
	private Double discountAmount=0.0;
	private Double netAmount=0.0;
	private Character paymentMode;
	private Long paymentStatus;
	private String chequeNo;
	private String chequeDateString;
	private Date chequeDate;
	private String bankName;
	private String branchName;
	private Character trackingStatus;
	private Integer noOfItem=Integer.valueOf("0");
	private Integer status;
		
	private Long financialYearId;
	private Long companyId;
	private Long branchId;
	/* jsp usage */

	private Supplier supplierObj;
	private BranchMaster branchObj;
	
	/* purchase objects */
	private Long invoiceId ;
	private String invoiceNo;
	private Date invoiceDate;
	private Date dueDate;
	private Double invoiceAmount;
	private Double paidAmount;
	private Double balanceAmount;
	
	
	// jsp purpose variables
	private SortedSet<PurchasePaymentDetail> purPayDtlList;

	public PurchasePaymentHdr(Long invoiceId,String invoiceNo,Date invoiceDate,Date dueDate, Double invoiceAmount) {
		this.invoiceId=invoiceId;
		this.invoiceNo = invoiceNo;
		this.invoiceDate=invoiceDate;
		this.dueDate = dueDate;
		this.invoiceAmount = invoiceAmount;
	}
	
	protected RecordModifier recordModifier;

	public java.lang.Long getPurchasePaymentId() {
		return purchasePaymentId;
	}

	public void setPurchasePaymentId(java.lang.Long purchasePaymentId) {
		this.purchasePaymentId = purchasePaymentId;
	}

	public String getPurchasePaymentRefNo() {
		return purchasePaymentRefNo;
	}

	public void setPurchasePaymentRefNo(String purchasePaymentRefNo) {
		if (null != purchasePaymentRefNo) {
			this.purchasePaymentRefNo = purchasePaymentRefNo.trim();
		} else {
			this.purchasePaymentRefNo = null;
		}
	}

	public String getPurchasePaymentDateString() {
		return purchasePaymentDateString;
	}

	public void setPurchasePaymentDateString(String purchasePaymentDateString) {
		this.purchasePaymentDateString = purchasePaymentDateString;
	}

	public Date getPurchasePaymentDate() {
		return purchasePaymentDate;
	}

	public void setPurchasePaymentDate(Date purchasePaymentDate) {
		this.purchasePaymentDate = purchasePaymentDate;
		
		try {
			if(purchasePaymentDate != null) {
				setPurchasePaymentDateString(Helper.getStringFromDate(
					DateFormat.DB_DATE_FORMAT,purchasePaymentDate));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Long getPurSupplierId() {
		return purSupplierId;
	}

	public void setPurSupplierId(Long purSupplierId) {
		this.purSupplierId = purSupplierId;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Double getTotalPayAmount() {
		return totalPayAmount;
	}

	public void setTotalPayAmount(Double totalPayAmount) {
		this.totalPayAmount = totalPayAmount;
	}

	public Float getTotalDiscountPer() {
		return totalDiscountPer;
	}

	public void setTotalDiscountPer(Float totalDiscountPer) {
		this.totalDiscountPer = totalDiscountPer;
	}

	public Double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public Double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}

	public Character getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(Character paymentMode) {
		this.paymentMode = paymentMode;
	}

	public Long getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(Long paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getChequeNo() {
		return chequeNo;
	}

	public void setChequeNo(String chequeNo) {
		this.chequeNo = chequeNo;
	}

	public String getChequeDateString() {
		return chequeDateString;
	}

	public void setChequeDateString(String chequeDateString) {
		this.chequeDateString = chequeDateString;
	}

	public Date getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
		
		try {
			if(chequeDate != null) {
				setChequeDateString(Helper.getStringFromDate(
					DateFormat.DB_DATE_FORMAT,chequeDate));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}
	
	public PurchasePaymentHdr() {
		super();
	}

	public SortedSet<PurchasePaymentDetail> getPurchasePaymentDetailList() {
		return purPayDtlList;
	}

	public void setPurchasePaymentDetailList(
			SortedSet<PurchasePaymentDetail> purPayDtlList) {
		if (null != purPayDtlList) {
			this.purPayDtlList = purPayDtlList;
		} else {
			this.purPayDtlList = null;
		}
	}

	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}

	public Supplier getSupplierObj() {
		return supplierObj;
	}

	public void setSupplierObj(Supplier supplierObj) {
		this.supplierObj = supplierObj;
	}

	public Long getFinancialYearId() {
		return financialYearId;
	}

	public void setFinancialYearId(Long financialYearId) {
		if (null != financialYearId) {
			this.financialYearId = financialYearId;
		} else {
			this.financialYearId = null;
		}
	}

	public Character getTrackingStatus() {
		return trackingStatus;
	}

	public void setTrackingStatus(Character trackingStatus) {
		if (null != trackingStatus) {
			this.trackingStatus = trackingStatus;
		} else {
			this.trackingStatus = null;
		}
	}

	public Integer getNoOfItem() {
		return noOfItem;
	}

	public void setNoOfItem(Integer noOfItem) {
		if (null != noOfItem) {
			this.noOfItem = noOfItem;
		} else {
			this.noOfItem = null;
		}
	}

	public Long getBranchId() {
		return branchId;
	}

	public void setBranchId(Long branchId) {
		if (null != branchId) {
			this.branchId = branchId;
		} else {
			this.branchId = null;
		}
	}

	public BranchMaster getBranchObj() {
		return branchObj;
	}

	public void setBranchObj(BranchMaster branchObj) {
		if (null != branchObj) {
			this.branchObj = branchObj;
		} else {
			this.branchObj = null;
		}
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

	public Date getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}

	public Double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(Double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public SortedSet<PurchasePaymentDetail> getPurPayDtlList() {
		return purPayDtlList;
	}

	public void setPurPayDtlList(SortedSet<PurchasePaymentDetail> purPayDtlList) {
		this.purPayDtlList = purPayDtlList;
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

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

    
}
