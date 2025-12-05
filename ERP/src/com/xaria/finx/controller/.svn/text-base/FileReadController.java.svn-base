package com.xaria.finx.controller;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.xaria.finx.common.Application;

public class FileReadController extends HttpServlet {
	 
	public void service(HttpServletRequest request,HttpServletResponse response)
	throws IOException, ServletException {

		try { 
			
			String filePath = request.getParameter("PHOTO_PATH");
			
			response.setContentType("application/jpge");
			response.setHeader("Pragma", "public");
			response.setHeader("Cache-Control", "max-age=0");
		
			File _RealFile = new File(filePath+".jpg");
			
			if(!_RealFile.exists()) {
				_RealFile = new File(Application.NO_PHOTO_IMAGE_PATH+"photoNotAvail.jpg");
			}
			
			BufferedInputStream _Stream = new BufferedInputStream(new FileInputStream(_RealFile)) ;
			
			int value = 0;
			while( (value = _Stream.read()) != -1) {
				response.getOutputStream().write(value);
			}
			 
			response.getOutputStream().flush();
			response.getOutputStream().close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}