package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.Date;
import java.util.SortedSet;
import java.util.TreeSet;

import com.xaria.finx.util.Helper;






/**
 * 
 * @author Vijay
 * 
 * 
 */
public class PurchaseReqHdr implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long prId;
	private String prNo;
	private Date prDate;
	private String prDateStr;
	private Long prDeptId;
	private String prRemarks;
	private Integer noItems;
	private Double totalQty;
	private Long approvedBy;
	private Date approvedTime;
	private String approvedByStr;
	private String approvedTimeStr;
	private Long companyId;
	private Long branchId;
	private Character prStatus;
	private Character poStatus;
	private Long finYearId;
	private Boolean isPoRaised;
	private Double totalOrderedQty;
	
	private BranchMaster branchObj;
	private Company companyObj;
	private FinYear finYrObj;
	private Department deptObj;
	private PurchaseReqDtl PurchaseReqDtlObj;
	
	//jsp purpose
	
	
	
	protected RecordModifier recordModifier;
	
	private SortedSet<PurchaseReqDtl> purchaseReqDtlList;
	private SortedSet<PurchaseReqDtl> pRDtlForPO = null;
	
	
	
	
	public SortedSet<PurchaseReqDtl> getPRDtlForPO() {
		
		if(purchaseReqDtlList != null) {			
			pRDtlForPO = new TreeSet<PurchaseReqDtl>();
			
			for (PurchaseReqDtl poDetail : purchaseReqDtlList) {
				
				if(poDetail.getPrItemStatus().equals('N')) {
					pRDtlForPO.add(poDetail);
				}				
			}			
		} else {
			pRDtlForPO = new TreeSet<PurchaseReqDtl>();
		}
	
		return pRDtlForPO;
	}

	public void setPRDtlForPO(SortedSet<PurchaseReqDtl> dtlForPO) {
		pRDtlForPO = dtlForPO;
	}

	public PurchaseReqDtl getPurchaseReqDtlObj() {
		return PurchaseReqDtlObj;
	}

	public void setPurchaseReqDtlObj(PurchaseReqDtl purchaseReqDtlObj) {
		PurchaseReqDtlObj = purchaseReqDtlObj;
	}

	public FinYear getFinYrObj() {
		return finYrObj;
	}

	public void setFinYrObj(FinYear finYrObj) {
		this.finYrObj = finYrObj;
	}

	public Department getDeptObj() {
		return deptObj;
	}

	public void setDeptObj(Department deptObj) {
		this.deptObj = deptObj;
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
	public Company getCompanyObj() {
		return companyObj;
	}

	public void setCompanyObj(Company companyObj) {
		this.companyObj = companyObj;
	}	



	public SortedSet<PurchaseReqDtl> getPurchaseReqDtlList() {
		return purchaseReqDtlList;
	}

	public void setPurchaseReqDtlList(SortedSet<PurchaseReqDtl> purchaseReqDtlList) {
		this.purchaseReqDtlList = purchaseReqDtlList;
	}

	public String getPrDateStr() {
		return prDateStr;
	}

	public void setPrDateStr(String prDateStr) {
		this.prDateStr = prDateStr;
	}

	public Long getPrId() {
		return prId;
	}

	public void setPrId(Long prId) {
		this.prId = prId;
	}

	public String getPrNo() {
		return prNo;
	}

	public void setPrNo(String prNo) {
		this.prNo = prNo;
	}

	

	public Date getPrDate() {
		return prDate;
	}

	public void setPrDate(Date prDate) {
		this.prDate = prDate;
	}

	public Date getApprovedTime() {
		return approvedTime;
	}

	public void setApprovedTime(Date approvedTime) {
		this.approvedTime = approvedTime;
	}

	

	public String getPrRemarks() {
		return prRemarks;
	}

	public void setPrRemarks(String prRemarks) {
		this.prRemarks = prRemarks;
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

	public Long getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(Long approvedBy) {
		this.approvedBy = approvedBy;
	}

	
	

	public Character getPrStatus() {
		return prStatus;
	}

	public void setPrStatus(Character prStatus) {
		this.prStatus = prStatus;
	}

	public Character getPoStatus() {
		return poStatus;
	}

	public void setPoStatus(Character poStatus) {
		this.poStatus = poStatus;
	}

	

	public Long getPrDeptId() {
		return prDeptId;
	}

	public void setPrDeptId(Long prDeptId) {
		this.prDeptId = prDeptId;
	}

	public Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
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

	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}

	
	public Boolean getIsPoRaised() {
		
		if(prId != null){
			if(poStatus.equals('Y')){
				isPoRaised = true;
			}else{
				isPoRaised = false;
			}
		}else{
			isPoRaised = false;
		}
		
		return isPoRaised;
	}
	public void setIsPoRaised(Boolean isPoRaised) {
		this.isPoRaised = isPoRaised;
	}

	public String getApprovedByStr() {
		if(null != approvedBy){
			try{
				Connection _Connection =  (Connection) Helper.getReportConnection();
				String[] userDetails = Helper.getUserDtls(_Connection, approvedBy);
				approvedByStr = userDetails[1];
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		return approvedByStr;
	}

	public void setApprovedByStr(String approvedByStr) {
		this.approvedByStr = approvedByStr;
	}

	public String getApprovedTimeStr() {
		
		if(null != approvedTime){
			try{
				approvedTimeStr = Helper.getUIFormatDate(approvedTime);
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		return approvedTimeStr;
	}

	public void setApprovedTimeStr(String approvedTimeStr) {
		this.approvedTimeStr = approvedTimeStr;
	}

	public Double getTotalOrderedQty() {
		return totalOrderedQty;
	}

	public void setTotalOrderedQty(Double totalOrderedQty) {
		this.totalOrderedQty = totalOrderedQty;
	}
	
	
	
	
}