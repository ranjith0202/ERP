package com.xaria.finx.common;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import org.apache.log4j.Logger;
import org.springframework.web.multipart.MultipartFile;


/**
 * @author Guna
 *
 */
public class FileUtiles {
	public static Logger _log = Logger.getLogger(FileUtiles.class);

	public static String validateFile(MultipartFile _File) throws Exception {
			if(null == _File) {
				return null;
			}

			_log.info("File path..."+_File.getOriginalFilename().split("\\.").length);

			if(_File.getOriginalFilename().length() < 1) {
				return "File.invalidFile";
			}

			_log.info("File path..."+_File.getOriginalFilename());

			if(_File.getOriginalFilename().toLowerCase().contains(".xls")) {
				return null;
			}else if( _File.getOriginalFilename().toLowerCase().contains(".xlt")) {
				return null;
			}else{
				return "File.invalidFile";
			}
			
	}

	/**
	 * @param file
	 */
	public static String uploadFile(String filePath,boolean fileCheck,MultipartFile _File) {
		try {

			if(null == _File) {
				return null;
			}
			
			File _RealFile = new File(filePath);
			if (fileCheck && _RealFile.exists()) {
				return "File.already";
			}
			
			FileOutputStream _FileOutputStream = new FileOutputStream(_RealFile);
			_FileOutputStream.write(_File.getBytes());
			_FileOutputStream.close();
			
			 _RealFile = new File(filePath);
			if (fileCheck && _RealFile.exists()) {
				//return "File.already";
			}

		} catch (FileNotFoundException imgExp) {
			imgExp.printStackTrace();
		} catch (IOException imgIOExp) {
			imgIOExp.printStackTrace();
		}
		return null;
	}
	
	public static String updateFile(String filePath,boolean fileCheck,MultipartFile _File) throws Exception {
		try {

			if(null == _File) {
				return null;
			}
			
			File _RealFile = new File(filePath);
			if (_RealFile.exists()) {
				_RealFile.delete();
			}

			_RealFile = new File(filePath);

			FileOutputStream _FileOutputStream = new FileOutputStream(_RealFile);
			_FileOutputStream.write(_File.getBytes());
			_FileOutputStream.close();
			
			 _RealFile = new File(filePath);
			if (fileCheck && _RealFile.exists()) {
				//return "File.already";
			}
			
		} catch (FileNotFoundException imgExp) {
			imgExp.printStackTrace();
			throw imgExp;
			
		} catch (IOException imgIOExp) {
			imgIOExp.printStackTrace();
			throw imgIOExp;
		}
		return null;
	}


	public static String uploadEmpFile(String filePath,boolean isFolderCreate,MultipartFile _File) throws Exception {
		try {

			if(null == _File && ! isFolderCreate) {
				return null;
			}

			_log.info("File path..."+filePath);

			File _RealFile = new File(filePath);

			if( ! _RealFile.exists()) {
				_RealFile.mkdirs();

				_log.info("Folder created path..."+filePath);
			}

			if( ! isFolderCreate) {
				_RealFile = new File(filePath+File.separator+_File.getOriginalFilename().replaceAll(" ", "_"));
				_RealFile.createNewFile();

				FileOutputStream _FileOutputStream = new FileOutputStream(_RealFile);
				_FileOutputStream.write(_File.getBytes());
				_FileOutputStream.close();
			}


		} catch (FileNotFoundException imgExp) {
			imgExp.printStackTrace();
			throw imgExp;
		} catch (IOException imgIOExp) {
			imgIOExp.printStackTrace();
			throw imgIOExp;
		}
		return null;
	}
	
	public static String uploadInputStreamFile(String filePath,Object _object) throws Exception {
		try {

			if(null == _object) {
				return null;
			}
			
		/*	File _RealFile = new File(filePath);
			if (_RealFile.exists()) {
				_RealFile.delete();
			} else {
				_RealFile.mkdirs();
			}

			_RealFile = new File(filePath);*/

			FileOutputStream _FileOutputStream = new FileOutputStream(filePath);
			_FileOutputStream.write((byte[])_object);
			_FileOutputStream.flush();
			_FileOutputStream.close();
			
			/* _RealFile = new File(filePath);
			if (fileCheck && _RealFile.exists()) {
				//return "File.already";
			}*/
			
		} catch (FileNotFoundException imgExp) {
			imgExp.printStackTrace();
		} catch (IOException imgIOExp) {
			imgIOExp.printStackTrace();
		}
		return null;
	}

	public static String[] readCostumeFile(String filePath) throws Exception {
		try {

			_log.info("File path..."+filePath);

			File _RealFile = new File(filePath);

			if(_RealFile.exists()) {
				return _RealFile.list();
			}

		} catch (Exception e) {
			return null;
		}

		return null;
	}


	public static Boolean isFileAvailable(String filePath)  {
		File _RealFile = new File(filePath);
		if (_RealFile.exists()) {
			return Boolean.TRUE;
		} 
		return Boolean.FALSE;
	}
	
	public static File readFile(String filePath,boolean fileCheck) throws Exception  {
		try {
			_log.info("File path..."+filePath);

			File _RealFile = new File(filePath);
			if (_RealFile.exists()) {
				_log.info("if loop...");
				return null;
			}

			FileInputStream _FileInputStream = new FileInputStream(_RealFile);
			_FileInputStream.close();

			return _RealFile;

		} catch (FileNotFoundException imgExp) {
			_log.error(imgExp.getMessage(), imgExp);
			throw null;
		} catch (IOException imgIOExp) {
			_log.error(imgIOExp.getMessage(), imgIOExp);
			throw null;
		}
	}
	
	public static Sheet read(String inputFile) throws IOException, BiffException  {

		try {
			File inputWorkbook = new File(inputFile);
			Workbook  _Workbook =  Workbook.getWorkbook(inputWorkbook);
			Sheet sheet = _Workbook.getSheet(0);
			return sheet;

		} catch (BiffException imgExp) {
			_log.error(imgExp.getMessage(), imgExp);
			throw imgExp;
		}

	}
	
	public static void deleteFile(String filePath) throws Exception {
		try {
			_log.info("File path..."+filePath);

			File _RealFile = new File(filePath);
			if (_RealFile.exists()) {
				_RealFile.delete();
				_log.info("Deleted..."+filePath);

			}

		} catch (Exception imgExp) {
			_log.error(imgExp.getMessage(), imgExp);
			throw imgExp;
		}
	}

	/*public static Sheet read(String inputFile) throws IOException, BiffException  {

		try {
			File inputWorkbook = new File(inputFile);
			Workbook  _Workbook =  Workbook.getWorkbook(inputWorkbook);
			Sheet sheet = _Workbook.getSheet(0);
			return sheet;

		} catch (BiffException imgExp) {
			_log.error(imgExp.getMessage(), imgExp);
			throw imgExp;
		}

	}*/





}
