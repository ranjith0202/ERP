package com.xaria.finx.common;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;

public class XtObjectFactory {
	
	private Logger _log=Logger.getLogger(XtObjectFactory.class);	 
	
	public XtObjectFactory() {
		
	}
	 
	public List<Object> createObjects(String className,HttpServletRequest request,int fromIndex,int toIndex,List<String> errorList)
	throws  InstantiationException, IllegalAccessException, ClassNotFoundException, IntrospectionException 	{		
		List<Object> objectArray = new ArrayList<Object>(); 
		
		for(int i=fromIndex;i<toIndex;i++) {
			
		if(request.getParameter("rowHiddenId_"+i) != null && request.getParameter("rowHiddenId_"+i).trim().length() >0) {
			Object newObject = Class.forName(className).newInstance();
			
			BeanInfo _BeanInfo = Introspector.getBeanInfo(newObject.getClass());			
			PropertyDescriptor[] descriptorObjArray = _BeanInfo.getPropertyDescriptors();
			int size = descriptorObjArray.length;
						
			for(int j=0;j<size;j++) {
			PropertyDescriptor propertyDesc = (PropertyDescriptor) descriptorObjArray[j]; 
			 			
			try { 
				
				 if(request.getParameter(propertyDesc.getShortDescription()+"_"+i)!=null && 
						 request.getParameter(propertyDesc.getShortDescription()+"_"+i).trim().length() >0)  {					 
					 
				
					if(propertyDesc.getPropertyType().getSimpleName().contains("String")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(propertyDesc.getShortDescription()+"_"+i));						
					}else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("Long")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Long.parseLong(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("double")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Double.parseDouble(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("boolean")) {						
						String bolFlag = request.getParameter(propertyDesc.getShortDescription()+"_"+i);
						Boolean boolFlag = bolFlag.equalsIgnoreCase("true")?true:bolFlag.equalsIgnoreCase("false")?
											false:bolFlag.equalsIgnoreCase("on")?true:false;
						propertyDesc.getWriteMethod().invoke(newObject,boolFlag);
					} else if(propertyDesc.getPropertyType().getSimpleName().equals("int") || 
							propertyDesc.getPropertyType().getSimpleName().toString().equals("Integer")) {
						
						propertyDesc.getWriteMethod().invoke(newObject,Integer.parseInt(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("float")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Float.parseFloat(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("char") ||
							propertyDesc.getPropertyType().getSimpleName().toString().equalsIgnoreCase("Character")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).charAt(0));
					}  					
					
				}  
				
			} catch (Exception e) {
				errorList.add("Invalid input for "+propertyDesc.getShortDescription()+" "+ e.getMessage().substring(e.getMessage().indexOf(":")));
		  }  
			
		}  
			objectArray.add(newObject);
		}
			
	 }
		return objectArray;
	} 
	
	public List<Object> createObjectFactoryNew(String className,HttpServletRequest request,int fromIndex,int toIndex,List<String> errorList,
			String rowHiddenID)
	throws  InstantiationException, IllegalAccessException, ClassNotFoundException, IntrospectionException 	{		
		List<Object> objectArray = new ArrayList<Object>(); 		
		
		for(int i=fromIndex;i<toIndex;i++) {
			
			
		if(request.getParameter(rowHiddenID+i) != null && request.getParameter(rowHiddenID+i).trim().length() >0) {
			Object newObject = Class.forName(className).newInstance();
			
			BeanInfo _BeanInfo = Introspector.getBeanInfo(newObject.getClass());			
			PropertyDescriptor[] descriptorObjArray = _BeanInfo.getPropertyDescriptors();
			int size = descriptorObjArray.length;
						
			for(int j=0;j<size;j++) {
			PropertyDescriptor propertyDesc = (PropertyDescriptor) descriptorObjArray[j]; 		
			 			
			try { 
				
				 if(request.getParameter(propertyDesc.getShortDescription()+"_"+i)!=null && 
						 request.getParameter(propertyDesc.getShortDescription()+"_"+i).trim().length() >0)  {	
					 
					 if(i==0){
						 _log.info("firest.......>"+request.getParameter(propertyDesc.getShortDescription()+"_"+i));
					 }
					 
					 
				
					if(propertyDesc.getPropertyType().getSimpleName().contains("String")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(propertyDesc.getShortDescription()+"_"+i));						
					}else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("Long")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Long.parseLong(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("double")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Double.parseDouble(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("boolean")) {						
						String bolFlag = request.getParameter(propertyDesc.getShortDescription()+"_"+i);
						Boolean boolFlag = bolFlag.equalsIgnoreCase("true")?true:bolFlag.equalsIgnoreCase("false")?
											false:bolFlag.equalsIgnoreCase("on")?true:false;
						propertyDesc.getWriteMethod().invoke(newObject,boolFlag);
					} else if(propertyDesc.getPropertyType().getSimpleName().equals("int") || 
							propertyDesc.getPropertyType().getSimpleName().toString().equals("Integer")) {
						
						propertyDesc.getWriteMethod().invoke(newObject,Integer.parseInt(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("float")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Float.parseFloat(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("char") ||
							propertyDesc.getPropertyType().getSimpleName().toString().equalsIgnoreCase("Character")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).charAt(0));
					}  					
					
				}  
				
			} catch (Exception e) {
				errorList.add("Invalid input for "+propertyDesc.getShortDescription()+" "+ e.getMessage().substring(e.getMessage().indexOf(":")));
		  }  
			
		}  
			objectArray.add(newObject);
		}
			
	 }
		return objectArray;
	}
	
	

	
	public List<Object> createObjectItemMaster(String className,HttpServletRequest request,int fromIndex,int toIndex,List<String> errorList)
	throws  InstantiationException, IllegalAccessException, ClassNotFoundException, IntrospectionException 	{		
		List<Object> objectArray = new ArrayList<Object>(); 		
		
		for(int i=fromIndex;i<toIndex;i++) {
			
		if(request.getParameter("itemUnit_"+i) != null && request.getParameter("itemUnit_"+i).trim().length() >0) {
			Object newObject = Class.forName(className).newInstance();
			
			BeanInfo _BeanInfo = Introspector.getBeanInfo(newObject.getClass());			
			PropertyDescriptor[] descriptorObjArray = _BeanInfo.getPropertyDescriptors();
			int size = descriptorObjArray.length;
						
			for(int j=0;j<size;j++) {
			PropertyDescriptor propertyDesc = (PropertyDescriptor) descriptorObjArray[j]; 		
			 			
			try { 
				
				 if(request.getParameter(propertyDesc.getShortDescription()+"_"+i)!=null && 
						 request.getParameter(propertyDesc.getShortDescription()+"_"+i).trim().length() >0)  {					 
					 
				
					if(propertyDesc.getPropertyType().getSimpleName().contains("String")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(propertyDesc.getShortDescription()+"_"+i));						
					}else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("Long")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Long.parseLong(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("double")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Double.parseDouble(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i)));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("boolean")) {						
						String bolFlag = request.getParameter(propertyDesc.getShortDescription()+"_"+i);
						Boolean boolFlag = bolFlag.equalsIgnoreCase("true")?true:bolFlag.equalsIgnoreCase("false")?
											false:bolFlag.equalsIgnoreCase("on")?true:false;
						propertyDesc.getWriteMethod().invoke(newObject,boolFlag);
					} else if(propertyDesc.getPropertyType().getSimpleName().equals("int") || 
							propertyDesc.getPropertyType().getSimpleName().toString().equals("Integer")) {
						
						propertyDesc.getWriteMethod().invoke(newObject,Integer.parseInt(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i)));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("float")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Float.parseFloat(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i)));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("char") ||
							propertyDesc.getPropertyType().getSimpleName().toString().equalsIgnoreCase("Character")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).charAt(0));
					}  					
					
				}  
				
			} catch (Exception e) {
				errorList.add("Invalid input for "+propertyDesc.getShortDescription()+" "+ e.getMessage().substring(e.getMessage().indexOf(":")));
		  }  
			
		}  
			objectArray.add(newObject);
		}
			
	 }
		return objectArray;
	}
	
	public List<Object> createObjectTabThird(String className,HttpServletRequest request,int fromIndex,int toIndex,List<String> errorList)
	throws  InstantiationException, IllegalAccessException, ClassNotFoundException, IntrospectionException 	{		
		List<Object> objectArray = new ArrayList<Object>(); 		
		
		for(int i=fromIndex;i<toIndex;i++) {
			
			
			Object newObject = Class.forName(className).newInstance();
			
			BeanInfo _BeanInfo = Introspector.getBeanInfo(newObject.getClass());			
			PropertyDescriptor[] descriptorObjArray = _BeanInfo.getPropertyDescriptors();
			int size = descriptorObjArray.length;
						
			for(int j=0;j<size;j++) {
			PropertyDescriptor propertyDesc = (PropertyDescriptor) descriptorObjArray[j]; 		
			 			
			try { 
				
				 if(request.getParameter(propertyDesc.getShortDescription()+"_"+i)!=null && 
						 request.getParameter(propertyDesc.getShortDescription()+"_"+i).trim().length() >0)  {	
					 
					 if(i==0){
						 _log.info("firest.......>"+request.getParameter(propertyDesc.getShortDescription()+"_"+i));
					 }
					 
					 
				
					if(propertyDesc.getPropertyType().getSimpleName().contains("String")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(propertyDesc.getShortDescription()+"_"+i));						
					}else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("Long")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Long.parseLong(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("double")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Double.parseDouble(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("boolean")) {						
						String bolFlag = request.getParameter(propertyDesc.getShortDescription()+"_"+i);
						Boolean boolFlag = bolFlag.equalsIgnoreCase("true")?true:bolFlag.equalsIgnoreCase("false")?
											false:bolFlag.equalsIgnoreCase("on")?true:false;
						propertyDesc.getWriteMethod().invoke(newObject,boolFlag);
					} else if(propertyDesc.getPropertyType().getSimpleName().equals("int") || 
							propertyDesc.getPropertyType().getSimpleName().toString().equals("Integer")) {
						
						propertyDesc.getWriteMethod().invoke(newObject,Integer.parseInt(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("float")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Float.parseFloat(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("char") ||
							propertyDesc.getPropertyType().getSimpleName().toString().equalsIgnoreCase("Character")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).charAt(0));
					}  					
					
				}  
				
			} catch (Exception e) {
				errorList.add("Invalid input for "+propertyDesc.getShortDescription()+" "+ e.getMessage().substring(e.getMessage().indexOf(":")));
		  }  
			
		}  
			objectArray.add(newObject);
			
	 }
		return objectArray;
		
	}
	
	public List<Object> createObjectTabSecond(String className,HttpServletRequest request,int fromIndex,int toIndex,List<String> errorList)
	throws  InstantiationException, IllegalAccessException, ClassNotFoundException, IntrospectionException 	{		
		List<Object> objectArray = new ArrayList<Object>(); 		
		
		for(int i=fromIndex;i<toIndex;i++) {
			
			
			Object newObject = Class.forName(className).newInstance();
			
			BeanInfo _BeanInfo = Introspector.getBeanInfo(newObject.getClass());			
			PropertyDescriptor[] descriptorObjArray = _BeanInfo.getPropertyDescriptors();
			int size = descriptorObjArray.length;
						
			for(int j=0;j<size;j++) {
			PropertyDescriptor propertyDesc = (PropertyDescriptor) descriptorObjArray[j]; 		
			 			
			try { 
				
				 if(request.getParameter(propertyDesc.getShortDescription()+"_"+i)!=null && 
						 request.getParameter(propertyDesc.getShortDescription()+"_"+i).trim().length() >0)  {	
					 
					 if(i==0){
						 _log.info("firest.......>"+request.getParameter(propertyDesc.getShortDescription()+"_"+i));
					 }
					 
					 
				
					if(propertyDesc.getPropertyType().getSimpleName().contains("String")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(propertyDesc.getShortDescription()+"_"+i));						
					}else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("Long")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Long.parseLong(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("double")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Double.parseDouble(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("boolean")) {						
						String bolFlag = request.getParameter(propertyDesc.getShortDescription()+"_"+i);
						Boolean boolFlag = bolFlag.equalsIgnoreCase("true")?true:bolFlag.equalsIgnoreCase("false")?
											false:bolFlag.equalsIgnoreCase("on")?true:false;
						propertyDesc.getWriteMethod().invoke(newObject,boolFlag);
					} else if(propertyDesc.getPropertyType().getSimpleName().equals("int") || 
							propertyDesc.getPropertyType().getSimpleName().toString().equals("Integer")) {
						
						propertyDesc.getWriteMethod().invoke(newObject,Integer.parseInt(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("float")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Float.parseFloat(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("char") ||
							propertyDesc.getPropertyType().getSimpleName().toString().equalsIgnoreCase("Character")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).charAt(0));
					}  					
					
				}  
				
			} catch (Exception e) {
				errorList.add("Invalid input for "+propertyDesc.getShortDescription()+" "+ e.getMessage().substring(e.getMessage().indexOf(":")));
		  }  
			
		}  
			objectArray.add(newObject);
			
	 }
		return objectArray;
		
	}
	
	public List<Object> createObjectTabFirst(String className,HttpServletRequest request,int fromIndex,int toIndex,List<String> errorList)
	throws  InstantiationException, IllegalAccessException, ClassNotFoundException, IntrospectionException 	{		
		List<Object> objectArray = new ArrayList<Object>(); 		
		
		for(int i=fromIndex;i<toIndex;i++) {
			
			
		if(request.getParameter("rowHiddenIdOne_"+i) != null && request.getParameter("rowHiddenIdOne_"+i).trim().length() >0) {
			Object newObject = Class.forName(className).newInstance();
			
			BeanInfo _BeanInfo = Introspector.getBeanInfo(newObject.getClass());			
			PropertyDescriptor[] descriptorObjArray = _BeanInfo.getPropertyDescriptors();
			int size = descriptorObjArray.length;
						
			for(int j=0;j<size;j++) {
			PropertyDescriptor propertyDesc = (PropertyDescriptor) descriptorObjArray[j]; 		
			 			
			try { 
				
				 if(request.getParameter(propertyDesc.getShortDescription()+"_"+i)!=null && 
						 request.getParameter(propertyDesc.getShortDescription()+"_"+i).trim().length() >0)  {	
					 
					 if(i==0){
						 _log.info("firest.......>"+request.getParameter(propertyDesc.getShortDescription()+"_"+i));
					 }
					 
					 
				
					if(propertyDesc.getPropertyType().getSimpleName().contains("String")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(propertyDesc.getShortDescription()+"_"+i));						
					}else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("Long")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Long.parseLong(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("double")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Double.parseDouble(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("boolean")) {						
						String bolFlag = request.getParameter(propertyDesc.getShortDescription()+"_"+i);
						Boolean boolFlag = bolFlag.equalsIgnoreCase("true")?true:bolFlag.equalsIgnoreCase("false")?
											false:bolFlag.equalsIgnoreCase("on")?true:false;
						propertyDesc.getWriteMethod().invoke(newObject,boolFlag);
					} else if(propertyDesc.getPropertyType().getSimpleName().equals("int") || 
							propertyDesc.getPropertyType().getSimpleName().toString().equals("Integer")) {
						
						propertyDesc.getWriteMethod().invoke(newObject,Integer.parseInt(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("float")) {						
						propertyDesc.getWriteMethod().invoke(newObject,Float.parseFloat(request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).trim()));
					} else if(propertyDesc.getPropertyType().getSimpleName().equalsIgnoreCase("char") ||
							propertyDesc.getPropertyType().getSimpleName().toString().equalsIgnoreCase("Character")) {
						propertyDesc.getWriteMethod().invoke(newObject,request.getParameter(
								propertyDesc.getShortDescription()+"_"+i).charAt(0));
					}  					
					
				}  
				
			} catch (Exception e) {
				errorList.add("Invalid input for "+propertyDesc.getShortDescription()+" "+ e.getMessage().substring(e.getMessage().indexOf(":")));
		  }  
			
		}  
			objectArray.add(newObject);
		}
			
	 }
		return objectArray;
	}
	
}
