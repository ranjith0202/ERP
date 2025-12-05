package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;
import java.util.SortedSet;
/**
 * 
 * @author Ranjith
 *
 */
public class PurchaseOrderHdr implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Long poId;
	private String poNo;
	private Date poDate;
	private String poDateStr;
	private Character poType;
	private Long supplierId;
	private Integer noItems;
	private Double totalQty;
	private Double totalAmount;
	private Long billingId;
	private Long shippingId;
	private String supplierRef;
	private String dispatchMode;
	private String otherRef;
	private String paymentTerms;
	private String poDistination;
	private String deliveryTerms;
	private Long branchId;
	private Long finYearId;
	private Integer poStatus;
	
	private Double totBasic;
	private Double totCst;
	private Double totExceisDuty;
	private Double totVat;
	private Double totVat2;
	private Double totFreightAmt;
	private Double totFreightCalc;
	private Double roundOf;
	private Double subTotal;
	
	private Integer vatType;
	private Integer cstType;
	
	private Double totDiscAmt;
	/*private Integer approvedBy;
	private Date approvedTime;*/
	private Long companyId;
	
	protected FinYear finYrObj;
	protected BranchMaster branchObj;
	protected BranchMaster billingObj;
	protected Company compObj;
	protected StockArea shipObj;
	protected Supplier suppObj;
	
	protected RecordModifier recordModifier;
	
	private SortedSet<PurchaseOrderDtl> purchaseOrderDtlList;
	
	private SortedSet<PurchaseOrderTax> poTaxDtlList;
	
	public SortedSet<PurchaseOrderTax> getPoTaxDtlList() {
		return poTaxDtlList;
	}
	public void setPoTaxDtlList(SortedSet<PurchaseOrderTax> poTaxDtlList) {
		this.poTaxDtlList = poTaxDtlList;
	}
	
	public Long getPoId() {
		return poId;
	}
	public void setPoId(Long poId) {
		this.poId = poId;
	}
	public String getPoNo() {
		return poNo;
	}
	public void setPoNo(String poNo) {
		this.poNo = poNo;
	}
	public Date getPoDate() {
		return poDate;
	}
	public void setPoDate(Date poDate) {
		this.poDate = poDate;
	}
	public Long getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}
	public Integer getNoItems() {
		return noItems;
	}
	public void setNoItems(Integer noItems) {
		this.noItems = noItems;
	}
	public Double getTotalQty() {
		return totalQty;
	}
	public void setTotalQty(Double totalQty) {
		this.totalQty = totalQty;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Long getBillingId() {
		return billingId;
	}
	public void setBillingId(Long billingId) {
		this.billingId = billingId;
	}
	public Long getShippingId() {
		return shippingId;
	}
	public void setShippingId(Long shippingId) {
		this.shippingId = shippingId;
	}
	public String getSupplierRef() {
		return supplierRef;
	}
	public void setSupplierRef(String supplierRef) {
		this.supplierRef = supplierRef;
	}
	public String getDispatchMode() {
		return dispatchMode;
	}
	public void setDispatchMode(String dispatchMode) {
		this.dispatchMode = dispatchMode;
	}
	public String getOtherRef() {
		return otherRef;
	}
	public void setOtherRef(String otherRef) {
		this.otherRef = otherRef;
	}
	public String getPaymentTerms() {
		return paymentTerms;
	}
	public void setPaymentTerms(String paymentTerms) {
		this.paymentTerms = paymentTerms;
	}
	public String getPoDistination() {
		return poDistination;
	}
	public void setPoDistination(String poDistination) {
		this.poDistination = poDistination;
	}
	public String getDeliveryTerms() {
		return deliveryTerms;
	}
	public void setDeliveryTerms(String deliveryTerms) {
		this.deliveryTerms = deliveryTerms;
	}
	public Long getBranchId() {
		return branchId;
	}
	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}
	public Long getFinYearId() {
		return finYearId;
	}
	public void setFinYearId(Long finYearId) {
		this.finYearId = finYearId;
	}
	public Integer getPoStatus() {
		return poStatus;
	}
	public void setPoStatus(Integer poStatus) {
		this.poStatus = poStatus;
	}
	
	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}
	public RecordModifier getRecordModifier() {
		return recordModifier;
	}
	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}
	public String getPoDateStr() {
		return poDateStr;
	}
	public void setPoDateStr(String poDateStr) {
		this.poDateStr = poDateStr;
	}
	public Character getPoType() {
		return poType;
	}
	public void setPoType(Character poType) {
		this.poType = poType;
	}
	public SortedSet<PurchaseOrderDtl> getPurchaseOrderDtlList() {
		return purchaseOrderDtlList;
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
	public StockArea getShipObj() {
		return shipObj;
	}
	public void setShipObj(StockArea shipObj) {
		this.shipObj = shipObj;
	}
	public Supplier getSuppObj() {
		return suppObj;
	}
	public void setSuppObj(Supplier suppObj) {
		this.suppObj = suppObj;
	}
	public BranchMaster getBillingObj() {
		return billingObj;
	}
	public void setBillingObj(BranchMaster billingObj) {
		this.billingObj = billingObj;
	}
	public void setPurchaseOrderDtlList(
			SortedSet<PurchaseOrderDtl> purchaseOrderDtlList) {
		this.purchaseOrderDtlList = purchaseOrderDtlList;
	}
	
	public Double getTotBasic() {
		return totBasic;
	}
	public void setTotBasic(Double totBasic) {
		this.totBasic = totBasic;
	}
	public Double getTotCst() {
		return totCst;
	}
	public void setTotCst(Double totCst) {
		this.totCst = totCst;
	}
	public Double getTotExceisDuty() {
		return totExceisDuty;
	}
	public void setTotExceisDuty(Double totExceisDuty) {
		this.totExceisDuty = totExceisDuty;
	}
	public Double getTotVat() {
		return totVat;
	}
	public void setTotVat(Double totVat) {
		this.totVat = totVat;
	}
	public Double getTotFreightAmt() {
		return totFreightAmt;
	}
	public void setTotFreightAmt(Double totFreightAmt) {
		this.totFreightAmt = totFreightAmt;
	}
	public Double getTotFreightCalc() {
		return totFreightCalc;
	}
	public void setTotFreightCalc(Double totFreightCalc) {
		this.totFreightCalc = totFreightCalc;
	}
	public Double getRoundOf() {
		return roundOf;
	}
	public void setRoundOf(Double roundOf) {
		this.roundOf = roundOf;
	}
	public Double getSubTotal() {
		return subTotal;
	}
	public void setSubTotal(Double subTotal) {
		this.subTotal = subTotal;
	}
	public Double getTotVat2() {
		return totVat2;
	}
	public void setTotVat2(Double totVat2) {
		this.totVat2 = totVat2;
	}
	
	public Double getTotDiscAmt() {
		return totDiscAmt;
	}
	public void setTotDiscAmt(Double totDiscAmt) {
		this.totDiscAmt = totDiscAmt;
	}
	public Integer getVatType() {
		return vatType;
	}
	public void setVatType(Integer vatType) {
		this.vatType = vatType;
	}
	public Integer getCstType() {
		return cstType;
	}
	public void setCstType(Integer cstType) {
		this.cstType = cstType;
	}
	
	
}