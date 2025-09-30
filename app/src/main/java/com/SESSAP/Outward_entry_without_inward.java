package com.SESSAPNEW;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Random;
import com.SESSAPNEW.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.db.Contact_Outward;
import com.db.DatabaseHandler_Dashboard;
import com.global.Global;
import com.webservice.WS_Call;
/*
	Created By : 
	Aakash K Kambad
	SourcePro InfoTech Pvt Ltd 
*/
public class Outward_entry_without_inward extends Activity
{
	
	private static final int CAMERA_REQUEST = 0; 
	
	
	ProgressDialog progDailog;
	Context 	context;
	Bitmap photo;
	Bitmap photo2;
	
	public String img_byt ="";
	public String img_byt2 ="";
	String 			str_IMEI = "";
	
	boolean img1_click;
	boolean img2_click;
		
	ImageView img1;
	//ImageView img2;
	
	Button btn_save;
	Button btn_exit;
	
	String _path;
	String _path2;
	
	EditText edt_outward_no;
	EditText edt_outward_date;
	EditText edt_outward_time;
	EditText edt_outward_vehicle_no;
	
	
	// Sending Outward Varibles
	String[] Arr_Sended_Outward_No;
	String[] Arr_Sended_Outward;
	
	StringArraySerializer arr_inw = new StringArraySerializer();
	StringArraySerializer stringArray_buk = new StringArraySerializer();
	
	TextView 
	txt_inward_no,
	txt_date,
	txt_time,	
	txt_vehicle;
	
	
	
	DatabaseHandler_Dashboard DB_SES = new DatabaseHandler_Dashboard(this);
	 @Override
	    public void onCreate(Bundle savedInstanceState) {
	        super.onCreate(savedInstanceState);
	        setContentView(R.layout.outward_without_inward);
	        
	        img_byt  = "";
	        img_byt2 = "";
	        
	        // Binding Controls
	        img1 					= (ImageView)(findViewById(R.id.img_outward_without_inward_no_truck1));
	  //      img2 					= (ImageView)(findViewById(R.id.img_outward_without_inward_truck2));
	        context = getApplicationContext();
	        
	        edt_outward_no 			= (EditText)findViewById(R.id.edt_outward_without_inward_outward_no);
	        edt_outward_date 		= (EditText)findViewById(R.id.edt_outward_without_inward_o_date);
	        edt_outward_time 		= (EditText)findViewById(R.id.edt_outward_without_inward_o_time);
	        edt_outward_vehicle_no 	= (EditText)findViewById(R.id.edt_outward_without_inward_o_vehicle_no);
	        
		
	        btn_save 				= (Button)findViewById(R.id.btn_ourward_without_inward_no_save);
			btn_exit				= (Button)findViewById(R.id.btn_ourward_without_inward_no_exit);
			
			
			txt_inward_no			= (TextView)findViewById(R.id.txt_ourward_without_inward_no_outward_no);
			txt_date				= (TextView)findViewById(R.id.txt_ourward_without_inward_no_outward_date);
			txt_time				= (TextView)findViewById(R.id.txt_ourward_without_inward_no_outward_time);
			txt_vehicle				= (TextView)findViewById(R.id.txt_ourward_without_inward_no_outward_vehicle);
			
			
	        _path = Environment.getExternalStorageDirectory().getAbsolutePath() + "/truck1.png";
	        _path2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/truck2.png";
			//---------------------------------------------------------
			
	        
	        set_lan();
			
			// Img Click Bool
	        img1_click = false;
	        img2_click = false;
			//---------------------------------------------------------
		
	        
	        edt_outward_no.setFocusable(false);
	        edt_outward_date.setFocusable(false);
	        edt_outward_time.setFocusable(false);
	        edt_outward_vehicle_no.setFocusable(true);
	        edt_outward_vehicle_no.requestFocus();
	        edt_outward_date.setText(get_curr_date());
	        edt_outward_time.setText(get_curr_time());
	        
	        
	        
	        //String serviceName = Context.TELEPHONY_SERVICE;
            //TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
            //str_IMEI = m_telephonyManager.getDeviceId();

		 	Global g = Global.getInstance();
		 	String str_IMEI = g.getIMEI();
            
            
	        
	        // Get Last Outward Number
	    	int tot_inward 		= DB_SES.Max_OUTWARD_Last_Number();
        	int int_inwd_local 	= 0;
 	        
 	        if (tot_inward == 0) 
 	        {
 	        	int_inwd_local = 1;
 	        	
			}
 	        else
 	        {
 	        	
		        int_inwd_local 	= tot_inward + 1;
 	        }
        	 
		        edt_outward_no.setText("" +int_inwd_local);
		    //--------------------------------------
       
        
		    
	        btn_exit.setOnClickListener(new OnClickListener()
		     {
				
				@Override
				public void onClick(View v) {
					// TODO Auto-generated method stub
					
					DB_SES.close();
				
					finish();
					
					
					Intent i = new Intent(getApplicationContext(),
							Outward.class);
					startActivity(i);
					

				}
			});
		     
		    
	        
	        img1.setOnClickListener(new OnClickListener() 
	    	 {
				
				@Override
				public void onClick(View v) 
				{
					// TODO Auto-generated method stub
					try 
					{
						img1_click = true;
						
						
						File file = new File( _path );
				    	Uri outputFileUri = Uri.fromFile( file );
				    	
					     Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
					     cameraIntent.putExtra( MediaStore.EXTRA_OUTPUT, outputFileUri );
				         startActivityForResult(cameraIntent, CAMERA_REQUEST);
					} catch (Exception e) {
						// TODO: handle exception
						Toast.makeText (getApplicationContext(), "Camera Not Available" , Toast.LENGTH_LONG).show ();
					}
				     
				}
			});
	        
	        
	   
	        
	        
	        btn_save.setOnClickListener(new View.OnClickListener() 
	        {

	            @Override
	            public void onClick(View v) 
	            {
	            	
	            	
	            	Outward_Send_Save();
	            		            	
	            
					
	            }
	        });
	     	
	    }

	 
	 protected void onActivityResult(int requestCode, int resultCode, Intent data) {  
	        if (requestCode == CAMERA_REQUEST && resultCode == RESULT_OK) {  
	        	
	         //    photo = (Bitmap) data.getExtras().get("data"); 
	             	           	             
	             if (img1_click) 
	             {
	            	 
	            	 
	            	 BitmapFactory.Options options = new BitmapFactory.Options();
	            	 options.inSampleSize  = 2;
	            	 Bitmap bm = ShrinkBitmap(_path, 200,200);
	            	 Bitmap bitmap = BitmapFactory.decodeFile(_path, options);
	            	 
	            	// photo =  BitmapFactory.decodeFile( _path,options);
	            	photo =   ShrinkBitmap(_path, 400,300);
	            	 img1.setImageBitmap(bm);
	            	 
	            	 
	            	// img1.setImageBitmap(photo);
	             }
	            
	             try {
	            	 this.getContentResolver().delete(data.getData(), null, null);	
				} catch (Exception e) {
					// TODO: handle exception
				}
	            
	            saveAsJpg();
	        }  
	    } 
	 
	 public void saveAsJpg ()
	    {
	        
	
	         if (img1_click)
	         {
	        	
		         
		         Bitmap bm = photo;
	        	
		      	         
		         
		          img1_click = false;
		          ByteArrayOutputStream out = new ByteArrayOutputStream();     
			       
		          	//bm.compress(Bitmap.CompressFormat.PNG, 50, out);
		          	bm.compress(Bitmap.CompressFormat.JPEG,30, out);
			         byte[] imagebyte = out.toByteArray(); 
			         String strBase64 = Base64_ak.encodeBytes(imagebyte);
			         
			         img_byt = strBase64;
			         
			         
			}
	         
	         if (img2_click)
	         {
	        	
		         
		          Bitmap bm = photo2;
	        	
		          img2_click = false;
		          ByteArrayOutputStream out = new ByteArrayOutputStream();     
			      //bm.compress(CompressFormat.JPEG, 50, out);
			      //bm.compress(CompressFormat.PNG, 0, out);
		          
		          bm.compress(Bitmap.CompressFormat.JPEG,30, out);
		          
		          
			      byte[] imagebyte = out.toByteArray(); 
			      String strBase64 = Base64_ak.encodeBytes(imagebyte);
			      img_byt2 = strBase64;
			      
	         }
	          
	         
	      
	    	
	    }
	  
	  
	  
	  
	  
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
	    
	    
	    public void alert_error_Menu(String err_str) 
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
	            	
	            	Global g = Global.getInstance();
					g.setCurr_Prj_ID("");
			        g.setCurr_Prj_Name("");
			        
					finish();
	            	Intent i = new Intent(getApplicationContext(),
							Menu.class);
					startActivity(i);
	            }
	        });
	        alertbox.show();
			
		}
	    

	    

	    public void alert_error_outward(String err_str) 
		{
			
	    	try {
			    Uri notification = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
			    Ringtone r = RingtoneManager.getRingtone(getApplicationContext(), notification);
			    r.play();
			} catch (Exception e) {
			    e.printStackTrace();
			}
	    	
	        	AlertDialog alertbox = new AlertDialog.Builder(this).create();
	    		alertbox.setTitle("Message");
	    		alertbox.setMessage(err_str);
	            alertbox.setIcon(R.drawable.sucess);
	            
	        alertbox.setButton("Ok", new DialogInterface.OnClickListener() {
	            public void onClick(DialogInterface arg0, int arg1) 
	            {
	            	DB_SES.close();
	            	
	            	//Global g = Global.getInstance();
					//g.setCurr_Prj_ID("");
			       // g.setCurr_Prj_Name("");
			        
					finish();
	            	Intent i = new Intent(getApplicationContext(),
							Outward.class);
					startActivity(i);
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
	    

		public String get_curr_date () 
		{
			  // Get Current Date
	        Calendar c = Calendar.getInstance();
	        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
	        String formattedDate = df.format(c.getTime());
	        
			return formattedDate;
			
		}

		
		public String get_curr_time () 
		{
			  Calendar c1 = Calendar.getInstance();
		        //SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
		        //SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
			SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
		        String formattedDate1 = df1.format(c1.getTime());
		        
			return formattedDate1;
			
		}
		
		

		 Bitmap ShrinkBitmap(String file, int width, int height)
		 {
			  
		     	BitmapFactory.Options bmpFactoryOptions = new BitmapFactory.Options();
		        bmpFactoryOptions.inJustDecodeBounds = true;
		        Bitmap bitmap = BitmapFactory.decodeFile(file, bmpFactoryOptions);
		        
		        int heightRatio = (int)Math.ceil(bmpFactoryOptions.outHeight/(float)height);
		        int widthRatio = (int)Math.ceil(bmpFactoryOptions.outWidth/(float)width);
		        
		        if (heightRatio > 1 || widthRatio > 1)
		        {
		         if (heightRatio > widthRatio)
		         {
		        	 bmpFactoryOptions.inSampleSize = heightRatio;
		         } 
		         else 
		         {
		        	 bmpFactoryOptions.inSampleSize = widthRatio; 
		         }
		        }
		        
		        bmpFactoryOptions.inJustDecodeBounds = false;
		        bitmap = BitmapFactory.decodeFile(file, bmpFactoryOptions);
		     
		        return bitmap;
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
		        //SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
				SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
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
				for (int i = 0; i < arr_inward.length; i++) 
				{		
					try 
					{
						
						j++;				
						stringArray_buk.add(j, arr_inward[j].toString());
						
					} catch (Exception e) {
						// TODO: handle exception
					}
					
				}
				return stringArray_buk;
			}
		 
			public void  Outward_Send_Save()
			{


							progDailog = ProgressDialog.show(Outward_entry_without_inward.this, "Wait", "Saving Data");
							
							
							
							new Thread() {
							public void run() {
							try
							{
								
												
					
								
							sleep(1000);
							} catch (Exception e) 
							{ 
								alert_error("Saving Details Failed");
							}
							handler_all.sendEmptyMessage(0);
							progDailog.dismiss(); }
							}.start();

			}
			
			 private Handler handler_all = new Handler() 
			 {
					@Override
					public void handleMessage(Message msg) 
					{
						Save_outward();					    		 					    	
					}
			 };
	
			 public void Save_outward() 
			 {

				 	//String serviceName = Context.TELEPHONY_SERVICE;
		            //TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
		            //str_IMEI = m_telephonyManager.getDeviceId();

				 Global g = Global.getInstance();
				 String str_IMEI = g.getIMEI();
		            
		            if (str_IMEI.equals("")) 
		            {
		            	alert_error("Device IMEI Error Try Again");
	            		return;
					}
		        
		            
	            	if (img_byt.equals(""))
	            	{
	            		alert_error("Capture Image First");
	            		return;
					}
					
	            	if (edt_outward_vehicle_no.getText().toString().trim().equals("")) 
	            	{
	            		alert_error("Enter Vehicle Number");
	            		return;
					}
	            	
	            
	            	
	            	  // Get Current Date
	    	        Calendar c = Calendar.getInstance();
	    	        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
	    	        String formattedDate = df.format(c.getTime());
	    	        String str_date = formattedDate;
	    	        String Data_O_Date = formattedDate;
	    	        
	    	       //---------------------------------------------------------
	    	        
	    	        
	    	        // Get Current Time
	    	        Calendar c1 = Calendar.getInstance();
	    	        //SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
	    	        //SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
				 SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
	    	        String formattedDate1 = df1.format(c1.getTime());
	    	        String str_time = formattedDate1;	
	    	        String Data_O_Time = formattedDate1;
	    	       //---------------------------------------------------------
	    	        
	    	        
	            	saveAsJpg();
	            	
	            	
	            	String Data_O_Snap1 		= img_byt;
	            	String Data_O_Snap2 		= img_byt2;
	            	String Data_O_Trans_Stat 	= "P";
	            	

	            	g = Global.getInstance();
	            	
	            		
	            	
	       	        String str_prj_id = g.getCurr_Prj_ID();
	       	        String str_prj_name = g.getCurr_Prj_Name();
	       	        String str_prj_code = g.getCurr_Prj_Code();
	       	        String Data_O_IMEI = g.getIMEI();
	       	        
	       	        
	       	        if (isNetworkConnected()) 
	       	        {
	       	        	String img_1,img_2;
            			
            			if (img_byt.equals("")) 
            			{
            				img_1	=	"NULL";
						}
            			else
            			{
            				img_1	=	img_byt;
            			}
            			
            			if (img_byt2.equals("")) 
            			{
            				img_2	=	"NULL";
						}
            			else
            			{
            				img_2	=	img_byt2;
            			}
            			
	       	        				Arr_Sended_Outward_No = new String[1];
	  		    	
	       	        				String rnd_no = Get_Random_Number();
	       	        		//		String[] Arr_Outward_Bck = new String[10];
	      		    				String[] Arr_Outward_Bck = new String[11];
	       	        				Arr_Outward_Bck[0] = Get_Random_Number();
	       	        				Arr_Outward_Bck[1] = str_IMEI;
	       	        				Arr_Outward_Bck[2] = edt_outward_no.getText().toString();
	       	        				Arr_Outward_Bck[3] = str_prj_id;
	       	        				Arr_Outward_Bck[4] = "0";
	       	        				Arr_Outward_Bck[5] = Data_O_Date;
	       	        				Arr_Outward_Bck[6] = Data_O_Time;
	       	        				Arr_Outward_Bck[7] = edt_outward_vehicle_no.getText().toString();
	       	        				Arr_Outward_Bck[8] = "NULL";
	       	        				Arr_Outward_Bck[9] = "0";
	       	        				Arr_Outward_Bck[10] = Get_Current_Version();
	      		    	
	       	        				Arr_Sended_Outward_No[0] = edt_outward_no.getText().toString();
	      		    		 
	      		    	
	      						 WS_Call ws = new WS_Call();
	      			    		 String res = ws.Send_Outward_Bck(get_serilize_array(Arr_Outward_Bck));
	      			    		 
	      			    		 if (res.equals("OK")) 
	       			    		 {
	       			    			 	ws.Send_save_conformation_outward(Arr_Outward_Bck[0].toString());
	       			    			 	
	       			    			 	Data_O_Trans_Stat = "R";
	       			    			 	String str_ver = Get_Current_Version();
	       			    				DB_SES.Add_OUTWARD(new Contact_Outward(	            			
 											edt_outward_no.getText().toString(), 
 											"0", 
 											Data_O_Date, 
 											Data_O_Time, 
 											Data_O_Snap1, 
 											Data_O_Snap2, 
 											Data_O_Trans_Stat, 
 											str_prj_id, 
 											str_IMEI, 
 											edt_outward_vehicle_no.getText().toString(),
 											"0",
 											str_ver
 											));

 	
	       			    				DB_SES.update_LAST_OUTWARD_NO(edt_outward_no.getText().toString());
 	
 
	       			    				edt_outward_date.setText("");
	       			    				edt_outward_no.setText("");
 	
	       			    				edt_outward_time.setText("");
	       			    				edt_outward_vehicle_no.setText("");
 	
	       			    				alert_error_outward("Outward Successfully");
 	      	
 	
	       			    		 }
	      			    		 else
	      			    		 {
	      			    			alert_error("Connection Problem, Try to Save Again");
	      			    		 }
	      			    		 
					}
	       	        else
	       	        {
	       	        		Data_O_Trans_Stat = "P";
	       	        		String str_ver = Get_Current_Version();
		    				DB_SES.Add_OUTWARD(new Contact_Outward(	            			
								edt_outward_no.getText().toString(), 
								"0", 
								Data_O_Date, 
								Data_O_Time, 
								Data_O_Snap1, 
								Data_O_Snap2, 
								Data_O_Trans_Stat, 
								str_prj_id, 
								str_IMEI, 
								edt_outward_vehicle_no.getText().toString(),
								"0",
								str_ver
		    				));


		    				DB_SES.update_LAST_OUTWARD_NO(edt_outward_no.getText().toString());


		    				edt_outward_date.setText("");
		    				edt_outward_no.setText("");

		    				edt_outward_time.setText("");
		    				edt_outward_vehicle_no.setText("");

		    				alert_error_outward("Outward Successfully");
	       	        }

			}
			 
			 
			 public void set_lan() 
				{
				 
				 	Global G_lan = Global.getInstance();
				 	
					 String str_selected_lan = G_lan.get_App_Language();
					 Typeface tf;
					 if (str_selected_lan.equals("Hindi")) 
					 {
						 // Setting Hindi Font
						 tf = Typeface.createFromAsset(getAssets(), "font/MANGAL.TTF");
					      /*
						 	txt_inward_no,
							txt_date,
							txt_time,	
							txt_vehicle;
						 
						 */
						 txt_inward_no.setTypeface(tf);
						 //txt_inward_no.setText("जावक संख�?या");
						 
						 txt_date.setTypeface(tf);
						 //txt_date.setText("तारीख");
						 
						 txt_time.setTypeface(tf);
						 //txt_time.setText("समय");
						 						 						 
						 txt_vehicle.setTypeface(tf);
						 //txt_vehicle.setText("वाहन नं.");
						     
					 }
					 else
					 {
						 tf = Typeface.MONOSPACE;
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
			 
			 
}
