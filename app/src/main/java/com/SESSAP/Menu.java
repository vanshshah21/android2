package com.SESSAPNEW;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.FileChannel;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import com.SESSAPNEW.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.StatFs;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Window;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableLayout.LayoutParams;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.db.Contact_General_Outward;
import com.db.Contact_INWARD_POITM;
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
public class Menu extends Activity {

	public static final int DIALOG_DOWNLOAD_PROGRESS = 0;
	private ProgressDialog mProgressDialog;

	TextView txt_main_lbl;

	TelephonyManager Tel;
	MyPhoneStateListener MyListener;

	String file_dwn_path;
	Global g;

	Button btn_inward, btn_exit, btn_about, btn_dev_int, btn_transfer_data,
			btn_outward, btn_review, btn_general_outward, btn_lang, btn_update,
			btn_Notification, btn_help;

	StringArraySerializer SArrDeviceIMEI = new StringArraySerializer();
	StringArraySerializer SArrinwno = new StringArraySerializer();
	StringArraySerializer SArr_bln_POWise = new StringArraySerializer();
	StringArraySerializer SArr_PO_Itm = new StringArraySerializer();

	String[] ArrDeviceIMEI;
	String[] Arrinwno;
	String[] Arr_bln_POWise;
	String[] Arr_PO_Itm;

	String Str_Responce = "";

	int postion;

	public String str_prj_id = "";
	public String str_prj_name = "";
	public String str_prj_code = "";

	Global G_Lang;
	String my_imei = "";
	String[] Arr_Sended_Inward_No;
	String[] Arr_Sended_Inward_IMEI;
	String[] Arr_Sended_Inward_images;
	String[] Arr_Sended_Outward_No;
	String[] Arr_Sended_Outward_images;
	String[] Arr_Sended_General_Outward_No;

	StringArraySerializer arr_inw = new StringArraySerializer();
	StringArraySerializer stringArray_buk = new StringArraySerializer();
	StringArraySerializer arr_OUTW = new StringArraySerializer();
	StringArraySerializer arr_INW_IMG = new StringArraySerializer();
	StringArraySerializer arr_GEN_OUTW = new StringArraySerializer();

	ProgressDialog progDailog, progDailog_outward;

	String res_frm_server = "";
	String res_frm_server_out = "";
	String res_frm_server_out_GEN = "";
	String res_frm_server_INW_IMG = "";
	String res_frm_server_OUT_IMG = "";

	String bck_path = "";

	String str_rnd_no;
	String[] str_Arr_Inward_no;
	StringArraySerializer str_Arr_Inward_Data;

	String str_OUT_rnd_no;
	String[] str_Arr_Outward_no;
	StringArraySerializer str_Arr_Outward_Data;

	String str_GEN_OUT_rnd_no;
	String[] str_Arr_GEN_Outward_no;
	StringArraySerializer str_Arr_GEN_Outward_Data;

	Boolean No_inw_rec_found;
	Boolean No_inw_rec_img_found;
	Boolean No_out_rec_found;
	Boolean No_out_rec_IMG_found;
	Boolean No_Gen_out_rec_IMG_found;
	Boolean No_Gen_out_rec_found;
	Boolean No_oth_outward;

	Context context;

	DatabaseHandler_Dashboard DB_SES = new DatabaseHandler_Dashboard(this);

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.menu);
		// Thread.setDefaultUncaughtExceptionHandler(new
		// TopExceptionHandler(this));

		g = Global.getInstance();
		btn_inward = (Button) findViewById(R.id.btn_menu_inward);
		btn_exit = (Button) findViewById(R.id.btn_menu_exit);
		btn_about = (Button) findViewById(R.id.btn_menu_about);
		btn_dev_int = (Button) findViewById(R.id.btn_menu_device_int);
		btn_transfer_data = (Button) findViewById(R.id.btn_menu_transfer_data);
		btn_outward = (Button) findViewById(R.id.btn_menu_outward);
		btn_review = (Button) findViewById(R.id.btn_menu_review_data);
		btn_general_outward = (Button) findViewById(R.id.btn_menu_general_outward);
		btn_lang = (Button) findViewById(R.id.btn_menu_lang);
		btn_update = (Button) findViewById(R.id.btn_menu_chk_update);
		btn_Notification = (Button) findViewById(R.id.btn_menu_notification);
		btn_help = (Button) findViewById(R.id.btn_menu_help);
		txt_main_lbl = (TextView) findViewById(R.id.txt_menu_main_lbl);

		try {
			String app_ver = this.getPackageManager().getPackageInfo(
					this.getPackageName(), 0).versionName;
			txt_main_lbl.setText("JMC SES " + app_ver);

		} catch (NameNotFoundException e) {
			Intent i1 = new Intent(getApplicationContext(), Menu.class);
			startActivity(i1);
		}

		Check_App_LaunchDate();
		Check_App_Expiry();

		// btn_lang.setVisibility(View.GONE);
		// btn_update.setVisibility(View.GONE);
		// btn_Notification.setVisibility(View.GONE);
		// btn_help.setVisibility(View.GONE);

		context = getApplicationContext();

		No_inw_rec_found = false;
		No_out_rec_found = false;
		No_Gen_out_rec_found = false;
		No_oth_outward = false;

		try {
			long int_memory = get_Internal_Available_Space();
			if (int_memory < 10) {
				alert_error("Internal Memory Very Low\n" + "Only " + int_memory
						+ " MB left\n"
						+ "Please Transfer Data & Cleanup unused Data");
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		Global g = Global.getInstance();
		G_Lang = Global.getInstance();
		my_imei = g.getIMEI();

		Check_Error();

		Check_Update();

		Set_lan();

		

		InstallBarcodeApp();

		/*
		 * g = Global.getInstance();
		 * 
		 * if(g.get_bln_Starting()) { Select_Project();
		 * g.set_bln_Starting(false); }
		 */

		btn_help.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {

				Select_Project();
				/*
				 * Intent i1 = new Intent(getApplicationContext(), Gcm.class);
				 * startActivity(i1);
				 */

			}
		});

		btn_Notification.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				AlertDialog alertbox = new AlertDialog.Builder(Menu.this)
						.create();
				alertbox.setTitle("Message");
				alertbox.setMessage("Do you want to Transfer ?");
				alertbox.setIcon(R.drawable.sucess);

				alertbox.setButton("Yes",
						new DialogInterface.OnClickListener() {
							public void onClick(DialogInterface arg0, int arg1) {
								try {

									Calendar Dates = Calendar.getInstance();
									SimpleDateFormat CDate = new SimpleDateFormat(
											"dd-MM-yyyy");
									String CUR_DATE = CDate.format(Dates
											.getTime());

									Calendar Times = Calendar.getInstance();
									SimpleDateFormat CTime = new SimpleDateFormat(
											"HH:mm:ss a");
									String CUR_TIME1 = CTime.format(Times
											.getTime());

									String Cur_Times = CUR_TIME1
											.replace(":", ".").toString()
											.trim();

									String additionalInfo = "";
									boolean chk_cre_folder = false;

									additionalInfo = my_imei + "_" + CUR_DATE
											+ "_" + Cur_Times.trim().toString();

									System.out.println("=========> Date 1 => "
											+ additionalInfo);

									File sd = Environment
											.getExternalStorageDirectory();
									File data = Environment.getDataDirectory();

									if (sd.canWrite()) {
										File SESDatabase = new File(Environment
												.getExternalStorageDirectory()
												+ "/SESSAP_Database");

										if (!SESDatabase.exists()) {
											if (SESDatabase.mkdir()) {
												// directory is created;
												chk_cre_folder = true;
											}
										} else {
											chk_cre_folder = true;
										}
										if (chk_cre_folder == true) {
											String currentDBPath = "/data/com.SESSAPNEW/databases/db_ses.db";
											String backupDBPath = "/SESSAP_Database/"
													+ additionalInfo + ".db";
											File currentDB = new File(data,
													currentDBPath);
											File backupDB = new File(sd,
													backupDBPath);

											String Fpath = "/SESSAP_Database/";
											File path = new File(sd, Fpath);
											if (currentDB.exists()) {
												if (path.exists()) {
													File[] files = path
															.listFiles();
													for (int i = 0; i < files.length; i++) {
														// you can do what you
														// want here
														files[i].delete();
													}
												}

												FileChannel src = new FileInputStream(
														currentDB).getChannel();
												FileChannel dst = new FileOutputStream(
														backupDB).getChannel();
												dst.transferFrom(src, 0,
														src.size());
												src.close();
												dst.close();
												Toast.makeText(
														getApplicationContext(),
														"Database Transferred Successfully ",
														Toast.LENGTH_SHORT)
														.show();

											} else {
												alert_error_Report("File does not exist.");

											}
										} else {
											alert_error_Report("Memory Card not writable, backup aborted");

										}
									}
								} catch (Exception ex) {
									alert_error_Report("Error backing up database to Memory Card.");

									return;
								}
							}
						});

				alertbox.setButton2("No",
						new DialogInterface.OnClickListener() {
							public void onClick(DialogInterface arg0, int arg1) {
								return;
							}
						});

				alertbox.show();

			}

		});

		btn_update.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				ActivityManager am = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
				Server_Version_Check();
				am.killBackgroundProcesses("com.domobile.applock");
			}
		});

		btn_lang.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				Select_lan();

			}
		});

		btn_general_outward.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				Intent i1 = new Intent(getApplicationContext(),
						General_outward_entry.class);
				startActivity(i1);

			}
		});

		btn_transfer_data.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				if (isNetworkConnected()) {
					Check_Data();
				} else {
					if (!isNetworkConnected()) {
						alert_error_Network("No Internet Connection Found");
					}
				}
			}
		});

		btn_review.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				Intent i1 = new Intent(getApplicationContext(),
						Review_data.class);
				startActivity(i1);
			}
		});

		btn_about.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				try {
					// Get_Signal_Strength();
					// Get_Signal_Strength();
					Get_Signal_Strength();
				} catch (Exception e) {
					// TODO: handle exception
				}

				DisplayMetrics dm = new DisplayMetrics();
				getWindowManager().getDefaultDisplay().getMetrics(dm);
				int width = dm.widthPixels;
				int height = dm.heightPixels;

				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

				Global G = Global.getInstance();

				String str_ver = Get_Current_Version();
				// akrv123
				alert_error_aboutus("JMC SES App Ver : " + str_ver
						+ " (Beta)\n\n" + "Created By : "
						+ "SourcePro Infotech Pvt Ltd");
				// "Wifi Speed : " + G.get_Net_Stat_WIFI() + "\n" +
				// "GSM Speed  : " + G.get_Net_Stat_GSM() + "\n" );

			}
		});

		btn_inward.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				Intent i1 = new Intent(getApplicationContext(), Inward.class);
				startActivity(i1);

			}
		});

		btn_outward.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				Intent i1 = new Intent(getApplicationContext(), Outward.class);
				startActivity(i1);

			}
		});

		btn_dev_int.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				Intent i1 = new Intent(getApplicationContext(),
						Devicemenu.class);
				startActivity(i1);

			}
		});

		btn_exit.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				alert_error_exit("");

				/*
				 * try { copyDataBase(); } catch (IOException e) { // TODO
				 * Auto-generated catch block e.printStackTrace(); }
				 */
			}
		});

	}

	public String Get_Random_Number() {
		String str_rnd, str_date, str_time, str_random_number;

		// Logic for Random Number
		Random rand = new Random();
		int num = rand.nextInt(100);
		str_rnd = String.valueOf(num);

		// Get Current Date
		Calendar c = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
		String formattedDate = df.format(c.getTime());
		str_date = formattedDate;
		// ---------------------------------------------------------

		// Get Current Time
		Calendar c1 = Calendar.getInstance();
		// SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
		SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
		String formattedDate1 = df1.format(c1.getTime());
		str_time = formattedDate1;
		// ---------------------------------------------------------

		str_random_number = str_rnd + "/" + str_date + "/" + str_time;

		return str_random_number;
	}

	public Boolean Send_Inward_PO_Item_Data() {
		Log.e("Send_Inward_PO_Item_Data", "Send_Inward_PO_Item_Data");

		try {

			List<Contact_INWARD_POITM> contacts;
			// SENDING INWARD PO WISE ITEMS

			contacts = DB_SES.Get_INWARD_PO_Items();
			int lst_size = contacts.size();
			//String serviceName = Context.TELEPHONY_SERVICE;
			//TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
			//String str_IMEI = m_telephonyManager.getDeviceId();

			Global g = Global.getInstance();
			String str_IMEI = g.getIMEI();

			if (lst_size == 0) {
				Log.e("lst_size 0", "lst_size 0");
				return true;
			} else {
				/*
				 * ArrDeviceIMEI = new String[lst_size]; Arrinwno = new
				 * String[lst_size]; Arr_bln_POWise = new String[lst_size];
				 * Arr_PO_Itm = new String[lst_size];
				 */

				int j = 0;
				for (Contact_INWARD_POITM cn : contacts) {
					/*
					 * ArrDeviceIMEI[j] = cn.get_PODEVIMEI().toString();
					 * Arrinwno[j] = cn.get_POINWNO().toString();
					 * Arr_bln_POWise[j] = cn.get_PO_Powise().toString();
					 * Arr_PO_Itm[j] = cn.get_PO_POITM().toString();
					 */

					String[] tmpArr = new String[1];
					tmpArr[0] = cn.get_PO_POITM().toString();
					SArr_PO_Itm.clear();
					SArr_PO_Itm = get_serilize_array(tmpArr);

					WS_Call wsInwardPO = new WS_Call();
					wsInwardPO.Send_Inward_PO_ITM(str_IMEI, Integer.parseInt(cn
							.get_POINWNO().toString()), cn.get_PO_Powise()
							.toString(), SArr_PO_Itm);

					j++;
				}

				DB_SES.Del_All_INWARD_PO_ITM();

				/*
				 * SArrDeviceIMEI = get_serilize_array(ArrDeviceIMEI); SArrinwno
				 * = get_serilize_array(Arrinwno); SArr_bln_POWise =
				 * get_serilize_array(Arr_bln_POWise); SArr_PO_Itm =
				 * get_serilize_array(Arr_PO_Itm);
				 * 
				 * Log.e("Inward PO Itm Data Arr Size",""+String.valueOf(Arr_PO_Itm
				 * .length));
				 * 
				 * WS_Call wsInwardPO = new WS_Call(); Str_Responce =
				 * wsInwardPO.Send_Offline_Inward_PO_ITM( SArrDeviceIMEI,
				 * SArrinwno, SArr_bln_POWise, SArr_PO_Itm);
				 * 
				 * Log.e("Str_Responce",""+String.valueOf(Str_Responce));
				 */
				/*
				 * if (Str_Responce.equals("OK")) {
				 * DB_SES.Del_All_INWARD_PO_ITM(); return true; } else { return
				 * false; }
				 */
				return true;
			}

		} catch (Exception e) {
			return false;
		}
	}

	public Boolean Send_Inward_Data() {

		Boolean inw = false;

		try {
			Calendar c1 = Calendar.getInstance();
			SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
			String CUR_DATE = df1.format(c1.getTime());

			// dd-MMM-yyyy
			// "yyyy-MM-dd

			String dt = CUR_DATE; // Start date
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar c = Calendar.getInstance();
			c.setTime(sdf.parse(dt));
			c.add(Calendar.MONTH, -2); // number of days to add
			dt = sdf.format(c.getTime()); // dt is now the new date

			// DELETE FROM tbl_inward where I_DATE <= Date('2012-11-26')
			DB_SES.DELETE_INWARD_OLD_DATA(dt);

		} catch (Exception e) {
			// TODO: handle exception
		}

		Boolean bool_Grt_50 = false;

		List<Contact_Inward> contacts = DB_SES.Get_Pending_INWARD();
		int lst_size = contacts.size();
		Log.e("lst_size", "" + lst_size);
		Arr_Sended_Inward_No = new String[lst_size];
		Arr_Sended_Inward_IMEI = new String[lst_size];

		if (lst_size == 0) {
			// alert_error("No Pending Records Found");
			No_inw_rec_found = true;
			return true;
		} else {
			int tot_field = 21 * lst_size;

			final String rnd_no = Get_Random_Number();
			String[] Arr_Inward_Bck = new String[tot_field];
			int i = 0;
			int j = 0;
			for (Contact_Inward cn : contacts) {

				Arr_Inward_Bck[j] = rnd_no; // 1
				j++;

				Arr_Inward_Bck[j] = cn.get_I_IMEI(); // 2
				Arr_Sended_Inward_IMEI[i] = cn.get_I_IMEI();
				j++;

				Arr_Inward_Bck[j] = cn.get_I_NO(); // 3
				Arr_Sended_Inward_No[i] = cn.get_I_NO();
				j++;

				Arr_Inward_Bck[j] = cn.get_I_DATE(); // 4
				j++;

				Arr_Inward_Bck[j] = cn.get_I_TIME(); // 5
				j++;

				if (cn.get_I_PO_ID().toString().trim().equals("")) {

					Arr_Inward_Bck[j] = "0"; // 6
					j++;
				} else {

					Arr_Inward_Bck[j] = cn.get_I_PO_ID(); // 6
					j++;
				}

				Arr_Inward_Bck[j] = cn.get_I_DRIVER_NAME(); // 7
				j++;

				Arr_Inward_Bck[j] = cn.get_I_PO_TYPE(); // 8
				j++;

				Arr_Inward_Bck[j] = cn.get_I_INVOICE_NO(); // 9
				j++;

				Arr_Inward_Bck[j] = cn.get_I_VEHICLE_NO(); // 10
				j++;

				if (cn.get_I_SNAP1().length() > 0) {

					Arr_Inward_Bck[j] = cn.get_I_SNAP1(); // 11
					j++;
				} else {

					Arr_Inward_Bck[j] = "NULL"; // 11
					j++;
				}

				if (cn.get_I_SNAP2().length() > 0) {

					Arr_Inward_Bck[j] = cn.get_I_SNAP2(); // 12
					j++;
				} else {

					Arr_Inward_Bck[j] = "NULL"; // 12
					j++;
				}

				if (cn.get_I_SNAP3().length() > 0) {

					Arr_Inward_Bck[j] = cn.get_I_SNAP3(); // 13
					j++;
				} else {

					Arr_Inward_Bck[j] = ""; // 13
					j++;
				}

				Arr_Inward_Bck[j] = cn.get_I_PRJ_ID(); // 14
				j++;

				// Supp Name

				Arr_Inward_Bck[j] = cn.get_I_SUPP_NAME(); // 15
				j++;

				// Stat Name

				Arr_Inward_Bck[j] = cn.get_I_STAT(); // 16
				j++;

				Arr_Inward_Bck[j] = Get_Current_Version(); // 17
				j++;

				Arr_Inward_Bck[j] = cn.get_I_PONO(); // 18
				j++;

				Arr_Inward_Bck[j] = cn.get_I_SAPDOCNO(); // 18
				j++;

				Arr_Inward_Bck[j] = cn.get_I_CONSIGNMENT(); // 18
				j++;

				Arr_Inward_Bck[j] = cn.get_I_MAT_DESC(); // 18
				j++;

				i++;
			}

			arr_inw.clear();

			arr_inw = get_serilize_array(Arr_Inward_Bck);

			str_rnd_no = rnd_no;
			str_Arr_Inward_no = Arr_Sended_Inward_No;
			str_Arr_Inward_Data = arr_inw;

			WS_Call ws = new WS_Call();
			String res = ws.Send_Inward_Bck(str_Arr_Inward_Data);

			res_frm_server = res;

			ws.Send_save_conformation(str_rnd_no);
			DB_SES.Update_Inward_Stat(Arr_Sended_Inward_No,
					Arr_Sended_Inward_IMEI);

		}
		return true;
	}

	public Boolean Send_Outward_Data() {
		try {

			try {
				Calendar c1 = Calendar.getInstance();
				SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
				String CUR_DATE = df1.format(c1.getTime());

				// dd-MMM-yyyy
				// "yyyy-MM-dd

				String dt = CUR_DATE; // Start date
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				Calendar c = Calendar.getInstance();
				c.setTime(sdf.parse(dt));
				c.add(Calendar.MONTH, -2); // number of days to add
				dt = sdf.format(c.getTime()); // dt is now the new date

				// DELETE FROM tbl_inward where I_DATE <= Date('2012-11-26')
				DB_SES.DELETE_OUTWARD_OLD_DATA(dt);

			} catch (Exception e) {
				// TODO: handle exception
			}

			List<Contact_Outward> contacts = DB_SES.Get_Pending_Outward();
			int lst_size = contacts.size();

			Arr_Sended_Outward_No = new String[lst_size];
			String[] Arr_IMEI = new String[lst_size];
			int int_Oth_Dev_Inward_Count = 0;

			if (lst_size == 0) {
				// alert_error("No Pending Records Found");
				No_out_rec_found = true;
				return true;
			} else {
				int tot_field = 11 * lst_size;

				String rnd_no = Get_Random_Number();
				String[] Arr_Outward_Bck = new String[tot_field];
				int i = 0;
				int j = 0;
				for (Contact_Outward cn : contacts) {

					if (!cn.get_O_INWARD_NO().toString().equals("0")) {
						if (!cn.get_O_IMEI_OF_INW().toString()
								.equals(cn.get_O_DEVICE_IMEI().toString())) {
							int_Oth_Dev_Inward_Count += 1;
						}
					}

					Arr_Outward_Bck[j] = rnd_no; // 1
					j++;

					String cur_IMEI = "";

					String O_oth_IMEI = cn.get_O_IMEI_OF_INW();
					String O_my_IMEI = cn.get_O_DEVICE_IMEI();

					if (cn.get_O_IMEI_OF_INW().toString().equals("0")) {
						Arr_IMEI[i] = cn.get_O_DEVICE_IMEI(); // 2
						cur_IMEI = cn.get_O_DEVICE_IMEI();
					} else {
						Arr_IMEI[i] = cn.get_O_IMEI_OF_INW(); // 2
						cur_IMEI = cn.get_O_IMEI_OF_INW();
					}

					Arr_Outward_Bck[j] = cur_IMEI; // 2
					j++;

					Arr_Outward_Bck[j] = cn.get_O_NO(); // 3
					Arr_Sended_Outward_No[i] = cn.get_O_NO();
					j++;

					Arr_Outward_Bck[j] = cn.get_O_PRJ_ID(); // 4
					j++;

					Arr_Outward_Bck[j] = cn.get_O_INWARD_NO(); // 5
					j++;

					Arr_Outward_Bck[j] = cn.get_O_DATE(); // 6
					j++;

					Arr_Outward_Bck[j] = cn.get_O_TIME(); // 7
					j++;

					Arr_Outward_Bck[j] = cn.get_O_VEHICLE_NO(); // 8
					j++;

					Arr_Outward_Bck[j] = cn.get_O_SNAP1(); // 9
					j++;

					Arr_Outward_Bck[j] = "0"; // 9
					j++;

					Arr_Outward_Bck[j] = Get_Current_Version(); // 10
					j++;
					i++;
				}

				arr_OUTW.clear();
				arr_OUTW = get_serilize_array(Arr_Outward_Bck);

				String[] Arr_Other_Dev_Inwards = new String[2 * int_Oth_Dev_Inward_Count];

				i = 0;
				j = 0;
				for (Contact_Outward cn : contacts) {

					if (!cn.get_O_INWARD_NO().toString().equals("0")) {
						if (!cn.get_O_IMEI_OF_INW().toString()
								.equals(cn.get_O_DEVICE_IMEI().toString())) {
							Arr_Other_Dev_Inwards[j] = cn.get_O_IMEI_OF_INW()
									.toString();
							j++;

							Arr_Other_Dev_Inwards[j] = cn.get_O_INWARD_NO()
									.toString();
							j++;
						}
					}
				}

				WS_Call ws = new WS_Call();
				for (j = 0; j < Arr_Other_Dev_Inwards.length; j++) {
					ws.Update_Other_Device_Outwards(Arr_Other_Dev_Inwards[j],
							Arr_Other_Dev_Inwards[j + 1]);
					j++;
				}

				// Transfer_data_OUTWARD(rnd_no, Arr_Sended_Outward_No,
				// arr_OUTW);

				str_OUT_rnd_no = rnd_no;
				str_Arr_Outward_no = Arr_Sended_Outward_No;
				str_Arr_Outward_Data = arr_OUTW;

				String res = ws.Send_Outward_Bck(str_Arr_Outward_Data);

				res = "OK";

				res_frm_server_out = res;
				ws.Send_save_conformation_outward(str_OUT_rnd_no);
				DB_SES.Update_Outward_Stat(str_Arr_Outward_no, Arr_IMEI);

				/*
				 * if (res.equals("OK")) {
				 * ws.Send_save_conformation_outward(str_OUT_rnd_no);
				 * DB_SES.Update_Outward_Stat(str_Arr_Outward_no,Arr_IMEI);
				 * //return true; //
				 * alert_error("Data Transfered Successfully"); }
				 */

			}
		} catch (Exception e) {
			// TODO: handle exception
			return false;
		}
		return true;
	}

	public void alert_error(String err_str) {

		try {
			Uri notification = RingtoneManager
					.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
			Ringtone r = RingtoneManager.getRingtone(getApplicationContext(),
					notification);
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

	public void alert_error_aboutus(String err_str) {

		try {
			Uri notification = RingtoneManager
					.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
			Ringtone r = RingtoneManager.getRingtone(getApplicationContext(),
					notification);
			r.play();
		} catch (Exception e) {
			e.printStackTrace();
		}

		AlertDialog alertbox = new AlertDialog.Builder(this).create();
		// alertbox.setTitle("Alert");
		alertbox.setMessage(err_str);
		// alertbox.setIcon(R.drawable.alert3);

		alertbox.setButton("Ok", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface arg0, int arg1) {

			}
		});
		alertbox.show();
	}

	public void alert_error_Network(String err_str) {
		try {
			Uri notification = RingtoneManager
					.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
			Ringtone r = RingtoneManager.getRingtone(getApplicationContext(),
					notification);
			r.play();
		} catch (Exception e) {
			e.printStackTrace();
		}

		AlertDialog alertbox = new AlertDialog.Builder(this).create();
		alertbox.setTitle("Alert");
		alertbox.setMessage(err_str);
		alertbox.setIcon(R.drawable.no_network);

		alertbox.setButton("Ok", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface arg0, int arg1) {
				Intent i = new Intent(getApplicationContext(), Menu.class);
				startActivity(i);
			}
		});
		alertbox.show();

	}

	public void alert_error_Report(String err_str) {

		try {
			Uri notification = RingtoneManager
					.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
			Ringtone r = RingtoneManager.getRingtone(getApplicationContext(),
					notification);
			r.play();
		} catch (Exception e) {
			e.printStackTrace();
		}

		AlertDialog alertbox = new AlertDialog.Builder(this).create();
		alertbox.setTitle("Error Captured");
		alertbox.setMessage(err_str);
		alertbox.setIcon(R.drawable.criti_err2);

		alertbox.setButton("Ok", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface arg0, int arg1) {

				Intent i = new Intent(getApplicationContext(), Menu.class);
				startActivity(i);
			}
		});
		alertbox.show();

	}

	public StringArraySerializer get_serilize_array(String[] arr_inward) {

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

	public void Loading_Das_Data() {

		progDailog = ProgressDialog.show(Menu.this, "Wait", "Loading Data");

		new Thread() {
			public void run() {
				try {
					sleep(1000);
				} catch (Exception e) {
					alert_error("Loading  Unsuccessfull");
				}
				handler_das.sendEmptyMessage(0);
				progDailog.dismiss();
			}
		}.start();

	}

	private Handler handler_das = new Handler() {

		public void handleMessage(Message msg) {
			Load_Dashboard();
		}
	};

	public void Check_Data() {
		progDailog = ProgressDialog.show(Menu.this, "Wait", "Transfering Data");

		new Thread() {
			public void run() {
				try {

					sleep(1000);
				} catch (Exception e) {
					alert_error("Transfering  Unsuccessfull");
				}
				handler_all.sendEmptyMessage(0);
				progDailog.dismiss();
			}
		}.start();

	}

	private Handler handler_all = new Handler() {
		@Override
		public void handleMessage(Message msg) {

			Boolean cond_1, cond_2, cond_3, cond_4, cond_5, cond_6, cond_7, cond_8;

			cond_1 = false;
			cond_2 = false;
			cond_3 = false;
			cond_4 = false;
			cond_5 = false;
			cond_6 = false;
			cond_7 = false;
			cond_8 = false;

			// cond_1 = Send_Inward_Data();
			// cond_2 = Send_Outward_Data();
			// cond_3 = Send_General_Outward_Data();
			// cond_4 = Send_Inward_Images();
			// cond_5 = Send_Outward_Images();
			// cond_6 = Send_General_Outward_Images();

			cond_7 = Send_Other_Device_Outward_Data();

			// Send Inward Data Periodically
			List<Contact_Inward> contacts = DB_SES.Get_Pending_INWARD();
			int lst_size = contacts.size();
			Log.e("Pending Inward Size", "" + lst_size);
			if (lst_size == 0) {
				cond_1 = true;
				No_inw_rec_found = true;
			} else {
				while (lst_size > 0) {

					cond_1 = Send_Inward_Data();

					contacts = DB_SES.Get_Pending_INWARD();
					lst_size = contacts.size();

				}

			}

			// Send Outward Data Periodically
			List<Contact_Outward> contacts2 = DB_SES.Get_Pending_Outward();
			int lst_size2 = contacts2.size();

			if (lst_size2 == 0) {
				cond_2 = true;
				No_out_rec_found = true;
			} else {
				while (lst_size2 > 0) {

					cond_2 = Send_Outward_Data();

					contacts2 = DB_SES.Get_Pending_Outward();
					lst_size2 = contacts2.size();

				}

			}

			// Send GENERAL Outward Data Periodically
			List<Contact_General_Outward> contacts3 = DB_SES
					.Get_Pending_General_Outward();
			int lst_size3 = contacts3.size();

			if (lst_size3 == 0) {
				cond_3 = true;
				No_Gen_out_rec_found = true;
			} else {
				while (lst_size3 > 0) {
					cond_3 = Send_General_Outward_Data();

					contacts3 = DB_SES.Get_Pending_General_Outward();
					lst_size3 = contacts3.size();

				}

			}

			// Send INWARD IMAGES Data Periodically
			List<Contact_Inward> contacts4 = DB_SES.Get_Pending_INWARD_IMAGES();
			int lst_size4 = contacts4.size();

			if (lst_size4 == 0) {
				cond_4 = true;
				No_inw_rec_img_found = true;
			} else {
				while (lst_size4 > 0) {
					cond_4 = Send_Inward_Images();

					contacts4 = DB_SES.Get_Pending_INWARD_IMAGES();
					lst_size4 = contacts4.size();

				}

			}

			// Send_Outward_Images Data Periodically
			List<Contact_Outward> contacts5 = DB_SES
					.Get_Pending_Outward_Images();
			int lst_size5 = contacts5.size();

			if (lst_size5 == 0) {
				cond_5 = true;
				No_out_rec_IMG_found = true;
			} else {
				while (lst_size5 > 0) {
					cond_5 = Send_Outward_Images();

					contacts5 = DB_SES.Get_Pending_Outward_Images();
					lst_size5 = contacts5.size();

				}

			}

			// Send_General_Outward_Images Data Periodically
			List<Contact_General_Outward> contacts6 = DB_SES
					.Get_Pending_General_Outward_Images();
			int lst_size6 = contacts6.size();

			if (lst_size6 == 0) {
				cond_6 = true;
				No_Gen_out_rec_IMG_found = true;
			} else {
				while (lst_size6 > 0) {
					cond_6 = Send_General_Outward_Images();

					contacts6 = DB_SES.Get_Pending_General_Outward_Images();
					lst_size6 = contacts6.size();

				}

			}

			/*
			 * List<Contact_Outward> contacts = DB_SES.Get_Pending_Outward();
			 * int lst_size = contacts.size();
			 * 
			 * if (lst_size == 0 ) { cond_2 = true; } else { while (lst_size >
			 * 0) { cond_2 = Send_Outward_Data();
			 * 
			 * contacts = DB_SES.Get_Pending_Outward(); lst_size =
			 * contacts.size();
			 * 
			 * }
			 * 
			 * }
			 * 
			 * 
			 * 
			 * cond_3 = Send_General_Outward_Data();
			 * 
			 * List<Contact_Inward> contacts =
			 * DB_SES.Get_Pending_INWARD_IMAGES(); int lst_size =
			 * contacts.size();
			 * 
			 * while (lst_size > 0) { cond_4 = Send_Inward_Images();
			 * 
			 * contacts = DB_SES.Get_Pending_INWARD_IMAGES(); lst_size =
			 * contacts.size();
			 * 
			 * }
			 * 
			 * List<Contact_Outward> contacts =
			 * DB_SES.Get_Pending_Outward_Images(); int lst_size =
			 * contacts.size();
			 * 
			 * while (lst_size > 0) { cond_5 = Send_Outward_Images();
			 * 
			 * contacts = DB_SES.Get_Pending_Outward_Images(); lst_size =
			 * contacts.size();
			 * 
			 * 
			 * }
			 * 
			 * 
			 * cond_6 = Send_General_Outward_Images();
			 * 
			 * cond_7 = Send_Other_Device_Outward_Data();
			 */

			/*
			 * cond_1 = true; cond_2 = true; cond_3 = true; cond_4 = true;
			 * cond_5 = true; cond_6 = true; cond_7 = true;
			 */

			cond_8 = Send_Inward_PO_Item_Data();

			check_transfer_status(cond_1, cond_2, cond_3, cond_4, cond_5,
					cond_6, cond_7, cond_8);

		}
	};

	public void check_transfer_status(Boolean chk1, Boolean chk2, Boolean chk3,
			Boolean chk4, Boolean chk5, Boolean chk6, Boolean chk7, Boolean chk8) {
		No_oth_outward = true;

		if (No_inw_rec_found == true & No_out_rec_found == true
				& No_Gen_out_rec_found == true & No_inw_rec_img_found == true
				& No_out_rec_IMG_found == true
				& No_Gen_out_rec_IMG_found == true & No_oth_outward == true) {

			alert_error("No Pending Records Found");

			No_inw_rec_found = false;
			No_out_rec_found = false;
			No_Gen_out_rec_found = false;
			No_inw_rec_img_found = false;
			No_out_rec_IMG_found = false;
			No_Gen_out_rec_IMG_found = false;
			return;
		}

		if (chk1 == true & chk2 == true & chk3 == true & chk4 == true
				& chk5 == true & chk6 == true) {

			alert_error("Transfer Complete");
			// Play_Music();

		} else if (!chk1) {
			alert_error("Inward Transfer Failed");
		} else if (!chk2) {
			alert_error("Outward Transfer Failed");
		} else if (!chk3) {
			alert_error("General Outward Transfer Failed");
		} else if (!chk4) {
			alert_error("Inward Images Transfer Failed");
		} else if (!chk5) {
			alert_error("Outward Images Transfer Failed");
		} else if (!chk6) {
			alert_error("General Outward Images Transfer Failed");
		}

	}

	public Boolean Send_General_Outward_Data() {

		try {
			Calendar c1 = Calendar.getInstance();
			SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
			String CUR_DATE = df1.format(c1.getTime());

			// dd-MMM-yyyy
			// "yyyy-MM-dd

			String dt = CUR_DATE; // Start date
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar c = Calendar.getInstance();
			c.setTime(sdf.parse(dt));
			c.add(Calendar.MONTH, -1); // number of days to add
			dt = sdf.format(c.getTime()); // dt is now the new date

			// DELETE FROM tbl_inward where I_DATE <= Date('2012-11-26')
			DB_SES.DELETE_GENERAL_OUTWARD_OLD_DATA(dt);

		} catch (Exception e) {
			// TODO: handle exception
		}

		List<Contact_General_Outward> contacts = DB_SES
				.Get_Pending_General_Outward();
		int lst_size = contacts.size();

		Arr_Sended_General_Outward_No = new String[lst_size];
		if (lst_size == 0) {
			// alert_error("No Pending Records Found");
			No_Gen_out_rec_found = true;
			return true;
		} else {
			int tot_field = 21 * lst_size;

			String rnd_no = Get_Random_Number();
			String[] Arr_Outward_Bck = new String[tot_field];

			int i = 0;
			int j = 0;

			for (Contact_General_Outward cn : contacts) {

				Arr_Outward_Bck[j] = rnd_no; // 1
				j++;

				Arr_Outward_Bck[j] = my_imei; // 2
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_NO(); // 3
				Arr_Sended_General_Outward_No[i] = cn.get_G_O_NO();
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_PRJ_ID(); // 4
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_DATE(); // 5
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_TIME(); // 6
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_VEHICLE_NO(); // 7
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_REMARK(); // 8
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_SNAP1(); // 9
				j++;

				Arr_Outward_Bck[j] = Get_Current_Version(); // 10
				j++;

				Log.e("j", "" + j);
				Log.e(" cn.get_G_O_PO_ID()", "" + cn.get_G_O_PO_ID());
				// ------------------------------------------------
				Arr_Outward_Bck[j] = cn.get_G_O_PO_ID(); // 10
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_DRIVER_NAME(); // 11
				j++;

				Arr_Outward_Bck[j] = ""; // 12
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_SUPP_NAME(); // 13
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_SAPDOCNO(); // 14
				j++;

				Arr_Outward_Bck[j] = ""; // 15
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_PO_ID(); // 16
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_PO_NO();// 17
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_SNAP2();// 18
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_GATEPASSNO();// 19
				j++;

				Arr_Outward_Bck[j] = cn.get_G_O_RECIPIENT();// 20
				j++;

				/*
				 * Arr_Outward_Bck[j] = cn.get_G_O_SAPDOCNO();// 18 j++;
				 */

				i++;

			}

			arr_GEN_OUTW.clear();

			arr_GEN_OUTW = get_serilize_array(Arr_Outward_Bck);

			// Transfer_data_OUTWARD(rnd_no, Arr_Sended_Outward_No, arr_OUTW);

			str_GEN_OUT_rnd_no = rnd_no;
			str_Arr_GEN_Outward_no = Arr_Sended_General_Outward_No;
			str_Arr_GEN_Outward_Data = arr_GEN_OUTW;

			WS_Call ws = new WS_Call();
			String res = ws.Send_General_Outward_Bck(str_Arr_GEN_Outward_Data);

			res_frm_server_out_GEN = res;

			/*
			 * if (res.equals("OK")) {
			 */
			ws.Send_save_conformation_general_outward(str_GEN_OUT_rnd_no);
			DB_SES.Update_General_Outward_Stat(str_Arr_GEN_Outward_no);

			// alert_error("Data Transfered Successfully");
			/*
			 * } else { return false; // alert_error("Data Transfered Failed");
			 * 
			 * }
			 */

		}
		return true;
	}

	public Boolean Send_Inward_Images() {
		Boolean inw = false;

		List<Contact_Inward> contacts = DB_SES.Get_Pending_INWARD_IMAGES();
		int lst_size = contacts.size();

		str_Arr_Inward_no = new String[lst_size];
		String[] str_Arr_Inward_IMEI = new String[lst_size];

		if (lst_size == 0) {
			// alert_error("No Pending Records Found");
			No_inw_rec_img_found = true;
			return true;
		} else {
			No_inw_rec_img_found = false;
			int tot_field = 7 * lst_size;
			Arr_Sended_Inward_images = new String[tot_field];

			int i = 0;
			int j = 0;
			for (Contact_Inward cn : contacts) {

				Arr_Sended_Inward_images[j] = cn.get_I_IMEI(); // 1
				j++;

				Arr_Sended_Inward_images[j] = cn.get_I_NO(); // 2
				str_Arr_Inward_no[i] = cn.get_I_NO(); // 2
				str_Arr_Inward_IMEI[i] = cn.get_I_IMEI();

				j++;

				Arr_Sended_Inward_images[j] = cn.get_I_PRJ_ID(); // 3
				j++;

				if (cn.get_I_SNAP1().length() > 0) {

					Arr_Sended_Inward_images[j] = cn.get_I_SNAP1(); // 4
					j++;
				} else {
					Arr_Sended_Inward_images[j] = "NULL"; // 4
					j++;

				}

				if (cn.get_I_SNAP2().length() > 0) {

					Arr_Sended_Inward_images[j] = cn.get_I_SNAP2(); // 5
					j++;
				} else {

					Arr_Sended_Inward_images[j] = "NULL"; // 5
					j++;
				}

				if (cn.get_I_SNAP3().length() > 0) {

					Arr_Sended_Inward_images[j] = cn.get_I_SNAP3(); // 5
					j++;
				} else {

					Arr_Sended_Inward_images[j] = "NULL"; // 5
					j++;
				}

				Arr_Sended_Inward_images[j] = cn.get_I_STAT(); // 3

				j++;

				i++;

			}

			arr_inw.clear();

			arr_inw = get_serilize_array(Arr_Sended_Inward_images);

			arr_INW_IMG = arr_inw;

			WS_Call ws = new WS_Call();
			String res = ws.Send_Inward_Images(arr_inw);

			DB_SES.Update_Inward_Stat(str_Arr_Inward_no, str_Arr_Inward_IMEI);
			/*
			 * if (!res.equals("ERR")) {
			 * DB_SES.Update_Inward_Stat(str_Arr_Inward_no,str_Arr_Inward_IMEI);
			 * // return true; }
			 */

		}
		return true;
	}

	public boolean isNetworkConnected() {
		ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
		NetworkInfo ni = cm.getActiveNetworkInfo();
		if (ni == null) {
			// There are no active networks.
			return false;
		} else
			return true;
	}

	public Boolean Send_Outward_Images() {
		Boolean inw = false;

		List<Contact_Outward> contacts = DB_SES.Get_Pending_Outward_Images();
		int lst_size = contacts.size();

		str_Arr_Outward_no = new String[lst_size];
		String[] Arr_IMEI = new String[lst_size];
		String[] Arr_Inward_no = new String[lst_size];

		if (lst_size == 0) {
			// alert_error("No Pending Records Found");
			No_out_rec_IMG_found = true;
			return true;
		} else {
			No_out_rec_IMG_found = false;
			int tot_field = 4 * lst_size;
			Arr_Sended_Outward_images = new String[tot_field];
			int int_Oth_Dev_Inward_Count = 0;

			int i = 0;
			int j = 0;
			for (Contact_Outward cn : contacts) {
				if (!cn.get_O_INWARD_NO().toString().equals("0")) {
					if (!cn.get_O_IMEI_OF_INW().toString()
							.equals(cn.get_O_DEVICE_IMEI().toString())) {
						int_Oth_Dev_Inward_Count += 1;
					}
				}

				Arr_Sended_Outward_images[j] = cn.get_O_DEVICE_IMEI(); // 1
				j++;

				Arr_Sended_Outward_images[j] = cn.get_O_NO(); // 2
				str_Arr_Outward_no[i] = cn.get_O_NO(); // 2
				j++;

				Arr_Sended_Outward_images[j] = cn.get_O_PRJ_ID(); // 3
				j++;

				Arr_Sended_Outward_images[j] = cn.get_O_SNAP1(); // 5
				j++;

				i++;

			}

			String[] Arr_Other_Dev_Inwards = new String[2 * int_Oth_Dev_Inward_Count];

			i = 0;
			j = 0;
			for (Contact_Outward cn : contacts) {

				if (!cn.get_O_INWARD_NO().toString().equals("0")) {
					if (!cn.get_O_IMEI_OF_INW().toString()
							.equals(cn.get_O_DEVICE_IMEI().toString())) {
						Arr_Other_Dev_Inwards[j] = cn.get_O_IMEI_OF_INW()
								.toString();
						j++;

						Arr_Other_Dev_Inwards[j] = cn.get_O_INWARD_NO()
								.toString();
						j++;

					}
				}
			}

			WS_Call ws = new WS_Call();
			for (j = 0; j < Arr_Other_Dev_Inwards.length; j++) {

				ws.Update_Other_Device_Outwards(Arr_Other_Dev_Inwards[j],
						Arr_Other_Dev_Inwards[j + 1]);
				j++;
			}

			String res = ws
					.Send_Outward_Images(get_serilize_array(Arr_Sended_Outward_images));

			res = "OK";

			if (!res.equals("ERR")) {
				DB_SES.Update_Outward_Stat(str_Arr_Outward_no, Arr_IMEI);
				// return true;
			}
			/*
			 * else { return false; }
			 */

		}
		return true;
	}

	public Boolean Send_General_Outward_Images() 
	{
		Boolean inw = false;

		List<Contact_General_Outward> contacts = DB_SES
				.Get_Pending_General_Outward_Images();
		int lst_size = contacts.size();

		str_Arr_GEN_Outward_no = new String[lst_size];

		if (lst_size == 0) {
			// alert_error("No Pending Records Found");
			No_Gen_out_rec_IMG_found = true;
			return true;
		} else {
			No_Gen_out_rec_IMG_found = false;
			int tot_field = 5 * lst_size;
			Arr_Sended_Outward_images = new String[tot_field];

			int i = 0;
			int j = 0;
			for (Contact_General_Outward cn : contacts) {

				Arr_Sended_Outward_images[j] = my_imei; // 1
				j++;

				Arr_Sended_Outward_images[j] = cn.get_G_O_NO(); // 2
				str_Arr_GEN_Outward_no[i] = cn.get_G_O_NO(); // 2
				j++;

				Arr_Sended_Outward_images[j] = cn.get_G_O_PRJ_ID(); // 3
				j++;

				Arr_Sended_Outward_images[j] = cn.get_G_O_SNAP1(); // 5
				j++;

				Arr_Sended_Outward_images[j] = cn.get_G_O_SNAP2(); // 6
				j++;

				i++;

			}

			WS_Call ws = new WS_Call();
			String res = ws
					.Send_General_Outward_Images(get_serilize_array(Arr_Sended_Outward_images));

			if (!res.equals("ERR")) {
				DB_SES.Update_General_Outward_Stat(str_Arr_GEN_Outward_no);
				// return true;
			}
			/*
			 * else { return false; }
			 */
		}
		return true;
	}

	public Boolean Send_Other_Device_Outward_Data() {
		Boolean inw = false;
		Global g = Global.getInstance();

		List<Contact_Outward> contacts = DB_SES
				.Get_Pending_Outward_of_Other_Device(g.getIMEI());

		int lst_size = contacts.size();

		if (lst_size == 0) {
			No_oth_outward = true;
		}

		String[] str_inw_no = new String[contacts.size()];
		String[] str_outw_no = new String[contacts.size()];
		String[] str_imei = new String[contacts.size()];

		int i = 0;
		for (Contact_Outward cn : contacts) {
			str_inw_no[i] = cn.get_O_INWARD_NO();
			str_imei[i] = cn.get_O_IMEI_OF_INW();
			str_outw_no[i] = cn.get_O_NO();
			i++;
		}

		WS_Call ws = new WS_Call();
		for (int j = 0; j < str_imei.length; j++) {
			ws.Update_Other_Device_Outwards(str_imei[j], str_inw_no[j]);
		}

		DB_SES.Update_Outward_Stat(str_outw_no, str_imei);

		// Delete Updated Records of Others Inward Entry
		for (int j = 0; j < str_imei.length; j++) {
			DB_SES.DELETE_INWARD_OTHERS_DATA(str_imei[j], str_inw_no[j]);
		}

		return true;
	}

	public void Select_lan() {
		final CharSequence[] items = { "Hindi", "English" };
		AlertDialog.Builder builder = new AlertDialog.Builder(Menu.this);
		builder.setTitle("Select Language");
		// builder.setIcon(R.drawable.icon);
		builder.setItems(items, new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface dialog, int item) {
				Toast.makeText(getApplicationContext(),
						"Selected Language is : " + items[item],
						Toast.LENGTH_SHORT).show();

				G_Lang.set_App_Language(items[item].toString());

				finish();

				Intent i1 = new Intent(getApplicationContext(), Menu.class);
				startActivity(i1);

			}
		});
		AlertDialog alert = builder.create();

		alert.show();
	}

	public void Set_lan() {
		String str_selected_lan = G_Lang.get_App_Language();
		Typeface tf;
		if (str_selected_lan.equals("Hindi")) {
			// Setting Hindi Font
			tf = Typeface.createFromAsset(getAssets(), "font/MANGAL.TTF");

			Drawable drw_lang = getResources().getDrawable(
					R.drawable.ico_lang_hindi);
			btn_lang.setCompoundDrawablesWithIntrinsicBounds(null, drw_lang,
					null, null);

			btn_help.setTypeface(tf);
			btn_help.setText("डैशबोर�?ड");

			btn_inward.setTypeface(tf);
			btn_inward.setText("वाहन आवक");

			btn_outward.setTypeface(tf);
			btn_outward.setText("वाहन जावक");

			btn_dev_int.setTypeface(tf);
			btn_dev_int.setText("न�? डेटा");

			btn_general_outward.setTypeface(tf);
			btn_general_outward.setText("सामान�?य जावक");

			btn_transfer_data.setTypeface(tf);
			btn_transfer_data.setText("डेटा भेजें");

			btn_review.setTypeface(tf);
			btn_review.setText("डेटा देखो");

			btn_exit.setTypeface(tf);
			btn_exit.setText("समाप�?ति");

			btn_about.setTypeface(tf);
			btn_about.setText("जानकारी");

			btn_lang.setTypeface(tf);
			btn_lang.setText("भाषा परिवर�?तन");

			btn_update.setTypeface(tf);
			btn_update.setText("नई apk");

			btn_Notification.setTypeface(tf);
			btn_Notification.setText("मेमोरी कार�?ड में डेटा ले");

		} else {
			tf = Typeface.MONOSPACE;
			Drawable drw_lang = getResources().getDrawable(
					R.drawable.ico_lang_eng);
			btn_lang.setCompoundDrawablesWithIntrinsicBounds(null, drw_lang,
					null, null);

		}
	}

	public void alert_error_exit(String err_str) {
		err_str = "Are you sure you want to exit?";

		AlertDialog alertbox = new AlertDialog.Builder(this).create();

		alertbox.setMessage(err_str);
		// alertbox.setIcon(R.drawable.exitss);
		alertbox.setButton2("No", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface arg0, int arg1) {

			}
		});

		alertbox.setButton("Yes", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface arg0, int arg1) {
				DB_SES.close();
				/*
				 * Menu.this.finish(); Intent i = new
				 * Intent(getApplicationContext(), SESActivity.class);
				 * startActivity(i);
				 */
				// finish();
				moveTaskToBack(true);
			}
		});
		alertbox.show();

	}

	public String Get_Current_Version() {
		String ver = "0";
		PackageManager manager = context.getPackageManager();
		PackageInfo info = null;
		try {
			info = manager.getPackageInfo(context.getPackageName(), 0);
		} catch (NameNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		ver = info.versionName;

		return ver;

	}

	public void downloadInstall() {

		try {

			progDailog = ProgressDialog.show(Menu.this, "Please Wait",
					"Downloading APK");
			new Thread() {
				public void run() {
					try {

						sleep(1000);
					} catch (Exception e) {

					}
					handler123.sendEmptyMessage(0);
					progDailog.dismiss();
				}
			}.start();
			// --------------------------------

		} catch (Exception e) {
			// TODO: handle exception
		}

	}

	public void Server_Version_Check() 
	{

		try {

			progDailog = ProgressDialog.show(Menu.this, "Please Wait",
					"Checking Version Information");
			new Thread() {
				public void run() {
					try {

						sleep(2000);
					} catch (Exception e) {

					}
					handler_ver.sendEmptyMessage(0);
					progDailog.dismiss();
				}
			}.start();
			// --------------------------------

		} catch (Exception e) {
			// TODO: handle exception
		}

	}

	Handler handler_ver = new Handler() {
		@Override
		public void handleMessage(Message msg) {

			if (!isNetworkConnected()) {
				alert_error("No Internet Connection Found");
				return;
			}

			// Read Version Name From Server with Reading text file
			String Server_Ver = "";
			String Current_ver = "";
			String tmp_server_Ver = "";
			try {
				// Create a URL for the desired page
				Global G_Get_Ver = Global.getInstance();
				String IP = G_Get_Ver.getServer_IP();
				// IP = "http://180.179.36.89/";
				// IP = "http://192.168.0.224/";
				// IP = "http://10.200.1.56/";

				URL url = new URL(IP + "sessapapk/APKVersion.txt");

				// Read all the text returned by the server
				BufferedReader in = new BufferedReader(new InputStreamReader(
						url.openStream()));
				String str;
				while ((str = in.readLine()) != null) {
					tmp_server_Ver = str;

				}
				in.close();
			} catch (MalformedURLException e) {
			} catch (IOException e) {
			}

			try {
				Server_Ver = tmp_server_Ver.substring(0, 3);
				Float flt_sdf = Float.parseFloat(Server_Ver);

			} catch (Exception e) {
				// Server_Ver = "2.0";
				alert_error("Try Again");
				return;
				// TODO: handle exception
			}
			// Server_Ver = "2.0";
			Current_ver = Get_Current_Version();
			if (Float.parseFloat(Server_Ver) > Float.parseFloat(Current_ver)) {
				// downloadInstall();
				startDownload();
				ActivityManager am = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
				am.killBackgroundProcesses("com.domobile.applock");
			} else {
				alert_error("No update Available");
			}

		}
	};

	Handler handler123 = new Handler() {
		@Override
		public void handleMessage(Message msg) {

			try {
				int count;
				Global G_Get_Ver = Global.getInstance();
				String IP = G_Get_Ver.getServer_IP();

				String str_manufacurer = Build.MANUFACTURER;

				String path = "/mnt/sdcard/mydata/";
				String from = IP + "sessapapk/SESSAP.apk";
				// String from =
				// "http://carwalls.mi9.com/skoda/4469/2001-skoda-octavia-rs-1600x1200-image-1.jpg";

				String newFolder = "/mydata";
				String extStorageDirectory = Environment
						.getExternalStorageDirectory().toString();
				File myNewFolder = new File(extStorageDirectory + newFolder);
				myNewFolder.mkdir();

				path = myNewFolder.toString();

				URL url = new URL(from);
				URLConnection conexion = url.openConnection();
				conexion.connect();
				int lenghtOfFile = conexion.getContentLength(); // Size of file

				InputStream input = new BufferedInputStream(url.openStream());

				String fileName = "SESSAP.apk"; // from.substring(from.lastIndexOf('/')+1,
												// from.length());
				OutputStream output = new FileOutputStream(path + fileName); // save
																				// to
																				// parh
																				// sd
																				// card

				int dwndata = 0;
				byte data[] = new byte[4096];
				while ((count = input.read(data)) != -1) {
					output.write(data, 0, count);
					dwndata += count;

				}

				output.flush();
				output.close();
				input.close();
				MediaPlayer mp;
				/*
				 * for (int i = 0; i < 3; i++) { mp =
				 * MediaPlayer.create(Menu.this, R.raw.beep);
				 * mp.setOnCompletionListener(new OnCompletionListener() {
				 * 
				 * @Override public void onCompletion(MediaPlayer mp) { // TODO
				 * Auto-generated method stub mp.release(); }
				 * 
				 * }); mp.setVolume(1f, 1f); mp.start();
				 * 
				 * ActivityManager am =
				 * (ActivityManager)getSystemService(ACTIVITY_SERVICE);
				 * am.killBackgroundProcesses("com.domobile.applock");
				 * 
				 * Thread.sleep(1000);
				 * 
				 * }
				 */
				ActivityManager am = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
				am.killBackgroundProcesses("com.domobile.applock");

				finish();

				Intent intent = new Intent(Intent.ACTION_VIEW);
				intent.setDataAndType(Uri.fromFile(new File(path + fileName)),
						"application/vnd.android.package-archive");
				startActivity(intent);

				// return;
			} catch (Exception e) {
				// TODO: handle exception
				Toast.makeText(Menu.this, "File has not downloaded. ",
						Toast.LENGTH_LONG).show();
				return;
			}
		}
	};

	private void startDownload() {
		G_Lang = Global.getInstance();
		G_Lang.getServer_IP();

		String url = "http://192.168.0.224/sessapapk/SESSAP.apk";

		new DownloadFileAsync().execute(url);
	}

	@Override
	protected Dialog onCreateDialog(int id) {
		switch (id) {
		case DIALOG_DOWNLOAD_PROGRESS:
			mProgressDialog = new ProgressDialog(this);
			mProgressDialog.setMessage("Downloading SESSAP.apk....");
			mProgressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
			mProgressDialog.setCancelable(false);
			mProgressDialog.show();
			return mProgressDialog;
		default:
			return null;
		}
	}

	class DownloadFileAsync extends AsyncTask<String, String, String> {

		@Override
		protected void onPreExecute() {
			super.onPreExecute();
			showDialog(DIALOG_DOWNLOAD_PROGRESS);
		}

		@Override
		protected String doInBackground(String... aurl) {
			int count;

			try {
				URL url = new URL(aurl[0]);
				URLConnection conexion = url.openConnection();
				conexion.connect();

				int lenghtOfFile = conexion.getContentLength();

				String newFolder = "/mydata";
				String filename = "SESSAP.apk";

				String extStorageDirectory = Environment
						.getExternalStorageDirectory().toString();
				File myNewFolder = new File(extStorageDirectory + newFolder);
				myNewFolder.mkdir();

				String str_path = myNewFolder.toString();

				InputStream input = new BufferedInputStream(url.openStream());
				OutputStream output = new FileOutputStream(str_path + "/"
						+ filename);

				String path = str_path;
				String permission = "666";

				try {
					String command = "chmod " + permission + " " + path;
					Runtime runtime = Runtime.getRuntime();
					runtime.exec(command);
				} catch (IOException e) {
					e.printStackTrace();
				}

				byte data[] = new byte[4096];

				long total = 0;

				while ((count = input.read(data)) != -1) {
					total += count;
					publishProgress("" + (int) ((total * 100) / lenghtOfFile));
					output.write(data, 0, count);

				}

				output.flush();
				output.close();
				input.close();

				finish();

				Intent intent = new Intent(Intent.ACTION_VIEW);
				intent.setDataAndType(
						Uri.fromFile(new File(str_path + "/" + filename)),
						"application/vnd.android.package-archive");
				startActivity(intent);

				Toast.makeText(Menu.this, "File has been downloaded. ",
						Toast.LENGTH_LONG).show();

				mProgressDialog.dismiss();

			} catch (Exception e) {
			}
			return null;

		}

		protected void onProgressUpdate(String... progress) {
			// Log.d("ANDRO_ASYNC",progress[0]);
			mProgressDialog.setProgress(Integer.parseInt(progress[0]));
		}

		@Override
		protected void onPostExecute(String unused) {
			dismissDialog(DIALOG_DOWNLOAD_PROGRESS);

		}
	}

	public void Play_Music() {

		// Get the AudioManager
		AudioManager audioManager = (AudioManager) this
				.getSystemService(Context.AUDIO_SERVICE);
		// Set the volume of played media to maximum.
		audioManager.setStreamVolume(AudioManager.STREAM_MUSIC,
				audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC), 0);

		// play Music
		MediaPlayer mp = MediaPlayer.create(Menu.this, R.raw.beep);
		mp.setOnCompletionListener(new OnCompletionListener() {

			@Override
			public void onCompletion(MediaPlayer mp) {
				// TODO Auto-generated method stub
				mp.release();
			}

		});
		mp.setVolume(1f, 1f);
		mp.start();
		// ------------------------------------
	}

	public void Get_Signal_Strength() {

		ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
		NetworkInfo Info = cm.getActiveNetworkInfo();
		Global g = Global.getInstance();

		if (Info == null || !Info.isConnectedOrConnecting()) {

		} else {
			int netType = Info.getType();
			int netSubtype = Info.getSubtype();

			if (netType == ConnectivityManager.TYPE_WIFI) {

				WifiManager wifiManager = (WifiManager) context
						.getSystemService(Context.WIFI_SERVICE);
				int linkSpeed = wifiManager.getConnectionInfo().getLinkSpeed();

				g.set_Net_Stat_WIFI("" + linkSpeed);
				g.set_Net_Stat_GSM("-");
				// 0 means Good,100 means bad
			} else if (netType == ConnectivityManager.TYPE_MOBILE) {
				g.set_Net_Stat_WIFI("-");
				MyListener = new MyPhoneStateListener();
				Tel = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
				Tel.listen(MyListener,
						PhoneStateListener.LISTEN_SIGNAL_STRENGTHS);
			}
		}

	}

	public long get_Internal_Available_Space() {
		long availableSpace = -1L;
		try {
			StatFs stat = new StatFs(Environment.getDataDirectory().getPath());
			stat.restat(Environment.getDataDirectory().getPath());
			availableSpace = (long) stat.getAvailableBlocks()
					* (long) stat.getBlockSize();
		} catch (Exception e) {
			e.printStackTrace();
		}

		long avail_MB = (availableSpace / 1048576);
		return avail_MB;
	}

	public class TopExceptionHandler implements Thread.UncaughtExceptionHandler {
		public TopExceptionHandler(Activity app) {
			Thread.getDefaultUncaughtExceptionHandler();
		}

		public void uncaughtException(Thread t, Throwable e)

		{
			Global gl = Global.getInstance();

			StackTraceElement[] arr = e.getStackTrace();
			String report = e.toString() + "\n\n";

			/*
			 * report += "--------- Error trace Report ---------\n\n"; for (int
			 * i=0; i<arr.length; i++) { report +=
			 * "    "+arr[i].toString()+"\n"; } report +=
			 * "-------------------------------\n\n"; report +=
			 * "--------- Cause ---------\n\n"; Throwable cause = e.getCause();
			 * if(cause != null) { report += cause.toString() + "\n\n"; arr =
			 * cause.getStackTrace(); for (int i=0; i<arr.length; i++)
			 * 
			 * { report += "    "+arr[i].toString()+"\n";
			 * 
			 * }
			 * 
			 * 
			 * }
			 */

			Intent i = new Intent(getApplicationContext(), Menu.class);

			i.putExtra("ERR_REPORT", report);

			startActivity(i);
			System.exit(0);// If you want to restart activity and want to kill
							// after crash.s

		}

	}

	public void Check_Error() {
		Bundle extras = getIntent().getExtras();
		if (extras != null) {
			try {
				String str_err_header = extras.getString("ERR_REPORT");
				if (!str_err_header.equals("")) {
					alert_error_Report(str_err_header);
				}
			} catch (Exception e) {
				// TODO: handle exception
			}

		}
	}

	public void Check_Update() {
		Bundle extras = getIntent().getExtras();
		if (extras != null) {
			String str_update_ver = extras.getString("AlERT_UPDATE");
			alert_update("New Update of App Ver : " + str_update_ver
					+ " is Available, Please Update App");
		}
	}

	public void alert_update(String err_str) {

		AlertDialog alertbox = new AlertDialog.Builder(this).create();
		alertbox.setTitle("Alert");
		alertbox.setMessage(err_str);
		alertbox.setIcon(R.drawable.ico_update);

		alertbox.setButton("Update", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface arg0, int arg1) {
				ActivityManager am = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
				Server_Version_Check();
				am.killBackgroundProcesses("com.domobile.applock");
			}
		});

		alertbox.setButton2("Cancel", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface arg0, int arg1) {

			}
		});
		alertbox.show();

	}

	private void copyDataBase() throws IOException {

		String DB_NAME = "db_ses.db";
		// Open your local db as the input stream
		String DB_PATH = "/data/data/com.SES/databases/";
		InputStream myInput = this.getAssets().open(DB_NAME);

		// Path to the just created empty db
		String outFileName = DB_PATH + DB_NAME;

		// Open the empty db as the output stream
		OutputStream myOutput = new FileOutputStream(outFileName);

		// transfer bytes from the inputfile to the outputfile
		byte[] buffer = new byte[1024];
		int length;
		while ((length = myInput.read(buffer)) > 0) {
			myOutput.write(buffer, 0, length);
		}
		// Close the streams
		myOutput.flush();
		myOutput.close();
		myInput.close();

		alert_error("Database Copied");

	}

	public String Load_Dashboard() {

		final Dialog viewDialog = // new
									// Dialog(this,android.R.style.Theme_Black_NoTitleBar_Fullscreen);
		new Dialog(this);

		/*
		 * viewDialog.getWindow().setFlags(
		 * WindowManager.LayoutParams.FLAG_FULLSCREEN,
		 * WindowManager.LayoutParams.FLAG_FULLSCREEN);
		 */

		// viewDialog.setTitle("Dashboard Details");
		viewDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

		LayoutInflater li = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		View dialogView = li.inflate(R.layout.dashboard, null);

		viewDialog.setContentView(dialogView);
		viewDialog.show();

		final Button Btn_Close = (Button) dialogView
				.findViewById(R.id.btn_dashboard_close);
		// final Spinner spn_prg = (Spinner) dialogView.
		// findViewById(R.id.spn_dashboard_project);
		final TableLayout tbl_data = (TableLayout) dialogView
				.findViewById(R.id.tbl_dashboard_data);
		final TextView txt_Prj = (TextView) dialogView
				.findViewById(R.id.txt_dashboard_project);

		// Assign Project Code-Value
		txt_Prj.setText("Project : " + str_prj_code + " - " + str_prj_name);
		// Inward Count Details
		int intInward_AD = DB_SES.Get_Count_Inwards_Records(str_prj_id, "AD");
		int intInward_UD = DB_SES.Get_Count_Inwards_Records(str_prj_id, "UD");
		int intInward_UID = DB_SES.Get_Count_Inwards_Records(str_prj_id, "UID");

		// Outward Count Details
		int intOutward_AD = DB_SES.Get_Count_Outward_Records(str_prj_id, "AD");
		int intOutward_UD = DB_SES.Get_Count_Outward_Records(str_prj_id, "UD");
		int intOutward_UID = DB_SES
				.Get_Count_Outward_Records(str_prj_id, "UID");

		// General Outward Count Details
		int intGOutward_AD = DB_SES.Get_Count_GENERAL_OUTWARD_data(str_prj_id,
				"AD");
		int intGOutward_UD = DB_SES.Get_Count_GENERAL_OUTWARD_data(str_prj_id,
				"UD");
		int intGOutward_UID = DB_SES.Get_Count_GENERAL_OUTWARD_data(str_prj_id,
				"UID");

		// Inward Non Transferred
		final TableRow tr = new TableRow(getApplicationContext());
		tr.setClickable(true);
		tr.setLayoutParams(new LayoutParams(LayoutParams.FILL_PARENT,
				LayoutParams.WRAP_CONTENT));
		tr.setBackgroundResource(R.drawable.row_border);

		TextView textview = new TextView(getApplicationContext());
		textview.setTextSize(20.0f);
		textview.setText("Inward Non Transferred");
		textview.setWidth(500);
		textview.setTextColor(Color.parseColor("#ffffff"));
		textview.setMaxLines(1);
		textview.setPadding(10, 0, 0, 0);
		textview.setSingleLine(true);
		tr.addView(textview);

		TextView textview2 = new TextView(getApplicationContext());
		textview2.setTextSize(20.0f);
		textview2.setText("" + String.valueOf(intInward_UD));
		textview2.setWidth(100);
		textview2.setTextColor(Color.parseColor("#ffffff"));
		textview2.setMaxLines(1);
		textview2.setPadding(10, 0, 0, 0);
		textview2.setSingleLine(true);
		tr.addView(textview2);

		tbl_data.addView(tr, new TableLayout.LayoutParams(
				LayoutParams.FILL_PARENT, LayoutParams.WRAP_CONTENT));
		// =====================================================================================================

		// Inward Non Transferred Images
		final TableRow tr3 = new TableRow(getApplicationContext());
		tr3.setClickable(true);
		tr3.setLayoutParams(new LayoutParams(LayoutParams.FILL_PARENT,
				LayoutParams.WRAP_CONTENT));
		tr3.setBackgroundResource(R.drawable.row_border);

		TextView textview3 = new TextView(getApplicationContext());
		textview3.setTextSize(20.0f);
		textview3.setText("Inward Non Transferred Images");
		textview3.setWidth(500);
		textview3.setTextColor(Color.parseColor("#ffffff"));
		textview3.setMaxLines(1);
		textview3.setPadding(10, 0, 0, 0);
		textview3.setSingleLine(true);
		tr3.addView(textview3);

		TextView textview33 = new TextView(getApplicationContext());
		textview33.setTextSize(20.0f);
		textview33.setText("" + String.valueOf(intInward_UID));
		textview33.setWidth(100);
		textview33.setTextColor(Color.parseColor("#ffffff"));
		textview33.setMaxLines(1);
		textview33.setPadding(10, 0, 0, 0);
		textview33.setSingleLine(true);
		tr3.addView(textview33);

		tbl_data.addView(tr3, new TableLayout.LayoutParams(
				LayoutParams.FILL_PARENT, LayoutParams.WRAP_CONTENT));
		// =====================================================================================================

		// Outward Non Transferred
		final TableRow tr4 = new TableRow(getApplicationContext());
		tr4.setClickable(true);
		tr4.setLayoutParams(new LayoutParams(LayoutParams.FILL_PARENT,
				LayoutParams.WRAP_CONTENT));
		tr4.setBackgroundResource(R.drawable.row_border);

		TextView textview4 = new TextView(getApplicationContext());
		textview4.setTextSize(20.0f);
		textview4.setText("Outward Non Transferred");
		textview4.setWidth(500);
		textview4.setTextColor(Color.parseColor("#ffffff"));
		textview4.setMaxLines(1);
		textview4.setPadding(10, 0, 0, 0);
		textview4.setSingleLine(true);
		tr4.addView(textview4);

		TextView textview44 = new TextView(getApplicationContext());
		textview44.setTextSize(20.0f);
		textview44.setText("" + String.valueOf(intOutward_UD));
		textview44.setWidth(100);
		textview44.setTextColor(Color.parseColor("#ffffff"));
		textview44.setMaxLines(1);
		textview44.setPadding(10, 0, 0, 0);
		textview44.setSingleLine(true);
		tr4.addView(textview44);

		tbl_data.addView(tr4, new TableLayout.LayoutParams(
				LayoutParams.FILL_PARENT, LayoutParams.WRAP_CONTENT));
		// =====================================================================================================

		// Outward Non Transferred Images
		final TableRow tr5 = new TableRow(getApplicationContext());
		tr5.setClickable(true);
		tr5.setLayoutParams(new LayoutParams(LayoutParams.FILL_PARENT,
				LayoutParams.WRAP_CONTENT));
		tr5.setBackgroundResource(R.drawable.row_border);

		TextView textview5 = new TextView(getApplicationContext());
		textview5.setTextSize(20.0f);
		textview5.setText("Outward Non Transferred Images");
		textview5.setWidth(500);
		textview5.setTextColor(Color.parseColor("#ffffff"));
		textview5.setMaxLines(1);
		textview5.setPadding(10, 0, 0, 0);
		textview5.setSingleLine(true);
		tr5.addView(textview5);

		TextView textview55 = new TextView(getApplicationContext());
		textview55.setTextSize(20.0f);
		textview55.setText("" + String.valueOf(intOutward_UID));
		textview55.setWidth(100);
		textview55.setTextColor(Color.parseColor("#ffffff"));
		textview55.setMaxLines(1);
		textview55.setPadding(10, 0, 0, 0);
		textview55.setSingleLine(true);
		tr5.addView(textview55);

		tbl_data.addView(tr5, new TableLayout.LayoutParams(
				LayoutParams.FILL_PARENT, LayoutParams.WRAP_CONTENT));
		// =====================================================================================================

		// General Outward Non Transferred
		final TableRow tr6 = new TableRow(getApplicationContext());
		tr6.setClickable(true);
		tr6.setLayoutParams(new LayoutParams(LayoutParams.FILL_PARENT,
				LayoutParams.WRAP_CONTENT));
		tr6.setBackgroundResource(R.drawable.row_border);

		TextView textview6 = new TextView(getApplicationContext());
		textview6.setTextSize(20.0f);
		textview6.setText("General Outward Non Transferred");
		textview6.setWidth(500);
		textview6.setTextColor(Color.parseColor("#ffffff"));
		textview6.setMaxLines(1);
		textview6.setPadding(10, 0, 0, 0);
		textview6.setSingleLine(true);
		tr6.addView(textview6);

		TextView textview66 = new TextView(getApplicationContext());
		textview66.setTextSize(20.0f);
		textview66.setText("" + String.valueOf(intGOutward_UD));
		textview66.setWidth(100);
		textview66.setTextColor(Color.parseColor("#ffffff"));
		textview66.setMaxLines(1);
		textview66.setPadding(10, 0, 0, 0);
		textview66.setSingleLine(true);
		tr6.addView(textview66);

		tbl_data.addView(tr6, new TableLayout.LayoutParams(
				LayoutParams.FILL_PARENT, LayoutParams.WRAP_CONTENT));
		// =====================================================================================================

		// General Outward Non Transferred Images
		final TableRow tr7 = new TableRow(getApplicationContext());
		tr7.setClickable(true);
		tr7.setLayoutParams(new LayoutParams(LayoutParams.FILL_PARENT,
				LayoutParams.WRAP_CONTENT));
		tr7.setBackgroundResource(R.drawable.row_border);

		TextView textview7 = new TextView(getApplicationContext());
		textview7.setTextSize(20.0f);
		textview7.setText("General Outward Non Transferred Images");
		textview7.setWidth(500);
		textview7.setTextColor(Color.parseColor("#ffffff"));
		textview7.setMaxLines(1);
		textview7.setPadding(10, 0, 0, 0);
		textview7.setSingleLine(true);
		tr7.addView(textview7);

		TextView textview77 = new TextView(getApplicationContext());
		textview77.setTextSize(20.0f);
		textview77.setText("" + String.valueOf(intGOutward_UID));
		textview77.setWidth(100);
		textview77.setTextColor(Color.parseColor("#ffffff"));
		textview77.setMaxLines(1);
		textview77.setPadding(10, 0, 0, 0);
		textview77.setSingleLine(true);
		tr7.addView(textview77);

		tbl_data.addView(tr7, new TableLayout.LayoutParams(
				LayoutParams.FILL_PARENT, LayoutParams.WRAP_CONTENT));
		// =====================================================================================================

		Btn_Close.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				viewDialog.cancel();
			}
		});

		return "";

	}

	public void Select_Project() {
		// Take Project Name Header
		List<Contact_Prj> contacts = DB_SES.Get_All_prj();
		int i = 0;
		final String[] prj_name = new String[contacts.size()];
		final String[] prj_id = new String[contacts.size()];
		final String[] prj_code = new String[contacts.size()];

		for (Contact_Prj cn : contacts) {
			prj_id[i] = cn.get_P_PRJ_ID();
			prj_code[i] = cn.get_P_PRJ_CODE();
			prj_name[i] = cn.get_P_PRJ_NAME();
			i++;
		}

		int prj_len = prj_name.length;

		if (prj_len == 1) {

			g = Global.getInstance();
			g.setCurr_Prj_ID(prj_id[0]);
			g.setCurr_Prj_Name(prj_name[0]);
			g.setCurr_Prj_Code(prj_code[0]);
			str_prj_id = prj_id[0];

			str_prj_id = prj_id[0];
			str_prj_code = prj_code[0];
			str_prj_name = prj_name[0];
			Loading_Das_Data();
			return;
		}

		final AlertDialog.Builder singlechoicedialog = new AlertDialog.Builder(
				this);
		singlechoicedialog.setTitle("Select Project for Dashboard");
		singlechoicedialog.setSingleChoiceItems(prj_name, -1,
				new DialogInterface.OnClickListener() {
					public void onClick(DialogInterface dialog, int item) {
						postion = item;

						// get selected value
						String value = prj_name[item].toString();

						g = Global.getInstance();
						g.setCurr_Prj_ID(prj_id[postion]);
						g.setCurr_Prj_Name(prj_name[postion]);
						g.setCurr_Prj_Code(prj_code[postion]);
						str_prj_id = prj_id[postion];

						str_prj_id = prj_id[postion];
						str_prj_code = prj_code[postion];
						str_prj_name = prj_name[postion];
						Loading_Das_Data();

						dialog.cancel();
					}
				});
		AlertDialog alert_dialog = singlechoicedialog.create();
		alert_dialog.show();

		// set defult select value
		alert_dialog.getListView().setItemChecked(postion, true);
	}

	private boolean isAppInstalled(String packageName) {
		PackageManager pm = getPackageManager();
		boolean installed = false;
		try {
			pm.getPackageInfo(packageName, PackageManager.GET_ACTIVITIES);
			installed = true;
		} catch (PackageManager.NameNotFoundException e) {
			installed = false;
		}
		return installed;
	}

	private void InstallBarcodeApp() {
		if (!isAppInstalled("com.google.zxing.client.android")) {
			Toast.makeText(getApplicationContext(),
					"Please Install Barcode Application", Toast.LENGTH_LONG)
					.show();

			String rarPath = "rar/barcode.apk";
			AssetManager assetManager = getAssets();

			InputStream in = null;
			OutputStream out = null;
			try {
				in = assetManager.open(rarPath);
				out = new FileOutputStream("/sdcard/barcode.apk");

				byte[] buffer = new byte[1024];

				int read;
				while ((read = in.read(buffer)) != -1) {

					out.write(buffer, 0, read);

				}

				in.close();
				in = null;

				out.flush();
				out.close();
				out = null;

				Intent intent = new Intent(Intent.ACTION_VIEW);

				intent.setDataAndType(
						Uri.fromFile(new File("/sdcard/barcode.apk")),
						"application/vnd.android.package-archive");

				startActivity(intent);

			} catch (Exception e) {
				e.printStackTrace();
				Toast.makeText(getApplicationContext(), "Error !",
						Toast.LENGTH_LONG).show();
			}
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

					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date strDate = sdf.parse(str);

					Log.e("Expiry Date :", "" + strDate.toString());

					if (new Date().after(strDate)) {
						Log.e("Application Expired", "Application Expired");

						btn_outward.setEnabled(false);
						btn_general_outward.setEnabled(false);
						btn_inward.setEnabled(false);

						// alert_error("Application Expired.Please contact your Administrator.Entry function will be Disabled.");
						Toast.makeText(
								getApplicationContext(),
								"Application Expired.Please contact your Administrator.Entry function will be Disabled.",
								Toast.LENGTH_LONG).show();

					} else {
						btn_outward.setEnabled(true);
						btn_general_outward.setEnabled(true);
						btn_inward.setEnabled(true);
					}
				} catch (Exception e) {
					btn_outward.setEnabled(true);
					btn_general_outward.setEnabled(true);
					btn_inward.setEnabled(true);
				}
			}
			in.close();
			// =========================================================
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	private void Check_App_LaunchDate() 
	{
		try 
		{
			if (!isNetworkConnected()) 
			{
				ChekImpDateOffline();
				return;
			}

			Global G_Get_Ver = Global.getInstance();
			String IP = G_Get_Ver.getServer_IP();
			String str;
			// =========================================================
			URL url = new URL(IP + "sessapapk/TabLaunchDate.txt");

			// Read all the text returned by the server
			BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));
			while ((str = in.readLine()) != null) {
				try {
					Log.e("Expiry Date :", "" + str);

					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date strDate = sdf.parse(str);

					DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
					String today = formatter.format(strDate);
					System.out.println("Today : " + today);

					if (new Date().before(strDate)) {
						alert_error_launch("Application Not Launch yet. Application will work after Date : "
								+ today + "");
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

	public void alert_error_launch(String err_str) {

		try {
			Uri notification = RingtoneManager
					.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
			Ringtone r = RingtoneManager.getRingtone(getApplicationContext(),
					notification);
			r.play();
		} catch (Exception e) {
			e.printStackTrace();
		}

		AlertDialog alertbox = new AlertDialog.Builder(this).create();
		alertbox.setTitle("Alert");
		alertbox.setMessage(err_str);
		alertbox.setIcon(R.drawable.alert3);
		alertbox.setCancelable(false);

		alertbox.setButton("Ok", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface arg0, int arg1) {
				finish();
				moveTaskToBack(true);
			}
		});
		alertbox.show();

	}
	
	private void ChekImpDateOffline()
	{
		Log.e("ChekImpDateOffline","ChekImpDateOffline");
		Log.e("ChekImpDateOffline","ChekImpDateOffline");
		Log.e("ChekImpDateOffline","ChekImpDateOffline");
		Log.e("ChekImpDateOffline","ChekImpDateOffline");
		Log.e("ChekImpDateOffline","ChekImpDateOffline");
		Log.e("ChekImpDateOffline","ChekImpDateOffline");
		
		
		//--For Launch Date----------------------------------------------------------
		try {
            FileInputStream fin = openFileInput("launch.txt");
            int c;
            String temp="";
            while( (c = fin.read()) != -1)
            {
               temp = temp + Character.toString((char)c);
            } 
            
            
            Log.e("launch Date :", "" + temp);

			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date strDate = sdf.parse(temp);

			DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			String today = formatter.format(strDate);
			System.out.println("Today : " + today);
			
			
			Log.e("launch Date :", "" + strDate);
			Log.e("launch Date :", "" + strDate);
			Log.e("launch Date :", "" + strDate);
			Log.e("launch Date :", "" + strDate);

			if (new Date().before(strDate)) 
			{
				alert_error_launch("Application Not Launch yet. Application will work after Date : "
						+ today + "");
			}			
         }
         catch(Exception e){
         }
		//--For Launch Date----------------------------------------------------------

		
		
		//--For Expiry Date----------------------------------------------------------
		
		try {
            FileInputStream fin = openFileInput("expiry.txt");
            int c;
            String temp="";
            while( (c = fin.read()) != -1)
            {
               temp = temp + Character.toString((char)c);
            } 
            
            
            Log.e("expiry Date :", "" + temp);

			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date strDate = sdf.parse(temp);

			DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			String today = formatter.format(strDate);
			System.out.println("Today : " + today);
			
			Log.e("expiry Date :", "" + strDate);
			Log.e("expiry Date :", "" + strDate);
			Log.e("expiry Date :", "" + strDate);
			Log.e("expiry Date :", "" + strDate);

			if (new Date().after(strDate)) 
			{
				alert_error("Application Expired.Please contact your Administrator.Entry function will be Disabled.");
				
				btn_outward.setEnabled(false);
				btn_general_outward.setEnabled(false);
				btn_inward.setEnabled(false);
			}			
			else
			{
				btn_outward.setEnabled(true);
				btn_general_outward.setEnabled(true);
				btn_inward.setEnabled(true);
			}
         }
         catch(Exception e){
         }
		//--For Expiry Date----------------------------------------------------------
		
		
	}

}
