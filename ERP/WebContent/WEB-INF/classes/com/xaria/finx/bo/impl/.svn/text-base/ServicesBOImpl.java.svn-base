package com.xaria.finx.bo.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.xaria.erp.accounting.dao.GenericDaoAcc;
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.dao.GenericDao;
import com.xaria.finx.model.Branch;
import com.xaria.finx.model.MyFavouriteConfigHdr;
import com.xaria.finx.model.RoleMaster;
import com.xaria.finx.model.RoleScreenAccess;
import com.xaria.finx.model.UserSecuritySettings;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.BranchMaster;
import com.xaria.lionerp.model.Country;
import com.xaria.lionerp.model.Currency;
import com.xaria.lionerp.model.Department;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.ItemOpeningStock;
import com.xaria.lionerp.model.ItemRateDtl;
import com.xaria.lionerp.model.ItemRateDtlHistory;
import com.xaria.lionerp.model.ItemRateHdr;
import com.xaria.lionerp.model.ItemTaxDtl;
import com.xaria.lionerp.model.PICourierStatusDtl;
import com.xaria.lionerp.model.PurchaseInvoiceHdr;
import com.xaria.lionerp.model.PurchaseReqHdr;
import com.xaria.lionerp.model.RecordModifier;
import com.xaria.lionerp.model.Supplier;
import com.xaria.lionerp.model.TaxMaster;
import com.xaria.lionerp.model.Transporter;


/**
 * 
 * @author Sathish
 *
 */

public class ServicesBOImpl extends BaseBO implements ServicesBO {

	protected GenericDao<Object, Long> genericDao;
	protected GenericDaoAcc<Object, Long> genericDaoAcc;
	//protected GenericManager<ItemRateHdr, Long> ItemRateHdrManager;
	
	public ServicesBOImpl(GenericDao<Object, Long> genericDao) {
		this.genericDao=genericDao;
	}  
	
	

	public void setGenericDaoAcc(GenericDaoAcc<Object, Long> genericDaoAcc) {
		this.genericDaoAcc = genericDaoAcc;
	}
	
	public boolean saveUserPwd(UserSecuritySettings _SecSetngs)throws Exception {
	
	
		//RecordModifier _RecordModifier =  _SecSetngs.getRecordModifier();
		
		UserSecuritySettings OldusrSecObj = new UserSecuritySettings();
		
		if(null != _SecSetngs.getUserSecSettingsId()) {
					
			//Call Dao method - get
			OldusrSecObj = (UserSecuritySettings)genericDao.get(UserSecuritySettings.class,
					_SecSetngs.getUserSecSettingsId());
			
			//Call Dao method - evict
			OldusrSecObj = (UserSecuritySettings) genericDao.evict(OldusrSecObj);
			
			//_RecordModifier.setCreatedBy(_RecordModifier.getModifiedBy());
			//_RecordModifier.setCreatedTime(_RecordModifier.getModifiedTime());
			
		}
		
		//Call method - save
		genericDao.save(_SecSetngs); 
		
		return Boolean.TRUE;
	}
	
	public Boolean savePrRequest(PurchaseReqHdr _PurchaseReqHdr,
			HttpServletRequest request) throws Exception{
		
		
		if(null != _PurchaseReqHdr.getPrId()){
			
			/*Query - for deleting PurchaseReqDtl*/
	   		String deleteQuery="delete PurchaseReqDtl where prHdrId = ?";
	   		genericDao.updateRecordByQry(deleteQuery, 
	   				 new Object[] {_PurchaseReqHdr.getPrId()});
			
		}else{
			_PurchaseReqHdr.setPrStatus('N');
			_PurchaseReqHdr.setPoStatus('N');
			
			String prNumber = genericDao.updateRefCode("PR", _PurchaseReqHdr.getCompanyId(), 1l, _PurchaseReqHdr.getFinYearId());
			
			if(null != prNumber && !prNumber.isEmpty()){
				_PurchaseReqHdr.setPrNo(prNumber);
			}else{
				return false;
			}
		}
		
		genericDao.save(_PurchaseReqHdr);
		return true;
	}
	
	
	
	public Boolean updatePrRequest(PurchaseReqHdr _PurchaseReqHdr,
			HttpServletRequest request) throws Exception{
		
		/*Query - for Closing PurchaseReqHdr*/
		
   		String updateQuery="UPDATE PurchaseReqHdr set prStatus=? where prId = ?";
   		
   		
   		genericDao.updateRecordByQry(updateQuery, 
   				 new Object[] {'C',_PurchaseReqHdr.getPrId()});
		return true;
	}
	
	
	
	/**
	 * Method saveUserBranch
	 * Description : Here we are save to particular user access to branches and 
	 * maintained to the password history.
	 */
//	public boolean saveUserBranch(UserMaster _userMaster,Boolean roleChange) throws Exception{
//		
//		if(null!=_userMaster.getUserId()) {
//			
//			if(roleChange) {
//				 Map<String, Object> hqlParamMap = new HashMap<String, Object>();
//				 String fetchFavList = "select favouriteId from MyFavouriteConfigHdr where userId=:userIdParam"; 
//				 hqlParamMap.put("userIdParam",_userMaster.getUserId());
//				
//				 List favouriteList = genericDao.getRecordsHQLRaw(fetchFavList,hqlParamMap);
//				 Long hdrId=0L;
//				for (Object object : favouriteList) {					
//					hdrId = (Long) object;
//				}				
//				
//				genericDao.updateRecordByQry("delete MyFavouriteConfigDtl where  favouriteId=? ",
//						new Object[] {hdrId}); 
//				genericDao.updateRecordByQry("delete MyFavouriteConfigHdr where  userId=? ",
//						new Object[] {_userMaster.getUserId()}); 
//			 
//			}			
//		
//			//Query - for updateRecordByQry (UserBranchAccess,UserWarehouseAccess)
//			genericDao.updateRecordByQry("delete UserBranchAccess where  userId=? ",
//					new Object[] { _userMaster.getUserId()}); 
//		}
//		//Call method - for- save(_userMaster)
//		genericDao.save(_userMaster);
//		
//		
//		return Boolean.TRUE;
//	}
	
	/**
	 * Method saveRole
	 * Description : Here we are save to particular user access to branches and 
	 * maintained to the password history.
	 */
	public boolean saveRole(RoleMaster _RoleMaster,RoleScreenAccess _RoleScreenAccess,
			HttpServletRequest request,List<Long> oldRoleId) throws Exception {
		
		
		List<Long>  newRoleId= new ArrayList<Long>();
		 Map<String, Object> hqlParamMap = new HashMap<String, Object>();
		
		genericDao.updateRecordByQry(
				"delete RoleScreenAccess where roleId = ? ",
				new Object[] { _RoleMaster.getRoleId()});
		
		genericDao.save(_RoleMaster); 
		 
		 String newRoleAccess = "select screenId from RoleScreenAccess where roleId=:roleIdParam"; 
		 hqlParamMap.put("roleIdParam",_RoleMaster.getRoleId());
		
		 List newRoleAccessList = genericDao.getRecordsHQLRaw(newRoleAccess,hqlParamMap);
		
		for (Object object : newRoleAccessList) {
			
			Long newId = (Long) object;
			newRoleId.add(newId);
		}
		
		oldRoleId.removeAll(newRoleId);
		
		
		String delMyfavaDtl= Helper.getInQueryLong("formId", "IN", oldRoleId);
		
		
		genericDao.updateRecordByQry("delete from MyFavouriteConfigDtl where "+delMyfavaDtl+" and roleId = ?",
				new Object[] {_RoleMaster.getRoleId()}); 
		
		/*String itemIdStr = itemValue.substring(0, itemValue.length()-1);
		StringBuilder stringFormByModule = new StringBuilder();
		
		stringFormByModule.append(" select new com.xaria.erp.common.ItemAvailableQty( " +
		" itemId,hndQty) from  ItemCurrentStock where warehouseId = :wareIdParam  and itemId in(" );	
		stringFormByModule.append(itemIdStr);
		stringFormByModule.append( ")");
		hqlParamMap.put("wareIdParam",Long.valueOf(wHouseId));

		itmAvlQtyList = itmAvlQtyManager.getRecordsHQLRaw(stringFormByModule.toString(), hqlParamMap);*/
		
		
		/*for (Long j : oldRoleId) {
			
			System.out.println("remove.................."+j.longValue());
			
		}*/
		
		return Boolean.TRUE;
	}
	
	
	/**
	 * Method updating User Master and Login Audit by Login 
	 * 
	 *//*
	public boolean saveLoginAudit(LoginAudit _LoginAudit,UserMaster _UserMaster,
			Boolean lockAccount,Boolean wrongAtmpt,int unsuccessattempt,Boolean inactiveAcc,Boolean forcePwdChange) throws Exception {
		
		
		if(wrongAtmpt) {			
			if(lockAccount) {
				genericDao.updateRecordByQry("update UserMaster set status=0,wrongAttmpt=?,reasonForLock=3 where userId=?",
				new Object[] {unsuccessattempt,_UserMaster.getUserId() });
			} else {
				genericDao.updateRecordByQry("update UserMaster set wrongAttmpt=? where userId=?",
						new Object[] {unsuccessattempt,_UserMaster.getUserId() });
			}
		} else  if(inactiveAcc) {			
			genericDao.updateRecordByQry("update UserMaster set status=0,reasonForLock=2 where userId=?",
					new Object[] {_UserMaster.getUserId() });			
		} else if (forcePwdChange) {
			genericDao.updateRecordByQry("update UserMaster set pwdStatus='Y' where userId=?",
			 new Object[] {_UserMaster.getUserId() });		
		} else {
			if(_UserMaster.getVisitOnce().equals('N')){
				String updateQuery ="update UserMaster set lastLoginTime=?," +
						" wrongAttmpt=0,visitOnce='Y' where userId=? ";
				
				genericDao.updateRecordByQry(updateQuery, 
						new Object[]{Helper.getCurrentDateTime(),_UserMaster.getUserId()});
			}else{
				String updateQuery ="update UserMaster set lastLoginTime=?," +
						" wrongAttmpt=0 where userId=? ";
				
				genericDao.updateRecordByQry(updateQuery,
						new Object[]{Helper.getCurrentDateTime(),_UserMaster.getUserId()});
			}
		} 
		
		genericDao.save(_LoginAudit);
		
		return Boolean.TRUE;
	}*/	
	
	/**
	 * Method saveChangePwd
	 * Description : Here we are save to particular user access to branches and 
	 * maintained to the password history.
	 *//*
	public boolean saveChangePwd(ChangePassword _ChangePassword,UserPasswordHistory _UserPassword,
			 boolean deleteFlag,List<UserPasswordHistory> _UserPasswordList,
			 UserSecuritySettings _UserSecuritySettings) throws Exception {
		
		String password = XTCryptoService.encrypt(_ChangePassword.getNewPassword());
		Long userId = _ChangePassword.getUserId();
		Timestamp lastPwdReset = new Timestamp(System.currentTimeMillis());
		
		//Call Method - updateRecordByQry for deleting the first password in the history table	
		if(_UserPasswordList.size() >= _UserSecuritySettings.getPwdNonRep()) {
			
			genericDao.updateRecordByQry(" delete UserPasswordHistory where pwdListId=?",
					new Object[] {_UserPasswordList.get(0).getPwdListId()});
			
		}
		genericDao.updateRecordByQry(" update UserMaster set password=?,lastPwdReset=?," +
				" pwdStatus='N',visitOnce='Y' where userId=?",new Object[] {password,lastPwdReset,userId });
		
		genericDao.save(_UserPassword);
		
		return Boolean.TRUE;
	}*/	
	
	/**
	 * Method saveResetPwd
	 * Description - update UserMaster
	 *//*
	public boolean saveResetPwd(ResetPassword _ResetPassword) throws Exception {
		
		String password = XTCryptoService.encrypt(_ResetPassword.getNewPassword());
		Long userId = _ResetPassword.getUserId();
		Timestamp lastPwdReset = new Timestamp(System.currentTimeMillis());
		
		//Query - for update UserMaster
		genericDao.updateRecordByQry("update UserMaster set password=?,lastPwdReset=?," +
				" pwdStatus='Y',recordModifier.modifiedBy=?,recordModifier.modifiedTime=? where userId=?",
				new Object[] {password,lastPwdReset,userId,lastPwdReset,userId}); 
		
		return Boolean.TRUE;
	}*/

	/*
	 * Method - SaveLoan
	 */
	/*public boolean saveLoan(FDLoan loan,HttpServletRequest request) throws Exception {
		
		if(null !=loan.getLoanStatus() && loan.getLoanStatus() !='P'){
			String refCode = genericDao.updateRefCode("FD_LOAN", request, loan.getBranchId());
			loan.setFdLoanNo(refCode);
			
		}
		
		
		
		
	System.out.println("fdloanId..............>"+loan.getFdLoanId());
	System.out.println("getFdLoanNo..............>"+loan.getFdLoanNo());
	System.out.println("getFdDepositId..............>"+loan.getFdDepositId());
		
	//Query for - Save FDLoan
	genericDao.save(loan);
	
	
	
	
		// Query For update - FixedDeposit  
	
	if(null !=loan.getLoanStatus() && loan.getLoanStatus() !='P'){
		genericDao.updateRecordByQry("UPDATE FixedDeposit set fdLoanId = ?,fdLoanNo = ? ," +
				" recordModifier.modifiedBy=?, recordModifier.modifiedTime=? WHERE fdDepositId = ?",
				new Object[] {loan.getFdLoanId(),loan.getFdLoanNo(),loan.getRecordModifier().getCreatedBy(),
							loan.getRecordModifier().getCreatedTime(),loan.getFdDepositId()}); 
	}
		
		if(null !=loan.getLoanStatus() && loan.getLoanStatus() !='P'){
		FDLoanReceipt _fdlReceipt = new FDLoanReceipt();
		
		_fdlReceipt.setFdlReceiptNo(loan.getFdLoanNo());
		_fdlReceipt.setFdLoanId(loan.getFdLoanId());
		_fdlReceipt.setBranchId(loan.getBranchId());
		_fdlReceipt.setReceiptDate(loan.getLoanDate());
		_fdlReceipt.setReceiptAmt(loan.getEligibleAmt());
		
		if(null!=loan.getCash()){
			_fdlReceipt.setCashAmt(loan.getCash());
			if(null!=loan.getCheque() || null!=loan.getAdjustAmt()){
				_fdlReceipt.setPayMode('F');
			} else {
				_fdlReceipt.setPayMode('C');
			}
		}
		if(null!=loan.getCheque()){
			_fdlReceipt.setChequeAmt(loan.getCheque());
			if(null!=loan.getCash() || null!=loan.getAdjustAmt()){
				_fdlReceipt.setPayMode('F');
			} else {
				_fdlReceipt.setPayMode('Q');
			}
		}
		if(null!=loan.getAdjustAmt()){
			_fdlReceipt.setAdjAmt(loan.getAdjustAmt());
			if(null!=loan.getCash() || null!=loan.getCheque()){
				_fdlReceipt.setPayMode('F');
			} else {
				_fdlReceipt.setPayMode('A');
			}
		}
		_fdlReceipt.setRecordModifier(loan.getRecordModifier());
		
		genericDao.save(_fdlReceipt);
		}
		
		return Boolean.TRUE;
	}*/
	
	
	
	
	
	/*
	 * Method - saveMyFavour
	 */
	public boolean saveMyFavour(MyFavouriteConfigHdr favouriteConfigHdr) throws Exception {
		
		if(favouriteConfigHdr.getFavouriteId()!=null){
			
			//Query for - delete the old data 
			genericDao.updateRecordByQry("delete MyFavouriteConfigDtl where  favouriteId=?",
					new Object[] { favouriteConfigHdr.getFavouriteId()}); 
		}	
		//Call HB Method - save My favourite configuration
		genericDao.save(favouriteConfigHdr);
			
		return Boolean.TRUE;
	}
	

	public boolean saveBranch(Branch _branch,long userId,Connection _Connection,Long finYrId) throws Exception {
		
		//RecordModifier _Modifier =  _branch.getRecordModifier();
		
		Branch OldBranchObj = new Branch();
		
		Boolean isNewRecord = Boolean.TRUE;
		
		if(null != _branch.getBranchId()) {
			
			isNewRecord = Boolean.FALSE;
					
			//Call Dao method - get
			OldBranchObj = (Branch)genericDao.get(Branch.class,
					_branch.getBranchId());
			
			//Call Dao method - evict
			OldBranchObj = (Branch) genericDao.evict(OldBranchObj);
			
			//_Modifier.setCreatedBy(_Modifier.getModifiedBy());
			//_Modifier.setCreatedTime(_Modifier.getModifiedTime());
			//_branch.setRecordModifier(_Modifier);
			genericDao.save(_branch);		 
			
			
		}else{
			
			
			PreparedStatement approvalStat = null;
			ResultSet authResultSet = null;
			
			String selectMax = ("select max(acc_branch_code) as accBranchCode from branch");			
			
			approvalStat = _Connection.prepareStatement(selectMax.toString());	
			authResultSet =approvalStat.executeQuery();
			
			if (authResultSet.next()) {
			 long branchNo = authResultSet.getLong("accBranchCode");
				 if(branchNo > 0){
					 _branch.setAccBranchCode(branchNo+1);
				 }else{
					 _branch.setAccBranchCode(100l);
				 }
			}
			
			//Call method - save
			genericDao.save(_branch);
		}	
		
		return Boolean.TRUE;
	}



	public boolean saveBranchMaster(BranchMaster _BranchMaster) throws Exception {
		
		_BranchMaster.setState("1");
		//_BranchMaster.setCountry("1");
		_BranchMaster.setCompanyId(1l);
		
		genericDao.save(_BranchMaster);
		return true;
	}
	

	public boolean saveCountry(Country _country) throws Exception {
		if(_country.getDefaultCountry() == 1){
			genericDao.updateRecordByQry("update Country set defaultCountry='0' ",
					new Object[] {}); 
		}
		genericDao.save(_country);
		return Boolean.TRUE;
	}
	
	public boolean saveCurrency(Currency _currency) throws Exception {
		if(_currency.getIsDefault() == 1){
			genericDao.updateRecordByQry("update Currency set isDefault='0' ",
					new Object[] {}); 
		}
		genericDao.save(_currency);
		return Boolean.TRUE;
	}
	
	public boolean saveDepartment(Department _Department,Long branchId,Long finYearId) throws Exception {
		String DepCode = null;
		
		if(_Department.getDeptId() == null) {
			
			DepCode = genericDao.updateRefCode("DE", _Department.getCompanyId(), Long.valueOf(branchId), Long.valueOf(finYearId));
			_Department.setDepartmentCode(DepCode);
		} else {
			DepCode = _Department.getDepartmentCode();
		}
		if(null == DepCode || DepCode.isEmpty()){
			return false;
		}
		genericDao.save(_Department);
		return true;
	}
	
	public boolean saveSupplier(Supplier _Supplier,Long branchId,Long finYearId) throws Exception {
		String supplierCode = null;
		
		if(_Supplier.getSupplierId() == null) {
			
			supplierCode = genericDao.updateRefCode("SU", _Supplier.getCompanyId(), Long.valueOf(branchId), Long.valueOf(finYearId));
			_Supplier.setSupplierCode(supplierCode);
		} else {
			supplierCode = _Supplier.getSupplierCode();
		}
		if(null == supplierCode || supplierCode.isEmpty()){
			return false;
		}
		genericDao.save(_Supplier);
		return true;
	}
	
	public boolean saveTransporter(Transporter _Transporter,Long branchId,Long finYearId) throws Exception {
		String transporterCode = null;
		
		if(_Transporter.getTransporterId() == null) {
			
			transporterCode = genericDao.updateRefCode("TR", _Transporter.getCompanyId(), Long.valueOf(branchId), Long.valueOf(finYearId));
			_Transporter.setTransporterCode(transporterCode);
		} else {
			transporterCode = _Transporter.getTransporterCode();
		}
		if(null == transporterCode || transporterCode.isEmpty()){
			return false;
		}
		genericDao.save(_Transporter);
		return true;
	}
	
	public boolean saveItem(Item _item, Long branchId, Long finYearId,
			Boolean editFlag, List<ItemRateDtl> oldItemRateDtlList,
			Map<Long, Long> taxMap) throws Exception {
		String ItemCode = null;

		if (_item.getItemId() == null) {

			ItemCode = genericDao.updateRefCode("IC", _item.getCompanyId(),
					Long.valueOf(branchId), Long.valueOf(finYearId));
			_item.setItemCode(ItemCode);
		} else {
			ItemCode = _item.getItemCode();
		}
		if (null == ItemCode || ItemCode.isEmpty()) {
			return false;
		}

		genericDao.save(_item);

		if (!editFlag) {

			Float exieseDuty = 0f;
			Float vat = 0f;
			Float cst = 0f;

			Float exieseDutyPer = 0f;
			Float vatPer = 0f;
			Float cstPer = 0f;

			ItemRateHdr _itemRateHdr = new ItemRateHdr();
			_itemRateHdr.setItemId(_item.getItemId());
			_itemRateHdr.setItemGroupId(_item.getItemGroupId());
			_itemRateHdr.setEffectiveDate(Helper.getCurrentDate());
			_itemRateHdr.setCompanyId(_item.getCompanyId());
			_itemRateHdr.setStatus(1);
			_itemRateHdr.setRecordModifier(_item.getRecordModifier());
			genericDao.save(_itemRateHdr);

			TaxMaster _taxMaster = new TaxMaster();

			ItemTaxDtl _itemTaxDtl = new ItemTaxDtl();
			for (Long key : taxMap.keySet()) {
				_itemTaxDtl = new ItemTaxDtl();
				if (key == 1l) {
					_itemTaxDtl.setItemId(_item.getItemId());
					_itemTaxDtl.setItemRateHdrId(_itemRateHdr.getItemRateId());

					_itemTaxDtl.setTaxGroupId(1l);
					_itemTaxDtl.setTaxId(taxMap.get(key));
					_taxMaster = (TaxMaster) genericDao.get(TaxMaster.class,taxMap.get(key));
					exieseDutyPer = _taxMaster.getTaxPer();
				}
				if (key == 2l) {
					_itemTaxDtl.setItemId(_item.getItemId());
					_itemTaxDtl.setItemRateHdrId(_itemRateHdr.getItemRateId());

					_itemTaxDtl.setTaxGroupId(2l);
					_itemTaxDtl.setTaxId(taxMap.get(key));
					_taxMaster = (TaxMaster) genericDao.get(TaxMaster.class,taxMap.get(key));
					cstPer = _taxMaster.getTaxPer();
				}
				if (key == 3) {
					_itemTaxDtl.setItemId(_item.getItemId());
					_itemTaxDtl.setItemRateHdrId(_itemRateHdr.getItemRateId());

					_itemTaxDtl.setTaxGroupId(3l);
					_itemTaxDtl.setTaxId(taxMap.get(key));
					_taxMaster = (TaxMaster) genericDao.get(TaxMaster.class,taxMap.get(key));
					vatPer = _taxMaster.getTaxPer();

				}
				genericDao.save(_itemTaxDtl);

			}

			ItemRateDtl _itemRateDtl = new ItemRateDtl();
			_itemRateDtl.setRateHdrId(_itemRateHdr.getItemRateId());
			_itemRateDtl.setMinQty(1);
			_itemRateDtl.setMaxQty(99999);
			_itemRateDtl.setUomId(_item.getUOM());
			_itemRateDtl.setBasicAmount(_item.getBasicPrise());
			_itemRateDtl.setFreightAmt(_item.getFrightAmt());

			if (exieseDutyPer != 0f) {
				exieseDuty = exieseDutyPer * _item.getBasicPrise() / 100;
			}
			if (cstPer != 0f) {
				cst = cstPer * _item.getBasicPrise() / 100;
			}
			if (vatPer != 0f) {
				vat = vatPer * _item.getBasicPrise() / 100;
			}

			_itemRateDtl.setExciseDty(exieseDuty);
			_itemRateDtl.setVat(vat);
			_itemRateDtl.setCst(cst);
			_itemRateDtl.setFrieghtPer(_item.getFreightPer());
			_itemRateDtl.setFreightType(_item.getFreightType());

			Float finalRate = _item.getBasicPrise() + _item.getFrightAmt()
					+ _itemRateDtl.getExciseDty() + _itemRateDtl.getVat()
					+ _itemRateDtl.getCst();
			_itemRateDtl.setItemRate(Float.valueOf(Helper.getRoundFloatValue(finalRate)));
			genericDao.save(_itemRateDtl);
		} else {
			Float exieseDuty = 0f;
			Float vat = 0f;
			Float cst = 0f;

			Float exieseDutyPer = 0f;
			Float vatPer = 0f;
			Float cstPer = 0f;

			ItemRateHdr _itemRateHdr = new ItemRateHdr();
			_itemRateHdr.setItemId(_item.getItemId());
			_itemRateHdr.setItemGroupId(_item.getItemGroupId());
			_itemRateHdr.setEffectiveDate(Helper.getCurrentDate());
			_itemRateHdr.setCompanyId(_item.getCompanyId());
			_itemRateHdr.setStatus(1);
			_itemRateHdr.setRecordModifier(_item.getRecordModifier());
			genericDao.save(_itemRateHdr);

			TaxMaster _taxMaster = new TaxMaster();

			ItemTaxDtl _itemTaxDtl = new ItemTaxDtl();

			for (Long key : taxMap.keySet()) {
				_itemTaxDtl = new ItemTaxDtl();
				if (key == 1l) {
					_itemTaxDtl.setItemId(_item.getItemId());
					_itemTaxDtl.setItemRateHdrId(_itemRateHdr.getItemRateId());

					_itemTaxDtl.setTaxGroupId(1l);
					_itemTaxDtl.setTaxId(taxMap.get(key));
					_taxMaster = (TaxMaster) genericDao.get(TaxMaster.class,taxMap.get(key));
					exieseDutyPer = _taxMaster.getTaxPer();

				}
				if (key == 2l) {
					_itemTaxDtl.setItemId(_item.getItemId());
					_itemTaxDtl.setItemRateHdrId(_itemRateHdr.getItemRateId());

					_itemTaxDtl.setTaxGroupId(2l);
					_itemTaxDtl.setTaxId(taxMap.get(key));
					_taxMaster = (TaxMaster) genericDao.get(TaxMaster.class,taxMap.get(key));
					vatPer = _taxMaster.getTaxPer();
				}
				if (key == 3) {
					_itemTaxDtl.setItemId(_item.getItemId());
					_itemTaxDtl.setItemRateHdrId(_itemRateHdr.getItemRateId());

					_itemTaxDtl.setTaxGroupId(3l);
					_itemTaxDtl.setTaxId(taxMap.get(key));
					_taxMaster = (TaxMaster) genericDao.get(TaxMaster.class,taxMap.get(key));
					cstPer = _taxMaster.getTaxPer();
				}
				genericDao.save(_itemTaxDtl);

			}

			ItemRateDtl _itemRateDtl = new ItemRateDtl();

			for (ItemRateDtl _itemRateDtlList : oldItemRateDtlList) {
				_itemRateDtl = new ItemRateDtl();
				_itemRateDtl.setRateHdrId(_itemRateHdr.getItemRateId());
				_itemRateDtl.setMinQty(_itemRateDtlList.getMinQty());
				_itemRateDtl.setMaxQty(_itemRateDtlList.getMaxQty());
				_itemRateDtl.setUomId(_itemRateDtlList.getUomId());
				_itemRateDtl.setBasicAmount(_itemRateDtlList.getBasicAmount());
				_itemRateDtl.setFreightAmt(_itemRateDtlList.getFreightAmt());

				if (exieseDutyPer != 0f) {
					exieseDuty = exieseDutyPer
							* _itemRateDtlList.getBasicAmount() / 100;
				}
				if (cstPer != 0f) {
					cst = cstPer * _itemRateDtlList.getBasicAmount() / 100;
				}
				if (vatPer != 0f) {
					vat = vatPer * _itemRateDtlList.getBasicAmount() / 100;
				}

				_itemRateDtl.setExciseDty(exieseDuty);
				_itemRateDtl.setVat(vat);
				_itemRateDtl.setCst(cst);
				_itemRateDtl.setFrieghtPer(_itemRateDtlList.getFrieghtPer());
				_itemRateDtl.setFreightType(_itemRateDtlList.getFreightType());

				Float finalRate = _item.getBasicPrise() + _item.getFrightAmt()
						+ _itemRateDtl.getExciseDty() + _itemRateDtl.getVat()
						+ _itemRateDtl.getCst();

				_itemRateDtl.setItemRate(Float.valueOf(Helper.getRoundFloatValue(finalRate)));

				genericDao.save(_itemRateDtl);
			}
		}

		return true;
	}
	
	public boolean saveTransporter(Transporter _Transporter) throws Exception {
		genericDao.save(_Transporter);
		return true;
	}
	
	public boolean saveSupplier(Supplier _Supplier) throws Exception {
		genericDao.save(_Supplier);
		return true;
	}
/*	
public boolean saveSupplier(Supplier _Supplier)throws Exception {
		
		
		//RecordModifier _RecordModifier =  _Supplier.getRecordModifier();
		
		Supplier OldSupplierObj = new Supplier();
		
		if(null != _Supplier.getSupplierId()) {
					
			//Call Dao method - get
			OldSupplierObj = (Supplier)genericDao.get(Supplier.class,
					_Supplier.getSupplierId());
			
			//Call Dao method - evict
			OldSupplierObj = (Supplier) genericDao.evict(OldSupplierObj);
			
			_RecordModifier.setCreatedBy(_RecordModifier.getModifiedBy());
			_RecordModifier.setCreatedTime(_RecordModifier.getModifiedTime());
			
		}
		
		
		
		//Call method - save
		genericDao.save(_Supplier); 
		
		MasterAudittrail _RefMasterAudittrail = new MasterAudittrail();
		_RefMasterAudittrail.setTableName("supplier_master");
		_RefMasterAudittrail.setKeyField("supplier_id");
		_RefMasterAudittrail.setKeyValue(_Supplier.getSupplierId().toString());
		_RefMasterAudittrail.setRecordModifier(_RecordModifier);
		
		masterAtManager.saveMasterAduit("supplier_name", OldSupplierObj.getSupplierName(),
				_Supplier.getSupplierName(), _RefMasterAudittrail);
		
		masterAtManager.saveMasterAduit("status", Helper.getKeyDesc("common_status", String.valueOf(OldSupplierObj.getStatus())),
				Helper.getKeyDesc("common_status", String.valueOf(_Supplier.getStatus())), _RefMasterAudittrail); 
		
	
		return Boolean.TRUE;
	}
*/
/**
 * Method saveSalaryIssue
 * Description - If SalaryIssue save then update for MonthlySalaryManage status to 'I'
 *//*
public boolean saveSalaryIssue(List<SalaryIssuelDtl> salaryIssuelDtlList) throws Exception {
	
	//Query - updateQuery for MonthlySalaryManage
	String updateQuery ="update MonthlySalaryManage set status = 'I',issuedBy = ?,issuedTime = ? " +
		" where empId = ? and branchId = ? and monthId = ? and deptId = ?";
	
	for (SalaryIssuelDtl salaryIssuelDtlObj : salaryIssuelDtlList) {
		
		genericDao.updateRecordByQry(updateQuery, new Object[]{
				salaryIssuelDtlObj.getIssuedBy(),salaryIssuelDtlObj.getIssuedTime(),
				salaryIssuelDtlObj.getEmpId(),salaryIssuelDtlObj.getBranchId(),
				salaryIssuelDtlObj.getMonthId(),salaryIssuelDtlObj.getDeptId()}); 
	}
	
	return Boolean.TRUE;
}*/



	@Override
	public void saveItemOpeningStock(ItemOpeningStock itemOpeningStock,
			int size, HttpServletRequest request) throws Exception {
		
	
if( null != itemOpeningStock.getItemGroupId()){
	
	String deleteQuery="delete ItemOpeningStock where itemGroupId = ?" ;
		genericDao.updateRecordByQry(deleteQuery,  new Object[] {itemOpeningStock.getItemGroupId()});
	
	}
	ItemOpeningStock _stockObj = null;
		for (int i = 0;i<size;i++) {
			long itemId = Long.valueOf(request.getParameter("itemId_"+i)); 
			long itemGroupId = Long.valueOf(request.getParameter("itemGroupId_"+i));
			long stockAreaId = Long.valueOf(request.getParameter("stockAreaId_"+i));
			float openingStock = Float.valueOf(request.getParameter("openingStock_"+i));
			
			String effectDate = request.getParameter("effDateStr_"+i);
			Date effDt = Helper.getDateParameter(effectDate);
			
			_stockObj =  new ItemOpeningStock();
			_stockObj.setItemId(itemId);
			_stockObj.setItemGroupId(itemGroupId);
			_stockObj.setStockAreaId(stockAreaId);
			_stockObj.setOpeningStock(openingStock);
			_stockObj.setEffectiveDate(effDt);
			
			RecordModifier _Modifier = new RecordModifier();
			_Modifier.setCreatedBy(1L);
			_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
			_stockObj.setRecordModifier(_Modifier);
			_stockObj.setCompanyId(1L);
			_stockObj.setFinYearId(1L);
			
			genericDao.save(_stockObj);
			}
		
		}
		
	 public void saveItemRateSetting(ItemRateHdr _ItemRateHdr,
			 int size, HttpServletRequest request) throws Exception{
		 ItemRateDtl _settingDtlObj = null;
		 ItemRateHdr _settingObj = null;
			for (int i = 0;i<size;i++) {
			/*long itemGroupId = Long.valueOf(request.getParameter("itemGroupId_"+i));*/
			Integer minQty=Integer.valueOf(request.getParameter("minQty_"+i));
			Integer maxQty=Integer.valueOf(request.getParameter("maxQty_"+i));
			Float itemRate=Float.valueOf(request.getParameter("itemRate_"+i));
			Integer uomId=Integer.valueOf(request.getParameter("UOM_"+i));
				
				String effectDate = request.getParameter("effectiveDate_"+i);
				Date effDt = Helper.getDateParameter(effectDate);
				
				_settingObj =  new ItemRateHdr();
				
				/*_settingObj.setItemGroupId(itemGroupId);*/
				_settingObj.setEffectiveDate(effDt);
				_settingObj.setItemId(1L);
				_settingObj.setItemGroupId(1L);
				_settingObj.setEffectiveDate(new Date(System.currentTimeMillis()));
				
				RecordModifier _Modifier = new RecordModifier();
				_Modifier.setCreatedBy(1L);
				_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
				_settingObj.setRecordModifier(_Modifier);
				_settingObj.setCompanyId(1L);
				
				_settingDtlObj =  new ItemRateDtl();
				
				_settingDtlObj.setMinQty(minQty);
				_settingDtlObj.setMaxQty(maxQty);
				_settingDtlObj.setItemRate(itemRate);
				_settingDtlObj.setRateHdrId(_settingObj.getItemRateId());
				//_settingDtlObj.setUomId(uomId);
				
		 genericDao.save(_settingObj);
			}
	 }



	
	public void saveItemRtRequest(ItemRateHdr _ItemRateHdr,List<ItemRateDtlHistory> saveItemRateHis,
			HttpServletRequest request) throws Exception {
		
		if(saveItemRateHis != null){
			genericDao.saveAll(saveItemRateHis);
		}
		
		genericDao.save(_ItemRateHdr);
		
		String updateQry = "update ItemTaxDtl set itemRateHdrId = ? where itemId = ?";
		genericDao.updateRecordByQry(updateQry,  new Object[]{_ItemRateHdr.getItemRateId(),_ItemRateHdr.getItemId()});
		
	}


	public boolean savePurchaseInv(HttpServletRequest request,
			PurchaseInvoiceHdr _invoiceHdr) throws Exception {
		String pINumber = null;
		if(_invoiceHdr.getPurInvId() == null) {
			pINumber = genericDao.updateRefCode("PI", _invoiceHdr.getCompanyId(), _invoiceHdr.getBranchId(), _invoiceHdr.getFinYearId());
			_invoiceHdr.setPurInvNo(pINumber);
		} else {
			pINumber = _invoiceHdr.getPurInvNo();
		}
		if(null == pINumber || pINumber.isEmpty()){
			return false;
		}
		
		String updateGrnStatus = "update GrnHdr set grnStatus=0 where grnId=?";
		genericDao.updateRecordByQry(updateGrnStatus,  new Object[]{_invoiceHdr.getGrnId()});
		
		genericDao.save(_invoiceHdr);
		
		String deleteDtlQry = "delete PurchaseInvoiceDtl where purchaseInvHdrId is null";
		genericDao.updateRecordByQry(deleteDtlQry,  new Object[]{});
		
		String deleteDeductionQry = "delete PurchaseInvoiceDetuctDtl where purchaseInvHdrId is null";
		genericDao.updateRecordByQry(deleteDeductionQry, new Object[] {});
		
		return true;
	}
	
	public Boolean updatePICourierStatus(List<PICourierStatusDtl> pICourierDtlList) throws Exception {
		String updateQry = "update PurchaseInvoiceHdr set piCourierStatus = ?,courierDate=?,invoiceCopy=?,remarks=? where purInvId=?";
		for (PICourierStatusDtl piCourierStatusDtl : pICourierDtlList) {
			genericDao.updateRecordByQry(updateQry, new Object[] 
			{piCourierStatusDtl.getGrnCourierStatus2(),piCourierStatusDtl.getCourierDate(),piCourierStatusDtl.getInvCopy()
					,piCourierStatusDtl.getRemarks(),piCourierStatusDtl.getPurInvId()});
		}
		return true;
	}

}