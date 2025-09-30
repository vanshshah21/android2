package com.SESSAPNEW;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;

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
import android.media.MediaScannerConnection;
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
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.AdapterView.OnItemSelectedListener;

import com.SESSAPNEW.R;
import com.db.Contact_Device;
import com.db.Contact_General_Outward;
import com.db.Contact_PO;
import com.db.Contact_Prj;
import com.db.DatabaseHandler_Dashboard;
import com.global.Global;
import com.webservice.WS_Call;

/*
 Created By : 
 Aakash K Kambad
 SourcePro InfoTech Pvt Ltd 
 */
public class General_outward_entry extends Activity {

	private static final int CAMERA_REQUEST = 0;
	Boolean chk_first_load = true;

	SparseBooleanArray Arr_Selected_Items;
	public String[] ARR_PO_NO;
	public String[] ARR_PO_ID;
	public String[] ARR_SUPP_NO;
	public String[] ARR_PO_SUPP_NO;
	public String[] ARR_MAT_DESC;
	public String[] ARR_GATEPASSNO;
	String SAP_DOC_No = "";

	public String[] arr_po_type_code;

	public String[] ARR_PO_ITM_VALUE;
	public String[] ARR_PO_ITM_ID;
	public String[] ARR_PO_ITM_DESC;
	public String[] ARR_SEL_ITM_MANUALLY;
	public String[] ARR_SEL_ITM_ID_PO;
	public String[] ARR_SAP_DOC_NO;

	ProgressDialog progDailog;
	Context context;

	EditText edt_inward_po_no, edt_inward_supp_name, edt_inward_mat_desc,
			edt_inward_driver_name,edt_general_outward_gatepassno,edt_general_outward_recipient;
	Spinner spn_inward_po_number;
	ImageView img_find_po;

	int postion;
	String str_IMEI = "";

	Bitmap photo;
	Bitmap photo2;

	public String img_byt = "";
	public String img_byt2 = "";

	boolean img1_click;
	boolean img2_click;
	boolean scan_click;

	ImageView img1;
	ImageView img2;

	Button btn_save, btn_ginward_scan_qr;
	Button btn_exit;

	String _path;
	String _path2;

	EditText edt_outward_no;
	EditText edt_outward_date;
	EditText edt_outward_time;
	EditText edt_outward_remark;
	EditText edt_outward_vehicle_no;

	public String str_prj_id = "";
	public String str_prj_name = "";
	public String str_prj_code = "";

	TextView txt_outward_label;

	// Sending Outward Varibles
	String[] Arr_Sended_Outward_No;
	String[] Arr_Sended_Outward;

	StringArraySerializer arr_inw = new StringArraySerializer();
	StringArraySerializer stringArray_buk = new StringArraySerializer();

	TextView txt_outward_no, txt_date, txt_time, txt_vehicle, txt_remark;

	DatabaseHandler_Dashboard DB_SES = new DatabaseHandler_Dashboard(this);

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		//setContentView(R.layout.general_outward_entry);

		setContentView(R.layout.general_outward_entry);

		Log.e("Gen Out Entry", "Gen Out Entry" );
		Log.e("Gen Out Entry", "Gen Out Entry" );
		Log.e("Gen Out Entry", "Gen Out Entry" );
		Log.e("Gen Out Entry", "Gen Out Entry" );
		Log.e("Gen Out Entry", "Gen Out Entry" );


		// Binding Controls
		img1 = (ImageView) (findViewById(R.id.img_general_outward_truck1));
		img2 = (ImageView) (findViewById(R.id.img_general_outward_truck2));

		context = getApplicationContext();

		edt_outward_no = (EditText) findViewById(R.id.edt_general_outward_no);
		edt_outward_date = (EditText) findViewById(R.id.edt_general_outward_date);
		edt_outward_time = (EditText) findViewById(R.id.edt_general_outward_time);
		edt_outward_remark = (EditText) findViewById(R.id.edt_general_outward_remark);
		edt_outward_vehicle_no = (EditText) findViewById(R.id.edt_general_outward_vehicle_no);

		btn_save = (Button) findViewById(R.id.btn_general_outward_save);
		btn_exit = (Button) findViewById(R.id.btn_general_outward_exit);
		btn_ginward_scan_qr = (Button) findViewById(R.id.btn_ginward_scan_qr);

		txt_outward_label = (TextView) findViewById(R.id.txt_GENERAL_OUTWARD_label);
		txt_outward_no = (TextView) findViewById(R.id.txt_gen_outward_outward_no);
		txt_date = (TextView) findViewById(R.id.txt_gen_outward_date);
		txt_time = (TextView) findViewById(R.id.txt_gen_outward_time);
		txt_vehicle = (TextView) findViewById(R.id.txt_gen_outward_vehicle_no);
		txt_remark = (TextView) findViewById(R.id.txt_gen_outward_remark);

		edt_inward_po_no = (EditText) findViewById(R.id.edt_ginward_po_no);
		edt_inward_supp_name = (EditText) findViewById(R.id.edt_ginward_supp_name);
		edt_inward_mat_desc = (EditText) findViewById(R.id.edt_ginward_mat_desc);
		edt_inward_driver_name = (EditText) findViewById(R.id.edt_ginward_driver_name);
		edt_general_outward_gatepassno= (EditText) findViewById(R.id.edt_general_outward_gatepassno);
		edt_general_outward_recipient= (EditText) findViewById(R.id.edt_general_outward_recipient_no);

		spn_inward_po_number = (Spinner) findViewById(R.id.spn_ginward_po_no);
		img_find_po = (ImageView) findViewById(R.id.img_ginward_find_po);

		_path = Environment.getExternalStorageDirectory().getAbsolutePath()
				+ "/truck1.png";
		_path2 = Environment.getExternalStorageDirectory().getAbsolutePath()
				+ "/truck2.png";
		// ---------------------------------------------------------

		// get_PO_Data();

		set_lan();
		
		Check_App_Expiry();

		// Img Click Bool
		img1_click = false;
		img2_click = false;
		scan_click = false;
		// ---------------------------------------------------------

		
		edt_outward_no.setFocusable(false);
		edt_outward_date.setFocusable(false);
		edt_outward_time.setFocusable(false);
		edt_outward_remark.setFocusable(true);

		edt_outward_date.setText(get_curr_date());
		edt_outward_time.setText(get_curr_time());

		edt_general_outward_gatepassno.requestFocus();

		if (str_prj_id.equals("")) {
			Select_Project();
		} else {
			txt_outward_label.setText("General Outward for: " + str_prj_code);
			get_PO_Data();
		}

		//String serviceName = Context.TELEPHONY_SERVICE;
		//TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
		//str_IMEI = m_telephonyManager.getDeviceId();
		Global g = Global.getInstance();
		str_IMEI = g.getIMEI();


		// Get Last Outward Number
		int tot_inward = DB_SES.Max_GENERAL_OUTWARD_Last_Number();
		int int_inwd_local = 0;

		if (tot_inward == 0) {
			int_inwd_local = 1;

		} else {

			int_inwd_local = tot_inward + 1;
		}

		edt_outward_no.setText("" + int_inwd_local);
		// --------------------------------------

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

		btn_exit.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub

				str_prj_id = "";
				str_prj_code = "";
				str_prj_name = "";

				DB_SES.close();

				finish();
				Intent i = new Intent(getApplicationContext(), Menu.class);
				startActivity(i);
				finish();

			}
		});

		// Get Supp name from Project Number
		spn_inward_po_number
				.setOnItemSelectedListener(new OnItemSelectedListener() {

					@Override
					public void onItemSelected(AdapterView<?> arg0, View arg1,
							int arg2, long arg3) {
						// TODO Auto-generated method stub
						Arr_Selected_Items = null;
						ARR_SEL_ITM_MANUALLY = null;

						if (chk_first_load) {
							chk_first_load = false;

							// edt_inward_supp_name.setFocusable(true);
							// edt_inward_mat_desc.setEnabled(false);
						} else {
							// PO
							edt_inward_po_no
									.setText(ARR_PO_NO[spn_inward_po_number
											.getSelectedItemPosition()]);
							edt_inward_po_no.setSelection(edt_inward_po_no
									.getText().length());

							// SUPP
							edt_inward_supp_name
									.setText(ARR_SUPP_NO[spn_inward_po_number
											.getSelectedItemPosition()]);
							// edt_inward_supp_name.setFocusable(true);

							// MAT DESC
							edt_inward_mat_desc
									.setText(ARR_MAT_DESC[spn_inward_po_number
											.getSelectedItemPosition()]);
							edt_inward_mat_desc.setEnabled(true);

							// edt_inward_supp_name.setFocusable(false);
							// edt_inward_supp_name.setFocusableInTouchMode(false);
							// edt_inward_invoice_no.requestFocus();

						}

					}

					@Override
					public void onNothingSelected(AdapterView<?> arg0) {
						// TODO Auto-generated method stub

					}

				});

		img1.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				try {
					img1_click = true;
					img2_click = false;
					scan_click = false;

					File file = new File(_path);
					Uri outputFileUri = Uri.fromFile(file);

					Intent cameraIntent = new Intent(
							android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
					cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT,
							outputFileUri);
					startActivityForResult(cameraIntent, CAMERA_REQUEST);
				} catch (Exception e) {
					// TODO: handle exception
					Toast.makeText(getApplicationContext(),
							"Camera Not Available", Toast.LENGTH_LONG).show();
				}

			}
		});

		img2.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				try {
					img1_click = false;
					img2_click = true;
					scan_click = false;

					File file = new File(_path2);
					Uri outputFileUri = Uri.fromFile(file);

					Intent cameraIntent = new Intent(
							android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
					cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT,
							outputFileUri);
					startActivityForResult(cameraIntent, CAMERA_REQUEST);
				} catch (Exception e) {
					// TODO: handle exception
					Toast.makeText(getApplicationContext(),
							"Camera Not Available", Toast.LENGTH_LONG).show();
				}

			}
		});

		btn_save.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				Outward_Send_Save();

			}
		});

	}

	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		Log.e("Request Code", "" + requestCode);
		Log.e("Result Code", "" + resultCode);

		if (requestCode == CAMERA_REQUEST && resultCode == RESULT_OK) {

			// photo = (Bitmap) data.getExtras().get("data");
			if (!scan_click) {
				if (img1_click) {

					BitmapFactory.Options options = new BitmapFactory.Options();
					options.inSampleSize = 2;
					Bitmap bm = ShrinkBitmap(_path, 200, 200);
					Bitmap bitmap = BitmapFactory.decodeFile(_path, options);

					// photo = BitmapFactory.decodeFile( _path,options);
					photo = ShrinkBitmap(_path, 400, 300);

					img1.setImageBitmap(bm);
					saveAsJpg();

					DeleteLastFromDCIM();
					// DeleteLastFromDCIM2();

					// img1.setImageBitmap(photo);
				} else {
					BitmapFactory.Options options = new BitmapFactory.Options();
					options.inSampleSize = 2;
					Bitmap bm = ShrinkBitmap(_path2, 200, 200);
					Bitmap bitmap = BitmapFactory.decodeFile(_path, options);

					// photo = BitmapFactory.decodeFile( _path,options);
					photo = ShrinkBitmap(_path2, 400, 300);

					img2.setImageBitmap(bm);
					saveAsJpg();

					DeleteLastFromDCIM();
					// DeleteLastFromDCIM2();
				}
			}

			if (scan_click) 
			{
				if (requestCode == 0 && resultCode == -1) 
				{
					String contents = data.getStringExtra("SCAN_RESULT");
					Toast.makeText(getApplicationContext(),
							"QR data " + contents, Toast.LENGTH_LONG).show();
					
					ProcessBarcode(contents);
				}
			}

		}
	}

	private boolean DeleteLastFromDCIM() {
		boolean success = false;
		try {

			try {
				Log.e("Delete Image 1",
						"" + Environment.getExternalStorageDirectory()
								+ File.separator + "DCIM/Camera");

				File[] images = new File(
						Environment.getExternalStorageDirectory()
								+ File.separator + "DCIM/Camera").listFiles();
				File latestSavedImage = images[0];
				for (int i = 1; i < images.length; ++i) {
					if (images[i].lastModified() > latestSavedImage
							.lastModified()) {
						latestSavedImage = images[i];
					}
				}

				success = latestSavedImage.delete();

				// OR JUST Use success = latestSavedImage.delete();
				/*
				 * success = new File(Environment.getExternalStorageDirectory()
				 * + File.separator + "DCIM/Camera/" +
				 * latestSavedImage.getAbsoluteFile()).delete();
				 */
				sendBroadcast(new Intent(Intent.ACTION_MEDIA_MOUNTED,
						Uri.parse("file://"
								+ Environment.getExternalStorageDirectory())));

				MediaScannerConnection.scanFile(this,
						new String[] { Environment
								.getExternalStorageDirectory().toString() },
						null,
						new MediaScannerConnection.OnScanCompletedListener() {
							/*
							 * (non-Javadoc)
							 * 
							 * @see android.media.MediaScannerConnection.
							 * OnScanCompletedListener
							 * #onScanCompleted(java.lang.String,
							 * android.net.Uri)
							 */
							public void onScanCompleted(String path, Uri uri) {
								Log.i("ExternalStorage", "Scanned " + path
										+ ":");
								Log.i("ExternalStorage", "-> uri=" + uri);
							}
						});

				return success;
			} catch (Exception e) {
				return success;
			}
		} catch (Exception e) {
			// TODO: handle exception
			return success;
		}
	}

	private boolean DeleteLastFromDCIM2() {
		boolean success = false;
		try {

			try {
				Log.e("Delete Image 1", "" + Environment.getDataDirectory()
						+ File.separator + "DCIM/Camera");

				File[] images = new File(Environment.getDataDirectory()
						+ File.separator + "DCIM/Camera").listFiles();
				File latestSavedImage = images[0];
				for (int i = 1; i < images.length; ++i) {
					if (images[i].lastModified() > latestSavedImage
							.lastModified()) {
						latestSavedImage = images[i];
					}
				}

				// OR JUST Use success = latestSavedImage.delete();
				success = new File(Environment.getDataDirectory()
						+ File.separator + "DCIM/Camera/"
						+ latestSavedImage.getAbsoluteFile()).delete();
				return success;
			} catch (Exception e) {
				return success;
			}
		} catch (Exception e) {
			// TODO: handle exception
			return success;
		}
	}

	public void saveAsJpg() {

		if (img1_click) {
			Bitmap bm = photo;
			img1_click = false;
			ByteArrayOutputStream out = new ByteArrayOutputStream();

			// bm.compress(Bitmap.CompressFormat.PNG, 50, out);
			bm.compress(Bitmap.CompressFormat.JPEG, 30, out);
			byte[] imagebyte = out.toByteArray();
			String strBase64 = Base64_ak.encodeBytes(imagebyte);

			img_byt = strBase64;

		}

		if (img2_click) {
			Bitmap bm = photo;
			img2_click = false;
			ByteArrayOutputStream out = new ByteArrayOutputStream();

			// bm.compress(Bitmap.CompressFormat.PNG, 50, out);
			bm.compress(Bitmap.CompressFormat.JPEG, 30, out);
			byte[] imagebyte = out.toByteArray();
			String strBase64 = Base64_ak.encodeBytes(imagebyte);

			img_byt2 = strBase64;

		}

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

	public void alert_error_Menu(String err_str) {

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
				DB_SES.close();

				finish();
				Intent i = new Intent(getApplicationContext(), Menu.class);
				startActivity(i);
			}
		});
		alertbox.show();

	}

	public void alert_error_outward(String err_str) {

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
		alertbox.setTitle("Message");
		alertbox.setMessage(err_str);
		alertbox.setIcon(R.drawable.sucess);

		alertbox.setButton("Ok", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface arg0, int arg1) {
				DB_SES.close();

				finish();
				Intent i = new Intent(getApplicationContext(),
						General_outward_entry.class);
				startActivity(i);
			}
		});
		alertbox.show();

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

	public String get_curr_date() {
		// Get Current Date
		Calendar c = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
		String formattedDate = df.format(c.getTime());

		return formattedDate;

	}

	public String get_curr_time() {
		Calendar c1 = Calendar.getInstance();
		// SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
		//SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
		SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
		String formattedDate1 = df1.format(c1.getTime());

		return formattedDate1;

	}

	Bitmap ShrinkBitmap(String file, int width, int height) {

		BitmapFactory.Options bmpFactoryOptions = new BitmapFactory.Options();
		bmpFactoryOptions.inJustDecodeBounds = true;
		Bitmap bitmap = BitmapFactory.decodeFile(file, bmpFactoryOptions);

		int heightRatio = (int) Math.ceil(bmpFactoryOptions.outHeight
				/ (float) height);
		int widthRatio = (int) Math.ceil(bmpFactoryOptions.outWidth
				/ (float) width);

		if (heightRatio > 1 || widthRatio > 1) {
			if (heightRatio > widthRatio) {
				bmpFactoryOptions.inSampleSize = heightRatio;
			} else {
				bmpFactoryOptions.inSampleSize = widthRatio;
			}
		}

		bmpFactoryOptions.inJustDecodeBounds = false;
		bitmap = BitmapFactory.decodeFile(file, bmpFactoryOptions);

		return bitmap;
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

			str_prj_id = prj_id[0];
			str_prj_name = prj_name[0];
			str_prj_code = prj_code[0];
			txt_outward_label.setText("General Outward for: " + str_prj_code);
			get_PO_Data();
			return;
		}

		final AlertDialog.Builder singlechoicedialog = new AlertDialog.Builder(
				this);
		// final CharSequence[] Report_items = { "Choice I", "Choice II",
		// "Choice III","Choice IV", "Choice V" };
		singlechoicedialog.setCancelable(false);
		singlechoicedialog.setTitle("Select Project");
		singlechoicedialog.setSingleChoiceItems(prj_name, -1,
				new DialogInterface.OnClickListener() {
					public void onClick(DialogInterface dialog, int item) {
						postion = item;

						// get selected value
						String value = prj_name[item].toString();

						str_prj_id = prj_id[postion];
						str_prj_name = prj_name[postion];
						str_prj_code = prj_code[postion];
						txt_outward_label.setText("General Outward for: "
								+ str_prj_code);

						get_PO_Data();

						dialog.cancel();
					}
				});
		AlertDialog alert_dialog = singlechoicedialog.create();
		alert_dialog.show();

		// set defult select value
		alert_dialog.getListView().setItemChecked(postion, true);
	}

	public void Outward_Send_Save() {

		progDailog = ProgressDialog.show(General_outward_entry.this, "Wait",
				"Saving Data");

		new Thread() {
			public void run() {
				try {

					sleep(1000);
				} catch (Exception e) {
					alert_error("Saving Details Failed");
				}
				handler_all.sendEmptyMessage(0);
				progDailog.dismiss();
			}
		}.start();

	}

	private Handler handler_all = new Handler() {
		@Override
		public void handleMessage(Message msg) {
			Save_outward();
		}
	};

	public void get_PO_Data() {
		progDailog = ProgressDialog.show(General_outward_entry.this, "Wait",
				"Loading Details");

		new Thread() {
			public void run() {
				try {

					sleep(1000);
				} catch (Exception e) {

				}
				handler.sendEmptyMessage(0);
				progDailog.dismiss();
			}
		}.start();

	}

	private Handler handler = new Handler() {
		@Override
		public void handleMessage(Message msg) {

			List<Contact_PO> contacts = DB_SES
					.Get_All_PO_GOUTWARD(str_prj_code);
			int lst_size = contacts.size();

			String[] arr_po_no = new String[lst_size];
			String[] arr_supp_name = new String[lst_size];
			String[] arr_po_id = new String[lst_size];
			String[] arr_po_sup = new String[lst_size];
			String[] arr_mat_desc = new String[lst_size];
			String[] arr_SAP_DOC_NO = new String[lst_size];

			if (lst_size == 0) {
				// alert_error("No PO Details Found");
				Toast.makeText(getApplicationContext(), "No PO Details Found",
						Toast.LENGTH_LONG).show();

				spn_inward_po_number.setEnabled(false);
				img_find_po.setEnabled(false);
				edt_inward_po_no.setEnabled(false);
				return;
			} else {
				spn_inward_po_number.setEnabled(true);
				img_find_po.setEnabled(true);
				edt_inward_po_no.setEnabled(true);

				int i = 0;
				for (Contact_PO cn : contacts) {

					arr_po_no[i] = cn.get_XOPOPNUMBER();
					arr_supp_name[i] = cn.get_XPOSUPPNAME();
					arr_po_id[i] = cn.get_XPOPOID();
					arr_po_sup[i] = (cn.get_XOPOPNUMBER() + "  ( "
							+ cn.get_XPOSUPPNAME() + " )");
					arr_mat_desc[i] = cn.get_XPOMATDESC();
					arr_SAP_DOC_NO[i] = cn.get_XPODOCNO();
					i++;
				}

			}

			ARR_PO_NO = arr_po_no;
			ARR_SUPP_NO = arr_supp_name;
			ARR_PO_ID = arr_po_id;
			ARR_PO_SUPP_NO = arr_po_sup;
			ARR_MAT_DESC = arr_mat_desc;
			ARR_SAP_DOC_NO = arr_SAP_DOC_NO;

			ArrayAdapter<String> spn_adp = new ArrayAdapter<String>(
					General_outward_entry.this,
					android.R.layout.simple_spinner_item, ARR_PO_SUPP_NO);
			spn_adp.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // The
																							// drop
																							// down
																							// view

			spn_inward_po_number.setAdapter(spn_adp);

			try {
				if (ARR_PO_NO.length > 0) {
					// PO
					edt_inward_po_no.setText(ARR_PO_NO[0]);
					edt_inward_po_no.setSelection(edt_inward_po_no.getText()
							.length());

					// SUPP
					edt_inward_supp_name.setText(ARR_SUPP_NO[0]);
					// edt_inward_supp_name.setFocusable(true);

					// MAT DESC
					edt_inward_mat_desc.setText(ARR_MAT_DESC[0]);
					edt_inward_mat_desc.setEnabled(true);
				}
			} catch (Exception e) {
				// TODO: handle exception
			}
			/*
			 * int tot_inward = DB_SES.Max_INWARD_Last_Number(); int
			 * int_inwd_local = 0;
			 * 
			 * if (tot_inward == 0) { int_inwd_local = 1;
			 * 
			 * } else { int tot_i = tot_inward; tot_i = tot_i + 1;
			 * int_inwd_local = tot_i; }
			 * 
			 * edt_inward_i_no.setText("" +int_inwd_local);
			 */

			edt_inward_mat_desc.setText("");
			edt_inward_supp_name.setText("");
			edt_inward_po_no.setText("");

		}
	};

	public boolean validate_PO_NO(String STROP) {
		if (!STROP.equals("S")) {
			Arr_Selected_Items = null;
			ARR_SEL_ITM_MANUALLY = null;
		}

		Boolean chk = false;
		if (edt_inward_po_no.getText().toString().equals("")) {
			chk = true;
			return true;
		} else {
			try {

				if (ARR_PO_NO == null || ARR_PO_NO.length == 0) {
					// alert_error("Sync PO First");
					chk = false;
					return false;
				} else {
					try {
						boolean bl_chk = false;
						for (int i = 0; i < ARR_PO_NO.length; i++) {
							if (edt_inward_po_no.getText().toString()
									.equals(ARR_PO_NO[i].toString())) {
								bl_chk = true;
								chk = true;
							}
						}

						if (!bl_chk) {
							// alert_error("Invalid PO Number");

							chk = false;
							return false;
						}
					} catch (Exception e) {
						chk = false;
						return false;
					}
				}

			} catch (Exception e) {
				chk = false;
				return false;
			}
		}
		return chk;
	}

	public void Save_outward() {

		Log.e("SAP_DOC_No",""+SAP_DOC_No);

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

		if (img_byt.equals("")) {
			alert_error("Capture Image First");
			return;
		}

		if (img_byt.equals("") || img_byt2.equals(""))
		{
			alert_error("Capture Both Image");
			return;
		}

		if (edt_outward_vehicle_no.getText().toString().trim().equals("")) {
			alert_error("Enter Vehicle Number");
			return;
		}

		if (edt_outward_remark.getText().toString().trim().equals("")) {
			alert_error("Enter Remark");
			return;
		}

		String chk_po_no = edt_inward_po_no.getText().toString().trim();
		String str_supp_name = edt_inward_supp_name.getText().toString().trim();

		if (edt_inward_supp_name.getText().toString().trim().equals("")) {
			alert_error("Enter Supplier Name");
			return;
		}

		if (edt_inward_driver_name.getText().toString().trim().equals("")) {
			alert_error("Enter Driver Name");
			return;
		}

		if (chk_po_no.equals("") & str_supp_name.equals("")) {
			alert_error("Enter Supplier Name");
			return;
		}

//		if (!validate_PO_NO("S")) {
//			alert_error("Invalid PO Number");
//			return;
//		}

		int PO_ID_POS = -1;
		String PO_ID = "0";
		String PO_NO = "0";


//		if (!edt_inward_po_no.getText().toString().equals("")) {
//			for (int j = 0; j < ARR_PO_NO.length; j++) {
//				if (edt_inward_po_no.getText().toString()
//						.equals(ARR_PO_NO[j].toString())) {
//					PO_ID_POS = j;
//				}
//			}
//
//			if (PO_ID_POS == -1) {
//				PO_ID = "0";
//				SAP_DOC_No = "0";
//				PO_NO = "0";
//			} else {
//				PO_ID = ARR_PO_ID[PO_ID_POS].toString();
//				PO_NO = ARR_PO_NO[PO_ID_POS].toString();
//				SAP_DOC_No = ARR_SAP_DOC_NO[PO_ID_POS].toString();
//			}
//		} else {
//			PO_ID = "0";
//			SAP_DOC_No = "0";
//			PO_NO = "0";
//		}

		// Get Current Date
		Calendar c = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		String formattedDate = df.format(c.getTime());
		String str_date = formattedDate;
		String Data_O_Date = formattedDate;

		// ---------------------------------------------------------

		// Get Current Time
		Calendar c1 = Calendar.getInstance();
		// SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
		//SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
		SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
		String formattedDate1 = df1.format(c1.getTime());
		String str_time = formattedDate1;
		String Data_O_Time = formattedDate1;
		// ---------------------------------------------------------

		saveAsJpg();

		String Data_O_Snap1 = img_byt;
		String Data_O_Snap2 = img_byt2;

		g = Global.getInstance();

		if (isNetworkConnected()) {

			String img_1, img_2;

			if (img_byt.equals("")) {
				img_1 = "NULL";
			} else {
				img_1 = img_byt;
			}

			if (img_byt2.equals("")) {
				img_2 = "NULL";
			} else {
				img_2 = img_byt2;
			}

			// String[] Arr_Outward_Bck = new String[9];
			String[] Arr_Outward_Bck = new String[21];

			Arr_Outward_Bck[0] = Get_Random_Number();
			Arr_Outward_Bck[1] = str_IMEI;
			Arr_Outward_Bck[2] = edt_outward_no.getText().toString();
			Arr_Outward_Bck[3] = str_prj_id;
			Arr_Outward_Bck[4] = Data_O_Date;
			Arr_Outward_Bck[5] = Data_O_Time;
			Arr_Outward_Bck[6] = edt_outward_vehicle_no.getText().toString();
			Arr_Outward_Bck[7] = edt_outward_remark.getText().toString();
			Arr_Outward_Bck[8] = "NULL";
			Arr_Outward_Bck[9] = Get_Current_Version();

			Arr_Outward_Bck[10] = PO_ID;
			Arr_Outward_Bck[11] = edt_inward_driver_name.getText().toString();
			Arr_Outward_Bck[12] = PO_NO;
			Arr_Outward_Bck[13] = edt_inward_supp_name.getText().toString();
			Arr_Outward_Bck[14] = SAP_DOC_No;
			Arr_Outward_Bck[15] = SAP_DOC_No;
			Arr_Outward_Bck[16] = SAP_DOC_No;
			Arr_Outward_Bck[17] = SAP_DOC_No;
			Arr_Outward_Bck[18] = "NULL";
			Arr_Outward_Bck[19] = edt_general_outward_gatepassno.getText().toString();
			Arr_Outward_Bck[20] = edt_general_outward_recipient.getText().toString();

			Arr_Sended_Outward_No = new String[1];

			Arr_Sended_Outward_No[0] = edt_outward_no.getText().toString();

			Log.e("before call res", "Send_General_Outward_Bck");

			WS_Call ws = new WS_Call();
			String res = ws
					.Send_General_Outward_Bck(get_serilize_array(Arr_Outward_Bck));

			Log.e("res res", "" + res);

			ws.Send_save_conformation_general_outward(Arr_Outward_Bck[0]);
			String str_ver = Get_Current_Version();
			DB_SES.Add_GENERAL_OUTWARD(new Contact_General_Outward(

			edt_outward_no.getText().toString(), Data_O_Date, Data_O_Time,
					Data_O_Snap1, "R", str_prj_id, str_IMEI,
					edt_outward_vehicle_no.getText().toString(),
					edt_outward_remark.getText().toString(), str_ver, PO_ID,
					edt_inward_supp_name.getText().toString(),
					edt_inward_driver_name.getText().toString(), PO_NO,
					SAP_DOC_No, Data_O_Snap2,edt_general_outward_gatepassno.getText().toString(),edt_general_outward_recipient.getText().toString()));

			DB_SES.update_LAST_GENERAL_OUTWARD_NO(edt_outward_no.getText()
					.toString());

			edt_outward_vehicle_no.setText("");
			edt_outward_date.setText("");
			edt_outward_time.setText("");
			edt_outward_no.setText("");
			edt_outward_remark.setText("");

			edt_inward_po_no.setText("");
			edt_inward_supp_name.setText("");
			edt_inward_driver_name.setText("");
			edt_inward_mat_desc.setText("");
			edt_general_outward_gatepassno.setText("");
			edt_general_outward_recipient.setText("");

			alert_error_outward("Saved Successfully");

		} else {
			String str_ver = Get_Current_Version();

			DB_SES.Add_GENERAL_OUTWARD(new Contact_General_Outward(

			edt_outward_no.getText().toString(), Data_O_Date, Data_O_Time,
					Data_O_Snap1, "P", str_prj_id, str_IMEI,
					edt_outward_vehicle_no.getText().toString(),
					edt_outward_remark.getText().toString(), str_ver, PO_ID,
					edt_inward_supp_name.getText().toString(),
					edt_inward_driver_name.getText().toString(), PO_NO,
					SAP_DOC_No, Data_O_Snap2,edt_general_outward_gatepassno.getText().toString(),edt_general_outward_recipient.getText().toString()));

			DB_SES.update_LAST_GENERAL_OUTWARD_NO(edt_outward_no.getText()
					.toString());

			edt_outward_vehicle_no.setText("");
			edt_outward_date.setText("");
			edt_outward_time.setText("");
			edt_outward_no.setText("");
			edt_outward_remark.setText("");
			edt_inward_po_no.setText("");
			edt_inward_supp_name.setText("");
			edt_inward_driver_name.setText("");
			edt_general_outward_gatepassno.setText("");
			edt_general_outward_recipient.setText("");

			alert_error_outward("Entry Saved Successfully");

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
		//SimpleDateFormat df1 = new SimpleDateFormat("hh:mm aaa");
		SimpleDateFormat df1 = new SimpleDateFormat("HH:mm:ss");
		String formattedDate1 = df1.format(c1.getTime());
		str_time = formattedDate1;
		// ---------------------------------------------------------

		str_random_number = str_rnd + "/" + str_date + "/" + str_time;

		return str_random_number;
	}

	public void set_lan()
	{
		Global G_Lang = Global.getInstance();

		String str_selected_lan = G_Lang.get_App_Language();
		Typeface tf;
		if (str_selected_lan.equals("Hindi")) {
			// Setting Hindi Font
			tf = Typeface.createFromAsset(getAssets(), "font/MANGAL.TTF");

			txt_outward_no.setTypeface(tf);
			txt_outward_no.setText("जावक संख�?या");

			txt_date.setTypeface(tf);
			txt_date.setText("तारीख");

			txt_time.setTypeface(tf);
			txt_time.setText("समय");

			txt_remark.setTypeface(tf);
			txt_remark.setText("रिमार�?क");

			txt_vehicle.setTypeface(tf);
			txt_vehicle.setText("वाहन नं.");

		} else {
			tf = Typeface.MONOSPACE;
		}
	}

	public String Get_Current_Version()
	{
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
	
	private void ProcessBarcode(String str_barcode)
	{
		String strPrj,strSAPCode,strGatePass,strVehicleNo,strRecivingParty="";

		//alert_error("Barcode length"+str_barcode.length());
		
		if(str_barcode.length() == 49 || str_barcode.length() == 50)
		{
			strPrj = str_barcode.substring(0, Math.min(str_barcode.length(), 4));
			Log.e("strPrj",""+strPrj);

			if(str_prj_code.equals(strPrj))
			{
				strSAPCode = str_barcode.substring(4, Math.min(str_barcode.length(), 8));
				Log.e("strSAPCode", "" + strSAPCode);
				SAP_DOC_No=strSAPCode;

				strGatePass = str_barcode.substring(8, Math.min(str_barcode.length(), 18));
				Log.e("strGatePass", "" + strGatePass);
				edt_general_outward_gatepassno.setText(strGatePass);
				edt_general_outward_gatepassno.setEnabled(false);

				strVehicleNo = str_barcode.substring(18, Math.min(str_barcode.length(), 34));
				Log.e("strVehicleNo", "" + strVehicleNo);
				strVehicleNo=strVehicleNo.replaceAll("[;\\/:*?\"<>|&']","");
				Log.e("strVehicleNo", "" + strVehicleNo);
				edt_outward_vehicle_no.setText(strVehicleNo);
				edt_outward_vehicle_no.setEnabled(false);

				strRecivingParty = str_barcode.substring(34, Math.min(str_barcode.length(), 49));
				Log.e("strRecivingParty", "" + strRecivingParty);
				edt_general_outward_recipient.setText(strRecivingParty);
				edt_general_outward_recipient.setEnabled(false);

			}
			else
			{
				alert_error("Invalid Barcode / Not Match to Selected Project");
				edt_general_outward_gatepassno.setEnabled(true);
				edt_outward_vehicle_no.setEnabled(true);
				edt_general_outward_recipient.setEnabled(true);
			}
		}
		else
		{
			edt_general_outward_gatepassno.setEnabled(true);
			edt_outward_vehicle_no.setEnabled(true);
			edt_general_outward_recipient.setEnabled(true);
			alert_error("Invalid Barcode");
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
