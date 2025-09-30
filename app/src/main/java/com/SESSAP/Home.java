package com.SESSAPNEW;



import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.AssetManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.Toast;
import com.SESSAPNEW.R;
import com.db.Contact_Device;
import com.db.Contact_Last_Numbers;
import com.db.Contact_Prj;
import com.db.DatabaseHandler_Dashboard;
import com.global.Global;
import com.webservice.WS_Call;
/*
	Created By : 
	Aakash K Kambad
	SourcePro InfoTech Pvt Ltd 
*/
public class Home extends Activity
{
		
	String[] arr_dev_imei;
	String[] arr_dev_stat;
	ProgressDialog progDailog;
	Context context;
	String str_update = "";

	String strIMEI = "";
	
	DatabaseHandler_Dashboard DB_SES;
	
	Boolean chk_device_reg = false;
	//Button btn_auth;
	 @Override
	    public void onCreate(Bundle savedInstanceState)
	 	{

			Log.e("HOME IMEI","");

	        super.onCreate(savedInstanceState);
	        setContentView(R.layout.home);
	        DB_SES = new DatabaseHandler_Dashboard(this);
	        context = this;

			String serviceName = Context.TELEPHONY_SERVICE;
			TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
			String IMEI = m_telephonyManager.getDeviceId();

			Log.e("IMEI",""+IMEI);

			if(isNullorBlankString(IMEI))
			{
				Log.e("isNullorBlankString","isNullorBlankString");
				List<Contact_Device> contacts = DB_SES.Get_All_device();

				if(contacts.size()==0)
				{
					Log.e("2","2");
					alertDialogDemo();
				}
				else
				{
					arr_dev_imei =  new String[contacts.size()];
					int i = 0;
					for (Contact_Device cn : contacts)
					{
						arr_dev_imei[i] = cn.get_dev_imei();
						i++;
					}

					Log.e("1","1");

					if(arr_dev_imei.length==0)
					{
						Log.e("2","2");
						alertDialogDemo();
					}
					Log.e("3","3");
					if(arr_dev_imei.length>0)
					{
						Log.e("4","4");
						if(arr_dev_imei[0].toString().length()>0)
						{
							Log.e("5","5");
							strIMEI=arr_dev_imei[0].toString();
							Log.e("strIMEI",""+strIMEI);
							Global g = Global.getInstance();
							g.setIMEI(IMEI);

							DB_SES.Check_App_Cln_Inward();
							DB_SES.Check_App_Cln_Outward();
							DB_SES.Check_App_Cln_General_Outward();
							DB_SES.Create_Inward_PO_ITM_Table();

							Check_Data();

						}
						else
						{
							Log.e("6","6");
							alertDialogDemo();
						}
					}

				}


			}
			else
			{
				Global g = Global.getInstance();
				g.setIMEI(IMEI);
				strIMEI=IMEI;
				DB_SES.Check_App_Cln_Inward();
				DB_SES.Check_App_Cln_Outward();
				DB_SES.Check_App_Cln_General_Outward();
				DB_SES.Create_Inward_PO_ITM_Table();

				Check_Data();
			}

	        




	     
	        /*
	        if (Check_Update()) 
	        {
	        	update_alert();
			}
	        else
	        {
	        	Check_Data();
	        }
	        */
	        
	    }
	 
	   public boolean chk_project_data() 
		{
		   Boolean res =false;
		   Boolean net = isNetworkConnected();
		   if (!net)
		   {
			   alert_error_internet("Unable Connect to Server");
			   
		   }
		   else
		   {
			   
		   
		   //String serviceName = Context.TELEPHONY_SERVICE;
           //TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
           //String IMEI = m_telephonyManager.getDeviceId();
			   Log.e("IMEI",""+strIMEI);

			WS_Call ws_save = new WS_Call();
    		String res_save_ws = ws_save.Fetch_Project_Details(strIMEI);

			   Log.e("Fetch_Project_Details"," Home 115");
    		
    		if (res_save_ws.equals("ERR"))
    		{
    			res =  false;
			}
    		else
    		{
    			res =  true;
    			DB_SES.del_all_prj();
    			
    			
    			
    			for (int i = 0; i < ws_save.MDPMPRJID.length; i++) 
    			{
					DB_SES.Add_PRJ(new Contact_Prj(ws_save.MDPMPRJID[i], ws_save.MPRJCODE[i],ws_save.MPRJNAME[i],ws_save.MPRJISALLOW[i],ws_save.MPRJTIMEBOUND[i],ws_save.MPRJTIMELIMIT[i]));
				}
    			
    		}
    		
		   
		   }
		return res;
		   		   
		}
	 
	    public void alert_error_internet(String err_str) 
		{
	    	try {
			    Uri notification = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
			    Ringtone r = RingtoneManager.getRingtone(getApplicationContext(), notification);
			    r.play();
			} catch (Exception e) {
			    e.printStackTrace();
			}
	    	
				AlertDialog alertbox = new AlertDialog.Builder(this).create();
	    		alertbox.setTitle("Alert");
	    		alertbox.setMessage(err_str);
	            alertbox.setIcon(R.drawable.alert3);
	            
	        alertbox.setButton("Ok", new DialogInterface.OnClickListener() {
	            public void onClick(DialogInterface arg0, int arg1) {
	            	
	            	DB_SES.close();
	            	Home.this.finish();
	            	
					
					Intent i = new Intent(getApplicationContext(),
							Home.class);
					startActivity(i);
					moveTaskToBack(true);
	            	 return;
	            }
	        });
	        alertbox.show();
			
		}
	    public boolean isNetworkConnected() 
		{
			  ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
			  NetworkInfo ni = cm.getActiveNetworkInfo();
			  if (ni == null) 
			  {
			   // There are no active networks.
			   return false;
			  }
			  else
			   return true;
		}
	    
		public void  Check_Data()
		{
						progDailog = ProgressDialog.show(Home.this, "", "Loading App");
						
						progDailog.getWindow().setLayout(500, 400);
						
						//Setting the properties
						WindowManager.LayoutParams lp = progDailog.getWindow().getAttributes();
						lp.dimAmount=0.0f;
						//Applying to the screen
						progDailog.getWindow().setAttributes(lp);
 
 
						new Thread() {
						public void run() {
						try
						{
							
											
				
							
						sleep(1000);
						} catch (Exception e) 
						{ 
							alert_error("Sync  Unsuccessfull");
						}
						handler.sendEmptyMessage(0);
						progDailog.dismiss(); }
						}.start();
						

		}
		
		 private Handler handler = new Handler() 
		 {
				@Override
				public void handleMessage(Message msg) 
				{

					//alert_error("Sync  Successfull");
					Boolean cond_1,cond_2,cond_3;
					
					cond_1 = true;
					cond_2 = true;
					cond_3 = true;
					
					cond_1 = Check_Device();
					
					cond_2 = Check_Project_data();
					
					cond_3 = Check_Last_Numbers();
					
					Check_Validate_data(cond_1, cond_2, cond_3);
				    	
				}
		 };
		
		 public void alert_error(String err_str) 
			{
				
			 try {
				    Uri notification = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
				    Ringtone r = RingtoneManager.getRingtone(getApplicationContext(), notification);
				    r.play();
				} catch (Exception e) {
				    e.printStackTrace();
				}
			 
		        	AlertDialog alertbox = new AlertDialog.Builder(this).create();
		    		alertbox.setTitle("Alert");
		    		alertbox.setMessage(err_str);
		            alertbox.setIcon(R.drawable.alert3);
		            
		        alertbox.setButton("Ok", new DialogInterface.OnClickListener() {
		            public void onClick(DialogInterface arg0, int arg1) {
		            	
		            }
		        });
		        alertbox.show();
				
			}
		 
		 
		 public Boolean Check_Device() 
		 {
			 
			 	Boolean bool_chk = false;
				String serviceName = Context.TELEPHONY_SERVICE;
	            TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
	            
	            //String IMEI = m_telephonyManager.getDeviceId();
	            //Global g = Global.getInstance();
	            //g.setIMEI(IMEI);

			 Log.e("Insert_Device_Details strIMEI",""+strIMEI);
			
				int int_dev_avail = DB_SES.count_dev();
				if (int_dev_avail == 0)
				{
					
					//DB_SES.del_all_dev();
					//DB_SES.Add_Device(new Contact_Device("1",strIMEI, "U", "0"));
					
					if (isNetworkConnected()) 
					{
						Log.e("Insert_Device_Details 1",""+strIMEI);

						WS_Call ws_save = new WS_Call();
			    		String res_save_ws = ws_save.Insert_Device_Details(strIMEI, "U");
			    		Log.e("Insert_Device_Details",""+res_save_ws);

			    		if (res_save_ws.toString().equals("ERR"))
			    		{
			    			alert_error_internet("Registration Failed");
			    			bool_chk = false;
			    			
			    		}
			    		else
			    		{
							if (res_save_ws.equals("U"))
							{
								alert_error_internet("Device is Registered. Please contact Project Coordinator for approval");
								chk_device_reg = true;
								bool_chk = false;
							}
							else
							{
								chk_device_reg = true;
								int row_count = DB_SES.update_device_stat("A",strIMEI);
								bool_chk = true;
							}

			    		}

					}
					else
					{
						alert_error_internet("No Internet Connection Found to Fetch Device Data");
						bool_chk = false;
					}					
				}
				else
				{
					List<Contact_Device> contacts = DB_SES.Get_All_device();
					
					 arr_dev_imei =  new String[contacts.size()];
					 arr_dev_stat =  new String[contacts.size()];
		    	
		    		int i = 0;
		    		 for (Contact_Device cn : contacts) 
		    		 {
		    			 arr_dev_imei[i] = cn.get_dev_imei();
		    			 arr_dev_stat[i] = cn.get_dev_stat();		    	
		    			 i++;
		    	     }
		    		 
		    			if (arr_dev_stat[0].equals("U")) 
		    			{
		    				bool_chk = false;
		    				if (isNetworkConnected()) 
		    				{
		    					WS_Call ws_save = new WS_Call();
					    		String res_save_ws = ws_save.Insert_Device_Details(strIMEI, "U");
					    		
					    		res_save_ws = res_save_ws.trim();
					    		
					    		if (res_save_ws.equals("U"))
					    		{
					    			alert_error_internet("Please contact Project Coordinator for approval");
					    			//bool_chk = false;
								}
					    		else
					    		{
					    			//update_device_stat
					    			int row_count = DB_SES.update_device_stat("A",strIMEI);
					    			bool_chk = true;
					    		}
							}
		    				else
		    				{
		    					alert_error_internet("No Internet Connection Found to Check Device Data");
		    				}
						}
		    			else
		    			{
		    				bool_chk = true;
		    				if (isNetworkConnected()) 
		    				{
		    					WS_Call ws_save = new WS_Call();
					    		String res_save_ws = ws_save.Insert_Device_Details(strIMEI, "U");
					    		
					    		
					    		
					    		res_save_ws = res_save_ws.trim();
					    		
					    		if (res_save_ws.equals("U"))
					    		{
					    			alert_error_internet("Please contact Project Coordinator for approval");
					    			//bool_chk = false;
								}
					    		else
					    		{
					    			//update_device_stat
					    			int row_count = DB_SES.update_device_stat("A",strIMEI);
					    			bool_chk = true;
					    		}
		    			}
							
								
							
				}
				}
				return bool_chk;
				
		 }
	 
		 
		 
		 
		 public Boolean Check_Project_data() 
		 {
			 Boolean bool_chk_prj = false;
			 
			 
				int int_prj_avail = DB_SES.count_prj();
    			if (int_prj_avail == 0) 
    			{
    				  Boolean net = isNetworkConnected();
    				   if (!net)
    				   {
    					   alert_error_internet("No Internet Connection Found to Sync Project Details");
    					   
    				   }
    				   else
    				   {
    					   
    					   //String serviceName = Context.TELEPHONY_SERVICE;
    			           //TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
    			           //String IMEI = m_telephonyManager.getDeviceId();

    						WS_Call ws_save = new WS_Call();
    			    		String res_save_ws = ws_save.Fetch_Project_Details(strIMEI);

						   Log.e("Fetch_Project_Details"," Home 411");
						   Log.e("IMEI",""+strIMEI);
    			    		
    			    		if (res_save_ws.equals("ERR"))
    			    		{
    			    			bool_chk_prj =  false;
    						}
    			    		else
    			    		{
    			    			bool_chk_prj =  true;
    			    			DB_SES.del_all_prj();

    			    			for (int i = 0; i < ws_save.MDPMPRJID.length; i++) 
    			    			{
									DB_SES.Add_PRJ(new Contact_Prj(ws_save.MDPMPRJID[i], ws_save.MPRJCODE[i],ws_save.MPRJNAME[i],ws_save.MPRJISALLOW[i],ws_save.MPRJTIMEBOUND[i],ws_save.MPRJTIMELIMIT[i]));
    							}
    			    			
    			    		}
    			    		
    				   }
    				
    			}
    			else
    			{
    				
		   		 	
    				if (isNetworkConnected()) 
    				{
    					//String serviceName = Context.TELEPHONY_SERVICE;
 			           //TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
 			           //String IMEI = m_telephonyManager.getDeviceId();
 						WS_Call ws_save = new WS_Call();
 			    		String res_save_ws = ws_save.Fetch_Project_Details(strIMEI);
 			    		
 			    		
 			    		if (res_save_ws.equals("ERR"))
 			    		{
 			    			bool_chk_prj =  false;
 			    			return bool_chk_prj;
 						}
 			    		else
 			    		{
 			    			bool_chk_prj =  true;
 			    			DB_SES.del_all_prj();
 			    			
 			    			
 			    			
 			    			for (int i1 = 0; i1 < ws_save.MDPMPRJID.length; i1++) 
 			    			{
 			    				//DB_SES.Add_PRJ(new Contact_Prj(ws_save.MDPMPRJID[i1], ws_save.MPRJCODE[i1],ws_save.MPRJNAME[i1]));
								DB_SES.Add_PRJ(new Contact_Prj(ws_save.MDPMPRJID[i1], ws_save.MPRJCODE[i1],ws_save.MPRJNAME[i1],ws_save.MPRJISALLOW[i1],ws_save.MPRJTIMEBOUND[i1],ws_save.MPRJTIMELIMIT[i1]));
 			    				bool_chk_prj = true;
 							}
 			    		
 			    		}
					       			
			    		}
    				
    				bool_chk_prj = true;
		   		 	
		   		 	
		   		 	
    			}
			 
			 
			 return bool_chk_prj;
			
		 }
		 
		 
		 
		 public Boolean Check_Last_Numbers() 
		 {
			Boolean bool_inward = false;
		    
			int count_last_no = DB_SES.count_LAST_NOS();
			
			if (count_last_no == 0 ) 
			{
				
				
				if (!isNetworkConnected()) 
				{
					alert_error_internet("No Internet Connection Found to Sync Last Numbers");
					return false;
				}
				else
				{
					
					// Adding Common Raw
					DB_SES.Add_LAST_NUMBERS(new Contact_Last_Numbers(
							"0", 
							"0", 
							"0"
							));
					
					
					
					// Getting Inward Max Number
					 WS_Call wsc = new WS_Call();
		 	         String inward_no_server = wsc.Get_Inward_Number();
		 	        Log.e("inward_no_server",""+inward_no_server);
		 	         
		 	         if (inward_no_server.equals("ERR")) 
		 	         {
		 	        	 return false;
					}
		 	         else
		 	         {
		 	        	int local_inward_no 		= DB_SES.Max_INWARD_Last_Number();
			        	int server_inward_no		= Integer.parseInt(inward_no_server);
					
			        	if (server_inward_no > local_inward_no) 
			        	{

				 	         DB_SES.update_LAST_INWARD_NO(inward_no_server);
				 	         bool_inward = true;
				 	         
						}
			        	
		 	         }
		 	         
		 	         
		 	         
		 	         
		 	      // Getting Outward max number
		 	         String outward_no_server = wsc.Get_Outward_Number();
		 	        
		 	         
		 	         if (outward_no_server.equals("ERR")) 
		 	         {
		 	        	 return false;
					}
		 	         else
		 	         {
		 	        	int local_outward_no 		= DB_SES.Max_OUTWARD_Last_Number();
			        	int server_outward_no		= Integer.parseInt(outward_no_server);
			        	
			        	if (server_outward_no > local_outward_no) 
			        	{
			        		DB_SES.update_LAST_OUTWARD_NO(outward_no_server);
				 	         bool_inward = true;
			        	}
		 	        	 
		 	         }
		 	         
		 	         
		 	         
		 	        // Getting General Outward max number
		 	        String gen_outward_no_server = wsc.Get_General_Outward_Number();
		 	        
		 	         
		 	         if (gen_outward_no_server.equals("ERR")) 
		 	         {
		 	        	 return false;
					}
		 	         else
		 	         {
		 	        	int local_outward_no 		= DB_SES.Max_GENERAL_OUTWARD_Last_Number();
			        	int server_outward_no		= Integer.parseInt(gen_outward_no_server);
			        	
			        	if (server_outward_no > local_outward_no) 
			        	{
			        		DB_SES.update_LAST_GENERAL_OUTWARD_NO(gen_outward_no_server);
				 	         bool_inward = true;
			        	}
		 	        	 
		 	         }
		 	         
		 	         
				}
			
	 	         

			}
			else 
			{
				
				if (isNetworkConnected()) 
				{
					
					try {
						 WS_Call wsc = new WS_Call();
			 	         String inward_no_server = wsc.Get_Inward_Number();		
			 	         
			 	         
			 	        int local_inward_no 		= DB_SES.Max_INWARD_Last_Number();
			        	int server_inward_no		= Integer.parseInt(inward_no_server);
					
			        	if (server_inward_no > local_inward_no) 
			        	{

				 	         DB_SES.update_LAST_INWARD_NO(inward_no_server);
				 	         bool_inward = true;
				 	         
						}
			        	
			        	
			 	       
			 	         
			 	         String outward_no_server = wsc.Get_Outward_Number();	
			 	         
			 	         
			 	        int local_outward_no 		= DB_SES.Max_OUTWARD_Last_Number();
			        	int server_outward_no		= Integer.parseInt(outward_no_server);
			        	
			        	if (server_outward_no > local_outward_no) 
			        	{
			        		DB_SES.update_LAST_OUTWARD_NO(outward_no_server);
				 	         bool_inward = true;
			        	}
			        	
			        	
			        	
			        	
			        	   // Getting General Outward max number
			 	        String gen_outward_no_server = wsc.Get_General_Outward_Number();
			 	        
			 	        	int local_outward_no1 		= DB_SES.Max_GENERAL_OUTWARD_Last_Number();
				        	int server_outward_no1		= Integer.parseInt(gen_outward_no_server);
				        	
				        	if (server_outward_no1 > local_outward_no1) 
				        	{
				        		DB_SES.update_LAST_GENERAL_OUTWARD_NO(gen_outward_no_server);
					 	         bool_inward = true;
				        	}
			 	        	 
			 	         
					} catch (Exception e) {
						// TODO: handle exception
						bool_inward = false;
					}
					 
				}
				
				 bool_inward = true;
			}
			
			if (isNetworkConnected()) 
			{
				// Read Version Name From Server with Reading text file
				String Server_Ver 		= "";
				String Current_ver		= "";
				String tmp_server_Ver	= "";
				try 
				{
				    // Create a URL for the desired page
					Global G_Get_Ver 	= Global.getInstance();
					String IP 			= G_Get_Ver.getServer_IP();
					IP					= "http://103.27.120.55/";
					URL url 			= new URL(IP + "sessapapk/APKVersion.txt");
					
				    // Read all the text returned by the server
				    BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));
				    String str;
				    while ((str = in.readLine()) != null) 
				    {
				    	 tmp_server_Ver = str;

				    }
				    in.close();
				} 
				catch (MalformedURLException e) 
				{
				} 
				catch (IOException e) 
				{
				}
				
				
				try 
				{
						Server_Ver			= tmp_server_Ver.substring(0,3);
						Float flt_sdf =  Float.parseFloat(Server_Ver); 
					
				} catch (Exception e) 
				{
					//Server_Ver			= "2.0";
						//alert_error("Try Again");
						
					// TODO: handle exception
				}
				//Server_Ver			= "2.0";
						Current_ver 			= Get_Current_Version();
						
						try {
							
						
				if (Float.parseFloat(Server_Ver) > Float.parseFloat(Current_ver)) 
	           	 {
						//downloadInstall();
						str_update = Server_Ver;
	           	}
				else
				{
						//alert_error("No update Available");
						str_update = "";
				}
						} catch (Exception e) {
							// TODO: handle exception
						}
						
			}
			
			return bool_inward;
		 }
		 
		 public void Check_Validate_data(Boolean a1,Boolean a2,Boolean a3) 
		 {
			 Log.e("Home Bool A1",a1.toString());
			 Log.e("Home Bool A2",a2.toString());
			 Log.e("Home Bool A3",a3.toString());

			 List<Contact_Device> contacts1 = DB_SES.Get_All_device();

			 Log.e("Home contacts1",contacts1.size()+"");

			 if(contacts1.size()==0)
			 {
				 DB_SES.del_all_dev();
				 DB_SES.Add_Device(new Contact_Device("1",strIMEI, "U", "0"));
			 }

			 List<Contact_Device> contacts = DB_SES.Get_All_device();
			 Log.e("Home contacts",contacts.size()+"");

			 arr_dev_imei =  new String[contacts.size()];
			 arr_dev_stat =  new String[contacts.size()];

			 int i = 0;
			 for (Contact_Device cn : contacts)
			 {
				 arr_dev_imei[i] = cn.get_dev_imei();
				 arr_dev_stat[i] = cn.get_dev_stat();
				 i++;
			 }
			 Global g = Global.getInstance();
			 g.setIMEI(arr_dev_imei[0]);
			 
			 if (a1 == true & a2 == true & a3 == true) 
				{
					DB_SES.close();
					finish();


					
					Intent i1 = new Intent(getApplicationContext(),Menu.class);
					
					if (!str_update.equals("")) 
					{
						i1.putExtra("AlERT_UPDATE",str_update);
					}
					

					g = Global.getInstance();
					g.set_bln_Starting(true);
					
					str_update = "";
					startActivity(i1);
				}
			 else
			 {				 
				 if (!chk_device_reg) 
				 {
					 alert_error_internet("Please contact Project Coordinator For Valid Data");
					 chk_device_reg = false;
				}
				 				
			 }
					
		 }
		 
		  public String Get_Current_Ver()
		   {
		   	   String ver = "0";
		       PackageManager manager = context.getPackageManager();
		       PackageInfo info = null;
		       try {
				info = manager.getPackageInfo(context.getPackageName(),0);
			} catch (NameNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		   	
			ver = info.versionName;
			
		   	return ver;
		     	
		   }
		  
		 public Boolean Check_Update() 
		 {
			 String Server_Ver;
			 String Str_Curr_Ver;
			 
			 // Get Curr Ver
			 Str_Curr_Ver = Get_Current_Ver();
			 //
			 
			 // Get Server Ver
			 WS_Call ws = new WS_Call();
			 Server_Ver = ws.Get_Server_Version();
			 
			 if (Server_Ver.equals("ERR"))
           	 {
           		return false;
           	 }
			 
			 if (Float.parseFloat(Server_Ver) > Float.parseFloat(Str_Curr_Ver)) 
           	 {
           		 
           				return true;
           	 }
			 
			 
			 
			 
			return false;
		}
		 
		 public void update_alert()
			{
				AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(context);

				// set title
				alertDialogBuilder.setTitle(" SES ");
				alertDialogBuilder.setIcon(R.drawable.alert3);
				// set dialog message
				alertDialogBuilder
						.setMessage("New Update Available  \nDo You want update Application ?")
						.setCancelable(true)
						.setPositiveButton("YES",
								new DialogInterface.OnClickListener() {
									public void onClick(
											DialogInterface dialog, int id) {
										DB_SES.close();
										
										// Download & Install
										Downlaod_Install();
									

								}
							});
						alertDialogBuilder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
							
							public void onClick(DialogInterface dialog, int id) {
								// TODO Auto-generated method stub
								
							
							}
						});
				AlertDialog alertDialog = alertDialogBuilder.create();

				// show it
				alertDialog.show();
			}
		 
		 
		 public void Downlaod_Install( )
		 {
			
			
			 try {			

				 //alert_error_apk("Wait For a Moment");
				 
				 progDailog = ProgressDialog.show(Home.this, "Please Wait", "Downloading APK");
			   	 
			   	 
			   		new Thread() {
			   		public void run() {
			   		try{
						
			   													
			   		sleep(1000);
			   		} catch (Exception e) 
			   		{ 
			   		
			   		}
			   		handler123.sendEmptyMessage(0);
			   		progDailog.dismiss(); }
			   		}.start();
				 //--------------------------------
		
		
			 } catch (Exception e) {
					// TODO: handle exception
				}
		
	   		
	     }  
		 
		 Handler handler123 = new Handler() 
		 {
				@Override
				public void handleMessage(Message msg) 
				{					
							try 
							{							
								Global g_ip = Global.getInstance();
								String ip = g_ip.getServer_IP();
								
				        	  String apkurl = 	ip + "sessapapk/SESSAP.apk";
				        	  
				        	 
							    String outputFileName = "SESSAP.apk";
							    
				               URL url = new URL(apkurl);
				               HttpURLConnection c = (HttpURLConnection) url.openConnection();
				               c.setRequestMethod("GET");
				               c.setDoOutput(true);
				               c.connect();
				               
				               
				           	Context context = getApplicationContext();
							  File myDir = context.getFilesDir(); //Creating an internal dir;
					            File fileWithinMyDir = new File(myDir, "SESSAP.apk"); //Getting a file within the dir.
					            myDir.mkdirs();
					        
									FileOutputStream fos = new FileOutputStream(fileWithinMyDir);
									  InputStream is = c.getInputStream();

						               byte[] buffer = new byte[1024];
						               int len1 = 0;
						               while ((len1 = is.read(buffer)) != -1) {
						                   fos.write(buffer, 0, len1);
						               }
						               fos.close();
						               is.close();
						       
							
								String fname = fileWithinMyDir.getAbsolutePath ();
								String file_dwn_path = fileWithinMyDir.getAbsolutePath ();
								 Toast.makeText (getApplicationContext(), "Saved " + fname, Toast.LENGTH_LONG).show ();
								 
								 
								 String path = fname;
								 String permission="666";

								 try {
								     String command = "chmod " + permission + " " + path;
								     Runtime runtime = Runtime.getRuntime();
								     runtime.exec(command);
								 } catch (IOException e) {
								     e.printStackTrace();
								 }
								 
								 finish();
								 
								 Intent i = new Intent(getApplicationContext(),Home.class);
						 			startActivity(i);
						 			
								  Intent intent = new Intent(Intent.ACTION_VIEW);
							        intent.setDataAndType(Uri.fromFile(new    File(file_dwn_path)), "application/vnd.android.package-archive");
							        startActivity(intent); 
						
					   			
								
								
							} catch (Exception e) {
								// TODO: handle exception
							}
					
					
					
				}
				};


				
				
				 public String Get_Current_Version()
				   {
				   	   String ver = "0";
				       PackageManager manager = context.getPackageManager();
				       PackageInfo info = null;
				       try {
						info = manager.getPackageInfo(context.getPackageName(),0);
					} catch (NameNotFoundException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				   	
					ver = info.versionName;
					
				   	return ver;
				     	
				   }


	void alertDialogDemo()
	{
		// get alert_dialog.xml view
		LayoutInflater li = LayoutInflater.from(this);
		View promptsView = li.inflate(R.layout.alert_dialog, null);

		AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(Home.this);
		//AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(getApplicationContext());

		// set alert_dialog.xml to alertdialog builder
		alertDialogBuilder.setView(promptsView);

		final EditText userInput = (EditText) promptsView.findViewById(R.id.alertdialogtxtedt);

		// set dialog message
		alertDialogBuilder
				.setCancelable(false)
				.setPositiveButton("OK", new DialogInterface.OnClickListener() {
					public void onClick(DialogInterface dialog, int id) {
						// get user input and set it to result
						// edit text
						if(userInput.getText().toString().length()!=15)
						{
							Toast.makeText(getApplicationContext(), "Enter Valid IMEI No: " + userInput.getText().toString(), Toast.LENGTH_SHORT).show();
							alertDialogDemo();
						}
						else
						{


							strIMEI=userInput.getText().toString();

							int int_dev_avail = DB_SES.count_dev();
							DB_SES.del_all_dev();
							DB_SES.Add_Device(new Contact_Device("1",strIMEI, "U", "0"));

							Global g = Global.getInstance();
							g.setIMEI(strIMEI);

							DB_SES.Check_App_Cln_Inward();
							DB_SES.Check_App_Cln_Outward();
							DB_SES.Check_App_Cln_General_Outward();
							DB_SES.Create_Inward_PO_ITM_Table();

							Check_Data();
						}

					}
				})
				.setNegativeButton("Cancel",
						new DialogInterface.OnClickListener() {
							public void onClick(DialogInterface dialog, int id) {
								dialog.cancel();
							}
						});

		// create alert dialog
		AlertDialog alertDialog = alertDialogBuilder.create();

		// show it
		alertDialog.show();
	}

	public static boolean isNullorBlankString(String text)
	{
		return (text == null || text.trim().equals("null") || text.trim()
				.length() <= 0);
	}
}
