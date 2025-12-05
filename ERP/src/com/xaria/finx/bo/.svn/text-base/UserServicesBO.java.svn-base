package com.xaria.finx.bo;

import java.sql.Timestamp;
import java.util.List;

import com.xaria.finx.model.ChangePassword;
import com.xaria.finx.model.LoginAudit;
import com.xaria.finx.model.ResetPassword;
import com.xaria.finx.model.UserMaster;
import com.xaria.finx.model.UserPasswordHistory;
import com.xaria.finx.model.UserSecuritySettings;

public interface UserServicesBO {

	
	public boolean saveUserBranch(UserMaster _userMaster,Boolean roleChange) throws Exception;
	
	public boolean saveUserUpdate(UserMaster _userMaster,long userId,Timestamp lastPwdReset,UserMaster _UserMaster) throws Exception;
	
	public boolean saveLoginAudit(LoginAudit _LoginAudit,UserMaster _UserMaster,Boolean lockAccount,
			 Boolean wrongAtmpt,int unsuccessattempt,Boolean inactiveAcc,Boolean forcePwdChange) throws Exception;
	
	public boolean saveChangePwd(ChangePassword _ChangePassword,UserPasswordHistory _UserPassword,
			 boolean deleteFlag,List<UserPasswordHistory> _UserPasswordList,UserSecuritySettings _UserSecuritySettings,long userNewId) throws Exception;
	
	public boolean saveResetPwd(ResetPassword _ResetPassword,long userNewId) throws Exception;
}
