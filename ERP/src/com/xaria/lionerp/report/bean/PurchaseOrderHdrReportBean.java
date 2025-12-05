package com.xaria.lionerp.report.bean;

import java.io.Serializable;
import java.util.List;



/**
 * 
 * @author Prabhu
 *
 */

public class PurchaseOrderHdrReportBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private Long poId;
	
	private String branchName;
	private String branchAddress;
	private String supplierName;
	private String supplierAddress;
	private String poDateStr;
	private String po;
	private String poNo;
	private String supRefNo;
	private String termOfPayment;
	private String otherRef;
	private String despetchTrough;
	private String destination;
	private String despatchTo;
	private String despatchAddress;
	private String termsOfDelivery;
	
	private String totExceiseDuty;
	private String totCst;
	private String totVat;
	private Double totAmount;
	private Integer noOfItems;
	private String totFreightAmt;
	private Double totFreightCalc;
	private String totCstt;
	private String roundOf;
	private String subTotal;
	private String totVat2;
	private String totDiscAmt;
	
	protected PurchaseOrderDtlReportBean pohdrObj;
	List<PurchaseOrderDtlReportBean> poDtlList;
	
	public Long getPoId() {
		return poId;
	}

	public void setPoId(Long poId) {
		this.poId = poId;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getBranchAddress() {
		return branchAddress;
	}

	public void setBranchAddress(String branchAddress) {
		this.branchAddress = branchAddress;
	}

	

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getSupplierAddress() {
		return supplierAddress;
	}

	public void setSupplierAddress(String supplierAddress) {
		this.supplierAddress = supplierAddress;
	}

	

	public String getPo() {
		return po;
	}

	public void setPo(String po) {
		this.po = po;
	}

	public String getPoDateStr() {
		return poDateStr;
	}

	public void setPoDateStr(String poDateStr) {
		this.poDateStr = poDateStr;
	}

	public String getPoNo() {
		return poNo;
	}

	public void setPoNo(String poNo) {
		this.poNo = poNo;
	}

	public String getSupRefNo() {
		return supRefNo;
	}

	public void setSupRefNo(String supRefNo) {
		this.supRefNo = supRefNo;
	}

	public String getTermOfPayment() {
		return termOfPayment;
	}

	public void setTermOfPayment(String termOfPayment) {
		this.termOfPayment = termOfPayment;
	}

	public String getOtherRef() {
		return otherRef;
	}

	public void setOtherRef(String otherRef) {
		this.otherRef = otherRef;
	}

	public String getDespetchTrough() {
		return despetchTrough;
	}

	public void setDespetchTrough(String despetchTrough) {
		this.despetchTrough = despetchTrough;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public String getDespatchTo() {
		return despatchTo;
	}

	public void setDespatchTo(String despatchTo) {
		this.despatchTo = despatchTo;
	}

	public String getTermsOfDelivery() {
		return termsOfDelivery;
	}

	public void setTermsOfDelivery(String termsOfDelivery) {
		this.termsOfDelivery = termsOfDelivery;
	}
	
	


	public String getDespatchAddress() {
		return despatchAddress;
	}

	public void setDespatchAddress(String despatchAddress) {
		this.despatchAddress = despatchAddress;
	}

	public PurchaseOrderDtlReportBean getPohdrObj() {
		return pohdrObj;
	}

	public void setPohdrObj(PurchaseOrderDtlReportBean pohdrObj) {
		this.pohdrObj = pohdrObj;
	}

	public List<PurchaseOrderDtlReportBean> getPoDtlList() {
		return poDtlList;
	}

	public void setPoDtlList(List<PurchaseOrderDtlReportBean> poDtlList) {
		this.poDtlList = poDtlList;
	}

	public String getTotCst() {
		return totCst;
	}

	public void setTotCst(String totCst) {
		this.totCst = totCst;
	}

	public String getTotVat() {
		return totVat;
	}

	public void setTotVat(String totVat) {
		this.totVat = totVat;
	}

	public Double getTotAmount() {
		return totAmount;
	}

	public void setTotAmount(Double totAmount) {
		this.totAmount = totAmount;
	}

	public Integer getNoOfItems() {
		return noOfItems;
	}

	public void setNoOfItems(Integer noOfItems) {
		this.noOfItems = noOfItems;
	}

	public Double getTotFreightCalc() {
		return totFreightCalc;
	}

	public void setTotFreightCalc(Double totFreightCalc) {
		this.totFreightCalc = totFreightCalc;
	}

	public String getTotCstt() {
		return totCstt;
	}

	public void setTotCstt(String totCstt) {
		this.totCstt = totCstt;
	}

	public String getTotExceiseDuty() {
		return totExceiseDuty;
	}

	public void setTotExceiseDuty(String totExceiseDuty) {
		this.totExceiseDuty = totExceiseDuty;
	}

	public String getTotFreightAmt() {
		return totFreightAmt;
	}

	public void setTotFreightAmt(String totFreightAmt) {
		this.totFreightAmt = totFreightAmt;
	}

	public String getRoundOf() {
		return roundOf;
	}

	public void setRoundOf(String roundOf) {
		this.roundOf = roundOf;
	}

	public String getSubTotal() {
		return subTotal;
	}

	public void setSubTotal(String subTotal) {
		this.subTotal = subTotal;
	}

	public String getTotVat2() {
		return totVat2;
	}

	public void setTotVat2(String totVat2) {
		this.totVat2 = totVat2;
	}

	public String getTotDiscAmt() {
		return totDiscAmt;
	}

	public void setTotDiscAmt(String totDiscAmt) {
		this.totDiscAmt = totDiscAmt;
	}
	
}
