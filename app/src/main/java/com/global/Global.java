package com.global;

import android.util.Log;
/*
Created By : 
Aakash K Kambad
SourcePro InfoTech Pvt Ltd 
*/
public class Global {

	private static Global instance;
	
			//public String Server_IP = "http://192.168.0.35/"; 	// Local Server
			//public String Server_IP = "http://119.226.214.91/";     // Test Server
			//public String Server_IP = "http://180.179.36.89/"; 		// Live Server			
			//public String Server_IP = "http://103.27.120.47/"; 		// KHS Test Server			
			//public String Server_IP = "http://localhost/"; 		// Live Server 2
			//public String Server_IP = "http://10.200.1.56/"; //Test Server        
	
	//public String Server_IP 	= "http://192.168.0.118/"; 			// MY PC
	public String Server_IP 	= "http://192.168.0.224/"; 		// Live Server 2
			
	public String IMEI 				= "";	
	public String Curr_Prj_ID 		= "";
	public String Curr_Prj_Code 	= "";
	public String Curr_Prj_IsAllowOth 	= "";

	public String Curr_Prj_TimeBound 	= "";
	public String Curr_Prj_TimeLimit 	= "";

	public String App_Language 		= "";
	public Boolean Chk_Transfer_Notification  = true;
	public String Net_Stat_GSM 		= "";
	public String Net_Stat_WIFI 	= "";
	public String Curr_Prj_Name 	= "";
	public String Outward_i_no 		= "";
	public String Outward_imei_no 	= "";
	
	public Boolean bln_Starting 	= false;


	public String get_Curr_Prj_TimeBound() {
		return Curr_Prj_TimeBound;
	}

	public void set_Curr_Prj_TimeBound(String Curr_Prj_TimeBoundvar) {
		Curr_Prj_TimeBound = Curr_Prj_TimeBoundvar;
	}

	public String get_Curr_Prj_TimeLimit() {
		return Curr_Prj_TimeLimit;
	}

	public void set_Curr_Prj_TimeLimit(String Curr_Prj_TimeLimitvar) {
		Curr_Prj_TimeLimit = Curr_Prj_TimeLimitvar;
	}

	
	public Boolean get_bln_Starting() 
	{
		return bln_Starting;
	}

	public void set_bln_Starting(Boolean bln_Startingvar) 
	{
		bln_Starting = bln_Startingvar;
	}
	
	public String get_Net_Stat_GSM() 
	{
		return Net_Stat_GSM;
	}

	public void set_Net_Stat_GSM(String net_Stat_GSM) 
	{
		Net_Stat_GSM = net_Stat_GSM;
	}

	public String get_Net_Stat_WIFI() 
	{
		return Net_Stat_WIFI;
	}

	public void set_Net_Stat_WIFI(String net_Stat_WIFI) 
	{
		Net_Stat_WIFI = net_Stat_WIFI;
	}

	
	public Boolean get_Chk_Transfer_Notification() 
	{
		return Chk_Transfer_Notification;
	}

	public void set_Chk_Transfer_Notification(Boolean chk_Transfer_Notification) 
	{
		Chk_Transfer_Notification = chk_Transfer_Notification;
	}

	public String get_App_Language() 
	{
		return App_Language;
	}

	public void set_App_Language(String app_Language) 
	{
		App_Language = app_Language;
	}
	
	public String getCurr_Prj_Code() 
	{
		return Curr_Prj_Code;
	}

	public void setCurr_Prj_Code(String curr_Prj_Code) {
		Curr_Prj_Code = curr_Prj_Code;
	}

	public String get_Outward_imei_no() 
	{
		return Outward_imei_no;
	}

	public void set_Outward_imei_no(String outward_imei_no) 
	{
		Outward_imei_no = outward_imei_no;
	}

	public String get_Outward_i_no() 
	{
		return Outward_i_no;
	}

	public void set_Outward_i_no(String outward_i_no) 
	{
		Outward_i_no = outward_i_no;
	}

	public String getCurr_Prj_ID() {
		return Curr_Prj_ID;
	}

	public void setCurr_Prj_ID(String curr_Prj_ID) {
		Curr_Prj_ID = curr_Prj_ID;
	}
	
	public void setCurr_Prj_IsAllowOth(String curr_Prj_IsAllowOth) {
		Curr_Prj_IsAllowOth = curr_Prj_IsAllowOth;
	}

	public String getCurr_Prj_Name() {
		return Curr_Prj_Name;
	}

	public void setCurr_Prj_Name(String curr_Prj_Name) {
		Curr_Prj_Name = curr_Prj_Name;
	}

	

	
	
	public String getIMEI() {
		return IMEI;
	}

	public void setIMEI(String iMEI) {
		IMEI = iMEI;
	}

	public String getServer_IP() {
		return Server_IP;
	}

	public void setServer_IP(String server_IP) {
		Server_IP = server_IP;
	}


	// Restrict the constructor from being instantiated
	private Global()
	{
	}
	
	public static synchronized Global getInstance() 
	{
		if (instance == null) {
			instance = new Global();
		}
		return instance;
	}
}
