package com.xaria.finx.bo;

import javax.servlet.http.HttpServletRequest;

import com.xaria.lionerp.model.GrnHdr;



/**
 * 
 * @author Inba
 *
 */

public interface GrnBO {

	public Boolean saveGrn(HttpServletRequest request,
			GrnHdr _GrnHdr) throws Exception;
}
