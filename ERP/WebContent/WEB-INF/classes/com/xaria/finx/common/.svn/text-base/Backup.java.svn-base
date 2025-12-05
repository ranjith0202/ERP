package com.xaria.finx.common;

public class Backup{
	public boolean tbBackUp(String dbName, String dbUserName, String dbPassword, String path)
	{
		 
		        String executeCmd = "mysqldump -u " + dbUserName  + " -p" + dbPassword  + " --add-drop-database -B " + dbName  + " -r " + path;
		        
		        System.out.println("executeCmd..............>"+executeCmd);
		        
		        Process runtimeProcess;
		        try {
		 
		            runtimeProcess = Runtime.getRuntime().exec(executeCmd);
		            
		           // System.out.println("runtimeProcess..............>"+Runtime.getRuntime().exec(executeCmd));
		            int processComplete = runtimeProcess.waitFor();
		            System.out.println("processComplete..............>"+processComplete);
		            if (processComplete == 0) {
		                System.out.println("Backup created successfully");
		                return true;
		            } else {
		                System.out.println("Could not create the backup");
		            }
		        } catch (Exception ex) 
		        {
		            ex.printStackTrace();
		        }
		 
		        return false;
		    }
	public static void main(String[] args){
		Backup _Backup = new Backup();
		_Backup.tbBackUp("finx","finx","finx01","/home/xaria04/table3.sql");

		}
	}




