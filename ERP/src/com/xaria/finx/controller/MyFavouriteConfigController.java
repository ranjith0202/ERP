package com.xaria.finx.controller;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.bo.ServicesBO;
import com.xaria.finx.common.NewLabelValue;
import com.xaria.finx.model.ModuleMaster;
import com.xaria.finx.model.MyFavouriteConfigDtl;
import com.xaria.finx.model.MyFavouriteConfigHdr;
import com.xaria.finx.model.RecordModifier;
import com.xaria.finx.model.RoleMaster;
import com.xaria.finx.model.RoleScreenAccess;
import com.xaria.finx.model.ScreenMaster;
import com.xaria.finx.util.Helper;

/**
 * 
 * @author Ram
 *
 */

public class MyFavouriteConfigController extends BaseController {
	
	protected GenericManager<MyFavouriteConfigHdr, Long> genericManager; 
	protected GenericManager <ScreenMaster,Long> formManager; 
	protected GenericManager <RoleMaster,Long> roleManager;
	protected GenericManager <ModuleMaster,Long> moduleManager;
	protected GenericManager <MyFavouriteConfigDtl,Long> myFavouriteManager;
	protected ServicesBO serviceManager;
	protected static MasterBO masterManager;
	
   protected static Logger _log = Logger.getLogger(MyFavouriteConfigController.class);
   
   /** 
    *  Method - Load Method
    */
  
   public ModelAndView loadMethod(HttpServletRequest request,HttpServletResponse response)
   		throws Exception {	   
		ModelAndView _ModelAndView = null;		
		Map<String, Object> _Map = new HashMap<String, Object>();
		try { 	
			clearAllError();
			MyFavouriteConfigHdr _myFavouriteConfigHdr = new MyFavouriteConfigHdr();
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request, _myFavouriteConfigHdr);
			BindException _BindException = new BindException(_myFavouriteConfigHdr,
					getCommandName(_myFavouriteConfigHdr));
			_ModelAndView = getModelViewObject("MyFavouriteConfig.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
    }
   
   /**
	 * Method save
	 * @param request
	 * @param response
	 * @param _myFavouriteConfigHdr
	 * @return
	 * @throws Exception
	 */
   	public ModelAndView save (HttpServletRequest request,HttpServletResponse response,
   			MyFavouriteConfigHdr _myFavouriteConfigHdr) throws Exception {
   		ModelAndView _ModelAndView =null;
   		Map<String, Object> _Map = new HashMap<String, Object>();
   		String succMsg = "";
   		try {
   			clearAllError();
   			RecordModifier _Modifier = new RecordModifier();
   			_Modifier.setCreatedTime(new Timestamp(System.currentTimeMillis()));
   			String errorMsgCode = "";
   			int count = 0,totalScreens=11;
   			int formSize = Integer.parseInt(request.getParameter("formListSize"));
   			SortedSet<MyFavouriteConfigDtl> MyFavouriteConfigDtlList = new TreeSet<MyFavouriteConfigDtl>();
   			
	   			for(int j=1;j<=formSize;j++) {
	   				
	   				MyFavouriteConfigDtl _MyFavouriteConfigDtl = new MyFavouriteConfigDtl();
	   				
	   				if(request.getParameter("userView_"+j)!=null && 
	   						(request.getParameter("userView_"+j)!="")){
	   					 count +=1;
		   				if(checkNotNull(request,"displayOrder_"+j)) {
		   					
		   					
		   					
								if(checkNotNull(request,"favouriteDtlId"+j)) {
				   					_MyFavouriteConfigDtl.setFavouriteDtlId
				   					(Long.valueOf(request.getParameter("favouriteDtlId"+j).trim()));
				   				}
								if(checkNotNull(request,"favouriteId"+j)) {
				   					_MyFavouriteConfigDtl.setFavouriteId
				   					(Long.valueOf(request.getParameter("favouriteId"+j).trim()));
				   				}
								if(checkNotNull(request,"roleId"+j)) {
				   					_MyFavouriteConfigDtl.setRoleId
				   					(Long.valueOf(request.getParameter("roleId"+j).trim()));
				   				}
			   				_MyFavouriteConfigDtl.setFormId(Long.valueOf(request.getParameter("formId"+j)));
			   				_MyFavouriteConfigDtl.setDisplayOrder(Long.valueOf(request.getParameter("displayOrder_"+j)));
			   				_MyFavouriteConfigDtl.setFavouriteConfigHdrObj(_myFavouriteConfigHdr);
			   				MyFavouriteConfigDtlList.add(_MyFavouriteConfigDtl);
		   				}
	   				}
	   			}
   			_myFavouriteConfigHdr.setMyFavouriteConfigDtlsList(MyFavouriteConfigDtlList);
   			_myFavouriteConfigHdr.setUserId(fetchUserID(request));
   			_myFavouriteConfigHdr.setRecordModifier(_Modifier);
   			errorMsgCode = "Myfavourite.configuration";
   			
   			if(_myFavouriteConfigHdr.getFavouriteId() == null){
   				succMsg = "myFavourite.save";
			}else {
				succMsg = "myFavourite.update";
			}
   			
   			if (count>=totalScreens) {
				addErrorMessage(Helper.getDynamicMessage(errorMsgCode,
						new String[] {}));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map, request, _myFavouriteConfigHdr);
			}  else {
				
	   			// Call Method - Save Myfavourite Configuration
				serviceManager.saveMyFavour(_myFavouriteConfigHdr);
				_Map = new HashMap<String, Object>();
				_Map.put("successMsg", Helper.getDynamicMessage(succMsg, new String[] {}));
				
				//Call method - getDefaultValues
				getDefaultValues(_Map, request, _myFavouriteConfigHdr);
			}
   		   BindException _BindException = new BindException(_myFavouriteConfigHdr,
					getCommandName(_myFavouriteConfigHdr));			
   		   _ModelAndView = getModelViewObject("MyFavouriteConfig.jsp", _Map,request,response);			
   		   _ModelAndView.addAllObjects(_BindException.getModel());
   		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		return _ModelAndView;
} 
   	/**
	 * Method getDefaultValues
	 * @param _Map
	 * @param request
	 * @throws Exception
	 */
   	private void getDefaultValues(Map<String, Object>  _Map,HttpServletRequest request,
       	 MyFavouriteConfigHdr _MyFavouriteConfigHdr) throws Exception { 
   		   	    
    	List<MyFavouriteConfigDtl> myFavouriteConfigDtlsList = new ArrayList<MyFavouriteConfigDtl>();
    	List<MyFavouriteConfigDtl> dummyList = new ArrayList<MyFavouriteConfigDtl>();
    	  
       	RoleMaster _RoleMaster = roleManager.getSingleRecordByQuery("GET_ROLE_MASTER", new String[]{"roleCodeParam"}, new String[]{
       			getSessionString(request, "USER_ROLE")}); 
       	 
       	Set<RoleScreenAccess> screenListNew = _RoleMaster.getRoleScreenList();
       	
       	List<NewLabelValue> screenListNewLable = masterManager.getScreenListNewLabelBean();
       	
       	List<NewLabelValue> showFormList = new ArrayList<NewLabelValue>();
       	
   		if(screenListNew != null) {
   			for (RoleScreenAccess roleScreenAccess : screenListNew) {
   				
   				for (NewLabelValue newLabelValue : screenListNewLable) {
   				
   					if(newLabelValue.getLableValue().equals(roleScreenAccess.getScreenId())) {
   						showFormList.add(newLabelValue);
   					}
   				}
   			}
   		}
   		
   		String formAllRec = "from  ScreenMaster order by formName asc";
   		 List<ScreenMaster> formList = formManager.getRecordsHQLRaw(formAllRec, null);
   		 
   		 for (ScreenMaster formMaster : formList) {
   			 for (NewLabelValue newLabelValue : showFormList) {
   				 if(formMaster.getFormId().equals(newLabelValue.getLableValue())){
   					 MyFavouriteConfigDtl _newDtl = new MyFavouriteConfigDtl();
   					 _newDtl.setFormId(formMaster.getFormId());
   					 _newDtl.setFormName(formMaster.getFormName());
   					 dummyList.add(_newDtl);
   				 }
   			 }
   		}
       List<MyFavouriteConfigDtl> myFavouriteConfigDtlsOldList = null;
       myFavouriteConfigDtlsOldList = 
       	myFavouriteManager.getManyRecordByQueryObject("GET_MY_FAVOURITE_DETAILS", 
       						new String[]{"userIdParam"}, 
       						new Object[]{fetchUserID(request)});
      
   		
      if(myFavouriteConfigDtlsOldList!=null && !myFavouriteConfigDtlsOldList.isEmpty()){
   	   
   	   for (MyFavouriteConfigDtl dummyValue : dummyList) {
   		   MyFavouriteConfigDtl _myFavouriteConfigDtl = new MyFavouriteConfigDtl();
   		   Boolean myFavourite = Boolean.TRUE;
   		   
   		   for(MyFavouriteConfigDtl favouriteConfigDtl : myFavouriteConfigDtlsOldList) {
   			  
   			   _myFavouriteConfigDtl.setRoleId(favouriteConfigDtl.getRoleId());
   				if(favouriteConfigDtl.getFormId().equals(dummyValue.getFormId())){
   					_myFavouriteConfigDtl.setFormId(favouriteConfigDtl.getFormId());
   					_myFavouriteConfigDtl.setFormName(dummyValue.getFormName());
   					_myFavouriteConfigDtl.setDisplayOrder(favouriteConfigDtl.getDisplayOrder());
   					_myFavouriteConfigDtl.setFavouriteDtlId(favouriteConfigDtl.getFavouriteDtlId());
   					myFavourite = Boolean.FALSE;
   					myFavouriteConfigDtlsList.add(_myFavouriteConfigDtl);
   				}
   			}
   		   
   			if(myFavourite) {
   				_myFavouriteConfigDtl.setFormId(dummyValue.getFormId());
   				 _myFavouriteConfigDtl.setFormName(dummyValue.getFormName());
   				myFavouriteConfigDtlsList.add(_myFavouriteConfigDtl);
   			}
   		} 
   		_MyFavouriteConfigHdr.setFavouriteId(myFavouriteConfigDtlsOldList.get(0).getFavouriteId());
   		}else {
   				for (int i = 0; i <dummyList.size(); i++) {
   					MyFavouriteConfigDtl _myFavouriteConfigDtl = new MyFavouriteConfigDtl();
   					_myFavouriteConfigDtl.setFormId(dummyList.get(i).getFormId());
   					_myFavouriteConfigDtl.setFormName(dummyList.get(i).getFormName());
   					_myFavouriteConfigDtl.setRoleId(_RoleMaster.getRoleId());
   					myFavouriteConfigDtlsList.add(_myFavouriteConfigDtl);
   				}
   			}
   			
      _Map.put("myFavouriteConfigDtlsList", myFavouriteConfigDtlsList);
      _Map.put("myFavouriteConfigDtlsListSize", myFavouriteConfigDtlsList.size());
      
      List<String> myFavMsgList = new  ArrayList<String>();
   	
      myFavMsgList.add(Helper.getDynamicMessage("Common.myFavoriteMaxScreen",
   			new String[] {String.valueOf(10)}));
   	
   	_Map.put("myFavMsgList", myFavMsgList);
   	}

   public GenericManager<MyFavouriteConfigHdr, Long> getGenericManager() {
			return genericManager;
	}
	
	public void setGenericManager(GenericManager<MyFavouriteConfigHdr, Long> genericManager) {
			this.genericManager = genericManager;
	}

 

	public GenericManager<ScreenMaster, Long> getFormManager() {
		return formManager;
	}


	public void setFormManager(GenericManager<ScreenMaster, Long> formManager) {
		if (null != formManager) {
			this.formManager = formManager;
		} else {
			this.formManager = null;
		}
	}

	public GenericManager<MyFavouriteConfigDtl, Long> getMyFavouriteManager() {
		return myFavouriteManager;
	}

	public void setMyFavouriteManager(
			GenericManager<MyFavouriteConfigDtl, Long> myFavouriteManager) {
		if (null != myFavouriteManager) {
			this.myFavouriteManager = myFavouriteManager;
		} else {
			this.myFavouriteManager = null;
		}
	}

	public ServicesBO getServiceManager() {
		return serviceManager;
	}

	public void setServiceManager(ServicesBO serviceManager) {
		if (null != serviceManager) {
			this.serviceManager = serviceManager;
		} else {
			this.serviceManager = null;
		}
	}

	public static MasterBO getMasterManager() {
		return masterManager;
	}

	public static void setMasterManager(MasterBO masterManager) {
		if (null != masterManager) {
			MyFavouriteConfigController.masterManager = masterManager;
		} else {
			MyFavouriteConfigController.masterManager = null;
		}
	}

	public GenericManager<RoleMaster, Long> getRoleManager() {
		return roleManager;
	}

	public void setRoleManager(GenericManager<RoleMaster, Long> roleManager) {
		if (null != roleManager) {
			this.roleManager = roleManager;
		} else {
			this.roleManager = null;
		}
	
	}

	public GenericManager<ModuleMaster, Long> getModuleManager() {
		return moduleManager;
	}

	public void setModuleManager(GenericManager<ModuleMaster, Long> moduleManager) {
		if (null != moduleManager) {
			this.moduleManager = moduleManager;
		} else {
			this.moduleManager = null;
		}
	}

	
	

	

	

	
	
	
}