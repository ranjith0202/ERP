package com.xaria.lionerp.model;

import java.io.Serializable;
import java.sql.Date;
import java.util.SortedSet;

/**
 * 
 * @author Ranjith
 * 
 */
public class GrnHdr implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long grnId;
	private String grnNo;
	private Date grnDate;
	private String grnDateStr;
	private Long supplierId;
	private String invNo;
	private Date invDate;
	private String invDateStr;
	private String dcNo;
	private Date dcDate;
	private String dcDateStr;
	private Long transportId;
	private String vechicleNo;
	private String receivedBy;
	private String receivedTime;
	private String remarks;
	private Long noItems;
	private Double totalQty;
	private Long branchId;
	private Long finYearId;
	private Integer grnStatus;
	private String inspectedby;
	private String inspectedtime;
	private Long companyId;
	private String grnType;
	
	/*To save */
	protected FinYear finYrObj;
	protected BranchMaster branchObj;
	protected Company compObj;
	protected Supplier suppObj;
	protected Transporter transObj;
	
	/* purchase objects */
	private String poNo;
	private Long poItemId ;
	private Long poId ;
	private String itemCode;
	private String itemName;
	private Uom uomObj;
	private Double orderQty;
	private Long shippingId;
	
	protected RecordModifier recordModifier;
	
	// jsp purpose variables
	private SortedSet<GrnDtl> grnDtlList;

	public GrnHdr(Long poId,String poNo,Long itemID, String itemCode, String itemName,
			Uom uomObj,Double orderQty,Long shippingId) {
		this.poId=poId;
		this.poNo = poNo;
		this.poItemId=itemID;
		this.itemCode = itemCode;
		this.itemName = itemName;
		this.uomObj = uomObj;
		this.orderQty = orderQty;
		this.shippingId = shippingId;
	}
	
	public Transporter getTransObj() {
		return transObj;
	}

	public void setTransObj(Transporter transObj) {
		this.transObj = transObj;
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

	public GrnHdr() {
		super();
	}

	public SortedSet<GrnDtl> getGrnDtlList() {
		return grnDtlList;
	}

	public void setGrnDtlList(SortedSet<GrnDtl> grnDtlList) {
		this.grnDtlList = grnDtlList;
	}

	public Long getGrnId() {
		return grnId;
	}

	public void setGrnId(Long grnId) {
		this.grnId = grnId;
	}

	public String getGrnNo() {
		return grnNo;
	}

	public void setGrnNo(String grnNo) {
		this.grnNo = grnNo;
	}

	public Date getGrnDate() {
		return grnDate;
	}

	public void setGrnDate(Date grnDate) {
		this.grnDate = grnDate;
	}

	public String getGrnDateStr() {
		return grnDateStr;
	}

	public void setGrnDateStr(String grnDateStr) {
		this.grnDateStr = grnDateStr;
	}

	public Long getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}

	public String getInvNo() {
		return invNo;
	}

	public void setInvNo(String invNo) {
		this.invNo = invNo;
	}

	public Date getInvDate() {
		return invDate;
	}

	public void setInvDate(Date invDate) {
		this.invDate = invDate;
	}

	public String getInvDateStr() {
		return invDateStr;
	}

	public void setInvDateStr(String invDateStr) {
		this.invDateStr = invDateStr;
	}

	public String getDcNo() {
		return dcNo;
	}

	public void setDcNo(String dcNo) {
		this.dcNo = dcNo;
	}

	public Date getDcDate() {
		return dcDate;
	}

	public void setDcDate(Date dcDate) {
		this.dcDate = dcDate;
	}

	public String getDcDateStr() {
		return dcDateStr;
	}

	public void setDcDateStr(String dcDateStr) {
		this.dcDateStr = dcDateStr;
	}

	public Long getTransportId() {
		return transportId;
	}

	public void setTransportId(Long transportId) {
		this.transportId = transportId;
	}

	public String getVechicleNo() {
		return vechicleNo;
	}

	public void setVechicleNo(String vechicleNo) {
		this.vechicleNo = vechicleNo;
	}

	public String getReceivedBy() {
		return receivedBy;
	}

	public void setReceivedBy(String receivedBy) {
		this.receivedBy = receivedBy;
	}

	public String getReceivedTime() {
		return receivedTime;
	}

	public void setReceivedTime(String receivedTime) {
		this.receivedTime = receivedTime;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Long getNoItems() {
		return noItems;
	}

	public void setNoItems(Long noItems) {
		this.noItems = noItems;
	}

	public Double getTotalQty() {
		return totalQty;
	}

	public void setTotalQty(Double totalQty) {
		this.totalQty = totalQty;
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

	public Integer getGrnStatus() {
		return grnStatus;
	}

	public void setGrnStatus(Integer grnStatus) {
		this.grnStatus = grnStatus;
	}
	
	public String getInspectedby() {
		return inspectedby;
	}

	public void setInspectedby(String inspectedby) {
		this.inspectedby = inspectedby;
	}

	public String getInspectedtime() {
		return inspectedtime;
	}

	public void setInspectedtime(String inspectedtime) {
		this.inspectedtime = inspectedtime;
	}

	public java.lang.Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(java.lang.Long companyId) {
		this.companyId = companyId;
	}

	public RecordModifier getRecordModifier() {
		return recordModifier;
	}

	public void setRecordModifier(RecordModifier recordModifier) {
		this.recordModifier = recordModifier;
	}

	public String getPoNo() {
		return poNo;
	}

	public void setPoNo(String poNo) {
		this.poNo = poNo;
	}

	public String getItemCode() {
		return itemCode;
	}

	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public Uom getUomObj() {
		return uomObj;
	}

	public void setUomObj(Uom uomObj) {
		this.uomObj = uomObj;
	}

	public Double getOrderQty() {
		return orderQty;
	}

	public void setOrderQty(Double orderQty) {
		this.orderQty = orderQty;
	}
	public Long getShippingId() {
		return shippingId;
	}

	public void setShippingId(Long shippingId) {
		this.shippingId = shippingId;
	}

	public Long getPoItemId() {
		return poItemId;
	}

	public void setPoItemId(Long poItemId) {
		this.poItemId = poItemId;
	}

	public Long getPoId() {
		return poId;
	}

	public void setPoId(Long poId) {
		this.poId = poId;
	}

	public String getGrnType() {
		return grnType;
	}

	public void setGrnType(String grnType) {
		this.grnType = grnType;
	}
	
	

}