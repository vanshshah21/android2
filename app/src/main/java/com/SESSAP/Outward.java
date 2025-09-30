package com.SESSAPNEW;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import com.SESSAPNEW.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnKeyListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.db.Contact_Inward;
import com.db.Contact_Prj;
import com.db.DatabaseHandler_Dashboard;
import com.global.Global;
/*
	Created By : 
	Aakash K Kambad
	SourcePro InfoTech Pvt Ltd 
*/
public class Outward extends Activity implements OnClickListener
{
	
	Button 
	btn_back,
	btn_disp_all,
	btn_without_inward_no;
	
	ProgressDialog progDailog;
	EditText edt_outward_po_no;
	Spinner spn_outward_po_number;
	TableLayout tbl_data;
	 Global g;
	
	

	public String[] ARR_SUPP_NO;
	
	public String[] ARR_INW_NO;
	public String[] ARR_INW_VEHICLE;
	public String[] ARR_INW_DATE;
	public String[] ARR_INW_TIME;
	public String[] ARR_INW_IMEI;
	
	//public String str_po_id 		= "";
	public String str_supp_name 	= "";
	
	public String str_prj_id 	= "";
	public String str_prj_name 	= "";
	public String str_prj_code 	= "";
	
	TextView txt_outward_label; 
	
	int postion;
	
	Boolean chk_first_load = true;
	
	TextView txt_click_info,txt_supp,txt_or;
	
	
	DatabaseHandler_Dashboard DB_SES = new DatabaseHandler_Dashboard(this);
	 @Override
	    public void onCreate(Bundle savedInstanceState)
	 {
	        super.onCreate(savedInstanceState);
	        setContentView(R.layout.outward);
	        
	        // Binding Controls
	        spn_outward_po_number 	= (Spinner)findViewById(R.id.spn_outward_po_no);
	        edt_outward_po_no		= (EditText)findViewById(R.id.edt_outward_po_no);
	        tbl_data 				= (TableLayout) findViewById(R.id.tbl_inward_data);
	        btn_disp_all			= (Button)findViewById(R.id.btn_outward_disp_all);
	        btn_back				= (Button)findViewById(R.id.btn_outward_bck);
	        btn_without_inward_no	= (Button)findViewById(R.id.btn_outward_without_inward_no);
	        txt_outward_label       = (TextView)findViewById(R.id.txt_outward_label);
	        
	        
	        txt_supp     			= (TextView)findViewById(R.id.txt_outward_supp);
	        txt_or     				= (TextView)findViewById(R.id.txt_outward_or);
	        
	        
	        edt_outward_po_no.setFocusable(false);
	        
	        g = Global.getInstance();
	        
	        set_lan();
	        
	        Check_App_Expiry();
	      
	        
	        if (g.getCurr_Prj_ID().equals("")) 
	        {
	        	Select_Project();
	        	
			}
	        else
	        {
	        	str_prj_id			 = g.getCurr_Prj_ID();
	        	str_prj_name		 = g.getCurr_Prj_Name();
	        	str_prj_code		 = g.getCurr_Prj_Code();
	        	
	        	
	        	
			     
		        
	        	txt_outward_label.setText("Outward Data for : "+str_prj_code);
	        	
	        	
	        }
	        
	        btn_without_inward_no.setOnClickListener(new OnClickListener()
	        {
				
				@Override
				public void onClick(View v) 
				{
					// TODO Auto-generated method stub
					
					DB_SES.close();
					finish();
					
					Intent i = new Intent(getApplicationContext(),
							Outward_entry_without_inward.class);
					startActivity(i);
					finish();
					
				}
			});
	        
	        
	        
	        
	        btn_back.setOnClickListener(new OnClickListener()
	        {
				
				@Override
				public void onClick(View v) 
				{
					// TODO Auto-generated method stub
					str_supp_name = "";
					
					g.setCurr_Prj_ID("");
			        g.setCurr_Prj_Name("");
			        
			        
					DB_SES.close();
					finish();
					
					  
					
					Intent i = new Intent(getApplicationContext(),
							Menu.class);
					startActivity(i);
					
				}
			});
	        
	        
	        btn_disp_all.setOnClickListener(new OnClickListener()
	        {
				
				@Override
				public void onClick(View v) 
				{
					// TODO Auto-generated method stub
					str_supp_name = "";
					spn_outward_po_number.setSelection(0);
					get_all_Inward_Data();
				}
			});
	        
	        
	        edt_outward_po_no.setOnKeyListener(new OnKeyListener()
		     {
					
					public boolean onKey(View v, int keyCode, KeyEvent event) 
					{
						// TODO Auto-generated method stub
						switch (keyCode)
						{
						case KeyEvent.KEYCODE_ENTER:
							if (keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)
							{
								if (!validate_PO_NO())
								{
									alert_error("Invalid Supplier");
									edt_outward_po_no.setText("");
									edt_outward_po_no.requestFocus();
								}
								else
								{
									//edt_inward_invoice_no.requestFocus();
								}
							}
							break;

						default:
							break;
						}
						
						
						return false;
					}
				});
	    
	        spn_outward_po_number.setOnItemSelectedListener(new OnItemSelectedListener() 
		     {

				@Override
				public void onItemSelected(AdapterView<?> arg0, View arg1,
						int arg2, long arg3) 
				{
					// TODO Auto-generated method stub
					
					
					
					
					if (!str_prj_id.equals("")) 
					{
						if (spn_outward_po_number.getSelectedItem().equals("Select Supplier")) 
						{
							edt_outward_po_no.setText("Select Supplier");
							return;
						}
						else
						{
							edt_outward_po_no.setText(ARR_SUPP_NO[spn_outward_po_number.getSelectedItemPosition()]);
							str_supp_name = spn_outward_po_number.getSelectedItem().toString();
							get_all_Inward_Data();
						}
						
					}
					
					
					
				}

				@Override
				public void onNothingSelected(AdapterView<?> arg0) 
				{
					// TODO Auto-generated method stub
					
				}
		    	 
		    	 
			});
		     

	       
	        
	        load_data();
	        
           
	       
	      
	     	
	    }
	 
	 
	 
	 private void load_data() 
	 {
		// TODO Auto-generated method stub
		  // Setting Header
			
			TableRow tr_head = new TableRow(this);
			//tr_head.setId(111);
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
	        
	        
	        
	        final TextView label_41 = new TextView(this);
		      //  label_4.setId(420);
		        label_41.setText("IMEI");
		        label_41.setTextColor(Color.WHITE);
		        label_41.setBackgroundColor(R.color.Linen);
		        label_41.setPadding(5, 5, 5, 5);    
		        tr_head.addView(label_41);// add the column to the table row here
		        
		        
	      
	        
	        
		 tr_head.setBackgroundResource(R.drawable.my_tbl_skin);
         
         tbl_data.addView(tr_head, new TableLayout.LayoutParams(
                 LayoutParams.FILL_PARENT,
                 LayoutParams.WRAP_CONTENT));
		
	 }



	public void  get_PO_Data()
		{
						progDailog = ProgressDialog.show(Outward.this, "Wait", "Loading Details");
			 
			 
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
		
		 private Handler handler = new Handler() {
				@Override
				public void handleMessage(Message msg) {
				
					
					
					
					String[] contacts = DB_SES.Get_All_Supp_for_outward(str_prj_id);
					
					int lst_size = contacts.length;
					
					
					String[] arr_supp_name = new String[lst_size + 1];
					
					arr_supp_name[0] = "Select Supplier";
					
					if (lst_size == 0)
					{
						spn_outward_po_number.setEnabled(false);
						edt_outward_po_no.setEnabled(false);
						alert_error("No Inward Entry Found For Outward");
					
						return;
					}
					else 
					{
						spn_outward_po_number.setEnabled(true);
						edt_outward_po_no.setEnabled(true);
						
						int i = 1;
						for (int j = 0; j < lst_size; j++) 
						{
				 	        arr_supp_name[i] = contacts[j];				 			
				 			i++;
				 	      }
						
					
				
					}
					
					
					
					ARR_SUPP_NO 	= 	arr_supp_name;
					
					

			  		ArrayAdapter<String> spn_adp = new ArrayAdapter<String>(Outward.this,   android.R.layout.simple_spinner_item,arr_supp_name);
			  		spn_adp.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // The drop down view
				     
				    spn_outward_po_number.setAdapter(spn_adp);
				 //   spn_outward_po_number.setSelection(1);

				}
				};
				
				
				
				
				 public void  get_all_Inward_Data()
					{
									progDailog = ProgressDialog.show(Outward.this, "Wait", "Loading Details");
						 
						 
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
							
							load_data();
							
							List<Contact_Inward> contacts;
							if (str_supp_name.equals(""))
							{
								contacts = DB_SES.Get_Stat_I_Records(str_prj_id);
								int lst_size = contacts.size();
								if (lst_size == 0)
								{
									alert_error("No Record of Inward Entry Found");
									return;
								}
								
							}
							else
							{
								contacts = DB_SES.Get_Stat_I_Records_By_SUPP(str_supp_name,str_prj_id);
								int lst_size = contacts.size();
								if (lst_size == 0)
								{
									alert_error("No Record of Inward Entry Found From Selected Supplier");
									return;
								}
							}
							
							     
							int lst_size = contacts.size();
							
							
							
							String[] arr_inw_no 		= new String[lst_size];
							String[] arr_inw_vehicle 	= new String[lst_size];
							String[] arr_inw_date 		= new String[lst_size];
							String[] arr_inw_time 		= new String[lst_size];
							String[] arr_inw_imei 		= new String[lst_size];
							
							
							String[] all_data 			= new String[lst_size + 1]; 
							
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
								all_data[0]  = "No"  + "   " + "Vehicle No"  + "   " + "Date"  + "   " +  "Time";
								
								TextView[] RANK;
								RANK 		= new TextView[lst_size * 5];
								
								int id_no = 0;
								
								for (Contact_Inward cn : contacts) 
						 		 {
						 	        
									arr_inw_no[i] = cn.get_I_NO();
									arr_inw_vehicle[i] = cn.get_I_VEHICLE_NO();
									arr_inw_date[i] = cn.get_I_DATE();
									arr_inw_time[i] = cn.get_I_TIME();
									arr_inw_imei[i] = cn.get_I_IMEI();
									
									all_data[j]  = arr_inw_no[i]  + "   " + arr_inw_vehicle[i]  + "   " + arr_inw_date[i]  + "   " +  arr_inw_time[i];
									
									
									 // Create the table row
								       TableRow tr = new TableRow(getApplicationContext());
								       tr.setBackgroundColor(Color.GRAY);       
								       tr.setLayoutParams(new LayoutParams(
								       LayoutParams.FILL_PARENT,
								       LayoutParams.WRAP_CONTENT));
									
								      
									
									
								       String inw_no = "";
								       if (!arr_inw_imei[i].equals(g.getIMEI())) 
								       {
								    	   inw_no = "* ";
								       }
								       else
								       {
								    	   inw_no = "";
								       }
								       
								       RANK[r] = new TextView(getApplicationContext());	
						    	       RANK[r].setText(inw_no + arr_inw_no[i].toString());
						    	       RANK[r].setPadding(2, 0, 5, 0);
						    	       RANK[r].setTextColor(Color.WHITE);
						    	       RANK[r].setBackgroundResource(R.drawable.my_shape_file);
						    	       RANK[r].setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
						    	       RANK[r].setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, 50));
						    	       RANK[r].setGravity(Gravity.CENTER_VERTICAL);
						    	       tr.addView(RANK[r]);
						    	       tr.setId(id_no);
						    	       id_no++;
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
						    	       RANK[r].setText(arr_inw_imei[i].toString());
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
						
							}
							
							
							ARR_INW_NO 		= arr_inw_no;
							ARR_INW_VEHICLE = arr_inw_vehicle;
							ARR_INW_DATE 	= arr_inw_date;
							ARR_INW_TIME 	= arr_inw_time;
							ARR_INW_IMEI	= arr_inw_imei;
							
							
							
					  		ArrayAdapter<String> spn_adp = new ArrayAdapter<String>(Outward.this,   android.R.layout.simple_spinner_item,all_data);
					  		spn_adp.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // The drop down view
						     
					  		

						}
						};
						
					
				
				
				public boolean  validate_PO_NO()
				{
					Boolean chk = false;
					if (edt_outward_po_no.getText().toString().equals(""))
					{
							chk = true;
							return true;
					}
					else
					{
						if (ARR_SUPP_NO.length == 0)
						{
							//alert_error("Sync PO First");
							chk = false;
							return false;
						}
						else
						{
							boolean bl_chk = false;
							for (int i = 0; i < ARR_SUPP_NO.length; i++) 
							{
								if (edt_outward_po_no.getText().toString().equals(ARR_SUPP_NO[i].toString())   )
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
					}
					return chk;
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


				@Override
				public void onClick(View v) {
					// TODO Auto-generated method stub
					
				}

				OnTouchListener Touch_listener = new OnTouchListener() 
				{
					
					@Override
					public boolean onTouch(View v, MotionEvent event) 
					{
						// TODO Auto-generated method stub
						
						
						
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
				        // whatever you want
				    	int sel_col = v.getId();
				    	
				    	/*
				    	  	public String[] ARR_SUPP_NO;	
							public String[] ARR_INW_NO;
							public String[] ARR_INW_VEHICLE;
							public String[] ARR_INW_DATE;
							public String[] ARR_INW_TIME;
							public String[] ARR_INW_IMEI;
				    	 
				    	 */
				    	
				    	
				    	
				    	g.set_Outward_i_no(ARR_INW_NO[sel_col]);
				    	g.set_Outward_imei_no(ARR_INW_IMEI[sel_col]);
				    	
				    	
						Intent i1 = new Intent(getApplicationContext(),
								Outward_entry.class);
						startActivity(i1);
						
						
				    }
				};
				
				
			
				
			
				
				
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
			        	
					 	Global g = Global.getInstance();
				        g.setCurr_Prj_ID(prj_id[0]);
				        g.setCurr_Prj_Name(prj_name[0]);
				        g.setCurr_Prj_Code(prj_code[0]);
				        str_prj_id = prj_id[0];	      
				        str_prj_name = prj_name[0];
				        str_prj_code = prj_code[0];
				        
				        // Function To get PO data from Local DB
				        get_PO_Data();
					     
				        
				        
				        txt_outward_label.setText("Outward Data for : "+str_prj_code);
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
					 
					 
					 	
					 	Global g = Global.getInstance();
				        g.setCurr_Prj_ID(prj_id[postion]);
				        g.setCurr_Prj_Name(prj_name[postion]);
				        g.setCurr_Prj_Code(prj_code[postion]);
				        str_prj_id 		= prj_id[postion];	      
				        str_prj_name 	= prj_name[postion];
				        str_prj_code 	= prj_code[postion];
				        
				        // Function To get PO data from Local DB
				        get_PO_Data();
				        
				        
				        txt_outward_label.setText("Outward Data for : "+str_prj_code);
				        
				        Intent i = new Intent(getApplicationContext(),
								Outward.class);
						startActivity(i);
				        
				        
					 dialog.cancel();
					 }
					});
					AlertDialog alert_dialog = singlechoicedialog.create();
					alert_dialog.show();

					// set defult select value
					alert_dialog.getListView().setItemChecked(postion, true);
				}
						
					
				public void set_lan() 
				{
					Global G_lang = Global.getInstance();
					
					 String str_selected_lan = G_lang.get_App_Language();
					 Typeface tf;
					 if (str_selected_lan.equals("Hindi")) 
					 {
						 // Setting Hindi Font
						 tf = Typeface.createFromAsset(getAssets(), "font/MANGAL.TTF");
					      
						 
						 btn_disp_all.setTypeface(tf);
						 btn_disp_all.setText("तमाम आवक सूचि");
						 
						 btn_without_inward_no.setTypeface(tf);
						 btn_without_inward_no.setText("आवक के बिना जावक");
						 
						
						 txt_supp.setTypeface(tf);
						 txt_supp.setText("प�?रदायक  च�?नें");
						 
						 
						 txt_or.setTypeface(tf);
						 txt_or.setText("अथवा");
						     
					        
					 }
					 else
					 {
						 tf = Typeface.MONOSPACE;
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
									
									
									Intent i = new Intent(getApplicationContext(),
											Menu.class);
									startActivity(i);
									
									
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

}
