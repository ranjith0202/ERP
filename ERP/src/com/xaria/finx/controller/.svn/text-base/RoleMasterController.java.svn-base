package com.xaria.finx.controller;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.common.NewLabelValue;
import com.xaria.finx.model.RecordModifier;
import com.xaria.finx.model.RoleMaster;
import com.xaria.finx.model.RoleScreenAccess;
import com.xaria.finx.util.Helper;

public class RoleMasterController extends BaseController {

	protected GenericManager<RoleMaster, Long> genericManager; 
	protected GenericManager<RoleScreenAccess, Long> roleScrManager; 
	protected MasterBO masterManager;
	protected ServicesBO serviceManager;
	protected GenericManager<RoleScreenAccess, Long> roleAccessManager; 
	protected static Logger _log = Logger.getLogger(RoleMasterController.class);
	 
	public ModelAndView loadMethod(HttpServletRequest request,
		HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {			
			clearAllError();
			RoleMaster _RoleMaster = new RoleMaster();
			getDefaultValues(_Map,null);
			_RoleMaster.setRoleStatus(1);
			
			BindException _BindException = new BindException(_RoleMaster,
					getCommandName(_RoleMaster));
			_ModelAndView = getModelViewObject("RoleMaster.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}	
	
	public ModelAndView save(HttpServletRequest request,
		HttpServletResponse response, RoleMaster _RoleMaster) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		String succMsg = "";
		try {
			clearAllError();
			boolean duplicateFlag = Boolean.FALSE;
			
			List<Long>  oldRoleId= new ArrayList<Long>();
			
			
			List<String> columnNames = new ArrayList<String>();
			columnNames.add("roleCode");
			List<String> valuesList = new ArrayList<String>();
			valuesList.add(_RoleMaster.getRoleCode());

			if (_RoleMaster.getRoleId() == null) {				
				duplicateFlag = genericManager.isDuplicateRecord("RoleMaster",
						columnNames, valuesList, null, null);
				
				RecordModifier _Modifier = new RecordModifier();
				
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(new Timestamp(System
						.currentTimeMillis()));
				_RoleMaster.setRecordModifier(_Modifier);
				succMsg = "Role.Save";
			} else {				
				List<String> idColumnNames = new ArrayList<String>();
				idColumnNames.add("roleId");
				List<String> idValuesList = new ArrayList<String>();
				idValuesList.add(_RoleMaster.getRoleId().toString());
				
				duplicateFlag = genericManager.isDuplicateRecord("RoleMaster",
						columnNames, valuesList, idColumnNames, idValuesList);
				RecordModifier _Modifier = new RecordModifier();
				
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(new Timestamp(System
						.currentTimeMillis()));
				_RoleMaster.setRecordModifier(_Modifier);
				succMsg = "Role.Update";
			}
			if (duplicateFlag) {
				addErrorMessage(Helper.getDynamicMessage(
						"Role.duplicateProject", new String[] { _RoleMaster.getRoleCode() }));
				if (_RoleMaster.getScreenName() != null) {
					String[] scrIds = _RoleMaster.getScreenName();
					Set<RoleScreenAccess> roleAcessList = new HashSet<RoleScreenAccess>();

					for (String scrId : scrIds) {
						RoleScreenAccess _ScreenAccess = new RoleScreenAccess();
						_ScreenAccess.setScreenId(Long.parseLong(scrId));
						_ScreenAccess.setRoleObj(_RoleMaster);
						roleAcessList.add(_ScreenAccess);
					}
					_RoleMaster.setRoleScreenList(roleAcessList);
				}
				getDefaultValues(_Map, _RoleMaster.getRoleId());
				BindException _BindException = new BindException(_RoleMaster,
						getCommandName(_RoleMaster));
				_ModelAndView = getModelViewObject("RoleMaster.jsp", _Map,request,response);
				_ModelAndView.addAllObjects(_BindException.getModel());
		
				return _ModelAndView;
			} else {
				if (_RoleMaster.getScreenName() != null) {
					String[] scrIds = _RoleMaster.getScreenName();
					Set<RoleScreenAccess> roleAcessList = new HashSet<RoleScreenAccess>();

					for (String scrId : scrIds) {
						RoleScreenAccess _ScreenAccess = new RoleScreenAccess();
						_ScreenAccess.setScreenId(Long.parseLong(scrId));
						_ScreenAccess.setRoleObj(_RoleMaster);
						roleAcessList.add(_ScreenAccess);
					}
					_RoleMaster.setRoleScreenList(roleAcessList);
				} else {
					if (_RoleMaster.getRoleScreenList() != null) {
						_RoleMaster.getRoleScreenList().clear();
					}
				}
				
				
				if (null!=_RoleMaster.getRoleId()) {	
				String oldRoleAccess = "select screenId from RoleScreenAccess where roleId=:roleIdParam"; 
				_Map.put("roleIdParam",_RoleMaster.getRoleId());
				
				List oldRoleScreenList= roleScrManager.getRecordsHQLRaw(oldRoleAccess, _Map);
				
				for (Object object : oldRoleScreenList) {
					Long oldId = (Long) object;
					oldRoleId.add(oldId);
				}
				
				}
                     
			    serviceManager.saveRole(_RoleMaster,null, request,oldRoleId);
				
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg,
						new String[] { _RoleMaster.getRoleCode() }));
				
				
				
				
				_RoleMaster = new RoleMaster();
				_RoleMaster.setRoleStatus(1);
			}
			getDefaultValues(_Map,null);
			
			BindException _BindException = new BindException(_RoleMaster,
					getCommandName(_RoleMaster));
			_ModelAndView = getModelViewObject("RoleMaster.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}

	public ModelAndView editRoleMasterMethod(HttpServletRequest request,
		HttpServletResponse response, RoleMaster _RoleMaster) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();
			_RoleMaster = genericManager.get(RoleMaster.class, _RoleMaster
					.getRoleId());				 
			
			getDefaultValues(_Map, _RoleMaster.getRoleId());
			BindException _BindException = new BindException(_RoleMaster,
					getCommandName(_RoleMaster));
			_ModelAndView = getModelViewObject("RoleMaster.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}
		return _ModelAndView;
	}

	private void getDefaultValues(Map<String, Object> _Map,Long roleId) throws Exception {

		List<NewLabelValue> screenListNewLable = masterManager.getScreenListNewLabelBean(); 
		
		if(null != roleId) {
		StringBuilder appQuery = new StringBuilder(" from  RoleScreenAccess where roleId =  "+roleId );
		List<RoleScreenAccess> screenListNew = roleAccessManager.getRecordsHQLRaw(appQuery.toString(), _Map); 
		
			for (RoleScreenAccess roleScreenAccess : screenListNew) {
				
				for (NewLabelValue newLabelValue : screenListNewLable) {
				
					if(newLabelValue.getLableValue().equals(roleScreenAccess.getScreenId())) {
						newLabelValue.setIsTrue(Boolean.TRUE);
					}
				}
			}
		}
		
		_Map.put("screenListNew", screenListNewLable);
		_Map.put("screenListNewSize", screenListNewLable.size());
		_Map.put("statusList", Helper.getKeyList("common_status", null, null));
	}

	public GenericManager<RoleMaster, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(
			GenericManager<RoleMaster, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		this.serviceManager = serviceManager;
	}

	public GenericManager<RoleScreenAccess, Long> getRoleScrManager() {
		return roleScrManager;
	}

	public void setRoleScrManager(
			GenericManager<RoleScreenAccess, Long> roleScrManager) {
		this.roleScrManager = roleScrManager;
	}

	public GenericManager<RoleScreenAccess, Long> getRoleAccessManager() {
		return roleAccessManager;
	}

	public void setRoleAccessManager(
			GenericManager<RoleScreenAccess, Long> roleAccessManager) {
		this.roleAccessManager = roleAccessManager;
	}
	
	

}
