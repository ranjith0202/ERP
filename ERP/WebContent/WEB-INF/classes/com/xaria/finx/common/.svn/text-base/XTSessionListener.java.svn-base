package com.xaria.finx.common;

import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionBindingListener;

 
 
public class XTSessionListener implements HttpSessionBindingListener {

	/*public void sessionCreated(HttpSessionEvent  event) {
		try {
			 
			System.out.println("Created.....Application.userSessionMap..."+Application.userSessionMap);
		} catch(Exception e) {
			e.printStackTrace();
		}
	}


	public void sessionDestroyed(HttpSessionEvent  event) {
		try {
			HttpSession _HttpSession = event.getSession();
			Application.userSessionMap.remove(_HttpSession.getAttribute("USER_ID"));  
			System.out.println("Deleted......Application.userSessionMap..."+Application.userSessionMap);
		} catch(Exception e) {
			e.printStackTrace();
		} 
	} */
	
	
	public void valueBound(HttpSessionBindingEvent event)
	{
		try
		{
			 System.out.println("Sess Created...........");
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}


	public void valueUnbound(HttpSessionBindingEvent event)
	{
		try
		{
			 System.out.println("Sess deleted...........");

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

	}
}
