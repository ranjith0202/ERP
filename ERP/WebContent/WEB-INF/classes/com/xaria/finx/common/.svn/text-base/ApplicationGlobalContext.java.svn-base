package com.xaria.finx.common;

import java.io.File;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.velocity.app.VelocityEngine;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.context.ServletContextAware;
import org.springframework.web.servlet.ModelAndView;

import com.xaria.finx.bean.ReferenceData;
import com.xaria.finx.bo.GenericManager;
import com.xaria.finx.bo.MasterBO;
import com.xaria.finx.controller.BaseController;
import com.xaria.finx.model.ApplicationKeys;
import com.xaria.finx.model.ApplicationParameter;
import com.xaria.finx.util.Helper;
import com.xaria.finx.util.ReferenceDataServices;

/**
 *
 * @author Guna
 *
 */
public class ApplicationGlobalContext extends BaseController implements 
ApplicationContextAware,ServletContextAware {

	protected static GenericManager<ApplicationKeys, Long> genericManager; 
	protected  static MasterBO masterManager;
	
	public static ResourceBundleMessageSource messageBundleName;
	public Logger _log = Logger.getLogger(ApplicationGlobalContext.class);

	public static ResourceBundleMessageSource getMessageBundleName() {
		return messageBundleName;
	}


	public static void setMessageBundleName(
			ResourceBundleMessageSource messageBundleName) {
		ApplicationGlobalContext.messageBundleName = messageBundleName;
	}


	public GenericManager<ApplicationKeys, Long> getGenericManager() {
		return genericManager;
	}


	public void setGenericManager(
			GenericManager<ApplicationKeys, Long> genericManager) {
		this.genericManager = genericManager;
	}
	 

	public static MasterBO getMasterManager() {
		return masterManager;
	}


	public void setMasterManager(MasterBO masterManager) {
		this.masterManager = masterManager;
	}
	
	public DataSource dataSource;

	

	public void setDataSource(DataSource dataSource) {
		if (null != dataSource) {
			this.dataSource = dataSource;
		} else {
			this.dataSource = null;
		}
	}

	

	
	

	public ModelAndView loadMethod(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	private DataSource getDataSource()throws Exception{
		DataSource ds = null;
		Context initCtx = new InitialContext();
		String jndi_name = _ServletContext.getInitParameter("JNDI_NAME");
		Context envCtx = (Context) initCtx.lookup("java:comp/env");
		ds = (DataSource)envCtx.lookup(jndi_name);
		jndi_name = null;
		envCtx	 = null;
		initCtx	 = null;
		return ds;
		
		
	}
	
	

	public void loadApplicationKeys() throws Exception {
		Connection _Connection = null;
		try {
			
			Application.messageBundle = new ResourceBundleMessageSource();		
			Application.applicationBundle = new ResourceBundleMessageSource();
			Application.displayBundle = new ResourceBundleMessageSource();
	
			Application.messageBundle.setBasename("MessageResources"); 		
			Application.applicationBundle.setBasename("Application");		
			Application.displayBundle.setBasename("DisplayResources");
			Application.userSessionMap = new HashMap<Long, String>(); 
			 
			
			
			_ServletContext = getServletContext(); 
			  
			LoadApplicationSettings.loadAppSettings(_ServletContext);
			
			Application.FINX_HOME = getServletContext().getRealPath("/WEB-INF/classes");
			
			Application.UPLOAD_ALLOW_EXT = "xls";
			
			Properties props = new Properties();
			String classPath = _ServletContext.getRealPath("/WEB-INF/classes/log4j.properties");
			props.load(new java.io.FileInputStream(classPath));
			String logFile = _ServletContext.getRealPath("/WEB-INF/classes/") +"/log/"+props.getProperty("log4j.appender.A1.File");
	
	
			File _File = new File(logFile);
			if (!_File.exists()) {
				File directory = _File.getParentFile();
				directory.mkdirs();
				_File.createNewFile();
			}
			props.setProperty("log4j.appender.A1.File", logFile);
			PropertyConfigurator.configure(props);
			Application.datasource = dataSource;
	
			
			File file = new File(_ServletContext.getRealPath("MenuDetails.xml"));
			
			List<ApplicationKeys> applicationKeyList = masterManager.insertApplicationKeys(); 
			
	        Map<String,Object> keyMap = new HashMap<String, Object>();
	
			String keyListName = "";
			List<LabelValue> keyList = new ArrayList<LabelValue>();
	
			int listLength = applicationKeyList.size();
			int count = 0;
			
			for (ApplicationKeys keys : applicationKeyList) {
					count++; 
					if( ! keyListName.equals(keys.getKeyList())) {
	
						//Set Old List to Map
						keyMap.put(keyListName, keyList);
	
						//Create New List
						keyListName = keys.getKeyList();
						keyList = new ArrayList<LabelValue>();
						keyList.add(new LabelValue(keys.getKeyDesc(),keys.getKeyCode()));
	
	
						if(count == listLength) {
	
							//Last set of the KeyList
							keyMap.put(keyListName, keyList);
						}
	
					} else {
						keyList.add(new LabelValue(keys.getKeyDesc(),keys.getKeyCode()));
	
						if(count == listLength) {
	
							//Last set of the KeyList
							keyMap.put(keyListName, keyList);
						}
					}
	
			}
			keyMap.remove("");
	
			
			/*List<ApplicationParameter> appParamList = masterManager.getAppParams();
			
			ApplicationParameter appPram = appParamList.get(0);
			
			Application.applicationDate = appPram.getAppDate();
			
			SimpleDateFormat _Format = new SimpleDateFormat(DateFormat.DB_DATE_FORMAT);
			
			Application.applicationDateString = _Format.format(appPram.getAppDate());*/
			
			
			
			ApplicationGlobalContext._ServletContext.setAttribute("applicationKeyMap", keyMap);		
			ApplicationGlobalContext._ServletContext.setAttribute("MenuXML", file);
			
			
			Properties vmProps = new Properties();
			vmProps.put("resource.loader", "class");
			vmProps.put("class.resource.loader.class","org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader"); 
			vmProps.put("file.resource.loader.cache","true");
			vmProps.put("file.resource.loader.modificationCheckInterval","2");
			
			String templateName = "com/xaria/finx/vm/xtxpress_data_grid.vm";
			VelocityEngine _Engine = new VelocityEngine();
			_Engine.init(vmProps); 
			Application.VM_Template = _Engine.getTemplate(templateName); 
			
			Application._ApplicationContext = getApplicationContext();
		 
		} catch (Exception e) {
			if(null != _Connection && !_Connection.isClosed()) {
	    		Helper.closeConnection(_Connection);
	    	}
	    	
		   _log.error(e.getMessage(), e); throw e;
		}
		
		
	}

}
