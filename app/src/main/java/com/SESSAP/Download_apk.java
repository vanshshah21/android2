package com.SESSAPNEW;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;

import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;

public class Download_apk extends Service
{

	ProgressDialog progDailog;
	@Override
	public IBinder onBind(Intent intent) 
	{
		// TODO Auto-generated method stub
		downloadInstall();
		return null;
	}
	
	@Override
	public void onCreate() 
	{
		super.onCreate();
		Toast.makeText(this, "Service Created ...", Toast.LENGTH_SHORT).show();
		
		downloadInstall();
		
	}
	
	
	@Override
	public void onDestroy() 
	{
		super.onDestroy();
		Toast.makeText(this, "Service destroyed ...", Toast.LENGTH_SHORT).show();
	}
	
	 public void downloadInstall( )
	 {
		 
		 try {			
			 progDailog = ProgressDialog.show(Download_apk.this, "Please Wait", "Downloading APK");
		   	 
		   	 
		   		new Thread() {
		   		public void run() {
		   		try
		   		{															
		   		sleep(500);
		   		} catch (Exception e) 
		   		{ 
		   		
		   		}
		   		handler123.sendEmptyMessage(0);
		   		progDailog.dismiss(); }
		   		}.start();
			 //--------------------------------
	
	
		 } catch (Exception e) {
				// TODO: handle exception
			}
	
     }  
	
	 
	 Handler handler123 = new Handler() 
	 {
			@Override
			public void handleMessage(Message msg) 
			{

				try {
					
					int count;
    				
					// 
            		String from = "http://192.168.0.224/sessapapk/SESSAP.apk";
            		String path = "/mnt/sdcard/mydata/";
            		
            		String newFolder = "/mydata";
    	            String extStorageDirectory = Environment.getExternalStorageDirectory().toString();
    	            File myNewFolder = new File(extStorageDirectory + newFolder);
    	            myNewFolder.mkdir();
    	             
					URL url = new URL(from);
					URLConnection conexion = url.openConnection();
					conexion.connect();
					int lenghtOfFile = conexion.getContentLength(); // Size of file
					InputStream input = new BufferedInputStream(url.openStream());
					
					String fileName = "SESSAP.apk"; //from.substring(from.lastIndexOf('/')+1, from.length());
					OutputStream output = new FileOutputStream(path+fileName); // save to parh sd card
					
					byte data[] = new byte[1024];
			        while ((count = input.read(data)) != -1) 
			        {
			            output.write(data, 0, count);
			        }

			        output.flush();
			        output.close();
			        input.close();
			        
			        Toast.makeText(Download_apk.this,"APK has been downloaded. " ,Toast.LENGTH_LONG).show();
			        
			        ActivityManager am = (ActivityManager)getSystemService(ACTIVITY_SERVICE);
			        am.killBackgroundProcesses("com.domobile.applock"); 
			        
			        Intent intent = new Intent(Intent.ACTION_VIEW);
			        intent.setDataAndType(Uri.fromFile(new    File(path + fileName)), "application/vnd.android.package-archive");
			        startActivity(intent); 
			        am.killBackgroundProcesses("com.domobile.applock"); 
			        
			        return;
					} catch (Exception e) 
					{
						// TODO: handle exception
						Toast.makeText(Download_apk.this,"APK has been downloaded. " ,Toast.LENGTH_LONG).show();
						return;
					}
					
			}
			};
	 	

}
