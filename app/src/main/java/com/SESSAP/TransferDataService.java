package com.SESSAPNEW;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Random;
import com.SESSAPNEW.R;
import com.db.Contact_General_Outward;
import com.db.Contact_Inward;
import com.db.Contact_Outward;
import com.db.DatabaseHandler_Dashboard;
import com.global.Global;
import com.webservice.WS_Call;
import android.content.Context;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.app.Service;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import android.widget.Toast;

public class TransferDataService extends Service 
{

	private Thread thread;
	//private Handler handler = new Handler();
	
	 NotificationManager myNotificationManager;
	 private static final int NOTIFICATION_ID = 1;
	 
	 
	 
	Global G_Lang;
	String my_imei = "";
	String[] Arr_Sended_Inward_No;
	String[] Arr_Sended_Inward_IMEI;
	String[] Arr_Sended_Inward_images;
	String[] Arr_Sended_Outward_No;
	String[] Arr_Sended_Outward_images;
	String[] Arr_Sended_General_Outward_No;

	StringArraySerializer arr_inw 				= new StringArraySerializer();
	StringArraySerializer stringArray_buk 		= new StringArraySerializer();
	StringArraySerializer arr_OUTW 				= new StringArraySerializer();
	StringArraySerializer arr_INW_IMG 			= new StringArraySerializer();
	StringArraySerializer arr_GEN_OUTW	 		= new StringArraySerializer();
	
	ProgressDialog progDailog,progDailog_outward;
	Context context;
	
	
	String res_frm_server 			= "";
	String res_frm_server_out 		= "";
	String res_frm_server_out_GEN 	= "";
	String res_frm_server_INW_IMG 	= "";
	String res_frm_server_OUT_IMG 	= "";
	
	String bck_path = "";
	
	
	String 						str_rnd_no;
	String[] 					str_Arr_Inward_no;
	StringArraySerializer 		str_Arr_Inward_Data;
	
	
	
	String 						str_OUT_rnd_no;
	String[] 					str_Arr_Outward_no;
	StringArraySerializer 		str_Arr_Outward_Data;
	
	
	
	String 						str_GEN_OUT_rnd_no;
	String[] 					str_Arr_GEN_Outward_no;
	StringArraySerializer 		str_Arr_GEN_Outward_Data;
	
	
	Boolean No_inw_rec_found;
	Boolean No_inw_rec_img_found;
	Boolean No_out_rec_found;
	Boolean No_out_rec_IMG_found;
	Boolean No_Gen_out_rec_IMG_found;
	Boolean No_Gen_out_rec_found;
	Boolean No_oth_outward;
	
	
	DatabaseHandler_Dashboard DB_SES = new DatabaseHandler_Dashboard(this);


	@Override
	public IBinder onBind(Intent arg0) 
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void onCreate() 
	{
		super.onCreate();
		
		Toast.makeText(this,"Service created ...", Toast.LENGTH_SHORT).show();
		
		///////////////////////////////////
		context = getApplicationContext();
		  	 No_inw_rec_found 		= false;
	    	 No_out_rec_found 		= false;
	    	 No_Gen_out_rec_found	= false;
	    	 No_oth_outward 		= false;
	        
	        Global g 	= Global.getInstance();
	        G_Lang 		= Global.getInstance();
	        my_imei 	= g.getIMEI();
		
		Global G_chk = Global.getInstance();
		Boolean chk_Notification = G_chk.get_Chk_Transfer_Notification();
		
		Generat_Notification();
			
		
	}
	
	@Override
	public void onDestroy() {
		super.onDestroy();
		Toast.makeText(this, "Service destroyed ...", Toast.LENGTH_SHORT).show();
	}
	
	
	public void Transfer_Data_For_Notification() 
	{
		
		Boolean cond_1,cond_2,cond_3,cond_4,cond_5,cond_6,cond_7;
		
		cond_1 = false;
		cond_2 = false;
		cond_3 = false;
		cond_4 = false;
		cond_5 = false;
		cond_6 = false;
		cond_7 = false;
	
		
			cond_1 = Send_Inward_Data();
			
			cond_2 = Send_Outward_Data();
			
			cond_3 = Send_General_Outward_Data();
			
			cond_4 = Send_Inward_Images();
			
			cond_5 = Send_Outward_Images();
			
			cond_6 = Send_General_Outward_Images();
			
		//	cond_7 = Send_Other_Device_Outward_Data();
			
			cond_7 = true;
			
			
			
			
			check_transfer_status_notification(cond_1, cond_2,cond_3,cond_4,cond_5,cond_6,cond_7);
			
	}
	
	
	public void check_transfer_status_notification(Boolean chk1,Boolean chk2,Boolean chk3,Boolean chk4,Boolean chk5,Boolean chk6,Boolean chk7) 
	{
		
		
		
		No_oth_outward = true;
		
		if (No_inw_rec_found == true & No_out_rec_found == true & No_Gen_out_rec_found == true & No_inw_rec_img_found == true & No_out_rec_IMG_found == true & No_Gen_out_rec_IMG_found == true & No_oth_outward == true) 
		{
			
			
			
				//alert_error("No Pending Records Found");
				
				No_inw_rec_found 			= false;
				No_out_rec_found 			= false;
				No_Gen_out_rec_found 		= false;
				No_inw_rec_img_found 		= false;
				No_out_rec_IMG_found  		= false;
				No_Gen_out_rec_IMG_found 	= false;
				
				// cancel Notfication
				
				Toast.makeText(this, "Service destroyed ...", Toast.LENGTH_SHORT).show();
				
				 NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
				    nm.cancel(NOTIFICATION_ID);
				    Global G_chk = Global.getInstance();
				    G_chk.set_Chk_Transfer_Notification(false);
				    
				
				    DB_SES.close();
				//-----------
				    this.stopSelf();
				    super.onDestroy();
				    
				    
				return;
		}
		
		if (chk1 == true & chk2 == true & chk3 == true & chk4 == true & chk5 == true & chk6 == true) 
		{
				//alert_error("Transfer Complete");
		}
		else if(!chk1)
		{
			//	alert_error("Inward Transfer Failed");
		}
		else if(!chk2)
		{
			//	alert_error("Outward Transfer Failed");
		}
		else if(!chk3)
		{
			//	alert_error("General Outward Transfer Failed");
		}
		else if(!chk4)
		{
				//alert_error("Inward Images Transfer Failed");
		}
		else if(!chk5)
		{
				//alert_error("Outward Images Transfer Failed");
		}
		else if(!chk6)
		{
				//alert_error("General Outward Images Transfer Failed");
		}
		
		
		Toast.makeText(this, "Service destroyed ...", Toast.LENGTH_SHORT).show();
		
		
		  NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
		    nm.cancel(NOTIFICATION_ID);
		    Global G_chk = Global.getInstance();
		    G_chk.set_Chk_Transfer_Notification(false);
		    
		
		    this.stopSelf();
		    super.onDestroy();
		    
		    
		    DB_SES.close();
		    

	}
	
	
	
		public Boolean Send_Inward_Data()
		{
			Boolean inw = false;
			
			try 
			{
				Calendar c1 = Calendar.getInstance();
		        SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
		        String CUR_DATE = df1.format(c1.getTime());
		        
		        //dd-MMM-yyyy
		        //"yyyy-MM-dd
		        
				String dt = CUR_DATE;  // Start date
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				Calendar c = Calendar.getInstance();
				c.setTime(sdf.parse(dt));
				c.add(Calendar.DATE, -2);  // number of days to add
				dt = sdf.format(c.getTime());  // dt is now the new date
				
				
				//DELETE  FROM tbl_inward where I_DATE <= Date('2012-11-26') 
				DB_SES.DELETE_INWARD_OLD_DATA(dt);
				
			} catch (Exception e) 
			{
				// TODO: handle exception
			}
			  	
				
				
				
			Boolean bool_Grt_50 = false;
			
			List<Contact_Inward> contacts = DB_SES.Get_Pending_INWARD();     
		      int lst_size = contacts.size();
		      
		    
		      
		      Arr_Sended_Inward_No 		= new String[lst_size];
		      Arr_Sended_Inward_IMEI 	= new String[lst_size];
		      
		    	if (lst_size == 0)
		    	{
		    		//alert_error("No Pending Records Found");
		    		No_inw_rec_found = true;
		    		return true;
		    	}			
		    	else
		    	{	
		    		int tot_field = 21 * lst_size;
		    		
		    		final String rnd_no = Get_Random_Number();
		    		String[] Arr_Inward_Bck = new String[tot_field];
		    		int i = 0;
		    		int j = 0;
		    		 for (Contact_Inward cn : contacts) 
		    		 {
		    			 
		    	        Arr_Inward_Bck[j]  = rnd_no; // 1
		    	        j++;
		    	        
		    	        
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_IMEI(); // 2
		    	        Arr_Sended_Inward_IMEI[i] = cn.get_I_IMEI();
		    	        j++;
		    	        
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_NO(); // 3
		    	        Arr_Sended_Inward_No[i] = cn.get_I_NO();
		    	        j++;
		    	        
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_DATE(); // 4
		    	        j++;
		    	        
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_TIME(); // 5
		    	        j++;
		    	        
		    	        if (cn.get_I_PO_ID().toString().trim().equals("")) 
		    	        {
		    	        
		    	        	Arr_Inward_Bck[j]  =  "0"; // 6
				    	        j++;
						}
		    	        else
		    	        {
		    	        
		    	        	Arr_Inward_Bck[j]  =  cn.get_I_PO_ID(); // 6
			    	        j++;
		    	        }
		    	        
		    	        
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_DRIVER_NAME(); // 7
		    	        j++;
		    	        
		    	        
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_PO_TYPE(); // 8
		    	        j++;
		    	        
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_INVOICE_NO(); // 9
		    	        j++;
		    	        
		    	        
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_VEHICLE_NO(); // 10
		    	        j++;
		    	        
		    	      
		    	        
		    	        if (cn.get_I_SNAP1().length() > 0)
		    	        {
		    	        	
		    	        	
			    	        Arr_Inward_Bck[j]  = cn.get_I_SNAP1(); // 11
			    	        j++;
						}
		    	        else
		    	        {
		    	        	
		    	        	Arr_Inward_Bck[j]  = "NULL"; // 11
			    	        j++;
		    	        }
		    	        
		    	        
		    	        
		    	        if (cn.get_I_SNAP2().length() > 0)
		    	        {
		    	        	
			    	        Arr_Inward_Bck[j]  = cn.get_I_SNAP2(); // 12
			    	        j++;
						}
		    	        else
		    	        {
		    	        	
		    	        	Arr_Inward_Bck[j]  = "NULL"; // 12
			    	        j++;
		    	        }
		    	        
		    	        if (cn.get_I_SNAP3().length() > 0)
		    	        {
		    	        	
			    	        Arr_Inward_Bck[j]  = cn.get_I_SNAP3(); // 13
			    	        j++;
						}
		    	        else
		    	        {
		    	        	
		    	        	Arr_Inward_Bck[j]  = "NULL"; // 13
			    	        j++;
		    	        }
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_PRJ_ID(); // 14
		    	        j++;
		    	        // Supp Name
		    	        Arr_Inward_Bck[j]  = cn.get_I_SUPP_NAME(); // 15
		    	        j++;
		    	        // Stat Name
		    	        Arr_Inward_Bck[j]  = cn.get_I_STAT(); // 16
		    	        j++;
		    	        
		    	        Arr_Inward_Bck[j]  = Get_Current_Version(); // 17		    	        
		    	        j++;
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_PONO(); // 18
		    	        j++;
		    	        
		    	        Arr_Inward_Bck[j]  = cn.get_I_SAPDOCNO(); // 18
		    	        j++;

						 Arr_Inward_Bck[j] = cn.get_I_CONSIGNMENT(); // 18
						 j++;

						 Arr_Inward_Bck[j] = cn.get_I_MAT_DESC(); // 18
						 j++;

		    	        i++;		    	       
		    	      }
		    		 
		    		 
		    		 arr_inw.clear();
		    		 
		    		 arr_inw = get_serilize_array(Arr_Inward_Bck);
		    		 
		    		
							str_rnd_no 				= rnd_no;
							str_Arr_Inward_no 		= Arr_Sended_Inward_No;
							str_Arr_Inward_Data 	= arr_inw;
							
							 WS_Call ws = new WS_Call();
				    		 String res = ws.Send_Inward_Bck(str_Arr_Inward_Data);
				    		 
				    		 
				    		 res_frm_server = res;

				    		 if (res.equals("OK")) 
				    		 {
				    			 
				    			 	ws.Send_save_conformation(str_rnd_no);
					    			DB_SES.Update_Inward_Stat(Arr_Sended_Inward_No,Arr_Sended_Inward_IMEI);	
					    			
					    			//alert_error("Data Transfered Successfully");
					    			return true;
				    		 }
				    		 else
				    		 {				    			
				    			 //alert_error("Data Transfered Failed");
				    			 return false;				    							    			
				    		 }				     		    		
		    	}
		}
		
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
		
		
		public Boolean Send_Outward_Data()
		{
			
			try 
			{
				Calendar c1 = Calendar.getInstance();
		        SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
		        String CUR_DATE = df1.format(c1.getTime());
		        
		        //dd-MMM-yyyy
		        //"yyyy-MM-dd
		        
				String dt = CUR_DATE;  // Start date
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				Calendar c = Calendar.getInstance();
				c.setTime(sdf.parse(dt));
				c.add(Calendar.DATE, -2);  // number of days to add
				dt = sdf.format(c.getTime());  // dt is now the new date
				
				
				//DELETE  FROM tbl_inward where I_DATE <= Date('2012-11-26') 
				DB_SES.DELETE_OUTWARD_OLD_DATA(dt);
				
			} catch (Exception e) 
			{
				// TODO: handle exception
			}
			  	
				
				
				
			
			
			List<Contact_Outward> contacts = DB_SES.Get_Pending_Outward();     
		      int lst_size = contacts.size();
		      
		    
		      
		      Arr_Sended_Outward_No 		= new String[lst_size];
		      String[] Arr_IMEI				= new String[lst_size];
		      int int_Oth_Dev_Inward_Count	= 0;
		      
		    	if (lst_size == 0)
		    	{
		    	//	alert_error("No Pending Records Found");
		    		No_out_rec_found = true;
		    		return true;
		    	}			
		    	else
		    	{	
		    		int tot_field = 10 * lst_size;
		    				    		
		    		String rnd_no = Get_Random_Number();
		    		String[] Arr_Outward_Bck = new String[tot_field];
		    		int i = 0;
		    		int j = 0;
		    		 for (Contact_Outward cn : contacts) 
		    		 {
		    			 
		    			 if (!cn.get_O_INWARD_NO().toString().equals("0")) 
		    			 {
							if (!cn.get_O_IMEI_OF_INW().toString().equals(cn.get_O_DEVICE_IMEI().toString())) 
							{
								int_Oth_Dev_Inward_Count+=1;
							}
						}
		    			 
		    			 Arr_Outward_Bck[j]  = rnd_no; // 1
		    	        j++;
		    	        
		    	        String cur_IMEI = "";
		    	        
		    	        String O_oth_IMEI 	= cn.get_O_IMEI_OF_INW();
		    	        String O_my_IMEI 	= cn.get_O_DEVICE_IMEI();
		    	        
		    	        
		    	        if (cn.get_O_IMEI_OF_INW().toString().equals("0")) 
		    	        {
		    	        	  Arr_IMEI[i]			=  cn.get_O_DEVICE_IMEI(); // 2
		    	        	  cur_IMEI 				=  cn.get_O_DEVICE_IMEI();
						}
		    	        else
		    	        {
		    	        	  Arr_IMEI[i]			= cn.get_O_IMEI_OF_INW(); // 2
		    	        	  cur_IMEI 				= cn.get_O_IMEI_OF_INW();
		    	        }
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cur_IMEI; // 2
		    	      
		    	        j++;
		    	        
		    	      
		    	        Arr_Outward_Bck[j]  = cn.get_O_NO(); // 3
		    	        Arr_Sended_Outward_No[i] = cn.get_O_NO();
		    	        j++;
		    	        
		    	        
		    	        
		    	      
		    	        Arr_Outward_Bck[j]  = cn.get_O_PRJ_ID(); // 4
		    	        j++;
		    	        
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_O_INWARD_NO(); // 5
		    	        j++;
		    	        
		    	        
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_O_DATE(); // 6
		    	        j++;
		    	      
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_O_TIME(); // 7
		    	        j++;
		    	        
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_O_VEHICLE_NO(); // 8
		    	        j++;
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_O_SNAP1(); // 9
		    	        j++;
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = "0"; // 9
		    	        j++;
		    	
		    	        i++;
		    	        
		    	       
		    	      }
		    		 
		    		
		    		 arr_OUTW.clear();
		    		 
		    		 arr_OUTW = get_serilize_array(Arr_Outward_Bck);
		    		 
		    		
		    		 
		    		 String[] Arr_Other_Dev_Inwards = new String[2*int_Oth_Dev_Inward_Count];
				    	
		    		 
			    		i = 0;
			    		j = 0;
			    		 for (Contact_Outward cn : contacts) 
			    		 {

			    			 if (!cn.get_O_INWARD_NO().toString().equals("0")) 
			    			 {
								if (!cn.get_O_IMEI_OF_INW().toString().equals(cn.get_O_DEVICE_IMEI().toString())) 
								{
									Arr_Other_Dev_Inwards[j] = cn.get_O_IMEI_OF_INW().toString();
									j++;
									
									Arr_Other_Dev_Inwards[j] = cn.get_O_INWARD_NO().toString();
									j++;
								
								}
			    			 }
			    		 }
			    		 
			    		 
			    		 WS_Call ws = new WS_Call();
			    		 for ( j = 0; j < Arr_Other_Dev_Inwards.length; j++) 
			    		 {
			    			 
			    			 ws.Update_Other_Device_Outwards(Arr_Other_Dev_Inwards[j], Arr_Other_Dev_Inwards[j+1]);
			    			 j++;
			    		 }
		    		 
		    		// Transfer_data_OUTWARD(rnd_no, Arr_Sended_Outward_No, arr_OUTW);
		    		 
		    		 
		    			str_OUT_rnd_no 			= rnd_no;
						str_Arr_Outward_no 		= Arr_Sended_Outward_No;
						str_Arr_Outward_Data 	= arr_OUTW;

						 
			    		 String res = ws.Send_Outward_Bck(str_Arr_Outward_Data);
			    		 
			    		 
			    		 res_frm_server_out = res;

			    		 if (res.equals("OK")) 
			    		 {
			    			 	ws.Send_save_conformation_outward(str_OUT_rnd_no);
				    			DB_SES.Update_Outward_Stat(str_Arr_Outward_no,Arr_IMEI);	
				    			return true;
				    		//	alert_error("Data Transfered Successfully");
			    		 }
			    		 else
			    		 {
			    			 return false;
			    			// alert_error("Data Transfered Failed");
			    			
			    		 }
			    	
		    	}
		}
		
		public Boolean Send_General_Outward_Data()
		{
			
			try 
			{
				Calendar c1 = Calendar.getInstance();
		        SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
		        String CUR_DATE = df1.format(c1.getTime());
		        
		        //dd-MMM-yyyy
		        //"yyyy-MM-dd
		        
				String dt = CUR_DATE;  // Start date
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				Calendar c = Calendar.getInstance();
				c.setTime(sdf.parse(dt));
				c.add(Calendar.DATE, -2);  // number of days to add
				dt = sdf.format(c.getTime());  // dt is now the new date
				
				
				//DELETE  FROM tbl_inward where I_DATE <= Date('2012-11-26') 
				DB_SES.DELETE_GENERAL_OUTWARD_OLD_DATA(dt);
				
			} catch (Exception e) 
			{
				// TODO: handle exception
			}
			  	
				
				
				
			
			
			List<Contact_General_Outward> contacts = DB_SES.Get_Pending_General_Outward();   
		      int lst_size = contacts.size();
		      
		    
		      
		      Arr_Sended_General_Outward_No = new String[lst_size];
		    	if (lst_size == 0)
		    	{
		    	//	alert_error("No Pending Records Found");
		    		No_Gen_out_rec_found = true;
		    		return true;
		    	}			
		    	else
		    	{
					int tot_field = 21 * lst_size;
		    		
		    		String rnd_no = Get_Random_Number();
		    		String[] Arr_Outward_Bck = new String[tot_field];
		    		
		    		int i = 0;
		    		int j = 0;
		    		
		    		 for (Contact_General_Outward cn : contacts) 
		    		 {
		    			 
		    			 Arr_Outward_Bck[j]  = rnd_no; // 1
		    	        j++;
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = my_imei; // 2
		    	        j++;
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_NO(); // 3
		    	        Arr_Sended_General_Outward_No[i] = cn.get_G_O_NO();
		    	        j++;
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_PRJ_ID(); // 4
		    	        j++;
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_DATE(); // 5
		    	        j++;
		    	      
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_TIME(); // 6
		    	        j++;
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_VEHICLE_NO(); // 7
		    	        j++;
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_REMARK(); // 8
		    	        j++;
		    	        
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_SNAP1(); // 9
		    	        j++;
		    	
		    	        Arr_Outward_Bck[j]  = Get_Current_Version(); // 10
		    	        j++;
		    	        
		    	        
		    	        Log.e("j",""+j);
		    	        Log.e(" cn.get_G_O_PO_ID()",""+ cn.get_G_O_PO_ID());
		    	        //------------------------------------------------
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_PO_ID(); // 10
		    	        j++;
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_DRIVER_NAME(); // 11
		    	        j++;
		    	        
		    	        Arr_Outward_Bck[j]  = ""; // 12
		    	        j++;
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_SUPP_NAME(); // 13
		    	        j++;
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_SAPDOCNO(); // 14
		    	        j++;
		    	        
		    	        Arr_Outward_Bck[j]  = ""; // 15
		    	        j++;
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_PO_ID(); // 16
		    	        j++;
		    	        
		    	        Arr_Outward_Bck[j]  = cn.get_G_O_PO_NO();// 17
		    	        j++;

						 Arr_Outward_Bck[j] = cn.get_G_O_SNAP2();// 18
						 j++;

						 Arr_Outward_Bck[j] = cn.get_G_O_GATEPASSNO();// 18
						 j++;

						 Arr_Outward_Bck[j] = cn.get_G_O_RECIPIENT();// 18
						 j++;
		    	        
		    	       // Arr_Outward_Bck[j]  = cn.get_G_O_SAPDOCNO();// 18
		    	        //j++;
		    	        
		    	        i++;
		    	        
		    	       
		    	      }
		    		 
		    		
		    		 arr_GEN_OUTW.clear();
		    		 
		    		 arr_GEN_OUTW = get_serilize_array(Arr_Outward_Bck);
		    		 
		    		 
		    		// Transfer_data_OUTWARD(rnd_no, Arr_Sended_Outward_No, arr_OUTW);
		    		 
		    		 
		    		 str_GEN_OUT_rnd_no 			= rnd_no;
		    		 str_Arr_GEN_Outward_no 		= Arr_Sended_General_Outward_No;
		    		 str_Arr_GEN_Outward_Data 		= arr_GEN_OUTW;
						

						 WS_Call ws = new WS_Call();
			    		 String res = ws.Send_General_Outward_Bck(str_Arr_GEN_Outward_Data);
			    		 
			    		 
			    		 res_frm_server_out_GEN = res;

			    		 if (res.equals("OK")) 
			    		 {
			    			 	ws.Send_save_conformation_general_outward(str_GEN_OUT_rnd_no);
				    			DB_SES.Update_General_Outward_Stat(str_Arr_GEN_Outward_no);	
				    			return true;
				    		//	alert_error("Data Transfered Successfully");
			    		 }
			    		 else
			    		 {
			    			 return false;
			    			// alert_error("Data Transfered Failed");
			    			
			    		 }
			    		    			
		    	}
		}
		
		
		public Boolean Send_Inward_Images()
		{
			Boolean inw = false;
				
			List<Contact_Inward> contacts = DB_SES.Get_Pending_INWARD_IMAGES();     
		      int lst_size = contacts.size();
		      
		      			str_Arr_Inward_no = new String[lst_size];
		      String[] 	str_Arr_Inward_IMEI = new String[lst_size];
		      
		    	if (lst_size == 0)
		    	{
		    		//alert_error("No Pending Records Found");
		    		No_inw_rec_img_found = true;
		    		return true;
		    	}			
		    	else
		    	{	
		    		No_inw_rec_img_found = false;
		    		int tot_field = 8 * lst_size;
		    		Arr_Sended_Inward_images = new String[tot_field];
		    		
		    		Log.e("tot_field.len",tot_field+"");
		    		
		    		int i = 0;
		    		int j = 0;
		    		 for (Contact_Inward cn : contacts) 
		    		 {
		    			 
		    			 Arr_Sended_Inward_images[j]  = my_imei; // 1
		    	        j++;
		    	        
		    	        
		    	        Arr_Sended_Inward_images[j]  = cn.get_I_NO(); // 2
		    	        str_Arr_Inward_no[i]		 = cn.get_I_NO(); // 2
		    	        str_Arr_Inward_IMEI[i]		 = cn.get_I_IMEI();
		    	        
		    	        j++;
		    	        
		    	        
		    	        Arr_Sended_Inward_images[j]  = cn.get_I_PRJ_ID(); // 3
		    	        j++;
		    	        
		    	        
		    	        if (cn.get_I_SNAP1().length() > 0)
		    	        {
		    	        	
		    	        	  Arr_Sended_Inward_images[j]  = cn.get_I_SNAP1(); // 4
				    	        j++;
						}
		    	        else
		    	        {
		    	        	  Arr_Sended_Inward_images[j]  = "NULL"; // 4
				    	        j++;		    	        
		    	        }
		    	        
		    	        
		    	        if (cn.get_I_SNAP2().length() > 0)
		    	        {		    	        
		    	        	  Arr_Sended_Inward_images[j]  = cn.get_I_SNAP2(); // 5
				    	        j++;
						}
		    	        else
		    	        {		    	        	
		    	        	  Arr_Sended_Inward_images[j]= "NULL"; // 5
			    	        j++;
		    	        }
		    	        
		    	        
		    	        if (cn.get_I_SNAP3().length() > 0)
		    	        {			    	        
		    	        	  Arr_Sended_Inward_images[j]  = cn.get_I_SNAP3(); // 6
				    	        j++;
						}
		    	        else
		    	        {			    	        
		    	        	  Arr_Sended_Inward_images[j]= "NULL"; // 6
			    	        j++;
		    	        }
		    	        
		    	        Arr_Sended_Inward_images[j]  = cn.get_I_STAT(); // 7
		    	        j++;
		    	        i++;
		    	       
		    	      }
		    		 
		    		 Log.e("Arr_Sended_Inward_images.len",Arr_Sended_Inward_images.length+"");
		    		 
		    		 arr_inw.clear();
		    		 
		    		 arr_inw = get_serilize_array(Arr_Sended_Inward_images);
		    		 
		    		 arr_INW_IMG 	= arr_inw;
					
					 WS_Call ws = new WS_Call();
		    		 String res = ws.Send_Inward_Images(arr_inw);
		    		 
		    		 
		    		 if (!res.equals("ERR")) 
		    		 {
		    			 DB_SES.Update_Inward_Stat(str_Arr_Inward_no,str_Arr_Inward_IMEI);
		    			 return true;
		    		 }
		    		 else
		    		 {
		    			 return false;
		    		 }
		    	 		    			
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
	  
		 
		 
		 public Boolean Send_Outward_Images()
			{
				Boolean inw = false;
					
				List<Contact_Outward> contacts = DB_SES.Get_Pending_Outward_Images();     
			      int lst_size = contacts.size();
			      
			      str_Arr_Outward_no 			= new String[lst_size];
			      String[] Arr_IMEI				= new String[lst_size];
			      String[] Arr_Inward_no		= new String[lst_size];
			      
			    	if (lst_size == 0)
			    	{
			    		//alert_error("No Pending Records Found");
			    		No_out_rec_IMG_found = true;
			    		return true;
			    	}			
			    	else
			    	{	
			    		No_out_rec_IMG_found = false;
			    		int tot_field = 4 * lst_size;   
			    		Arr_Sended_Outward_images = new String[tot_field];
			    		int int_Oth_Dev_Inward_Count=0;
			    		
			    	
			    		int i = 0;
			    		int j = 0;
			    		 for (Contact_Outward cn : contacts) 
			    		 {
			    			 if (!cn.get_O_INWARD_NO().toString().equals("0")) 
			    			 {
								if (!cn.get_O_IMEI_OF_INW().toString().equals(cn.get_O_DEVICE_IMEI().toString())) 
								{
									int_Oth_Dev_Inward_Count+=1;
								}
							}
			    			 
			    			 Arr_Sended_Outward_images[j]  	= cn.get_O_DEVICE_IMEI(); // 1
			    			 j++;
			    	        
			    	        
			    	        Arr_Sended_Outward_images[j]  = cn.get_O_NO(); // 2
			    	        str_Arr_Outward_no[i]		 = cn.get_O_NO(); // 2
			    	        j++;
			    	        
			    	        
			    	        Arr_Sended_Outward_images[j]  = cn.get_O_PRJ_ID(); // 3
			    	        j++;
			    	        
			    	       
		    	        	Arr_Sended_Outward_images[j]  = cn.get_O_SNAP1(); // 5
					    	j++;
							
			    	        i++;
			    	        
			    	       
			    	      }
			    		 
			    		 String[] Arr_Other_Dev_Inwards = new String[2*int_Oth_Dev_Inward_Count];
			    	
			    		 
				    		i = 0;
				    		j = 0;
				    		 for (Contact_Outward cn : contacts) 
				    		 {

				    			 if (!cn.get_O_INWARD_NO().toString().equals("0")) 
				    			 {
									if (!cn.get_O_IMEI_OF_INW().toString().equals(cn.get_O_DEVICE_IMEI().toString())) 
									{
										Arr_Other_Dev_Inwards[j] = cn.get_O_IMEI_OF_INW().toString();
										j++;
										
										Arr_Other_Dev_Inwards[j] = cn.get_O_INWARD_NO().toString();
										j++;
									
									}
				    			 }
				    		 }
				    		 
				    		 
				    		 WS_Call ws = new WS_Call();
				    		 for ( j = 0; j < Arr_Other_Dev_Inwards.length; j++) 
				    		 {
				    			 
				    			 ws.Update_Other_Device_Outwards(Arr_Other_Dev_Inwards[j], Arr_Other_Dev_Inwards[j+1]);
				    			 j++;
				    		 }
				
			    		 
			    		
			    		
					    		 String res = ws.Send_Outward_Images(get_serilize_array(Arr_Sended_Outward_images));
					    		 
					    		 
					    		 if (!res.equals("ERR")) 
					    		 {										    			 
					    			 DB_SES.Update_Outward_Stat(str_Arr_Outward_no,Arr_IMEI);
					    			 return true;
								}
					    		 else
					    		 {
					    			 return false;
					    		 }

					 	
			    		 		    			
			    	}
			}
		 
		 
		 public Boolean Send_General_Outward_Images()
			{
				Boolean inw = false;
				
				List<Contact_General_Outward> contacts = DB_SES.Get_Pending_General_Outward_Images();     
			      int lst_size = contacts.size();
			      
			      str_Arr_GEN_Outward_no = new String[lst_size];
			      
			      
			    	if (lst_size == 0)
			    	{
			    		//alert_error("No Pending Records Found");
			    		No_Gen_out_rec_IMG_found = true;
			    		return true;
			    	}			
			    	else
			    	{	
			    		No_Gen_out_rec_IMG_found = false;
			    		int tot_field = 4 * lst_size;   
			    		Arr_Sended_Outward_images = new String[tot_field];
			    		
			    	
			    		int i = 0;
			    		int j = 0;
			    		 for (Contact_General_Outward cn : contacts) 
			    		 {
			    			 
			    			 Arr_Sended_Outward_images[j]  = my_imei; // 1
			    	        j++;
			    	        
			    	        
			    	        Arr_Sended_Outward_images[j]  = cn.get_G_O_NO(); // 2
			    	        str_Arr_GEN_Outward_no[i]		 = cn.get_G_O_NO(); // 2
			    	        j++;
			    	        
			    	        
			    	        Arr_Sended_Outward_images[j]  = cn.get_G_O_PRJ_ID(); // 3
			    	        j++;
			    	        
			    	       
		    	        	Arr_Sended_Outward_images[j]  = cn.get_G_O_SNAP1(); // 5
					    	j++;
							
			    	        i++;
			    	        
			    	       
			    	      }
			    		 
			    		 
			    				 WS_Call ws = new WS_Call();
					    		 String res = ws.Send_General_Outward_Images(get_serilize_array(Arr_Sended_Outward_images));
					    		 
					    		 
					    		 if (!res.equals("ERR")) 
					    		 {										    			 
					    			 DB_SES.Update_General_Outward_Stat(str_Arr_GEN_Outward_no);
					    			 return true;
								}
					    		 else
					    		 {
					    			 return false;
					    		 }

					    	
						
			    		 		    			
			    	}
			}
		 

		 public String Get_Random_Number()
			{
				String str_rnd,str_date,str_time,str_random_number;
	    		
	    		// Logic for Random Number
	    	  	Random rand = new Random();
	    	  	int num = rand.nextInt(100);
	    	  	str_rnd = String.valueOf(num);

	    	  	
	    	  	// Get Current Date
		        Calendar c = Calendar.getInstance();
		        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
		        String formattedDate = df.format(c.getTime());	        	        
		        str_date = formattedDate;
		       //---------------------------------------------------------
		        	        	        
		        // Get Current Time
		        Calendar c1 = Calendar.getInstance();
		        //SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
		        SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
		        String formattedDate1 = df1.format(c1.getTime());
		        str_time = formattedDate1;
		       //---------------------------------------------------------

		        str_random_number = str_rnd + "/" + str_date + "/" + str_time;
	    	  	
	    	  	
	    	  	return str_random_number;
			}
			

		 public StringArraySerializer get_serilize_array(String[] arr_inward) 
			{
						
				int j = -1;		
				stringArray_buk.clear();		
				for (int i = 0; i < arr_inward.length; i++) {		
					try {
						
						j++;				
						stringArray_buk.add(j, arr_inward[j].toString());
						
					} catch (Exception e) {
						// TODO: handle exception
					}
					
				}
				return stringArray_buk;
			}
		 public void Generat_Notification() 
		 {
			 myNotificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

				//CharSequence NotificationTicket = new Date(System.currentTimeMillis()).toLocaleString();

				CharSequence NotificationTicket 		= "Transfering Data";				
				CharSequence NotificationContent_Title 	= "JMC SES";
				CharSequence NotificationContent_Desc 	= "SES : Transfering Data......";
				
				long when = System.currentTimeMillis();

				/*
				Notification notification = new Notification(
				android.R.drawable.ic_lock_idle_charging, NotificationTicket, when);
				*/
				
				Notification notification = new Notification(
				R.drawable.ico_not_transfer, NotificationTicket, when);

				
				Context context = getApplicationContext();

				Intent notificationIntent = new Intent(this, Menu.class);
				PendingIntent contentIntent = PendingIntent.getActivity(this, 0,
				notificationIntent, 0);

				//notification.setLatestEventInfo(context, NotificationContent_Title,NotificationContent_Desc, contentIntent);

				notification.flags = Notification.FLAG_NO_CLEAR;
				

				myNotificationManager.notify(NOTIFICATION_ID, notification);
				
				Transfer_Data_For_Notification();
		}


		 
}
