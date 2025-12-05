package com.xaria.finx.bo.impl;

import javax.servlet.http.HttpServletRequest;

import com.xaria.finx.bo.GrnBO;
import com.xaria.finx.dao.GenericDao;
import com.xaria.lionerp.model.GrnDtl;
import com.xaria.lionerp.model.GrnHdr;

/**
 * 
 * @author Inba
 *
 */


public class GrnBOImpl extends BaseBO implements GrnBO {

	protected GenericDao<Object, Long> genericGrnDAO;

	public GrnBOImpl(GenericDao<Object, Long> genericGrnDAO) {
		this.genericGrnDAO=genericGrnDAO;
	}
	
	public Boolean saveGrn(HttpServletRequest request,
			GrnHdr _GrnHdr) throws Exception {
		String grNumber = null;
		if(_GrnHdr.getGrnId() == null) {
			grNumber = genericGrnDAO.updateRefCode("GR", _GrnHdr.getCompanyId(), _GrnHdr.getBranchId(), _GrnHdr.getFinYearId());
			_GrnHdr.setGrnNo(grNumber);
		} else {
			grNumber = _GrnHdr.getGrnNo();
		}
		if(_GrnHdr.getGrnType().equals("P")){
			String query = null;
			if(_GrnHdr.getGrnId() == null) {
				query = "update PurchaseOrderDtl set poReceivedQty=poReceivedQty+?,poStatus=? where poDtlid=?";
			}else{
				query = "update PurchaseOrderDtl set poReceivedQty=?,poStatus=? where poDtlid=?";
			}
			
			String poStatusUpdateQry = "update PurchaseOrderHdr set poStatus=0 where poId=?";

			for (GrnDtl _grnDtl : _GrnHdr.getGrnDtlList()) {
					genericGrnDAO.updateRecordByQry(query, new Object[] 
					       {_grnDtl.getPoReceivedQty(),_grnDtl.getPoStatus().toString(),_grnDtl.getPoDtlId()});
					
					genericGrnDAO.updateRecordByQry(poStatusUpdateQry,new Object[] {_grnDtl.getPoRef()});
				
			}
		}
		
		
		if(null == grNumber || grNumber.isEmpty()){
			return false;
		}
		
		genericGrnDAO.save(_GrnHdr);		
		return true;
	}
	
}