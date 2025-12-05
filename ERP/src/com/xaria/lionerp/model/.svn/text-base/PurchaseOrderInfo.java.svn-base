package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;
import java.util.SortedSet;
/**
 * 
 * @author Ranjith
 *
 */
public class PurchaseOrderInfo implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Long poId;
	private String poNo;
	private Long supplierId;
	private Date fromDate;
	private Date toDate;
	private String fromDateStr;
	private String toDateStr;
	private String poDateStr;
	private Date poDate;
	private String poType;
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
	private Integer approvedBy;
	private Date approvedTime;
	private Long companyId;
	
	protected FinYear finYrObj;
	protected BranchMaster branchObj;
	protected BranchMaster billingObj;
	protected Company compObj;
	protected StockArea shipObj;
	protected Supplier suppObj;
	
	private Character approver;
	private String supplierName;
	private String billingTo;
	private String shippingTo;
	
	private Long poDtlid;
	private Long poHdrId;
	private Long poItemId;
	private String poItemName;
	private String poItemCode;
	private Double poReqQty;
	private Double poOrderQty;
	private Date dueDt;
	private String dueDtStr;
	private Double poItemRate;
	private Long poItemUom;
	private Double poItemAmount;
	private Double poReceivedQty;
	private Character poCurrentStatus;
	private Character poDtlStatus;
	private Long prDtlId;
	private Long prHdrId;
	private String prNo;
	private String poItemUomName;
	private String methodType;
	private String type;
	private String poTypeName;
	private Double totBasic;
	private Double totCst;
	private Double totExceisDuty;
	private Double totVat;
	private Double totFreightAmt;
	private Double totFreightCalc;
	private Double roundOf;
	private Double subTotal;
	
	private Character isApproved='N';
	private Long depositId;
	
	protected Item itemObj;
	//To Get Uom Name
	protected Uom uomObj;
	
	protected RecordModifier recordModifier;
	
	private SortedSet<PurchaseOrderDtl> purchaseOrderDtlList;
	
	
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
	public Date getFromDate() {
		return fromDate;
	}
	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}
	public Date getToDate() {
		return toDate;
	}
	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}
	public String getFromDateStr() {
		return fromDateStr;
	}
	public void setFromDateStr(String fromDateStr) {
		this.fromDateStr = fromDateStr;
	}
	public String getToDateStr() {
		return toDateStr;
	}
	public void setToDateStr(String toDateStr) {
		this.toDateStr = toDateStr;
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
	public Integer getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(Integer approvedBy) {
		this.approvedBy = approvedBy;
	}
	public Date getApprovedTime() {
		return approvedTime;
	}
	public void setApprovedTime(Date approvedTime) {
		this.approvedTime = approvedTime;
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
	public SortedSet<PurchaseOrderDtl> getPurchaseOrderDtlList() {
		return purchaseOrderDtlList;
	}
	
	public String getPoType() {
		return poType;
	}
	public void setPoType(String poType) {
		this.poType = poType;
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
	public Character getApprover() {
		return approver;
	}
	public void setApprover(Character approver) {
		this.approver = approver;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public String getBillingTo() {
		return billingTo;
	}
	public void setBillingTo(String billingTo) {
		this.billingTo = billingTo;
	}
	public String getShippingTo() {
		return shippingTo;
	}
	public void setShippingTo(String shippingTo) {
		this.shippingTo = shippingTo;
	}
	public Long getPoDtlid() {
		return poDtlid;
	}
	public void setPoDtlid(Long poDtlid) {
		this.poDtlid = poDtlid;
	}
	public Long getPoHdrId() {
		return poHdrId;
	}
	public void setPoHdrId(Long poHdrId) {
		this.poHdrId = poHdrId;
	}
	public Long getPoItemId() {
		return poItemId;
	}
	public void setPoItemId(Long poItemId) {
		this.poItemId = poItemId;
	}
	public String getPoItemName() {
		return poItemName;
	}
	public void setPoItemName(String poItemName) {
		this.poItemName = poItemName;
	}
	public String getPoItemCode() {
		return poItemCode;
	}
	public void setPoItemCode(String poItemCode) {
		this.poItemCode = poItemCode;
	}
	public Double getPoReqQty() {
		return poReqQty;
	}
	public void setPoReqQty(Double poReqQty) {
		this.poReqQty = poReqQty;
	}
	public Double getPoOrderQty() {
		return poOrderQty;
	}
	public void setPoOrderQty(Double poOrderQty) {
		this.poOrderQty = poOrderQty;
	}
	public Date getDueDt() {
		return dueDt;
	}
	public void setDueDt(Date dueDt) {
		this.dueDt = dueDt;
	}
	public String getDueDtStr() {
		return dueDtStr;
	}
	public void setDueDtStr(String dueDtStr) {
		this.dueDtStr = dueDtStr;
	}
	public Double getPoItemRate() {
		return poItemRate;
	}
	public void setPoItemRate(Double poItemRate) {
		this.poItemRate = poItemRate;
	}
	public Long getPoItemUom() {
		return poItemUom;
	}
	public void setPoItemUom(Long poItemUom) {
		this.poItemUom = poItemUom;
	}
	public Double getPoItemAmount() {
		return poItemAmount;
	}
	public void setPoItemAmount(Double poItemAmount) {
		this.poItemAmount = poItemAmount;
	}
	public Double getPoReceivedQty() {
		return poReceivedQty;
	}
	public void setPoReceivedQty(Double poReceivedQty) {
		this.poReceivedQty = poReceivedQty;
	}
	public Character getPoCurrentStatus() {
		return poCurrentStatus;
	}
	public void setPoCurrentStatus(Character poCurrentStatus) {
		this.poCurrentStatus = poCurrentStatus;
	}
	public Long getPrDtlId() {
		return prDtlId;
	}
	public void setPrDtlId(Long prDtlId) {
		this.prDtlId = prDtlId;
	}
	public Long getPrHdrId() {
		return prHdrId;
	}
	public void setPrHdrId(Long prHdrId) {
		this.prHdrId = prHdrId;
	}
	public String getPrNo() {
		return prNo;
	}
	public void setPrNo(String prNo) {
		this.prNo = prNo;
	}
	public Item getItemObj() {
		return itemObj;
	}
	public void setItemObj(Item itemObj) {
		this.itemObj = itemObj;
	}
	public Uom getUomObj() {
		return uomObj;
	}
	public void setUomObj(Uom uomObj) {
		this.uomObj = uomObj;
	}
	public Character getPoDtlStatus() {
		return poDtlStatus;
	}
	public void setPoDtlStatus(Character poDtlStatus) {
		this.poDtlStatus = poDtlStatus;
	}
	public String getPoItemUomName() {
		return poItemUomName;
	}
	public void setPoItemUomName(String poItemUomName) {
		this.poItemUomName = poItemUomName;
	}
	public String getMethodType() {
		return methodType;
	}
	public void setMethodType(String methodType) {
		this.methodType = methodType;
	}
	public Character getIsApproved() {
		return isApproved;
	}
	public void setIsApproved(Character isApproved) {
		this.isApproved = isApproved;
	}
	public Long getDepositId() {
		return depositId;
	}
	public void setDepositId(Long depositId) {
		this.depositId = depositId;
	}
	public Date getPoDate() {
		return poDate;
	}
	public void setPoDate(Date poDate) {
		this.poDate = poDate;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getPoTypeName() {
		return poTypeName;
	}
	public void setPoTypeName(String poTypeName) {
		this.poTypeName = poTypeName;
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
}