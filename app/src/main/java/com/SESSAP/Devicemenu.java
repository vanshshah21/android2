
package com.SESSAPNEW;


import java.util.List;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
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
import android.view.View.OnClickListener;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.Toast;

import com.SESSAPNEW.R;
import com.db.Contact_Device;
import com.db.Contact_Inward;
import com.db.Contact_Last_Numbers;
import com.db.Contact_PO;
import com.db.Contact_POITM;
import com.db.Contact_Prj;
import com.db.DatabaseHandler_Dashboard;
import com.global.Global;
import com.webservice.WS_Call;
/*
	Created By : 
	Aakash K Kambad
	SourcePro InfoTech Pvt Ltd 
*/
public class Devicemenu extends Activity
{
	Button btn_back,btn_sync_po,btn_sync_poITMLVL;
	ProgressDialog progDailog;

	String year1;
	String year2;
	String month1;
	String month2;
	String day1;
	String day2;
	String str_selected_date;
	
	int POItm_PO_Transfer = 0;
	
	String start_date 		= "";
	String end_date 		= "";
	
	Boolean bool_po_zero = false;
	
	DatabaseHandler_Dashboard DB_SES = new DatabaseHandler_Dashboard(this);
	 @Override
	    public void onCreate(Bundle savedInstanceState) {
	        super.onCreate(savedInstanceState);
	        //setContentView(R.layout.device_int);

		 setContentView(R.layout.device_int);

	        btn_back = (Button)findViewById(R.id.btn_dev_menu_back);
	        btn_sync_po = (Button)findViewById(R.id.btn_dev_menu_Sync_PO);
	        btn_sync_poITMLVL = (Button)findViewById(R.id.btn_dev_menu_Sync_POITMLVL);
	        	        
	        set_lan();

		 	Global g = Global.getInstance();
		 	Log.e("DeviceMenu IMEI",""+g.getIMEI());

	        	        
	        btn_sync_po.setOnClickListener(new OnClickListener() 
	        {
				
				@Override
				public void onClick(View v) {
					// TODO Auto-generated method stub
					
					Check_Data();					
			        //sync_po();
				}
			});
  
	        

	        btn_sync_poITMLVL.setOnClickListener(new OnClickListener() 
	        {				
				@Override
				public void onClick(View v) 
				{				
					//Check_PO_BY_DATE();
					Loading_Das_Data();
				}
			});
  
  
	        
	        btn_back.setOnClickListener(new OnClickListener() {
				
				@Override
				public void onClick(View v) {
					// TODO Auto-generated method stub
					finish();
					DB_SES.close();
					
					Intent i1 = new Intent(getApplicationContext(),
							Menu.class);
					startActivity(i1);
			            
				}
			});
	        
}
	 
	 public void sync_po()
	 {
		 	
	  		progDailog = ProgressDialog.show(Devicemenu.this, "Wait", "Downloading Details");
			 
			 
			new Thread() {
			public void run() {
			try{
			
				
		  				    
			sleep(0);
			} catch (Exception e) 
			{ 
				alert_error("Sync Unsuccessfull");
			}
			handler.sendEmptyMessage(0);
			progDailog.dismiss(); }
			}.start();
	  		
	  		
	  		
	  		
	  		
	 }
	 
	 
	 private Handler handler = new Handler() {
			@Override
			public void handleMessage(Message msg) { 
				
				alert_error("Sync Completed");
				
				
				
				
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
				 
			        	AlertDialog alertbox = new AlertDialog.Builder(Devicemenu.this).create();
			    		alertbox.setTitle("Alert");
			    		alertbox.setMessage(err_str);
			            alertbox.setIcon(R.drawable.alert3);
			            
			        alertbox.setButton("Ok", new DialogInterface.OnClickListener() {
			            public void onClick(DialogInterface arg0, int arg1) 
			            {
			            	finish();
							DB_SES.close();
							
							Intent i1 = new Intent(getApplicationContext(),
									Menu.class);
							startActivity(i1);
			            }
			        });
			        alertbox.show();
					
				}
			 
			 
			 public void  Check_Data()
				{


								progDailog = ProgressDialog.show(Devicemenu.this, "Please Wait", "Sync Data");
								
								progDailog.getWindow().setLayout(500, 400);
								
								new Thread() {
								public void run() {
								try
								{
												
								sleep(1000);
								} catch (Exception e) 
								{ 
									alert_error("Sync  Unsuccessfull");
								}
								handler22.sendEmptyMessage(0);
								progDailog.dismiss(); }
								}.start();
								

				}
				
				 private Handler handler22 = new Handler() 
				 {
						@Override
						public void handleMessage(Message msg) 
						{

						
							
							if (isNetworkConnected()) 
							{
								//alert_error("Sync  Successfull");
								Boolean cond_1,cond_2,cond_3,cond_4,cond_5,cond_6;
								
								cond_1 = false;
								cond_2 = false;
								cond_3 = false;
								cond_4 = false;
								cond_5 = false;
								cond_6 = false;
								
									Log.e("Check_Device","Check_Device");
									cond_1 = Check_Device();
									
									Log.e("Check_Project_data","Check_Project_data");
									cond_2 = Check_Project_data();
									
									Log.e("Check_Last_Numbers","Check_Last_Numbers");
									cond_3 = Check_Last_Numbers();
									
									Log.e("Check_PO","Check_PO");
									cond_4 = Check_PO();
									
									Log.e("Check_Others_Inward","Check_Others_Inward");
									cond_5 = Check_Others_Inward();
									
									Log.e("Sync_PO_Items","Sync_PO_Items");
									cond_6 = Sync_PO_Items();
									
									Log.e("Check_Validate_data","Check_Validate_data");

								Log.e("cond_1",cond_1.toString());
								Log.e("cond_2",cond_2.toString());
								Log.e("cond_3",cond_3.toString());
								Log.e("cond_4",cond_4.toString());
								Log.e("cond_5",cond_5.toString());
								Log.e("cond_6",cond_6.toString());

									Check_Validate_data(cond_1, cond_2, cond_3,cond_4,cond_5);									
					
							}
							else
							{
								alert_error_internet("No Internet Connection Found");
							}
									    		 
						    		
								
						}
				 };
				 
				 
				 public Boolean Check_Device() 
				 {

					 Log.e("in Check_Device","in Check_Device");

					 	Boolean bool_chk = true;
						//String serviceName = Context.TELEPHONY_SERVICE;
			            //TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
			            
			            //String IMEI = m_telephonyManager.getDeviceId();
			            Global g = Global.getInstance();
			            //g.setIMEI(IMEI);
					 	String IMEI = g.getIMEI();
					 	Log.e("IMEI A1",IMEI);

						int int_dev_avail = 1;//DB_SES.count_dev();
						if (int_dev_avail == 0)
						{
							
							DB_SES.del_all_dev();
							DB_SES.Add_Device(new Contact_Device("1",IMEI, "U", "0"));
							
							if (isNetworkConnected()) 
							{
								WS_Call ws_save = new WS_Call();
					    		String res_save_ws = ws_save.Insert_Device_Details(IMEI, "U");
					    		if (res_save_ws.toString().equals("ERR"))
					    		{
					    			alert_error_internet("Registration Failed");
					    			bool_chk = false;
					    			
					    		}
					    		else
					    		{
					    			alert_error_internet("Device is registered. Please contact Project Coordinator for approval");
					    		}
					    		bool_chk = false;
							}
							else
							{
								alert_error_internet("No Internet Connection Found to Fetch Device Data");
								bool_chk = false;
							}
						}
						else
						{
							Log.e("in Check_Device else","in Check_Device else");

							List<Contact_Device> contacts = DB_SES.Get_All_device();

							 String[] arr_dev_imei =  new String[contacts.size()];
							 String[] arr_dev_stat =  new String[contacts.size()];


				    		int i = 0;
				    		 for (Contact_Device cn : contacts)
				    		 {


				    			 arr_dev_imei[i] = cn.get_dev_imei();
				    			 arr_dev_stat[i] = cn.get_dev_stat();

				    	        i++;
				    	        }

							Log.e("in arr_dev_stat",""+arr_dev_stat[0]);

				    			if (arr_dev_stat[0].equals("U")) 
				    			{
									Log.e("IMEI A1 U",IMEI);
				    				bool_chk = false;
				    				if (isNetworkConnected()) 
				    				{
				    					WS_Call ws_save = new WS_Call();
							    		String res_save_ws = ws_save.Insert_Device_Details(IMEI, "U");
							    		
							    		
							    		
							    		res_save_ws = res_save_ws.trim();

										Log.e("IMEI A1 res_save_ws",res_save_ws.toString());

							    		if (res_save_ws.equals("U"))
							    		{
							    			alert_error_internet("Please contact Project Coordinator for approval");
							    			bool_chk = false;
										}
							    		else
							    		{
							    			//update_device_stat
							    			int row_count = DB_SES.update_device_stat("A",IMEI);
							    			bool_chk = true;
											Log.e("IMEI A1 bool_chk = true",res_save_ws.toString());
							    		}
									}
				    				else
				    				{
				    					alert_error_internet("No Internet Connection Found to Check Device Data");
				    				}
								}
				    			else
				    			{
									Log.e("IMEI A1 bool_chk else","");
				    				bool_chk = true;
				    				if (isNetworkConnected()) 
				    				{
				    					WS_Call ws_save = new WS_Call();
							    		String res_save_ws = ws_save.Insert_Device_Details(IMEI, "U");



							    		res_save_ws = res_save_ws.trim();

							    		Log.e("IMEI A4 res_save_ws",""+res_save_ws);

							    		if (res_save_ws.equals("U"))
							    		{
							    			alert_error_internet("Please contact Project Coordinator for approval");
							    			bool_chk = false;
										}
							    		else
							    		{
							    			//update_device_stat
							    			int row_count = DB_SES.update_device_stat("A",IMEI);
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

								   Global g = Global.getInstance();
								   //g.setIMEI(IMEI);
								   String IMEI = g.getIMEI();

		    						WS_Call ws_save = new WS_Call();
		    			    		String res_save_ws = ws_save.Fetch_Project_Details(IMEI);

								   Log.e("Fetch_Project_Details"," Device Menu 428");
		    			    		
		    			    		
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
		    			    				//DB_SES.Add_PRJ(new Contact_Prj(ws_save.MDPMPRJID[i], ws_save.MPRJCODE[i],ws_save.MPRJNAME[i],ws_save.MDPMPRJID[i]));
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

								Global g = Global.getInstance();
								//g.setIMEI(IMEI);
								String IMEI = g.getIMEI();

		 						WS_Call ws_save = new WS_Call();
		 			    		String res_save_ws = ws_save.Fetch_Project_Details(IMEI);

								Log.e("Fetch_Project_Details"," Device Menu 465");
		 			    		
		 			    		
		 			    		if (res_save_ws.equals("ERR"))
		 			    		{
		 			    			bool_chk_prj =  false;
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
							DB_SES.Add_LAST_NUMBERS(new Contact_Last_Numbers(
									"0", 
									"0", 
									"0"
									));
							
							
							 WS_Call wsc = new WS_Call();
				 	         String inward_no_server = wsc.Get_Inward_Number();
				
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
					
					return bool_inward;
				 }
				 
				 public void Check_Validate_data(Boolean a1,Boolean a2,Boolean a3,Boolean a4,Boolean a5) 
				 {
					 if (a1 == true & a2 == true & a3 == true & a4 == true & a5 == true) 
						{
						 
						 alert_error("Sync Completed");
						 /*
							DB_SES.close();
							finish();
							Intent i1 = new Intent(getApplicationContext(),
									Menu.class);
							startActivity(i1);
						*/
						}
					 else if (bool_po_zero = true & a4 == false)
					 {
						 alert_error("PO Not Found");
						 bool_po_zero = false;
					 }
					 else
					 {
						 alert_error_internet("Sync Err");
					 }
							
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
				            	Devicemenu.this.finish();
				            	
								
								Intent i = new Intent(getApplicationContext(),
										Home.class);
								startActivity(i);
								moveTaskToBack(true);
				            	 return;
				            }
				        });
				        alertbox.show();
						
					}
				 
				 
				 // Sync PO Itm details
				 public Boolean Sync_PO_Items() 
				 {
					Boolean chk_po = false;
					
					//String serviceName = Context.TELEPHONY_SERVICE;
			  		//TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
			  		//String IMEI = m_telephonyManager.getDeviceId();

					 Global g = Global.getInstance();
					 //g.setIMEI(IMEI);
					 String IMEI = g.getIMEI();
			  		
			  		Log.e("IMEI",""+IMEI);
			  		
			  		WS_Call ws = new WS_Call();			  		
			  		String ress  = ws.Sync_PO_ITEMS_DETAILS(IMEI);
			  		
			  		if (ress.equals("ERR"))
			  		{
			  			return false;
					}
			  		
			  		 String[] Arr_POPRJID  		= ws.arr_POPRJID;
		        	 String[] Arr_POPOID  		= ws.arr_POPOID;
		        	 String[] Arr_POPONUMBER    = ws.arr_POPONUMBER;
		        	 String[] Arr_PODITMID   	= ws.arr_PODITMID;
		        	 String[] Arr_PODITMDESC   	= ws.arr_PODITMDESC;
		        	 String[] Arr_PODEVICEIMEI  = ws.arr_PODEVICEIMEI;
		        	 			  		
			  		DB_SES.del_all_POITM();
			  		
			  		for (int i = 0; i < Arr_POPRJID.length; i++) 
			  		{
			  			
			  			DB_SES.Add_PO_ITM(new Contact_POITM(
					  					Arr_POPRJID[i].toString(), 
					  					Arr_POPOID[i].toString(), 
					  					Arr_POPONUMBER[i].toString(), 
					  					Arr_PODITMID[i].toString(), 
					  					Arr_PODITMDESC[i].toString(), 
					  					Arr_PODEVICEIMEI[i].toString()));							 
					}
			  		
			  		chk_po = true;
					return chk_po;
				}
				 
				 
				 public Boolean Check_PO() 
				 {
					Boolean chk_po = false;
					
					//String serviceName = Context.TELEPHONY_SERVICE;
			  		//TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
			  		//String IMEI = m_telephonyManager.getDeviceId();

					 Global g = Global.getInstance();
					 //g.setIMEI(IMEI);
					 String IMEI = g.getIMEI();
			  		
			  		WS_Call ws = new WS_Call();
			  		String ress  = ws.Get_PO_DETAILS(IMEI);
			  		
			  		if (ress.equals("ERR"))
			  		{
			  			bool_po_zero = true;
			  			//alert_error("Sync Err");
			  			return false;
					}
			  		int arr_len = ws.arr_XPOPOID.length;
			  		
			  		String[] arr_XPOPRJID 	 	= ws.arr_XPOPRJID;
			  		String[] arr_XPOJCODE		= ws.arr_XPOJCODE;
			  		String[] arr_XPOPOID		= ws.arr_XPOPOID;
			  		String[] arr_XOPOPNUMBER	= ws.arr_XOPOPNUMBER;
			  		String[] arr_XPODATE		= ws.arr_XPODATE;
			  		String[] arr_XPOSUPPNAME	= ws.arr_XPOSUPPNAME;
			  		String[] arr_XPOMATDESC		= ws.arr_XPOMATDESC;
			  		String[] arr_XPOSTATUS		= ws.arr_XPOSTATUS;
			  		String[] arr_XPODOCTYPE		= ws.arr_XPODOCTYPE;
			  		String[] arr_XPODOCNO		= ws.arr_XPODOCNO;
			  		
			  		DB_SES.del_all_PO();
			  		
			  		for (int i = 0; i < arr_XPOPRJID.length; i++) 
						{
							DB_SES.Add_PO(new Contact_PO(
															arr_XPOPRJID[i].toString(), 
															arr_XPOJCODE[i].toString(), 
															arr_XPOPOID[i].toString(), 
															arr_XOPOPNUMBER[i].toString(), 
															arr_XPODATE[i].toString(), 
															arr_XPOSUPPNAME[i].toString(), 
															arr_XPOMATDESC[i].toString(), 
															arr_XPOSTATUS[i].toString(),
															arr_XPODOCTYPE[i].toString(),
															arr_XPODOCNO[i].toString()
															));
							 
						}
			  		
			  		chk_po = true;
					return chk_po;
				}
				 
				 public Boolean Check_PO_BY_DATE()//(String fromdate,String todate) 
				 {
					Boolean chk_po = false;
					
					//String serviceName = Context.TELEPHONY_SERVICE;
			  		//TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
			  		//String IMEI = m_telephonyManager.getDeviceId();
					 Global g = Global.getInstance();
					 //g.setIMEI(IMEI);
					 String IMEI = g.getIMEI();
			  		
			  		WS_Call ws = new WS_Call();
			  		String ress  = ws.Get_PO_DETAILS_BY_DATE(IMEI,start_date,end_date);
			  		
			  		if (ress.equals("ERR"))
			  		{
			  			bool_po_zero = true;
			  			//alert_error("Sync Err");
			  			alert_error("Number of PO Sync : 0");
			  			return false;
					}
			  		
			  		int arr_len = ws.arr_XPOPOID.length;
			  		
			  		String[] arr_XPOPRJID 	 	= ws.arr_XPOPRJID;
			  		String[] arr_XPOJCODE		= ws.arr_XPOJCODE;
			  		String[] arr_XPOPOID		= ws.arr_XPOPOID;
			  		String[] arr_XOPOPNUMBER	= ws.arr_XOPOPNUMBER;
			  		String[] arr_XPODATE		= ws.arr_XPODATE;
			  		String[] arr_XPOSUPPNAME	= ws.arr_XPOSUPPNAME;
			  		String[] arr_XPOMATDESC		= ws.arr_XPOMATDESC;
			  		String[] arr_XPOSTATUS		= ws.arr_XPOSTATUS;
			  		String[] arr_XPODOCTYPE		= ws.arr_XPODOCTYPE;
			  		String[] arr_XPODOCNO		= ws.arr_XPODOCNO;
			  		
			  		for (int i = 0; i < arr_XPOPRJID.length; i++) 
						{
			  			
			  				DB_SES.DELETE_PO_OLD_DATA(arr_XPOPRJID[i].toString(),arr_XPOPOID[i].toString());
			  			
							DB_SES.Add_PO(new Contact_PO(
															arr_XPOPRJID[i].toString(), 
															arr_XPOJCODE[i].toString(), 
															arr_XPOPOID[i].toString(), 
															arr_XOPOPNUMBER[i].toString(), 
															arr_XPODATE[i].toString(), 
															arr_XPOSUPPNAME[i].toString(), 
															arr_XPOMATDESC[i].toString(), 
															arr_XPOSTATUS[i].toString(),
															arr_XPODOCTYPE[i].toString(),
															arr_XPODOCNO[i].toString()
															));
							 
						}
			  		
			  		
			  		Boolean blnpoitm = false;
			  		blnpoitm = Sync_PO_Items();
			  		
			  		if(blnpoitm)
			  		{
			  			alert_error("Number of PO Sync : "+String.valueOf(arr_len));
			  		}
			  		else
			  		{
			  			alert_error("Number of PO Sync : "+String.valueOf(arr_len));
			  		}
			  		
			  		 g = Global.getInstance();
					g.set_bln_Starting(false);
					
			  		chk_po = true;
					return chk_po;
					
				}
				 
				 public Boolean Check_Others_Inward() 
				 {
					 		// Take Project Name Header
							List<Contact_Prj> contacts = DB_SES.Get_All_prj();
							int i = 0;
							 final String[] prj_name = new String[contacts.size()];
							 final String[] prj_id = new String[contacts.size()];
							 final String[] prj_code = new String[contacts.size()];
							
							 
				   		 	for (Contact_Prj cn : contacts) 
				   		 	{
				   		 		prj_id[i] = cn.get_P_PRJ_ID();
				   		 		prj_code[i] = cn.get_P_PRJ_CODE();
				   		 		prj_name[i] = cn.get_P_PRJ_NAME();
				   		 		i++;
				   	        }
				   		 	
				   		 	int old_inw = DB_SES.count_INWARD();
				   		 	
				   		 	
				   		 	
				   		 List<Contact_Inward> con_inward =DB_SES.Get_All_INWARD();
						 String[] str_I_NO = new String[con_inward.size()];
						 String[] str_IMEI = new String[con_inward.size()];
						 
						 
						 
						 int j_i = 0;
						 for (Contact_Inward cn : con_inward) 
				   		 	{
							 
							 	str_I_NO[j_i] = cn.get_I_NO();
							 	str_IMEI[j_i] = cn.get_I_IMEI();
							 	
							 	j_i++;
				   	        }
				   		 	
				   		 	WS_Call wss = new WS_Call();				   		 
				   		 	for (int j = 0; j < prj_id.length; j++) 
				   		 	{
				   		 		String res  = wss.Fetch_Other_Device_Inward(prj_id[j]);

								Log.e("Fetch_Other_Device_Inward",""+res);

				   		 		if (res.equals("ERR")) 
				   		 		{
				   		 			
				   		 			return true;
								}
				   		 		
				   		 		int len = wss.I_Arr_FROM_IMEI.length;
				   		 		
				   		 		
				   		 	 String[] Arr_Inw_No  		= new String[len]; 
				        	 String[] Arr_FROM_IMEI 	= new String[len];
				        	 String[] Arr_INW_DATE 		= new String[len];
				        	 String[] Arr_Inw_Time 		= new String[len];
				        	 String[] Arr_PO_ID 		= new String[len];
				        	 String[] Arr_PO_Type 		= new String[len];
				        	 String[] Arr_Invoice 		= new String[len];
				        	 String[] Arr_Vehicle 		= new String[len];
				        	 String[] Arr_Driver 		= new String[len];
				        	 String[] Arr_ProjectID 	= new String[len];
				        	 String[] Arr_TRANS_STAT 	= new String[len];
				        	 String[] Arr_STAT 			= new String[len];
				        	 String[] Arr_Supplier 		= new String[len];
				        	 String[] Arr_PONO 			= new String[len];
				        	 String[] Arr_SAPDOCNO 		= new String[len];

							String[] Arr_CONSIGNMENT 			= new String[len];
							String[] Arr_MAT_DESC 		= new String[len];
				        	 
				        	 Arr_Inw_No  		= wss.I_Arr_Inw_No;
				        	 Arr_FROM_IMEI 		= wss.I_Arr_FROM_IMEI;
				        	 Arr_INW_DATE 		= wss.I_Arr_INW_DATE;
				        	 Arr_Inw_Time		= wss.I_Arr_Inw_Time;
				        	 Arr_PO_ID 			= wss.I_Arr_PO_ID;
				        	 Arr_PO_Type 		= wss.I_Arr_PO_Type;
				        	 Arr_Invoice 		= wss.I_Arr_Invoice;
				        	 Arr_Vehicle 		= wss.I_Arr_Vehicle;
				        	 Arr_Driver 		= wss.I_Arr_Driver;
				        	 Arr_ProjectID 		= wss.I_Arr_ProjectID;
				        	 Arr_TRANS_STAT 	= wss.I_Arr_TRANS_STAT;
				        	 Arr_STAT 			= wss.I_Arr_STAT;
				        	 Arr_Supplier 		= wss.I_Arr_Supplier;
				        	 Arr_PONO			= wss.I_Arr_PONO;
				        	 Arr_SAPDOCNO		= wss.I_Arr_SAPDOCNO;

							Arr_CONSIGNMENT			= wss.I_Arr_CONSIGNMENT;
							Arr_MAT_DESC		= wss.I_Arr_MAT_DESC;
				        	
				   		 		
				        	 for (int k = 0; k < Arr_Inw_No.length; k++) 
				        	 {
				        		
				        		 if (old_inw ==0) 
					        	 {
				        			 if (Arr_Driver[k].toString().equals("anyType{}")) 
				        			 {
				        				 Arr_Driver[k] = " ";
				        			 }
				        			 
				        			 if (Arr_Invoice[k].toString().equals("anyType{}")) 
				        			 {
				        				 Arr_Invoice[k] = " ";
				        			 }
				        			 
				        			 if (Arr_Supplier[k].toString().equals("anyType{}")) 
				        			 {
				        				 Arr_Supplier[k] = " ";
				        			 }
				        			  
				        			 
				        			 String[] inw_date = Arr_INW_DATE[k].split("T");
				        			 
				        			 DB_SES.Add_INWARD(new Contact_Inward(
					   		 					Arr_Inw_No[k].toString(),
					   		 					Arr_FROM_IMEI[k].toString(), 	            											 
					   		 					inw_date[0].toString(),
					   		 					Arr_Inw_Time[k].toString(),
					   		 					Arr_PO_ID[k].toString(),
					   		 					Arr_PO_Type[k].toString(),
					   		 					Arr_Invoice[k].toString(),
					   		 					Arr_Vehicle[k].toString(),
					   		 					Arr_Driver[k].toString(),
					   		 					"Null", 
					   		 					"Null",
					   		 					"Null",
					   		 					Arr_ProjectID[k].toString(),
					   		 					"T",
					   		 					"I",
					   		 					Arr_Supplier[k].toString(),
					   		 					"",
					   		 					Arr_PONO[k].toString(),
					   		 					Arr_SAPDOCNO[k].toString(),

											 Arr_CONSIGNMENT[k].toString(),
											 Arr_MAT_DESC[k].toString()
				        					 )); 
								}
					        	 else
					        	 {
					        		 
					        		 Boolean chk_exist = false;
					        		 
					        		 for (int j2 = 0; j2 < str_IMEI.length; j2++) 
						   		 		{
					        			 	if (str_I_NO[j2].equals(Arr_Inw_No[k].toString()) & str_IMEI[j2].equals(Arr_FROM_IMEI[k].toString())) 
						   		 			{
						   		 				chk_exist = true;
											}
						   		 			
										}
					        		 
					        		 if (!chk_exist) 
					   		 			{
					   		 				String[] inw_date = Arr_INW_DATE[k].split("T");
				   		 				
					   		 			DB_SES.Add_INWARD(new Contact_Inward(
					   		 					Arr_Inw_No[k].toString(),
					   		 					Arr_FROM_IMEI[k].toString(), 	            											 
					   		 					inw_date[0].toString(),
					   		 					Arr_Inw_Time[k].toString(),
					   		 					Arr_PO_ID[k].toString(),
					   		 					Arr_PO_Type[k].toString(),
					   		 					Arr_Invoice[k].toString(),
					   		 					Arr_Vehicle[k].toString(),
					   		 					Arr_Driver[k].toString(),
					   		 					"Null", 
					   		 					"Null",
					   		 					"Null",
					   		 					Arr_ProjectID[k].toString(),
					   		 					"T",
					   		 					"I",
					   		 					Arr_Supplier[k].toString(),
					   		 					"",
					   		 					Arr_PONO[k].toString(),
					   		 				   Arr_SAPDOCNO[k].toString(),
												Arr_CONSIGNMENT[k].toString(),
												Arr_MAT_DESC[k].toString()
					   		 					)); 
										}
					        		 
					        		 
					        		 
					        	 }
				        			
					   		 	
				        	 }
				   		 		
				   		 		 
							}
				   		 	
							return true;
				   		 	
					
				}
				 
				 
				 
				 
				 public void set_lan() 
					{
					 
					 	Global G_Lang = Global.getInstance();
					 	
						 String str_selected_lan = G_Lang.get_App_Language();
						 Typeface tf;
						 if (str_selected_lan.equals("Hindi")) 
						 {
							 // Setting Hindi Font
							tf = Typeface.createFromAsset(getAssets(), "font/MANGAL.TTF");
						    
							
							 btn_sync_po.setTypeface(tf);
							 btn_sync_po.setText("खरीद डेटा प�?राप�?त करना");
							 
						 }
						 else
						 {
							 tf = Typeface.MONOSPACE;
						 }
					}
				 
				 
				 public void  Sync_PO_Itm_lvl_Data()
					{

									progDailog = ProgressDialog.show(Devicemenu.this, "Wait", "Sync PO Data");
									
									new Thread() {
									public void run() {
									try
									{
													
									sleep(1000);
									} catch (Exception e) 
									{ 
										alert_error("Sync  Unsuccessfull");
									}
									handler_sync.sendEmptyMessage(0);
									progDailog.dismiss(); }
									}.start();
									

					}
				    
					 private Handler handler_sync = new Handler() 
					 {
							
							public void handleMessage(Message msg) 
							{
								Check_PO_BY_DATE();
							}
					};
					
				 
				 public void  Loading_Das_Data()
					{

									progDailog = ProgressDialog.show(Devicemenu.this, "Wait", "Opening Dialog");
									
									new Thread() {
									public void run() {
									try
									{
													
									sleep(1000);
									} catch (Exception e) 
									{ 
										alert_error("Sync  Unsuccessfull");
									}
									handler_das.sendEmptyMessage(0);
									progDailog.dismiss(); }
									}.start();
									

					}
				    
					 private Handler handler_das = new Handler() 
					 {
							
							public void handleMessage(Message msg) 
							{
								Load_Sync_PO_Dialog();
							}
					};

				 
					 public String Load_Sync_PO_Dialog() 
						{							   		
									final Dialog viewDialog = //new Dialog(this,android.R.style.Theme_Black_NoTitleBar_Fullscreen); 
											new Dialog(this);
									
									/*viewDialog.getWindow().setFlags(
									WindowManager.LayoutParams.FLAG_FULLSCREEN,
									WindowManager.LayoutParams.FLAG_FULLSCREEN);*/
									
									//viewDialog.setTitle("Dashboard Details");
									viewDialog.requestWindowFeature(Window.FEATURE_NO_TITLE); 

									LayoutInflater li = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
									View dialogView = li.inflate(R.layout.syncpoitmdate, null);
									
									viewDialog.setContentView(dialogView);
									viewDialog.show();								
									
									final Button Btn_Close 	= (Button) dialogView. findViewById(R.id.btn_sync_poitm_close);
									final Button Btn_Clear 	= (Button) dialogView. findViewById(R.id.btn_sync_poitm_clear);
									final Button Btn_Sync 	= (Button) dialogView. findViewById(R.id.btn_sync_poitm_Sync);
									final Button Btn_Date1 	= (Button) dialogView. findViewById(R.id.btn_sync_poitm_date_1);
									final Button Btn_Date2 	= (Button) dialogView. findViewById(R.id.btn_sync_poitm_date_2);
									
									//Btn_Date1.setId(55);
									//Btn_Date2.setId(66);
							  	  	
									Btn_Close.setOnClickListener(new OnClickListener() 
									{										
										@Override
										public void onClick(View v) 
										{											
											viewDialog.cancel();
										}
									});
									
									Btn_Clear.setOnClickListener(new OnClickListener() 
									{										
										@Override
										public void onClick(View v) 
										{											
											Btn_Date1.setText("Date 1");
											Btn_Date2.setText("Date 2");
										}
									});
									
									Btn_Sync.setOnClickListener(new OnClickListener() 
									{										
										@Override
										public void onClick(View v) 
										{											
											if (!Btn_Date1.getText().equals("Date 1") & !Btn_Date2.getText().equals("Date 2")) 
											{
												// Coding for get data
												java.util.Calendar cal1 = java.util.Calendar.getInstance();
												java.util.Calendar cal2 = java.util.Calendar.getInstance();
												
												cal1.set(Integer.parseInt(year1),Integer.parseInt(month1),Integer.parseInt(day1));
												cal2.set(Integer.parseInt(year2),Integer.parseInt(month2),Integer.parseInt(day2));
																								String date1 = ""+year1+"-"+month1+"-"+day1;
												String date2 = ""+year2+"-"+month2+"-"+day2;
												
												if (cal2.before(cal1))
												{
													Toast.makeText(getApplicationContext(), "To Date is Less then From Date",Toast.LENGTH_LONG).show();
												        //alert_error("To Date is Less then From Date");					        
												        return;
												}
												
												start_date = date1;
												end_date = date2;
												
												Sync_PO_Itm_lvl_Data();
											}
											else
											{
												Toast.makeText(getApplicationContext(), "Please Select Both Dates",Toast.LENGTH_LONG).show();
										        //alert_error("Please Select Both Dates");					        
										        return;
											}
										}
									});
									
									Btn_Date1.setOnClickListener(new OnClickListener() 
									{										
										@Override
										public void onClick(View v) 
										{											
											Select_Date(Btn_Date1);
										}
									});
									
									Btn_Date2.setOnClickListener(new OnClickListener() 
									{										
										@Override
										public void onClick(View v) 
										{											
											Select_Date(Btn_Date2);
										}
									});
									
									return "";
						}
				 
					   public void Select_Date(final Button btn_date)
						{
							
							final Dialog viewDialog = new Dialog(this);
							viewDialog.getWindow().setFlags(
							WindowManager.LayoutParams.FLAG_BLUR_BEHIND,
							WindowManager.LayoutParams.FLAG_BLUR_BEHIND);
							viewDialog.setTitle("Select Date");

							LayoutInflater li = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
							View dialogView = li.inflate(R.layout.select_date, null);
							
							viewDialog.setContentView(dialogView);
							viewDialog.show();
						
							Button Btn_select					= (Button) dialogView. findViewById(R.id.btn_select_date);
							final DatePicker	date_pik		= (DatePicker)dialogView.findViewById(R.id.DP_date);
							
							
							
							Btn_select.setOnClickListener(new OnClickListener() 
							{
								
								@Override
								public void onClick(View v) {
									// TODO Auto-generated method stub			
									
									
									str_selected_date = "" + 
														date_pik.getYear() 			+ "-" +
														(date_pik.getMonth() +1 ) 	+ "-" +
														date_pik.getDayOfMonth(); 
														
									
									
									 /*
									 if (btn_date.getId() == 55) 
									 {
										 year1 		= "" + date_pik.getYear();
										 month1 	= "" + (date_pik.getMonth() + 1);
										 day1 		= "" + date_pik.getDayOfMonth();
										 
										 if (month1.length() == 1) 
											{
											 month1 = "0" + month1;
											}
											
											if (day1.length() == 1) 
											{
												day1 = "0" + day1;
											}
										 
									 }
									 else
									 {
										 year2 		= "" + date_pik.getYear();
										 month2 	= "" + (date_pik.getMonth() + 1);
										 day2 		= "" + date_pik.getDayOfMonth();
										 
										 
										 if (month2.length() == 1) 
											{
											 month2 = "0" + month2;
											}
											
											if (day2.length() == 1) 
											{
												day2 = "0" + day2;
											}
										 
									 }*/
									 
									btn_date.setText(str_selected_date);
									
									viewDialog.dismiss();
								}
							});
							
							

						}
				 
}

