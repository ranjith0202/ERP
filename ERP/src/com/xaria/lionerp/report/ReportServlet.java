package com.xaria.lionerp.report;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRPdfExporterParameter;

public class ReportServlet extends HttpServlet
{

	public void service(HttpServletRequest request,HttpServletResponse response)
	throws IOException, ServletException {

		OutputStream outputStream = null;
		try {
		 HttpSession _HttpSession = request.getSession(false);
		 
			response.setContentType("application/pdf");
			response.setHeader("Pragma", "public");
			response.setHeader("Cache-Control", "max-age=0");
			JRPdfExporter _PdfExporter = new JRPdfExporter();
			
		 if(null != _HttpSession.getAttribute("JsaperReportObject")) {
			 JasperPrint jsaperReportObject = (JasperPrint)_HttpSession.getAttribute("JsaperReportObject");
				_PdfExporter.setParameter(JRExporterParameter.JASPER_PRINT, jsaperReportObject);
		 } else {
			 List<JasperPrint> jsaperReportObject = (ArrayList<JasperPrint>)_HttpSession.getAttribute("JsaperReportObjList");
				_PdfExporter.setParameter(JRExporterParameter.JASPER_PRINT_LIST, jsaperReportObject);
		 }

		
		
		 outputStream = response.getOutputStream();
		 response.setContentType("application/pdf");
		 //response.setHeader("Content-Disposition","inline, filename=myReport.pdf");
         
			_PdfExporter.setParameter(JRPdfExporterParameter.OUTPUT_STREAM, outputStream);
			//_PdfExporter.setParameter(JRPdfExporterParameter.PDF_JAVASCRIPT,"this.print()");
		//	_PdfExporter.setParameter(JRPdfExporterParameter.PRINT_SCALING,"Fit");
			//_PdfExporter.setParameter(JRPdfExporterParameter.PDF_JAVASCRIPT,"this.print({bUI: true,bSilent: true,bShrinkToFit: true});");
			_PdfExporter.setParameter(JRPdfExporterParameter.PDF_JAVASCRIPT,"this.print({bShrinkToFit: true});");
			
			_PdfExporter.exportReport();
			_PdfExporter = null;

			if(_HttpSession.getAttribute("JsaperReportObject")!=null) {
				_HttpSession.removeAttribute("JsaperReportObject");
			} else {
				_HttpSession.removeAttribute("JsaperReportObjList");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally{
			if(outputStream != null){
				outputStream.flush();
				outputStream.close();
			}
		}

	}



}
