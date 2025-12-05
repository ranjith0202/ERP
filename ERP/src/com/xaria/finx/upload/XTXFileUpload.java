package com.xaria.finx.upload;

import java.io.File;
import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.multipart.MultipartFile;

import com.xaria.finx.common.Application;

/**
 * 
 * @author Gunasekaran G
 * 
 */
public class XTXFileUpload {
	private Logger _log = Logger.getLogger(XTXFileUpload.class);
	private Long uploadedFileSize;
	private String uploadedFileType, uploadedFileName, uploadedFileURL,
			tempFolder, fileName;
	private boolean checkTxtFile;

	public boolean isCheckTxtFile() {
		return checkTxtFile;
	}

	public void setCheckTxtFile(boolean checkTxtFile) {
		this.checkTxtFile = checkTxtFile;
	}

	public XTXFileUpload() {
	}

	public Long getUploadedFileSize() {
		return uploadedFileSize;
	}

	public String getUploadedFileType() {
		return uploadedFileType;
	}

	public String getUploadedFileName() {
		return uploadedFileName;
	}

	public String getUploadedFileURL() {
		return uploadedFileURL;
	}

	public String doUpload(MultipartFile uploadedFile,
			HttpServletRequest request) throws IOException {
		if (uploadedFile.isEmpty()) {
			return "Common.InvalidPath";
		}
		tempFolder = Application._ServletContext.getRealPath("/WEB-INF")
				+ "/temp_files";
		fileName = Application._ServletContext.getRealPath("/WEB-INF")
				+ "/temp_files/" + request.getSession(false).getId();
		File tempDir = new File(tempFolder);
		tempDir.mkdir();
		File uploadFile = new File(fileName);
		uploadFile.mkdir();

		String OriginalFilename = uploadedFile.getOriginalFilename();

		if (null == OriginalFilename || OriginalFilename.equals(""))
			return "Common.Mandatory";

		int index = OriginalFilename.lastIndexOf('/');

		if (index >= 0) {
			uploadedFileName = OriginalFilename.substring(index + 1);
		} else {
			index = OriginalFilename.lastIndexOf('\\');

			if (index >= 0) {
				uploadedFileName = OriginalFilename.substring(index + 1);
			} else {
				uploadedFileName = OriginalFilename;
			}
		}

		if (uploadedFileName.equals("")) {
			tempDir.delete();
			uploadFile.delete();
		}

		uploadedFileSize = new Long(uploadedFile.getSize());
		uploadedFileType = uploadedFile.getContentType();

		int index1 = uploadedFileName.indexOf('.');

		if (index1 < 0)
			return "Common.Mandatory";
		String fileExtn = uploadedFileName.substring(index1, uploadedFileName
				.length());

		if (checkTxtFile) {
			if (!fileExtn.equalsIgnoreCase(".txt"))
				return "Common.txtFileFormat";
		} else {
			if (!fileExtn.equalsIgnoreCase(".csv"))
				return "Common.CsvFileFormat";
		}

		if (uploadedFileSize <= 0)
			return "Common.NoRecordsintheFile";

		File file = new File(fileName + File.separatorChar + uploadedFileName);
		uploadedFileURL = file.getAbsolutePath();
		FileCopyUtils.copy(uploadedFile.getBytes(), file);

		return null;
	}

	public void doDelete() {
		if (tempFolder != null && fileName != null && uploadedFileURL != null) {
			File tempFolderDelete = new File(tempFolder);
			File fileNameDelete = new File(fileName);
			File file_to_delete = new File(uploadedFileURL);

			if (!file_to_delete.delete()) {
				_log.info("cannot delete the file " + uploadedFileURL);
			}

			if (!fileNameDelete.delete()) {
				_log.info("cannot delete the folder " + tempFolder);
			}

			if (!tempFolderDelete.delete()) {
				_log.info("cannot delete the folder " + fileName);
			}
		}
	}
}
