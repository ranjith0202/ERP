package com.xaria.finx.bo;

import java.util.List;

import com.xaria.finx.bean.RightsBean;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.NewLabelValue;
import com.xaria.finx.model.ApplicationKeys;
import com.xaria.finx.model.ApplicationParameter;
import com.xaria.finx.model.Branch;
import com.xaria.finx.model.UserMaster;
import com.xaria.lionerp.common.ItemEntry;
import com.xaria.lionerp.model.GrnHdr;
import com.xaria.lionerp.model.TaxGroup;
import com.xaria.lionerp.model.TaxMaster;

public interface MasterBO {
 
	public List<ApplicationKeys> insertApplicationKeys() throws Exception;	
	public List<ApplicationParameter> getAppParams() throws Exception;	
	public List<LabelValue> getScreenList(long moduleId) throws Exception;
	public List<RightsBean>  getRightsDetails(Long userId) throws Exception;
	//public List<LabelValue> getBnkBranchList() throws Exception;
	public List<LabelValue> getBankList() throws Exception;
	public List<LabelValue> getDepartmentList() throws Exception;
	public List<LabelValue> getBranchList() throws Exception;
	public List<LabelValue> getBranchListDB() throws Exception;
	public List<LabelValue> getchequeBranchList() throws Exception;
	public List<NewLabelValue> getScreenListNewLabelBean() throws Exception; 
	public List<LabelValue> getStaffRoleList() throws Exception;
	public List<LabelValue> getLockerNameList(Long branchId) throws Exception;
	public List<LabelValue> getLockerTypeList(Long branchId,Long lockerNameId) throws Exception;
	public List<LabelValue> getLockerTypeListNew(Long branchId) throws Exception;
	public List<LabelValue> getRelationshipList() throws Exception;
	public List<LabelValue> getRelationshipListDB() throws Exception;	
	public List<LabelValue> getChequeTransHdrList() throws Exception;
	public List<LabelValue> getAccountGroupList() throws Exception;
	public List<LabelValue> getTransTypeDtlList() throws Exception;
	public boolean isMonthlyProcessed(String procCode,int payMode,Long monthYearId) throws Exception;
	public List<LabelValue> getBranchAcHead(Long branchId) throws Exception;
	public List<LabelValue> getFinYrList() throws Exception ;
	public List<LabelValue> getCrtFinYrList(Long finYearId) throws Exception ;
	public UserMaster getUserMaster(Long userId) throws Exception;
	public Branch getBranchMaster(Long branchId) throws Exception;
	//public List<LabelValue> getMonthList()throws Exception;
	//public List<LabelValue> getDesignationList()throws Exception;
	public List<LabelValue> getLedgerName()throws Exception;
	public List<LabelValue> getBranchAccHoldBank(Long branchId) throws Exception;
	public List<LabelValue> getBankBranch(Long bankBrnId) throws Exception;
	public List<LabelValue> getDividentDateList();
	
	
	//Lion ERP
	public List<LabelValue> getCountryList()throws Exception;
	public List<ItemEntry> getItemGroupList(long parentGroupId,long companyId) throws Exception;	
	public List<LabelValue> getStateList()throws Exception;
	public List<LabelValue> getCurrencyList()throws Exception;
	public List<LabelValue> stockAreaList(Long companyID) throws Exception;
	public List<LabelValue> itemGroupList(Long companyID) throws Exception;
	public List<LabelValue> getUomList() throws Exception;
	public List<LabelValue> getSupplierList() throws Exception;
	public List<LabelValue> getBranList()throws Exception;

	public  List<ItemEntry> getItemEntryItemList(long itemGroupId,long status,long companyId) throws Exception;
	public  List<ItemEntry> getItemEntryItemGroupByCode(String itemCode,long companyId) throws Exception;
	public  List<LabelValue> getCurStateList(Long stateId) throws Exception;
	
	public List<LabelValue> getCompanyList()throws Exception;
	public List<LabelValue> getCompanyBhList(Long branchId) throws Exception;
	public List<LabelValue> getTransporterList() throws Exception;
	public  List<GrnHdr> getpoList(Long supplierId) throws Exception;
	public  List<ItemEntry> getItemMasterList(long itemGroupId,long status,long companyId) throws Exception;
	public  List<LabelValue> getCityList(Long stateId) throws Exception;
	public List<LabelValue> getDetuctionList()throws Exception;
	public List<TaxMaster> getTaxMasterList()throws Exception;
	public List<TaxGroup> getTaxGroupList()throws Exception;
	public List<LabelValue> getTaxMasterListByTaxGroup(Long taxGroupId)throws Exception;
	public List<LabelValue> getSubGroupList(Long parentGroupId);
}
