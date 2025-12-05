package com.xaria.finx.common;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;

public class DynamicObjectCreationService {

	private Logger _log=Logger.getLogger(DynamicObjectCreationService.class); 
	
	 
	public ArrayList<Object> createObjects(HttpServletRequest request,int fromIndex,int toIndex,String className) throws 
	 InstantiationException, IllegalAccessException, ClassNotFoundException, IntrospectionException,Exception 	{
		
		ArrayList<Object> objectsList = new ArrayList<Object>();
		ArrayList<String> errorsList = new ArrayList<String>();
		
		int nullCounter=0;
		Object boolFlag;

		for(int h=fromIndex;h<toIndex+1;h++)
		{ 
 
			Object object=Class.forName(className).newInstance();
			
			BeanInfo beaninfo=Introspector.getBeanInfo(object.getClass());
			PropertyDescriptor[] descriptorObj=beaninfo.getPropertyDescriptors();
			for(int j=0;j<descriptorObj.length;j++)
			{
				PropertyDescriptor propertyDesc1=(PropertyDescriptor)descriptorObj[j];
				for(int i=0;i<descriptorObj.length;++i)
				{
					PropertyDescriptor propertyDesc=(PropertyDescriptor)descriptorObj[i];
					if(propertyDesc1.getShortDescription().equalsIgnoreCase(propertyDesc.getShortDescription()))
					{
						try {
							 

								if(request.getParameter(propertyDesc1.getShortDescription()+String.valueOf(h))!=null &&
										!request.getParameter(propertyDesc1.getShortDescription()+String.valueOf(h)).equalsIgnoreCase(""))
								{

									if(propertyDesc1.getPropertyType().toString().contains("String"))
									{
										propertyDesc.getWriteMethod().invoke(object,request.getParameter(propertyDesc1.getShortDescription()+String.valueOf(h)));
									}else if(propertyDesc1.getPropertyType().toString().equals("double"))
									{
										propertyDesc.getWriteMethod().invoke(object,Double.parseDouble(request.getParameter(propertyDesc1.getShortDescription()+String.valueOf(h))));
									}else if(propertyDesc1.getPropertyType().toString().equals("boolean"))
									{
										boolFlag=request.getParameter(propertyDesc1.getShortDescription()+String.valueOf(h));
										boolFlag=boolFlag.equals("true")?true:boolFlag.equals("false")?false:boolFlag.equals("on")?true:false;
										propertyDesc.getWriteMethod().invoke(object,boolFlag);
									}else if(propertyDesc1.getPropertyType().toString().equals("int"))
									{
										propertyDesc.getWriteMethod().invoke(object,Integer.parseInt(request.getParameter(propertyDesc1.getShortDescription()+String.valueOf(h))));
									}
									nullCounter++;
									break;
								}

							 
							 
						} catch (Exception e) {
							throw e;
						}
					}
				}
			}
			if(nullCounter>0)
			{
				objectsList.add(object);
			}
			nullCounter=0;

		}
		if(errorsList.size()>0)
		{
			 //Error Msg
		}
		return objectsList;

	} 

}
