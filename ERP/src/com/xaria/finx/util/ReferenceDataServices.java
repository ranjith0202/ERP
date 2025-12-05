package com.xaria.finx.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.xaria.finx.bean.ReferenceData;

public class ReferenceDataServices {
	
	private static Map<ReferenceData, Object> _ReferenceMap = new HashMap<ReferenceData, Object>();
	
	
	public static Object getReferenceData(ReferenceData keyValue) {
		return _ReferenceMap.get(keyValue);
	}
	
	public static void setReferenceData(ReferenceData keyValue,Object objValue) {
		 _ReferenceMap.put(keyValue,objValue);
	}
	
	public static List<ReferenceData> getReferenceDataKeys() {
		List<ReferenceData> _List = new ArrayList<ReferenceData>(_ReferenceMap.keySet());		
		Collections.sort(_List);
		return  _List;
	}

}
