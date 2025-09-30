package com.SESSAP;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Random;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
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
import android.graphics.Typeface;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.db.Contact_General_Outward;
import com.db.Contact_Inward;
import com.db.Contact_Outward;
import com.db.Contact_Prj;
import com.db.DatabaseHandler_Dashboard;
import com.global.Global;
import com.webservice.WS_Call;
/*
	Created By : 
	Aakash K Kambad
	SourcePro InfoTech Pvt Ltd 
*/
public class Review_data extends Activity 
{
    /** Called when the activity is first created. */
 
	String my_imei = "";    
    Spinner spn_select_operation,spn_filteration;
    Button  btn_exit,btn_date_1,btn_date_2,btn_date_clear,btn_review_upload;
    TableLayout tbl_data;
    TextView txt_hdr;
    int postion;
    ProgressDialog progDailog;
    int index_no = 0;
    int img_pos = 0;
    
    Context context;

	String res_frm_server 			= "";
	String res_frm_server_out 		= "";
	String res_frm_server_out_GEN 	= "";
	String res_frm_server_INW_IMG 	= "";
	String res_frm_server_OUT_IMG 	= "";
	
    String[] Arr_Sended_Inward_No;
	String[] Arr_Sended_Inward_IMEI;
	String[] Arr_Sended_Inward_images;
	String[] Arr_Sended_Outward_No;
	String[] Arr_Sended_Outward_images;
	String[] Arr_Sended_General_Outward_No;

	String 						str_rnd_no;
	String[] 					str_Arr_Inward_no;
	StringArraySerializer 		str_Arr_Inward_Data;
	
	
	
	String 						str_OUT_rnd_no;
	String[] 					str_Arr_Outward_no;
	StringArraySerializer 		str_Arr_Outward_Data;
	
	
	
	String 						str_GEN_OUT_rnd_no;
	String[] 					str_Arr_GEN_Outward_no;
	StringArraySerializer 		str_Arr_GEN_Outward_Data;
	
	StringArraySerializer arr_inw 				= new StringArraySerializer();
	StringArraySerializer stringArray_buk 		= new StringArraySerializer();
	StringArraySerializer arr_OUTW 				= new StringArraySerializer();
	StringArraySerializer arr_INW_IMG 			= new StringArraySerializer();
	StringArraySerializer arr_GEN_OUTW	 		= new StringArraySerializer();
	
    
	public String str_prj_id 	= "";
	public String str_prj_name 	= "";
	public String str_prj_code 	= "";
	
	String[] str_arr_inw;
	String[] str_arr_outw;
	String[] str_arr_gen_out;
	
	String Data_type = "";
	String Filter_type = "";
	String StrUpload = "";
	
	String[] A_arr_inw_no; 	
	String[] A_arr_inw_vehicle;
	String[] A_arr_inw_driver; 
	String[] A_arr_inw_date; 	
	String[] A_arr_inw_time; 	
	String[] A_arr_inw_invoice; 
	String[] A_arr_inw_supplier;
	String[] A_arr_inw_stat; 	
	String[] A_arr_inw_image;
	String[] A_arr_inw_image_2;
	String[] A_arr_inw_image_3;
	
	String[] A_arr_img1;
	String[] A_arr_img2;
	String[] A_arr_img3;
	String[] A_arr_txt_lbl;
	
	String str_selected_date;
	
	
	String year1;
	String year2;
	String month1;
	String month2;
	String day1;
	String day2;
	
	String start_date 		= "";
	String end_date 		= "";
	
	TextView 
	txt_todate,
	txt_fromdate;
	
	Boolean No_inw_rec_found;
	Boolean No_inw_rec_img_found;
	Boolean No_out_rec_found;
	Boolean No_out_rec_IMG_found;
	Boolean No_Gen_out_rec_IMG_found;
	Boolean No_Gen_out_rec_found;
	Boolean No_oth_outward;
	
    DatabaseHandler_Dashboard DB_SES = new DatabaseHandler_Dashboard(this);
    
    
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.review_data);
        
        // Control Define
        spn_select_operation 		= (Spinner)findViewById(R.id.spn_review_data);
        spn_filteration 		= (Spinner)findViewById(R.id.spn_review_filteration);
        btn_exit					= (Button)findViewById(R.id.btn_review_exit);
        tbl_data					= (TableLayout)findViewById(R.id.tbl_review_data);
        txt_hdr						= (TextView)findViewById(R.id.txt_review_hdr);
        btn_date_1					= (Button)findViewById(R.id.btn_review_date_1);
        btn_date_2					= (Button)findViewById(R.id.btn_review_date_2);
        btn_date_clear				= (Button)findViewById(R.id.btn_review_date_clear);
        btn_review_upload			= (Button)findViewById(R.id.btn_review_upload);
        txt_todate					= (TextView)findViewById(R.id.txt_review_to_date);
    	txt_fromdate				= (TextView)findViewById(R.id.txt_review_from_date);
        
    	context  = getApplicationContext();
    	Global g = Global.getInstance();	        
	    my_imei 	= g.getIMEI();
	        
        
    	btn_review_upload.setVisibility(View.GONE);
    	
    	set_lan();
    	
        //Spinner Data
        String[] arr_spn_data 		= new String[4];
        
        arr_spn_data[0]				= "Select Operation";
        arr_spn_data[1]				= "Inward Entry";
        arr_spn_data[2]				= "Outward Entry";
        arr_spn_data[3]				= "General Outward Entry";
        
        ArrayAdapter<String> spn_adp = new ArrayAdapter<String>(Review_data.this,   android.R.layout.simple_spinner_item,arr_spn_data);
  		spn_adp.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // The drop down view
	     
  		spn_select_operation.setAdapter(spn_adp);
  		
  		String[] arr_spn_filter_data 		= new String[3];
        
  		arr_spn_filter_data[0]				= "All Data";
  		arr_spn_filter_data[1]				= "Unuploaded Data";  		
  		arr_spn_filter_data[2]				= "Unuploaded Images Data";
  		
        ArrayAdapter<String> spn_filter = new ArrayAdapter<String>(Review_data.this,   android.R.layout.simple_spinner_item,arr_spn_filter_data);
        spn_filter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // The drop down view
	     
  		spn_filteration.setAdapter(spn_filter);
  		
  		
  	  if (str_prj_id.equals("")) 
      {
      	Select_Project();
		}
      else
      {
    	  txt_hdr.setText("Review Data of: "+str_prj_code);
      }
      
  	  
  	  	btn_date_clear.setOnClickListener(new OnClickListener()
  	  		{
			
			@Override
			public void onClick(View v) 
			{
				// TODO Auto-generated method stub
				
			btn_date_1.setText("Date 1");
			btn_date_2.setText("Date 2");
			spn_select_operation.setSelection(0);
			tbl_data.removeAllViews();
			
			}
  	  		});
 	 
  	  	btn_date_1.setId(55);
  	  	btn_date_2.setId(66);
		
		 btn_date_1.setOnClickListener(new OnClickListener()
	        {
				
				@Override
				public void onClick(View v) 
				{
					// TODO Auto-generated method stub
						Select_Date(btn_date_1);
					
				}
			});
		 
		 btn_review_upload.setOnClickListener(new OnClickListener()
	        {
				
				@Override
				public void onClick(View v) 
				{
					
					Log.e("tbl_data.getChildCount()",""+tbl_data.getChildCount());
					
					if (tbl_data.getChildCount() == 0) 
					{
						return;
					}
					
					if (spn_select_operation.getSelectedItemPosition() == 0) 
					{
						StrUpload = "";
						return;
					}
					else if (spn_select_operation.getSelectedItemPosition() == 1 && 
							spn_filteration.getSelectedItemPosition() == 1)
					{
						StrUpload = "I";
					}
					else if (spn_select_operation.getSelectedItemPosition() == 1 && 
							spn_filteration.getSelectedItemPosition() == 2)
					{
						StrUpload = "II";
					}
					else if (spn_select_operation.getSelectedItemPosition() == 2 && 
							spn_filteration.getSelectedItemPosition() == 1)
					{
						StrUpload = "O";
					}
					else if (spn_select_operation.getSelectedItemPosition() == 2 && 
							spn_filteration.getSelectedItemPosition() == 2)
					{
						StrUpload = "OI";
					}
					else if (spn_select_operation.getSelectedItemPosition() == 3 && 
							spn_filteration.getSelectedItemPosition() == 1)
					{
						StrUpload = "GO";
					}					
					else if (spn_select_operation.getSelectedItemPosition() == 3 && 
							spn_filteration.getSelectedItemPosition() == 2)
					{
						StrUpload = "GOI";
					}
					
					Log.e("StrUpload",""+StrUpload);
					
					if (isNetworkConnected()) 
					{
						Check_Data();
					}
					else
					{
						if (!isNetworkConnected()) 
						{
							alert_error_Network("No Internet Connection Found");
						}
						
					}
					
				}
			});
		 
		 
		 btn_date_2.setOnClickListener(new OnClickListener()
	        {
				
				@Override
				public void onClick(View v) 
				{
					// TODO Auto-generated method stub
					
					tbl_data.removeAllViews();
					spn_select_operation.setSelection(0);					
					Select_Date(btn_date_2);
					
				}
			});
  	  
  		
  		 btn_exit.setOnClickListener(new OnClickListener()
	        {
				
				@Override
				public void onClick(View v) 
				{
					// TODO Auto-generated method stub
					
					str_prj_id 		= "";
					str_prj_code 	= "";
					str_prj_name 	= "";
					
					Data_type = "";
				    
					DB_SES.close();
					finish();
					Intent i = new Intent(getApplicationContext(),
							Menu.class);
					startActivity(i);
					
				}
			});
	        
  		 spn_filteration.setOnItemSelectedListener(new OnItemSelectedListener() 
  		 {

			@Override
			public void onItemSelected(AdapterView<?> parent, View view,
					int position, long id) 
			{
				/////////////////////////////
				/////////////////////////////
				if (spn_select_operation.getSelectedItemPosition() == 0) 
				{
					//Select
					Data_type = "";
					btn_review_upload.setVisibility(View.GONE);
					return;
				}
								
			
				if (!btn_date_1.getText().equals("Date 1") & !btn_date_2.getText().equals("Date 2")) 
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
					        alert_error("To Date is Less then From Date");					        
					        return;
					}
					
					
					start_date = date1;
					end_date = date2;
					
					
					if (spn_filteration.getSelectedItemPosition() == 0) 
					{
						Filter_type = "AD";//All Data
						btn_review_upload.setVisibility(View.GONE);
					}
					else
					if (spn_filteration.getSelectedItemPosition() == 1) 
					{
						Filter_type = "UD";//Unuploaded Data
						btn_review_upload.setVisibility(View.VISIBLE);
					}	
					else
					if (spn_filteration.getSelectedItemPosition() == 2) 
					{
						Filter_type = "UID";//Unuploadede Images Data
						btn_review_upload.setVisibility(View.VISIBLE);
					}	
					
					
					if (spn_select_operation.getSelectedItemPosition() == 0) 
					{
						//Select
						Data_type = "";
						return;
					}
					else if (spn_select_operation.getSelectedItemPosition() == 1)
					{
						//Inward
						Data_type = "I";
						get_all_Inward_Data();
					}
					else if (spn_select_operation.getSelectedItemPosition() == 2)
					{
						//Outward
						Data_type = "O";
						get_all_Outward_Data();
					}
					else if (spn_select_operation.getSelectedItemPosition() == 3)
					{
						//General Outward
						Data_type = "G";
						get_all_Gen_Outward_Data();
					}


				}
				else
				{
					alert_error("Please Select Date");
					return;
				}
				////////////////////////////
				////////////////////////////
			}

			@Override
			public void onNothingSelected(AdapterView<?> parent) {
				// TODO Auto-generated method stub
				
			}
  			 
		});
	        
  		spn_select_operation.setOnItemSelectedListener(new OnItemSelectedListener() 
  		{

			@Override
			public void onItemSelected(AdapterView<?> arg0, View arg1,
					int arg2, long arg3) 
			{
				
				
				if (spn_select_operation.getSelectedItemPosition() == 0) 
				{
					//Select
					Data_type = "";
					return;
				}
				
				
			
				if (!btn_date_1.getText().equals("Date 1") & !btn_date_2.getText().equals("Date 2")) 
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
					        alert_error("To Date is Less then From Date");
					        
					        return;
					}
					
					
					start_date = date1;
					end_date = date2;
					
					
					if (spn_filteration.getSelectedItemPosition() == 0) 
					{
						Filter_type = "AD";//All Data
					}
					else
					if (spn_filteration.getSelectedItemPosition() == 1) 
					{
						Filter_type = "UD";//Unuploaded Data
					}	
					else
					if (spn_filteration.getSelectedItemPosition() == 2) 
					{
						Filter_type = "UID";//Unuploadede Images Data
					}	
					
					
					if (spn_select_operation.getSelectedItemPosition() == 0) 
					{
						//Select
						Data_type = "";
						return;
					}
					else if (spn_select_operation.getSelectedItemPosition() == 1)
					{
						//Inward
						Data_type = "I";
						get_all_Inward_Data();
					}
					else if (spn_select_operation.getSelectedItemPosition() == 2)
					{
						//Outward
						Data_type = "O";
						get_all_Outward_Data();
					}
					else if (spn_select_operation.getSelectedItemPosition() == 3)
					{
						//General Outward
						Data_type = "G";
						get_all_Gen_Outward_Data();
					}


				}
				else
				{
					alert_error("Please Select Date");
					return;
				}
				// TODO Auto-generated method stub				
			}

			@Override
			public void onNothingSelected(AdapterView<?> arg0) {
				// TODO Auto-generated method stub
				
			}
  			
		});
    	
    }
    
    
    
    
    
    private void Draw_Header_Inward() 
	 {
		// TODO Auto-generated method stub
		  // Setting Header
			tbl_data.removeAllViews();
			
			TableRow tr_head = new TableRow(this);
			tr_head.setId(111);
			//tr_head.setBackgroundColor(Color.DKGRAY);
		//	tr_head.setBackgroundResource(R.drawable.tblbck2);
			
			tr_head.setLayoutParams(new LayoutParams(
			LayoutParams.WRAP_CONTENT,
			LayoutParams.WRAP_CONTENT));
			
			
			final TextView label_1 = new TextView(this);
			//label_1.setId(120);
			label_1.setText("No");
			label_1.setTextColor(Color.WHITE);
			label_1.setBackgroundColor(R.color.Linen);
			label_1.setPadding(5, 5, 5, 5);    
	        tr_head.addView(label_1);// add the column to the table row here
	        
	        final TextView label_2 = new TextView(this);
	      //  label_2.setId(220);
	        label_2.setText("Vehicle No");
	        label_2.setTextColor(Color.WHITE);
	        label_2.setBackgroundColor(R.color.Linen);
	        label_2.setPadding(5, 5, 5, 5);    
	        tr_head.addView(label_2);// add the column to the table row here

	        final TextView label_41 = new TextView(this);
		      //  label_4.setId(420);
		        label_41.setText("Driver Name");
		        label_41.setTextColor(Color.WHITE);
		        label_41.setBackgroundColor(R.color.Linen);
		        label_41.setPadding(5, 5, 5, 5);    
		        tr_head.addView(label_41);// add the column to the table row here
	        
	        final TextView label_3 = new TextView(this);
	     //   label_3.setId(320);
	        label_3.setText("Date");
	        label_3.setTextColor(Color.WHITE);
	        label_3.setBackgroundColor(R.color.Linen);
	        label_3.setPadding(5, 5, 5, 5);    
	        tr_head.addView(label_3);// add the column to the table row here
	        
	        final TextView label_4 = new TextView(this);
	      //  label_4.setId(420);
	        label_4.setText("Time");
	        label_4.setTextColor(Color.WHITE);
	        label_4.setBackgroundColor(R.color.Linen);
	        label_4.setPadding(5, 5, 5, 5);    
	        tr_head.addView(label_4);// add the column to the table row here
	        
	        
	        final TextView label_411 = new TextView(this);
		      //  label_4.setId(420);
		        label_411.setText("Invoice No");
		        label_411.setTextColor(Color.WHITE);
		        label_411.setBackgroundColor(R.color.Linen);
		        label_411.setPadding(5, 5, 5, 5);    
		        tr_head.addView(label_411);// add the column to the table row here

	        final TextView label_4111 = new TextView(this);
		      //  label_4.setId(420);
		        label_4111.setText("Supplier Name");
		        label_4111.setTextColor(Color.WHITE);
		        label_4111.setBackgroundColor(R.color.Linen);
		        label_4111.setPadding(5, 5, 5, 5);    
		        tr_head.addView(label_4111);// add the column to the table row here

	        final TextView label_41111 = new TextView(this);
			      //  label_4.setId(420);
			        label_41111.setText("Stat");
			        label_41111.setTextColor(Color.WHITE);
			        label_41111.setBackgroundColor(R.color.Linen);
			        label_41111.setPadding(5, 5, 5, 5);    
			        tr_head.addView(label_41111);// add the column to the table row here

	        final TextView label_411111 = new TextView(this);
			      //  label_4.setId(420);
			        label_411111.setText("Trans Stat");
			        label_411111.setTextColor(Color.WHITE);
			        label_411111.setBackgroundColor(R.color.Linen);
			        label_411111.setPadding(5, 5, 5, 5);    
			        tr_head.addView(label_411111);// add the column to the table row here

	          
		 tr_head.setBackgroundResource(R.drawable.my_tbl_skin);
        
        tbl_data.addView(tr_head, new TableLayout.LayoutParams(
                LayoutParams.FILL_PARENT,
                LayoutParams.WRAP_CONTENT));
		
	 }
    
    
    
    
    public void Select_Project() 
	{
		
		// Take Project Name Header
		List<Contact_Prj> contacts = DB_SES.Get_All_prj();
		int i = 0;
		 final String[] prj_name = new String[contacts.size()];
		 final String[] prj_id = new String[contacts.size()];
		 final String[] prj_code = new String[contacts.size()];
		 
		 	for (Contact_Prj cn : contacts) 
		 	{
		 			prj_id[i] 			= cn.get_P_PRJ_ID();
		 			prj_code[i] 		= cn.get_P_PRJ_CODE();
		 			prj_name[i] 		= cn.get_P_PRJ_NAME();
		 			i++;
	        }
		 	
		 	

        
        
        int prj_len = prj_name.length;
        
        if (prj_len == 1) 
        {
        
	        str_prj_id = prj_id[0];	      
	        str_prj_name = prj_name[0];
	        str_prj_code = prj_code[0];
	        txt_hdr.setText("Review Data of: "+str_prj_code);
	        return;
		}
        
        
      
		final AlertDialog.Builder singlechoicedialog = new AlertDialog.Builder(this);
		//final CharSequence[] Report_items = { "Choice I", "Choice II", "Choice III","Choice IV", "Choice V" };
		singlechoicedialog.setTitle("Select Project");
		singlechoicedialog.setSingleChoiceItems(prj_name, -1,
		new DialogInterface.OnClickListener() 
		{
		 public void onClick(DialogInterface dialog, int item) 
		 {
		 postion = item;

		 // get selected value
		 String value = prj_name[item].toString();
		 
		 
		 	
		 	
	        str_prj_id 		= prj_id[postion];	      
	        str_prj_name 	= prj_name[postion];
	        str_prj_code 	= prj_code[postion];
	        txt_hdr.setText("Review Data of: "+str_prj_code);
	        
	       
	        
		 dialog.cancel();
		 }
		});
		AlertDialog alert_dialog = singlechoicedialog.create();
		alert_dialog.show();

		// set defult select value
		alert_dialog.getListView().setItemChecked(postion, true);
	}
    
    
    
    public void  get_all_Inward_Data()
	{
					progDailog = ProgressDialog.show(Review_data.this, "Wait", "Loading Details");
		 
		 
					new Thread() {
					public void run() {
					try{
					

					sleep(1000);
					} catch (Exception e) 
					{ 
						
					}
					handler2.sendEmptyMessage(0);
					progDailog.dismiss(); }
					}.start();
					

	}
 
 
 
 private Handler handler2 = new Handler() 
 {
		@Override
		public void handleMessage(Message msg) 
		{
		
			
		
			tbl_data.removeAllViews();
			
			Draw_Header_Inward();
			
			List<Contact_Inward> contacts;
				
				contacts = DB_SES.Get_Inwards_Records(str_prj_id, start_date, end_date,Filter_type);
				int lst_size = contacts.size();
				if (lst_size == 0)
				{
					tbl_data.removeAllViews();
					alert_error("No Record of Inward Entry Found");
					return;
				}
				
			
			
			String[] arr_inw_no 		= new String[lst_size];
			String[] arr_inw_vehicle 	= new String[lst_size];
			String[] arr_inw_driver 	= new String[lst_size];
			String[] arr_inw_date 		= new String[lst_size];
			String[] arr_inw_time 		= new String[lst_size];
			String[] arr_inw_invoice 	= new String[lst_size];
			String[] arr_inw_supplier 	= new String[lst_size];
			String[] arr_inw_stat 		= new String[lst_size];
			String[] arr_inw_image 		= new String[lst_size];
			String[] arr_inw_image_2 	= new String[lst_size];
			String[] arr_inw_image_3 	= new String[lst_size];
			String[] arr_inw_trans 		= new String[lst_size];
			
			if (lst_size == 0)
			{
				if (!str_prj_id.equals("")) 
				{
					alert_error("No Record of Inward Entry Found");
				}
				return;
			}
			else 
			{
				int i = 0;
				int j = 1;
				int r = 0;
				
				
				TextView[] RANK;
				RANK 		= new TextView[lst_size * 9];
				
				for (Contact_Inward cn : contacts) 
		 		 {
		 	        
					arr_inw_no[i] 			= cn.get_I_NO();
					arr_inw_vehicle[i] 		= cn.get_I_VEHICLE_NO();
					arr_inw_date[i] 		= cn.get_I_DATE();
					arr_inw_time[i] 		= cn.get_I_TIME();
					arr_inw_driver[i] 		= cn.get_I_DRIVER_NAME();
					arr_inw_invoice[i] 		= cn.get_I_INVOICE_NO();
					arr_inw_supplier[i] 	= cn.get_I_SUPP_NAME();
					arr_inw_stat[i] 		= cn.get_I_STAT();
					arr_inw_image[i] 		= cn.get_I_SNAP1();
					arr_inw_image_2[i] 		= cn.get_I_SNAP2();
					arr_inw_image_3[i] 		= cn.get_I_SNAP3();
					arr_inw_trans[i]		= cn.get_I_TRANS_STAT();
					
					 // Create the table row
				       TableRow tr = new TableRow(getApplicationContext());
				       tr.setBackgroundColor(Color.GRAY);       
				       tr.setLayoutParams(new LayoutParams(
				       LayoutParams.FILL_PARENT,
				       LayoutParams.WRAP_CONTENT));
					
					
				       
				       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(arr_inw_no[i].toString());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);		    	       
		    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
		    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
		    	       tr.addView(RANK[r]);
		    	       tr.setId(Integer.parseInt(arr_inw_no[i]));
		    	       r++;
		    	       
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(arr_inw_vehicle[i].toString());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
		    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
		    	       tr.addView(RANK[r]);
		    	       r++;
		    	       
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(arr_inw_driver[i].toString());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
		    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
		    	       tr.addView(RANK[r]);
		    	       r++;
		    	       
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(arr_inw_date[i].toString());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
		    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
		    	       tr.addView(RANK[r]);
		    	       r++;
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(arr_inw_time[i].toString());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
		    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
		    	       tr.addView(RANK[r]);
		    	       r++;
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(arr_inw_invoice[i].toString());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
		    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
		    	       tr.addView(RANK[r]);
		    	       r++;
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(arr_inw_supplier[i].toString());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
		    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
		    	       tr.addView(RANK[r]);
		    	       r++;
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(arr_inw_stat[i].toString());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
		    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
		    	       tr.addView(RANK[r]);
		    	       r++;
		    	       
		    	       
		    	       RANK[r] = new TextView(getApplicationContext());	
		    	       RANK[r].setText(arr_inw_trans[i].toString());
		    	       RANK[r].setPadding(2, 0, 5, 0);
		    	       RANK[r].setTextColor(Color.WHITE);
		    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
		    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
		    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
		    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
		    	       tr.addView(RANK[r]);
		    	       r++;
		    	   
		    	       tr.setClickable(true);
		    	       tr.setOnClickListener(Click_listener);
		    	       tr.setOnTouchListener(Touch_listener);
		    	       
		    	       //tr.setOnTouchListener((OnTouchListener) getApplicationContext());
		    	       
		    	       // finally add this to the table row
		    	          
		    	       tbl_data.addView(tr, new TableLayout.LayoutParams(
		       	                    LayoutParams.FILL_PARENT,
		       	                    LayoutParams.WRAP_CONTENT));
		    	   
					j++;
		 			i++;
		 	      }
				
				A_arr_inw_no 		= arr_inw_no;
				A_arr_inw_image 	= arr_inw_image;
				A_arr_inw_image_2 	= arr_inw_image_2;
				A_arr_inw_image_3 	= arr_inw_image_3;
		
			}
			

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

		OnTouchListener Touch_listener = new OnTouchListener() 
		{
			
			@Override
			public boolean onTouch(View v, MotionEvent event) 
			{	
				TableRow tr=(TableRow)v;
				
		        if (event.getAction() == MotionEvent.ACTION_DOWN) 
		        {		           
		            tr.setBackgroundColor(R.color.Blue);
		        } 
		        else if (event.getAction() == MotionEvent.ACTION_UP) 
		        {   
		            tr.setBackgroundColor(R.color.Linen);
		        } 
				return false;
			}
		};
		
		
		OnClickListener Click_listener = new OnClickListener()
		{
		    @Override
		    public void onClick(View v)
		    {
		    	int id = v.getId();
		    	show_details(id);
		     
		    }
		};
		
		
		
		public void show_details(int id)
		{
			
			
			String data_no  = String.valueOf(id);
			
			
			
			final Dialog viewDialog = new Dialog(this);
			viewDialog.getWindow().setFlags(
			WindowManager.LayoutParams.FLAG_BLUR_BEHIND,
			WindowManager.LayoutParams.FLAG_BLUR_BEHIND);
			viewDialog.setTitle("Review Details");

			LayoutInflater li = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
			View dialogView = li.inflate(R.layout.review_show_data, null);
			
			viewDialog.setContentView(dialogView);
			viewDialog.show();
			
			final ImageView imgp 			= (ImageView)dialogView.findViewById(R.id.img_review_show);
			Button Btn_exit 				= (Button) dialogView. findViewById(R.id.btn_review_show__data_bck);
			TextView txt_lbl				= (TextView)dialogView.findViewById(R.id.txt_lbl_review);
			Button Btn_next					= (Button) dialogView. findViewById(R.id.btn_review_show_img_next);
			Button Btn_prev					= (Button) dialogView. findViewById(R.id.btn_review_show_img_pre);
			
			imgp.setVisibility(View.GONE);
			
			img_pos = 0;
			    
			    if (Data_type.equals("I")) 
			    {
			    
			    	 
			    	 for (int j = 0; j < A_arr_inw_no.length; j++) 
		    		 {
		    			 if (A_arr_inw_no[j].equals(data_no)) 
		    			 {
		    				 index_no = j;
		    			 }
		    		 }
			    	 
			    	 			txt_lbl.setText("Inward No :" + A_arr_inw_no[index_no]);
			    	 			
								byte[] data = null;
					              
								if (A_arr_inw_image[index_no].equals("Null")) 
								{
									viewDialog.dismiss();
									return;
								}
								
								if (!A_arr_inw_image[index_no].equals("")) 
								{
									
									try
					             	{
										imgp.setVisibility(View.VISIBLE);
										data = Base64_ak.decode(A_arr_inw_image[index_no]);
										
										  imgp.setImageBitmap(BitmapFactory.decodeByteArray(data, 0, data.length));
								           Bitmap bmp= BitmapFactory.decodeByteArray(data, 0, data.length);
								           Bitmap resizedbitmap=Bitmap.createScaledBitmap(bmp, 350, 200, true);
								           imgp.setImageBitmap(resizedbitmap);
										
									} catch (IOException e)
									{
										// TODO Auto-generated catch block
										e.printStackTrace();
										return;
										
									}
								}
					 
				}
			    
			    if (Data_type.equals("O")) 
			    {
			    	for (int j = 0; j < A_arr_inw_no.length; j++) 
		    		 {
		    			 if (A_arr_inw_no[j].equals(data_no)) 
		    			 {
		    				 index_no = j;
		    			 }
		    		 }
			    	 
			    	 			txt_lbl.setText("Inward No :" + A_arr_inw_no[index_no]);
			    	 			
								byte[] data = null;
								
								if (A_arr_inw_image[index_no].equals("Null")) 
								{
									viewDialog.dismiss();
									return;
								}
								
					              
								if (!A_arr_inw_image[index_no].equals("")) 
								{
									try
					             	{
										
										imgp.setVisibility(View.VISIBLE);
										data = Base64_ak.decode(A_arr_inw_image[index_no]);
										
									   imgp.setImageBitmap(BitmapFactory.decodeByteArray(data, 0, data.length));
									   Bitmap bmp= BitmapFactory.decodeByteArray(data, 0, data.length);
									   Bitmap resizedbitmap=Bitmap.createScaledBitmap(bmp, 350, 200, true);
									   imgp.setImageBitmap(resizedbitmap);
										
									} catch (IOException e)
									{
										// TODO Auto-generated catch block
										e.printStackTrace();
										
										return;
									}
								}
					 
				}
			    
			    if (Data_type.equals("G")) 
			    {
			    	 
			    
			    	 
			    	 for (int j = 0; j < A_arr_inw_no.length; j++) 
		    		 {
		    			 if (A_arr_inw_no[j].equals(data_no)) 
		    			 {
		    				 index_no = j;
		    			 }
		    		 }
			    	 
			    	 			txt_lbl.setText("Inward No :" + A_arr_inw_no[index_no]);
			    	 			
								byte[] data = null;
								
								if (A_arr_inw_image[index_no].equals("Null")) 
								{
									viewDialog.dismiss();
									return;
								}
								
					              
								if (!A_arr_inw_image[index_no].equals("")) 
								{
									try
					             	{	
										imgp.setVisibility(View.VISIBLE);
										data = Base64_ak.decode(A_arr_inw_image[index_no]);
										
										  imgp.setImageBitmap(BitmapFactory.decodeByteArray(data, 0, data.length));
								           Bitmap bmp= BitmapFactory.decodeByteArray(data, 0, data.length);
								           Bitmap resizedbitmap=Bitmap.createScaledBitmap(bmp, 350, 200, true);
								           imgp.setImageBitmap(resizedbitmap);
										
									} catch (IOException e)
									{
										// TODO Auto-generated catch block
										e.printStackTrace();
										
										return;
									}
								}
					              
				     
				}
			    
				Btn_next.setOnClickListener(new OnClickListener() 
				{
					
					@Override
					public void onClick(View v) {
						// TODO Auto-generated method stub
					
						try {
							
						
						Log.e("img_pos : ",""+img_pos);
						
						if (!A_arr_inw_image_2[index_no].equals("") && img_pos == 0) 
						{
							img_pos = 1;
							
							try
			             	{
								byte[] data = null;
								
								imgp.setVisibility(View.VISIBLE);
								data = Base64_ak.decode(A_arr_inw_image_2[index_no]);
								
								  imgp.setImageBitmap(BitmapFactory.decodeByteArray(data, 0, data.length));
						           Bitmap bmp= BitmapFactory.decodeByteArray(data, 0, data.length);
						           Bitmap resizedbitmap=Bitmap.createScaledBitmap(bmp, 350, 200, true);
						           imgp.setImageBitmap(resizedbitmap);
								
							} catch (IOException e)
							{
								// TODO Auto-generated catch block
								e.printStackTrace();
								
								
							}
						}
						
						
						
						if (!A_arr_inw_image_3[index_no].equals("") && img_pos == 1) 
						{
							img_pos = 2;
							
							try
			             	{
								byte[] data = null;
								
								imgp.setVisibility(View.VISIBLE);
								data = Base64_ak.decode(A_arr_inw_image_3[index_no]);
								
								  imgp.setImageBitmap(BitmapFactory.decodeByteArray(data, 0, data.length));
						           Bitmap bmp= BitmapFactory.decodeByteArray(data, 0, data.length);
						           Bitmap resizedbitmap=Bitmap.createScaledBitmap(bmp, 350, 200, true);
						           imgp.setImageBitmap(resizedbitmap);
								
							} catch (IOException e)
							{
								// TODO Auto-generated catch block
								e.printStackTrace();
								
							}
						}
						
						} catch (Exception e) {
							// TODO: handle exception
						}	
					}
					
				});
				
				
				
				Btn_prev.setOnClickListener(new OnClickListener() 
				{
					
					@Override
					public void onClick(View v) {
						// TODO Auto-generated method stub
					
						try {
							

						Log.e("img_pos : ",""+img_pos);
						
						if(img_pos == 0)
						{
							return;
						}
						if(img_pos == 1)
						{
							if (!A_arr_inw_image[index_no].equals("")) 
							{
								try
				             	{
									byte[] data = null;
									
									imgp.setVisibility(View.VISIBLE);
									data = Base64_ak.decode(A_arr_inw_image[index_no]);
									
									  imgp.setImageBitmap(BitmapFactory.decodeByteArray(data, 0, data.length));
							           Bitmap bmp= BitmapFactory.decodeByteArray(data, 0, data.length);
							           Bitmap resizedbitmap=Bitmap.createScaledBitmap(bmp, 350, 200, true);
							           imgp.setImageBitmap(resizedbitmap);
									
								} catch (IOException e)
								{
									// TODO Auto-generated catch block
									e.printStackTrace();
									
									
								}
							}
						}
						if(img_pos == 2)
						{
							if (!A_arr_inw_image_2[index_no].equals("")) 
							{
								try
				             	{
									byte[] data = null;
									
									imgp.setVisibility(View.VISIBLE);
									data = Base64_ak.decode(A_arr_inw_image_2[index_no]);
									
									  imgp.setImageBitmap(BitmapFactory.decodeByteArray(data, 0, data.length));
							           Bitmap bmp= BitmapFactory.decodeByteArray(data, 0, data.length);
							           Bitmap resizedbitmap=Bitmap.createScaledBitmap(bmp, 350, 200, true);
							           imgp.setImageBitmap(resizedbitmap);
									
								} catch (IOException e)
								{
									// TODO Auto-generated catch block
									e.printStackTrace();
									
									
								}
							}
						}
						} catch (Exception e) {
							// TODO: handle exception
						}
						
					}
				});
			  
           
           
			
			Btn_exit.setOnClickListener(new OnClickListener() 
			{
				
				@Override
				public void onClick(View v) {
					// TODO Auto-generated method stub
					viewDialog.dismiss();
				}
			});

		}
	 
	    
	    private void Draw_Header_Outward() 
		 {
			// TODO Auto-generated method stub
			  // Setting Header
				tbl_data.removeAllViews();
				
				TableRow tr_head = new TableRow(this);
				tr_head.setId(111);
				//tr_head.setBackgroundColor(Color.DKGRAY);
			//	tr_head.setBackgroundResource(R.drawable.tblbck2);
				
				tr_head.setLayoutParams(new LayoutParams(
				LayoutParams.WRAP_CONTENT,
				LayoutParams.WRAP_CONTENT));
				
				
				final TextView label_1 = new TextView(this);
				//label_1.setId(120);
				label_1.setText("No");
				label_1.setTextColor(Color.WHITE);
				label_1.setBackgroundColor(R.color.Linen);
				label_1.setPadding(5, 5, 5, 5);    
		        tr_head.addView(label_1);// add the column to the table row here
		        
		        
		        final TextView label_2 = new TextView(this);
		      //  label_2.setId(220);
		        label_2.setText("Inward No");
		        label_2.setTextColor(Color.WHITE);
		        label_2.setBackgroundColor(R.color.Linen);
		        label_2.setPadding(5, 5, 5, 5);    
		        tr_head.addView(label_2);// add the column to the table row here

		        
		        final TextView label_41 = new TextView(this);
			      //  label_4.setId(420);
			        label_41.setText("Vehicle Number");
			        label_41.setTextColor(Color.WHITE);
			        label_41.setBackgroundColor(R.color.Linen);
			        label_41.setPadding(5, 5, 5, 5);    
			        tr_head.addView(label_41);// add the column to the table row here
			        
			    
		        final TextView label_3 = new TextView(this);
		     //   label_3.setId(320);
		        label_3.setText("Date");
		        label_3.setTextColor(Color.WHITE);
		        label_3.setBackgroundColor(R.color.Linen);
		        label_3.setPadding(5, 5, 5, 5);    
		        tr_head.addView(label_3);// add the column to the table row here
		        
		        
		        final TextView label_4 = new TextView(this);
		      //  label_4.setId(420);
		        label_4.setText("Time");
		        label_4.setTextColor(Color.WHITE);
		        label_4.setBackgroundColor(R.color.Linen);
		        label_4.setPadding(5, 5, 5, 5);    
		        tr_head.addView(label_4);// add the column to the table row here
		        
		        
		        final TextView label_411 = new TextView(this);
			      //  label_4.setId(420);
			        label_411.setText(" Transfer Stat");
			        label_411.setTextColor(Color.WHITE);
			        label_411.setBackgroundColor(R.color.Linen);
			        label_411.setPadding(5, 5, 5, 5);    
			        tr_head.addView(label_411);// add the column to the table row here
			        		        
		        
			 tr_head.setBackgroundResource(R.drawable.my_tbl_skin);
	        
	        tbl_data.addView(tr_head, new TableLayout.LayoutParams(
	                LayoutParams.FILL_PARENT,
	                LayoutParams.WRAP_CONTENT));
			
		 }
	    
	    
	    
	    public void  get_all_Outward_Data()
		{
						progDailog = ProgressDialog.show(Review_data.this, "Wait", "Loading Details");
			 
			 
						new Thread() {
						public void run() {
						try{
						

						sleep(1000);
						} catch (Exception e) 
						{ 
							
						}
						handler_out.sendEmptyMessage(0);
						progDailog.dismiss(); }
						}.start();
						

		}
	 
	 
	 
	 private Handler handler_out = new Handler() 
	 {
			@Override
			public void handleMessage(Message msg) 
			{
			
				
			
				tbl_data.removeAllViews();
				
				Draw_Header_Outward();
				
				List<Contact_Outward> contacts;
			
					contacts = DB_SES.Get_Outward_Records(str_prj_id, start_date, end_date,Filter_type);
					int lst_size = contacts.size();
					if (lst_size == 0)
					{
						tbl_data.removeAllViews();
						alert_error("No Record of Outward Entry Found");
						return;
					}
					
				
				
				String[] arr_out_no 		= new String[lst_size];
				String[] arr_out_inw_no 	= new String[lst_size];
				String[] arr_out_date 		= new String[lst_size];
				String[] arr_out_time 		= new String[lst_size];
				String[] arr_out_vehicle 	= new String[lst_size];
				String[] arr_out_image 		= new String[lst_size];
				String[] arr_out_t_stat 	= new String[lst_size];
				
				
				if (lst_size == 0)
				{
					if (!str_prj_id.equals("")) 
					{
						alert_error("No Record of Inward Entry Found");
					}
					return;
				}
				else 
				{
					int i = 0;
					int j = 1;
					int r = 0;
					
					
					TextView[] RANK;
					RANK 		= new TextView[lst_size * 8];
					
					for (Contact_Outward cn : contacts) 
			 		 {
						
						arr_out_no[i] 			= cn.get_O_NO();
						arr_out_inw_no[i] 		= cn.get_O_INWARD_NO();
						arr_out_date[i] 		= cn.get_O_DATE();
						arr_out_time[i] 		= cn.get_O_TIME();
						arr_out_vehicle[i] 		= cn.get_O_VEHICLE_NO();
						arr_out_image[i] 		= cn.get_O_SNAP1();
						arr_out_t_stat[i]		= cn.get_O_TRANS_STAT();
					
						 // Create the table row
					       TableRow tr = new TableRow(getApplicationContext());
					       tr.setBackgroundColor(Color.GRAY);       
					       tr.setLayoutParams(new LayoutParams(
					       LayoutParams.FILL_PARENT,
					       LayoutParams.WRAP_CONTENT));
						
						
					       
					       RANK[r] = new TextView(getApplicationContext());	
			    	       RANK[r].setText(arr_out_no[i].toString());
			    	       RANK[r].setPadding(2, 0, 5, 0);
			    	       RANK[r].setTextColor(Color.WHITE);
			    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
			    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
			    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
			    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
			    	       tr.addView(RANK[r]);
			    	       tr.setId(Integer.parseInt(arr_out_no[i]));
			    	       r++;
			    	       
			    	       
			    	       RANK[r] = new TextView(getApplicationContext());	
			    	       RANK[r].setText(arr_out_inw_no[i].toString());
			    	       RANK[r].setPadding(2, 0, 5, 0);
			    	       RANK[r].setTextColor(Color.WHITE);
			    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
			    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
			    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
			    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
			    	       tr.addView(RANK[r]);
			    	       r++;
			    	       
			    	       
			    	       RANK[r] = new TextView(getApplicationContext());	
			    	       RANK[r].setText(arr_out_vehicle[i].toString());
			    	       RANK[r].setPadding(2, 0, 5, 0);
			    	       RANK[r].setTextColor(Color.WHITE);
			    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
			    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
			    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
			    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
			    	       tr.addView(RANK[r]);
			    	       r++;
			    	       
			    	       
			    	       RANK[r] = new TextView(getApplicationContext());	
			    	       RANK[r].setText(arr_out_date[i].toString());
			    	       RANK[r].setPadding(2, 0, 5, 0);
			    	       RANK[r].setTextColor(Color.WHITE);
			    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
			    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
			    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
			    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
			    	       tr.addView(RANK[r]);
			    	       r++;
			    	       
			    	       RANK[r] = new TextView(getApplicationContext());	
			    	       RANK[r].setText(arr_out_time[i].toString());
			    	       RANK[r].setPadding(2, 0, 5, 0);
			    	       RANK[r].setTextColor(Color.WHITE);
			    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
			    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
			    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
			    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
			    	       tr.addView(RANK[r]);
			    	       r++;
			    	       
			    	       RANK[r] = new TextView(getApplicationContext());	
			    	       RANK[r].setText(arr_out_t_stat[i].toString());
			    	       RANK[r].setPadding(2, 0, 5, 0);
			    	       RANK[r].setTextColor(Color.WHITE);
			    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
			    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
			    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
			    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
			    	       tr.addView(RANK[r]);
			    	       r++;
			    	           
			    	       
			    	   
			    	       
			    	       tr.setClickable(true);
			    	       tr.setOnClickListener(Click_listener);
			    	       tr.setOnTouchListener(Touch_listener);
			    	       
			    	       //tr.setOnTouchListener((OnTouchListener) getApplicationContext());
			    	       
			    	       // finally add this to the table row
			    	          
			    	       tbl_data.addView(tr, new TableLayout.LayoutParams(
			       	                    LayoutParams.FILL_PARENT,
			       	                    LayoutParams.WRAP_CONTENT));
			    	       
			    	       
						
						j++;
			 			i++;
			 	      }
					
					
					
					A_arr_inw_no 		= arr_out_no;
					A_arr_inw_image 	= arr_out_image;
					A_arr_inw_image_2 	= arr_out_image;
					
			
				}
				

			}
			};
			
			
			
			
			  public void  get_all_Gen_Outward_Data()
				{
								progDailog = ProgressDialog.show(Review_data.this, "Wait", "Loading Details");
					 
					 
								new Thread() {
								public void run() {
								try{
								

								sleep(1000);
								} catch (Exception e) 
								{ 
									
								}
								handler_G_out.sendEmptyMessage(0);
								progDailog.dismiss(); }
								}.start();
								

				}
			 
			 
			 
			 private Handler handler_G_out = new Handler() 
			 {
					@Override
					public void handleMessage(Message msg) 
					{
					
						
					
						tbl_data.removeAllViews();
						
						Draw_Header_Gen_Outward();
						
						List<Contact_General_Outward> contacts;
					
							contacts = DB_SES.Get_All_GENERAL_OUTWARD_data(str_prj_id,start_date,end_date,Filter_type);
							
							int lst_size = contacts.size();
							if (lst_size == 0)
							{
								tbl_data.removeAllViews();
								alert_error("No Record of General Outward Entry Found");
								return;
							}
							
						
						
						String[] arr_out_no 		= new String[lst_size];
						String[] arr_out_remark 	= new String[lst_size];
						String[] arr_out_date 		= new String[lst_size];
						String[] arr_out_time 		= new String[lst_size];
						String[] arr_out_vehicle 	= new String[lst_size];
						String[] arr_out_image 		= new String[lst_size];
						String[] arr_out_t_stat 	= new String[lst_size];
						
						
						if (lst_size == 0)
						{
							if (!str_prj_id.equals("")) 
							{
								alert_error("No Record of Inward Entry Found");
							}
							return;
						}
						else 
						{
							int i = 0;
							int j = 1;
							int r = 0;
							
							
							TextView[] RANK;
							RANK 		= new TextView[lst_size * 8];
							
							for (Contact_General_Outward cn : contacts) 
					 		 {
								
								arr_out_no[i] 			= cn.get_G_O_NO();
								arr_out_remark[i] 		= cn.get_G_O_REMARK();
								arr_out_date[i] 		= cn.get_G_O_DATE();
								arr_out_time[i] 		= cn.get_G_O_TIME();
								arr_out_vehicle[i] 		= cn.get_G_O_VEHICLE_NO();
								arr_out_image[i] 		= cn.get_G_O_SNAP1();
								arr_out_t_stat[i]		= cn.get_G_O_TRANS_STAT();
							
								 // Create the table row
							       TableRow tr = new TableRow(getApplicationContext());
							       tr.setBackgroundColor(Color.GRAY);       
							       tr.setLayoutParams(new LayoutParams(
							       LayoutParams.FILL_PARENT,
							       LayoutParams.WRAP_CONTENT));
								
								
							       
							       RANK[r] = new TextView(getApplicationContext());	
					    	       RANK[r].setText(arr_out_no[i].toString());
					    	       RANK[r].setPadding(2, 0, 5, 0);
					    	       RANK[r].setTextColor(Color.WHITE);
					    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
					    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
					    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
					    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
					    	       tr.addView(RANK[r]);
					    	       tr.setId(Integer.parseInt(arr_out_no[i]));
					    	       r++;
					    	       
					    	       
					    	       RANK[r] = new TextView(getApplicationContext());	
					    	       RANK[r].setText(arr_out_vehicle[i].toString());
					    	       RANK[r].setPadding(2, 0, 5, 0);
					    	       RANK[r].setTextColor(Color.WHITE);
					    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
					    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
					    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
					    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
					    	       tr.addView(RANK[r]);
					    	       r++;
					    	       
					    	       
					    	       RANK[r] = new TextView(getApplicationContext());	
					    	       RANK[r].setText(arr_out_date[i].toString());
					    	       RANK[r].setPadding(2, 0, 5, 0);
					    	       RANK[r].setTextColor(Color.WHITE);
					    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
					    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
					    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
					    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
					    	       tr.addView(RANK[r]);
					    	       r++;
					    	       
					    	       
					    	       RANK[r] = new TextView(getApplicationContext());	
					    	       RANK[r].setText(arr_out_time[i].toString());
					    	       RANK[r].setPadding(2, 0, 5, 0);
					    	       RANK[r].setTextColor(Color.WHITE);
					    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
					    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
					    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
					    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
					    	       tr.addView(RANK[r]);
					    	       r++;
					    	       
					    	       RANK[r] = new TextView(getApplicationContext());	
					    	       RANK[r].setText(arr_out_remark[i].toString());
					    	       RANK[r].setPadding(2, 0, 5, 0);
					    	       RANK[r].setTextColor(Color.WHITE);
					    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
					    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
					    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
					    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
					    	       tr.addView(RANK[r]);
					    	       r++;
					    	       
					    	       RANK[r] = new TextView(getApplicationContext());	
					    	       RANK[r].setText(arr_out_t_stat[i].toString());
					    	       RANK[r].setPadding(2, 0, 5, 0);
					    	       RANK[r].setTextColor(Color.WHITE);
					    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
					    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
					    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
					    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
					    	       tr.addView(RANK[r]);
					    	       r++;
					    	       
					    	       tr.setClickable(true);
					    	       tr.setOnClickListener(Click_listener);
					    	       tr.setOnTouchListener(Touch_listener);
					    	       
					    	       //tr.setOnTouchListener((OnTouchListener) getApplicationContext());
					    	       
					    	       // finally add this to the table row
					    	          
					    	       tbl_data.addView(tr, new TableLayout.LayoutParams(
					       	                    LayoutParams.FILL_PARENT,
					       	                    LayoutParams.WRAP_CONTENT));
					    	    
								j++;
					 			i++;
					 	      }
							
							
							
							A_arr_inw_no 		= arr_out_no;
							A_arr_inw_image 	= arr_out_image;
							A_arr_inw_image_2 	= arr_out_image;
							
					
						}
						

					}
					};
					
					
					
					   private void Draw_Header_Gen_Outward() 
						 {
							// TODO Auto-generated method stub
							  // Setting Header
								tbl_data.removeAllViews();
								
								TableRow tr_head = new TableRow(this);
								tr_head.setId(111);
								//tr_head.setBackgroundColor(Color.DKGRAY);
							//	tr_head.setBackgroundResource(R.drawable.tblbck2);
								
								tr_head.setLayoutParams(new LayoutParams(
								LayoutParams.WRAP_CONTENT,
								LayoutParams.WRAP_CONTENT));
								
								
								final TextView label_1 = new TextView(this);
								//label_1.setId(120);
								label_1.setText("No");
								label_1.setTextColor(Color.WHITE);
								label_1.setBackgroundColor(R.color.Linen);
								label_1.setPadding(5, 5, 5, 5);    
						        tr_head.addView(label_1);// add the column to the table row here
						        
						        
						        final TextView label_2 = new TextView(this);
						      //  label_2.setId(220);
						        label_2.setText("Vehicle No");
						        label_2.setTextColor(Color.WHITE);
						        label_2.setBackgroundColor(R.color.Linen);
						        label_2.setPadding(5, 5, 5, 5);    
						        tr_head.addView(label_2);// add the column to the table row here

						            
						        
						        final TextView label_3 = new TextView(this);
						     //   label_3.setId(320);
						        label_3.setText("Date");
						        label_3.setTextColor(Color.WHITE);
						        label_3.setBackgroundColor(R.color.Linen);
						        label_3.setPadding(5, 5, 5, 5);    
						        tr_head.addView(label_3);// add the column to the table row here
						        
						        
						        final TextView label_4 = new TextView(this);
						      //  label_4.setId(420);
						        label_4.setText("Time");
						        label_4.setTextColor(Color.WHITE);
						        label_4.setBackgroundColor(R.color.Linen);
						        label_4.setPadding(5, 5, 5, 5);    
						        tr_head.addView(label_4);// add the column to the table row here
						        
						        
						        final TextView label_411 = new TextView(this);
							      //  label_4.setId(420);
							        label_411.setText(" Remark ");
							        label_411.setTextColor(Color.WHITE);
							        label_411.setBackgroundColor(R.color.Linen);
							        label_411.setPadding(5, 5, 5, 5);    
							        tr_head.addView(label_411);// add the column to the table row here
							    
							        
							        
						        final TextView label_4111 = new TextView(this);
							      //  label_4.setId(420);
							        label_4111.setText("Transfer Stat");
							        label_4111.setTextColor(Color.WHITE);
							        label_4111.setBackgroundColor(R.color.Linen);
							        label_4111.setPadding(5, 5, 5, 5);    
							        tr_head.addView(label_4111);// add the column to the table row here
								    
							 tr_head.setBackgroundResource(R.drawable.my_tbl_skin);
					        
					        tbl_data.addView(tr_head, new TableLayout.LayoutParams(
					                LayoutParams.FILL_PARENT,
					                LayoutParams.WRAP_CONTENT));
							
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
										 
									 }
									 
									btn_date.setText(str_selected_date);
									
									viewDialog.dismiss();
								}
							});
							
							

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
							     
								 
								 txt_todate.setTypeface(tf);
								 txt_todate.setText("तारीख से");
								 
								 txt_fromdate.setTypeface(tf);
								 txt_fromdate.setText("तारीख तक");
								 
								 btn_date_clear.setTypeface(tf);
								 btn_date_clear.setText("रीसेट");
								 
							        
							        
							 }
							 else
							 {
								 tf = Typeface.MONOSPACE;
							 }
						}	
						
						 public Boolean Send_Other_Device_Outward_Data()
							{
								Boolean inw = false;
								Global g = Global.getInstance();
								
								List<Contact_Outward> contacts = DB_SES.Get_Pending_Outward_of_Other_Device(g.getIMEI());    
								
							      int lst_size = contacts.size();
							      
							  	
							      if (lst_size == 0) 
							      {
							    	  No_oth_outward = true;  
							      }
					    		
							  	 String[] str_inw_no	= new String[contacts.size()];
							  	 String[] str_outw_no  	= new String[contacts.size()];
							  	 String[] str_imei 	 	= new String[contacts.size()];
							  	 
							  	int i = 0;
					    		 for (Contact_Outward cn : contacts) 
					    		 {						    			 
					    			 
					    			 str_inw_no[i]		= cn.get_O_INWARD_NO();
					    			 str_imei[i]		= cn.get_O_IMEI_OF_INW();	
					    			 str_outw_no[i]		= cn.get_O_NO();
					    			 
					    			 i++;
					    		 }
							      
					    		 WS_Call ws = new WS_Call();
					    		 for (int j = 0; j < str_imei.length; j++) 
					    		 {
					    			 ws.Update_Other_Device_Outwards(str_imei[j], str_inw_no[j]);						    			 
					    		 }
					    		 
					    		 DB_SES.Update_Outward_Stat(str_outw_no,str_imei);
					    		 
					    		 
					    		 // Delete Updated Records of Others Inward Entry
					    		 for (int j = 0; j < str_imei.length; j++) 
					    		 {
									DB_SES.DELETE_INWARD_OTHERS_DATA(str_imei[j], str_inw_no[j]);
					    		 }
							      
									    return true;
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
									c.add(Calendar.MONTH, -2);  // number of days to add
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
							    		int tot_field = 17 * lst_size;
							    		
							    		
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
							    	        	
								    	        Arr_Inward_Bck[j]  = cn.get_I_SNAP3(); // 12
								    	        j++;
											}
							    	        else
							    	        {
							    	        	
							    	        	Arr_Inward_Bck[j]  = "NULL"; // 12
								    	        j++;
							    	        }
							    	        
							    	        
							    	        
							    	        
							    	        Arr_Inward_Bck[j]  = cn.get_I_PRJ_ID(); // 13
							    	        j++;
							    	        
							    	        
							    	        // Supp Name
							    	        
							    	        Arr_Inward_Bck[j]  = cn.get_I_SUPP_NAME(); // 14
							    	        j++;
							    	        
							    	        // Stat Name
							    	        
							    	        Arr_Inward_Bck[j]  = cn.get_I_STAT(); // 15
							    	        j++;
							    	        
							    	        Arr_Inward_Bck[j]  = Get_Current_Version(); // 16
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
										    			return true;
									    		 }
									    		 else
									    		 {
									    			 return false;
									    		 }
									    
							    	}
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
									c.add(Calendar.MONTH, -2);  // number of days to add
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
							    		int tot_field = 11 * lst_size;
							    		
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
							    	        
							    	        Arr_Outward_Bck[j]  = Get_Current_Version(); // 10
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
								    		 
								    		 res = "OK";
								    		 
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
					    
						
						public void  Check_Data()
						{


										progDailog = ProgressDialog.show(Review_data.this, "Wait", "Uploading Data");
																			
										
										new Thread() {
										public void run() {
										try
										{
										
											
										sleep(1000);
										} catch (Exception e) 
										{ 
											alert_error("Sync  Unsuccessfull");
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
									Boolean bln_Uploaded = false;
									Send_Other_Device_Outward_Data();
								   
									
									if (StrUpload == "") 
									{
										return;
									} 
									else if (StrUpload == "I") 
									{
										// Send Inward Data Periodically
										   List<Contact_Inward> contacts = DB_SES.Get_Pending_INWARD();     
										      int lst_size = contacts.size();
										      
										      if (lst_size == 0 ) 
										      {
										    	  bln_Uploaded = true;
										    		No_inw_rec_found 			= true;
										      }
										      else
										      {
										    	  while (lst_size > 0) 
											      {
										    		  
										    		  bln_Uploaded = Send_Inward_Data();  
											    	  
											    	  contacts = DB_SES.Get_Pending_INWARD();     
												      lst_size = contacts.size();
													
											      }

										      }

									}
									else if (StrUpload == "O")
									{
										 // Send Outward Data Periodically
										   List<Contact_Outward> contacts2 = DB_SES.Get_Pending_Outward();     
										      int lst_size2 = contacts2.size();
										      
										      if (lst_size2 == 0 ) 
										      {
										    	   bln_Uploaded = true;										    	  
										    		No_out_rec_found 			= true;
										      }
										      else
										      {
										    	  while (lst_size2 > 0) 
											      {
										    		  
										    		  
										    		  bln_Uploaded = Send_Outward_Data();  
											    	  
											    	  contacts2 = DB_SES.Get_Pending_Outward();     
												      lst_size2 = contacts2.size();
													
											      }

										      }
									}
									else if (StrUpload == "GO")
									{
										 // Send GENERAL Outward Data Periodically
										   List<Contact_General_Outward> contacts3 = DB_SES.Get_Pending_General_Outward();     
										      int lst_size3 = contacts3.size();
										      
										      if (lst_size3 == 0 ) 
										      {
										    	  bln_Uploaded = true;
										    		No_Gen_out_rec_found 		= true;
										      }
										      else
										      {
										    	  while (lst_size3 > 0) 
											      {
										    		  bln_Uploaded  = Send_General_Outward_Data();  
											    	  
										    		  contacts3 = DB_SES.Get_Pending_General_Outward();     
										    		  lst_size3 = contacts3.size();
													
											      }

										      }										
									}
									else if (StrUpload == "II")
									{
										
										// Send INWARD IMAGES Data Periodically
										   List<Contact_Inward> contacts4 = DB_SES.Get_Pending_INWARD_IMAGES();     
										      int lst_size4 = contacts4.size();
										      
										      if (lst_size4 == 0 ) 
										      {
										    	  bln_Uploaded = true;
										    		No_inw_rec_img_found 		= true;
										      }
										      else
										      {
										    	  while (lst_size4 > 0) 
											      {
										    		  bln_Uploaded = Send_Inward_Images();  
											    	  
										    		  contacts4 = DB_SES.Get_Pending_INWARD_IMAGES();     
										    		  lst_size4 = contacts4.size();
													
											      }

										      }
									}
									else if (StrUpload == "OI")
									{
										   // Send_Outward_Images Data Periodically
										   List<Contact_Outward> contacts5 = DB_SES.Get_Pending_Outward_Images();     
										      int lst_size5 = contacts5.size();
										      
										      if (lst_size5 == 0 ) 
										      {
										    	  bln_Uploaded = true;
										    		No_out_rec_IMG_found  		= true;
										      }
										      else
										      {
										    	  while (lst_size5 > 0) 
											      {
										    		  bln_Uploaded = Send_Outward_Images();  
											    	  
										    		  contacts5 = DB_SES.Get_Pending_Outward_Images();     
										    		  lst_size5 = contacts5.size();
													
											      }

										      }
										
									}
									else if (StrUpload == "GOI")
									{
										   // Send_General_Outward_Images Data Periodically
										   List<Contact_General_Outward> contacts6 = DB_SES.Get_Pending_General_Outward_Images();     
										      int lst_size6 = contacts6.size();
										      
										      if (lst_size6 == 0 ) 
										      {
										    	  bln_Uploaded = true;
										    		No_Gen_out_rec_IMG_found 	= true;
										      }
										      else
										      {
										    	  while (lst_size6 > 0) 
											      {
										    		  bln_Uploaded = Send_General_Outward_Images();  
											    	  
										    		  contacts6 = DB_SES.Get_Pending_General_Outward_Images();     
										    		  lst_size6 = contacts6.size();
													
											      }

										      }
									}
								   
								   	
										if(bln_Uploaded == true)
										{
											alert_error("Data Uploaded Successfully");
											tbl_data.removeAllViews();
											spn_select_operation.setSelection(0);
											spn_filteration.setSelection(0);
											return;
										}
										
								}
						 };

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
									c.add(Calendar.MONTH, -1);  // number of days to add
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
							    		int tot_field = 10 * lst_size;
							    		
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
							    		int tot_field = 7 * lst_size;
							    		Arr_Sended_Inward_images = new String[tot_field];
							    		
							    	
							    		int i = 0;
							    		int j = 0;
							    		 for (Contact_Inward cn : contacts) 
							    		 {
							    			 
							    			 Arr_Sended_Inward_images[j]  = cn.get_I_IMEI(); // 1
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
							    	        	
							    	        	  Arr_Sended_Inward_images[j]  = cn.get_I_SNAP3(); // 5
									    	        j++;
											}
							    	        else
							    	        {
							    	        	
							    	        	  Arr_Sended_Inward_images[j]= "NULL"; // 5
								    	        j++;
							    	        }
							    	        
							    	        
							    	        Arr_Sended_Inward_images[j]  = cn.get_I_STAT(); // 3
							    	        
							    	        
							    	        
							    	        j++;
							    	        
							    	        
							    	        
							    	        i++;
							    	        
							    	       
							    	      }
							    		 
							    		 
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
										    		 
										    		 
										    		 res = "OK";
										    		 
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

							  
							    public void alert_error_Network(String err_str) 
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
							            alertbox.setIcon(R.drawable.no_network);
							            
							        alertbox.setButton("Ok", new DialogInterface.OnClickListener() 
							        {
							            public void onClick(DialogInterface arg0, int arg1) 
							            {
							            	Intent i = new Intent(getApplicationContext(),
													Menu.class);
											startActivity(i);
							            }
							        });
							        alertbox.show();
									
								}
							
}

