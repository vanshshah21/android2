package com.SESSAPNEW;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.SESSAPNEW.R;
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
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.global.Global;

/*
 Created By : 
 Aakash K Kambad
 SourcePro InfoTech Pvt Ltd 
 */
public class SESActivity extends Activity
{
	/** Called when the activity is first created. */

	private ProgressDialog mProgressDialog;
	ProgressDialog progDailog;
	Context context;
	Global G_Lang;
	public static final int DIALOG_DOWNLOAD_PROGRESS = 0;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.main);

		G_Lang = Global.getInstance();
		context = getApplicationContext();

		String serviceName = Context.TELEPHONY_SERVICE;
		TelephonyManager m_telephonyManager = (TelephonyManager) getSystemService(serviceName);
		String IMEI = m_telephonyManager.getDeviceId();


		Log.e("SESActivity IMEI",""+IMEI);
		Log.e("SESActivity IMEI",""+IMEI);
		Log.e("SESActivity IMEI",""+IMEI);
		Log.e("SESActivity IMEI",""+IMEI);
		Log.e("SESActivity IMEI",""+IMEI);
		Log.e("SESActivity IMEI LAST",""+IMEI);


		//Global G_Get_Ver = Global.getInstance();
	//	G_Get_Ver.Server_IP=IMEI;

		//alertDialogDemo();

	/*	if (android.os.Build.VERSION.SDK_INT >= 26) {
			IMEI=m_telephonyManager.getImei();
		}
		else
		{
			IMEI=m_telephonyManager.getDeviceId();
		}

		if(IMEI=="" || IMEI==null || IMEI=="Unknown")
		{
			IMEI = Settings.Secure.getString(getApplicationContext().getContentResolver(),
					Settings.Secure.ANDROID_ID);
			IMEI="";
		}
*/

		// Intent i = new Intent(getApplicationContext(),
		// Home.class);
		// startActivity(i);
		//
		// Server_Version_Check();

		//comment tashupro 23 09 2020
		Check_App_LaunchDate();

	}




	public void Server_Version_Check() {

		try {

			Log.e("Server_Version_Check","Server_Version_Check");

			progDailog = ProgressDialog.show(SESActivity.this, "Please Wait",
					"Checking for App Update");
			new Thread() {
				public void run() {
					try {

						sleep(1000);
					} catch (Exception e) {

					}
					handler_ver.sendEmptyMessage(0);
					progDailog.dismiss();
				}
			}.start();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	Handler handler_ver = new Handler() {
		@Override
		public void handleMessage(Message msg) {

			if (!isNetworkConnected()) {
				Toast.makeText(SESActivity.this,
						"No Internet Connection Found", Toast.LENGTH_LONG)
						.show();

				Intent i = new Intent(getApplicationContext(), Home.class);
				startActivity(i);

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
				IP = "http://192.168.0.224/";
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
			}

			catch (IOException e) {
			}

			Current_ver = Get_Current_Version();
			try {
				Server_Ver = tmp_server_Ver.substring(0, 3);
				Toast.makeText(
						getApplicationContext(),
						"Server Ver : " + Server_Ver + ", Current ver : "
								+ Current_ver, Toast.LENGTH_LONG).show();

			} catch (Exception e) {
				// Server_Ver = "2.0";
				// alert_error("Try Again");
				// return;
				// TODO: handle exception
				Intent i = new Intent(getApplicationContext(), Home.class);
				startActivity(i);
			}
			// Server_Ver = "2.0";

			try {

				if (Float.parseFloat(Server_Ver) > Float
						.parseFloat(Current_ver)) {
					// downloadInstall();
					startDownload();
					// ActivityManager am =
					// (ActivityManager)getSystemService(ACTIVITY_SERVICE);
					// am.killBackgroundProcesses("com.domobile.applock");
				} else {
					// alert_error("No update Available");
					Intent i = new Intent(getApplicationContext(), Home.class);
					startActivity(i);
				}

			} catch (Exception e) {
				// TODO: handle exception
				Intent i = new Intent(getApplicationContext(), Home.class);
				startActivity(i);
			}
		}
	};

	public boolean isNetworkConnected() {
		ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
		NetworkInfo ni = cm.getActiveNetworkInfo();
		if (ni == null) {
			// There are no active networks.
			return false;
		} else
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

	public String Get_Current_Version()
	{
		String ver = "0";
		PackageManager manager = context.getPackageManager();
		PackageInfo info = null;
		try
		{
			info = manager.getPackageInfo(context.getPackageName(), 0);
		}
		catch (NameNotFoundException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		ver = info.versionName;

		return ver;

	}

	private void startDownload()
	{
		G_Lang = Global.getInstance();
		String strIp = G_Lang.getServer_IP();
		Log.e("Ip : ", "" + strIp);

		String url = strIp + "sessapapk/SESSAP.apk";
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
				// Log.d("ANDRO_ASYNC", "Lenght of file: " + lenghtOfFile);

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

				Toast.makeText(SESActivity.this, "File has been downloaded. ",
						Toast.LENGTH_LONG).show();

				mProgressDialog.dismiss();

			} catch (Exception e) {
			}
			return null;

		}

		protected void onProgressUpdate(String... progress) {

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
		MediaPlayer mp = MediaPlayer.create(SESActivity.this, R.raw.beep);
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

	private void Check_App_LaunchDate() {
		try {
			Log.e("Check_App_LaunchDate","Check_App_LaunchDate");
			/*
			 * File mydir = context.getDir("SESSAPDATA", Context.MODE_PRIVATE);
			 * if (!mydir.exists()) { mydir.mkdirs(); }
			 */

			if (!isNetworkConnected()) 
			{
				Log.e("isNetworkConnected","isNetworkConnected");
				Server_Version_Check();
				return;
			}

			Log.e("Check_App_LaunchDate","Check_App_LaunchDate");

			GetImpDates();

			Global G_Get_Ver = Global.getInstance();
			String IP = G_Get_Ver.getServer_IP();

			Log.e("IP",""+IP);

			String str;
			// =========================================================
			URL url = new URL(IP + "sessapapk/TabLaunchDate.txt");


			// Read all the text returned by the server
			BufferedReader in = new BufferedReader(new InputStreamReader(
					url.openStream()));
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
					} else {
						Server_Version_Check();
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

	private void GetImpDates() 
	{
		//----------------------------------------------------------
		try 
		{
			if (isNetworkConnected()) 
			{
				Global G_Get_Ver = Global.getInstance();
				String IP = G_Get_Ver.getServer_IP();
				String str;
				// =========================================================
				URL url = new URL(IP + "sessapapk/TabLaunchDate.txt");
				
				BufferedReader in = new BufferedReader(new InputStreamReader(
						url.openStream()));
				while ((str = in.readLine()) != null) 
				{
					
						Log.e("Expiry Date :", "" + str);

						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						Date strDate = sdf.parse(str);

						DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
						String today = formatter.format(strDate);
						System.out.println("Today : " + today);
						
				
						
				//Creating Files
				try 
				{
					FileOutputStream fileout = openFileOutput("launch.txt",
							MODE_PRIVATE);
					OutputStreamWriter outputWriter = new OutputStreamWriter(
							fileout);
					outputWriter.write(today.toString());
					outputWriter.close();
				} catch (Exception e) {
					e.printStackTrace();
				
				}						
		}
		}
		}
		 catch (Exception e) 
		 {
			// TODO: handle exception
		}
		//----------------------------------------------------------
		
		//----------------------------------------------------------
				try 
				{
					if (isNetworkConnected()) 
					{
						Global G_Get_Ver = Global.getInstance();
						String IP = G_Get_Ver.getServer_IP();
						String str;
						// =========================================================
						URL url = new URL(IP + "sessapapk/TabExpiryDate.txt");
						
						
						BufferedReader in = new BufferedReader(new InputStreamReader(
								url.openStream()));
						while ((str = in.readLine()) != null) 
						{
							
								Log.e("Expiry Date :", "" + str);

								SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
								Date strDate = sdf.parse(str);

								DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
								String today = formatter.format(strDate);
								System.out.println("Today : " + today);
						
								
						//Creating Files
						try 
						{
							FileOutputStream fileout = openFileOutput("expiry.txt",
									MODE_PRIVATE);
							OutputStreamWriter outputWriter = new OutputStreamWriter(
									fileout);
							outputWriter.write(today.toString());
							outputWriter.close();
						} catch (Exception e) {
							e.printStackTrace();
						
						}						
				}
				}
				}
				 catch (Exception e) 
				 {
					// TODO: handle exception
				}
				//----------------------------------------------------------
		}
	
}