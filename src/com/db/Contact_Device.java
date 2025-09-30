package com.db;


public class Contact_Device 
{
	
	String _dev_id;
	String _dev_imei;
	String _dev_stat;
	String _dev_credt;
	
	public String get_dev_id() {
		return _dev_id;
	}
	public void set_dev_id(String _dev_id) {
		this._dev_id = _dev_id;
	}
	public String get_dev_imei() {
		return _dev_imei;
	}
	public void set_dev_imei(String _dev_imei) {
		this._dev_imei = _dev_imei;
	}
	public String get_dev_stat() {
		return _dev_stat;
	}
	public void set_dev_stat(String _dev_stat) {
		this._dev_stat = _dev_stat;
	}
	public String get_dev_credt() {
		return _dev_credt;
	}
	public void set_dev_credt(String _dev_credt) {
		this._dev_credt = _dev_credt;
	}
	

	
	
	// Empty constructor
	public Contact_Device(){
		
	}

	public Contact_Device(
			
			
			String dev_id,
			String dev_imei,
			String dev_stat,
			String dev_credt)
			
	{
		this._dev_id 	=		dev_id;
		this._dev_imei	=		dev_imei;
		this._dev_stat	=		dev_stat;
		this._dev_credt =	dev_credt;
		
	}
	
	
	
	
	
			}
