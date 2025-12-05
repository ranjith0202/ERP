package com.xaria.finx.bo;

import java.sql.Connection;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.xaria.finx.model.Branch;
import com.xaria.finx.model.MyFavouriteConfigHdr;
import com.xaria.finx.model.RoleMaster;
import com.xaria.finx.model.RoleScreenAccess;
import com.xaria.finx.model.UserSecuritySettings;
import com.xaria.lionerp.model.BranchMaster;
import com.xaria.lionerp.model.Country;
import com.xaria.lionerp.model.Currency;
import com.xaria.lionerp.model.Department;
import com.xaria.lionerp.model.Item;
import com.xaria.lionerp.model.ItemOpeningStock;
import com.xaria.lionerp.model.ItemRateDtl;
import com.xaria.lionerp.model.ItemRateDtlHistory;
import com.xaria.lionerp.model.ItemRateHdr;
import com.xaria.lionerp.model.PICourierStatusDtl;
import com.xaria.lionerp.model.PurchaseInvoiceHdr;
import com.xaria.lionerp.model.PurchaseReqHdr;
import com.xaria.lionerp.model.Supplier;
import com.xaria.lionerp.model.Transporter;


public interface ServicesBO {

	 public boolean saveRole(RoleMaster _RoleMaster,RoleScreenAccess _RoleScreenAccess,HttpServletRequest request,List<Long> oldRoleId) throws Exception;
	 
	 public boolean saveMyFavour(MyFavouriteConfigHdr favouriteConfigHdr) throws Exception;
	 
	 public boolean saveBranch(Branch _branch,long userId,Connection _Connection,Long finYrId)throws Exception;
	 
	 public boolean saveUserPwd(UserSecuritySettings _SecuritySettings)throws Exception;

	public boolean saveBranchMaster(BranchMaster _BranchMaster)throws Exception;
	
	public boolean saveCountry(Country _country)throws Exception;
	
	public boolean saveCurrency(Currency _currency)throws Exception;

	public boolean saveDepartment(Department _Department,Long branchId,Long finYearId)throws Exception;
	
	public boolean saveItem(Item _item,Long branchId,Long finYearId,Boolean editFlag,
			List<ItemRateDtl> oldItemRateDtlList,Map<Long, Long> taxMap)throws Exception;
	
	public boolean saveTransporter(Transporter _Transporter)throws Exception;

	 public boolean saveSupplier(Supplier _Supplier)throws Exception;
	 
	 public Boolean savePrRequest(PurchaseReqHdr _PurchaseReqHdr,
				HttpServletRequest request) throws Exception;
	 
	 public Boolean updatePrRequest(PurchaseReqHdr _PurchaseReqHdr,
				HttpServletRequest request) throws Exception;

	public void saveItemOpeningStock(ItemOpeningStock itemOpeningStock,
			int size, HttpServletRequest request)throws Exception;
			
	public void saveItemRateSetting(ItemRateHdr  _ItemRateHdr,
			int size, HttpServletRequest request)throws Exception;

	public void saveItemRtRequest(ItemRateHdr _ItemRateHdr,List<ItemRateDtlHistory> saveItemRateHis,
			HttpServletRequest request) throws Exception;
	
	public boolean saveSupplier(Supplier _Supplier,Long branchId,Long finYearId)throws Exception;
	
	public boolean saveTransporter(Transporter _Transporter,Long branchId,Long finYearId)throws Exception;
	/* public String saveItemRateSetting(ItemRateHdr _ItemRateHdr,
				HttpServletRequest request) throws Exception;*/
	public boolean savePurchaseInv(HttpServletRequest request,PurchaseInvoiceHdr _invoiceHdr) throws Exception;
	
	public Boolean updatePICourierStatus(List<PICourierStatusDtl> pICourierDtlList) throws Exception;
}
