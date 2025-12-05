package com.xaria.finx.bo.impl;

import org.apache.log4j.Logger;

import com.xaria.finx.bo.UserAudittrailService;
import com.xaria.finx.dao.GenericDao;
import com.xaria.finx.model.UserAudittrail;

public class UserAudittrailServiceImpl extends BaseBO implements UserAudittrailService {
	
	protected static Logger _log = Logger.getLogger(UserAudittrailServiceImpl.class);
	
	protected GenericDao<UserAudittrail, Long> genericUatsDAO;
	
	public UserAudittrailServiceImpl(GenericDao<UserAudittrail, Long> genericMatDAO) {
		this.genericUatsDAO=genericMatDAO;
	}  
		
	public void saveUserAduit(String fieldName,Object oldValue,Object newValue,
		UserAudittrail _HdrUserAudittrail) throws Exception {
		
		if(null == oldValue) {
			oldValue = "";
		}
		if(null == newValue) {
			newValue = "";
		}
		if(!newValue.equals(oldValue)) {
						
			UserAudittrail _UserAudittrail = new UserAudittrail(_HdrUserAudittrail);
			_UserAudittrail.setFieldName(fieldName);
			_UserAudittrail.setFieldNewValue(newValue.toString());
			_UserAudittrail.setFieldOldValue(oldValue.toString());
			
			genericUatsDAO.save(_UserAudittrail);
		}
			
	}
		
}
