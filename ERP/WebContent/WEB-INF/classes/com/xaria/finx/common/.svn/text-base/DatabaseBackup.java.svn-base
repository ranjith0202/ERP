package com.xaria.finx.common;

import com.xaria.finx.common.DatabaseBackup;

public class DatabaseBackup {

	public static void main(String args[]) {
		DatabaseBackup objDB = new DatabaseBackup();
		/*String dbName = "training";
		String dbUserName = "training";
		String dbPassword = "training01";
		String path = "C:/sat/training.sql";*/
		
		String dbName = "finx_fresh";
		String dbUserName = "finx_fresh";
		String dbPassword = "finx01";
		//String path = "C:/sat/training.sql";
		String path = "/home/xaria04/table.sql";
		boolean dbFlag = objDB.xTDBRestore(dbUserName, dbPassword, path);
		//boolean dbFlag = objDB.xTDBbackup(dbName, dbUserName, dbPassword, path);
		//home/xaria04/Desktop/table.sql\
		System.out.println(dbFlag);

	}

	private boolean xTDBbackup(String dbName, String dbUserName,
			String dbPassword, String path) {
		String executeCmd = "mysqldump -u " + dbUserName + " -p" + dbPassword
				+ " --add-drop-database -B " + dbName + " -r " + path;
		Process runtimeProcess;
		try {
			runtimeProcess = Runtime.getRuntime().exec(executeCmd);
			int processComplete = runtimeProcess.waitFor();
			if (processComplete == 0) {
				System.out.println("Backup created successfully");
				return true;
			} else {
				System.out.println("Could not create the backup");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return false;
	}

	public boolean xTDBRestore(String dbUserName, String dbPassword, String source) {

		String[] executeCmd = new String[] { "mysql", "--user=" + dbUserName,
				"--password=" + dbPassword, "-e", "source " + source };
		Process runtimeProcess;

		try {
			runtimeProcess = Runtime.getRuntime().exec(executeCmd);
			int processComplete = runtimeProcess.waitFor();
			if (processComplete == 0) {
				System.out.println("Backup restored successfully");
				return true;
			} else {
				System.out.println("Could not restore the backup");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return false;
	}

}
