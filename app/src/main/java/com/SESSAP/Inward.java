package com.SESSAPNEW;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import com.SESSAPNEW.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningServiceInfo;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.app.Service;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.opengl.Visibility;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnKeyListener;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableLayout.LayoutParams;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;
import android.provider.Settings.Secure;

import com.db.Contact_Device;
import com.db.Contact_INWARD_POITM;
import com.db.Contact_Inward;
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
@SuppressLint("NewApi")
public class Inward extends Activity
{
	
	private static final int CAMERA_REQUEST = 0; 
	//ListView lv;
	//ArrayAdapter<String> adapter;
	
	SparseBooleanArray Arr_Selected_Items;	
	TextView 		txt_hdr;
	ImageView		img_find_po;
	ProgressDialog 	progDailog;
	int 			postion;
	String 			Sel_txt = "";
	String 			str_IMEI = "";
	
	Spinner 		spn_inward_po_type;
	Spinner 		spn_inward_po_number;
	Context 		context;	
	
	String 			_path;
	String 			_path2;
	String 			_path3;
	
	Boolean 		chk_first_load = true;
	
	public String[] ARR_PO_NO;
	public String[] ARR_PO_ID;
	public String[] ARR_SUPP_NO;
	public String[] ARR_PO_SUPP_NO;
	public String[] ARR_MAT_DESC;
	public String[] ARR_SAP_DOC_NO;
	
	public String[] arr_po_type_code;
	
	public String[] ARR_PO_ITM_VALUE;
	public String[] ARR_PO_ITM_ID;
	public String[] ARR_PO_ITM_DESC;
	public String[] ARR_SEL_ITM_MANUALLY;
	public String[] ARR_SEL_ITM_ID_PO;
	
	public String[] ARR_SEL_ITM_MAN;
	
	Bitmap 			photo;
	Bitmap 			photo2;
	Bitmap 			photo3;
	Global 			g;
	
	public String 	img_byt 		="";
	public String 	img_byt2 		="";
	public String 	img_byt3 		="";
	public String 	str_prj_id 	= "";
	public String 	str_prj_name 	= "";
	public String 	str_prj_code 	= "";
	public String 	str_prj_IsAllow 	= "";

	public String 	str_prj_TimeBound ="";
	public String 	str_prj_TimeLimit 	= "";
	
	boolean 		img1_click;
	boolean 		img2_click;
	boolean 		img3_click;
	boolean scan_click;
		
	EditText 		edt_inward_i_no;
	EditText 		edt_inward_i_date;
	EditText 		edt_inward_i_time;
	EditText 		edt_inward_po_no;
	EditText 		edt_inward_supp_name;
	EditText 		edt_inward_consignment;
	
	EditText 		edt_inward_mat_desc;
	EditText 		edt_inward_invoice_no;
	EditText 		edt_inward_vehicle_no;
	EditText 		edt_inward_driver_name;


	
	ImageView 		img1;
	ImageView 		img2;
	ImageView 		img3;
	
	Button 			btn_save,btn_ginward_scan_qr;
	Button 			btn_exit;
	Button 			btn_Items;
	
	TextView 
	txt_inward_no,
	txt_date,
	txt_time,
	txt_purchase_order,
	txt_supp,
	txt_mat_desc,
	txt_invoice,
	txt_vehicle,
	txt_driver;
	
	// Sending Inward Varibles
	String[] Arr_Sended_Inward_No;
	String[] Arr_Sended_Inward;
	String[] Arr_Sended_PO_ITM;
	
	StringArraySerializer arr_inw = new StringArraySerializer();
	StringArraySerializer arr_POITM = new StringArraySerializer();
	StringArraySerializer stringArray_buk = new StringArraySerializer();
	
	boolean bln_POwise_Itm = false;
	
	DatabaseHandler_Dashboard DB_SES = new DatabaseHandler_Dashboard(this);
	 @Override
	    public void onCreate(Bundle savedInstanceState) {
	        super.onCreate(savedInstanceState);
	        setContentView(R.layout.inward);
	        
	        img_byt  = "";
	        img_byt2 = "";
	        img_byt3 = "";
	        
	        context = getApplicationContext();
	        
	        _path = Environment.getExternalStorageDirectory().getAbsolutePath() + "/truck1.png";
	        _path2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/truck2.png";
	        _path3 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/truck3.png";
	        
	        /*
	         //File file = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES),     "Test.jpg");
	        _path = getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() +  "/truck1.png";
	        _path2 = getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/truck2.png";
	        _path3 = getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/truck3.png";
	        */
	        
	        // Binding Controls
	        img1 = (ImageView)(findViewById(R.id.img_inward_truck1));
	        img2 = (ImageView)(findViewById(R.id.img_inward_truck2));
	        img3 = (ImageView)(findViewById(R.id.img_inward_truck3));
			
	        txt_hdr = (TextView)findViewById(R.id.txt_inward_label);
	       
	        spn_inward_po_type = (Spinner)findViewById(R.id.spn_inward_po_type);
	        spn_inward_po_number = (Spinner)findViewById(R.id.spn_inward_po_no);
	        
			edt_inward_i_no 		= (EditText)findViewById(R.id.edt_inward_i_no);
			edt_inward_i_date		= (EditText)findViewById(R.id.edt_inward_i_date);
			edt_inward_i_time		= (EditText)findViewById(R.id.edt_inward_i_time);
			edt_inward_po_no		= (EditText)findViewById(R.id.edt_inward_po_no);
			edt_inward_supp_name	= (EditText)findViewById(R.id.edt_inward_supp_name);
		    edt_inward_consignment	= (EditText)findViewById(R.id.edt_inward_consignment);
		 	edt_inward_consignment.setFilters(new InputFilter[]{new InputFilterMinMax("1", "10")});

			
			edt_inward_invoice_no	= (EditText)findViewById(R.id.edt_inward_invoice_no);
			edt_inward_vehicle_no	= (EditText)findViewById(R.id.edt_inward_vehicle_no);
			edt_inward_driver_name	= (EditText)findViewById(R.id.edt_inward_driver_name);
			edt_inward_mat_desc		= (EditText)findViewById(R.id.edt_inward_mat_desc);
			
			btn_save 				= (Button)findViewById(R.id.btn_inward_save);
			btn_ginward_scan_qr = (Button) findViewById(R.id.btn_inward_scan_qr);
			btn_exit 				= (Button)findViewById(R.id.btn_inward_exit);
			btn_Items 				= (Button)findViewById(R.id.btn_inward_sel_itm);
			
			txt_inward_no			= (TextView)findViewById(R.id.txt_inward_inward_no);
			txt_date				= (TextView)findViewById(R.id.txt_inward_date);
			txt_time				= (TextView)findViewById(R.id.txt_inward_time);
			txt_purchase_order		= (TextView)findViewById(R.id.txt_inward_purchase_order);
			txt_supp				= (TextView)findViewById(R.id.txt_inward_supplier);
			txt_mat_desc			= (TextView)findViewById(R.id.txt_inward_mat_desc);
			txt_invoice				= (TextView)findViewById(R.id.txt_inward_invoice);
			txt_vehicle				= (TextView)findViewById(R.id.txt_inward_vehicle);
			txt_driver				= (TextView)findViewById(R.id.txt_inward_driver);
			
			img_find_po				= (ImageView)findViewById(R.id.img_inward_find_po);


		 List<Contact_Device> contacts = DB_SES.Get_All_device();

		 String[] arr_dev_imei =  new String[contacts.size()];
		 String[] arr_dev_stat =  new String[contacts.size()];


		 int i = 0;
		 for (Contact_Device cn : contacts)
		 {
			 str_IMEI=cn.get_dev_imei();
		 }

			//---------------------------------------------------------
			
			set_lan();
			
			Check_App_Expiry();
			
			//String serviceName = Context.TELEPHONY_SERVICE;
            //TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
            //str_IMEI = m_telephonyManager.getDeviceId();

			 Global g = Global.getInstance();
			 str_IMEI = g.getIMEI();

		  	//String android_id = Secure.getString(getApplicationContext().getContentResolver(),Secure.ANDROID_ID);
		 	//alert_error("Device ID : "+android_id);


			// Disable Controls
			edt_inward_i_no.setFocusable(false);
			edt_inward_i_date.setFocusable(false);
			edt_inward_i_time.setFocusable(false);
			//edt_inward_mat_desc.setFocusable(false);
			
			// Img Click Bool
	        img1_click = false;
	        img2_click = false;
	        img3_click = false;
	        scan_click = false;

		 edt_inward_po_no.requestFocus();//20072020
			//---------------------------------------------------------
			
	        //Select_Project();
	        //1909edt_inward_i_no.setText("1");
	        
	        g = Global.getInstance();
	        g.setCurr_Prj_ID("");
	        
	        if (g.getCurr_Prj_ID().equals("")) 
	        {
	        	Select_Project();	        	
			}
	        else
	        {
	        	str_prj_id 		= g.getCurr_Prj_ID();
	        	str_prj_name 	= g.getCurr_Prj_Name();
	        	str_prj_code 	= g.getCurr_Prj_Code();	        	
	            // Get PO NUMBER ONLINE		     
		     	get_PO_Data();
		     	//---------------------------------------------------------
		     	
		    	int tot_inward 		= DB_SES.Max_INWARD_Last_Number();
	        	int int_inwd_local 	= 0;
	 	        
	 	        if (tot_inward == 0) 
	 	        {
	 	        	int_inwd_local = 1;
	 	        	
				}
	 	        else
	 	        {
	 	        	int tot_i 		= tot_inward;
			        tot_i	 		= tot_i + 1;
			        int_inwd_local 	= tot_i;	
	 	        }
	        	
			        edt_inward_i_no.setText("" +int_inwd_local);
			        
		     	if(edt_inward_i_no.getText().toString().equals(""))
		     	{
		     		edt_inward_i_no.setText("1");						     		
		     	}
		     	
	        	txt_hdr.setText("Inward Entry for: " + str_prj_code);
	        }
	      
	        // Get Current Date
	        Calendar c = Calendar.getInstance();
	        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
	        String formattedDate = df.format(c.getTime());
	        edt_inward_i_date.setText(formattedDate);
	       //---------------------------------------------------------
	        
	        // Get Current Time
	        Calendar c1 = Calendar.getInstance();
	        //SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
	        //SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
		    SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
	        String formattedDate1 = df1.format(c1.getTime());
	        edt_inward_i_time.setText(formattedDate1);
	       //---------------------------------------------------------
	        
	        // Assign values to Purchase Order Type
	        String[] arr_po_type 	= new String[4];
	        arr_po_type_code  		= new String[4];

	        arr_po_type[0] = "Cash Purchase";
	        arr_po_type[1] = "Asset Transfer";
	        arr_po_type[2] = "Order";
	        arr_po_type[3] = "Other";
	        
	        arr_po_type_code[0] = "CPM";
	        arr_po_type_code[1] = "IST";
	        arr_po_type_code[2] = "CMT";
	        arr_po_type_code[3] = "OTH";
	        
	        ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,arr_po_type);
		    spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // The drop down view
		     
		    //19/09/2017-AKRV-START
		    int tot_inward 		= 0;
        	int int_inwd_local 	= 0;
		    int Tempcount_out = 0;

			 try
			 {
				tot_inward 		= DB_SES.Max_INWARD_Last_Number();
			 }
			 catch (Exception e)
			 {
				 tot_inward = 0;
				 int_inwd_local=0;
			 }

			 if (tot_inward == 0)
			 {
				 int_inwd_local=1;
			 }
			 else
			 {
				 int_inwd_local=tot_inward+1;
			 }


			 try
			 {
				 Tempcount_out = DB_SES.Max_INWARD_No() + 1;

				 if(Tempcount_out > int_inwd_local)
				 {
					 int_inwd_local=Tempcount_out;
				 }

			 }
			 catch (Exception e)
			 {
				 if (tot_inward == 0)
				 {
					 int_inwd_local=1;
				 }
			 }

 	       /* if (tot_inward == 0)
 	        {
				int_inwd_local=1;

			}
 	        else
 	        {
 	        	int tot_i 		= tot_inward;
		        tot_i	 		= tot_i + 1;
		        int_inwd_local 	= tot_i;

				try
				{
					Tempcount_out = DB_SES.Max_OUTWARD_Last_Number_From_OutwardTable() + 1;
					Tempcount_out = Tempcount_out +1;
					if(Tempcount_out > int_inwd_local)
					{
						int_inwd_local=Tempcount_out;
					}
				}
				catch (Exception e)
				{
					int_inwd_local = tot_i;
				}

			}*/
        	
		    edt_inward_i_no.setText("" +int_inwd_local);
		        
	     	if(edt_inward_i_no.getText().toString().equals(""))
	     	{
	     		edt_inward_i_no.setText("1");						     		
	     	}
	     	//19/09/2017-AKRV-END
	     	
	    	btn_ginward_scan_qr.setOnClickListener(new OnClickListener() 
			{

				@Override
				public void onClick(View v) 
				{				
					try 
					{
						
						scan_click=true;
						try
						{
							Intent intent = new Intent(
									"com.google.zxing.client.android.SCAN");
							intent.putExtra("SCAN_MODE", "QR_CODE_MODE"); // "PRODUCT_MODE
						
							startActivityForResult(intent, 0);
						}
						catch (Exception e) 
						{
							Uri marketUri = Uri
									.parse("market://details?id=com.google.zxing.client.android");
							Intent marketIntent = new Intent(Intent.ACTION_VIEW,
									marketUri);
							startActivity(marketIntent);
						}

					
					} catch (Exception e) {
						Toast.makeText(getApplicationContext(),
								"Camera Not Available", Toast.LENGTH_LONG).show();
					}
				}
			});
		    
		     spn_inward_po_type.setAdapter(spinnerArrayAdapter);
		 spn_inward_po_type.setSelection(3);
		 edt_inward_mat_desc.setText("");
		 edt_inward_supp_name.setText("");
		 edt_inward_po_no.setText("");

		   //---------------------------------------------------------
		     	        
		       img_find_po.setOnClickListener(new OnClickListener() 
		       {
				
				@Override
				public void onClick(View v) 
				{
					try 
					{					
						Search_PO_Dialog();
					} catch (Exception e) {
						// TODO: handle exception
					}
				}
			}); 
		        
		       
		     // Get Supp name from Project Number
		     spn_inward_po_number.setOnItemSelectedListener(new OnItemSelectedListener() 
		     {

				@Override
				public void onItemSelected(AdapterView<?> arg0, View arg1,
						int arg2, long arg3) 
				{
					// TODO Auto-generated method stub
					//Arr_Selected_Items = null;
					//ARR_SEL_ITM_MANUALLY = null;
					
					if (chk_first_load) 
					{					
						chk_first_load = false;
						
						edt_inward_supp_name.setFocusable(true);
						//edt_inward_mat_desc.setEnabled(false);
					}
					else
					{
						
						Log.e("A1","A1");
						// PO
						edt_inward_po_no.setText(ARR_PO_NO[spn_inward_po_number.getSelectedItemPosition()]);
						edt_inward_po_no.setSelection(edt_inward_po_no.getText().length());
						
						// SUPP
						edt_inward_supp_name.setText(ARR_SUPP_NO[spn_inward_po_number.getSelectedItemPosition()]);
						//edt_inward_supp_name.setFocusable(true);
						
						
						//MAT DESC
						edt_inward_mat_desc.setText(ARR_MAT_DESC[spn_inward_po_number.getSelectedItemPosition()]);
						//edt_inward_mat_desc.setEnabled(true);
						
						//edt_inward_supp_name.setFocusable(false);
						//edt_inward_supp_name.setFocusableInTouchMode(false);
						edt_inward_invoice_no.requestFocus();
						
					}
					
				}

				@Override
				public void onNothingSelected(AdapterView<?> arg0) 
				{
					// TODO Auto-generated method stub
					
				}
		    	 
		    	 
			});
		     
		     
		     
		     // PO type Spinner Seton
		     spn_inward_po_type.setOnItemSelectedListener(new OnItemSelectedListener() 
		     {

				@Override
				public void onItemSelected(AdapterView<?> arg0, View arg1,
						int arg2, long arg3) 
				{
					// TODO Auto-generated method stub

					edt_inward_po_no.setText("");
					edt_inward_supp_name.setText("");
					edt_inward_mat_desc.setText("");

					if (spn_inward_po_type.getSelectedItem().toString().equals("Order") || spn_inward_po_type.getSelectedItem().toString().equals("Asset Transfer"))
					{
						edt_inward_supp_name.setEnabled(false);
						edt_inward_mat_desc.setEnabled(false);
					}
					else
					{
						edt_inward_supp_name.setEnabled(true);
						edt_inward_mat_desc.setEnabled(true);
					}

					if (spn_inward_po_type.getSelectedItem().toString().equals("Cash Purchase") || spn_inward_po_type.getSelectedItem().toString().equals("Other"))
					{
						edt_inward_supp_name.setEnabled(true);
						edt_inward_mat_desc.setEnabled(true);
					}

					if (spn_inward_po_type.getSelectedItem().toString().equals("Order"))
					{

						edt_inward_po_no.setText("");
						edt_inward_supp_name.setText("");
						edt_inward_mat_desc.setText("");
					//	return;
					}
					if (spn_inward_po_type.getSelectedItem().toString().equals("Other"))
					{

						edt_inward_po_no.setText("");
						edt_inward_supp_name.setText("");
						edt_inward_mat_desc.setText("");
						//return;
					}

					//if (spn_inward_po_type.getSelectedItem().toString().equals("Asset Transfer"))
					//{

						String strrtype ="ASS";
						if (spn_inward_po_type.getSelectedItem().toString().equals("Asset Transfer"))
						{
							strrtype="ASS";
						}
						else
						{
							strrtype="OTH";
						}

						List<Contact_PO> contacts = DB_SES.Get_All_PO_INWARD(str_prj_code,strrtype);
						int lst_size = contacts.size();

						String[] arr_po_no 		= new String[lst_size+1];
						String[] arr_supp_name 	= new String[lst_size+1];
						String[] arr_po_id 		= new String[lst_size+1];
						String[] arr_po_sup 	= new String[lst_size+1];
						String[] arr_mat_desc 	= new String[lst_size+1];
						String[] arr_SAP_DOC_NO = new String[lst_size+1];


						if (lst_size == 0)
						{
							//alert_error("No PO Details Found");
							Toast.makeText(getApplicationContext(), "No PO Found", Toast.LENGTH_LONG).show();
							edt_inward_po_no.setText("");
							edt_inward_supp_name.setText("");
							edt_inward_mat_desc.setText("");
							edt_inward_invoice_no.setText("");

							spn_inward_po_number.setEnabled(false);
							img_find_po.setEnabled(false);
							edt_inward_po_no.setEnabled(false);
							return;
						}
						else
						{
							spn_inward_po_number.setEnabled(true);
							img_find_po.setEnabled(true);
							edt_inward_po_no.setEnabled(true);

							int i = 1;

							arr_po_no[0] 		= "None";
							arr_supp_name[0] 	= "";
							arr_po_id[0] 		= "";
							arr_po_sup[0] 		= "None";
							arr_mat_desc[0]		= "";
							arr_SAP_DOC_NO[0]		= "";

							for (Contact_PO cn : contacts)
							{

								arr_po_no[i] 		= cn.get_XOPOPNUMBER();
								arr_supp_name[i] 	= cn.get_XPOSUPPNAME();
								arr_po_id[i] 		= cn.get_XPOPOID();
								arr_po_sup[i] 		= (cn.get_XOPOPNUMBER() + "  ( " + cn.get_XPOSUPPNAME() +  " )");
								arr_mat_desc[i]		= cn.get_XPOMATDESC();
								arr_SAP_DOC_NO[i]		= cn.get_XPODOCNO();
								i++;
							}

						}


						ARR_PO_NO 		=	arr_po_no;
						ARR_SUPP_NO 	= 	arr_supp_name;
						ARR_PO_ID 		= 	arr_po_id;
						ARR_PO_SUPP_NO  = 	arr_po_sup;
						ARR_MAT_DESC   	= 	arr_mat_desc;
						ARR_SAP_DOC_NO  = 	arr_SAP_DOC_NO;

						ArrayAdapter<String> spn_adp = new ArrayAdapter<String>(Inward.this,   android.R.layout.simple_spinner_item,ARR_PO_SUPP_NO);
						spn_adp.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // The drop down view

						spn_inward_po_number.setAdapter(spn_adp);

					//}


					Log.e("A2","A2");
					if (!spn_inward_po_type.getSelectedItem().toString().equals("Inter Site Transfer")) 
					{
						if (!spn_inward_po_type.getSelectedItem().toString().equals("Client Material")) 
						{
							edt_inward_supp_name.setText("");
							edt_inward_supp_name.requestFocus();
						}
					}
					
					
					
					if (spn_inward_po_type.getSelectedItem().toString().equals("Inter Site Transfer")) 
					{
						edt_inward_supp_name.setText("JMC");
						edt_inward_invoice_no.requestFocus();						
					}

				}

				@Override
				public void onNothingSelected(AdapterView<?> arg0) 
				{
					// TODO Auto-generated method stub
					
				}
			});
		     
		     //-------------------------
		     
		     // Close Inward & back to Menu
		     
		     btn_exit.setOnClickListener(new OnClickListener()
		     {
				
				@Override
				public void onClick(View v) {
					// TODO Auto-generated method stub
					
					 Global g = Global.getInstance();
				        g.setCurr_Prj_ID("");
				        g.setCurr_Prj_Name("");
				        
					DB_SES.close();
					finish();
					Intent i = new Intent(getApplicationContext(),
							Menu.class);
					startActivity(i);
					finish();

				}
			});
		   //---------------------------------------------------------

		     
		     edt_inward_po_no.setOnKeyListener(new OnKeyListener()
		     {
					
					public boolean onKey(View v, int keyCode, KeyEvent event) 
					{
						// TODO Auto-generated method stub
						
						switch (keyCode)
						{
						case KeyEvent.KEYCODE_ENTER:
							if (keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)
							{
								
								edt_inward_po_no.setText(edt_inward_po_no.getText().toString().toUpperCase());
								
								if (edt_inward_po_no.getText().toString().trim().equals("")) 
								{
									edt_inward_supp_name.setFocusable(true);
									edt_inward_supp_name.setFocusableInTouchMode(true);
									edt_inward_supp_name.requestFocus();
									break;
									
								}
								if (!validate_PO_NO("V"))
								{
									Log.e("A3","A3");
									edt_inward_mat_desc.setText("");
									edt_inward_supp_name.setText("");
									edt_inward_po_no.setText("");
									edt_inward_po_no.requestFocus();
									edt_inward_supp_name.setFocusable(true);
									
									alert_error("Invalid PO Number");
									
									break;
									
								}
								else
								{
									String strrtype ="ASS";
									if (spn_inward_po_type.getSelectedItem().toString().equals("Asset Transfer"))
									{
										strrtype="ASS";
									}
									else
									{
										strrtype="OTH";
									}

									List<Contact_PO> contacts = DB_SES.Get_All_PO_INWARD(str_prj_code,strrtype);
									int lst_size = contacts.size();

									String[] arr_po_no 		= new String[lst_size+1];
									String[] arr_supp_name 	= new String[lst_size+1];
									String[] arr_po_id 		= new String[lst_size+1];
									String[] arr_po_sup 	= new String[lst_size+1];
									String[] arr_mat_desc 	= new String[lst_size+1];
									String[] arr_SAP_DOC_NO = new String[lst_size+1];


									if (lst_size == 0)
									{
										//alert_error("No PO Details Found");
										Toast.makeText(getApplicationContext(), "No PO Found", Toast.LENGTH_LONG).show();

									}
									else
									{
										spn_inward_po_number.setEnabled(true);
										img_find_po.setEnabled(true);
										edt_inward_po_no.setEnabled(true);

										int i = 1;

										arr_po_no[0] 		= "None";
										arr_supp_name[0] 	= "";
										arr_po_id[0] 		= "";
										arr_po_sup[0] 		= "None";
										arr_mat_desc[0]		= "";
										arr_SAP_DOC_NO[0]		= "";

										for (Contact_PO cn : contacts)
										{

											arr_po_no[i] 		= cn.get_XOPOPNUMBER();
											arr_supp_name[i] 	= cn.get_XPOSUPPNAME();
											arr_po_id[i] 		= cn.get_XPOPOID();
											arr_po_sup[i] 		= (cn.get_XOPOPNUMBER() + "  ( " + cn.get_XPOSUPPNAME() +  " )");
											arr_mat_desc[i]		= cn.get_XPOMATDESC();
											arr_SAP_DOC_NO[i]		= cn.get_XPODOCNO();
											i++;
										}

									}


									ARR_PO_NO 		=	arr_po_no;
									ARR_SUPP_NO 	= 	arr_supp_name;
									ARR_PO_ID 		= 	arr_po_id;
									ARR_PO_SUPP_NO  = 	arr_po_sup;
									ARR_MAT_DESC   	= 	arr_mat_desc;
									ARR_SAP_DOC_NO  = 	arr_SAP_DOC_NO;
									
									for (int i = 0; i < ARR_PO_NO.length; i++) 
									{
										if (edt_inward_po_no.getText().toString().equals(ARR_PO_NO[i].toString()))
										{
											edt_inward_po_no.setText(ARR_PO_NO[i]);
											//edt_inward_po_no.setSelection(edt_inward_po_no.getText().length());
											
											// SUPP
											Log.e("A4","A4");
											edt_inward_supp_name.setText(ARR_SUPP_NO[i]);
											//edt_inward_supp_name.setFocusable(true);
											
											//MAT DESC
											edt_inward_mat_desc.setText(ARR_MAT_DESC[i]);
											//edt_inward_mat_desc.setEnabled(true);

											if (spn_inward_po_type.getSelectedItem().toString().equals("Order") || spn_inward_po_type.getSelectedItem().toString().equals("Asset Transfer"))
											{
												edt_inward_supp_name.setEnabled(false);
												edt_inward_mat_desc.setEnabled(false);
											}
											else
											{
												edt_inward_supp_name.setEnabled(true);
												edt_inward_mat_desc.setEnabled(true);
											}

											//edt_inward_supp_name.setFocusable(false);
											//edt_inward_supp_name.setFocusableInTouchMode(false);
											edt_inward_invoice_no.requestFocus();
																				
										}
									}
									
									edt_inward_supp_name.setFocusable(true);
									edt_inward_invoice_no.requestFocus();

									if (edt_inward_supp_name.getText().toString().trim().equals("") &&
											edt_inward_consignment.getText().toString().trim().equals("") &&
											edt_inward_mat_desc.getText().toString().trim().equals("")
									)
									{
										edt_inward_supp_name.requestFocus();
									}
								}
							}
							break;

						default:
							break;
						}
						
						
						return false;
					}
				});
		     
		     
		     
		     edt_inward_invoice_no.setOnKeyListener(new OnKeyListener()
		     {
					
					public boolean onKey(View v, int keyCode, KeyEvent event) 
					{
						// TODO Auto-generated method stub
						switch (keyCode)
						{
						case KeyEvent.KEYCODE_ENTER:
							if (keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)
							{
								edt_inward_vehicle_no.requestFocus();								
							}
						}
						return false;
					}
		     });
		    
		     
		     edt_inward_supp_name.setOnKeyListener(new OnKeyListener()
		     {
					
					public boolean onKey(View v, int keyCode, KeyEvent event) 
					{
						// TODO Auto-generated method stub
						switch (keyCode)
						{
						case KeyEvent.KEYCODE_ENTER:
							if (keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)
							{
								edt_inward_consignment.requestFocus();
							}
						}
						return false;
					}
		     });

		 edt_inward_consignment.setOnKeyListener(new OnKeyListener()
		 {

			 public boolean onKey(View v, int keyCode, KeyEvent event)
			 {
				 // TODO Auto-generated method stub
				 switch (keyCode)
				 {
					 case KeyEvent.KEYCODE_ENTER:
						 if (keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)
						 {
							 edt_inward_mat_desc.requestFocus();
						 }
				 }
				 return false;
			 }
		 });

		 edt_inward_mat_desc.setOnKeyListener(new OnKeyListener()
		 {

			 public boolean onKey(View v, int keyCode, KeyEvent event)
			 {
				 // TODO Auto-generated method stub
				 switch (keyCode)
				 {
					 case KeyEvent.KEYCODE_ENTER:
						 if (keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)
						 {
							// edt_inward_invoice_no.requestFocus();
						 }
				 }
				 return false;
			 }
		 });



		 edt_inward_vehicle_no.setOnKeyListener(new OnKeyListener()
		     {
					
					public boolean onKey(View v, int keyCode, KeyEvent event) 
					{
						// TODO Auto-generated method stub
						switch (keyCode)
						{
						case KeyEvent.KEYCODE_ENTER:
							if (keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)
							{
								edt_inward_driver_name.requestFocus();								
							}
						}
						return false;
					}
		     });
		     
		     
		     
		     edt_inward_driver_name.setOnKeyListener(new OnKeyListener()
		     {
					
					public boolean onKey(View v, int keyCode, KeyEvent event) 
					{
						// TODO Auto-generated method stub
						switch (keyCode)
						{
						case KeyEvent.KEYCODE_ENTER:
							if (keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)
							{
								 // For Closing Soft Keypad
								 InputMethodManager imm = (InputMethodManager)Inward.this.getSystemService(Service.INPUT_METHOD_SERVICE);
								 imm.hideSoftInputFromWindow(edt_inward_driver_name.getWindowToken(), 0); 
								 
							}
						}
						return false;
					}
		     });
		     
		    // Check PO No empty or Not
		     edt_inward_po_no.addTextChangedListener(new TextWatcher() 
		     {
				 
				   public void afterTextChanged(Editable s) 
				   {
						
				   }
				 
				   public void beforeTextChanged(CharSequence s, int start,
				     int count, int after) 
				   {
					   
				   }
				 
				   public void onTextChanged(CharSequence s, int start,
				     int before, int count) 
				   {
					   
					   
				   if (edt_inward_po_no.getText().toString().trim().equals(""))
				   {
					   
					   //spn_inward_po_type.setEnabled(true);
					   //spn_inward_po_type.setVisibility(View.VISIBLE);
					   //btn_Items.setVisibility(View.VISIBLE);
					   if(str_prj_IsAllow.equals("true"))
				     	{				     		
				     		spn_inward_po_type.setEnabled(true);
				     		btn_Items.setEnabled(true);
				     	}
				     	else
				     	{				     		
				     		spn_inward_po_type.setEnabled(false);	
				     		btn_Items.setEnabled(false);				     		
				     	}
				     	
					   
					   //Arr_Selected_Items = null;
					   //ARR_SEL_ITM_MANUALLY = null;
					  
					   edt_inward_mat_desc.setText("");
					   //edt_inward_mat_desc.setFocusable(false);
					   //edt_inward_mat_desc.setEnabled(false);
					   
					   edt_inward_supp_name.setText("");					  
					   edt_inward_supp_name.setFocusable(true);
					   edt_inward_supp_name.setFocusableInTouchMode(true);
					   //edt_inward_supp_name.requestFocus();
					   
				   }
				   else
				   {
					   //spn_inward_po_type.setEnabled(false);
					   //spn_inward_po_type.setVisibility(View.GONE);
					   //btn_Items.setVisibility(View.GONE);
					   
					   //edt_inward_mat_desc.setEnabled(false);
					   if(str_prj_IsAllow.equals("true"))
				     	{				     		
				     		spn_inward_po_type.setEnabled(true);
				     		btn_Items.setEnabled(true);
				     	}
				     	else
				     	{				     		
				     		spn_inward_po_type.setEnabled(false);	
				     		btn_Items.setEnabled(false);				     		
				     	}
				     	
					   
				   }
				   
				   }
				  });
		     
	        
		     
		     btn_Items.setOnClickListener(new OnClickListener() 
		     {				
				@Override
				public void onClick(View v) 
				{
					try {

					} catch (Exception e) {
						// TODO: handle exception
					}
					
					
					edt_inward_po_no.setText("");
					Select_Items_Without_PO_Dialog();
					
					/*
					//TASHU
					if (!edt_inward_po_no.getText().toString().trim().equals("")) 
					{
						Get_Items_By_PO();
						
						if(isNetworkConnected())
						{
							Get_Items_By_PO();
						}
						else
						{
							alert_error("Internet Connection Required to Fetch PO Items");
						}
					}
					else
					{
						Select_Items_Without_PO_Dialog();						
					}*/					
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
						scan_click=false;
						img1_click = true;
						File file = new File( _path );
				    	Uri outputFileUri = Uri.fromFile( file );
				    	
					     Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
					     cameraIntent.putExtra( MediaStore.EXTRA_OUTPUT, outputFileUri );
				         startActivityForResult(cameraIntent, CAMERA_REQUEST);
					} catch (Exception e) 
					{
						// TODO: handle exception
						Toast.makeText (getApplicationContext(), "Camera Not Available" , Toast.LENGTH_LONG).show ();
					}
				     
				}
			});
	        
	        
	        img2.setOnClickListener(new OnClickListener() 
	    	 {
				
				@Override
				public void onClick(View v) 
				{
					// TODO Auto-generated method stub
					try 
					{
						scan_click=false;
						img2_click = true;
						
						File file = new File( _path2 );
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
	        
	        
	        img3.setOnClickListener(new OnClickListener() 
	    	 {
				
				@Override
				public void onClick(View v) 
				{
					// TODO Auto-generated method stub
					try 
					{
						scan_click=false;
						img3_click = true;
						
						File file = new File( _path3 );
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
	            	Inward_Send_Save();	            	
	            }
	        });


		 edt_inward_po_no.requestFocus();//20072020

	     	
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
	            	 
	            	 // change to reduce image
	            	 //Bitmap bm_new = ShrinkBitmap(_path,533,400);
	            	 //photo =  bm_new;
	            	//-----------------------
	            	 
	            	 
	            	 
	            	 img1.setImageBitmap(bm);
	            	 
	            	 
	            	// img1.setImageBitmap(photo);
	             }
	             else if (img2_click)
	             {
	            	 
	            	 
	            	 BitmapFactory.Options options = new BitmapFactory.Options();
	            	 options.inSampleSize  = 2;
	            	 
	            	 //photo2 =  BitmapFactory.decodeFile( _path2);
	            	// photo2 =  BitmapFactory.decodeFile( _path2,options);
	            	 photo2 =   ShrinkBitmap(_path2, 400,300);
	            	 
	            	 Bitmap bm = ShrinkBitmap(_path2, 200,200);
	            	 
	            	 // change to reduce image
	            	 
	            	 //Bitmap bm_new = ShrinkBitmap(_path2,533,400);
	            	 //photo2 =  bm_new;
	            	 
	            	 //----------------
	            	 
	            	 
	            	 img2.setImageBitmap(bm);
	             }
	             else if (img3_click)
	             {
	            	 
	            	 
	            	 BitmapFactory.Options options = new BitmapFactory.Options();
	            	 options.inSampleSize  = 2;
	            	 
	            	 //photo2 =  BitmapFactory.decodeFile( _path2);
	            	// photo2 =  BitmapFactory.decodeFile( _path2,options);
	            	 photo3 =   ShrinkBitmap(_path3, 400,300);
	            	 
	            	 Bitmap bm = ShrinkBitmap(_path3, 200,200);
	            	 
	            	 // change to reduce image
	            	 
	            	 //Bitmap bm_new = ShrinkBitmap(_path2,533,400);
	            	 //photo2 =  bm_new;
	            	 
	            	 //----------------
	            	 
	            	 img3.setImageBitmap(bm);
	             }
	             else if (scan_click) 
	 			{
	 				if (requestCode == 0 && resultCode == -1) 
	 				{
	 					String contents = data.getStringExtra("SCAN_RESULT");
	 					Toast.makeText(getApplicationContext(),
	 							"QR data " + contents, Toast.LENGTH_LONG).show();
	 					
	 					ProcessBarcode(contents);
	 				}
	 			}
	             
	             
	             try {
	            	 this.getContentResolver().delete(data.getData(), null, null);	
	            	 DeleteLastFromDCIM();
				} catch (Exception e) {
					// TODO: handle exception
				}
	             
	            
	             
	            saveAsJpg();
	        }  
	    } 
	 
	  public void saveAsJpg ()
	    {
	        try 
	        {
				
	
	         if (img1_click)
	         {
	        	 Bitmap bm = photo;
	        	 img1_click = false;
		         ByteArrayOutputStream out = new ByteArrayOutputStream(); 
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
		          bm.compress(Bitmap.CompressFormat.JPEG,30, out);
		          byte[] imagebyte = out.toByteArray(); 
			      String strBase64 = Base64_ak.encodeBytes(imagebyte);
			      img_byt2 = strBase64;			      
	         }
	         
	         if (img3_click)
	         {
	        	  Bitmap bm = photo3;
		          img3_click = false;
		          ByteArrayOutputStream out = new ByteArrayOutputStream();     			      
		          bm.compress(Bitmap.CompressFormat.JPEG,30, out);
		          byte[] imagebyte = out.toByteArray(); 
			      String strBase64 = Base64_ak.encodeBytes(imagebyte);
			      img_byt3 = strBase64;			      
	         }
	         
	         img1_click = false;
		        img2_click = false;
		        img3_click = false;
		        scan_click = false;
	         
	        } catch (Exception e) 
	        {}
	      
	    }
	  
	  
	  private void ProcessBarcode(String str_barcode)
		{
			String strPrj,strSAPCode,strPONO="";
			
			if(str_barcode.length() == 18)
			{
				strPrj = str_barcode.substring(0, Math.min(str_barcode.length(), 4));
				Log.e("strPrj",""+strPrj);
				strSAPCode = str_barcode.substring(4, Math.min(str_barcode.length(), 8));
				Log.e("strSAPCode",""+strSAPCode);
				strPONO = str_barcode.substring(8, Math.min(str_barcode.length(), 18));
				Log.e("strPONO",""+strPONO);
				
				//public List<Contact_PO> Get_All_PO_ForQR(String prj_code,String str_SAP_Code,String str_PO_No)
				int kkk=0;
				for (int i = 0; i < ARR_PO_NO.length; i++)
				{
					if (strPONO.equals(ARR_PO_NO[i].toString()))
					{
						kkk++;
						edt_inward_po_no.setText(ARR_PO_NO[i]);
						//edt_inward_po_no.setSelection(edt_inward_po_no.getText().length());

						// SUPP
						Log.e("A4","A4");
						edt_inward_supp_name.setText(ARR_SUPP_NO[i]);
						//edt_inward_supp_name.setFocusable(true);

						//MAT DESC
						edt_inward_mat_desc.setText(ARR_MAT_DESC[i]);
						//edt_inward_mat_desc.setEnabled(true);

						if (spn_inward_po_type.getSelectedItem().toString().equals("Order") || spn_inward_po_type.getSelectedItem().toString().equals("Asset Transfer"))
						{
							edt_inward_supp_name.setEnabled(false);
							edt_inward_mat_desc.setEnabled(false);
						}
						else
						{
							edt_inward_supp_name.setEnabled(true);
							edt_inward_mat_desc.setEnabled(true);
						}

						//edt_inward_supp_name.setFocusable(false);
						//edt_inward_supp_name.setFocusableInTouchMode(false);
						edt_inward_invoice_no.requestFocus();
						return;
					}
				}


				if(kkk==0)
				{
					alert_error("PO Details Not Found");
					return;
				}
				List<Contact_PO> contacts = DB_SES
						.Get_All_PO_ForQR(str_prj_code,strSAPCode,strPONO,"I");
				
				int lst_size = contacts.size();

				if (lst_size == 0) 
				{
					// alert_error("No PO Details Found");
					alert_error("PO Details Not Found");
					//Toast.makeText(getApplicationContext(), "PO Details Not Found",Toast.LENGTH_LONG).show();

					//spn_inward_po_number.setEnabled(false);
					//img_find_po.setEnabled(false);
					//edt_inward_po_no.setEnabled(false);
					return;
				} 
				else 
				{
					spn_inward_po_number.setEnabled(true);
					img_find_po.setEnabled(true);
					edt_inward_po_no.setEnabled(true);

					int i = 0;
					for (Contact_PO cn : contacts) 
					{
						edt_inward_po_no.setText(cn.get_XOPOPNUMBER());
						edt_inward_mat_desc.setText(cn.get_XPOMATDESC());
						edt_inward_supp_name.setText(cn.get_XPOSUPPNAME());
						
						break;

					}

				}
			}
			else
			{
				alert_error("Invalid Barcode");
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
							Devicemenu.class);
					startActivity(i);
	            }
	        });
	        alertbox.show();
			
		}
	    

	    

	    public void alert_error_data_save(String err_str) 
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
	            
	        alertbox.setButton("Ok", new DialogInterface.OnClickListener() 
	        {
	            public void onClick(DialogInterface arg0, int arg1) 
	            {
	            	DB_SES.close();
	            	    
					finish();
	            	Intent i = new Intent(getApplicationContext(),
							Inward.class);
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
	    

		public void  get_PO_Data()
		{
						progDailog = ProgressDialog.show(Inward.this, "Wait", "Loading Details");
			 
			 
						new Thread() {
						public void run() {
						try{
						

						sleep(1000);
						} catch (Exception e) 
						{ 
							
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

					String strrtype ="";
					if (spn_inward_po_type.getSelectedItem().toString().equals("Asset Transfer"))
					{
						strrtype="ASS";
					}
					else
					{
						strrtype="OTH";
					}

					List<Contact_PO> contacts = DB_SES.Get_All_PO_INWARD(str_prj_code,strrtype);
					int lst_size = contacts.size();
					
					String[] arr_po_no 		= new String[lst_size+1];
					String[] arr_supp_name 	= new String[lst_size+1];
					String[] arr_po_id 		= new String[lst_size+1];
					String[] arr_po_sup 	= new String[lst_size+1];
					String[] arr_mat_desc 	= new String[lst_size+1];
					String[] arr_SAP_DOC_NO = new String[lst_size+1];
					
										
					if (lst_size == 0)
					{
						//alert_error("No PO Details Found");
						Toast.makeText(getApplicationContext(), "No PO Details Found", Toast.LENGTH_LONG).show();
						spn_inward_po_number.setEnabled(false);
						img_find_po.setEnabled(false);
						edt_inward_po_no.setEnabled(false);
						return;
					}
					else 
					{
						spn_inward_po_number.setEnabled(true);
						img_find_po.setEnabled(true);				
						edt_inward_po_no.setEnabled(true);

						int i = 1;

						arr_po_no[0] 		= "None";
						arr_supp_name[0] 	= "";
						arr_po_id[0] 		= "";
						arr_po_sup[0] 		= "None";
						arr_mat_desc[0]		= "";
						arr_SAP_DOC_NO[0]		= "";

						for (Contact_PO cn : contacts) 
				 		 {
				 	        
				 			arr_po_no[i] 		= cn.get_XOPOPNUMBER();
				 			arr_supp_name[i] 	= cn.get_XPOSUPPNAME();
				 			arr_po_id[i] 		= cn.get_XPOPOID();				 			
				 			arr_po_sup[i] 		= (cn.get_XOPOPNUMBER() + "  ( " + cn.get_XPOSUPPNAME() +  " )");
				 			arr_mat_desc[i]		= cn.get_XPOMATDESC();
				 			arr_SAP_DOC_NO[i]		= cn.get_XPODOCNO();
				 			i++;
				 	      }
				
					}
					
					
					ARR_PO_NO 		=	arr_po_no;
					ARR_SUPP_NO 	= 	arr_supp_name;
					ARR_PO_ID 		= 	arr_po_id;
					ARR_PO_SUPP_NO  = 	arr_po_sup;
					ARR_MAT_DESC   	= 	arr_mat_desc;
					ARR_SAP_DOC_NO  = 	arr_SAP_DOC_NO;

			  		ArrayAdapter<String> spn_adp = new ArrayAdapter<String>(Inward.this,   android.R.layout.simple_spinner_item,ARR_PO_SUPP_NO);
			  		spn_adp.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // The drop down view
				     
				    spn_inward_po_number.setAdapter(spn_adp);
				    
				    try 
				    {
				    	if(ARR_PO_NO.length > 0)
				    	{		
				    		Log.e("A5","A5");
				    		// PO				    		
							edt_inward_po_no.setText(ARR_PO_NO[0]);
							edt_inward_po_no.setSelection(edt_inward_po_no.getText().length());
							
							// SUPP
							edt_inward_supp_name.setText(ARR_SUPP_NO[0]);
							//edt_inward_supp_name.setFocusable(true);
							
							//MAT DESC
							edt_inward_mat_desc.setText(ARR_MAT_DESC[0]);
							//edt_inward_mat_desc.setEnabled(true);

							if (spn_inward_po_type.getSelectedItem().toString().equals("Order") || spn_inward_po_type.getSelectedItem().toString().equals("Asset Transfer"))
							{
								edt_inward_supp_name.setEnabled(false);
								edt_inward_mat_desc.setEnabled(false);
							}
							else
							{
								edt_inward_supp_name.setEnabled(true);
								edt_inward_mat_desc.setEnabled(true);
							}

								if(ARR_PO_NO.length == 1)
								{
									edt_inward_po_no.setText(ARR_PO_NO[0]);
									edt_inward_po_no.setSelection(edt_inward_po_no.getText().length());

									// SUPP
									edt_inward_supp_name.setText(ARR_SUPP_NO[0]);
									//edt_inward_supp_name.setFocusable(true);

									//MAT DESC
									edt_inward_mat_desc.setText(ARR_MAT_DESC[0]);
									edt_inward_mat_desc.setEnabled(true);

									if (spn_inward_po_type.getSelectedItem().toString().equals("Order") || spn_inward_po_type.getSelectedItem().toString().equals("Asset Transfer"))
									{
										edt_inward_supp_name.setEnabled(false);
										edt_inward_mat_desc.setEnabled(false);
									}
									else
									{
										edt_inward_supp_name.setEnabled(true);
										edt_inward_mat_desc.setEnabled(true);
									}

									if (spn_inward_po_type.getSelectedItem().toString().equals("Cash Purchase") || spn_inward_po_type.getSelectedItem().toString().equals("Other"))
									{
										edt_inward_supp_name.setEnabled(true);
										edt_inward_mat_desc.setEnabled(true);
									}

									//edt_inward_supp_name.setFocusable(false);
									//edt_inward_supp_name.setFocusableInTouchMode(false);
									edt_inward_invoice_no.requestFocus();
								}
						}
					} 
				    catch (Exception e) 
				    {
						// TODO: handle exception
					}
				    	
		        	/*int tot_inward 		= DB_SES.Max_INWARD_Last_Number();
		        	int int_inwd_local 	= 0;
		 	        
		 	        if (tot_inward == 0) 
		 	        {
		 	        	int_inwd_local = 1;
		 	        	
					}
		 	        else
		 	        {
		 	        	int tot_i 		= tot_inward;
				        tot_i	 		= tot_i + 1;
				        int_inwd_local 	= tot_i;	
		 	        }
		        	
					edt_inward_i_no.setText("" +int_inwd_local);*/
				    
				    edt_inward_mat_desc.setText("");
				    edt_inward_supp_name.setText("");
				    edt_inward_po_no.setText("");
					edt_inward_consignment.setText("");

				}
				};
				
				
				public boolean  validate_PO_NO(String STROP)
				{						
					if (!STROP.equals("S")) 
					{
						//Arr_Selected_Items = null;
						//ARR_SEL_ITM_MANUALLY = null;
					}

				/*	if (spn_inward_po_type.getSelectedItem().toString().equals("Cash Purchase") || spn_inward_po_type.getSelectedItem().toString().equals("Other"))
					{
						return true;
					}*/
					
					Boolean chk = false;
					if (edt_inward_po_no.getText().toString().equals(""))
					{
							chk = true;
							return true;
					}
					else
					{
						try {
						
						if (ARR_PO_NO == null || ARR_PO_NO.length == 0)
						{
							//alert_error("Sync PO First");
							chk = false;								
							return false;
						}
						else
						{						
							try
							{
								boolean bl_chk = false;
								for (int i = 0; i < ARR_PO_NO.length; i++) 
								{
									if (edt_inward_po_no.getText().toString().equals(ARR_PO_NO[i].toString())   )
									{
										bl_chk = true;
										chk = true;
									}
								}
							
								if (!bl_chk)
								{
								//	alert_error("Invalid PO Number");
									
									chk = false;
									return false;								
								}
							}
							catch (Exception e)
							{
								chk = false;
								return false;
							}							
						}
						
						} catch (Exception e) 
						{
							chk = false;
							return false; 
						}
					}
					return chk;
				}
				
				
				
				public void Select_Project() 
				{
					// Take Project Name Header
					List<Contact_Prj> contacts = DB_SES.Get_All_prj();
					int i = 0;
					 final String[] prj_name = new String[contacts.size()];
					 final String[] prj_id = new String[contacts.size()];
					 final String[] prj_code = new String[contacts.size()];
					 final String[] prj_IsAllowOth = new String[contacts.size()];

					final String[] prj_TimeBound = new String[contacts.size()];
					final String[] prj_TimeLimit = new String[contacts.size()];
					 
		   		 	for (Contact_Prj cn : contacts) 
		   		 	{
			   			 prj_id[i] = cn.get_P_PRJ_ID();
			   			 prj_code[i] = cn.get_P_PRJ_CODE();
			   			 prj_name[i] = cn.get_P_PRJ_NAME();
			   			 prj_IsAllowOth[i] = cn.get_P_PRJ_IsAllowOther();

						prj_TimeBound[i] = cn.get_P_PRJ_TIMEBOUND();
						prj_TimeLimit[i] = cn.get_P_PRJ_TIMEMINUTES();

			   			 Log.e("prj_IsAllowOth",""+prj_IsAllowOth[i]);
			   			 i++;
		   	        }
		   		    
			        int prj_len = prj_name.length;
			        
			        if (prj_len == 1) 
			        {
			        
					        g = Global.getInstance();
					        g.setCurr_Prj_ID(prj_id[0]);
					        g.setCurr_Prj_Name(prj_name[0]);
					        g.setCurr_Prj_Code(prj_code[0]);
					        g.setCurr_Prj_IsAllowOth(prj_IsAllowOth[0]);

							g.set_Curr_Prj_TimeBound(prj_TimeBound[0]);
							g.set_Curr_Prj_TimeLimit(prj_TimeLimit[0]);

							Log.e("prj_TimeBound",""+prj_TimeBound[0]);
							Log.e("prj_TimeLimit",""+prj_TimeLimit[0]);
					        
					        str_prj_id = prj_id[0];
					        
					        str_prj_id 		= prj_id[0];
					        str_prj_code	= prj_code[0];
					        str_prj_name	= prj_name[0];
					        str_prj_IsAllow= prj_IsAllowOth[0];

							str_prj_TimeBound= prj_TimeBound[0];
							str_prj_TimeLimit= prj_TimeLimit[0];
					        
						     // Get PO NUMBER ONLINE		     
						     	get_PO_Data();
						     //---------------------------------------------------------

					        txt_hdr.setText("Inward Entry for: " + prj_code[0]);
					        return;
					}
			        
					  
					final AlertDialog.Builder singlechoicedialog = new AlertDialog.Builder(this);
					singlechoicedialog.setTitle("Select Project");
					singlechoicedialog.setSingleChoiceItems(prj_name, -1,
					new DialogInterface.OnClickListener() 
					{
					 public void onClick(DialogInterface dialog, int item) 
					 {
					 postion = item;
					 Log.e("postion",""+postion);
					 // get selected value
					 String value = prj_name[item].toString();
					    
				        g = Global.getInstance();
				        g.setCurr_Prj_ID(prj_id[postion]);
				        g.setCurr_Prj_Name(prj_name[postion]);
				        g.setCurr_Prj_Code(prj_code[postion]);
				        g.setCurr_Prj_IsAllowOth(prj_IsAllowOth[postion]);

						g.set_Curr_Prj_TimeBound(prj_TimeBound[postion]);
						g.set_Curr_Prj_TimeLimit(prj_TimeLimit[postion]);

				        str_prj_id = prj_id[postion];	
				        
				        str_prj_id 		= prj_id[postion];
				        str_prj_code	= prj_code[postion];
				        str_prj_name	= prj_name[postion];
				        str_prj_IsAllow = prj_IsAllowOth[postion];
						str_prj_TimeBound= prj_TimeBound[postion];
						str_prj_TimeLimit= prj_TimeLimit[postion];
				        
				        Log.e("prj_IsAllowOth",""+prj_IsAllowOth[postion]);
				        Log.e("str_prj_IsAllow",""+str_prj_IsAllow);

						Log.e("prj_TimeBound",""+prj_TimeBound[postion]);
						Log.e("prj_TimeLimit",""+prj_TimeLimit[postion]);
				        
				        // Get PO NUMBER ONLINE
				     	get_PO_Data();
				     	//---------------------------------------------------------
				     	
				     	int tot_inward 		= DB_SES.Max_INWARD_Last_Number();
			        	int int_inwd_local 	= 0;
			 	        
			 	        if (tot_inward == 0) 
			 	        {
			 	        	int_inwd_local = 1;			 	        	
						}
			 	        else
			 	        {
			 	        	int tot_i 		= tot_inward;
					        tot_i	 		= tot_i + 1;
					        int_inwd_local 	= tot_i;	
			 	        }
			        	
					        edt_inward_i_no.setText("" +int_inwd_local);
					        
				     	if(edt_inward_i_no.getText().toString().equals(""))
				     	{
				     		edt_inward_i_no.setText("1");						     		
				     	
				     	}
				     	
				     	  if(str_prj_IsAllow.equals("true"))
					     	{				   				
				     		  	spn_inward_po_type.setVisibility(View.VISIBLE);
					     		btn_Items.setVisibility(View.VISIBLE);
					     		
					     		spn_inward_po_type.setEnabled(true);
					     		btn_Items.setEnabled(true);
					     	}
					     	else
					     	{				     		
					     		spn_inward_po_type.setVisibility(View.GONE);
					     		btn_Items.setVisibility(View.GONE);
					     		
					     		spn_inward_po_type.setEnabled(false);	
					     		btn_Items.setEnabled(false);				     		
					     	}
				     	
				        txt_hdr.setText("Inward Entry for : " + prj_code[postion]);
				        
					 dialog.cancel();
					 }
					});
					AlertDialog alert_dialog = singlechoicedialog.create();
					alert_dialog.show();

					// set defult select value
					alert_dialog.getListView().setItemChecked(postion, true);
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
				
				 
					public void  Get_Items_By_PO()
					{
									progDailog = ProgressDialog.show(Inward.this, "Wait", "Getting PO Items");
									new Thread() 
									{
									public void run() 
									{
									try
									{
									sleep(1000);
									} catch (Exception e) 
									{ 
										alert_error("Getting Details Failed");
									}
									handler_poitm.sendEmptyMessage(0);
									progDailog.dismiss(); }
									}.start();

					}
					
					 private Handler handler_poitm = new Handler() 
					 {
							@Override
							public void handleMessage(Message msg) 
							{
								
								Log.e("str_IMEI",str_IMEI);
								Log.e("Inward",edt_inward_po_no.getText().toString());
								
								/////////////////////////////////////////////////////								
								int PO_ID_POS = -1;
			            		String PO_ID ="";
			            		
			            		if (!edt_inward_po_no.getText().toString().equals(""))
			            		{
			            			for (int j = 0; j < ARR_PO_NO.length; j++) 
				            		{
										if (edt_inward_po_no.getText().toString().equals(ARR_PO_NO[j].toString()))
										{
											PO_ID_POS = j;
										}
									}				            		
				            		if (PO_ID_POS == -1 )
				            		{
				            			PO_ID = "0";
									}
				            		else
				            		{
				            			PO_ID = ARR_PO_ID[PO_ID_POS].toString();
				            		}
			            		}
								List<Contact_POITM> contacts = DB_SES.Get_PO_Items_By_IMEI_PO(str_IMEI, PO_ID); //All_PO(str_prj_code);      
								int lst_size = contacts.size();
								
								ARR_PO_ITM_ID 	= new String[lst_size];
								ARR_PO_ITM_DESC 	= new String[lst_size];
								
								if (lst_size == 0)
								{
									alert_error("PO Items Not Found for this PO");
									return;
								}
								else 
								{
									int i = 0;
									for (Contact_POITM cn : contacts) 
							 		 {							 	        
										ARR_PO_ITM_ID[i] = cn.get_XPODITMID();
							    		ARR_PO_ITM_DESC[i] = cn.get_XPODITMDESC();							    		
							 			i++;
							 	      }
							
								}
								////////////////////////////////////////////
								
					    		
					    		try {
									
	
					    		//Log.e("ARR_PO_ITM_ID.length",""+ARR_PO_ITM_ID.length);
					    		
					    		if(ARR_PO_ITM_ID.length > 0)
								{
									ARR_PO_ITM_VALUE = new String[ARR_PO_ITM_ID.length];
									
									for (int i = 0; i < ARR_PO_ITM_ID.length; i++) 
									{
										ARR_PO_ITM_VALUE[i] = ARR_PO_ITM_ID[i].toString() + "-" + ARR_PO_ITM_DESC[i].toString();   
									}
									
									Select_Items_by_PO_Dialog();
								}
								} catch (Exception e) {
									Toast.makeText(getApplicationContext(), "No Items Found", Toast.LENGTH_SHORT).show();
								}
					    		
							}
					 };

							

					public void  Inward_Send_Save()
					{
									progDailog = ProgressDialog.show(Inward.this, "Wait", "Saving Data");
									new Thread() 
									{
									public void run() 
									{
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

								Save_inward();							    		 
							    	
							}
					 };
				
					 
					 public void Save_inward() 
					 {
						 try {
							 Log.e("Save_inward","Save_inward");

							 if(!validate_vehicle_no())
							 {
							 	return;
							 }

								if(!str_prj_IsAllow.equals("true"))
						     	{		
									if (edt_inward_po_no.getText().toString().trim().equals(""))
									{
										alert_error("Please select atleast one PO");
					            	 return;
									}
						     	}
								
							 Log.e("ARR_SEL_ITM_MAN.length",""+ARR_SEL_ITM_MAN.length);
							 
							 ARR_SEL_ITM_MANUALLY = ARR_SEL_ITM_MAN;
							 
						 
							 
							 if (edt_inward_po_no.getText().toString().trim().equals("") && ARR_SEL_ITM_MANUALLY.length > 0)
							 {
								bln_POwise_Itm = false;
							 }
							 else
							 {
								 bln_POwise_Itm = true;
							 }
							 /*else if ((!edt_inward_po_no.getText().toString().trim().equals("")) && Arr_Selected_Items.size() > 0)
							 {
								 bln_POwise_Itm = true;
							 }*/
							 
							 if(!bln_POwise_Itm && ARR_SEL_ITM_MAN.length == 0)
							 {
								 
								 alert_error("Please Add atleast One Item I");
				            	 return;
							 }
							 /*if(!bln_POwise_Itm && Arr_Selected_Items.size() == 0)
							 {
								 alert_error("Please Add atleast One Item II");
				            	 return;
								 
							 }*/
							 /*if (edt_inward_po_no.getText().toString().trim().equals("") && ARR_SEL_ITM_MANUALLY.length == 0)
							 {
								 alert_error("Please Add atleast One Item I");
				            	 return;
							 }
							 else if ((!edt_inward_po_no.getText().toString().trim().equals("")) && Arr_Selected_Items.size() == 0)
							 {
								 alert_error("Please Add atleast One Item II");
				            	 return;
							 }*/
						} catch (Exception e) 
						{
							// TODO: handle exception

						}
						 
						
						 //tashu
						/* try 
						 {
							 if (edt_inward_po_no.getText().toString().trim().equals(""))
								{
									 if (edt_inward_po_no.getText().toString().trim().equals("") && ARR_SEL_ITM_MANUALLY.length > 0)
									 {
										bln_POwise_Itm = false;
									 }
									 else if ((!edt_inward_po_no.getText().toString().trim().equals("")) && Arr_Selected_Items.size() > 0)
									 {
										 bln_POwise_Itm = true;
									 }
								}
							 else
							 {
								 bln_POwise_Itm = true;								 
							 }
							 Log.e("2","2");
						 Log.e("ARR_SEL_ITM_ID_PO.length]",""+ARR_SEL_ITM_ID_PO.length);
						 Log.e("ARR_SEL_ITM_MANUALLY.length]",""+ARR_SEL_ITM_MANUALLY.length);
							 //Create Array To Send PO Item
							 if (bln_POwise_Itm) 		//PO Wise Item Selection
							 {
								 Arr_Sended_PO_ITM = new String[ARR_SEL_ITM_ID_PO.length];
								 
								 for (int i = 0; i < ARR_SEL_ITM_ID_PO.length; i++) 
								 {
									 Arr_Sended_PO_ITM[i] = ARR_SEL_ITM_ID_PO[i].toString();
								 }
							 } 
							 else 
							 {							// Manual Po Item by User
								 Arr_Sended_PO_ITM = new String[ARR_SEL_ITM_MANUALLY.length];
								 
								 for (int i = 0; i < ARR_SEL_ITM_MANUALLY.length; i++) 
								 {
									 Arr_Sended_PO_ITM[i] = ARR_SEL_ITM_MANUALLY[i].toString();
								 }
							 }
							 Log.e("3","3");
						 } 
						 catch (Exception e) 
						 {
							 Log.e("4","4"+e.toString());
							 if (!edt_inward_po_no.getText().toString().trim().equals(""))
								 	return;
							 
						 }*/
						 
						 Log.e("5","5");
						 
							//String serviceName = Context.TELEPHONY_SERVICE;
				            //TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
				            //str_IMEI = m_telephonyManager.getDeviceId();

						 	Global g = Global.getInstance();
						 	str_IMEI = g.getIMEI();
				            
				            
				            if (str_IMEI.equals("")) 
				            {
				            	 //serviceName = Context.TELEPHONY_SERVICE;
					             //m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
					             //str_IMEI = m_telephonyManager.getDeviceId();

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
							}
				            

			            	if (img_byt.equals("") && img_byt2.equals("") && img_byt3.equals(""))
			            	{
			            		alert_error("Capture Image First");
			            		return;
							}
			            	
			            	
			            	if (img_byt.equals("Null") && img_byt2.equals("Null") && img_byt3.equals("Null"))
			            	{
			            		alert_error("Capture Image First");
			            		return;
							}

						 if (img_byt.equals("") || img_byt2.equals(""))
						 {
							 alert_error("Capture Both Image");
							 return;
						 }

						 if (edt_inward_supp_name.getText().toString().trim().equals(""))
						 {
							 alert_error("Enter Supplier Name");
							 edt_inward_supp_name.requestFocus();
							 return;
						 }

						 if (edt_inward_mat_desc.getText().toString().trim().equals(""))
						 {
							 alert_error("Enter Material Description");
							 edt_inward_mat_desc.requestFocus();
							 return;
						 }
							
			            	
			            	if (edt_inward_invoice_no.getText().toString().trim().equals(""))
			            	{
			            		alert_error("Enter Invoice Number");
			            		edt_inward_invoice_no.requestFocus();	            		
			            		return;
							}
			            		            	
			            	
			            	String chk_po_no 		= edt_inward_po_no.getText().toString().trim();
			            	String str_supp_name  	= edt_inward_supp_name.getText().toString().trim();


			            	if (edt_inward_driver_name.getText().toString().trim().equals("")) 
			            	{
			            		alert_error("Enter Driver Name");
			            		return;
							}
			            	
			            	
//			            	if (chk_po_no.equals("") & str_supp_name.equals(""))
//			            	{
//			            		alert_error("Enter Supplier Name");
//			            		return;
//							}
			            	
			            	
			            	if (!validate_PO_NO("S")) 
		            		{
								alert_error("Invalid PO Number");
								return;
							}
			            	
			            	/*
			            	if (!chk_po_no.equals("")) 
			            	{
			            		edt_inward_supp_name.setText(ARR_SUPP_NO[spn_inward_po_number.getSelectedItemPosition()]);	
			            		str_supp_name = ARR_SUPP_NO[spn_inward_po_number.getSelectedItemPosition()].toString();
							}
							*/
			            	
			            	str_supp_name = str_supp_name.toUpperCase();
			            	  // Get Current Date
			    	        Calendar c = Calendar.getInstance();
			    	        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
			    	        String formattedDate = df.format(c.getTime());
			    	        edt_inward_i_date.setText(formattedDate);
			    	       //---------------------------------------------------------
			    	        
			    	        
			    	        // Get Current Time
			    	        Calendar c1 = Calendar.getInstance();
			    	        //SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
			    	        //SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			    	       // SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
						 SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
			    	        String formattedDate1 = df1.format(c1.getTime());
			    	        edt_inward_i_time.setText(formattedDate1);
			    	      
			    	       //---------------------------------------------------------
			    	        
			    	        
			            	saveAsJpg();
			            	

			            	g = Global.getInstance();
			            	
			            	
			            		String str_po_no = edt_inward_po_no.getText().toString();
			            		String str_po_type = "";
						 		str_po_type = arr_po_type_code[spn_inward_po_type.getSelectedItemPosition()];

			            	/*	if (edt_inward_po_no.getText().toString().equals(""))
			            		{
			            			//str_po_type = spn_inward_po_type.getSelectedItem().toString();
			            			str_po_type = arr_po_type_code[spn_inward_po_type.getSelectedItemPosition()];
								}
			            		else
			            		{
			            			str_po_type = " ";
			            		}*/
			            		
			            		int PO_ID_POS = -1;
			            		String PO_ID ="0";
			            		String SAP_DOC_No = "";
			            		
			            		if (!edt_inward_po_no.getText().toString().equals(""))
			            		{
			            			for (int j = 0; j < ARR_PO_NO.length; j++) 
				            		{
										if (edt_inward_po_no.getText().toString().equals(ARR_PO_NO[j].toString()))
										{
											PO_ID_POS = j;
										}
									}
				            		
				            		if (PO_ID_POS == -1 )
				            		{
				            			PO_ID = "0";
				            			str_po_no="0";
				            			SAP_DOC_No="0";
									}
				            		else
				            		{
				            			PO_ID = ARR_PO_ID[PO_ID_POS].toString();
				            			str_po_no= ARR_PO_NO[PO_ID_POS].toString();
				            			SAP_DOC_No= ARR_SAP_DOC_NO[PO_ID_POS].toString();
				            		}
								}
			            		else
			            		{
			            			PO_ID = "0";
			            			str_po_no="0";
			            			SAP_DOC_No="0";
			            		}
			            		
			            		if (str_po_no.equals("None"))
			            		{
									str_po_no="0";
								}

						 if (str_prj_id.equals(""))
						 {
							 alert_error("No Project Id Found to Save");
							 return;
						 }
			            		
			            		if (isNetworkConnected()) 
			            		{
			            			
			            			String img_1,img_2,img_3;
			            			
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
			            			
			            			if (img_byt3.equals("")) 
			            			{
			            				img_3	=	"NULL";
									}
			            			else
			            			{
			            				img_3	=	img_byt3;
			            			}

			            			if(PO_ID=="" || PO_ID==null)
									{
										PO_ID = "0";
									}

									Log.e("PO_ID",PO_ID.toString());
									Log.e("str_po_no",str_po_no.toString());
									Log.e("str_po_type",str_po_type.toString());

			            			
			            			//Arr_Sended_Inward    	= new String[15];
			            			Arr_Sended_Inward    	= new String[21];
					            	Arr_Sended_Inward[0] 	= Get_Random_Number();
					            	Arr_Sended_Inward[1] 	= str_IMEI;
					            	Arr_Sended_Inward[2] 	= edt_inward_i_no.getText().toString();
					            	Arr_Sended_Inward[3] 	= edt_inward_i_date.getText().toString();
					            	Arr_Sended_Inward[4] 	= edt_inward_i_time.getText().toString();
					            	Arr_Sended_Inward[5] 	= PO_ID;
					            	Arr_Sended_Inward[6] 	= edt_inward_driver_name.getText().toString().toUpperCase();
					            	Arr_Sended_Inward[7] 	= str_po_type.toString().trim();;
					            	Arr_Sended_Inward[8] 	= edt_inward_invoice_no.getText().toString().toUpperCase();
					            	Arr_Sended_Inward[9] 	= edt_inward_vehicle_no.getText().toString().toUpperCase();
					            	Arr_Sended_Inward[10] 	= "NULL";
					            	Arr_Sended_Inward[11] 	= "NULL";
					            	Arr_Sended_Inward[12] 	= "NULL";
					            	Arr_Sended_Inward[13] 	= str_prj_id.toString();
					            	Arr_Sended_Inward[14] 	= str_supp_name;
					            	Arr_Sended_Inward[15] 	= "I";
					            	Arr_Sended_Inward[16] 	= Get_Current_Version();
					            	Arr_Sended_Inward[17] 	= str_po_no.toString().trim();
					            	Arr_Sended_Inward[18] 	= SAP_DOC_No.toString().trim();

									Arr_Sended_Inward[19] 	= edt_inward_consignment.getText().toString();
									Arr_Sended_Inward[20] 	= edt_inward_mat_desc.getText().toString();
					            	
					            	Arr_Sended_Inward_No 	= new String[1];
					            	Arr_Sended_Inward_No[0] = edt_inward_i_no.getText().toString();
					            	
					            	
					            	arr_inw = get_serilize_array(Arr_Sended_Inward);
						    		
									String str_rnd_no 							= Arr_Sended_Inward[0].toString().trim();
									String[] str_Arr_Inward_no 					= Arr_Sended_Inward_No;
									StringArraySerializer str_Arr_Inward_Data 	= arr_inw;
									
									 WS_Call ws = new WS_Call();
						    		 String res = ws.Send_Inward_Bck(str_Arr_Inward_Data);
						    		 Log.e("res",res.toString());
						    		 
						    		 			    			 
						    			 	String res_save  = "";
						    			 	res_save = ws.Send_save_conformation(str_rnd_no);
						    		
						    			 	//Tashu
						    			 /*	arr_POITM = get_serilize_array(Arr_Sended_PO_ITM);
						    			 	String strPowise = "";
						    			 	
						    			 	if (bln_POwise_Itm) 
						    			 	{
						    			 		strPowise = "P";						    			 		
											}
						    			 	else
						    			 	{
						    			 		strPowise = "M";						    			 		
						    			 	}
						    			 	
						    			 	Log.e("str_IMEI",str_IMEI);
						    			 	Log.e("strPowise",strPowise);
						    			 	Log.e("edt_inward_i_no",edt_inward_i_no.getText().toString());*/
						    			 	
						    			 	//Tashu
						    			 	//ws.Send_Inward_PO_ITM(str_IMEI,Integer.parseInt(edt_inward_i_no.getText().toString()),strPowise,arr_POITM);
						    			 							    			 	
							    			if (res_save.equals("")) 
							    			{
												
											}
						    			 	//DB_SES.Update_Inward_Stat(str_Arr_Inward_no);	
							    			
							    			// update inward number
							    			DB_SES.update_LAST_INWARD_NO(edt_inward_i_no.getText().toString());
							    			String str_ver = Get_Current_Version();
							    			// add inward record to db
							    										            
						            		DB_SES.Add_INWARD(new Contact_Inward(
							            											edt_inward_i_no.getText().toString(),
							            											str_IMEI, 	            											 
							            											edt_inward_i_date.getText().toString(), 
							            											edt_inward_i_time.getText().toString(), 
							            											PO_ID, 
							            											str_po_type, 
							            											edt_inward_invoice_no.getText().toString().toUpperCase(), 
							            											edt_inward_vehicle_no.getText().toString().toUpperCase(), 
							            											edt_inward_driver_name.getText().toString().toUpperCase(), 
							            											img_byt.toString(), 
							            											img_byt2.toString(),
																					img_byt3.toString(),
							            											str_prj_id.toString(),
							            											"R",
							            											"I",
							            											str_supp_name,
							            											str_ver,
							            											str_po_no,
							            											SAP_DOC_No,
																					edt_inward_consignment.getText().toString(),
																					edt_inward_mat_desc.getText().toString()
						            				)); 
						            		
						            		img_byt 	= "";
							            	img_byt2 	= "";
							            	img_byt3 	= "";

									spn_inward_po_type.setSelection(3);
									edt_inward_mat_desc.setText("");
									edt_inward_supp_name.setText("");
									edt_inward_po_no.setText("");
							            	
							            	alert_error_data_save("Data Saved");							    			
						    		
						    	
								}
			            		else
			            		{
			            			//Saving PO Itm Locally
			            			//arr_POITM = get_serilize_array(Arr_Sended_PO_ITM);
				    			 	String strPowise = "";
				    			 	if (bln_POwise_Itm) 
				    			 	{
				    			 		strPowise = "P";						    			 		
									}
				    			 	else
				    			 	{
				    			 		strPowise = "M";						    			 		
				    			 	}
				    			 	
				    			 	Log.e("str_IMEI",str_IMEI);
				    			 	Log.e("strPowise",strPowise);
				    			 	Log.e("edt_inward_i_no",edt_inward_i_no.getText().toString());
				    			 	
				    			 	/*for (int i = 0; i < Arr_Sended_PO_ITM.length; i++) 
				    			 	{
				    			 		DB_SES.Add_INWARD_PO_ITM(new Contact_INWARD_POITM(str_IMEI, edt_inward_i_no.getText().toString(), strPowise, Arr_Sended_PO_ITM[i].toString()));
									}*/				    			 	
			            			///////////////////////
			            			
			            			
			            			String str_ver = Get_Current_Version();
			            			
			            			DB_SES.update_LAST_INWARD_NO(edt_inward_i_no.getText().toString());
				            		DB_SES.Add_INWARD(new Contact_Inward(
					            											edt_inward_i_no.getText().toString(),
					            											str_IMEI, 	            											 
					            											edt_inward_i_date.getText().toString(), 
					            											edt_inward_i_time.getText().toString(), 
					            											PO_ID, 
					            											str_po_type, 
					            											edt_inward_invoice_no.getText().toString().toUpperCase(), 
					            											edt_inward_vehicle_no.getText().toString().toUpperCase(), 
					            											edt_inward_driver_name.getText().toString().toUpperCase(), 
					            											img_byt.toString(), 
					            											img_byt2.toString(),
																			img_byt3.toString(),
					            											str_prj_id.toString(),
					            											"P",
					            											"I",
					            											str_supp_name,
					            											str_ver,
					            											str_po_no,
					            											SAP_DOC_No,
																			edt_inward_consignment.getText().toString(),
																			edt_inward_mat_desc.getText().toString()
				            				)); 
				            		
				            		img_byt = "";
					            	img_byt2 = "";
					            	img_byt3 = "";

									spn_inward_po_type.setSelection(3);
									edt_inward_mat_desc.setText("");
									edt_inward_supp_name.setText("");
									edt_inward_po_no.setText("");
					            	
					            	alert_error_data_save("Data Saved");
					            	
			            		}

					}
					 
					    public StringArraySerializer get_serilize_array(String[] arr_inward) 
						{
									
							int j = -1;		
							stringArray_buk.clear();		
							for (int i = 0; i < arr_inward.length; i++) 
							{		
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
					        SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
					        String formattedDate1 = df1.format(c1.getTime());
					        str_time = formattedDate1;
					       //---------------------------------------------------------

					        str_random_number = str_rnd + "/" + str_date + "/" + str_time;
				    	  	
				    	  	
				    	  	return str_random_number;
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
							     
								 
								 txt_inward_no.setTypeface(tf);
								 txt_inward_no.setText("आवक संख�?या");
								 
								 txt_date.setTypeface(tf);
								 txt_date.setText("तारीख");
								 
								 txt_time.setTypeface(tf);
								 txt_time.setText("समय");
								 
								 txt_purchase_order.setTypeface(tf);
								 txt_purchase_order.setText("परचैस क�?रम");
								 
								 txt_supp.setTypeface(tf);
								 txt_supp.setText("प�?रदायक");
								 
								 txt_mat_desc.setTypeface(tf);
								 txt_mat_desc.setText("सामग�?री वर�?णन");
								 
								 txt_invoice.setTypeface(tf);
								 txt_invoice.setText("चालान संख�?या");
								 
								 txt_vehicle.setTypeface(tf);
								 txt_vehicle.setText("वाहन नं.");
								 
								 txt_driver.setTypeface(tf);
								 txt_driver.setText("ड�?राइवर का नाम");
								 
								
							 }
							 else
							 {
								 tf = Typeface.MONOSPACE;
							 }
						}	
				
						private boolean isMyServiceRunning() 
	            		{
	            		    ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
	            		    for (RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
	            		        if (TransferDataService.class.getName().equals(service.service.getClassName())) 
	            		        {
	            		            return true;
	            		        }
	            		    }
	            		    return false;
	            		}
						
						public String Search_PO_Dialog() 
						{
							   	
									
									final Dialog viewDialog = new Dialog(this);
									viewDialog.getWindow().setFlags(
									WindowManager.LayoutParams.FLAG_BLUR_BEHIND,
									WindowManager.LayoutParams.FLAG_BLUR_BEHIND);
									viewDialog.setTitle("Select PO");

									LayoutInflater li = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
									View dialogView = li.inflate(R.layout.select_po, null);
									
									viewDialog.setContentView(dialogView);
									viewDialog.show();								
									
									final Button Btn_select					= (Button) dialogView. findViewById(R.id.btn_find_po_select);
									final AutoCompleteTextView inputSearch	= (AutoCompleteTextView)dialogView.findViewById(R.id.edt_find_po);
									
									ArrayAdapter<String> adapter = 
										 new ArrayAdapter<String>(Inward.this,android.R.layout.simple_dropdown_item_1line,ARR_PO_SUPP_NO);
								   									
									FilterWithSpaceAdapter<String> adp  = new FilterWithSpaceAdapter<String>(Inward.this,android.R.layout.simple_dropdown_item_1line,ARR_PO_SUPP_NO);									
									
								   inputSearch.setThreshold(1);
								   inputSearch.setAdapter(adp);								   
																		
									Btn_select.setOnClickListener(new OnClickListener() 
									{
										
										@Override
										public void onClick(View v) 
										{
											
											if (inputSearch.getText().toString().equals("")) 
											{
												alert_error("Select PO First");
												return;
											}
											
											int int_sel_element = -1;
											for (int i = 0; i < ARR_PO_SUPP_NO.length; i++) 
											{
												if (ARR_PO_SUPP_NO[i].equals(inputSearch.getText().toString())) 
												{
													int_sel_element = i;
												}
											}
											
											if (int_sel_element == -1) 
											{
												alert_error("PO Not Found");
												return;
											}
											
											Log.e("A6","A6");
											edt_inward_po_no.setText(ARR_PO_NO[int_sel_element]);
											//edt_inward_po_no.requestFocus();
											// ADD SUPP 
											edt_inward_supp_name.setText(ARR_SUPP_NO[int_sel_element]);
											//edt_inward_supp_name.setFocusable(true);
											
											//ADD MAT DESC
											edt_inward_mat_desc.setText(ARR_MAT_DESC[int_sel_element]);
											//edt_inward_mat_desc.setEnabled(true);
											
											//edt_inward_supp_name.setFocusable(false);
											//edt_inward_supp_name.setFocusableInTouchMode(false);
											edt_inward_invoice_no.requestFocus();
											
											Sel_txt = inputSearch.getText().toString();
											
											
											viewDialog.dismiss();
										}
									});
									
									return Sel_txt;
									
								
		
						}

						
						public String Select_Items_by_PO_Dialog() 
						{
							   		
									final Dialog viewDialog = new Dialog(this,android.R.style.Theme_Black_NoTitleBar_Fullscreen); 
											//new Dialog(this);
									
									/*viewDialog.getWindow().setFlags(
									WindowManager.LayoutParams.FLAG_FULLSCREEN,
									WindowManager.LayoutParams.FLAG_FULLSCREEN);*/
									viewDialog.setTitle("Select Items");

									LayoutInflater li = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
									View dialogView = li.inflate(R.layout.select_itm, null);
									
									viewDialog.setContentView(dialogView);
									viewDialog.show();								
									
									final Button Btn_select = (Button) dialogView. findViewById(R.id.btn_select_items_inward);									
									final ListView lView = (ListView) dialogView. findViewById(R.id.lst_view_Items_Inward);

									lView.setAdapter(new ArrayAdapter<String>(getApplicationContext(),
											android.R.layout.simple_list_item_multiple_choice, ARR_PO_ITM_VALUE));
											lView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
											
									try 
									{
										if (Arr_Selected_Items.size() > 0) 
										{											
											for (int i = 0; i < lView.getAdapter().getCount(); i++) 
											{
											    if (Arr_Selected_Items.get(i)) 
											    {
											    	lView.setItemChecked(i, true);
											    }
											}
										}
									} 
									catch (Exception e) 
									{
									
									}		
									
									Btn_select.setOnClickListener(new OnClickListener() 
									{										
										@Override
										public void onClick(View v) 
										{											
											int intselect = lView.getCheckedItemCount();
											
											Arr_Selected_Items = lView.getCheckedItemPositions();
											
											Toast.makeText(getApplicationContext(), intselect  + " Items Selected", Toast.LENGTH_SHORT).show();
											viewDialog.dismiss();

											String strSelected = "";
											int intSize = 0;
											String[] arr_tmp_selected = new String[Arr_Selected_Items.size()];
											
											Log.e("Arr_Selected_Items.size()",""+Arr_Selected_Items.size());
											for (int i = 0; i < lView.getAdapter().getCount(); i++) 
											{
											    if (Arr_Selected_Items.get(i)) 
											    {
											    	String[] strSelItmID =  lView.getItemAtPosition(i).toString().split("-");											    	
											    	arr_tmp_selected[intSize] =strSelItmID[0];
											    	strSelected  = strSelected   + lView.getItemAtPosition(i).toString() + ",";											    	
											    	intSize++;
											    }
											}
											
											
											ARR_SEL_ITM_ID_PO = new String[intSize];
											for (int i = 0; i < intSize; i++)
											{
												ARR_SEL_ITM_ID_PO[i] = arr_tmp_selected[i];
											}
											
											Toast.makeText(getApplicationContext(), ARR_SEL_ITM_ID_PO.length + " Items Selected",Toast.LENGTH_SHORT).show();
										}
									});
									
									return Sel_txt;
									
						}

						

						/**
						 * @return
						 */
						public String Select_Items_Without_PO_Dialog() 
						{									
									  
									Log.e("2","2");
									final Dialog viewDialog = new Dialog(this,android.R.style.Theme_Black_NoTitleBar_Fullscreen); 
											//new Dialog(this);
									
									/*viewDialog.getWindow().setFlags(
									WindowManager.LayoutParams.FLAG_FULLSCREEN,
									WindowManager.LayoutParams.FLAG_FULLSCREEN);*/
									
									viewDialog.setTitle("Add Items");

									LayoutInflater li = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
									View dialogView = li.inflate(R.layout.select_itm_manualy, null);
									
									viewDialog.setContentView(dialogView);
									viewDialog.show();								
									
									final Button Btn_Add_Itm = (Button) dialogView. findViewById(R.id.btn_inward_add_itm_manually);
									final Button Btn_Select_Itm = (Button) dialogView. findViewById(R.id.btn_select_items__manually_inward);
									
									final TableLayout tbl_itm = (TableLayout) dialogView. findViewById(R.id.tbl_inward_add_itm);
									final EditText edt_itm = (EditText) dialogView. findViewById(R.id.edt_inward_add_itm_manually);
									
									Log.e("3","3");
									
									try 
									{
										
										Log.e("ARR_SEL_ITM_MAN.length",""+ARR_SEL_ITM_MAN.length);
										Log.e("ARR_SEL_ITM_MANUALLY.length",""+ARR_SEL_ITM_MANUALLY.length);
										
										
										if(ARR_SEL_ITM_MANUALLY.length > 0)
										{
											for (int i = 0; i < ARR_SEL_ITM_MANUALLY.length; i++) 
											{
												  final TableRow tr = new TableRow(getApplicationContext());
											      tr.setClickable(true); 
					                              tr.setLayoutParams(new LayoutParams( LayoutParams.FILL_PARENT,LayoutParams.WRAP_CONTENT));
					                              tr.setBackgroundResource(R.drawable.row_border);
					                              
					                              TextView textview = new TextView(getApplicationContext());
					                              textview.setTextSize(20.0f);
					                              textview.setText(ARR_SEL_ITM_MANUALLY[i].toString());
					                              textview.setWidth(380);
					                              textview.setTextColor(Color.parseColor("#ffffff"));
					                              textview.setMaxLines(1);
					                              textview.setPadding(10, 0, 0, 0);
					                              textview.setSingleLine(true);
					                              tr.addView(textview);
					                              
					                              Button btnDel;
					                              btnDel = new Button(getApplicationContext());
					                              btnDel.setText("DELETE");
					                              btnDel.setTextColor(Color.RED);
					                              //btnDel.setId(tbl_itm.getChildCount());
					                              btnDel.setTag(ARR_SEL_ITM_MANUALLY[i].toString());
					                              tr.addView(btnDel);
					                              
					                              btnDel.setOnClickListener(new OnClickListener() 
					                              {
													
													@Override
													public void onClick(View v) 
													{
														int introwval = -1;
														try 
														{
															for (int i = 0; i < tbl_itm.getChildCount(); i++) 
															{
												                TableRow mRow = (TableRow) tbl_itm.getChildAt(i);												                
												                TextView mTextView = (TextView) mRow.getChildAt(0);
												                Log.e("Textview Val ",mTextView.getText().toString());
												                
												                if(mTextView.getText().toString().trim().equals( v.getTag().toString().trim()))
												                {
												                	introwval = i;
												                	Log.e("Selected View ",mTextView.getText().toString());
												                }												                
												            }
															
															if(introwval != -1)
															{
																tbl_itm.removeViewAt(introwval);
															}
															
														} 
														catch (Exception e) 
														{
														
														}
														
													}
												});
					                              
					                              tbl_itm.addView(tr, new TableLayout.LayoutParams(
					                                      LayoutParams.FILL_PARENT,
					                                     LayoutParams.WRAP_CONTENT));
					                              
					                              edt_itm.setText("");
											}
										}
									} 
									catch (Exception e) 
									{
										Log.e("Error",""+e.toString());
									}
									
									Btn_Select_Itm.setOnClickListener(new OnClickListener() 
									{										
										@Override
										public void onClick(View v) 
										{
											Log.e("tbl_itm.getChildCount()",""+tbl_itm.getChildCount());	
											ARR_SEL_ITM_MANUALLY = new String[tbl_itm.getChildCount()];
											
											ARR_SEL_ITM_MAN = new String[tbl_itm.getChildCount()];
											
											for (int i = 0; i < tbl_itm.getChildCount(); i++) 
											{
								                TableRow mRow = (TableRow) tbl_itm.getChildAt(i);												                
								                TextView mTextView = (TextView) mRow.getChildAt(0);
								                ARR_SEL_ITM_MANUALLY[i] = mTextView.getText().toString();
								                ARR_SEL_ITM_MAN[i] = mTextView.getText().toString();
								                Log.e("ARR_SEL_ITM_MANUALLY "+i,""+mTextView.getText().toString());
								            }

											
											
											viewDialog.dismiss();
										}
									});
									
									
									Btn_Add_Itm.setOnClickListener(new OnClickListener() 
									{										
										@Override
										public void onClick(View v) 
										{		
											if(!edt_itm.getText().toString().trim().equals(""))
											{
											      final TableRow tr = new TableRow(getApplicationContext());
											      tr.setClickable(true); 
					                              tr.setLayoutParams(new LayoutParams( LayoutParams.FILL_PARENT,LayoutParams.WRAP_CONTENT));
					                              tr.setBackgroundResource(R.drawable.row_border);
					                              
					                              TextView textview = new TextView(getApplicationContext());
					                              textview.setTextSize(20.0f);
					                              textview.setText(edt_itm.getText().toString());
					                              textview.setWidth(380);
					                              textview.setPadding(10, 0, 0, 0);
					                              textview.setMaxLines(1);
					                              textview.setTextColor(Color.parseColor("#ffffff"));
					                              textview.setSingleLine(true);
					                              tr.addView(textview);
					                              
					                              Button btnDel;
					                              btnDel = new Button(getApplicationContext());
					                              btnDel.setText("DELETE");
					                              btnDel.setTextColor(Color.RED);
					                              //btnDel.setId(tbl_itm.getChildCount());
					                              btnDel.setTag(edt_itm.getText().toString());
					                              tr.addView(btnDel);
					                              
					                              btnDel.setOnClickListener(new OnClickListener() 
					                              {
													
													@Override
													public void onClick(View v) 
													{
														int introwval = -1;
														try 
														{
															for (int i = 0; i < tbl_itm.getChildCount(); i++) 
															{
												                TableRow mRow = (TableRow) tbl_itm.getChildAt(i);												                
												                TextView mTextView = (TextView) mRow.getChildAt(0);
												                Log.e("Textview Val ",mTextView.getText().toString());
												                
												                if(mTextView.getText().toString().trim().equals( v.getTag().toString().trim()))
												                {
												                	introwval = i;
												                	Log.e("Selected View ",mTextView.getText().toString());
												                }												                
												            }
															
															if(introwval != -1)
															{
																tbl_itm.removeViewAt(introwval);
															}
															
														} 
														catch (Exception e) 
														{
														
														}
														
													}
												});
					                              
					                              tbl_itm.addView(tr, new TableLayout.LayoutParams(
					                                      LayoutParams.FILL_PARENT,
					                                     LayoutParams.WRAP_CONTENT));
					                              
					                              edt_itm.setText("");
											}
											//viewDialog.dismiss();
										}
									});
									
									
									
									return Sel_txt;
									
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
						
						private boolean DeleteLastFromDCIM() 
						{
							boolean success = false;
							try {
							    
							    try {
							        File[] images = new File(Environment.getExternalStorageDirectory()
							                + File.separator + "DCIM/Camera").listFiles();
							        File latestSavedImage = images[0];
							        for (int i = 1; i < images.length; ++i) {
							            if (images[i].lastModified() > latestSavedImage.lastModified()) {
							                latestSavedImage = images[i];
							            }
							        }
							
							                // OR JUST Use  success = latestSavedImage.delete();
							        success = new File(Environment.getExternalStorageDirectory()
							                + File.separator + "DCIM/Camera/"
							                + latestSavedImage.getAbsoluteFile()).delete();
							        return success;
							    } catch (Exception e) 
							    {        
							        return success;
							    }
							} catch (Exception e) {
								// TODO: handle exception
								return success;
							}					
					    }
						
						private void Check_App_Expiry() 
						{
							try {
								if (!isNetworkConnected()) 
					    		{
									return;
					    		}
								Global G_Get_Ver = Global.getInstance();
								String IP = G_Get_Ver.getServer_IP();
								String str;
								// =========================================================
								URL url = new URL(IP + "sessapapk/TabExpiryDate.txt");

								// Read all the text returned by the server
								BufferedReader in = new BufferedReader(new InputStreamReader(
										url.openStream()));
								while ((str = in.readLine()) != null) {
									try {
										Log.e("Expiry Date :", "" + str);
										Log.e("Expiry Date :", "" + str);
										Log.e("Expiry Date :", "" + str);
										Log.e("Expiry Date :", "" + str);
										Log.e("Expiry Date :", "" + str);
										Log.e("Expiry Date :", "" + str);
										Log.e("Expiry Date :", "" + str);

										SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
										Date strDate = sdf.parse(str);

										Log.e("Expiry Date :", "" + strDate.toString());
										Log.e("Expiry Date :", "" + strDate.toString());
										Log.e("Expiry Date :", "" + strDate.toString());
										Log.e("Expiry Date :", "" + strDate.toString());
										Log.e("Expiry Date :", "" + strDate.toString());
										Log.e("Expiry Date :", "" + strDate.toString());

										if (new Date().after(strDate)) 
										{
											Log.e("Application Expired", "Application Expired");
											Log.e("Application Expired", "Application Expired");
											Log.e("Application Expired", "Application Expired");
											Log.e("Application Expired", "Application Expired");
											Log.e("Application Expired", "Application Expired");
											Log.e("Application Expired", "Application Expired");
											Log.e("Application Expired", "Application Expired");
											Log.e("Application Expired", "Application Expired");
										
											Toast.makeText (getApplicationContext(), "Application Expired.Please contact your Administrator.Entry function will be Disabled." , Toast.LENGTH_LONG).show ();
											
											 /*Global g = Global.getInstance();
										        g.setCurr_Prj_ID("");
										        g.setCurr_Prj_Name("");
										        
											DB_SES.close();
											finish();*/
											Intent i = new Intent(getApplicationContext(),
													Menu.class);
											startActivity(i);
											//finish();
											
										}
										
									} catch (Exception e) {
										
									}
								}
								in.close();
								// =========================================================
							} catch (Exception e) {
								// TODO: handle exception
							}
						}


	public boolean  validate_vehicle_no() throws ParseException {
		Log.e("str_prj_TimeBound",""+str_prj_TimeBound);
		Log.e("str_prj_TimeLimit",""+str_prj_TimeLimit);
		Log.e("str_prj_id",""+str_prj_id);
		Log.e("inward_vehicle_no",""+edt_inward_vehicle_no.getText().toString());

		if(edt_inward_vehicle_no.getText().toString()=="")
		{
			return  true;
		}


		if(str_prj_TimeBound.equals("true"))
		{
			if(str_prj_TimeLimit.equals("0"))
			{
				return true;
			}

			List<Contact_Inward> contacts_Contact_Inward;
			contacts_Contact_Inward = DB_SES.Get_All_Inward_DatabyProjectID(str_prj_id);
			int lst_size = contacts_Contact_Inward.size();

			Log.e("inward records",""+lst_size);

			if (lst_size == 0)
			{
				Log.e("no inward record found",""+str_prj_id);
				return  true;
			}
			else
			{

				for (Contact_Inward cn : contacts_Contact_Inward)
				{
					String strVehicleNo1 = edt_inward_vehicle_no.getText().toString().trim();
					String strVehicleNo2 = cn.get_I_VEHICLE_NO().trim();

					strVehicleNo1= strVehicleNo1.replaceAll("\\s*$", "").replaceAll("^\\s*", "");
					strVehicleNo2= strVehicleNo2.replaceAll("\\s*$", "").replaceAll("^\\s*", "");

					strVehicleNo1=strVehicleNo1.toUpperCase();
					strVehicleNo2=strVehicleNo2.toUpperCase();

					strVehicleNo1=strVehicleNo1.replaceAll(" ","");
					strVehicleNo2=strVehicleNo2.replaceAll(" ","");

					Log.e("strVehicleNo1",""+strVehicleNo1);
					Log.e("strVehicleNo2",""+strVehicleNo2);

					if(strVehicleNo1.equals(strVehicleNo2))
					{

						Log.e("Vehicle Matched","Vehicle Matched");

						String startDateTime = cn.get_I_DATE() + " " + cn.get_I_TIME();
						Log.e("Old Inward Date",""+startDateTime);
						SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						Date date1 = dateFormat.parse(startDateTime);

						SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						String formattedDate = df.format(new Date());
						Date date2 = dateFormat.parse(formattedDate);
						// formattedDate have current date/time
						Log.e("Inward Current Date",""+formattedDate);

						long diff = date2.getTime() - date1.getTime();
						long seconds = diff / 1000;
						long minutes = seconds / 60;

						Log.e("Diff in Minutes",""+minutes);

						long long_timediff = Long.parseLong(str_prj_TimeLimit);
						Log.e("str_prj_TimeLimit",""+long_timediff);

						if(minutes<long_timediff)
						{
							if(edt_inward_vehicle_no.getText().toString().trim().equals(""))
							{
								return true;
							}
							else {
								alert_error("Time Bound validation failed for Vehicle no:" + strVehicleNo1);
							}
							return false;
						}

					}

					//break;

				}
			}
		}
		else
		{
			return  true;
		}
		return  true;
	}
}
