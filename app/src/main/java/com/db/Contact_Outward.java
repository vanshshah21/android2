package com.db;


public class Contact_Outward 
{
	
	
	String _O_NO;
	String _O_INWARD_NO;
	String _O_DATE;
	String _O_TIME;
	String _O_SNAP1;
	String _O_SNAP2;
	String _O_TRANS_STAT;
	String _O_PRJ_ID;
	String _O_DEVICE_IMEI;
	String _O_VEHICLE_NO;
	String _O_IMEI_OF_INW;
	String _O_APPVER;
	
	
	
	public String get_O_APPVER() 
	{
		return _O_APPVER;
	}

	public void set_O_APPVER(String _O_APPVER) 
	{
		this._O_APPVER = _O_APPVER;
	}

	public String get_O_IMEI_OF_INW() {
		return _O_IMEI_OF_INW;
	}

	public void set_O_IMEI_OF_INW(String _O_IMEI_OF_INW) {
		this._O_IMEI_OF_INW = _O_IMEI_OF_INW;
	}

	public String get_O_DEVICE_IMEI() {
		return _O_DEVICE_IMEI;
	}

	public void set_O_DEVICE_IMEI(String _O_DEVICE_IMEI) {
		this._O_DEVICE_IMEI = _O_DEVICE_IMEI;
	}

	public String get_O_VEHICLE_NO() {
		return _O_VEHICLE_NO;
	}

	public void set_O_VEHICLE_NO(String _O_VEHICLE_NO) {
		this._O_VEHICLE_NO = _O_VEHICLE_NO;
	}

	
	
	
	
	
	public String get_O_PRJ_ID() 
	{
		return _O_PRJ_ID;
	}

	public void set_O_PRJ_ID(String O_PRJ_ID) 
	{
		this._O_PRJ_ID = O_PRJ_ID;
	}
	
	
	public String get_O_NO() {
		return _O_NO;
	}

	public void set_O_NO(String _O_NO) {
		this._O_NO = _O_NO;
	}

	public String get_O_INWARD_NO() {
		return _O_INWARD_NO;
	}

	public void set_O_INWARD_NO(String _O_INWARD_NO) {
		this._O_INWARD_NO = _O_INWARD_NO;
	}

	public String get_O_DATE() {
		return _O_DATE;
	}

	public void set_O_DATE(String _O_DATE) {
		this._O_DATE = _O_DATE;
	}

	public String get_O_TIME() {
		return _O_TIME;
	}

	public void set_O_TIME(String _O_TIME) {
		this._O_TIME = _O_TIME;
	}

	public String get_O_SNAP1() {
		return _O_SNAP1;
	}

	public void set_O_SNAP1(String _O_SNAP1) {
		this._O_SNAP1 = _O_SNAP1;
	}

	public String get_O_SNAP2() {
		return _O_SNAP2;
	}

	public void set_O_SNAP2(String _O_SNAP2) {
		this._O_SNAP2 = _O_SNAP2;
	}

	public String get_O_TRANS_STAT() {
		return _O_TRANS_STAT;
	}

	public void set_O_TRANS_STAT(String _O_TRANS_STAT) {
		this._O_TRANS_STAT = _O_TRANS_STAT;
	}


	
	


		
	
	// Empty constructor
	public Contact_Outward()
	{
		
	}

	public Contact_Outward(
			String O_NO,
			String O_INWARD_NO,
			String O_DATE,
			String O_TIME,
			String O_SNAP1,
			String O_SNAP2,
			String O_TRANS_STAT,
			String O_PRJ_ID,
			
			String O_DEVICE_IMEI,
			String O_VEHICLE_NO,
			String O_OTH_IMEI,
			String O_APPVER
			)
			
	{

			this._O_NO 				= O_NO;
			this._O_INWARD_NO 		= O_INWARD_NO;
			this._O_DATE 			= O_DATE;
			this._O_TIME 			= O_TIME;
			this._O_SNAP1 			= O_SNAP1;
			this._O_SNAP2 			= O_SNAP2;
			this._O_TRANS_STAT 		= O_TRANS_STAT;
			this._O_PRJ_ID 			= O_PRJ_ID;
			
			this._O_DEVICE_IMEI		= O_DEVICE_IMEI;
			this._O_VEHICLE_NO 		= O_VEHICLE_NO;
			this._O_IMEI_OF_INW		= O_OTH_IMEI;
			this._O_APPVER			= O_APPVER;

	}
	
	
	
	
	
			}
