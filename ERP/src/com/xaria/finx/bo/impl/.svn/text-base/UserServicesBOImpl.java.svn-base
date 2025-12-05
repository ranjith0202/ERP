package com.xaria.finx.bo.impl;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.UserAudittrailService;
import com.xaria.finx.bo.UserServicesBO;
import com.xaria.finx.dao.GenericDao;
import com.xaria.finx.model.ChangePassword;
import com.xaria.finx.model.LoginAudit;
import com.xaria.finx.model.RecordModifier;
import com.xaria.finx.model.ResetPassword;
import com.xaria.finx.model.RoleMaster;
import com.xaria.finx.model.UserAudittrail;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.model.UserPasswordHistory;
import com.xaria.finx.model.UserSecuritySettings;
import com.xaria.finx.util.Helper;
import com.xaria.finx.util.XTCryptoService;
import com.xaria.lionerp.model.BranchMaster;

/**
 * 
 * @author Sathish
 *
 */

public class UserServicesBOImpl extends BaseBO implements UserServicesBO {

	protected GenericDao<Object, Long> genericUserDao;
	protected UserAudittrailService userAuditManager;
	protected MasterBO masterManager;
	//protected GenericDaoAcc<Object, Long> genricDAOAcc;
	
	public UserServicesBOImpl(GenericDao<Object, Long> genericUserDao) {
		this.genericUserDao=genericUserDao;
	} 

/*
	public GenericDaoAcc<Object, Long> getGenricDAOAcc() {
		return genricDAOAcc;
	}




	public void setGenricDAOAcc(GenericDaoAcc<Object, Long> genricDAOAcc) {
		this.genricDAOAcc = genricDAOAcc;
	}
*/

	
	public UserAudittrailService getUserAuditManager() {
		return userAuditManager;
	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}

	public void setUserAuditManager(UserAudittrailService userAuditManager) {
		this.userAuditManager = userAuditManager;
	}

	/**
	 * Method saveUserBranch
	 * Description : Here we are save to particular user access to branches and 
	 * maintained to the password history.
	 */
	public boolean saveUserBranch(UserMaster _userMaster,Boolean roleChange) throws Exception {
		
		/* Audit logic - Begins */
		RecordModifier _RecordModifier =  _userMaster.getRecordModifier();
		UserMaster OldUserObj = new UserMaster();
		UserAudittrail _RefUserAudittrail = new UserAudittrail(); 
		StringBuilder brOldList=new StringBuilder();
		if(null!=_userMaster.getUserId()) {
			
			if(roleChange) {
				 Map<String, Object> hqlParamMap = new HashMap<String, Object>();
				 String fetchFavList = "select favouriteId from MyFavouriteConfigHdr where userId=:userIdParam"; 
				 hqlParamMap.put("userIdParam",_userMaster.getUserId());
				
				 List favouriteList = genericUserDao.getRecordsHQLRaw(fetchFavList,hqlParamMap);
				 Long hdrId=0L;
				for (Object object : favouriteList) {					
					hdrId = (Long) object;
				}				
				
				genericUserDao.updateRecordByQry("delete MyFavouriteConfigDtl where  favouriteId=? ",
						new Object[] {hdrId}); 
				genericUserDao.updateRecordByQry("delete MyFavouriteConfigHdr where  userId=? ",
						new Object[] {_userMaster.getUserId()}); 
			 
			}			
		
			//Call Dao method - get
			OldUserObj = (UserMaster)genericUserDao.get(UserMaster.class,
					_userMaster.getUserId());
			
			//Call Dao method - evict
			OldUserObj = (UserMaster) genericUserDao.evict(OldUserObj);
			
			_RecordModifier.setCreatedBy(_RecordModifier.getModifiedBy());
			_RecordModifier.setCreatedTime(_RecordModifier.getModifiedTime());
			
			_RefUserAudittrail.setOperationId(2);		
	
		} else {
			_RefUserAudittrail.setOperationId(1);
		}
		
		//Call method - save
		genericUserDao.save(_userMaster); 
	
		
		/* User Audit Trail Code Start */	
		
		_RefUserAudittrail.setUserId(_userMaster.getUserId());
		_RefUserAudittrail.setRecordModifier(_RecordModifier);
		
		userAuditManager.saveUserAduit("login_id", OldUserObj.getUserName(),
				_userMaster.getUserName(), _RefUserAudittrail);
		
		userAuditManager.saveUserAduit("user_name", OldUserObj.getShortName(),
				_userMaster.getShortName(), _RefUserAudittrail);
		
		String newUserType = "", oldUserType = "";
		
		if(null!= OldUserObj.getUserType()){
			if(OldUserObj.getUserType().equals('M')){
				oldUserType = "Manager";
			}else if(OldUserObj.getUserType().equals('B')){
				oldUserType = "Branch User";
			}else{
				oldUserType = "Admin";
			}	
		}
		if(_userMaster.getUserType().equals('M')){
			newUserType = "Manager";
		}else if(_userMaster.getUserType().equals('B')){
			newUserType = "Branch User";
		}else{
			newUserType = "Admin";
		}
		userAuditManager.saveUserAduit("user_type", oldUserType, newUserType, _RefUserAudittrail);
		
		String newRole = "",oldRole="";
		RoleMaster newRoleObj = new RoleMaster();
		if(_userMaster.getRoleId() != null){
			
			newRoleObj = (RoleMaster)genericUserDao.get(RoleMaster.class,_userMaster.getRoleId());
			newRole = newRoleObj.getRoleCode();
		}
		if(OldUserObj.getRoleId() != null){
			newRoleObj = (RoleMaster)genericUserDao.get(RoleMaster.class,OldUserObj.getRoleId());
			oldRole = newRoleObj.getRoleCode();
		}		
		userAuditManager.saveUserAduit("role_id",oldRole,newRole, _RefUserAudittrail);
		
	
		String newBranch = "",oldBranch="";
		BranchMaster newUpdateObj = new BranchMaster();
		if(_userMaster.getHomeBranch() != null){			
			newUpdateObj = (BranchMaster)genericUserDao.get(BranchMaster.class,_userMaster.getHomeBranch());
			newBranch = newUpdateObj.getBranchName();
		}
		
		if(OldUserObj.getHomeBranch() != null){			
			newUpdateObj = (BranchMaster)genericUserDao.get(BranchMaster.class,OldUserObj.getHomeBranch());
			oldBranch = newUpdateObj.getBranchName();
		}		
		userAuditManager.saveUserAduit("home_branch",oldBranch,newBranch, _RefUserAudittrail);
		
		userAuditManager.saveUserAduit("user_status", Helper.getKeyDesc("common_status", String.valueOf(OldUserObj.getStatus())),
				Helper.getKeyDesc("common_status", String.valueOf(_userMaster.getStatus())), _RefUserAudittrail);
		
		/* User Audit Trail Code Ends */
		
		return Boolean.TRUE;
	}
	
	
	public boolean saveUserUpdate(UserMaster _userMaster,long userId,Timestamp lastPwdReset,UserMaster _UserMaster) throws Exception {
		
		RecordModifier _RecordModifier = new RecordModifier();
		UserMaster OldUpdateObj = new UserMaster();
		UserAudittrail _RefUserAudittrail = new UserAudittrail(); 
		
		if(null != _userMaster.getUserId()) {
			
			//Call Dao method - get
			OldUpdateObj = (UserMaster)genericUserDao.get(UserMaster.class,
					_userMaster.getUserId());			
			//Call Dao method - evict
			OldUpdateObj = (UserMaster) genericUserDao.evict(OldUpdateObj);
			
			_RecordModifier.setCreatedBy(userId);
			_RecordModifier.setCreatedTime(lastPwdReset);
			_RefUserAudittrail.setOperationId(3);
		}
		
		if(_userMaster.getStatus() == 1) {   
			
			 if(_UserMaster.getReasonForLock() == 2) {
				 
				 genericUserDao.updateRecordByQry("update UserMaster set reasonForLock = '0'," +
				 		" status = '1',wrongAttmpt = '0',remarks = ?,userName = ?,recordModifier.modifiedBy = ?," +
				 		" recordModifier.modifiedTime = ?,lastLoginTime = ? where userId = ?",
							new Object[] {_userMaster.getRemarks(),_userMaster.getUserName(),_userMaster.getUserId(),
						                  lastPwdReset,lastPwdReset,_userMaster.getUserId()}); 
			 }else{
				 
				 genericUserDao.updateRecordByQry("update UserMaster set reasonForLock = '0'," +
				 		" status = '1',wrongAttmpt = '0',remarks = ?,userName = ?,recordModifier.modifiedBy = ?," +
				 		" recordModifier.modifiedTime = ? where userId = ?",
							new Object[] {_userMaster.getRemarks(),_userMaster.getUserName(),_userMaster.getUserId(),
						                  lastPwdReset,_userMaster.getUserId()}); 
			 }			 
			 
		}else {
			
			genericUserDao.updateRecordByQry("update UserMaster set reasonForLock = '1'," +
			 		" status = '0',remarks = ?,userName = ?,recordModifier.modifiedBy = ?," +
			 		" recordModifier.modifiedTime = ? where userId = ?",
						new Object[] {_userMaster.getRemarks(),_userMaster.getUserName(),_userMaster.getUserId(),
					                  lastPwdReset,_userMaster.getUserId()}); 			 
			 
		}
		
		_RefUserAudittrail.setUserId(_userMaster.getUserId());
		_RefUserAudittrail.setRecordModifier(_RecordModifier);
		
		userAuditManager.saveUserAduit("user_name", OldUpdateObj.getUserName(),
				_userMaster.getUserName(), _RefUserAudittrail);
				
		userAuditManager.saveUserAduit("user_status", Helper.getKeyDesc("common_status", String.valueOf(OldUpdateObj.getStatus())),
				Helper.getKeyDesc("common_status", String.valueOf(_userMaster.getStatus())), _RefUserAudittrail);
		
		userAuditManager.saveUserAduit("remarks", OldUpdateObj.getRemarks(),
				_userMaster.getRemarks(), _RefUserAudittrail);
		
		return Boolean.TRUE;
	}

	/**
	 * Method updating User Master and Login Audit by Login 
	 * 
	 */
	public boolean saveLoginAudit(LoginAudit _LoginAudit,UserMaster _UserMaster,
		Boolean lockAccount,Boolean wrongAtmpt,int unsuccessattempt,Boolean inactiveAcc,Boolean forcePwdChange) throws Exception {
	
		
		/*CostCenter _Center = new CostCenter();
		
		_Center.setCompanyId(10L);
		_Center.setCostCenterCode("111");
		_Center.setCostCenterNameArabic("111");
		_Center.setCostCenterNameEng("111");
		_Center.setStatus(1);*/
		
		//genricDAOAcc.save(_Center);
	
		if(wrongAtmpt) {			
			if(lockAccount) {
				genericUserDao.updateRecordByQry("update UserMaster set status=0,wrongAttmpt=?,reasonForLock=3 where userId=?",
				new Object[] {unsuccessattempt,_UserMaster.getUserId() });
			} else {
				genericUserDao.updateRecordByQry("update UserMaster set wrongAttmpt=? where userId=?",
						new Object[] {unsuccessattempt,_UserMaster.getUserId() });
			}
		} else  if(inactiveAcc) {			
			genericUserDao.updateRecordByQry("update UserMaster set status=0,reasonForLock=2 where userId=?",
					new Object[] {_UserMaster.getUserId() });			
		} else if (forcePwdChange) {
			genericUserDao.updateRecordByQry("update UserMaster set pwdStatus='Y' where userId=?",
			 new Object[] {_UserMaster.getUserId() });		
		} else {
			if(_UserMaster.getVisitOnce().equals('N')){
				String updateQuery ="update UserMaster set lastLoginTime=?," +
						" wrongAttmpt=0,visitOnce='Y' where userId=? ";
				
				genericUserDao.updateRecordByQry(updateQuery, 
						new Object[]{Helper.getCurrentDateTime(),_UserMaster.getUserId()});
			}else{
				String updateQuery ="update UserMaster set lastLoginTime=?," +
						" wrongAttmpt=0 where userId=? ";
				
				genericUserDao.updateRecordByQry(updateQuery,
						new Object[]{Helper.getCurrentDateTime(),_UserMaster.getUserId()});
			}
		} 
		
		genericUserDao.save(_LoginAudit);
		
		return Boolean.TRUE;
	}
	
	
	/**
	 * Method saveResetPwd
	 * Description - update UserMaster
	 */
	public boolean saveResetPwd(ResetPassword _ResetPassword,long userNewId) throws Exception {
		
		String password = XTCryptoService.encrypt(_ResetPassword.getNewPassword());
		Long userOldId = _ResetPassword.getUserId();
		Timestamp lastPwdReset = new Timestamp(System.currentTimeMillis());
		
		//Query - for update UserMaster
		genericUserDao.updateRecordByQry("update UserMaster set password=?,lastPwdReset=?," +
				" pwdStatus='Y',recordModifier.modifiedBy=?,recordModifier.modifiedTime=? where userId=?",
				new Object[] {password,lastPwdReset,userOldId,lastPwdReset,userOldId});
		
		RecordModifier _RecordModifier = new RecordModifier();
		ResetPassword OldRstPwdObj = new ResetPassword();
		UserAudittrail _RefUserAudittrail = new UserAudittrail(); 
		
		if(null != _ResetPassword.getUserId()) {
					
			//Call Dao method - get
			OldRstPwdObj = (ResetPassword)genericUserDao.get(ResetPassword.class,
					_ResetPassword.getUserId());
			
			//Call Dao method - evict
			OldRstPwdObj = (ResetPassword) genericUserDao.evict(OldRstPwdObj);
			
			_RecordModifier.setCreatedBy(userNewId);
			_RecordModifier.setCreatedTime(lastPwdReset);
			
			_RefUserAudittrail.setOperationId(4);
			
		}
				
		_RefUserAudittrail.setUserId(_ResetPassword.getUserId());
		_RefUserAudittrail.setRecordModifier(_RecordModifier);
		
		userAuditManager.saveUserAduit("user_name", OldRstPwdObj.getUserName(),
				_ResetPassword.getUserName(), _RefUserAudittrail);
		
		userAuditManager.saveUserAduit("Password", "",
				"Password reset by admin", _RefUserAudittrail);
		
		return Boolean.TRUE;
	}
	
	
	/**
	 * Method saveChangePwd
	 * Description : Here we are save to particular user access to branches and 
	 * maintained to the password history.
	 */
	public boolean saveChangePwd(ChangePassword _ChangePassword,UserPasswordHistory _UserPassword,
			 boolean deleteFlag,List<UserPasswordHistory> _UserPasswordList,
			 UserSecuritySettings _UserSecuritySettings,long userNewId) throws Exception {
		
		String password = XTCryptoService.encrypt(_ChangePassword.getNewPassword());
		Long userId = _ChangePassword.getUserId();
		Timestamp lastPwdReset = new Timestamp(System.currentTimeMillis());
		
		//Call Method - updateRecordByQry for deleting the first password in the history table	
		if(_UserSecuritySettings.getSecurityType() == 1 && null != _UserSecuritySettings.getPwdNonRep()) {
			if(_UserPasswordList.size() >= _UserSecuritySettings.getPwdNonRep()) {
				
				genericUserDao.updateRecordByQry(" delete UserPasswordHistory where pwdListId=?",
						new Object[] {_UserPasswordList.get(0).getPwdListId()});				
			}
			genericUserDao.save(_UserPassword);
		}			
		
		genericUserDao.updateRecordByQry(" update UserMaster set password=?,lastPwdReset=?," +
				" pwdStatus='N',visitOnce='Y' where userId=?",new Object[] {password,lastPwdReset,userId });
		
		RecordModifier _RecordModifier = new RecordModifier();
		UserMaster OldCngPwdObj = new UserMaster();
		UserAudittrail _RefUserAudittrail = new UserAudittrail(); 
		
		if(null != _ChangePassword.getUserId()) {
					
			//Call Dao method - get
			OldCngPwdObj = (UserMaster)genericUserDao.get(UserMaster.class,
					_ChangePassword.getUserId());
			
			//Call Dao method - evict
			OldCngPwdObj = (UserMaster) genericUserDao.evict(OldCngPwdObj);
			
			_RecordModifier.setCreatedBy(userNewId);
			_RecordModifier.setCreatedTime(lastPwdReset);
			
			_RefUserAudittrail.setOperationId(5);
			
		}
		
		_RefUserAudittrail.setUserId(_ChangePassword.getUserId());
		_RefUserAudittrail.setRecordModifier(_RecordModifier);
		
		userAuditManager.saveUserAduit("Password", "",
				"Password changed by user", _RefUserAudittrail);
		
		return Boolean.TRUE;
	}
	
	
}