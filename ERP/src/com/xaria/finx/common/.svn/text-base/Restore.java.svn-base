package com.xaria.finx.common;
public class Restore{
	public boolean restoreDB(String dbUserName, String dbPassword, String source) {
		
			        String[] executeCmd = new String[]{"mysql", "--user=" + dbUserName, "--password=" + dbPassword, "-e", "source "+source};
			 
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
public static void main(String[] args){
	Restore _Restore = new Restore();
	_Restore.restoreDB("finx","finx01","\"C:/dbs/table.sql\"");

	}
}

