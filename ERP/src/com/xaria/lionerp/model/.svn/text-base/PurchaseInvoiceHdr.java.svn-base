package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;
import java.util.SortedSet;
/**
 * 
 * @author Ranjith
 *
 */
public class PurchaseInvoiceHdr implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Long purInvId;
	private String purInvNo;
	private String refNo;
	private Date purInvDate;
	private String purInvDateStr;
	private Long supplierId;
	private Integer totalQty;
	private Integer totalItems;
	private Long grnId;
	private String  grnNo;
	private Double invoiceAmount;
	private Double totVatAmount;
	private Double totCstAmount;
	private Double totExdutyAmount;
	private Double netAmount;
	private Float roundOff;
	private Double finalAmount;
	private Long branchId;
	private Long companyId;
	private Long finYearId;
	private Integer deductApplicable;
	private Double totDeductAmt;
	private Double subTotal;
	private Integer status;
	private Double totDeductCalc;
	private Integer creditDays;
	private Character paymentMode;
	private Double paidAmt;
	private Character paymentStatus;
	private Float discountPer;
	private Double discountAmt;
	private Double totVatAmount2;
	private Long piCourierStatus;
	private Date courierDate;
	private String invoiceCopy;
	private String remarks;
	
	private SortedSet<PurchaseInvoiceDtl> PurchaseInvoiceDtlList;
	private SortedSet<PurchaseInvoiceDetuctDtl> PIDeductDtlList;
	
	protected GrnHdr grnObj;
	protected FinYear finYrObj;
	protected BranchMaster branchObj;
	protected Company compObj;
	protected Supplier suppObj;
	protected RecordModifier recordModifier;

	public Long getPurInvId() {
		return purInvId;
	}

	public void setPurInvId(Long purInvId) {
		this.purInvId = purInvId;
	}

	public String getPurInvNo() {
		return purInvNo;
	}

	public void setPurInvNo(String purInvNo) {
		this.purInvNo = purInvNo;
	}

	public Date getPurInvDate() {
		return purInvDate;
	}

	public void setPurInvDate(Date purInvDate) {
		this.purInvDate = purInvDate;
	}

	public Long getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}
	
	public Integer getTotalQty() {
		return totalQty;
	}

	public void setTotalQty(Integer totalQty) {
		this.totalQty = totalQty;
	}

	public Integer getTotalItems() {
		return totalItems;
	}

	public void setTotalItems(Integer totalItems) {
		this.totalItems = totalItems;
	}

	public Long getGrnId() {
		return grnId;
	}

	public void setGrnId(Long grnId) {
		this.grnId = grnId;
	}

	public Double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(Double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}
	
	public Double getTotVatAmount() {
		return totVatAmount;
	}

	public void setTotVatAmount(Double totVatAmount) {
		this.totVatAmount = totVatAmount;
	}

	public Double getTotCstAmount() {
		return totCstAmount;
	}

	public void setTotCstAmount(Double totCstAmount) {
		this.totCstAmount = totCstAmount;
	}

	public Double getTotExdutyAmount() {
		return totExdutyAmount;
	}

	public void setTotExdutyAmount(Double totExdutyAmount) {
		this.totExdutyAmount = totExdutyAmount;
	}

	public Double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(Double netAmount) {
		if(null !=netAmount){
			this.netAmount = netAmount;
		}else{
			this.netAmount = 0d;
		}
		
	}

	public Float getRoundOff() {
		return roundOff;
	}

	public void setRoundOff(Float roundOff) {
		this.roundOff = roundOff;
	}

	public Double getFinalAmount() {
		return finalAmount;
	}

	public void setFinalAmount(Double finalAmount) {
		this.finalAmount = finalAmount;
	}

	public Long getBranchId() {
		return branchId;
	}

	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}

	public Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}

	public Long getFinYearId() {
		return finYearId;
	}

	public void setFinYearId(Long finYearId) {
		this.finYearId = finYearId;
	}

	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}

	public SortedSet<PurchaseInvoiceDtl> getPurchaseInvoiceDtlList() {
		return PurchaseInvoiceDtlList;
	}

	public void setPurchaseInvoiceDtlList(
			SortedSet<PurchaseInvoiceDtl> purchaseInvoiceDtlList) {
		PurchaseInvoiceDtlList = purchaseInvoiceDtlList;
	}

	public String getPurInvDateStr() {
		return purInvDateStr;
	}

	public void setPurInvDateStr(String purInvDateStr) {
		this.purInvDateStr = purInvDateStr;
	}

	public String getGrnNo() {
		return grnNo;
	}

	public void setGrnNo(String grnNo) {
		this.grnNo = grnNo;
	}

	public Integer getDeductApplicable() {
		return deductApplicable;
	}

	public void setDeductApplicable(Integer deductApplicable) {
		this.deductApplicable = deductApplicable;
	}

	public SortedSet<PurchaseInvoiceDetuctDtl> getPIDeductDtlList() {
		return PIDeductDtlList;
	}

	public void setPIDeductDtlList(
			SortedSet<PurchaseInvoiceDetuctDtl> pIDeductDtlList) {
		PIDeductDtlList = pIDeductDtlList;
	}

	public Double getTotDeductAmt() {
		return totDeductAmt;
	}

	public void setTotDeductAmt(Double totDeductAmt) {
		this.totDeductAmt = totDeductAmt;
	}

	public Double getSubTotal() {
		return subTotal;
	}

	public void setSubTotal(Double subTotal) {
		this.subTotal = subTotal;
	}

	public FinYear getFinYrObj() {
		return finYrObj;
	}

	public void setFinYrObj(FinYear finYrObj) {
		this.finYrObj = finYrObj;
	}

	public BranchMaster getBranchObj() {
		return branchObj;
	}

	public void setBranchObj(BranchMaster branchObj) {
		this.branchObj = branchObj;
	}

	public Company getCompObj() {
		return compObj;
	}

	public void setCompObj(Company compObj) {
		this.compObj = compObj;
	}

	public Supplier getSuppObj() {
		return suppObj;
	}

	public void setSuppObj(Supplier suppObj) {
		this.suppObj = suppObj;
	}

	public GrnHdr getGrnObj() {
		return grnObj;
	}

	public void setGrnObj(GrnHdr grnObj) {
		this.grnObj = grnObj;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Double getTotDeductCalc() {
		return totDeductCalc;
	}

	public void setTotDeductCalc(Double totDeductCalc) {
		this.totDeductCalc = totDeductCalc;
	}

	public Integer getCreditDays() {
		return creditDays;
	}

	public void setCreditDays(Integer creditDays) {
		this.creditDays = creditDays;
	}

	public Character getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(Character paymentMode) {
		this.paymentMode = paymentMode;
	}

	public Double getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(Double paidAmt) {
		this.paidAmt = paidAmt;
	}

	public Character getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(Character paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public Float getDiscountPer() {
		return discountPer;
	}

	public void setDiscountPer(Float discountPer) {
		this.discountPer = discountPer;
	}

	public Double getDiscountAmt() {
		return discountAmt;
	}

	public void setDiscountAmt(Double discountAmt) {
		this.discountAmt = discountAmt;
	}

	public Double getTotVatAmount2() {
		return totVatAmount2;
	}

	public void setTotVatAmount2(Double totVatAmount2) {
		this.totVatAmount2 = totVatAmount2;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public Long getPiCourierStatus() {
		return piCourierStatus;
	}

	public void setPiCourierStatus(Long piCourierStatus) {
		this.piCourierStatus = piCourierStatus;
	}

	public Date getCourierDate() {
		return courierDate;
	}

	public void setCourierDate(Date courierDate) {
		this.courierDate = courierDate;
	}

	public String getInvoiceCopy() {
		return invoiceCopy;
	}

	public void setInvoiceCopy(String invoiceCopy) {
		this.invoiceCopy = invoiceCopy;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	
	

}