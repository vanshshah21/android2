package com.db;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.global.Global;
/*
Created By : 
Aakash K Kambad
SourcePro InfoTech Pvt Ltd 
*/
public class DatabaseHandler_Dashboard extends SQLiteOpenHelper 
{

	private static final int 	DATABASE_VERSION 		= 3;
	private static final String DATABASE_NAME 			= "db_ses.db";
	private static final String APPVER					= "APPVER";
	
	// DEVICE TABLE
	private static final String TABLE_NAME 				= "tbl_dev_mst";
	private static final String DEV_ID 					= "DEV_ID";
	private static final String DEV_IMEI 				= "DEV_IMEI";
	private static final String DEV_STAT 				= "DEV_STAT";
	private static final String DEV_CREDT 				= "DEV_CREDT";
	
	
	// PROJECT TABLE
	private static final String TABLE_NAME2 			= "tbl_dev_prjmatrix";
	
	private static final String P_PRJ_ID 				= "P_PRJ_ID";
	private static final String P_PRJ_CODE 				= "P_PRJ_CREDT";
	private static final String P_PRJ_NAME 				= "P_PRJ_USRID";
	//private static final String P_PRJ_IsAllowOther 	= "P_PRJ_IsAllowOther";
	private static final String P_PRJ_TIMEBOUND 		= "P_PRJ_TIMEBOUND";
	private static final String P_PRJ_TIMEMINUTES 		= "P_PRJ_TIMEMINUTES";
	
	// INWARD TABLE
	private static final String TBL_INWARD 				= "tbl_inward";
	
	private static final String I_IMEI 					= "I_IMEI";
	private static final String I_NO 					= "I_NO";
	private static final String I_DATE 					= "I_DATE";
	private static final String I_TIME 					= "I_TIME";
	private static final String I_PO_ID 				= "I_PO_ID";
	private static final String I_PO_TYPE 				= "I_PO_TYPE";
	private static final String I_INVOICE_NO 			= "I_INVOICE_NO";
	private static final String I_VEHICLE_NO 			= "I_VEHICLE_NO";
	private static final String I_DRIVER_NAME 			= "I_DRIVER_NAME";
	private static final String I_SNAP1 				= "I_SNAP1";
	private static final String I_SNAP2 				= "I_SNAP2";
	private static final String I_SNAP3 				= "I_SNAP3";
	private static final String I_PRJ_ID 				= "I_PRJ_ID";
	private static final String I_TRANS_STAT 			= "I_TRANS_STAT";
	private static final String I_STAT 					= "I_STAT";
	private static final String I_SUPP_NAME				= "I_SUPP_NAME";
	private static final String I_CONSIGNMENT			= "I_CONSIGNMENT";
	private static final String I_MAT_DESC				= "I_MAT_DESC";

	//private static final String I_PONO					= "I_PONO";
	//private static final String I_SAPDOCNO				= "I_SAPDOCNO";
	
	
	
	// PO TABLE
	private static final String TBL_PURCHASEORDER 		= "tbl_po";
	
	private static final String XPOPRJID 				= "XPOPRJID"; 
	private static final String XPOJCODE 				=  "XPOJCODE";
	private static final String XPOPOID 				=  "XPOPOID";
	private static final String XOPOPNUMBER 			=  "XOPOPNUMBER";
	private static final String XPODATE 				=  "XPODATE";
	private static final String XPOSUPPNAME 			=  "XPOSUPPNAME";
	private static final String XPOMATDESC 				=  "XPOMATDESC";
	private static final String XPOSTATUS 				=  "XPOSTATUS";
	//private static final String XPODOCTYPE 			=  "XPODOCTYPE";
	//private static final String XPODOCNO 				=  "XPODOCNO";
	

	// OUTWARD TABLE
	private static final String TBL_OUTWARD 			= "tbl_outward";
	
	private static final String O_NO 					=  "O_NO"; 	
	private static final String O_INWARD_NO 			=  "O_INWARD_NO";
	private static final String O_DATE 					=  "O_DATE";
	private static final String O_TIME 					=  "O_TIME";
	private static final String O_SNAP1 				=  "O_SNAP1";
	private static final String O_SNAP2 				=  "O_SNAP2";	
	private static final String O_TRANS_STAT 			=  "O_TRANS_STAT";
	private static final String O_PRJ_ID 				=  "O_PRJ_ID";
	private static final String O_DEVICE_IMEI			=  "O_DEVICE_IMEI";
	private static final String O_VEHICLE_NO 			=  "O_VEHICLE_NO";
	private static final String O_IMEI_OF_INW 			=  "O_IMEI_OF_INW";
	
	// PROJECT LAST_NUMBERS
	private static final String TBL_LAST_NUMBERS 		= "tbl_last_numbers";
	
	private static final String L_INWARD_NO 			= "L_INWARD_NO";
	private static final String L_OUTWARD_NO			= "L_OUTWARD_NO";
	private static final String L_GENERAL_NO			= "L_GENERAL_NO";
	
	// GENERAL OUTWARD TABLE
	private static final String TBL_GEN_OUTWARD 		= "tbl_gen_outward";
	private static final String G_O_NO 					=  "G_O_NO"; 	
	private static final String G_O_DATE 				=  "G_O_DATE";
	private static final String G_O_TIME 				=  "G_O_TIME";
	private static final String G_O_VEHICLE_NO 			=  "G_O_VEHICLE_NO";
	private static final String G_O_SNAP1 				=  "G_O_SNAP1";
	private static final String G_O_TRANS_STAT 			=  "G_O_TRANS_STAT";
	private static final String G_O_PRJ_ID 				=  "G_O_PRJ_ID";
	private static final String G_O_DEVICE_IMEI			=  "G_O_DEVICE_IMEI";	
	private static final String G_O_REMARK				=  "G_O_REMARK";
	
	//AkRv-26-08-2017
	/*
	private static final String G_O_PO_ID 				= "G_O_PO_ID";
	private static final String G_O_SUPP_NAME			= "G_O_SUPP_NAME";	
	private static final String G_O_DRIVER_NAME 		= "G_O_DRIVER_NAME";
	private static final String G_O_PO_NO				= "G_O_PO_NO";
	private static final String G_O_SAPDOCNO			=  "G_O_SAPDOCNO";
	*/
	
	// PO ITM TABLE
	private static final String TBL_PO_ITM 				= "TBL_PO_ITM";
	private static final String POPRJID 				=  "POPRJID";
	private static final String POPOID 					=  "POPOID"; 	
	private static final String POPONUMBER 				=  "POPONUMBER";
	private static final String PODITMID 				=  "PODITMID";
	private static final String PODITMDESC 				=  "PODITMDESC";
	private static final String PODEVICEIMEI 			=  "PODEVICEIMEI";
	
	// INWARD PO ITM TABLE
	private static final String TBL_INWARDPO_ITM 		= "TBL_INWARDPO_ITM";
	private static final String IPODEVIMEI 				=  "IPODEVIMEI";
	private static final String IPOINWNO 				=  "IPOINWNO"; 	
	private static final String IPO_Powise 				=  "IPO_Powise";
	private static final String IPO_POITM 				=  "IPO_POITM";
	
	
	//--NEW COLLUMNS-------------------------------------------------------------------------
	//private static final String TABLE_NAME2 			= "tbl_dev_prjmatrix";
	private static final String P_PRJ_IsAllowOther 		= "P_PRJ_IsAllowOther";
	//---------------------------------------------------------------------------
	//private static final String TBL_INWARD 				= "tbl_inward";
	private static final String I_PONO					= "I_PONO";
	private static final String I_SAPDOCNO				= "I_SAPDOCNO";
	//---------------------------------------------------------------------------
	//private static final String TBL_PURCHASEORDER 		= "tbl_po";
	private static final String XPODOCTYPE 				=  "XPODOCTYPE";
	private static final String XPODOCNO 				=  "XPODOCNO";
	//---------------------------------------------------------------------------
	//private static final String TBL_GEN_OUTWARD 		= "tbl_gen_outward";
	private static final String G_O_PO_ID 				= "G_O_PO_ID";
	private static final String G_O_SUPP_NAME			= "G_O_SUPP_NAME";	
	private static final String G_O_DRIVER_NAME 		= "G_O_DRIVER_NAME";
	private static final String G_O_PO_NO				= "G_O_PO_NO";
	private static final String G_O_SAPDOCNO			= "G_O_SAPDOCNO";
	private static final String G_O_SNAP2 				= "G_O_SNAP2";
	private static final String G_O_GATEPASSNO 				= "G_O_GATEPASSNO";
	private static final String G_O_RECIPIENT 				= "G_O_RECIPIENT";
	//---------------------------------------------------------------------------
	
	
	public DatabaseHandler_Dashboard(Context context) 
	{
		// TODO Auto-generated constructor stub
		super(context, DATABASE_NAME, null, DATABASE_VERSION);	
	}

	@Override
	public void onCreate(SQLiteDatabase db) {
		// TODO Auto-generated method stub
		
		Log.e("onCreate","onCreate");
		String CREATE_DEVICE_TABLE = "CREATE TABLE " + TABLE_NAME + "("
		+ DEV_ID 		+ " TEXT,"
		+ DEV_IMEI 		+ " TEXT,"
		+ DEV_STAT 		+ " TEXT,"
		+ DEV_CREDT 	+ " TEXT"		
		+ ")";
		db.execSQL(CREATE_DEVICE_TABLE);
		
		
		String CREATE_PRJ_TABLE = "CREATE TABLE " + TABLE_NAME2 + "("		
		+ P_PRJ_ID 		+ " TEXT,"
		+ P_PRJ_CODE 	+ " TEXT,"
		+ P_PRJ_NAME 	+ " TEXT,"
		+ P_PRJ_IsAllowOther 	+ " TEXT,"
				+ P_PRJ_TIMEBOUND 	+ " TEXT,"
				+ P_PRJ_TIMEMINUTES 	+ " TEXT"
		+ ")";
		db.execSQL(CREATE_PRJ_TABLE);
		
		
		String CREATE_PO_TABLE = "CREATE TABLE " + TBL_PURCHASEORDER + "("
		+ XPOPRJID   	+  " TEXT,"
		+ XPOJCODE   	+  " TEXT,"		
		+ XPOPOID   	+  " TEXT,"
		+ XOPOPNUMBER   +  " TEXT,"
		+ XPODATE   	+  " TEXT,"
		+ XPOSUPPNAME   +  " TEXT,"		
		+ XPOMATDESC   	+  " TEXT,"
		+ XPOSTATUS   	+  " TEXT,"
		+ XPODOCTYPE   	+  " TEXT,"
		+ XPODOCNO   	+  " TEXT"
		+ ")";
		db.execSQL(CREATE_PO_TABLE);
		
		String CREATE_INWARD_TABLE = "CREATE TABLE " + TBL_INWARD + "("
				+ I_NO  		+  " TEXT,"
				+ I_IMEI  		+  " TEXT,"		
				+ I_DATE  		+  " TEXT,"
				+ I_TIME  		+  " TEXT,"
				+ I_PO_ID  		+  " TEXT,"
				+ I_PO_TYPE  	+  " TEXT,"		
				+ I_INVOICE_NO  +  " TEXT,"
				+ I_VEHICLE_NO  +  " TEXT,"
				+ I_DRIVER_NAME +  " TEXT,"
				+ I_SNAP1  		+  " TEXT,"
				+ I_SNAP2  		+  " TEXT,"
				+ I_SNAP3  		+  " TEXT,"
				+ I_PRJ_ID  	+  " TEXT,"
				+ I_TRANS_STAT 	+  " TEXT,"
				+ I_STAT 		+  " TEXT,"
				+ I_SUPP_NAME 	+  " TEXT,"
				+ I_PONO 		+  " TEXT,"
				+ I_SAPDOCNO 	+  " TEXT,"
				+ I_CONSIGNMENT +  " TEXT,"
				+ I_MAT_DESC 	+  " TEXT"
				+ ")";
				db.execSQL(CREATE_INWARD_TABLE);
				
		
		String CREATE_OUTWARD_TABLE = "CREATE TABLE " + TBL_OUTWARD + "("
		+ O_NO    		+  " TEXT,"
		+ O_INWARD_NO   +  " TEXT,"		
		+ O_DATE    	+  " TEXT,"
		+ O_TIME    	+  " TEXT,"
		+ O_SNAP1    	+  " TEXT,"
		+ O_SNAP2    	+  " TEXT,"		
		+ O_TRANS_STAT  +  " TEXT,"
		+ O_PRJ_ID  	+  " TEXT,"
		+ O_DEVICE_IMEI	+  " TEXT,"		
		+ O_VEHICLE_NO  +  " TEXT,"
		+ O_IMEI_OF_INW +  " TEXT"
		+ ")";
		db.execSQL(CREATE_OUTWARD_TABLE);
		
		String CREATE_GEN_OUTWARD_TABLE = "CREATE TABLE " + TBL_GEN_OUTWARD + "("
		+ G_O_NO    			+  " TEXT,"
		+ G_O_DATE    			+  " TEXT,"
		+ G_O_TIME    			+  " TEXT,"		
		+ G_O_VEHICLE_NO  		+  " TEXT,"
		+ G_O_REMARK  			+  " TEXT,"
		+ G_O_SNAP1    			+  " TEXT,"
		+ G_O_TRANS_STAT  		+  " TEXT,"
		+ G_O_PRJ_ID  			+  " TEXT,"
		+ G_O_DEVICE_IMEI		+  " TEXT,"
		
		+ G_O_PO_ID				+  " TEXT,"
		+ G_O_SUPP_NAME			+  " TEXT,"
		+ G_O_DRIVER_NAME		+  " TEXT,"
		+ G_O_PO_NO				+  " TEXT,"
		+ G_O_SAPDOCNO			+  " TEXT,"
		+ G_O_SNAP2			    +  " TEXT,"
		+ G_O_GATEPASSNO		+  " TEXT,"
		+ G_O_RECIPIENT			+  " TEXT"
		+ ")";
		db.execSQL(CREATE_GEN_OUTWARD_TABLE);
		
		
		String CREATE_LAST_NUMBER_TABLE = "CREATE TABLE " + TBL_LAST_NUMBERS + "("
				+ L_INWARD_NO    		+  " TEXT,"
				+ L_OUTWARD_NO   		+  " TEXT,"		
				+ L_GENERAL_NO			+  " TEXT"			
				+ ")";
				db.execSQL(CREATE_LAST_NUMBER_TABLE);
				
				
		String CREATE_PO_ITM_TABLE = "CREATE TABLE " + TBL_PO_ITM + "("
		+ POPRJID    		+  " TEXT,"
		+ POPOID    		+  " TEXT,"
		+ POPONUMBER   		+  " TEXT,"		
		+ PODITMID			+  " TEXT,"
		+ PODITMDESC		+  " TEXT,"
		+ PODEVICEIMEI		+  " TEXT"		
		+ ")";
		db.execSQL(CREATE_PO_ITM_TABLE);
		
		String CREATE_INWARDPO_ITM_TABLE = "CREATE TABLE " + TBL_INWARDPO_ITM + "("
		+ IPODEVIMEI    		+  " TEXT,"
		+ IPOINWNO     		+  " TEXT,"
		+ IPO_Powise   		+  " TEXT,"		
		+ IPO_POITM			+  " TEXT"				
		+ ")";
		db.execSQL(CREATE_INWARDPO_ITM_TABLE);
		
		
	}

	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) 
	{
		Log.e("onUpgrade","onUpgrade");
		// TODO Auto-generated method stub
		Log.e("oldVersion",""+oldVersion);
		Log.e("newVersion",""+newVersion);
		
		String Alter_TBL_GEN_OUTWARDG_O_SNAP2
		 = "ALTER TABLE "+ TBL_GEN_OUTWARD + " ADD COLUMN " + G_O_SNAP2+ " string DEFAULT '';";
		
		String Alter_TBL_GEN_OUTWARDG_O_SAPDOCNO
		 = "ALTER TABLE "+ TBL_GEN_OUTWARD + " ADD COLUMN " + G_O_SAPDOCNO + " string DEFAULT 'MIGRTN';";
		
		String Alter_TBL_GEN_OUTWARDG_O_PO_NO
		 = "ALTER TABLE "+ TBL_GEN_OUTWARD + " ADD COLUMN " + G_O_PO_NO + " string DEFAULT 'MIGRTN';";
		
		String Alter_TBL_GEN_OUTWARDG_O_DRIVER_NAME
		 = "ALTER TABLE "+ TBL_GEN_OUTWARD + " ADD COLUMN " + G_O_DRIVER_NAME + " string DEFAULT 'MIGRTN';";
		
		String Alter_TBL_GEN_OUTWARDG_O_SUPP_NAME
		 = "ALTER TABLE "+ TBL_GEN_OUTWARD + " ADD COLUMN " + G_O_SUPP_NAME + " string DEFAULT 'MIGRTN';";
		
		String Alter_TBL_GEN_OUTWARDG_O_PO_ID
		 = "ALTER TABLE "+ TBL_GEN_OUTWARD + " ADD COLUMN " + G_O_PO_ID + " string DEFAULT 'MIGRTN';";
		
		String Alter_TBL_PURCHASEORDERXPODOCTYPE
		 = "ALTER TABLE "+ TBL_PURCHASEORDER + " ADD COLUMN " + XPODOCTYPE + " string DEFAULT 'MIGRTN';";
		
		String Alter_TBL_PURCHASEORDERXXPODOCNO
		 = "ALTER TABLE "+ TBL_PURCHASEORDER + " ADD COLUMN " + XPODOCNO + " string DEFAULT 'MIGRTN';";
	
		String Alter_TBL_INWARDI_PONO
		 = "ALTER TABLE "+ TBL_INWARD + " ADD COLUMN " + I_PONO + " string DEFAULT 'MIGRTN';";
		
		String Alter_TBL_INWARDI_SAPDOCNO 
		 = "ALTER TABLE "+ TBL_INWARD + " ADD COLUMN " + I_SAPDOCNO + " string DEFAULT 'MIGRTN';";
		
		String Alter_tbl_dev_prjmatrix_P_PRJ_IsAllowOther 
		 = "ALTER TABLE "+ TABLE_NAME2 + " ADD COLUMN " + P_PRJ_IsAllowOther + " string DEFAULT 'MIGRTN';";


		String Alter_TBL_INWARDI_CONSIGNMENT
				= "ALTER TABLE "+ TBL_INWARD + " ADD COLUMN " + I_CONSIGNMENT + " string DEFAULT '';";

		String Alter_TBL_INWARDI_MAT_DESC
				= "ALTER TABLE "+ TBL_INWARD + " ADD COLUMN " + I_MAT_DESC + " string DEFAULT '';";

		String Alter_TBL_GEN_OUTWARDG_O_GATEPASSNO
				= "ALTER TABLE "+ TBL_GEN_OUTWARD + " ADD COLUMN " + G_O_GATEPASSNO + " string DEFAULT '';";

		String Alter_tbl_dev_prjmatrix_P_PRJ_TIMEBOUND
				= "ALTER TABLE "+ TABLE_NAME2 + " ADD COLUMN " + P_PRJ_TIMEBOUND + " string DEFAULT '';";

		String Alter_tbl_dev_prjmatrix_P_PRJ_TIMEMINUTES
				= "ALTER TABLE "+ TABLE_NAME2 + " ADD COLUMN " + P_PRJ_TIMEMINUTES + " string DEFAULT '';";

		String Alter_TBL_GEN_OUTWARDG_O_G_O_RECIPIENT
				= "ALTER TABLE "+ TBL_GEN_OUTWARD + " ADD COLUMN " + G_O_RECIPIENT + " string DEFAULT '';";
		
		if (oldVersion == 1 && newVersion == 2)
		{
			db.execSQL(Alter_tbl_dev_prjmatrix_P_PRJ_IsAllowOther);
			db.execSQL(Alter_TBL_PURCHASEORDERXPODOCTYPE);
			db.execSQL(Alter_TBL_PURCHASEORDERXXPODOCNO);
			db.execSQL(Alter_TBL_INWARDI_PONO);
			db.execSQL(Alter_TBL_INWARDI_SAPDOCNO);
			db.execSQL(Alter_TBL_GEN_OUTWARDG_O_SAPDOCNO);
			db.execSQL(Alter_TBL_GEN_OUTWARDG_O_SNAP2);			
			db.execSQL(Alter_TBL_GEN_OUTWARDG_O_PO_NO);
			db.execSQL(Alter_TBL_GEN_OUTWARDG_O_DRIVER_NAME);
			db.execSQL(Alter_TBL_GEN_OUTWARDG_O_SUPP_NAME);
			db.execSQL(Alter_TBL_GEN_OUTWARDG_O_PO_ID);



		}

		if (oldVersion == 2 && newVersion == 3)
		{
			db.execSQL(Alter_TBL_INWARDI_CONSIGNMENT);
			db.execSQL(Alter_TBL_INWARDI_MAT_DESC);
			db.execSQL(Alter_TBL_GEN_OUTWARDG_O_GATEPASSNO);

			db.execSQL(Alter_tbl_dev_prjmatrix_P_PRJ_TIMEBOUND);
			db.execSQL(Alter_tbl_dev_prjmatrix_P_PRJ_TIMEMINUTES);

			db.execSQL(Alter_TBL_GEN_OUTWARDG_O_G_O_RECIPIENT);
		}
		
		//+ I_PONO	 	+  " TEXT,"
		//+ I_SAPDOCNO	+  " TEXT"
		
		 /* String upgradeQuery = "ALTER TABLE tbl_inward ADD COLUMN I_PONO TEXT";
		    if (oldVersion == 1 && newVersion == 2)
		         db.execSQL(upgradeQuery);
		    
		    upgradeQuery = "ALTER TABLE tbl_inward ADD COLUMN I_SAPDOCNO TEXT";
		    if (oldVersion == 1 && newVersion == 2)
		         db.execSQL(upgradeQuery);
		    */
		
		//OLD Code 09/07/2017
		/*db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);	
		onCreate(db);
		
		db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME2);
		onCreate(db);
		
		db.execSQL("DROP TABLE IF EXISTS " + TBL_INWARD);
		onCreate(db);
		
		db.execSQL("DROP TABLE IF EXISTS " + TBL_PURCHASEORDER);
		onCreate(db);
		
		db.execSQL("DROP TABLE IF EXISTS " + TBL_OUTWARD);
		onCreate(db);
		
		db.execSQL("DROP TABLE IF EXISTS " + TBL_GEN_OUTWARD);
		onCreate(db);
		
		db.execSQL("DROP TABLE IF EXISTS " + TBL_LAST_NUMBERS);
		onCreate(db);
		
		db.execSQL("DROP TABLE IF EXISTS " + TBL_PO_ITM);
		onCreate(db);
		
		db.execSQL("DROP TABLE IF EXISTS " + TBL_INWARDPO_ITM);
		onCreate(db);*/
		 
	}

	/**
	 * All CRUD(Create, Read, Update, Delete) Operations
	 */	
	
	// Adding INWARD PO Item
	public void Add_INWARD_PO_ITM(Contact_INWARD_POITM device) 
	{
		SQLiteDatabase db = this.getWritableDatabase();
		ContentValues values = new ContentValues();
		
		values.put(IPODEVIMEI,  	device.get_PODEVIMEI()); 
		values.put(IPOINWNO , 		device.get_POINWNO()); 
		values.put(IPO_Powise, 		device.get_PO_Powise());
		values.put(IPO_POITM, 		device.get_PO_POITM());
		
		// Inserting Row
		db.insert(TBL_INWARDPO_ITM , null, values);
		
		db.close(); // Closing database connection
	}
	
	
	// Adding PO Item
	public void Add_PO_ITM(Contact_POITM device) 
	{
		SQLiteDatabase db = this.getWritableDatabase();
		ContentValues values = new ContentValues();
		
		values.put(POPOID,  		device.get_XPOPOID()); 
		values.put(POPONUMBER, 		device.get_XPOPONUMBER()); 
		values.put(PODITMID, 		device.get_XPODITMID());
		values.put(PODITMDESC, 		device.get_XPODITMDESC());
		values.put(PODEVICEIMEI, 	device.get_DEVICEIMEI());
		
		// Inserting Row
		db.insert(TBL_PO_ITM , null, values);
		
		db.close(); // Closing database connection
	}
	
	
	// Adding new prj
	public void Add_LAST_NUMBERS(Contact_Last_Numbers device) 
	{
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		
		values.put(L_INWARD_NO,  	device.get_L_INWARD_NO()); 
		values.put(L_OUTWARD_NO, 	device.get_L_OUTWARD_NO()); 
		values.put(L_GENERAL_NO, 	device.get_L_GENERAL_NO()); 
		
		// Inserting Row
		db.insert(TBL_LAST_NUMBERS, null, values);
		
		db.close(); // Closing database connection
	}
	
	
	
	// Adding new GENERAL OUTWARD
	public void Add_GENERAL_OUTWARD(Contact_General_Outward device) 
	{
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		
		
		values.put(G_O_NO ,  			device.get_G_O_NO()); 
		values.put(G_O_DATE , 			device.get_G_O_DATE()); 
		values.put(G_O_TIME , 			device.get_G_O_TIME()); 
		values.put(G_O_SNAP1 , 			device.get_G_O_SNAP1()); 
		values.put(G_O_TRANS_STAT  , 	device.get_G_O_TRANS_STAT());
		values.put(G_O_PRJ_ID  , 		device.get_G_O_PRJ_ID());
		values.put(G_O_DEVICE_IMEI  ,	device.get_G_O_DEVICE_IMEI());
		values.put(G_O_VEHICLE_NO  , 	device.get_G_O_VEHICLE_NO());
		values.put(G_O_REMARK  , 		device.get_G_O_REMARK());
		values.put(APPVER  , 		    device.get_G_O_APPVER());
		
		values.put(G_O_PO_ID  , 		device.get_G_O_PO_ID());
		values.put(G_O_SUPP_NAME  , 	device.get_G_O_SUPP_NAME());
		values.put(G_O_DRIVER_NAME  , 	device.get_G_O_DRIVER_NAME());
		values.put(G_O_PO_NO  , 	device.get_G_O_PO_NO());
		values.put(G_O_SAPDOCNO  , 	device.get_G_O_SAPDOCNO());
		values.put(G_O_SNAP2  , 	device.get_G_O_SNAP2());
		values.put(G_O_GATEPASSNO  , 	device.get_G_O_GATEPASSNO());
		values.put(G_O_RECIPIENT  , 	device.get_G_O_RECIPIENT());
		
		// Inserting Row
		db.insert(TBL_GEN_OUTWARD, null, values);
		
		db.close(); // Closing database connection
	}
	
	
	// Adding new OUTWARD
	public void Add_OUTWARD(Contact_Outward device) 
	{
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		
		values.put(O_NO ,  			device.get_O_NO()); 
		values.put(O_INWARD_NO , 	device.get_O_INWARD_NO()); 
		values.put(O_DATE , 		device.get_O_DATE()); 
		values.put(O_TIME , 		device.get_O_TIME()); 
		values.put(O_SNAP1 , 		device.get_O_SNAP1()); 
		values.put(O_SNAP2  , 		device.get_O_SNAP2());
		values.put(O_TRANS_STAT  , 	device.get_O_TRANS_STAT());
		values.put(O_PRJ_ID  , 		device.get_O_PRJ_ID());

		values.put(O_DEVICE_IMEI  ,	device.get_O_DEVICE_IMEI());
		values.put(O_VEHICLE_NO  , 	device.get_O_VEHICLE_NO());
		values.put(O_IMEI_OF_INW  , device.get_O_IMEI_OF_INW());
		values.put(APPVER  , device.get_O_APPVER());
		
		// Inserting Row
		db.insert(TBL_OUTWARD, null, values);
		
		db.close(); // Closing database connection
	}

	// Adding new prj
	public void Add_PRJ(Contact_Prj device) 
	{
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		
		values.put(P_PRJ_ID,  	device.get_P_PRJ_ID()); 
		values.put(P_PRJ_CODE, device.get_P_PRJ_CODE()); 
		values.put(P_PRJ_NAME, device.get_P_PRJ_NAME());
		values.put(P_PRJ_IsAllowOther, device.get_P_PRJ_IsAllowOther());

		values.put(P_PRJ_TIMEBOUND, device.get_P_PRJ_TIMEBOUND());
		values.put(P_PRJ_TIMEMINUTES, device.get_P_PRJ_TIMEMINUTES());
		
		
		// Inserting Row
		db.insert(TABLE_NAME2, null, values);
		
		db.close(); // Closing database connection
	}

	
	// Adding new device
	public void Add_Device(Contact_Device device) 
	{
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		
		values.put(DEV_ID , device.get_dev_id());
		values.put(DEV_IMEI  , device.get_dev_imei()); 
		values.put(DEV_STAT  , device.get_dev_stat()); 
		values.put(DEV_CREDT  , device.get_dev_credt()); 
		
		// Inserting Row
		db.insert(TABLE_NAME, null, values);
		
		db.close(); // Closing database connection
	}
	
	public void Add_INWARD(Contact_Inward device) 
	{
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		
		values.put(I_IMEI , 	device.get_I_IMEI());
		values.put(I_NO  , 		device.get_I_NO()); 
		values.put(I_DATE  , 	device.get_I_DATE()); 
		values.put(I_TIME  , 	device.get_I_TIME());
		values.put(I_PO_ID , 	device.get_I_PO_ID());
		values.put(I_PO_TYPE  , device.get_I_PO_TYPE()); 		
		values.put(I_INVOICE_NO,device.get_I_INVOICE_NO()); 
		values.put(I_VEHICLE_NO,device.get_I_VEHICLE_NO()); 
		values.put(I_DRIVER_NAME,device.get_I_DRIVER_NAME()); 
		values.put(I_SNAP1  , device.get_I_SNAP1()); 
		values.put(I_SNAP2  , device.get_I_SNAP2());
		values.put(I_SNAP3  , device.get_I_SNAP3());
		values.put(I_PRJ_ID  , device.get_I_PRJ_ID());
		values.put(I_TRANS_STAT  , device.get_I_TRANS_STAT());
		values.put(I_STAT  , device.get_I_STAT());
		values.put(I_SUPP_NAME  , device.get_I_SUPP_NAME());
		values.put(APPVER  , device.get_I_APPVER());
		values.put(I_PONO  , device.get_I_PONO());
		values.put(I_SAPDOCNO  , device.get_I_SAPDOCNO());

		values.put(I_CONSIGNMENT  , device.get_I_CONSIGNMENT());
		values.put(I_MAT_DESC  , device.get_I_MAT_DESC());
		
		// Inserting Row
		db.insert(TBL_INWARD, null, values);
		
		db.close(); // Closing database connection
	}
	
	
	
	
	public void Add_PO(Contact_PO device) 
	{
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		
		values.put(XPOPRJID  , device.get_XPOPRJID());
		values.put(XPOJCODE   , device.get_XPOJCODE()); 
		values.put(XPOPOID   , device.get_XPOPOID()); 
		values.put(XOPOPNUMBER   , device.get_XOPOPNUMBER());
		values.put(XPODATE  , device.get_XPODATE());
		values.put(XPOSUPPNAME   , device.get_XPOSUPPNAME()); 		
		values.put(XPOMATDESC   , device.get_XPOMATDESC()); 
		values.put(XPOSTATUS   , device.get_XPOSTATUS()); 
		values.put(XPODOCTYPE   , device.get_XPODOCTYPE());
		values.put(XPODOCNO   , device.get_XPODOCNO());
		
		// Inserting Row
		db.insert(TBL_PURCHASEORDER, null, values);
		db.close(); // Closing database connection
	}
	
	
	// Getting All Po Items
	public List<Contact_INWARD_POITM> Get_INWARD_PO_Items()
	{
		List<Contact_INWARD_POITM> deviceList = new ArrayList<Contact_INWARD_POITM>();
		// Select All Query
		
		String selectQuery = 	"SELECT IPODEVIMEI,IPOINWNO,IPO_Powise,IPO_POITM  FROM  TBL_INWARDPO_ITM";
								
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) 
			{
				do 
				{
					Contact_INWARD_POITM device = new Contact_INWARD_POITM();
					
					device.set_PODEVIMEI(cursor.getString(0));
					device.set_POINWNO(cursor.getString(1));
					device.set_PO_Powise(cursor.getString(2));
					device.set_PO_POITM(cursor.getString(3));
						
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;		
}
	
	
	// Getting All Po Items
	public List<Contact_POITM> Get_PO_Items_By_IMEI_PO(String strDeviceIMEI,String strPOID)
	{
		List<Contact_POITM> deviceList = new ArrayList<Contact_POITM>();
		// Select All Query
		
		String selectQuery = 	"SELECT POPOID,POPONUMBER,PODITMID,PODITMDESC,PODEVICEIMEI  FROM " + TBL_PO_ITM + " WHERE  " + PODEVICEIMEI + " = " + "'" + strDeviceIMEI  + "'" +
								" AND POPOID = " + "'" + strPOID + "'";

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) 
			{
				do 
				{
					Contact_POITM device = new Contact_POITM();
					
					device.set_XPOPOID(cursor.getString(0));
					device.set_XPOPONUMBER(cursor.getString(1));
					device.set_XPODITMID(cursor.getString(2));
					device.set_XPODITMDESC(cursor.getString(3));
					device.set_DEVICEIMEI(cursor.getString(4));
						
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;		
}
	
	
	// Getting All Po Items
	public List<Contact_POITM> Get_All_PO_Items()
	{
		List<Contact_POITM> deviceList = new ArrayList<Contact_POITM>();
		// Select All Query
		
		String selectQuery = "SELECT POPOID,POPONUMBER,PODITMID,PODITMDESC,PODEVICEIMEI  FROM " + TBL_PO_ITM;

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) 
			{
				do 
				{
					Contact_POITM device = new Contact_POITM();
					
					device.set_XPOPOID(cursor.getString(0));
					device.set_XPOPONUMBER(cursor.getString(1));
					device.set_XPODITMID(cursor.getString(2));
					device.set_XPODITMDESC(cursor.getString(3));
					device.set_DEVICEIMEI(cursor.getString(4));
						
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;		
}
	
	// Getting All Devices
	public List<Contact_Device> Get_All_device()
	{
		List<Contact_Device> deviceList = new ArrayList<Contact_Device>();
		// Select All Query
		
		String selectQuery = "SELECT DEV_IMEI,DEV_STAT FROM " + TABLE_NAME;
		

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Device device = new Contact_Device();
					
					device.set_dev_imei(cursor.getString(0));
					device.set_dev_stat(cursor.getString(1));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;	
}
	
	
	
	
	// Getting All prj
	public List<Contact_Outward> Get_All_OUTWARD()
	{
		List<Contact_Outward> deviceList = new ArrayList<Contact_Outward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_OUTWARD;

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Outward device = new Contact_Outward();
					
					device.set_O_NO			(cursor.getString(0));
					device.set_O_INWARD_NO	(cursor.getString(1));
					device.set_O_DATE		(cursor.getString(2));
					device.set_O_TIME		(cursor.getString(3));
					device.set_O_SNAP1		(cursor.getString(4));
					device.set_O_SNAP2		(cursor.getString(5));
					device.set_O_TRANS_STAT	(cursor.getString(6));
					device.set_O_PRJ_ID		(cursor.getString(7));					
					device.set_O_DEVICE_IMEI(cursor.getString(8));
					device.set_O_VEHICLE_NO	(cursor.getString(9));
					device.set_O_IMEI_OF_INW(cursor.getString(10));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	
	

	
	public List<Contact_General_Outward> Get_All_GENERAL_OUTWARD()
	{
		List<Contact_General_Outward> deviceList = new ArrayList<Contact_General_Outward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD;

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_General_Outward device = new Contact_General_Outward();
					

					
					device.set_G_O_NO			(cursor.getString(0));
					device.set_G_O_DATE			(cursor.getString(1));
					device.set_G_O_TIME			(cursor.getString(2));
					device.set_G_O_VEHICLE_NO	(cursor.getString(3));
					device.set_G_O_REMARK		(cursor.getString(4));
					device.set_G_O_SNAP1		(cursor.getString(5));
					device.set_G_O_TRANS_STAT	(cursor.getString(6));
					device.set_G_O_PRJ_ID		(cursor.getString(7));
					device.set_G_O_DEVICE_IMEI	(cursor.getString(8));
					
					device.set_G_O_PO_ID		(cursor.getString(9));
					device.set_G_O_SUPP_NAME	(cursor.getString(10));
					device.set_G_O_DRIVER_NAME	(cursor.getString(11));
					device.set_G_O_PO_NO	(cursor.getString(12));
					device.set_G_O_SAPDOCNO	(cursor.getString(13));
					device.set_G_O_SNAP2(cursor.getString(14));
					device.set_G_O_GATEPASSNO(cursor.getString(15));
					device.set_G_O_RECIPIENT(cursor.getString(16));
					
					
					
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	// Getting All prj
	public List<Contact_Prj> Get_All_prj()
	{
		List<Contact_Prj> deviceList = new ArrayList<Contact_Prj>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TABLE_NAME2;

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Prj device = new Contact_Prj();
					
					
					device.set_P_PRJ_ID(cursor.getString(0));
					device.set_P_PRJ_CODE(cursor.getString(1));
					device.set_P_PRJ_NAME(cursor.getString(2));
					device.set_P_PRJ_IsAllowOther(cursor.getString(3));

					device.set_P_PRJ_TIMEBOUND(cursor.getString(4));
					device.set_P_PRJ_TIMEMINUTES(cursor.getString(5));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}

		
	
	// Getting All Inward
	public List<Contact_Inward> Get_All_INWARD()
	{
		List<Contact_Inward> deviceList = new ArrayList<Contact_Inward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_INWARD;

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Inward device = new Contact_Inward();
					
					
					device.set_I_NO			(cursor.getString(0));
					device.set_I_IMEI		(cursor.getString(1));
					device.set_I_DATE		(cursor.getString(2));
					device.set_I_TIME		(cursor.getString(3));
					device.set_I_PO_ID		(cursor.getString(4));
					device.set_I_PO_TYPE	(cursor.getString(5));
					device.set_I_INVOICE_NO	(cursor.getString(6));
					device.set_I_VEHICLE_NO	(cursor.getString(7));
					device.set_I_DRIVER_NAME(cursor.getString(8));					
					device.set_I_SNAP1		(cursor.getString(9));
					device.set_I_SNAP2		(cursor.getString(10));
					device.set_I_SNAP3		(cursor.getString(11));
					device.set_I_PRJ_ID		(cursor.getString(12));
					device.set_I_TRANS_STAT	(cursor.getString(13));
					device.set_I_STAT		(cursor.getString(14));
					device.set_I_SUPP_NAME	(cursor.getString(15));
					device.set_I_PONO		(cursor.getString(16));
					device.set_I_SAPDOCNO	(cursor.getString(17));

					device.set_I_CONSIGNMENT(cursor.getString(18));
					device.set_I_MAT_DESC	(cursor.getString(19));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	// Getting All Inward
	public List<Contact_Inward> Get_Pending_INWARD()
	{
		List<Contact_Inward> deviceList = new ArrayList<Contact_Inward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + I_TRANS_STAT + " = " + "'P' LIMIT 1";

		//String selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + I_TRANS_STAT + " = " + "'P'";
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Inward device = new Contact_Inward();
					
					device.set_I_NO			(cursor.getString(0));
					device.set_I_IMEI		(cursor.getString(1));
					device.set_I_DATE		(cursor.getString(2));
					device.set_I_TIME		(cursor.getString(3));
					device.set_I_PO_ID		(cursor.getString(4));
					device.set_I_PO_TYPE	(cursor.getString(5));
					device.set_I_INVOICE_NO	(cursor.getString(6));
					device.set_I_VEHICLE_NO	(cursor.getString(7));
					device.set_I_DRIVER_NAME(cursor.getString(8));					
					device.set_I_SNAP1		(cursor.getString(9));
					device.set_I_SNAP2		(cursor.getString(10));
					device.set_I_SNAP3		(cursor.getString(11));
					device.set_I_PRJ_ID		(cursor.getString(12));
					device.set_I_TRANS_STAT	(cursor.getString(13));
					device.set_I_STAT		(cursor.getString(14));
					device.set_I_SUPP_NAME	(cursor.getString(15));
					device.set_I_PONO		(cursor.getString(16));
					device.set_I_SAPDOCNO	(cursor.getString(17));

					device.set_I_CONSIGNMENT(cursor.getString(18));
					device.set_I_MAT_DESC	(cursor.getString(19));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	
	
	// Getting All Inward
	public List<Contact_Inward> Get_Pending_INWARD_IMAGES()
	{
		List<Contact_Inward> deviceList = new ArrayList<Contact_Inward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + I_TRANS_STAT + " = " + "'R' LIMIT 1";
		//String selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + I_TRANS_STAT + " = " + "'R'";

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Inward device = new Contact_Inward();
					
					device.set_I_NO			(cursor.getString(0));
					device.set_I_IMEI		(cursor.getString(1));
					device.set_I_DATE		(cursor.getString(2));
					device.set_I_TIME		(cursor.getString(3));
					device.set_I_PO_ID		(cursor.getString(4));
					device.set_I_PO_TYPE	(cursor.getString(5));
					device.set_I_INVOICE_NO	(cursor.getString(6));
					device.set_I_VEHICLE_NO	(cursor.getString(7));
					device.set_I_DRIVER_NAME(cursor.getString(8));					
					device.set_I_SNAP1		(cursor.getString(9));
					device.set_I_SNAP2		(cursor.getString(10));
					device.set_I_SNAP3		(cursor.getString(11));
					device.set_I_PRJ_ID		(cursor.getString(12));
					device.set_I_TRANS_STAT	(cursor.getString(13));
					device.set_I_STAT		(cursor.getString(14));
					device.set_I_SUPP_NAME	(cursor.getString(15));
					device.set_I_PONO		(cursor.getString(16));
					device.set_I_SAPDOCNO	(cursor.getString(17));

					device.set_I_CONSIGNMENT(cursor.getString(18));
					device.set_I_MAT_DESC	(cursor.getString(19));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	// Getting pending outward
	public List<Contact_Outward> Get_Pending_Outward()
	{
		List<Contact_Outward> deviceList = new ArrayList<Contact_Outward>();
		// Select All Query
		Global g = Global.getInstance();
		
		
		String my_imei = g.getIMEI();
		//					 select * from tbl_inward where (i_imei = '911205400013416' or i_imei = '0')  and   I_STAT ='I'
		
//		String selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + O_TRANS_STAT + " = " + "'P' AND " + O_IMEI_OF_INW  + " = '" +  my_imei + "'";
		
		//String selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE (" + O_IMEI_OF_INW  + " = '" +  my_imei + "' or " + O_IMEI_OF_INW + " = '0') and " + O_TRANS_STAT + " = " + "'P'";
		
		String selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + O_TRANS_STAT + " = " + "'P' LIMIT 1";
		
		//String selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + O_TRANS_STAT + " = " + "'P'";
		
		Log.i("Get_Pending_Outward : ",selectQuery);
		

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);
		
		Log.i("Cursor : " + cursor,"Ak");
		Log.i("Cursor : " + cursor.getCount(),"Ak");

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Outward device = new Contact_Outward();
					
					
					device.set_O_NO				(cursor.getString(0));
					device.set_O_INWARD_NO		(cursor.getString(1));
					device.set_O_DATE			(cursor.getString(2));
					device.set_O_TIME			(cursor.getString(3));
					device.set_O_SNAP1			(cursor.getString(4));
					device.set_O_SNAP2			(cursor.getString(5));
					device.set_O_TRANS_STAT		(cursor.getString(6));
					device.set_O_PRJ_ID			(cursor.getString(7));
					device.set_O_DEVICE_IMEI	(cursor.getString(8));					
					device.set_O_VEHICLE_NO		(cursor.getString(9));
					device.set_O_IMEI_OF_INW	(cursor.getString(10));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	
	// Getting pending outward
	public List<Contact_General_Outward> Get_Pending_General_Outward()
	{
		List<Contact_General_Outward> deviceList = new ArrayList<Contact_General_Outward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD  + " WHERE " + G_O_TRANS_STAT + " = " + "'P' LIMIT 1";

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_General_Outward device = new Contact_General_Outward();
					
					device.set_G_O_NO			(cursor.getString(0));
					device.set_G_O_DATE			(cursor.getString(1));
					device.set_G_O_TIME			(cursor.getString(2));
					device.set_G_O_VEHICLE_NO	(cursor.getString(3));
					device.set_G_O_REMARK		(cursor.getString(4));
					device.set_G_O_SNAP1		(cursor.getString(5));
					device.set_G_O_TRANS_STAT	(cursor.getString(6));
					device.set_G_O_PRJ_ID		(cursor.getString(7));
					device.set_G_O_DEVICE_IMEI	(cursor.getString(8));
					
					device.set_G_O_PO_ID		(cursor.getString(9));
					device.set_G_O_SUPP_NAME	(cursor.getString(10));
					device.set_G_O_DRIVER_NAME	(cursor.getString(11));
					device.set_G_O_PO_NO	(cursor.getString(12));
					device.set_G_O_SAPDOCNO	(cursor.getString(13));
					device.set_G_O_SNAP2(cursor.getString(14));
					device.set_G_O_GATEPASSNO(cursor.getString(15));
					device.set_G_O_RECIPIENT(cursor.getString(16));
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
}


	// Getting All Inward
	public List<Contact_Inward> Get_All_Inward_DatabyProjectID(String prg_id)
	{
		List<Contact_Inward> deviceList = new ArrayList<Contact_Inward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE I_PRJ_ID = " + "'" + prg_id + "'";

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Inward device = new Contact_Inward();


					device.set_I_NO			(cursor.getString(0));
					device.set_I_IMEI		(cursor.getString(1));
					device.set_I_DATE		(cursor.getString(2));
					device.set_I_TIME		(cursor.getString(3));
					device.set_I_PO_ID		(cursor.getString(4));
					device.set_I_PO_TYPE	(cursor.getString(5));
					device.set_I_INVOICE_NO	(cursor.getString(6));
					device.set_I_VEHICLE_NO	(cursor.getString(7));
					device.set_I_DRIVER_NAME(cursor.getString(8));
					device.set_I_SNAP1		(cursor.getString(9));
					device.set_I_SNAP2		(cursor.getString(10));
					device.set_I_SNAP3		(cursor.getString(11));
					device.set_I_PRJ_ID		(cursor.getString(12));
					device.set_I_TRANS_STAT	(cursor.getString(13));
					device.set_I_STAT		(cursor.getString(14));
					device.set_I_SUPP_NAME	(cursor.getString(15));
					device.set_I_PONO		(cursor.getString(16));
					device.set_I_SAPDOCNO	(cursor.getString(17));

					device.set_I_CONSIGNMENT(cursor.getString(18));
					device.set_I_MAT_DESC	(cursor.getString(19));

					// Adding Device to list
					deviceList.add(device);

				} while (cursor.moveToNext());

			}

		}
		cursor.close();
		return deviceList;


	}

	
	// Getting All Inward
	public List<Contact_Inward> Get_Stat_I_Records(String prg_id)
	{
		List<Contact_Inward> deviceList = new ArrayList<Contact_Inward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + I_STAT + " = " + "'I' and I_PRJ_ID = " + "'" + prg_id + "'";

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Inward device = new Contact_Inward();
					
					
					device.set_I_NO			(cursor.getString(0));
					device.set_I_IMEI		(cursor.getString(1));
					device.set_I_DATE		(cursor.getString(2));
					device.set_I_TIME		(cursor.getString(3));
					device.set_I_PO_ID		(cursor.getString(4));
					device.set_I_PO_TYPE	(cursor.getString(5));
					device.set_I_INVOICE_NO	(cursor.getString(6));
					device.set_I_VEHICLE_NO	(cursor.getString(7));
					device.set_I_DRIVER_NAME(cursor.getString(8));					
					device.set_I_SNAP1		(cursor.getString(9));
					device.set_I_SNAP2		(cursor.getString(10));
					device.set_I_SNAP3		(cursor.getString(11));
					device.set_I_PRJ_ID		(cursor.getString(12));
					device.set_I_TRANS_STAT	(cursor.getString(13));
					device.set_I_STAT		(cursor.getString(14));
					device.set_I_SUPP_NAME	(cursor.getString(15));
					device.set_I_PONO		(cursor.getString(16));
					device.set_I_SAPDOCNO	(cursor.getString(17));

					device.set_I_CONSIGNMENT(cursor.getString(18));
					device.set_I_MAT_DESC	(cursor.getString(19));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	
	
	// Getting All Inward
	public List<Contact_Inward> Get_Stat_I_Records_By_SUPP(String Supp_name,String prj_id)
	{
		List<Contact_Inward> deviceList = new ArrayList<Contact_Inward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + I_STAT + " = " + "'I' and I_SUPP_NAME = " + "'" + Supp_name + "' and I_PRJ_ID = " + "'" + prj_id + "'";

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Inward device = new Contact_Inward();
					
					
					device.set_I_NO			(cursor.getString(0));
					device.set_I_IMEI		(cursor.getString(1));
					device.set_I_DATE		(cursor.getString(2));
					device.set_I_TIME		(cursor.getString(3));
					device.set_I_PO_ID		(cursor.getString(4));
					device.set_I_PO_TYPE	(cursor.getString(5));
					device.set_I_INVOICE_NO	(cursor.getString(6));
					device.set_I_VEHICLE_NO	(cursor.getString(7));
					device.set_I_DRIVER_NAME(cursor.getString(8));					
					device.set_I_SNAP1		(cursor.getString(9));
					device.set_I_SNAP2		(cursor.getString(10));
					device.set_I_SNAP3		(cursor.getString(11));
					device.set_I_PRJ_ID		(cursor.getString(12));
					device.set_I_TRANS_STAT	(cursor.getString(13));
					device.set_I_STAT		(cursor.getString(14));
					device.set_I_SUPP_NAME	(cursor.getString(15));
					device.set_I_PONO		(cursor.getString(16));
					device.set_I_SAPDOCNO	(cursor.getString(17));

					device.set_I_CONSIGNMENT(cursor.getString(18));
					device.set_I_MAT_DESC	(cursor.getString(19));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	
	// Getting All Inward
	public List<Contact_Inward> Get_Re_Pending_INWARD(String i_no,String imei_no)
	{
		
		Log.i("Get Pending Inward : Inw : " + i_no + ", IMEI : " + imei_no,"Ak");
		
		List<Contact_Inward> deviceList = new ArrayList<Contact_Inward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + I_NO + " = " + "'" + i_no + "' and " + I_IMEI + " = " + "'" + imei_no + "'";

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);
		
		Log.i("No of Records found : "+cursor.getCount(),"Ak");
		
		
		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Inward device = new Contact_Inward();
					
					
					device.set_I_NO			(cursor.getString(0));
					device.set_I_IMEI		(cursor.getString(1));
					device.set_I_DATE		(cursor.getString(2));
					device.set_I_TIME		(cursor.getString(3));
					device.set_I_PO_ID		(cursor.getString(4));
					device.set_I_PO_TYPE	(cursor.getString(5));
					device.set_I_INVOICE_NO	(cursor.getString(6));
					device.set_I_VEHICLE_NO	(cursor.getString(7));
					device.set_I_DRIVER_NAME(cursor.getString(8));					
					device.set_I_SNAP1		(cursor.getString(9));
					device.set_I_SNAP2		(cursor.getString(10));
					device.set_I_SNAP3		(cursor.getString(11));
					device.set_I_PRJ_ID		(cursor.getString(12));
					device.set_I_TRANS_STAT	(cursor.getString(13));
					
					device.set_I_SUPP_NAME	(cursor.getString(15));
					device.set_I_PONO		(cursor.getString(16));
					device.set_I_SAPDOCNO	(cursor.getString(17));

					device.set_I_CONSIGNMENT(cursor.getString(18));
					device.set_I_MAT_DESC	(cursor.getString(19));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	
	// Getting All PO FOR INWARD ENTRY
	public List<Contact_PO> Get_All_PO_INWARD(String prj_code,String OrdType)
	{
		 
		List<Contact_PO> deviceList = new ArrayList<Contact_PO>();
		String selectQuery="";
		// Select All Query
		if(OrdType.equals("ASS"))
		{
			selectQuery = "SELECT  * FROM " + TBL_PURCHASEORDER + " where "
					+ XPOJCODE + " = " + "'" + prj_code + "' AND "
					+ XPODOCNO + " = " + "'" + "ZETM" + "'"
					+ " AND (" + XPODOCTYPE + " = " + "'" + "INWARD" + "' OR " + XPODOCTYPE + " = " + "'" + "OTHER" + "')"
					+ " GROUP BY XPOPOID,XOPOPNUMBER,XPODATE,XPOSUPPNAME,XPOMATDESC,XPOSTATUS,XPODOCTYPE,XPODOCNO "
					+ " ORDER BY " + XOPOPNUMBER;
		}
		else
		{
			selectQuery = "SELECT  * FROM " + TBL_PURCHASEORDER + " where "
					+ XPOJCODE + " = " + "'" + prj_code + "' AND "
					+ XPODOCNO + " != " + "'" + "ZETM" + "'"
					+ " AND (" + XPODOCTYPE + " = " + "'" + "INWARD" + "' OR " + XPODOCTYPE + " = " + "'" + "OTHER" + "')"
					+ " GROUP BY XPOPOID,XOPOPNUMBER,XPODATE,XPOSUPPNAME,XPOMATDESC,XPOSTATUS,XPODOCTYPE,XPODOCNO "
					+ " ORDER BY " + XOPOPNUMBER;
		}

		Log.i("Get_All_PO Query : ",selectQuery);
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_PO device = new Contact_PO();
					
					
					device.set_XPOPRJID(cursor.getString(0));
					device.set_XPOJCODE(cursor.getString(1));
					device.set_XPOPOID(cursor.getString(2));
					device.set_XOPOPNUMBER(cursor.getString(3));
					device.set_XPODATE(cursor.getString(4));
					device.set_XPOSUPPNAME(cursor.getString(5));					
					device.set_XPOMATDESC(cursor.getString(6));
					device.set_XPOSTATUS(cursor.getString(7));					
					device.set_XPODOCTYPE(cursor.getString(8));		
					device.set_XPODOCNO(cursor.getString(9));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}

	
	// Getting All PO FOR GENERAL OUTWARD
	public List<Contact_PO> Get_All_PO_GOUTWARD(String prj_code)
	{
		List<Contact_PO> deviceList = new ArrayList<Contact_PO>();
		// Select All Query
		/*String selectQuery = "SELECT  * FROM " + TBL_PURCHASEORDER + " where " + XPOJCODE + " = " +"'"+ prj_code +"'"
							+ " GROUP BY XPOPOID,XOPOPNUMBER,XPODATE,XPOSUPPNAME,XPOMATDESC,XPOSTATUS "  
							+ " ORDER BY " + XOPOPNUMBER;	//XPOSUPPNAME;
		 */		
		
		String selectQuery = "SELECT  * FROM " + TBL_PURCHASEORDER + " where " 
				+ XPOJCODE + " = " +"'"+ prj_code+"'" 
				+ " AND (" + XPODOCTYPE + " = " +"'"+ "OTHER" +"' OR "+XPODOCTYPE + " = " +"'"+ "OUTWARD" +"')"
				+ " GROUP BY XPOPOID,XOPOPNUMBER,XPODATE,XPOSUPPNAME,XPOMATDESC,XPOSTATUS,XPODOCTYPE,XPODOCNO "  
				+ " ORDER BY " + XOPOPNUMBER;	
		
		Log.i("Get_All_PO_GOUTWARD Query : ",prj_code);
		
		Log.i("Get_All_PO Query : ",selectQuery);
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_PO device = new Contact_PO();
					
					
					device.set_XPOPRJID(cursor.getString(0));
					device.set_XPOJCODE(cursor.getString(1));
					device.set_XPOPOID(cursor.getString(2));
					device.set_XOPOPNUMBER(cursor.getString(3));
					device.set_XPODATE(cursor.getString(4));
					device.set_XPOSUPPNAME(cursor.getString(5));					
					device.set_XPOMATDESC(cursor.getString(6));
					device.set_XPOSTATUS(cursor.getString(7));					
					device.set_XPODOCTYPE(cursor.getString(8));
					device.set_XPODOCNO(cursor.getString(9));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}

	
	// Getting All PO FOR GENERAL OUTWARD
	public List<Contact_PO> Get_All_PO_ForQR(String prj_code,String str_SAP_Code,String str_PO_No,String strOperation)
	{
		List<Contact_PO> deviceList = new ArrayList<Contact_PO>();
		// Select All Query
		/*String selectQuery = "SELECT  * FROM " + TBL_PURCHASEORDER + " where " + XPOJCODE + " = " +"'"+ prj_code +"'"
							+ " GROUP BY XPOPOID,XOPOPNUMBER,XPODATE,XPOSUPPNAME,XPOMATDESC,XPOSTATUS "  
							+ " ORDER BY " + XOPOPNUMBER;	//XPOSUPPNAME;
		 */		
		String selectQuery="";
		
		if(strOperation=="G")
		{
		selectQuery = "SELECT  * FROM " + TBL_PURCHASEORDER + " where " 
				+ XPOJCODE + " = " +"'"+ prj_code+"'"
				+" AND " +  XPODOCNO + " = " +"'"+ str_SAP_Code+"'"
				+" AND " +  XOPOPNUMBER + " = " +"'"+ str_PO_No+"'"
				+ " AND (" + XPODOCTYPE + " = " +"'"+ "OTHER" +"' OR "+XPODOCTYPE + " = " +"'"+ "OUTWARD" +"')"
				+ " GROUP BY XPOPOID,XOPOPNUMBER,XPODATE,XPOSUPPNAME,XPOMATDESC,XPOSTATUS,XPODOCTYPE,XPODOCNO "  
				+ " ORDER BY " + XOPOPNUMBER;	
		}
		else
		{
			selectQuery = "SELECT  * FROM " + TBL_PURCHASEORDER + " where " 
					+ XPOJCODE + " = " +"'"+ prj_code+"'"
					+" AND " +  XPODOCNO + " = " +"'"+ str_SAP_Code+"'"
					+" AND " +  XOPOPNUMBER + " = " +"'"+ str_PO_No+"'"					
					+ " AND (" + XPODOCTYPE + " = " +"'"+ "INWARD" +"' OR "+XPODOCTYPE + " = " +"'"+ "OTHER" +"')"
					+ " GROUP BY XPOPOID,XOPOPNUMBER,XPODATE,XPOSUPPNAME,XPOMATDESC,XPOSTATUS,XPODOCTYPE,XPODOCNO "  
					+ " ORDER BY " + XOPOPNUMBER;	
		}
		
		Log.i("Get_All_PO_GOUTWARD Query : ",prj_code);
		
		Log.i("Get_All_PO Query : ",selectQuery);
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_PO device = new Contact_PO();
					
					
					device.set_XPOPRJID(cursor.getString(0));
					device.set_XPOJCODE(cursor.getString(1));
					device.set_XPOPOID(cursor.getString(2));
					device.set_XOPOPNUMBER(cursor.getString(3));
					device.set_XPODATE(cursor.getString(4));
					device.set_XPOSUPPNAME(cursor.getString(5));					
					device.set_XPOMATDESC(cursor.getString(6));
					device.set_XPOSTATUS(cursor.getString(7));					
					device.set_XPODOCTYPE(cursor.getString(8));
					device.set_XPODOCNO(cursor.getString(9));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}

	
	
	
	// Getting All PO
	public String[] Get_All_Supp_for_outward(String prj_id)
	{
		String[] deviceList = null;
		// Select All Query
		
		
		String selectQuery = "SELECT DISTINCT I_SUPP_NAME FROM tbl_inward WHERE I_PRJ_ID = '" + prj_id.trim() + "'" + " and " + I_STAT +  " = '" + "I'";
		

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		int i = 0;
		if (cursor !=null)
		{
			Log.i("Supp List len : " + cursor.getCount(),"ak");
			
			deviceList = new String[cursor.getCount()];
			
			if (cursor.moveToFirst()) {
				do {
					Contact_PO device = new Contact_PO();
					
					
					
					device.set_XPOSUPPNAME(cursor.getString(0));					
							
					deviceList[i] = cursor.getString(0);
					
					// Adding Device to list
					i++;
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}

	

	// Getting POITM Count
	public int count_POITM() 
	{
		String countQuery = "SELECT  * FROM " + TBL_PO_ITM;
		SQLiteDatabase db = this.getReadableDatabase();
		Cursor cursor = db.rawQuery(countQuery, null);
		int a = cursor.getCount();
		cursor.close();
		// return count		
		return a;
	}
	

	// Getting device Count
	public int count_dev() 
	{
		String countQuery = "SELECT  * FROM " + TABLE_NAME;
		SQLiteDatabase db = this.getReadableDatabase();
		Cursor cursor = db.rawQuery(countQuery, null);
		int a = cursor.getCount();
		cursor.close();

		// return count
		
		return a;
	}
	
	
	// Getting OUTWARD Count
	public int count_OUTWARD() 
	{
		String countQuery = "SELECT  * FROM " + TBL_OUTWARD;
		SQLiteDatabase db = this.getReadableDatabase();
		Cursor cursor = db.rawQuery(countQuery, null);
		int a = cursor.getCount();
		cursor.close();

		// return count
		
		return a;
	}
	
	
	
	// Getting OUTWARD Count
	public int count_GENERAL_OUTWARD() 
	{
		String countQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD;
		SQLiteDatabase db = this.getReadableDatabase();
		Cursor cursor = db.rawQuery(countQuery, null);
		int a = cursor.getCount();
		cursor.close();

		// return count
		
		return a;
	}
	
	

	// Getting prj Count
	public int count_prj() {
		String countQuery = "SELECT  * FROM " + TABLE_NAME2;
		SQLiteDatabase db = this.getReadableDatabase();
		Cursor cursor = db.rawQuery(countQuery, null);
		int a = cursor.getCount();
		cursor.close();

		// return count
		
		return a;
	}
	
	
	
	// Getting INWARD Count
	public int count_INWARD()
	{
		String countQuery = "SELECT  * FROM " + TBL_INWARD;
		SQLiteDatabase db = this.getReadableDatabase();
		Cursor cursor = db.rawQuery(countQuery, null);
		int a = cursor.getCount();
		cursor.close();
		return a;
	}
	
	
	
	// Getting INWARD Count
	public int count_LAST_NOS()
	{
		String countQuery = "SELECT  * FROM " + TBL_LAST_NUMBERS;
		SQLiteDatabase db = this.getReadableDatabase();
		Cursor cursor = db.rawQuery(countQuery, null);
		int a = cursor.getCount();
		cursor.close();
		return a;
	}
	
	
	
	// Getting INWARD Count
	public int Max_INWARD_No()
	{
		int a = 0;
	
		
		// Select All Query

		String selectQuery = "select max(I_NO) from tbl_inward";
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_PO device = new Contact_PO();
					a = Integer.parseInt(cursor.getString(0));				
				} 
				while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return a;
		
		
	}
	
	
	// Getting Outward Count
	public int Max_OUTWARD_Last_Number()
	{
		int a = 0;
	
	
		// Select All Query
		
		String selectQuery = "select max(L_OUTWARD_NO) from tbl_last_numbers";
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					
					a = Integer.parseInt(cursor.getString(0));				
				} 
				while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return a;
		
		
	}


	public int Max_OUTWARD_Last_Number_From_OutwardTable()
	{

		int a = 0;


		// Select All Query

		String selectQuery = "select max(O_NO) from tbl_outward";
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {

					a = Integer.parseInt(cursor.getString(0));
				}
				while (cursor.moveToNext());

			}

		}
		cursor.close();
		return a;


	}
	
	// Getting Outward Count
	public int Max_GENERAL_OUTWARD_Last_Number()
	{
		int a = 0;
	
	
		// Select All Query

		String selectQuery = "select max(L_GENERAL_NO) from tbl_last_numbers";
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					
					a = Integer.parseInt(cursor.getString(0));				
				} 
				while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return a;
		
		
	}
	
	
	// Getting INWARD Count
	public int Max_INWARD_Last_Number()
	{
		int a = 0;
	
		// Select All Query

		String selectQuery = "select max(L_INWARD_NO) from tbl_last_numbers";
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					
					a = Integer.parseInt(cursor.getString(0));				
				} 
				while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return a;
		
		
	}


	public int Max_INWARD_Last_Number_InwardTale()
	{
		int a = 0;

		// Select All Query

		String selectQuery = "select max(I_NO) from tbl_inward";
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {

					a = Integer.parseInt(cursor.getString(0));
				}
				while (cursor.moveToNext());

			}

		}
		cursor.close();
		return a;


	}

	
	// Getting PO Count
	public int count_PO()
	{
		String countQuery = "SELECT  * FROM " + TBL_PURCHASEORDER;
		SQLiteDatabase db = this.getReadableDatabase();
		Cursor cursor = db.rawQuery(countQuery, null);
		int a = cursor.getCount();
		cursor.close();
		return a;
	}
	
	public int DELETE_INWARD_OLD_DATA(String DATE)
	{
			Log.i("Deleting Inward Entry <= " + DATE,"AK");			
			SQLiteDatabase db = this.getWritableDatabase();
			return db.delete(TBL_INWARD, I_DATE + " < Date('" + DATE + "')" + " and " + I_TRANS_STAT + " = " + "'T'", null);			
	}
	
	public int DELETE_PO_OLD_DATA(String Prjid,String Poid)
	{					
			SQLiteDatabase db = this.getWritableDatabase();
			return db.delete(TBL_PURCHASEORDER, XPOPRJID + " = " + Prjid + " AND XPOPOID = " + Poid,null);					
	}
	
	public int DELETE_INWARD_OTHERS_DATA(String str_imei,String str_inw_no)
	{
		
			Calendar c1 = Calendar.getInstance();
	        SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
	        String CUR_DATE = df1.format(c1.getTime());
	        
			String dt = CUR_DATE;  // Start date
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar c = Calendar.getInstance();
			try {
				c.setTime(sdf.parse(dt));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			c.add(Calendar.MONTH, -2);  // number of days to add
			dt = sdf.format(c.getTime());  // dt is now the new date
			
			Log.i("Deleting Others Inward Entry " + str_imei + "Inw : " + str_inw_no,"AK");			
			SQLiteDatabase db = this.getWritableDatabase();
			//return db.delete(TBL_INWARD, I_IMEI + " = '" + str_imei + "'" + " and " + I_NO + " = '" + str_inw_no + "'" , null);
			return db.delete(TBL_INWARD, I_DATE + " < Date('" + dt + "') AND " + I_IMEI + " = '" + str_imei + "'" + " and " + I_NO + " = '" + str_inw_no + "'"+ " and " + I_TRANS_STAT + " = " + "'T'" , null);
	}
	
	
	public int DELETE_GENERAL_OUTWARD_OLD_DATA(String DATE)
	{
			Log.i("Deleting GENERAL Outward Entry <= " + DATE,"AK");
			SQLiteDatabase db = this.getWritableDatabase();
			return db.delete(TBL_GEN_OUTWARD, G_O_DATE + " < Date('" + DATE + "')" + " and " + G_O_TRANS_STAT + " = " + "'T'", null);
			
	}
	
	
	public int DELETE_OUTWARD_OLD_DATA(String DATE)
	{
			Log.i("Deleting Outward Entry <= " + DATE,"AK");
			SQLiteDatabase db = this.getWritableDatabase();
			return db.delete(TBL_OUTWARD, O_DATE + " < Date('" + DATE + "')" + " and " + O_TRANS_STAT + " = " + "'T'", null);
			
	}
	
	
	
	public int del_all_POITM()
	{
		int i = 0;
		try 
		{
			SQLiteDatabase db = this.getWritableDatabase();
			 i = db.delete(TBL_PO_ITM, null, null);
		} 
		catch (Exception e) 
		{
			SQLiteDatabase db = this.getWritableDatabase();;
			String CREATE_PO_ITM_TABLE = "CREATE TABLE " + TBL_PO_ITM + "("
					+ POPRJID    		+  " TEXT,"
					+ POPOID    		+  " TEXT,"
					+ POPONUMBER   		+  " TEXT,"		
					+ PODITMID			+  " TEXT,"
					+ PODITMDESC		+  " TEXT,"
					+ PODEVICEIMEI		+  " TEXT"		
					+ ")";
					db.execSQL(CREATE_PO_ITM_TABLE);
					return i;
		}
		return i;
				
	}
	
	public int Create_Inward_PO_ITM_Table()
	{
		int i = 0;
		try 
		{
			i = 1;
			SQLiteDatabase db = this.getWritableDatabase();
			String CREATE_INWARDPO_ITM_TABLE = "CREATE TABLE " + TBL_INWARDPO_ITM + "("
					+ IPODEVIMEI    		+  " TEXT,"
					+ IPOINWNO     		+  " TEXT,"
					+ IPO_Powise   		+  " TEXT,"		
					+ IPO_POITM			+  " TEXT"							
					+ ")";
					db.execSQL(CREATE_INWARDPO_ITM_TABLE);
		} 
		catch (Exception e) 
		{
			i = 0;
		}
		return i;				
	}
	
	
	public int del_all_OUTWARD()
	{
		SQLiteDatabase db = this.getWritableDatabase();
		 return db.delete(TBL_OUTWARD, null, null);
		
	}

	
	public int Del_All_INWARD_PO_ITM()
	{
			SQLiteDatabase db = this.getWritableDatabase();
			return db.delete(TBL_INWARDPO_ITM, null, null);		
	}
	
	
	public int del_all_GENERAL_OUTWARD()
	{
		SQLiteDatabase db = this.getWritableDatabase();
		 return db.delete(TBL_GEN_OUTWARD, null, null);
		
	}
	
	public int del_all_LAST_NO()
	{
		SQLiteDatabase db = this.getWritableDatabase();
		 return db.delete(TBL_LAST_NUMBERS, null, null);
		
	}
	
	
	
	public int del_all_dev()
	{
		SQLiteDatabase db = this.getWritableDatabase();
		 return db.delete(TABLE_NAME, null, null);
		
	}
	
	public int del_all_prj()
	{
		SQLiteDatabase db = this.getWritableDatabase();
		 return db.delete(TABLE_NAME2, null, null);
		
	}
	
	public int del_all_INWARD()
	{
		SQLiteDatabase db = this.getWritableDatabase();
		 return db.delete(TBL_INWARD, null, null);
		
	}
	
	
	public int del_all_PO()
	{
		SQLiteDatabase db = this.getWritableDatabase();
		 return db.delete(TBL_PURCHASEORDER, null, null);
		
	}
	
	
	// 	Updating LAST INWARD
	public int update_LAST_INWARD_NO(String INWARD_NO) 
	{
		SQLiteDatabase db = this.getWritableDatabase();
		ContentValues values = new ContentValues();
		values.put(L_INWARD_NO, INWARD_NO);		
		// updating row
		return db.update(TBL_LAST_NUMBERS, values, null, null);
		
	}
	
	
	// 	Updating LAST INWARD
	public int update_LAST_OUTWARD_NO(String OUTWARD_NO) 
	{
		SQLiteDatabase db = this.getWritableDatabase();
		ContentValues values = new ContentValues();
		values.put(L_OUTWARD_NO, OUTWARD_NO);		
		// updating row
		return db.update(TBL_LAST_NUMBERS, values, null, null);
		
	}
	
	// 	Updating LAST INWARD
	public int update_LAST_GENERAL_OUTWARD_NO(String GENERAL_OUTWARD_NO) 
	{
		SQLiteDatabase db = this.getWritableDatabase();
		ContentValues values = new ContentValues();
		values.put(L_GENERAL_NO, GENERAL_OUTWARD_NO);		
		// updating row
		return db.update(TBL_LAST_NUMBERS, values, null, null);		
	}
	
	
	
	
	// Updating single contact
	
	public int update_device_stat(String dev_stat,String imei) 
	{
		SQLiteDatabase db = this.getWritableDatabase();

		ContentValues values = new ContentValues();
		values.put(DEV_STAT, dev_stat);
		

		// updating row
		return db.update(TABLE_NAME, values, DEV_IMEI + " = ?",
				new String[] { imei });
		
	}
	
	
	
	// Updating Inward "T"	
	public  void Update_Inward_Stat(String[] Arr_Inward_No,String[] Arr_IMEI) 
	{
		
		for (int i = 0; i < Arr_Inward_No.length; i++) 
		{
			
			Log.i("Inward Stat T for Inward No : ",Arr_Inward_No[i].toString());
			SQLiteDatabase db = this.getWritableDatabase();

			ContentValues values = new ContentValues();
			values.put(I_TRANS_STAT,"T");
			
			//db.update(TBL_INWARD, values, I_NO + " = ?",
				//	new String[] { Arr_Inward_No[i] });

			db.update(TBL_INWARD, values, I_NO + " = '" + Arr_Inward_No[i] + "' AND " + I_IMEI + " = '" + Arr_IMEI[i] + "'" ,null);
			
			

		}
				

		// updating row
		
	}


	public  void Update_Inward_StatToP(String[] Arr_Inward_No,String str_IMEI)
	{

		for (int i = 0; i < Arr_Inward_No.length; i++)
		{

			Log.i("Stat P for Inward",Arr_Inward_No[i].toString());
			SQLiteDatabase db = this.getWritableDatabase();

			ContentValues values = new ContentValues();
			values.put(I_TRANS_STAT,"P");

			db.update(TBL_INWARD, values, I_NO + " = '" + Arr_Inward_No[i] + "' AND " + I_IMEI + " = '" + str_IMEI + "'" ,null);

		}


		// updating row

	}


	public  void Update_Outward_StatTOP(String[] Arr_Outward_No,String Arr_IMEI)
	{


		for (int i = 0; i < Arr_Outward_No.length; i++)
		{

			Log.i("Outward Stat P ",Arr_Outward_No[i].toString());
			SQLiteDatabase db = this.getWritableDatabase();

			ContentValues values = new ContentValues();
			values.put(O_TRANS_STAT,"P");

			db.update(TBL_OUTWARD, values, O_NO + " = ?",
					new String[] { Arr_Outward_No[i] } );


			db.update(TBL_OUTWARD, values, O_NO + " = '" + Arr_Outward_No[i] + "' AND " + O_IMEI_OF_INW + " = '" + Arr_IMEI + "'" ,null);

		}


		// updating row

	}

	
	// Updating Outward  "T"	
	public  void Update_Outward_Stat(String[] Arr_Outward_No,String[] Arr_IMEI) 
	{
		
		
		for (int i = 0; i < Arr_Outward_No.length; i++) 
		{
			
			Log.i("Outward Stat T for Outward No : ",Arr_Outward_No[i].toString());
			SQLiteDatabase db = this.getWritableDatabase();

			ContentValues values = new ContentValues();
			values.put(O_TRANS_STAT,"T");
			
			db.update(TBL_OUTWARD, values, O_NO + " = ?",
					new String[] { Arr_Outward_No[i] } );

			
			db.update(TBL_OUTWARD, values, O_NO + " = '" + Arr_Outward_No[i] + "' AND " + O_IMEI_OF_INW + " = '" + Arr_IMEI[i] + "'" ,null);

		}
				

		// updating row
		
	}


	// Updating GENERAL Outward  "T"
	public  void Update_General_Outward_StatTOP(String[] Arr_Outward_No)
	{

		for (int i = 0; i < Arr_Outward_No.length; i++)
		{

			Log.i("GEN Outward Stat P",Arr_Outward_No[i].toString());
			SQLiteDatabase db = this.getWritableDatabase();

			ContentValues values = new ContentValues();
			values.put(G_O_TRANS_STAT,"P");

			db.update(TBL_GEN_OUTWARD, values, G_O_NO + " = ?",
					new String[] { Arr_Outward_No[i] });


		}


		// updating row

	}



	// Updating GENERAL Outward  "T"	
	public  void Update_General_Outward_Stat(String[] Arr_Outward_No) 
	{
		
		for (int i = 0; i < Arr_Outward_No.length; i++) 
		{
			
			Log.i("Outward Stat T for General Outward No : ",Arr_Outward_No[i].toString());
			SQLiteDatabase db = this.getWritableDatabase();

			ContentValues values = new ContentValues();
			values.put(G_O_TRANS_STAT,"T");
			
			db.update(TBL_GEN_OUTWARD, values, G_O_NO + " = ?",
					new String[] { Arr_Outward_No[i] });


		}
				

		// updating row
		
	}
	
	
	// Updating Inward Stat "O"	
	public  void Update_Inward_Record_Stat(String Inward_No,String IMEI) 
	{
		
		
			Log.i("Inward Stat O for Inward No : " + Inward_No + ",IMEI : " + IMEI,"AK");
			SQLiteDatabase db = this.getWritableDatabase();

			ContentValues values = new ContentValues();
			values.put(I_STAT,"O");
			
			db.update(TBL_INWARD, values, I_NO + " = '" + Inward_No + "' AND " + I_IMEI + " = '" + IMEI + "'" ,null);

		// updating row
		
	}
	
	
	
	// Getting All Inward
	public List<Contact_Inward> Get_Inwards_Records(String prg_id,String start_date,String end_date,String strFilter)
	{
		List<Contact_Inward> deviceList = new ArrayList<Contact_Inward>();
		// Select All Query
		String selectQuery = ""; 
		
		if (strFilter.equals("AD")) 
		{
			selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + "I_PRJ_ID = " + "'" + prg_id + "' AND " + I_DATE + " BETWEEN " + "Date('" + start_date + "')" + " AND  Date('"+ end_date + "')";
		} 
		else if (strFilter.equals("UD"))//where status = P 
		{
			selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + "I_PRJ_ID = " + "'" + prg_id + "' AND I_TRANS_STAT = 'P' AND " + I_DATE + " BETWEEN " + "Date('" + start_date + "')" + " AND  Date('"+ end_date + "')";
		}
		else if (strFilter.equals("UID"))//where status = R 
		{
			selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + "I_PRJ_ID = " + "'" + prg_id + "' AND I_TRANS_STAT = 'R' AND " + I_DATE + " BETWEEN " + "Date('" + start_date + "')" + " AND  Date('"+ end_date + "')";
		}
		
		
		Log.i("Select Inward Query : ","" + selectQuery);
		
		//Date('" + DATE + "')"
		
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Inward device = new Contact_Inward();
					
					
					device.set_I_NO			(cursor.getString(0));
					device.set_I_IMEI		(cursor.getString(1));
					device.set_I_DATE		(cursor.getString(2));
					device.set_I_TIME		(cursor.getString(3));
					device.set_I_PO_ID		(cursor.getString(4));
					device.set_I_PO_TYPE	(cursor.getString(5));
					device.set_I_INVOICE_NO	(cursor.getString(6));
					device.set_I_VEHICLE_NO	(cursor.getString(7));
					device.set_I_DRIVER_NAME(cursor.getString(8));					
					device.set_I_SNAP1		(cursor.getString(9));
					device.set_I_SNAP2		(cursor.getString(10));
					device.set_I_SNAP3		(cursor.getString(11));
					device.set_I_PRJ_ID		(cursor.getString(12));
					device.set_I_TRANS_STAT	(cursor.getString(13));
					device.set_I_STAT		(cursor.getString(14));
					device.set_I_SUPP_NAME	(cursor.getString(15));
					device.set_I_PONO		(cursor.getString(16));
					device.set_I_SAPDOCNO	(cursor.getString(17));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	
	// Getting All Inward
	public List<Contact_Outward> Get_Outward_Records(String prg_id,String start_date,String end_date,String strFilter)
	{
		List<Contact_Outward> deviceList = new ArrayList<Contact_Outward>();
		// Select All Query
		
		String selectQuery = ""; 
		
		if (strFilter.equals("AD")) 
		{
			selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + " O_PRJ_ID = " + "'" + prg_id + "' AND " + O_DATE + " BETWEEN " + "Date('" + start_date + "')" + " AND  Date('"+ end_date + "')";
		} 
		else if (strFilter.equals("UD"))//where status = P 
		{
			selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + " O_TRANS_STAT = 'P' AND O_PRJ_ID = " + "'" + prg_id + "' AND " + O_DATE + " BETWEEN " + "Date('" + start_date + "')" + " AND  Date('"+ end_date + "')";
		}
		else if (strFilter.equals("UID"))//where status = R 
		{
			selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + " O_TRANS_STAT = 'R' AND O_PRJ_ID = " + "'" + prg_id + "' AND " + O_DATE + " BETWEEN " + "Date('" + start_date + "')" + " AND  Date('"+ end_date + "')";
		}
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Outward device = new Contact_Outward();
					
					
					device.set_O_NO			(cursor.getString(0));
					device.set_O_INWARD_NO	(cursor.getString(1));
					device.set_O_DATE		(cursor.getString(2));
					device.set_O_TIME		(cursor.getString(3));
					device.set_O_SNAP1		(cursor.getString(4));
					device.set_O_SNAP2		(cursor.getString(5));
					device.set_O_TRANS_STAT	(cursor.getString(6));
					device.set_O_PRJ_ID		(cursor.getString(7));					
					device.set_O_DEVICE_IMEI(cursor.getString(8));
					device.set_O_VEHICLE_NO	(cursor.getString(9));
					device.set_O_IMEI_OF_INW	(cursor.getString(10));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	// Getting All Inward
		public int Get_Count_Inwards_Records(String prg_id,String strFilter)
		{
			int intcount = 0;
			
			List<Contact_Inward> deviceList = new ArrayList<Contact_Inward>();
			// Select All Query
			String selectQuery = ""; 
			
			if (strFilter.equals("AD")) 
			{
				selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + "I_PRJ_ID = " + "'" + prg_id + "'";
			} 
			else if (strFilter.equals("UD"))//where status = P 
			{
				selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + "I_PRJ_ID = " + "'" + prg_id + "' AND I_TRANS_STAT = 'P'";
			}
			else if (strFilter.equals("UID"))//where status = R 
			{
				selectQuery = "SELECT  * FROM " + TBL_INWARD  + " WHERE " + "I_PRJ_ID = " + "'" + prg_id + "' AND I_TRANS_STAT = 'R'";
			}
			
			Log.i("Select Inward Query : ","" + selectQuery);
			
			SQLiteDatabase db = this.getWritableDatabase();
			Cursor cursor = db.rawQuery(selectQuery, null);

			// looping through all rows and adding to list
			if (cursor !=null)
			{
				intcount  = cursor.getCount();
			}
			cursor.close();
			return intcount;
			
	}
	
	
	// Getting All Inward
	public int Get_Count_Outward_Records(String prg_id,String strFilter)
	{
		int intCount = 0;
		List<Contact_Outward> deviceList = new ArrayList<Contact_Outward>();
		// Select All Query
		
		String selectQuery = ""; 
		
		if (strFilter.equals("AD")) 
		{
			selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + " O_PRJ_ID = " + "'" + prg_id + "'";
		} 
		else if (strFilter.equals("UD"))//where status = P 
		{
			selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + " O_TRANS_STAT = 'P' AND O_PRJ_ID = " + "'" + prg_id + "'";
		}
		else if (strFilter.equals("UID"))//where status = R 
		{
			selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + " O_TRANS_STAT = 'R' AND O_PRJ_ID = " + "'" + prg_id + "'";
		}
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		if (cursor !=null)
		{
			intCount = cursor.getCount();
		}
		
		cursor.close();
		return intCount;
		
}
	
	
	public int Get_Count_GENERAL_OUTWARD_data(String prj_id,String strFilter)
	{
		int intcount = 0;
		List<Contact_General_Outward> deviceList = new ArrayList<Contact_General_Outward>();
		
		String selectQuery = ""; 
		
		if (strFilter.equals("AD")) 
		{
			selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD + " WHERE " + " G_O_PRJ_ID = " + "'" + prj_id + "'";
		} 
		else if (strFilter.equals("UD"))//where status = P 
		{
			selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD + " WHERE " + " G_O_TRANS_STAT = 'P' AND G_O_PRJ_ID = " + "'" + prj_id + "'";
		}
		else if (strFilter.equals("UID"))//where status = R 
		{
			selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD + " WHERE " + " G_O_TRANS_STAT = 'R' AND  G_O_PRJ_ID = " + "'" + prj_id + "'";
		}
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			intcount = cursor.getCount();
		}
		cursor.close();
		return intcount;
		
}
	
	
	public List<Contact_General_Outward> Get_All_GENERAL_OUTWARD_data(String prj_id,String start_date,String end_date,String strFilter)
	{
		List<Contact_General_Outward> deviceList = new ArrayList<Contact_General_Outward>();
		// Select All Query
		

		String selectQuery = ""; 
		
		if (strFilter.equals("AD")) 
		{
			selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD + " WHERE " + " G_O_PRJ_ID = " + "'" + prj_id + "' AND " + G_O_DATE + " BETWEEN " + "Date('" + start_date + "')" + " AND  Date('"+ end_date + "')";
		} 
		else if (strFilter.equals("UD"))//where status = P 
		{
			selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD + " WHERE " + " G_O_TRANS_STAT = 'P' AND G_O_PRJ_ID = " + "'" + prj_id + "' AND " + G_O_DATE + " BETWEEN " + "Date('" + start_date + "')" + " AND  Date('"+ end_date + "')";
		}
		else if (strFilter.equals("UID"))//where status = R 
		{
			selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD + " WHERE " + " G_O_TRANS_STAT = 'R' AND  G_O_PRJ_ID = " + "'" + prj_id + "' AND " + G_O_DATE + " BETWEEN " + "Date('" + start_date + "')" + " AND  Date('"+ end_date + "')";
		}
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_General_Outward device = new Contact_General_Outward();
					

					
					device.set_G_O_NO			(cursor.getString(0));
					device.set_G_O_DATE			(cursor.getString(1));
					device.set_G_O_TIME			(cursor.getString(2));
					device.set_G_O_VEHICLE_NO	(cursor.getString(3));
					device.set_G_O_REMARK		(cursor.getString(4));
					device.set_G_O_SNAP1		(cursor.getString(5));
					device.set_G_O_TRANS_STAT	(cursor.getString(6));
					device.set_G_O_PRJ_ID		(cursor.getString(7));
					device.set_G_O_DEVICE_IMEI	(cursor.getString(8));
					
					device.set_G_O_PO_ID		(cursor.getString(9));
					device.set_G_O_SUPP_NAME	(cursor.getString(10));
					device.set_G_O_DRIVER_NAME	(cursor.getString(11));
					device.set_G_O_PO_NO	(cursor.getString(12));
					device.set_G_O_SAPDOCNO	(cursor.getString(13));
					device.set_G_O_SNAP2(cursor.getString(14));
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}

	
	
	// Getting pending outward
	public List<Contact_Outward> Get_Pending_Outward_Images()
	{
		List<Contact_Outward> deviceList = new ArrayList<Contact_Outward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + O_TRANS_STAT + " = " + "'R' LIMIT 1";

		//String selectQuery = "SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + O_TRANS_STAT + " = " + "'R'";
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Outward device = new Contact_Outward();
					
					
					device.set_O_NO				(cursor.getString(0));
					device.set_O_INWARD_NO		(cursor.getString(1));
					device.set_O_DATE			(cursor.getString(2));
					device.set_O_TIME			(cursor.getString(3));
					device.set_O_SNAP1			(cursor.getString(4));
					device.set_O_SNAP2			(cursor.getString(5));
					device.set_O_TRANS_STAT		(cursor.getString(6));
					device.set_O_PRJ_ID			(cursor.getString(7));
					device.set_O_DEVICE_IMEI	(cursor.getString(8));					
					device.set_O_VEHICLE_NO		(cursor.getString(9));
					device.set_O_IMEI_OF_INW	(cursor.getString(10));
					
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());			
			}	
	}
		cursor.close();
		return deviceList;	
}

	// Getting pending outward
	public List<Contact_General_Outward> Get_Pending_General_Outward_Images()
	{
		List<Contact_General_Outward> deviceList = new ArrayList<Contact_General_Outward>();
		// Select All Query
		String selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD  + " WHERE " + G_O_TRANS_STAT + " = " + "'R' LIMIT 1";
		
		//String selectQuery = "SELECT  * FROM " + TBL_GEN_OUTWARD  + " WHERE " + G_O_TRANS_STAT + " = " + "'R'";

		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_General_Outward device = new Contact_General_Outward();
					
					device.set_G_O_NO			(cursor.getString(0));
					device.set_G_O_DATE			(cursor.getString(1));
					device.set_G_O_TIME			(cursor.getString(2));
					device.set_G_O_VEHICLE_NO	(cursor.getString(3));
					device.set_G_O_REMARK		(cursor.getString(4));
					device.set_G_O_SNAP1		(cursor.getString(5));
					device.set_G_O_TRANS_STAT	(cursor.getString(6));
					device.set_G_O_PRJ_ID		(cursor.getString(7));
					device.set_G_O_DEVICE_IMEI	(cursor.getString(8));
					
					device.set_G_O_PO_ID		(cursor.getString(9));
					device.set_G_O_SUPP_NAME	(cursor.getString(10));
					device.set_G_O_DRIVER_NAME	(cursor.getString(11));
					device.set_G_O_PO_NO	(cursor.getString(12));
					device.set_G_O_SAPDOCNO	(cursor.getString(13));
					device.set_G_O_SNAP2(cursor.getString(14));

					device.set_G_O_GATEPASSNO(cursor.getString(15));
					device.set_G_O_RECIPIENT(cursor.getString(16));

					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}

	
	
	
	
	// Getting pending outward
	public List<Contact_Outward> Get_Pending_Outward_of_Other_Device(String cur_imei)
	{
		List<Contact_Outward> deviceList = new ArrayList<Contact_Outward>();
		// Select All Query
		String selectQuery = 	"SELECT  * FROM " + TBL_OUTWARD  + " WHERE " + O_TRANS_STAT + " = " + "'P' AND " + 
								O_IMEI_OF_INW + " <> + '" +cur_imei+ "' AND " + O_IMEI_OF_INW + " <> + '" + 0 + "'";
		
		
		Log.i("Get Pending Oth Inward Q",selectQuery);
		
		SQLiteDatabase db = this.getWritableDatabase();
		Cursor cursor = db.rawQuery(selectQuery, null);

		Log.i("Get Pending Oth Inward Cursor : " + cursor.getCount(),selectQuery);
		
		
		// looping through all rows and adding to list
		if (cursor !=null)
		{
			if (cursor.moveToFirst()) {
				do {
					Contact_Outward device = new Contact_Outward();
					
					
					device.set_O_NO				(cursor.getString(0));
					device.set_O_INWARD_NO		(cursor.getString(1));
					device.set_O_DATE			(cursor.getString(2));
					device.set_O_TIME			(cursor.getString(3));
					device.set_O_SNAP1			(cursor.getString(4));
					device.set_O_SNAP2			(cursor.getString(5));
					device.set_O_TRANS_STAT		(cursor.getString(6));
					device.set_O_PRJ_ID			(cursor.getString(7));
					device.set_O_DEVICE_IMEI	(cursor.getString(8));					
					device.set_O_VEHICLE_NO		(cursor.getString(9));
					device.set_O_IMEI_OF_INW	(cursor.getString(10));
					
					// Adding Device to list
					deviceList.add(device);
				
				} while (cursor.moveToNext());
			
			}
	
	}
		cursor.close();
		return deviceList;
		
		
}
	
	
	// Checking App_Ver Column in Inward Table
	public Boolean Check_App_Cln_Inward() 
	{
	
			// Adding in Inward Table
			try 
			{
				String selectQuery = "SELECT APPVER from tbl_inward";

				SQLiteDatabase db = this.getWritableDatabase();
				Cursor cursor = db.rawQuery(selectQuery, null);
			} 
			catch (Exception e) 
			{
				// TODO: handle exception
				SQLiteDatabase db = this.getWritableDatabase();			
				db.execSQL("ALTER TABLE " +  TBL_INWARD + " ADD COLUMN APPVER TEXT NULL");
				db.close(); // Closing database connection
				return false;
			}
			
			
		return true;
	}
	
	// Checking App_Ver Column in Outward Table
	public Boolean Check_App_Cln_Outward() 
	{
	
			// Adding in Inward Table
			try 
			{
				String selectQuery = "SELECT APPVER from " + TBL_OUTWARD;

				SQLiteDatabase db = this.getWritableDatabase();
				Cursor cursor = db.rawQuery(selectQuery, null);
			} 
			catch (Exception e) 
			{
				// TODO: handle exception
				SQLiteDatabase db = this.getWritableDatabase();			
				db.execSQL("ALTER TABLE " +  TBL_OUTWARD + " ADD COLUMN APPVER TEXT NULL");
				db.close(); // Closing database connection
				return false;
			}
			
		return true;
	}
	
	
	// Checking App_Ver Column in General Outward Table
	public Boolean Check_App_Cln_General_Outward() 
	{
	
			// Adding in Inward Table
			try 
			{
				String selectQuery = "SELECT APPVER from " + TBL_GEN_OUTWARD;

				SQLiteDatabase db = this.getWritableDatabase();
				Cursor cursor = db.rawQuery(selectQuery, null);
			} 
			catch (Exception e) 
			{
				// TODO: handle exception
				SQLiteDatabase db = this.getWritableDatabase();			
				db.execSQL("ALTER TABLE " +  TBL_GEN_OUTWARD + " ADD COLUMN APPVER TEXT NULL");
				db.close(); // Closing database connection
				return false;
			}
			
		return true;
	}
	
}
