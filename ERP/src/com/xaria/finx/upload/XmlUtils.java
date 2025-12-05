package com.xaria.finx.upload;

import java.io.File;
import java.net.MalformedURLException;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.io.SAXReader;

public class XmlUtils {

	public static Document readXML(String XMLfile) throws MalformedURLException,
			DocumentException { 
		return (new SAXReader()).read(new File(XMLfile));

	}
}
