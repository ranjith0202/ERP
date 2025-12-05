package com.xaria.finx.dao.impl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.xaria.finx.bean.RightsBean;
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.NewLabelValue;
import com.xaria.finx.dao.MasterDAO;
import com.xaria.finx.model.ApplicationKeys;
import com.xaria.finx.model.ApplicationParameter;
import com.xaria.finx.model.Branch;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.model.UserRightsDetail;
import com.xaria.lionerp.common.ItemEntry;
import com.xaria.lionerp.model.GrnHdr;
import com.xaria.lionerp.model.TaxGroup;
import com.xaria.lionerp.model.TaxMaster;

/**
 * 
 * @author Guna
 *
 */
public class MasterDAOImpl extends HibernateDaoSupport implements MasterDAO {
	
	public List<ApplicationKeys> insertApplicationKeys() throws Exception { 
	Connection connection = getHibernateTemplate().getSessionFactory().getCurrentSession().connection();
	
	String sqlQuery= "select * from app_application_keys order by key_list,key_order"; 
	
	Statement _Statement = connection.createStatement();
	ResultSet  _ResultSet = _Statement.executeQuery(sqlQuery); 
	
	List<ApplicationKeys> _Keys = new ArrayList<ApplicationKeys>();
	
	while (_ResultSet.next()){
		_Keys.add(new ApplicationKeys(_ResultSet.getLong("key_id"),_ResultSet.getString("key_list"),_ResultSet.getString("key_code"),
				_ResultSet.getString("key_desc"),_ResultSet.getLong("key_order")));
	}
 
	_ResultSet.close();
	_Statement.close();
	connection.close();
	return _Keys;
	}
	
	
	public List<ApplicationParameter> getAppParams() throws Exception {
		//return getHibernateTemplate().findByNamedQuery("LOAD_APP_PARAM");
		return null;
	}
	public boolean isMonthlyProcessed(String procCode,int payMode,Long monthYearId) throws Exception {
		List objectList = null;
		
		/*if(null == payMode) {
			objectList = getHibernateTemplate().findByNamedQueryAndNamedParam("GET_MP_SETUP",
					new String[]{"procCodeParam","procMonthIdParam"}, new Object[]{procCode,monthYearId});
		} else {*/
			objectList = getHibernateTemplate().findByNamedQueryAndNamedParam("GET_MP_SETUP_WITH_PAYMODE",
					new String[]{"procCodeParam","procMonthIdParam","payModeParam"}, 
					new Object[]{procCode,monthYearId,payMode});
					
		//}
		if (objectList != null && objectList.size() > 0) {
			return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}
	
	public List<LabelValue> getScreenList(long moduleId) throws Exception { 
		return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_SCREEN_LIST",
				new String[]{"moduleIdParam"}, new Object[]{moduleId});		
	}
	
	public List<NewLabelValue> getScreenListNewLabelBean() {
		return getHibernateTemplate().findByNamedQuery("LOAD_SCREEN_LIST_NEWLABEL");
	}
	
	public  List<RightsBean> getRightsDetails(long userId) throws Exception { 
		
		List<RightsBean> rightsConfigList = new ArrayList<RightsBean>();
		 List<UserRightsDetail> rightsList =  getHibernateTemplate().findByNamedQueryAndNamedParam("GET_USER_RIGHTS_LOGIN",
					 new String[] {"userIdParam"},new Object[] {userId});				 
		 
		 if(null != rightsList) { 
			 for (UserRightsDetail userRights : rightsList) {
				 boolean addFlag = Boolean.FALSE,deleteFlat=Boolean.FALSE,viewFlag=Boolean.FALSE,printFlag=Boolean.FALSE;
				 
				 if(userRights.getAddFlag() == 1){
					 addFlag=Boolean.TRUE;
				 }
				 if(userRights.getDeleteFlag() == 1){
					 deleteFlat=Boolean.TRUE;
				 }
				 if(userRights.getViewFlag() == 1){
					 viewFlag=Boolean.TRUE;
				 }
				 if(userRights.getPrintFlag() == 1){
					 printFlag=Boolean.TRUE;
				 }
				 rightsConfigList.add(new RightsBean(Integer.valueOf(userRights.getFormId().toString()),addFlag,
						 deleteFlat,viewFlag,printFlag));
			  }
			
			} 
		 
		 return rightsConfigList;
	  }
	
	
	public UserMaster getUserMaster(Long userId) throws Exception {
		
		UserMaster _User = (UserMaster) super.getHibernateTemplate().get(UserMaster.class, userId);

		return _User;
	}
	
	public Branch getBranchMaster(Long branchId) throws Exception {
		
		Branch _Branch = (Branch) super.getHibernateTemplate().get(Branch.class, branchId);

		return _Branch;
	}
	
	/*public List<LabelValue> getBnkBranchList() { 
		return getHibernateTemplate().findByNamedQuery("LOAD_BNKBRANCH_LIST");
	}*/
	public List<LabelValue> getBankList() { 
		return getHibernateTemplate().findByNamedQuery("LOAD_BANK_LIST");
	}
	public List<LabelValue> getBranchList() { 
		return getHibernateTemplate().findByNamedQuery("LOAD_BRANCH_LIST");
	}
	public List<LabelValue> getStaffRoleList() {
		return getHibernateTemplate().findByNamedQuery("LOAD_STAFF_ROLE_LIST");
	}

	public List<LabelValue> getLockerNameList(Long branchId) {
		return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_LOCKER_NAME_LIST",
				new String[]{"branchIdParam"}, new Object[]{branchId});	
	}
	
	public List<LabelValue> getLockerTypeList(Long branchId,Long lockerNameId) {
		return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_LOCKER_TYPE_LIST",
				new String[]{"branchIdParam","lockerNameIdParam"}, new Object[]{branchId,lockerNameId});	
	}
	
	public List<LabelValue> getLockerTypeListNew(Long branchId) {
		return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_LOCKER_TYPE_LIST_NEW",
				new String[]{"branchIdParam"}, new Object[]{branchId});	
	}
	
	public List<LabelValue> getRelationshipList() throws Exception {
		return  getHibernateTemplate().findByNamedQuery("LOAD_RELATIONSHIP_LIST");
	}
	
	public List<LabelValue> getChequeTransHdrList() throws Exception {
		return getHibernateTemplate().findByNamedQuery("LOAD_CHEQUE_HDR_LIST");
	}
	
	public List<LabelValue> getAccountGroupList() throws Exception {
		return getHibernateTemplate().findByNamedQuery("LOAD_ACCOUNT_GROUP_LIST");
	}
	
	public List<LabelValue> getTransTypeDtlList() throws Exception {
		return getHibernateTemplate().findByNamedQuery("LOAD_CHEQUE_DTL_LIST");
	}
	
	public List<LabelValue> getBranchAcHead(Long branchId) throws Exception {

		return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_BRANCH_ACHEAD_LIST",
				new String[]{"branchIdParam"}, new Object[]{branchId});	
	}

	public List<LabelValue> getDepartmentList() throws Exception { 
		return getHibernateTemplate().findByNamedQuery("LOAD_DEPARTMENT_LIST");
	}

	public List<LabelValue> getFinYrList() throws Exception { 
		return getHibernateTemplate().findByNamedQuery("GET_FIN_YEAR_LIST");
	}
	
	public List<LabelValue> getCrtFinYrList(Long finYearId) throws Exception {
		
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_CRT_FIN_YEAR_LIST",
				new String[]{"finYearIdParam"}, new Object[]{finYearId});
	}


	public List<LabelValue> getLedgerName() throws Exception {
		
		return getHibernateTemplate().findByNamedQuery("LOAD_LEDGER_NAME_LIST");
	}

	public List<LabelValue> getBranchAccHoldBank(Long branchId) throws Exception {
		
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_BRANCH_ACC_HOLD_LIST",
				new String[]{"branchIdParam"}, new Object[]{branchId});
	}
	
	public List<LabelValue> getBankBranch(Long bankBrnId) throws Exception {
		
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_GENERAL_BRANCH_LIST",
				new String[]{"bankBrnIdParam"}, new Object[]{bankBrnId});
	}
	@Override
	public List<LabelValue> getchequeBranchList() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/*public List<LabelValue> getMonthList() throws Exception {
		return getHibernateTemplate().findByNamedQuery("GET_MONTH_LIST");
	}


	public List<LabelValue> getDesignationList() throws Exception {
		return getHibernateTemplate().findByNamedQuery("GET_DESIGNATION_LIST");
	}*/
	
	public List<LabelValue> getDividentDateList() {
		// TODO Auto-generated method stub
		return getHibernateTemplate().findByNamedQuery("LOAD_DIVIDENT_DATE");
	}


	
	
	
	//Lion ERP
	public List<LabelValue> getCountryList() throws Exception { 
		return getHibernateTemplate().findByNamedQuery("GET_COUNTRY_LIST");
	}
	
	public List<ItemEntry> getItemGroupList(long parentGroupId,long companyId) throws Exception { 
		return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_ITEM_FIRST_GROUP_LIST",
				new String[]{"parentIdParam","companyIdParam"}, new Object[]{parentGroupId,companyId});
	}
	
	public List<LabelValue> getStateList() throws Exception { 
		return getHibernateTemplate().findByNamedQuery("GET_STATE_LIST");
	}
	
	public List<LabelValue> getCurrencyList() throws Exception { 
		return getHibernateTemplate().findByNamedQuery("GET_CURRENCY_LIST");
	}
	
	public List<LabelValue> stockAreaList(Long companyId) throws Exception { 
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_STOCK_AREA_LIST",
				new String[]{"companyIdParam"}, new Object[]{companyId});
	}
	
	public List<LabelValue> itemGroupList(Long companyId) throws Exception { 
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_ITEM_GROUP_LIST",
				new String[]{"companyIdParam"}, new Object[]{companyId});
	}
	
	public  List<ItemEntry> getItemEntryItemList(long itemGroupId,long status,long companyId) throws Exception {
		return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_ITEM_LIST_BY_ITEM_GROUP",
			new String[]{"itemGroupIdParam","companyIdParam"}, new Object[]{itemGroupId,companyId});
	}

	public  List<ItemEntry> getItemEntryItemGroupByCode(String itemCode,long companyId) throws Exception {
		return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_ITEM_ENTRY_ITEM_GROUP_BY_CODE",
			new String[]{"itemCodeParam","companyIdParam"}, new Object[]{itemCode,companyId});
	
	}

	public List<LabelValue> getUomList() throws Exception {
		return getHibernateTemplate().findByNamedQuery("GET_UOM_LIST");
	}
	
	public List<LabelValue> getSupplierList() throws Exception{
		return getHibernateTemplate().findByNamedQuery("GET_SUPPLIER_LIST");
	}
	
	public List<LabelValue> getBranList() throws Exception { 
		return getHibernateTemplate().findByNamedQuery("GET_BRAN_LIST");
	}


	public List<LabelValue> getCurStateList(Long stateId) throws Exception {
		
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_STATE_NAME_LIST",
				new String[]{"countryIdParam"}, new Object[]{stateId});
	}
	
	public List<LabelValue> getCompanyList() throws Exception { 
		return getHibernateTemplate().findByNamedQuery("GET_COMPANY_LIST");
	}


	
	public List<LabelValue> getCompanyBhList(Long branchId) throws Exception {
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_BRANCH_NAME_LIST",
				new String[]{"companyIdParam"}, new Object[]{branchId});
		
	}
	public List<LabelValue> getTransporterList() throws Exception{
		return getHibernateTemplate().findByNamedQuery("GET_TRANSPORT_LIST");
	}

	public List<GrnHdr> getpoList(Long supplierId) throws Exception {
		
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_GRN_PO_LIST",
				new String[]{"supplierIdParam"}, new Object[]{supplierId});	
	}
	
	public  List<ItemEntry> getItemMasterList(long itemGroupId,long status,long companyId) throws Exception {
		
		if(status == 1l){
			return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_ITEM_MASTER_LIST_BY_STATUS",
					new String[]{"itemGroupIdParam","companyIdParam"}, new Object[]{itemGroupId,companyId});
		}else{
			return getHibernateTemplate().findByNamedQueryAndNamedParam("LOAD_ITEM_MASTER_LIST",
					new String[]{"itemGroupIdParam","companyIdParam"}, new Object[]{itemGroupId,companyId});
		}
		
		
	}
	
	public List<LabelValue> getCityList(Long stateId) throws Exception {
		
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_CITY_NAME_LIST",
				new String[]{"stateIdParam"}, new Object[]{stateId});
	}

	public List<LabelValue> getDetuctionList() {
		
		return getHibernateTemplate().findByNamedQuery("GET_DEDUCTION_LIST");
	}


	public List<TaxMaster> getTaxMasterList() throws Exception {
		return getHibernateTemplate().findByNamedQuery("GET_TAX_LIST");
	}
	
	public List<TaxGroup> getTaxGroupList() throws Exception {
		return getHibernateTemplate().findByNamedQuery("GET_TAX_GROUP_LIST");
	}


	public List<LabelValue> getTaxMasterListByTaxGroup(Long taxGroupId) {
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_TAX_LIST_BY_GROUP_ID",
				new String[]{"taxGroupIdParam"}, new Object[]{taxGroupId});
	}

	public List<LabelValue> getSubGroupList(Long parentGroupId) {
		return getHibernateTemplate().findByNamedQueryAndNamedParam("GET_SUB_GROUP_LIST",
				new String[]{"parentItemGroupIdParam"}, new Object[]{parentGroupId});
	}
	
}
