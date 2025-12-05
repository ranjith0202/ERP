package com.xaria.lionerp.controller;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import com.xaria.finx.common.LabelValue;
import com.xaria.finx.common.XtObjectFactory;
import com.xaria.finx.util.Helper;
import com.xaria.lionerp.model.ItemGroup;
import com.xaria.lionerp.model.ItemRateDtl;
import com.xaria.lionerp.model.ItemRateHdr;
import com.xaria.lionerp.model.PurchaseReqDtl;
import com.xaria.lionerp.model.PurchaseReqHdr;
import com.xaria.lionerp.model.RecordModifier;



/**
 * 
 * @author Beer
 *
 */
public class ItemRateSettingController extends BaseController {

	protected GenericManager<ItemRateHdr, Long> genericManager;
	
	protected  MasterBO masterManager;
	protected static Logger _log = Logger.getLogger(ItemRateSettingController.class);
	private ServicesBO serviceManager;
	int GRID_DEFAULT_ROWS = Helper.getApplicationParamInt("COMMON_GRID_DEFAULT_ROWS");
	/**
	 * Method loadMethod
	 */
	public ModelAndView loadMethod(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		try {
			clearAllError();
			ItemRateHdr _ItemRateHdr = new ItemRateHdr();
			getDefaultValues(_Map, request);
			reCreateGrid(_Map, request);
			BindException _BindException = new BindException(_ItemRateHdr,
					getCommandName(_ItemRateHdr));
			_ModelAndView = getModelViewObject("ItemRateSetting.jsp", _Map,
					request, response);
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			throw e;
		}

		return _ModelAndView;
	}
	
	
	/**
	 * Method saveItemRtRequest
	 * @param request
	 * @param response
	 * @param _ItemRateHdr
	 * @return
	 * @throws Exception
	 */
	public ModelAndView saveItemRtRequest(HttpServletRequest request,HttpServletResponse response,
			ItemRateHdr _ItemRateHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();	
		String succMsg = "";
		try {
			clearAllError();
			RecordModifier _Modifier = new RecordModifier();
			Timestamp curTime = new Timestamp(System.currentTimeMillis());
		/*	ItemGroup _ItemGroup=new ItemGroup();
			_ItemGroup=genericManager.get(ItemGroup.class,_ItemGroup.getItemGroupId());*/
			
			//Call Method - for getGridValues prDtlList
		
			SortedSet<ItemRateDtl> itemRtDtlList = getGridValues(_ItemRateHdr, request);
		_ItemRateHdr.setItemRateDtlList(itemRtDtlList);
			
			_ItemRateHdr.setCompanyId(fetchCompanyID(request));	
			_ItemRateHdr.setItemGroupId(1l);
			_ItemRateHdr.setItemRateId(1l);
			_ItemRateHdr.setEffectiveDate(new Date(System.currentTimeMillis()));
			
			if(_ItemRateHdr.getItemRateId() == null) {
				_Modifier.setCreatedBy(fetchUserID(request));
				_Modifier.setCreatedTime(curTime);	
			
				succMsg="PurchaseRequest.Save";
			} else {
				_Modifier.setModifiedBy(fetchUserID(request));
				_Modifier.setModifiedTime(curTime);
				succMsg="PurchaseRequest.Update";
			}
			
			_ItemRateHdr.setRecordModifier(_Modifier);

			//Call Method - for savePrRequest _PurchaseRequestHdr
			_log.info("id================>>>>"+_ItemRateHdr.getCompanyId());
			serviceManager.saveItemRtRequest(_ItemRateHdr,null,request);
			
			
			
			reCreateGrid(_Map, request);
			
			//Call method - getDefaultValues
			getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_ItemRateHdr,
					getCommandName(_ItemRateHdr));
			_ModelAndView = getModelViewObject("ItemRateSetting.jsp", _Map,request,response);
			_ModelAndView.addAllObjects(_BindException.getModel());			
		} catch (Exception e) {
			_log.error(e.getMessage(), e);throw e;
		}
		
		return _ModelAndView;
	}
	


	/*public ModelAndView saveItemRateSetting(HttpServletRequest request,
	    HttpServletResponse response,ItemRateHdr _ItemRateHdr) throws Exception {
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		SortedSet<ItemRateDtl> itemRateDtlList=new TreeSet<ItemRateDtl>();				
		String succMsg = "";
		Boolean saveFlag=Boolean.TRUE;
		try {
			clearAllError();
			
			RecordModifier _Modifier = new RecordModifier();
			
			int gridDetlListSize=Integer.valueOf(request.getParameter("totalRowCount"));
			 
			XtObjectFactory _Factory = new XtObjectFactory();				
			List<String> gridErrorList = new ArrayList<String>();
			
			//Call method - createObjects for creating JournalVoucherDtl
			List<Object> objectArrayList =_Factory.createObjects("com.xaria.lionerp.model.ItemRateDtl", 
							request, 0, gridDetlListSize, gridErrorList);
			
				 
			//Call BO method - Save itemRateSetting 
			if(saveFlag){
				serviceManager.saveItemRateSetting(_ItemRateHdr,gridDetlListSize,request);				 
			}
			
		    	//Call Method - reCreateGrid
		    	_Map.put("itemRateDtlList", itemRateDtlList);
				_Map.put("gridDetlListSize", itemRateDtlList.size());	
		  
			  
			//Call Method - getDefaultValues
	  		getDefaultValues(_Map,request);
			BindException _BindException = new BindException(_ItemRateHdr,
					getCommandName(_ItemRateHdr));			
			_ModelAndView = getModelViewObject("ItenRateSetting.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
				
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		return _ModelAndView;
    }
	*/
	
	public ModelAndView goItemSetting(HttpServletRequest request,HttpServletResponse 
			response,ItemRateHdr _ItemRateHdr) throws Exception {
		
		ModelAndView _ModelAndView = null;
		Map<String, Object> _Map = new HashMap<String, Object>();
		
		try {
			ItemRateHdr _ItemRateNewHdr = new ItemRateHdr();
			
			_ItemRateNewHdr.setItemGroupNameVal(_ItemRateHdr.getItemGroupNameVal());
			
			_log.info("inside the loop -----------");
			
			BindException _BindException = new BindException(_ItemRateNewHdr,
					getCommandName(_ItemRateNewHdr));			
			_ModelAndView = getModelViewObject("ItemRateSetting.jsp", _Map,request,response);			
			_ModelAndView.addAllObjects(_BindException.getModel());
		} catch (Exception e) {
			_log.error(e.getMessage(), e); throw e;
		}
		
		return _ModelAndView;
		
	}
	
	
	
	/**
	 * Method reCreateGrid
	 * @param _Map
	 * @param request
	 * @param prDtlList
	 * @throws Exception
	 */
	public void reCreateGrid(Map<String, Object> _Map,HttpServletRequest request) throws Exception {
		
		SortedSet<ItemRateDtl> reCreateGrid = new TreeSet<ItemRateDtl>();
		ItemRateDtl _itemRateDtl = null;
		
		for (int i = 0; i < GRID_DEFAULT_ROWS; i++) {
			
			_itemRateDtl = new ItemRateDtl();
			reCreateGrid.add(_itemRateDtl);
		}
		
		_Map.put("gridDetlList", reCreateGrid);
		_Map.put("gridDetlListSize", reCreateGrid.size());
	}
	
	
	public SortedSet<ItemRateDtl> getGridValues(ItemRateHdr _ItemRateHdr,
			HttpServletRequest request) throws Exception{
			SortedSet<ItemRateDtl> itemRtDtlList = new TreeSet<ItemRateDtl>();
			try{

				int size = 0;
				String strParam = request.getParameter("totalRowCount");
				if(null != strParam && strParam.trim().length() > 0) {	
					size = Integer.parseInt(strParam);		
				}
				
				/* Getting Child Values From Object - Begins */
				XtObjectFactory _Factory = new XtObjectFactory();
				List<String> gridErrorList = new ArrayList<String>();
				
				//Call method - createObjects for creating PurchaseRequestDetails
				List<Object> objectArrayList =_Factory.createObjects("com.xaria.lionerp.model.ItemRateDtl", 
												request, 0, size, gridErrorList);
				
                  for (int j=0;j< objectArrayList.size();j++) {
					
                	  ItemRateDtl prDtlObj = new ItemRateDtl();
					prDtlObj = (ItemRateDtl) objectArrayList.get(j);
					itemRtDtlList.add(prDtlObj);
				/* Getting Child Values From Object - Ends */
                  }
			} catch (Exception e) {
				_log.error(e.getMessage(), e); throw e;
			}
			
			return itemRtDtlList;
		}
	
	

	/**
	 * Method getDefaultValues
	 * @param _Map
	 * @param request
	 * @throws Exception
	 */
	private void getDefaultValues(Map<String, Object> _Map,
	    HttpServletRequest request) throws Exception {	
		
		List<LabelValue> uomList = masterManager.getUomList();
		//System.out.println("---------------------"+uomList.size());
		Helper.getFirstElement(uomList, "C");
		_Map.put("uomList", uomList);
	}
	
	
	
	
	public GenericManager<ItemRateHdr, Long> getGenericManager() {
		return genericManager;
	}

	public void setGenericManager(
			GenericManager<ItemRateHdr, Long> genericManager) {
		this.genericManager = genericManager;
	}

	public MasterBO getMasterManager() {
		return masterManager;
	}

	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}


	
}
