package com.webservice;
import java.security.MessageDigest;
import java.sql.Date;

import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.PropertyInfo;
import org.ksoap2.SoapFault;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import android.util.Log;

import com.SESSAPNEW.StringArraySerializer;
import com.global.Global;


public class WS_Call 
{
	private static MessageDigest digester;
	Global g_ip = Global.getInstance();
	public String ip = g_ip.getServer_IP();


	public String[] MDPMPRJID;
	public String[] MPRJCODE;
	public String[] MPRJNAME;
	public String[] MPRJISALLOW;

	public String[] MPRJTIMEBOUND;
	public String[] MPRJTIMELIMIT;
	
	public String[] arr_XPOPRJID; 
	public String[] arr_XPOJCODE;
	public String[] arr_XPOPOID;
	public String[] arr_XOPOPNUMBER;
	public String[] arr_XPODATE;
	public String[] arr_XPOSUPPNAME;
	public String[] arr_XPOMATDESC;
	public String[] arr_XPOSTATUS;
	public String[] arr_XPODOCTYPE;
	public String[] arr_XPODOCNO;
	
	public String[] arr_PO_ITM_ID; 
	public String[] arr_PO_ITM_DESC;
	
	public String[] arr_POPRJID;
	public String[] arr_POPOID;
	public String[] arr_POPONUMBER;
	public String[] arr_PODITMID;   
	public String[] arr_PODITMDESC; 
	public String[] arr_PODEVICEIMEI;
	 
	
	public String[] I_Arr_Inw_No; 
	public String[] I_Arr_FROM_IMEI;
	public String[] I_Arr_INW_DATE;
	public String[] I_Arr_Inw_Time;
	public String[] I_Arr_PO_ID;
	public String[] I_Arr_PO_Type;
	public String[] I_Arr_Invoice;
	public String[] I_Arr_Vehicle;
	public String[] I_Arr_Driver;
	public String[] I_Arr_ProjectID;
	public String[] I_Arr_TRANS_STAT;
	public String[] I_Arr_STAT;
	public String[] I_Arr_Supplier;
	public String[] I_Arr_PONO;
	public String[] I_Arr_SAPDOCNO;

	public String[] I_Arr_CONSIGNMENT;
	public String[] I_Arr_MAT_DESC;
	
	public final String NAMESPACE = 			"http://tempuri.org/";
	
/*
	public final String URL =  			ip + 	"SES_DbService/SES.Admin/wsDeviceMst.asmx";
	public final String URL_Project =  	ip + 	"SES_DbService/SES.Admin/wsUserProjectMst.asmx";
	public final String URL_Trans =  	ip + 	"SES_DbService/SES.Trans/wsPurchaseOrders.asmx";
	public final String URL_Inward = 	ip + 	"SES_DbService/SES.Trans/wsInwardMst.asmx";
	public final String URL_Outward = 	ip + 	"SES_DbService/SES.Trans/wsOutwardMst.asmx";
*/

/*
	public final String URL =  			ip + 	"SESDBServices_Test/SES.Admin/wsDeviceMst.asmx";
	public final String URL_Project =  	ip + 	"SESDBServices_Test/SES.Admin/wsUserProjectMst.asmx";
	public final String URL_Trans =  	ip + 	"SESDBServices_Test/SES.Trans/wsPurchaseOrders.asmx";
	public final String URL_Inward = 	ip + 	"SESDBServices_Test/SES.Trans/wsInwardMst.asmx";
	public final String URL_Outward = 	ip + 	"SESDBServices_Test/SES.Trans/wsOutwardMst.asmx";
*/

	public final String URL =  			ip + 	"SESDBServices/SES.Admin/wsDeviceMst.asmx";
	public final String URL_Project =  	ip + 	"SESDBServices/SES.Admin/wsUserProjectMst.asmx";
	public final String URL_Trans =  	ip + 	"SESDBServices/SES.Trans/wsPurchaseOrders.asmx";
	public final String URL_Inward = 	ip + 	"SESDBServices/SES.Trans/wsInwardMst.asmx";
	public final String URL_Outward = 	ip + 	"SESDBServices/SES.Trans/wsOutwardMst.asmx";


	
	// ---- Get Latest Inward Number From Server
	public String Get_Inward_Number()
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/GetLastInwardNumberForDevice";
		final String METHOD_NAME = "GetLastInwardNumberForDevice";
		
		
		Global g = Global.getInstance();
		String imei = g.getIMEI();
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("decIMEI");
		propInfo1.setValue(imei);
		propInfo1.setType(String.class);
		request.addProperty(propInfo1);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Inward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			  
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  resss = obj.getProperty(0).toString();
				
		  }
		  catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}
	
	
	public String Get_Outward_Number()
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/GetLastOutwardNumberForDevice";
		final String METHOD_NAME = "GetLastOutwardNumberForDevice";
		
		
		Global g = Global.getInstance();
		String imei = g.getIMEI();
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("decIMEI");
		propInfo1.setValue(imei);
		propInfo1.setType(String.class);
		request.addProperty(propInfo1);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Outward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try 
		  {			
			  androidHttpTransport.call(SOAP_ACTION, envelope);			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;			  
			  resss = obj.getProperty(0).toString();			
		  }
		  catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}


	
	
	public String Get_General_Outward_Number()
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/GetLastGenOutwardNumberForDevice";
		final String METHOD_NAME = "GetLastGenOutwardNumberForDevice";
		
		
		Global g = Global.getInstance();
		String imei = g.getIMEI();
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("decIMEI");
		propInfo1.setValue(imei);
		propInfo1.setType(String.class);
		request.addProperty(propInfo1);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Outward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			  
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  resss = obj.getProperty(0).toString();
				
		  }
		  catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}
	
	//-------------------------------------------------------------------------
	
	
	
	public String Insert_Device_Details(String imei,String stat)
	{


		//------------------------
		try {

			Log.e(" function Insert_Device_Details 2",""+imei+","+stat);
			Log.e(" URL",""+URL);

		
		imei = imei.trim();
		
		String resss="sdf";
		Boolean var_b=false;
		//final String SOAP_ACTION = "http://tempuri.org/InsertDeviceDetails";
		final String SOAP_ACTION = "http://tempuri.org/InsertDeviceDetails";
		final String METHOD_NAME = "InsertDeviceDetails";
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("dcIMEI");
		propInfo1.setValue(imei);
		propInfo1.setType(Float.class);
		request.addProperty(propInfo1);

			Log.e(" imei",""+imei);
			Log.e(" stat",""+stat);
		
		
		PropertyInfo propInfo2 = new PropertyInfo();
		propInfo2.setName("strStatus");
		propInfo2.setValue(stat);
		propInfo2.setType(String.class);
		request.addProperty(propInfo2);
		
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.setOutputSoapObject(request);
		envelope.dotNet = true; // put this only if the web service is .NET one

		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"utf-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			

			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  		  
				resss = obj.getProperty(0).toString();
				
		  } catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		
		} catch (Exception e) 
		{
			 //System.out.println(e.getMessage());
			 
			 return "";
		}
		
	}
	
	
	
	
	public String Fetch_Project_Details(String imei)
	{
		
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/FetchProjectDetails";
		final String METHOD_NAME = "FetchProjectDetails";
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("dcDeviceIMEI");
		propInfo1.setValue(imei);
		propInfo1.setType(Float.class);
		request.addProperty(propInfo1);
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Project);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj,obj1,obj2,obj3,obj4,obj5;
			
				  obj= (SoapObject) envelope.getResponse();
				  obj1=(SoapObject) obj.getProperty(0);
				  obj2=(SoapObject) obj.getProperty(1);
				  obj3=(SoapObject) obj2.getProperty(0);
				  obj4=(SoapObject) obj3.getProperty(0);
				  
					int arr = obj3.getPropertyCount();
					String[] arr_MDPMPRJID =  new String[arr];
					String[] arr_MPRJCODE  =   new String[arr];
					String[] arr_MPRJNAME =  new String[arr];
					String[] arr_MPRJISALLOW =  new String[arr];

			  String[] arr_MPRJTIMEBOUND =  new String[arr];
			  String[] arr_MPRJTIMELIMIT =  new String[arr];
            
                for(int i=0; i < arr; i++)
                {
                	
                	SoapObject arraydata = (SoapObject)obj3.getProperty(i);
            
                	arr_MDPMPRJID[i] 		=   arraydata.getProperty("MDPMPRJID").toString();
					arr_MPRJCODE[i] 		=   arraydata.getProperty("MPRJCODE").toString();
					arr_MPRJNAME[i] 		=   arraydata.getProperty("MPRJNAME").toString();
					arr_MPRJISALLOW[i] 		=   arraydata.getProperty("MPRJIsOthAllow").toString();

					arr_MPRJTIMEBOUND[i] 		=   arraydata.getProperty("MPRJIsTimeBound").toString();
					arr_MPRJTIMELIMIT[i] 		=   arraydata.getProperty("MPRJTIMEMINUTES").toString();
                }
                
                
            	MDPMPRJID 	= arr_MDPMPRJID;
				MPRJCODE 	= arr_MPRJCODE;
				MPRJNAME 	= arr_MPRJNAME;
				MPRJISALLOW = arr_MPRJISALLOW;

			  MPRJTIMEBOUND 	= arr_MPRJTIMEBOUND;
			  MPRJTIMELIMIT = arr_MPRJTIMELIMIT;
			
				
		  } catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}
	
	
	
	
	

	public String Get_PO_DETAILS(String IMEI)
	{
		String a="";
		//////////////////////////////////////////////////////////////
		
		final String SOAP_ACTION = "http://tempuri.org/FetchPODTL";
		final String METHOD_NAME = "FetchPODTL";
		
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("dcIMEI");
		propInfo1.setValue(IMEI);
		propInfo1.setType(Float.class);
		request.addProperty(propInfo1);
		
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Trans);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj,obj1,obj2,obj3,obj4,obj5;
			  
			  
				obj= (SoapObject) envelope.getResponse();				
				obj1=(SoapObject) obj.getProperty(0);				
				obj2=(SoapObject) obj.getProperty(1);				
				obj3=(SoapObject) obj2.getProperty(0);				
				obj4=(SoapObject) obj3.getProperty(1);				
				int arr = obj3.getPropertyCount();
				
	        	 String[] Arr_XPOPRJID  = new String[arr]; 
	        	 String[] Arr_XPOJCODE = new String[arr];
	        	 String[] Arr_XPOPOID = new String[arr];
	        	 String[] Arr_XOPOPNUMBER = new String[arr];
	        	 String[] Arr_XPODATE = new String[arr];
	        	 String[] Arr_XPOSUPPNAME = new String[arr];
	        	 String[] Arr_XPOMATDESC = new String[arr];
	        	 String[] Arr_XPOSTATUS = new String[arr];
	        	 String[] Arr_XPODOCTYPE = new String[arr];
	        	 String[] Arr_XPODOCNO = new String[arr];
	        	
				for(int i=0;i<obj3.getPropertyCount();i++)
					//the method getPropertyCount() return the number of rows 
					{
					
					obj4=(SoapObject) obj3.getProperty(i);
					obj4.getProperty(0).toString();
					obj4.getProperty(1).toString();
					
					
							Arr_XPOPRJID[i] 	= obj4.getProperty(0).toString();
							Arr_XPOJCODE[i] 	=  obj4.getProperty(1).toString();
							Arr_XPOPOID[i] 		=  obj4.getProperty(2).toString();
							Arr_XOPOPNUMBER[i] 	=  obj4.getProperty(3).toString();
							Arr_XPODATE[i] 		=  obj4.getProperty(4).toString();
							Arr_XPOSUPPNAME[i] 	=  obj4.getProperty(5).toString();
							Arr_XPOMATDESC[i] 	=  obj4.getProperty(6).toString();
							Arr_XPOSTATUS[i] 	=  obj4.getProperty(7).toString();
							Arr_XPODOCTYPE[i] 	=  obj4.getProperty(8).toString();
							Arr_XPODOCNO[i] 	=  obj4.getProperty(9).toString();
					}
				
					arr_XPOPRJID 	=  Arr_XPOPRJID;
					arr_XPOJCODE 	= Arr_XPOJCODE;
					arr_XPOPOID 	= Arr_XPOPOID;
					arr_XOPOPNUMBER = Arr_XOPOPNUMBER;
					arr_XPODATE 	= Arr_XPODATE;
					arr_XPOSUPPNAME = Arr_XPOSUPPNAME;
					arr_XPOMATDESC 	= Arr_XPOMATDESC;
					arr_XPOSTATUS 	= Arr_XPOSTATUS;
					arr_XPODOCTYPE 	= Arr_XPODOCTYPE;
					arr_XPODOCNO 	= Arr_XPODOCNO;
					
					return a;
				 
		  } 
		  catch (Exception e) 
		  {
			  	
			  	a = "ERR";
				//e.printStackTrace();
				return a;
				
			}
		//////////////////////////////////////////////////////////
		
	}
	
	
	
	public String Get_PO_DETAILS_BY_DATE(String IMEI,String FRMDATE,String TODATE)
	{
		String a="";
		//////////////////////////////////////////////////////////////
		
		final String SOAP_ACTION = "http://tempuri.org/FETCH_PO_BY_DATE";
		final String METHOD_NAME = "FETCH_PO_BY_DATE";
		
		Log.e("FETCH_PO_BY_DATE","FETCH_PO_BY_DATE");
		Log.e("IMEI",IMEI);
		Log.e("FRMDATE",FRMDATE);
		Log.e("TODATE",TODATE);
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("dcIMEI");
		propInfo1.setValue(IMEI);
		propInfo1.setType(Float.class);
		request.addProperty(propInfo1);
		
		PropertyInfo propInfo2 = new PropertyInfo();
		propInfo2.setName("FROMDATE");
		propInfo2.setValue(FRMDATE);
		propInfo2.setType(String.class);
		request.addProperty(propInfo2);
		
		PropertyInfo propInfo3 = new PropertyInfo();
		propInfo3.setName("TODATE");
		propInfo3.setValue(TODATE);
		propInfo3.setType(String.class);
		request.addProperty(propInfo3);
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Trans);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj,obj1,obj2,obj3,obj4,obj5;
			  
			  
				obj= (SoapObject) envelope.getResponse();				
				obj1=(SoapObject) obj.getProperty(0);				
				obj2=(SoapObject) obj.getProperty(1);				
				obj3=(SoapObject) obj2.getProperty(0);				
				obj4=(SoapObject) obj3.getProperty(1);				
				int arr = obj3.getPropertyCount();
				
				Log.e("arr",""+String.valueOf(arr));
				
	        	 String[] Arr_XPOPRJID  = new String[arr]; 
	        	 String[] Arr_XPOJCODE = new String[arr];
	        	 String[] Arr_XPOPOID = new String[arr];
	        	 String[] Arr_XOPOPNUMBER = new String[arr];
	        	 String[] Arr_XPODATE = new String[arr];
	        	 String[] Arr_XPOSUPPNAME = new String[arr];
	        	 String[] Arr_XPOMATDESC = new String[arr];
	        	 String[] Arr_XPOSTATUS = new String[arr];
	        	 String[] Arr_XPODOCTYPE = new String[arr];
	        	 String[] Arr_XPODOCNO = new String[arr];
	        	 
	            
				for(int i=0;i<obj3.getPropertyCount();i++)
					//the method getPropertyCount() return the number of rows 
					{
					
					obj4=(SoapObject) obj3.getProperty(i);
					obj4.getProperty(0).toString();
					obj4.getProperty(1).toString();
					
					Log.e("PONo",""+obj4.getProperty(3).toString());
					
							Arr_XPOPRJID[i] 	= obj4.getProperty(0).toString();
							Arr_XPOJCODE[i] 	=  obj4.getProperty(1).toString();
							Arr_XPOPOID[i] 		=  obj4.getProperty(2).toString();
							Arr_XOPOPNUMBER[i] 	=  obj4.getProperty(3).toString();
							Arr_XPODATE[i] 		=  obj4.getProperty(4).toString();
							Arr_XPOSUPPNAME[i] 	=  obj4.getProperty(5).toString();
							Arr_XPOMATDESC[i] 	=  obj4.getProperty(6).toString();
							Arr_XPOSTATUS[i] 	=  obj4.getProperty(7).toString();
							Arr_XPODOCTYPE[i] 	=  obj4.getProperty(8).toString();
							Arr_XPODOCNO[i] 	=  obj4.getProperty(9).toString();
					}
				
					arr_XPOPRJID 	=  Arr_XPOPRJID;
					arr_XPOJCODE 	= Arr_XPOJCODE;
					arr_XPOPOID 	= Arr_XPOPOID;
					arr_XOPOPNUMBER = Arr_XOPOPNUMBER;
					arr_XPODATE 	= Arr_XPODATE;
					arr_XPOSUPPNAME = Arr_XPOSUPPNAME;
					arr_XPOMATDESC 	= Arr_XPOMATDESC;
					arr_XPOSTATUS 	= Arr_XPOSTATUS;
					arr_XPODOCTYPE  = Arr_XPODOCTYPE;
					arr_XPODOCNO  = Arr_XPODOCNO;
					
					return a;
				 
		  } 
		  catch (Exception e) 
		  {
			  	
			  	a = "ERR";
			  	Log.e("Error",e.toString());
				return a;
				
			}
		//////////////////////////////////////////////////////////
		
	}

	
	public String Sync_PO_ITEMS_DETAILS(String IMEI)
	{
		String a="";
		Log.e("SyncPOITMDTL","SyncPOITMDTL");
		Log.e("aktest","aktest");
		Log.e("IMEI","IMEI:"+IMEI);
		Log.e("URL_Trans",""+URL_Trans);


		
		final String SOAP_ACTION = "http://tempuri.org/FetchPODTL";
		final String METHOD_NAME = "FetchPODTL";
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("dcIMEI");
		propInfo1.setValue(IMEI);
		propInfo1.setType(Float.class);
		request.addProperty(propInfo1);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Trans);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj,obj1,obj2,obj3,obj4,obj5;
			  
				obj= (SoapObject) envelope.getResponse();

				obj1=(SoapObject) obj.getProperty(0);				
				obj2=(SoapObject) obj.getProperty(1);				
				obj3=(SoapObject) obj2.getProperty(0);				
				//obj4=(SoapObject) obj3.getProperty(1);
				//Log.e("obj4",obj4.toString());

				int arr = obj3.getPropertyCount();
				
				 String[] Arr_POPRJID  		= new String[arr];
	        	 String[] Arr_POPOID  		= new String[arr];
	        	 String[] Arr_POPONUMBER    = new String[arr];
	        	 String[] Arr_PODITMID   	= new String[arr];
	        	 String[] Arr_PODITMDESC   	= new String[arr];
	        	 String[] Arr_PODEVICEIMEI  = new String[arr];
	        	 
				for(int i=0;i<obj3.getPropertyCount();i++)
					//the method getPropertyCount() return the number of rows 
					{
					
						obj4=(SoapObject) obj3.getProperty(i);


						Arr_POPRJID[i] 		= obj4.getProperty(0).toString();
						Arr_POPOID[i] 		= obj4.getProperty(1).toString();
						Arr_POPONUMBER[i] 	=  obj4.getProperty(2).toString();
						Arr_PODITMID[i] 	=  obj4.getProperty(3).toString();
						Arr_PODITMDESC[i] 	=  obj4.getProperty(4).toString();
						Arr_PODEVICEIMEI[i] =  IMEI;					
					}
				
					arr_POPRJID 		=  Arr_POPRJID;
					arr_POPOID 			=  Arr_POPOID;
					arr_POPONUMBER 		=  Arr_POPONUMBER;
					arr_PODITMID 		=  Arr_PODITMID;
					arr_PODITMDESC 		=  Arr_PODITMDESC;
					arr_PODEVICEIMEI 	=  Arr_PODEVICEIMEI;
					
					return a;
				 
		  } 
		  catch (Exception e) 
		  {
			  	
			  	a = "ERR";
			  	Log.e("Error",e.toString());
				return a;
				
			}
		
	}
	
	
	public String Get_PO_ITEMS_DETAILS(String IMEI,String strPOCode)
	{
		String a="";
		Log.e("FetchPOITMDTL","FetchPOITMDTL");
		//////////////////////////////////////////////////////////////
		
		final String SOAP_ACTION = "http://tempuri.org/FetchPOITMDTL";
		final String METHOD_NAME = "FetchPOITMDTL";
		
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("dcIMEI");
		propInfo1.setValue(IMEI);
		propInfo1.setType(Float.class);
		request.addProperty(propInfo1);
		
		
		PropertyInfo propInfo2 = new PropertyInfo();
		propInfo2.setName("strPONumber");
		propInfo2.setValue(strPOCode);
		propInfo2.setType(String.class);
		request.addProperty(propInfo2);
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Trans);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj,obj1,obj2,obj3,obj4,obj5;
			  
				obj= (SoapObject) envelope.getResponse();
				//Log.e("obj",obj.toString());
				
				obj1=(SoapObject) obj.getProperty(0);
				//Log.e("obj1",obj1.toString());
				obj2=(SoapObject) obj.getProperty(1);
				//Log.e("obj2",obj2.toString());
				obj3=(SoapObject) obj2.getProperty(0);
				//Log.e("obj3",obj3.toString());
				//obj4=(SoapObject) obj3.getProperty(1);
				//Log.e("obj4",obj4.toString());
				
				int arr = obj3.getPropertyCount();
				
	        	 String[] Arr_XPOITMID  = new String[arr]; 
	        	 String[] Arr_XPOITMDESC = new String[arr];
	        	 
				for(int i=0;i<obj3.getPropertyCount();i++)
					//the method getPropertyCount() return the number of rows 
					{
					
					obj4=(SoapObject) obj3.getProperty(i);
					obj4.getProperty(0).toString();
					obj4.getProperty(1).toString();
					
					
					Arr_XPOITMID[i] 	= obj4.getProperty(0).toString();
					Arr_XPOITMDESC[i] 	=  obj4.getProperty(1).toString();
					
					}
				
					arr_PO_ITM_ID	=  Arr_XPOITMID;
					arr_PO_ITM_DESC	= Arr_XPOITMDESC;
					
					return a;
				 
		  } 
		  catch (Exception e) 
		  {
			  	
			  	a = "ERR";
			  	Log.e("Error",e.toString());
				return a;
				
			}
		//////////////////////////////////////////////////////////
		
	}
	
	public String Send_Inward_Bck(StringArraySerializer Arr_Inward_Bck)
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/InsertInwardDetails";
		final String METHOD_NAME = "InsertInwardDetails";
		
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("strFldNameValPair");
		propInfo1.setValue(Arr_Inward_Bck);
		propInfo1.setType(Arr_Inward_Bck.getClass());
		request.addProperty(propInfo1);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		Log.e("request",""+request);
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Inward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  Log.e("call","call");
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  //SoapObject obj = (SoapObject)envelope.getResponse();
			  Log.e("SoapObject","SoapObject");
			  resss = obj.getProperty(0).toString();
			  Log.e("obj.getProperty","obj.getProperty");
		  }
		  catch (Exception e) 
		  {
			  Log.e("E",""+e.toString());
				e.printStackTrace();
				resss ="ERR";
				return e.toString();
			}
		 
		return resss;
		  
	}


	public String Send_Outward_Bck(StringArraySerializer Arr_Outward_Bck)
	{
		try {

		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/InsertOutwardDetails";
		final String METHOD_NAME = "InsertOutwardDetails";
		
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("strFldNameValPair");
		propInfo1.setValue(Arr_Outward_Bck);
		propInfo1.setType(Arr_Outward_Bck.getClass());
		request.addProperty(propInfo1);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
	
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Outward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			  
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  
			  resss = obj.getProperty(0).toString();
			
				
		  }
		  catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;

		}
		catch (Exception ex)
		{
			return  ex.toString();
		}
	}

	
	public String Send_General_Outward_Bck(StringArraySerializer Arr_Outward_Bck)
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/InsertGenOutwardDetails";
		final String METHOD_NAME = "InsertGenOutwardDetails";
		
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("strFldNameValPair");
		propInfo1.setValue(Arr_Outward_Bck);
		propInfo1.setType(Arr_Outward_Bck.getClass());
		request.addProperty(propInfo1);
		
		
		
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
	
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Outward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			  
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  
			  resss = obj.getProperty(0).toString();
			
				
		  }
		  catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}

	
	
	
	
	
	public String Send_save_conformation(String U_ID)
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/PushInwardDetailsFromTmpToMain";
		final String METHOD_NAME = "PushInwardDetailsFromTmpToMain";
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("strUniqueID");
		propInfo1.setValue(U_ID);
		propInfo1.setType(String.class);
		request.addProperty(propInfo1);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Inward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  
			  resss = "";
			  
		  } catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}
	
	
	
	public String Send_save_conformation_outward(String U_ID)
	{	
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/PushOutwardDetailsFromTmpToMain";
		final String METHOD_NAME = "PushOutwardDetailsFromTmpToMain";
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("strUniqueID");
		propInfo1.setValue(U_ID);
		propInfo1.setType(String.class);
		request.addProperty(propInfo1);
		
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Outward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  
			  
		  } catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}
	
	
	
	
	public String Send_save_conformation_general_outward(String U_ID)
	{
		
		
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/PushGenOutwardDetailsFromTmpToMain";
		final String METHOD_NAME = "PushGenOutwardDetailsFromTmpToMain";
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("strUniqueID");
		propInfo1.setValue(U_ID);
		propInfo1.setType(String.class);
		request.addProperty(propInfo1);
		
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Outward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  
			  
		  } catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}
	
	public String Send_Inward_Images(StringArraySerializer Arr_Inward_Bck)
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/UpdateInwardImageDetails";
		final String METHOD_NAME = "UpdateInwardImageDetails";
		
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("strFldNameValPair");
		propInfo1.setValue(Arr_Inward_Bck);
		propInfo1.setType(Arr_Inward_Bck.getClass());
		request.addProperty(propInfo1);
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		 
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Inward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			  
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  
			//  resss = obj.getProperty(0).toString();
			
				
		  }
		  catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}

	
	
	
	public String Send_Outward_Images(StringArraySerializer Arr_Inward_Bck)
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/UpdateOutwardImageDetails";
		final String METHOD_NAME = "UpdateOutwardImageDetails";
		
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("strFldNameValPair");
		propInfo1.setValue(Arr_Inward_Bck);
		propInfo1.setType(Arr_Inward_Bck.getClass());
		request.addProperty(propInfo1);
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Outward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			  
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  
			//  resss = obj.getProperty(0).toString();
			
				
		  }
		  catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}

	
	
	public String Send_General_Outward_Images(StringArraySerializer Arr_Inward_Bck)
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/UpdateGenOutwardImageDetails";
		final String METHOD_NAME = "UpdateGenOutwardImageDetails";
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("strFldNameValPair");
		propInfo1.setValue(Arr_Inward_Bck);
		propInfo1.setType(Arr_Inward_Bck.getClass());
		request.addProperty(propInfo1);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Outward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try 
		  {
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  SoapObject obj= (SoapObject) envelope.bodyIn;
			  
			  
			//  resss = obj.getProperty(0).toString();
			
				
		  }
		  catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}


	public String Get_Server_Version() 
	{
		final String SOAP_ACTION = "http://tempuri.org/Get_current_version";
		final String METHOD_NAME = "Get_current_version";

		String a="";

		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);


		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);

		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Project);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		androidHttpTransport.debug = true;

		try 
		{

			androidHttpTransport.call(SOAP_ACTION, envelope);
			SoapObject obj,obj2;
			obj= (SoapObject) envelope.bodyIn;
			a = obj.toString();

		} 
		catch (Exception e) 
		{
			a = "ERR";
			e.printStackTrace();
		}
		return a;
	
	}	
	
	
	
	// Fetch Other Device Inward Entry

	public String Fetch_Other_Device_Inward(String str_prj_id)
	{
		String a="";
		
		final String SOAP_ACTION = "http://tempuri.org/FetchOtherDeviceNonOutwardInwardData";
		final String METHOD_NAME = "FetchOtherDeviceNonOutwardInwardData";

		Global g_imei = Global.getInstance();

		Log.e("FetchOtherDeviceNonOutwardInwardData","FetchOtherDeviceNonOutwardInwardData");
		Log.e("decProjectID",""+str_prj_id);
		Log.e("decIMEI",""+g_imei.getIMEI());



		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("decProjectID");
		propInfo1.setValue(str_prj_id);
		propInfo1.setType(Float.class);
		request.addProperty(propInfo1);
		
		PropertyInfo propInfo11 = new PropertyInfo();
		propInfo11.setName("decIMEI");
		propInfo11.setValue(g_imei.getIMEI());
		propInfo11.setType(Float.class);
		request.addProperty(propInfo11);
		
		
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Inward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj,obj1,obj2,obj3,obj4,obj5;
			  
			  
			  
			  
				obj= (SoapObject) envelope.getResponse();
				
				obj1=(SoapObject) obj.getProperty(0);
				obj2=(SoapObject) obj.getProperty(1);
				obj3=(SoapObject) obj2.getProperty(0);

				int arr = obj3.getPropertyCount();
			  Log.e("obj",""+obj.toString());
			  Log.e("obj3 arr count",""+arr);
			
	        	 String[] Arr_Inw_No  		= new String[arr]; 
	        	 String[] Arr_FROM_IMEI 	= new String[arr];
	        	 String[] Arr_INW_DATE 		= new String[arr];
	        	 String[] Arr_Inw_Time 		= new String[arr];
	        	 String[] Arr_PO_ID 		= new String[arr];
	        	 String[] Arr_PO_Type 		= new String[arr];
	        	 String[] Arr_Invoice 		= new String[arr];
	        	 String[] Arr_Vehicle 		= new String[arr];
	        	 String[] Arr_Driver 		= new String[arr];
	        	 String[] Arr_ProjectID 	= new String[arr];
	        	 String[] Arr_TRANS_STAT 	= new String[arr];
	        	 String[] Arr_STAT 			= new String[arr];
	        	 String[] Arr_Supplier 		= new String[arr];
	        	 String[] Arr_PONO 			= new String[arr];
	        	 String[] Arr_SAPDOCNO		= new String[arr];
			  String[] Arr_CONSIGNMENT 			= new String[arr];
			  String[] Arr_MAT_DESC 		= new String[arr];

				for(int i=0;i<obj3.getPropertyCount();i++)
					//the method getPropertyCount() return the number of rows 
					{
					
					obj4=(SoapObject) obj3.getProperty(i);
						Log.e("obj4",""+obj4.toString());
					
					 Arr_Inw_No[i]  		= obj4.getProperty(0).toString();
						Log.e("in for loop","0");
		        	 Arr_FROM_IMEI[i] 		= obj4.getProperty(1).toString();
						Log.e("in for loop","1");
		        	 Arr_INW_DATE[i] 		= obj4.getProperty(2).toString();
						Log.e("in for loop","2");
		        	 Arr_Inw_Time[i]		= obj4.getProperty(3).toString();
						Log.e("in for loop","3");
		        	 Arr_PO_ID[i] 			= obj4.getProperty(4).toString();
						Log.e("in for loop","4");
		        	 Arr_PO_Type[i] 		= obj4.getProperty(5).toString();
						Log.e("in for loop","5");
		        	 Arr_Invoice[i] 		= obj4.getProperty(6).toString();
						Log.e("in for loop","6");
		        	 Arr_Vehicle[i] 		= obj4.getProperty(7).toString();
						Log.e("in for loop","7");
		        	 Arr_Driver[i] 			= obj4.getProperty(8).toString();
						Log.e("in for loop","8");

		        	 Arr_ProjectID[i] 		= obj4.getProperty(9).toString();
						Log.e("in for loop","9");
		        	 Arr_TRANS_STAT[i] 		= obj4.getProperty(10).toString();
						Log.e("in for loop","10");
		        	 Arr_STAT[i] 			= obj4.getProperty(11).toString();
						Log.e("in for loop","011");
		        	 Arr_Supplier[i] 		= obj4.getProperty(12).toString();
						Log.e("in for loop","012");
		        	 Arr_PONO[i] 			= obj4.getProperty(13).toString();
						Log.e("in for loop","013");
		        	 Arr_SAPDOCNO[i] 		= obj4.getProperty(14).toString();
						Log.e("in for loop","014");

					/*	Arr_CONSIGNMENT[i] 			= obj4.getProperty(15).toString();
						Log.e("in for loop","015");
						Arr_MAT_DESC[i] 		= obj4.getProperty(16).toString();
						Log.e("in for loop","016");*/

						Arr_CONSIGNMENT[i] 			= "";
						Log.e("in for loop","015");
						Arr_MAT_DESC[i] 		= "";
						Log.e("in for loop","016");

					}

			  Log.e("after for loop","after for loop");
			
					I_Arr_Inw_No 		=  Arr_Inw_No;
					I_Arr_FROM_IMEI 	= Arr_FROM_IMEI;
					I_Arr_INW_DATE	 	= Arr_INW_DATE;
					I_Arr_Inw_Time 		= Arr_Inw_Time;
					I_Arr_PO_ID 		= Arr_PO_ID;
					I_Arr_PO_Type 		= Arr_PO_Type;
					I_Arr_Invoice 		= Arr_Invoice;
					I_Arr_Vehicle 		= Arr_Vehicle;
					I_Arr_Driver 		= Arr_Driver;
					I_Arr_ProjectID 	= Arr_ProjectID;
					I_Arr_TRANS_STAT 	= Arr_TRANS_STAT;
					I_Arr_STAT 			= Arr_STAT;
					I_Arr_Supplier 		= Arr_Supplier;
					I_Arr_PONO 		    = Arr_PONO;
					I_Arr_SAPDOCNO	    = Arr_SAPDOCNO;

			  		I_Arr_CONSIGNMENT	= Arr_CONSIGNMENT;
			  		I_Arr_MAT_DESC	    = Arr_MAT_DESC;
					return a;
				 
		  } 
		  catch (Exception e) 
		  {
			  	
			  	a = "ERR";
				//e.printStackTrace();
				return a;
				
			}
		//////////////////////////////////////////////////////////
		
	}
	
	
	
	
	

	public String Update_Other_Device_Outwards(String str_IMEI,String str_INW_NO)
	{
		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/UpdateOtherDeviceInwardAsOutward";
		final String METHOD_NAME = "UpdateOtherDeviceInwardAsOutward";
		
		
		
		Global g = Global.getInstance();
		String imei = g.getIMEI();
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("decIMEI");
		propInfo1.setValue(str_IMEI);
		propInfo1.setType(Float.class);
		request.addProperty(propInfo1);
		
		
		PropertyInfo propInfo11 = new PropertyInfo();
		propInfo11.setName("intInwNo");
		propInfo11.setValue(str_INW_NO);
		propInfo11.setType(Integer.class);
		request.addProperty(propInfo11);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Inward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {
			  
			
			  androidHttpTransport.call(SOAP_ACTION, envelope);
			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;
				
		  }
		  catch (Exception e) 
		  {
				e.printStackTrace();
				resss ="ERR";
				return resss;
			}
		 
		return resss;
		  
	}
	
	
	public String Send_Inward_PO_ITM(String DeviceIMEI,int inwno,String bln_POWise,StringArraySerializer Arr_Inward_Bck)
	{		
		String resss="sdf";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/Insert_PO_Items";
		final String METHOD_NAME = "Insert_PO_Items";
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("MDEVIMEI");
		propInfo1.setValue(DeviceIMEI);
		propInfo1.setType(Float.class);
		request.addProperty(propInfo1);
		
		PropertyInfo propInfo2 = new PropertyInfo();
		propInfo2.setName("INWNO");
		propInfo2.setValue(inwno);
		propInfo2.setType(Integer.class);
		request.addProperty(propInfo2);
		
		PropertyInfo propInfo4 = new PropertyInfo();
		propInfo4.setName("bln_Powise");
		propInfo4.setValue(bln_POWise);
		propInfo4.setType(String.class);
		request.addProperty(propInfo4);
		
		PropertyInfo propInfo13 = new PropertyInfo();
		propInfo13.setName("arr_POITM");
		propInfo13.setValue(Arr_Inward_Bck);
		propInfo13.setType(Arr_Inward_Bck.getClass());
		request.addProperty(propInfo13);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(
				SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Inward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		  androidHttpTransport.debug = true;
			
		  try {			  
			  androidHttpTransport.call(SOAP_ACTION, envelope);			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;				
			  Log.e("Send_Inward_PO_ITM","Send_Inward_PO_ITM");
		  }
		  catch (Exception e) 
		  {
			  Log.e("Error","Error");
				e.printStackTrace();
				resss ="ERR";				
				return resss;
			}
		  
		return resss;
		  
	}


	public String Send_Offline_Inward_PO_ITM(StringArraySerializer ArrDeviceIMEI,StringArraySerializer Arrinwno,StringArraySerializer Arr_bln_POWise,StringArraySerializer Arr_PO_Itm)
	{		
		String resss="OK";
		Boolean var_b=false;
		final String SOAP_ACTION = "http://tempuri.org/Insert_Offline_PO_Items";
		final String METHOD_NAME = "Insert_Offline_PO_Items";
		
		Log.e("Insert_Offline_PO_Items","Insert_Offline_PO_Items");
		
		SoapObject request = new SoapObject(NAMESPACE, METHOD_NAME);
		
		PropertyInfo propInfo1 = new PropertyInfo();
		propInfo1.setName("ArrMDEVIMEI");
		propInfo1.setValue(ArrDeviceIMEI);
		propInfo1.setType(ArrDeviceIMEI.getClass());
		request.addProperty(propInfo1);
		
		PropertyInfo propInfo2 = new PropertyInfo();
		propInfo2.setName("ArrINWNO");
		propInfo2.setValue(Arrinwno);
		propInfo2.setType(Arrinwno.getClass());
		request.addProperty(propInfo2);
		
		PropertyInfo propInfo4 = new PropertyInfo();
		propInfo4.setName("Arrbln_Powise");
		propInfo4.setValue(Arr_bln_POWise);
		propInfo4.setType(Arr_bln_POWise.getClass());
		request.addProperty(propInfo4);
		
		PropertyInfo propInfo13 = new PropertyInfo();
		propInfo13.setName("arr_POITM");
		propInfo13.setValue(Arr_PO_Itm);
		propInfo13.setType(Arr_PO_Itm.getClass());
		request.addProperty(propInfo13);
		
		SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
		envelope.dotNet = true; // put this only if the web service is .NET one
		envelope.setOutputSoapObject(request);
		
		HttpTransportSE androidHttpTransport = new HttpTransportSE(URL_Inward);
		androidHttpTransport.setXmlVersionTag("<?xml version=\"1.0\" encoding= \"UTF-8\"?>");
		androidHttpTransport.debug = true;
			
		  try {			  
			  androidHttpTransport.call(SOAP_ACTION, envelope);			  
			  SoapObject obj= (SoapObject) envelope.bodyIn;							  
		  }
		  catch (Exception e) 
		  {
			  Log.e("Error","Error"+e.toString());
				e.printStackTrace();
				resss ="ERR";				
				return resss;
			}
		  
		return resss;
		  
	}
	
}
