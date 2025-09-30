package com.SESSAPNEW;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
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
import android.graphics.Color;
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
import android.util.TypedValue;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.db.Contact_Device;
import com.db.Contact_Inward;
import com.db.Contact_Outward;
import com.db.Contact_PO;
import com.db.DatabaseHandler_Dashboard;
import com.global.Global;
import com.webservice.WS_Call;
/*
	Created By : 
	Aakash K Kambad
	SourcePro InfoTech Pvt Ltd 
*/
public class Outward_entry extends Activity
{
	
	private static final int CAMERA_REQUEST = 0; 
	
	TextView txt_hdr;
	ProgressDialog progDailog;
	TableLayout tbl_data;
	TableLayout tbl_out_data;
	String 			str_IMEI = "";
	Context 	context;		
	
	String _path;
	String _path2;
	
	String str_date 		= "";
	String str_time 		= "";
	String str_inward_no 	= "";
	String str_inward_imei_no 	= "";
	
	String Data_O_No 		= "";
	String Data_O_Inward_No = "";
	String Data_O_Date 		= "";
	String Data_O_Time 		= "";
	String Data_O_Snap1 	= "";
	String Data_O_Snap2 	= "";
	String Data_O_Trans_Stat = "";
	String Data_O_IMEI 		 = "";
	
	String Data_O_SUPP_NAME 	= "";
	String Data_O_VEHICLE_NO 	= "";
	String Data_O_REMARK 		= "";
	
	
	public String[] ARR_PO_NO;
	public String[] ARR_PO_ID;
	public String[] ARR_SUPP_NO;
	
	public String[] arr_po_type_code;
	
	Bitmap photo;
	Bitmap photo2;
	
	public String img_byt ="";
	public String img_byt2 ="";
	public String str_prj_id = "";
	public String str_prj_code = "";
	public String str_prj_name = "";
	

	
	boolean img1_click;
	boolean img2_click;
		
	
	
	
	ImageView img1;
//	ImageView img2;
	
	Button btn_save;

	Button btn_exit;
	
	
	// Sending Outward Varibles
	String[] Arr_Sended_Outward_No;
	String[] Arr_Sended_Outward;
	
	StringArraySerializer arr_inw = new StringArraySerializer();
	StringArraySerializer stringArray_buk = new StringArraySerializer();
	
	DatabaseHandler_Dashboard DB_SES = new DatabaseHandler_Dashboard(this);
	 @Override
	    public void onCreate(Bundle savedInstanceState) {
	        super.onCreate(savedInstanceState);
	        setContentView(R.layout.outward_entry);
	        
	        
	        
	        img_byt  = "";
	        img_byt2 = "";
	        
	        
	        // Binding Controls
	        img1 = (ImageView)(findViewById(R.id.img_outward_truck1));
	        //img2 = (ImageView)(findViewById(R.id.img_outward_truck2));
			
	        context = getApplicationContext();
	        
	        txt_hdr = (TextView)findViewById(R.id.txt_outward_label2);
	        
			btn_save 				= (Button)findViewById(R.id.btn_outward_entry_save);
			
			btn_exit				= (Button)findViewById(R.id.btn_outward_entry_exit_ak);
			
			tbl_data 				= (TableLayout) findViewById(R.id.tbl_outward_rec_data);
			tbl_out_data 			= (TableLayout) findViewById(R.id.tbl_outward_rec2_data);
			//---------------------------------------------------------
			
			
			
	        _path = Environment.getExternalStorageDirectory().getAbsolutePath() + "/truck1.png";
	        _path2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/truck2.png";
	        
	        
			
			// Disable Controls
		
	        
			
			// Img Click Bool
	        img1_click = false;
	        img2_click = false;
			//---------------------------------------------------------
			
	        Global g = Global.getInstance();
	        str_prj_id = g.getCurr_Prj_ID();
	        str_prj_name = g.getCurr_Prj_Name();
	        str_prj_code = g.getCurr_Prj_Code();
			
	        txt_hdr.setText("Outward Entry for : " + str_prj_code);
	        
	        Data_O_IMEI = g.getIMEI();
	      //---------------------------------------------------------
	        
	        //String serviceName = Context.TELEPHONY_SERVICE;
            //TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
            //str_IMEI = m_telephonyManager.getDeviceId();

		 	g = Global.getInstance();
		 	str_IMEI = g.getIMEI();
	               
	       
	        
	        // Assign values to Purchase Order Type
	        String[] arr_po_type = new String[6];
	        arr_po_type_code  = new String[6];
	        
	      
	        
	        arr_po_type[0] = "Cash Purchase ( JMC Material )";
	        arr_po_type[1] = "PO not found  ( JMC Material )";
	        arr_po_type[2] = "Inter Site Transfer";
	        arr_po_type[3] = "Client Material";
	        arr_po_type[4] = "Third Party Material";
	        arr_po_type[5] = "Other";
	        
	        arr_po_type_code[0] = "CPM";
	        arr_po_type_code[1] = "PON";
	        arr_po_type_code[2] = "IST";
	        arr_po_type_code[3] = "CMT";
	        arr_po_type_code[4] = "TPM";
	        arr_po_type_code[5] = "OTH";
	        
	        
	        
	        
	        str_inward_no 		= g.get_Outward_i_no();
	        str_inward_imei_no	= g.get_Outward_imei_no();
	        
	        
	        g.set_Outward_i_no("");
	        g.set_Outward_imei_no("");
	      
	      
		     
	        GET_INWARD_DATA();
		        
		    
	        btn_exit.setOnClickListener(new OnClickListener()
		     {
				
				@Override
				public void onClick(View v) {
					// TODO Auto-generated method stub
					
					DB_SES.close();
				
					//Global g = Global.getInstance();
					//g.setCurr_Prj_ID("");
			        //g.setCurr_Prj_Name("");
			        
			        
					finish();
					Intent i = new Intent(getApplicationContext(),
							Outward.class);
					startActivity(i);
					finish();

				}
			});
		     
		     
		     
		  
		     	     
		     
		   //---------------------------------------------------------
		     
		     
		   
		     
		     
		 
		 
	        
	        
	        img1.setOnClickListener(new OnClickListener() 
	    	 {
				
				@Override
				public void onClick(View v) 
				{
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
	
	

	 
	  public void saveAsJpg ()
	    {
	        
	
	         if (img1_click)
	         {
	        	
		         
		         Bitmap bm = photo;
	        	
		      	         
		         
		          img1_click = false;
		          ByteArrayOutputStream out = new ByteArrayOutputStream();     
			       
		          	//bm.compress(Bitmap.CompressFormat.JPEG, 50, out);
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
		          //bm.compress(Bitmap.CompressFormat.JPEG, 50, out);
		          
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
	    
	    
	  
	    

	    public void GET_INWARD_DATA() 
	    {
	    	  
	    	
	    	if (str_inward_no == "")
	    	{
	    		alert_error_Menu("No Inward number selected");
	    		return;
			}
	    	List<Contact_Inward> contacts = DB_SES.Get_Re_Pending_INWARD(str_inward_no,str_inward_imei_no);
			int lst_size = contacts.size();
			
			if (lst_size == 0)
			{
				alert_error("No Record of Inward Entry Found");
				return;
			}
			else 
			{


				
				int count_out = 0;
				int Tempcount_out = 0;
				try 
				{
					count_out = DB_SES.Max_OUTWARD_Last_Number() + 1;

					try
					{
						Tempcount_out = DB_SES.Max_OUTWARD_Last_Number_From_OutwardTable() + 1;

						if(Tempcount_out > count_out)
						{
							count_out=Tempcount_out;
						}
					}
					catch (Exception e)
					{
						// TODO: handle exception
					}

				} 
				catch (Exception e) 
				{
					// TODO: handle exception
				}
				
				
				if (count_out == 0) 
				{
					count_out = 1;
				}
				
				DRAW_OUT_TABLE(""+count_out);
				Data_O_No = "" + count_out;
				
				tbl_data.removeAllViews();
				TextView[] RANK= new TextView[100];
				 
				int r = 0;
				
				for (Contact_Inward cn : contacts) {


					String po_order = "";
					String supp_name = "";
					String mat_desc = "";

					if (cn.get_I_PO_ID().equals("")) {
						po_order = cn.get_I_PO_TYPE();

					} else {
						//po_order = GET_PO_NAME(cn.get_I_PO_ID());

					}


					supp_name = cn.get_I_SUPP_NAME();


					List<Contact_PO> contacts123 = DB_SES.Get_All_PO_INWARD(str_prj_code, "");
					int lst_size2 = contacts123.size();


					if (lst_size2 > 0) {

						String[] arr_po_no = new String[lst_size2];
						String[] arr_supp_name = new String[lst_size2];
						String[] arr_po_id = new String[lst_size2];
						String[] arr_mat_desc = new String[lst_size2];


					if (lst_size2 == 0) {
						alert_error_Menu("No PO Found,Sync PO first A001");
						//return;
					} else {
						int i = 0;
						for (Contact_PO cn2 : contacts123) {
							arr_po_no[i] = cn2.get_XOPOPNUMBER();
							arr_supp_name[i] = cn2.get_XPOSUPPNAME();
							arr_mat_desc[i] = cn2.get_XPOMATDESC();
							i++;

						}

					}

					int test_j = 0;
					Boolean chk_exist_supp = false;

					for (int i = 0; i < arr_po_no.length; i++) {
						if (arr_po_no[i].toString().equals(po_order)) {
							test_j = i;
							chk_exist_supp = true;

						}
					}

					if (chk_exist_supp) {
						mat_desc = arr_mat_desc[test_j];

					} else {
						mat_desc = "";

					}

				}

					 if(po_order=="")
					 {
						 po_order = cn.get_I_PONO();
					 }

					 if(supp_name=="")
					 {
						 supp_name = cn.get_I_SUPP_NAME();
					 }

					 if(mat_desc=="")
					 {
						 mat_desc = cn.get_I_MAT_DESC();
					 }


					 Data_O_SUPP_NAME = supp_name;
					
					 TableRow tr3 = new TableRow(getApplicationContext());
					 tr3.setBackgroundColor(Color.GRAY);       
					 tr3.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
				       
				       
				       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Inward Details");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr3.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr3.addView(RANK[r]);		    	       
		    	       r++;
		    	       
		    	       tbl_data.addView(tr3, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
		    	       
		    	       
				
					  TableRow tr = new TableRow(getApplicationContext());
				       tr.setBackgroundColor(Color.GRAY);       
				       tr.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
				       
				       
				       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Inward No : ");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(cn.get_I_NO());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr.addView(RANK[r]);		    	       
		    	       r++;
		    	       Data_O_Inward_No = cn.get_I_NO();
		    	       
		    	       
		    	       tbl_data.addView(tr, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       TableRow tr1 = new TableRow(getApplicationContext());
				       tr1.setBackgroundColor(Color.GRAY);       
				       tr1.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
				       
				       
		    	       
		    	       
				       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Date : ");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr1.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(cn.get_I_DATE());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr1.addView(RANK[r]);		    	       
		    	       r++;
		    	       
		    	       tbl_data.addView(tr1, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       TableRow tr11 = new TableRow(getApplicationContext());
				       tr11.setBackgroundColor(Color.GRAY);       
				       tr11.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));

					
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Time : ");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr11.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(cn.get_I_TIME());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr11.addView(RANK[r]);		    	       
		    	       r++;
		    	       
		    	       tbl_data.addView(tr11, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       TableRow tr111 = new TableRow(getApplicationContext());
				       tr111.setBackgroundColor(Color.GRAY);       
				       tr111.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Purchase Order : ");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr111.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(po_order);
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr111.addView(RANK[r]);		    	       
		    	       r++;
		    	       
		    	       tbl_data.addView(tr111, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       TableRow tr1111 = new TableRow(getApplicationContext());
				       tr1111.setBackgroundColor(Color.GRAY);       
				       tr1111.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
				       
				       
		    	       
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Supplier Name : ");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr1111.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(supp_name);
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr1111.addView(RANK[r]);		    	       
		    	       r++;
		    	       
		    	       tbl_data.addView(tr1111, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       
		    	       // mat desc
		    	       TableRow tr111123 = new TableRow(getApplicationContext());
		    	       tr111123.setBackgroundColor(Color.GRAY);       
		    	       tr111123.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
				       
				       
		    	       
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Material Description : ");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr111123.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(mat_desc);
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr111123.addView(RANK[r]);		    	       
		    	       r++;
		    	       
		    	       tbl_data.addView(tr111123, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       
		    	       TableRow tr11111 = new TableRow(getApplicationContext());
				       tr11111.setBackgroundColor(Color.GRAY);       
				       tr11111.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Invoice No : ");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr11111.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(cn.get_I_INVOICE_NO());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr11111.addView(RANK[r]);		    	       
		    	       r++;
		    	       
		    	       tbl_data.addView(tr11111, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       TableRow tr111111 = new TableRow(getApplicationContext());
				       tr111111.setBackgroundColor(Color.GRAY);       
				       tr111111.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Vehicle No : ");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr111111.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       
		    	       Data_O_VEHICLE_NO = cn.get_I_VEHICLE_NO();
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(cn.get_I_VEHICLE_NO());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr111111.addView(RANK[r]);		    	       
		    	       r++;
		    	       
		    	       tbl_data.addView(tr111111, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
		    	       
		    	       TableRow tr1111111 = new TableRow(getApplicationContext());
				       tr1111111.setBackgroundColor(Color.GRAY);       
				       tr1111111.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
		    	       
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText("Driver Name : ");
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr1111111.addView(RANK[r]);		    	       
		    	       r++;
		    	       		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(cn.get_I_DRIVER_NAME());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       tr1111111.addView(RANK[r]);		    	       
		    	       r++;
		    	       
		    	       tbl_data.addView(tr1111111, new TableLayout.LayoutParams(
	       	                    LayoutParams.FILL_PARENT,
	       	                    LayoutParams.WRAP_CONTENT));
					
		 		 }
			}
		}
	    
	    private void DRAW_OUT_TABLE(String outward_no) 
	    {
			// TODO Auto-generated method stub
	    	//tbl_out_data.removeAllViews();
	    	
	    	TextView[] RANK12;
	    	
	    	RANK12 = new TextView[50];
			int r = 0;
			
			
			

	    	  TableRow tr5 = new TableRow(getApplicationContext());
	    	  tr5.setBackgroundColor(Color.GRAY);       
	    	  tr5.setLayoutParams(new LayoutParams(
		       LayoutParams.FILL_PARENT,
		       LayoutParams.WRAP_CONTENT));
		       
		       
		       RANK12[r] = new TextView(getApplicationContext());	
		       RANK12[r].setText("Outward Details");
		      // RANK12[r].setPadding(2, 0, 5, 0);
		       RANK12[r].setTextColor(Color.WHITE);
		       RANK12[r].setBackgroundResource(R.drawable.my_shape_file);
		       RANK12[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		       tr5.addView(RANK12[r]);		    	       
 	       r++;
 	       		    	       
 	    RANK12[r] = new TextView(getApplicationContext());	
 	    RANK12[r].setText("");
 	    RANK12[r].setPadding(2, 0, 5, 0);
 	    RANK12[r].setTextColor(Color.WHITE);
 	    RANK12[r].setBackgroundResource(R.drawable.my_shape_file);
 	    RANK12[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
 	   tr5.addView(RANK12[r]);		    	       
 	       r++;
 	       
 	       
 	    tbl_out_data.addView(tr5, new TableLayout.LayoutParams(
              LayoutParams.FILL_PARENT,
              LayoutParams.WRAP_CONTENT));
 	    
 	    
 	    
			
	    	  TableRow tr = new TableRow(getApplicationContext());
		       tr.setBackgroundColor(Color.GRAY);       
		       tr.setLayoutParams(new LayoutParams(
		       LayoutParams.FILL_PARENT,
		       LayoutParams.WRAP_CONTENT));
		       
		       
		       RANK12[r] = new TextView(getApplicationContext());	
		       RANK12[r].setText("Outward No : ");
		      // RANK12[r].setPadding(2, 0, 5, 0);
		       RANK12[r].setTextColor(Color.WHITE);
		       RANK12[r].setBackgroundResource(R.drawable.my_shape_file);
		       RANK12[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
   	       tr.addView(RANK12[r]);		    	       
   	       r++;
   	       		    	       
   	    RANK12[r] = new TextView(getApplicationContext());	
   	    RANK12[r].setText(outward_no);
   	    RANK12[r].setPadding(2, 0, 5, 0);
   	    RANK12[r].setTextColor(Color.WHITE);
   	    RANK12[r].setBackgroundResource(R.drawable.my_shape_file);
   	    RANK12[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
   	       tr.addView(RANK12[r]);		    	       
   	       r++;
   	       
   	       
   	    tbl_out_data.addView(tr, new TableLayout.LayoutParams(
                LayoutParams.FILL_PARENT,
                LayoutParams.WRAP_CONTENT));
   	       
   	    TableRow tr1 = new TableRow(getApplicationContext());
	       tr1.setBackgroundColor(Color.GRAY);       
	       tr1.setLayoutParams(new LayoutParams(
	       LayoutParams.FILL_PARENT,
	       LayoutParams.WRAP_CONTENT));
	       
	       
	       RANK12[r] = new TextView(getApplicationContext());	
	       RANK12[r].setText("Date : ");
	       RANK12[r].setPadding(2, 0, 5, 0);
	       RANK12[r].setTextColor(Color.WHITE);
	       RANK12[r].setBackgroundResource(R.drawable.my_shape_file);
	       RANK12[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
       tr1.addView(RANK12[r]);		    	       
       r++;
       		    	       
       RANK12[r] = new TextView(getApplicationContext());	
       RANK12[r].setText(get_curr_date());
       RANK12[r].setPadding(2, 0, 5, 0);
       RANK12[r].setTextColor(Color.WHITE);
       RANK12[r].setBackgroundResource(R.drawable.my_shape_file);
       RANK12[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
       tr1.addView(RANK12[r]);		    	       
       r++;
       
       
       tbl_out_data.addView(tr1, new TableLayout.LayoutParams(
               LayoutParams.FILL_PARENT,
               LayoutParams.WRAP_CONTENT));
       
       
       TableRow tr11 = new TableRow(getApplicationContext());
       tr11.setBackgroundColor(Color.GRAY);       
       tr11.setLayoutParams(new LayoutParams(
       LayoutParams.FILL_PARENT,
       LayoutParams.WRAP_CONTENT));
       
       
       RANK12[r] = new TextView(getApplicationContext());	
       RANK12[r].setText("Time : ");
       RANK12[r].setPadding(2, 0, 5, 0);
       RANK12[r].setTextColor(Color.WHITE);
       RANK12[r].setBackgroundResource(R.drawable.my_shape_file);
       RANK12[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
       tr11.addView(RANK12[r]);		    	       
       r++;
   		    	       
       RANK12[r] = new TextView(getApplicationContext());	
       RANK12[r].setText(get_curr_time());
       RANK12[r].setPadding(2, 0, 5, 0);
       RANK12[r].setTextColor(Color.WHITE);
       RANK12[r].setBackgroundResource(R.drawable.my_shape_file);
       RANK12[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
       tr11.addView(RANK12[r]);		    	       
       r++;
   
   
   tbl_out_data.addView(tr11, new TableLayout.LayoutParams(
           LayoutParams.FILL_PARENT,
           LayoutParams.WRAP_CONTENT));

	    	
		}


		public String GET_SUPPLIER_NAME(String str_po_id) 
	    {
	    	List<Contact_PO> contacts = DB_SES.Get_All_PO_INWARD(str_prj_code,"");
			int lst_size = contacts.size();
			
			String[] arr_po_no = new String[lst_size];
			String[] arr_supp_name = new String[lst_size];
			String[] arr_po_id = new String[lst_size];
			
			if (lst_size == 0)
			{
				alert_error_Menu("No PO Found,Sync PO first A002");
				return "";
			}
			else 
			{
				int i = 0;
				for (Contact_PO cn : contacts) 
		 		 {
		 	        
		 			arr_po_no[i] = cn.get_XOPOPNUMBER();
		 			arr_supp_name[i] = cn.get_XPOSUPPNAME();
		 			arr_po_id[i] = cn.get_XPOPOID();
		 			i++;
		 	      }
		
			}
			
			
			ARR_PO_NO 		=	arr_po_no;
			ARR_SUPP_NO 	= 	arr_supp_name;
			ARR_PO_ID 		= 	arr_po_id;
			
			int i_val = 0;
			Boolean po_found = false;
			String ret_supp = "";
			
			for (int i = 0; i < arr_po_id.length; i++) 
			{
				if (ARR_PO_ID[i].equals(str_po_id)) 
				{
					po_found = true;
					i_val = i;
					ret_supp = ARR_SUPP_NO[i];
				}
			}
			
			
			return ret_supp;
			
			
		}
	    
	    
	    
	    public String GET_PO_NAME(String str_po_id) 
	    {
	    	List<Contact_PO> contacts = DB_SES.Get_All_PO_INWARD(str_prj_code,"");
			int lst_size = contacts.size();
			
			String[] arr_po_no = new String[lst_size];
			String[] arr_supp_name = new String[lst_size];
			String[] arr_po_id = new String[lst_size];
			
			if (lst_size == 0)
			{
				alert_error_Menu("No PO Found,Sync PO first A003");
				return "";
			}
			else 
			{
				int i = 0;
				for (Contact_PO cn : contacts) 
		 		 {
		 	        
		 			arr_po_no[i] = cn.get_XOPOPNUMBER();
		 			arr_supp_name[i] = cn.get_XPOSUPPNAME();
		 			arr_po_id[i] = cn.get_XPOPOID();
		 			i++;
		 	      }
				
			
		
			}
			
			
			ARR_PO_NO 		=	arr_po_no;
			ARR_SUPP_NO 	= 	arr_supp_name;
			ARR_PO_ID 		= 	arr_po_id;
			
			int i_val = 0;
			Boolean po_found = false;
			String ret_po_name = "";
			
			for (int i = 0; i < ARR_PO_ID.length; i++) 
			{
				if (ARR_PO_ID[i].equals(str_po_id)) 
				{
					po_found = true;
					i_val = i;
					ret_po_name = ARR_PO_NO[i];
				}
			}
			
			
			return ret_po_name;
			
			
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

		
		
		public void  Outward_Send_Save()
		{


						progDailog = ProgressDialog.show(Outward_entry.this, "Wait", "Saving Data");
						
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
			 str_IMEI = g.getIMEI();
	            
	            if (str_IMEI.equals("")) 
	            {
					List<Contact_Device> contacts = DB_SES.Get_All_device();

					String[] arr_dev_imei =  new String[contacts.size()];
					String[] arr_dev_stat =  new String[contacts.size()];


					int i = 0;
					for (Contact_Device cn : contacts)
					{
						str_IMEI=cn.get_dev_imei();
					}
				}
	            
	            
			 if (img_byt.equals(""))
         	{
         		alert_error("Capture Image First");
         		return;
			}
				
         	
         	
         	  // Get Current Date
 	        Calendar c = Calendar.getInstance();
 	        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
 	        String formattedDate = df.format(c.getTime());
 	        str_date = formattedDate;
 	        Data_O_Date = formattedDate;
 	        
 	       //---------------------------------------------------------
 	        
 	        
 	        // Get Current Time
 	        Calendar c1 = Calendar.getInstance();
 	        //SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
 	        //SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
			 SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
 	        String formattedDate1 = df1.format(c1.getTime());
 	        str_time = formattedDate1;	
 	        Data_O_Time = formattedDate1;
 	       //---------------------------------------------------------
 	        
 	        
         	saveAsJpg();
         	
         	
         	Data_O_Snap1 		= img_byt;
         	Data_O_Snap2 		= img_byt2;
         	Data_O_Trans_Stat 	= "P";
         	
         	//---------------------------------------------------------------------------------
         	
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
   		      //String[] Arr_Outward_Bck = new String[10];
   		      String[] Arr_Outward_Bck = new String[11];
   		      
   		      g = Global.getInstance();
   		    		       
   		      Arr_Outward_Bck[0] = Get_Random_Number();
   		      Arr_Outward_Bck[1] = str_IMEI;
   		      Arr_Outward_Bck[2] = Data_O_No;
   		      Arr_Outward_Bck[3] = str_prj_id;
   		      Arr_Outward_Bck[4] = Data_O_Inward_No;
   		      Arr_Outward_Bck[5] = Data_O_Date;
   		      Arr_Outward_Bck[6] = Data_O_Time;
   		      Arr_Outward_Bck[7] = Data_O_VEHICLE_NO;
   		      Arr_Outward_Bck[8] = "NULL";
   		      Arr_Outward_Bck[9] = str_inward_imei_no;
   		      Arr_Outward_Bck[10] = Get_Current_Version();
   		      
   		      Arr_Sended_Outward_No[0] = Data_O_No;
   		      
   		      
   		      	Data_O_Trans_Stat = "R";
			 	String oth_imei_no = "";
			 	Boolean chk_curr_device_inw = false;
			 	
			 	
			 	
			 	if (Data_O_IMEI.equals(str_inward_imei_no)) 
			 	{
			 		oth_imei_no = Data_O_IMEI;
			 		chk_curr_device_inw = true;
			 	}
			 	else
			 	{
			 		chk_curr_device_inw = false;
			 		oth_imei_no = str_inward_imei_no;
			 	}
			 	
			 	chk_curr_device_inw = true; 
			 	
			 	if (!chk_curr_device_inw) 
			 	{
			 		Data_O_Trans_Stat = "R";
			 		String str_ver = Get_Current_Version();
			 		
			 		DB_SES.Add_OUTWARD(new Contact_Outward(	            			
								Data_O_No, 
								Data_O_Inward_No, 
								Data_O_Date, 
								Data_O_Time, 
								Data_O_Snap1, 
								Data_O_Snap2, 
								Data_O_Trans_Stat, 
								str_prj_id, 
								str_IMEI, 
								Data_O_VEHICLE_NO,
								oth_imei_no,
								str_ver
								));

			 			

			 				DB_SES.Update_Inward_Record_Stat(Data_O_Inward_No,oth_imei_no);

			 				img_byt 			= "";
			 				img_byt2 			= "";
			 				Data_O_No 			= "";
			 				Data_O_Inward_No	= "";
			 				Data_O_Date 		= "";
			 				Data_O_Time 		= "";
			 				Data_O_Snap1 		= "";
			 				Data_O_Snap2 		= "";
			 				Data_O_Trans_Stat 	= "";
			 				oth_imei_no			= "";
			 				Data_O_VEHICLE_NO  	= "";


			 				alert_error_outward("Outward Successfully");
			 				return;
			 		}
			 	
   		    		 
   		    	
   						 WS_Call ws = new WS_Call();
   			    		 String res = ws.Send_Outward_Bck(get_serilize_array(Arr_Outward_Bck));
   			    		 
   			    		 

   			    		 if (res.equals("OK")) 
   			    		 {
   			    			 	ws.Send_save_conformation_outward(Arr_Outward_Bck[0].toString());
   			    			 	String str_ver = Get_Current_Version();
   			    			 	DB_SES.Add_OUTWARD(new Contact_Outward(	            			
   			    	         											Data_O_No, 
   			    	         											Data_O_Inward_No, 
   			    	         											Data_O_Date, 
   			    	         											Data_O_Time, 
   			    	         											Data_O_Snap1, 
   			    	         											Data_O_Snap2, 
   			    	         											Data_O_Trans_Stat, 
   			    	         											str_prj_id, 
   			    	         											Data_O_IMEI, 
   			    	         											Data_O_VEHICLE_NO,
   			    	         											oth_imei_no,
   			    	         											str_ver
   			    	         											));
   			    	        
   			    	         	if (chk_curr_device_inw) 
   			    	         	{
   			    	         		DB_SES.update_LAST_OUTWARD_NO(Data_O_No);
								}
   			    	         	else
   			    	         	{

					    		 
					    			 						    			 
					    		 
   			    	         	}
   			    	         	
   			    	         	DB_SES.Update_Inward_Record_Stat(Data_O_Inward_No,oth_imei_no);
   			    	         	
   			    	         		img_byt 			= "";
   			    	         		img_byt2 			= "";
   			    	         		Data_O_No 			= "";
   			    					Data_O_Inward_No	= "";
   			    					Data_O_Date 		= "";
   			    					Data_O_Time 		= "";
   			    					Data_O_Snap1 		= "";
   			    					Data_O_Snap2 		= "";
   			    					Data_O_Trans_Stat 	= "";
   			    					oth_imei_no			= "";
   			    					Data_O_VEHICLE_NO  	= "";
   			    					
   			    					
   			    	         	alert_error_outward("Outward Successfully");
   				    				
   				    			//return true;
   				    		//	alert_error("Data Transfered Successfully");
   			    		 }
   			    		 else
   			    		 {
   			    			
   			    			 alert_error("Connection Problem, Try to Save again"+res.toString());
   			    			
   			    		 }

			}
         	else
         	{
         		
         		Data_O_Trans_Stat = "P";
         	 	String oth_imei_no = "";
   			 	Boolean chk_curr_device_inw = false;
   			 	
   			 	if (Data_O_IMEI.equals(str_inward_imei_no)) 
   			 	{
   			 		oth_imei_no = Data_O_IMEI;
   			 		chk_curr_device_inw = true;
				}
   			 	else
   			 	{
   			 		chk_curr_device_inw = false;
   			 		oth_imei_no = str_inward_imei_no;
   			 	}
         		
   			 	String str_ver = Get_Current_Version();
   			 	
             	DB_SES.Add_OUTWARD(new Contact_Outward(	            			
							Data_O_No, 
							Data_O_Inward_No, 
							Data_O_Date, 
							Data_O_Time, 
							Data_O_Snap1, 
							Data_O_Snap2, 
							Data_O_Trans_Stat, 
							str_prj_id, 
							str_IMEI, 
							Data_O_VEHICLE_NO ,
							oth_imei_no,
							str_ver
							));

             	if (chk_curr_device_inw) 
   	         	{
   	         		DB_SES.update_LAST_OUTWARD_NO(Data_O_No);
				}

             	
             	DB_SES.Update_Inward_Record_Stat(Data_O_Inward_No,oth_imei_no);

             	img_byt 			= "";
             	img_byt2 			= "";
             	Data_O_No 			= "";
             	Data_O_Inward_No	= "";
             	Data_O_Date 		= "";
             	Data_O_Time 		= "";
             	Data_O_Snap1 		= "";
             	Data_O_Snap2 		= "";
             	Data_O_Trans_Stat 	= "";
             	oth_imei_no			= "";
             	Data_O_VEHICLE_NO  	= "";


             	alert_error_outward("Outward Successfully");
         	}
		      
		     			    		 
			    	
						
		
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
