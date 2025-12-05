package com.xaria.finx.bo.impl;

import java.util.ArrayList;
import java.util.List;

import com.xaria.finx.bean.ReferenceData;
import com.xaria.finx.bean.RightsBean;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.NewLabelValue;
import com.xaria.finx.dao.MasterDAO;
import com.xaria.finx.model.ApplicationKeys;
import com.xaria.finx.model.ApplicationParameter;
import com.xaria.finx.model.Branch;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.util.ReferenceDataServices;
import com.xaria.lionerp.common.ItemEntry;
import com.xaria.lionerp.model.GrnHdr;
import com.xaria.lionerp.model.TaxGroup;
import com.xaria.lionerp.model.TaxMaster;

/**
 * 
 * @author Guna
 *
 */

public class MasterBOImpl extends BaseBO implements MasterBO {

	private MasterDAO masterDAO;

/*	public MasterDAO getMasterDAO()  throws Exception {
		return masterDAO;
	}

	public void setMasterDAO(MasterDAO masterDAO) throws Exception {
		this.masterDAO = masterDAO;
	}*/
	
	public MasterBOImpl(MasterDAO masterDAO) {
		this.masterDAO = masterDAO;
	}
	
	public List<ApplicationKeys> insertApplicationKeys() throws Exception {
		return masterDAO.insertApplicationKeys();
	}
	
	public List<ApplicationParameter> getAppParams() throws Exception { 
		return masterDAO.getAppParams();
	}
	public List<LabelValue> getScreenList(long moduleId) throws Exception {
		return masterDAO.getScreenList(moduleId);
	}
	public  List<RightsBean>  getRightsDetails(Long userId) throws Exception {  
		return  masterDAO.getRightsDetails(userId);   
	}
	
	/*public List<LabelValue> getBnkBranchList() throws Exception {
		return masterDAO.getBnkBranchList();
	}*/
	
	public List<LabelValue> getBankList() throws Exception {
		return masterDAO.getBankList();
	}
	public List<LabelValue> getBranchList() throws Exception {
		return masterDAO.getBranchList();
	}
	
	public List<LabelValue> getBranchListDB() throws Exception {
		return masterDAO.getBranchList();
	}
	
	public List<NewLabelValue> getScreenListNewLabelBean() throws Exception {
		return masterDAO.getScreenListNewLabelBean();
	}
	public List<LabelValue> getStaffRoleList() throws Exception {
		return masterDAO.getStaffRoleList();
	}
	public List<LabelValue> getLockerNameList(Long branchId) throws Exception {
		return masterDAO.getLockerNameList(branchId);
	}
	public boolean isMonthlyProcessed(String procCode,int payMode,Long monthYearId) throws Exception {
		return masterDAO.isMonthlyProcessed(procCode,payMode,monthYearId);
	}

	public List<LabelValue> getchequeBranchList() throws Exception {
		return masterDAO.getchequeBranchList();
	}	

	public List<LabelValue> getLockerTypeList(Long branchId,Long lockerNameId) throws Exception {
		return masterDAO.getLockerTypeList(branchId,lockerNameId);
	}
	
	public List<LabelValue> getLockerTypeListNew(Long branchId) throws Exception {
		return masterDAO.getLockerTypeListNew(branchId);
	}
	
	public List<LabelValue> getRelationshipListDB() throws Exception {
		return masterDAO.getRelationshipList();
	}
	
	public List<LabelValue> getRelationshipList() throws Exception {
		return new ArrayList<LabelValue>((List<LabelValue>) ReferenceDataServices.getReferenceData(ReferenceData.RELATIONSHIP_MASTER));
	}
	
	public List<LabelValue> getChequeTransHdrList() throws Exception {
		return masterDAO.getChequeTransHdrList();
	}
	
	public List<LabelValue> getAccountGroupList() throws Exception {
		return masterDAO.getAccountGroupList();
	}
	
	
	public List<LabelValue> getTransTypeDtlList() throws Exception {
		return masterDAO.getTransTypeDtlList();
	}
	
	public List<LabelValue> getBranchAcHead(Long branchId) throws Exception {
		return masterDAO.getBranchAcHead(branchId);
	}
	
	public List<LabelValue> getFinYrList() throws Exception {
		return masterDAO.getFinYrList();
	}
	
	public List<LabelValue> getCrtFinYrList(Long finYearId) throws Exception {
		return masterDAO.getCrtFinYrList(finYearId);
	}
	
	
	public List<LabelValue> getDepartmentList() throws Exception {
		
		return masterDAO.getDepartmentList();
	}

	public UserMaster getUserMaster(Long userId) throws Exception {
		return masterDAO.getUserMaster(userId);
	}
	
	public Branch getBranchMaster(Long branchId) throws Exception {
		return masterDAO.getBranchMaster(branchId);
	}

	public List<LabelValue> getLedgerName() throws Exception {
		return masterDAO.getLedgerName();
	}
	
	public List<LabelValue> getBranchAccHoldBank(Long branchId) throws Exception {
		return masterDAO.getBranchAccHoldBank(branchId);
	}
	
	public List<LabelValue> getBankBranch(Long bankBrnId) throws Exception {
		return masterDAO.getBankBranch(bankBrnId);
	}
	
	/*public List<LabelValue> getMonthList() throws Exception {
		
		return masterDAO.getMonthList();
	}

	public List<LabelValue> getDesignationList() throws Exception {
		
		return masterDAO.getDesignationList();
	}*/

	public List<LabelValue> getDividentDateList() {
		// TODO Auto-generated method stub
		return masterDAO.getDividentDateList();
	}
	
	
	
	
	
	
	//Lion ERP
	public List<LabelValue> getCountryList() throws Exception {
		return masterDAO.getCountryList();
	}
	
	public List<LabelValue> getStateList() throws Exception {
		return masterDAO.getStateList();
	}
	
	public List<LabelValue> getCurrencyList() throws Exception {
		return masterDAO.getCurrencyList();
	}
	public List<ItemEntry> getItemGroupList(long parentGroupId,long companyId) throws Exception {
		
		return masterDAO.getItemGroupList(parentGroupId,companyId);
	}
	public List<LabelValue> stockAreaList(Long companyId) throws Exception {
		return masterDAO.stockAreaList(companyId);
	}
	public List<LabelValue> itemGroupList(Long companyId) throws Exception {
		return masterDAO.itemGroupList(companyId);
	}

	public List<LabelValue> getUomList() throws Exception {
		return masterDAO.getUomList();
	}
	
	public List<LabelValue> getBranList() throws Exception {
		return masterDAO.getBranList();
	}
	
	public  List<ItemEntry> getItemEntryItemList(long itemGroupId,long status,long companyId) throws Exception {
		return masterDAO.getItemEntryItemList(itemGroupId,status,companyId);
	}
	
	public  List<ItemEntry> getItemEntryItemGroupByCode(String itemCode,long companyId) throws Exception {
		return masterDAO.getItemEntryItemGroupByCode(itemCode,companyId);
	}
	
	public List<LabelValue> getSupplierList() throws Exception {
		return masterDAO.getSupplierList();
	}
	public List<LabelValue> getCurStateList(Long stateId) throws Exception {
		return masterDAO.getCurStateList(stateId);
	}
	
	public List<LabelValue> getCompanyList() throws Exception {
		return masterDAO.getCompanyList();
	}


	public List<LabelValue> getCompanyBhList(Long branchId) throws Exception {
		return masterDAO.getCompanyBhList(branchId);
		
	}
	public List<LabelValue> getTransporterList() throws Exception {
		return masterDAO.getTransporterList();
	}
		
	public List<GrnHdr> getpoList(Long supplierId) throws Exception {
		return masterDAO.getpoList(supplierId);
	}
	
	public  List<ItemEntry> getItemMasterList(long itemGroupId,long status,long companyId) throws Exception {
		return masterDAO.getItemMasterList(itemGroupId,status,companyId);
	}
	
	public List<LabelValue> getCityList(Long stateId) throws Exception {
		return masterDAO.getCityList(stateId);
	}

	public List<LabelValue> getDetuctionList() throws Exception {
		return masterDAO.getDetuctionList();
	}

	public List<TaxMaster> getTaxMasterList() throws Exception {
		return masterDAO.getTaxMasterList();
	}
	
	public List<TaxGroup> getTaxGroupList() throws Exception {
		return masterDAO.getTaxGroupList();
	}

	public List<LabelValue> getTaxMasterListByTaxGroup(Long taxGroupId)
			throws Exception {
		return masterDAO.getTaxMasterListByTaxGroup(taxGroupId);
	}

	public List<LabelValue> getSubGroupList(Long parentGroupId) {
		return masterDAO.getSubGroupList(parentGroupId);
	}
}
