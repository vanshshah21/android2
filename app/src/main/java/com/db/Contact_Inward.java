package com.db;


public class Contact_Inward 
{
	String _I_NO;
	String _I_DATE;
	String _I_TIME;
	String _I_PO_ID;
	String _I_PO_TYPE;
	String _I_SUPP_NAME;

	String _I_CONSIGNMENT;
	String _I_MAT_DESC;
	

	String _I_INVOICE_NO;
	String _I_VEHICLE_NO;
	String _I_DRIVER_NAME;
	String _I_SNAP1;
	String _I_SNAP2;
	String _I_SNAP3;
	String _I_IMEI;
	String _I_PRJ_ID;
	String _I_TRANS_STAT;
	String _I_STAT;
	String _I_APPVER;
	String _I_PONO;
	String _I_SAPDOCNO;

	public String get_I_CONSIGNMENT()
	{
		return _I_CONSIGNMENT;
	}

	public void set_I_CONSIGNMENT(String _I_CONSIGNMENT)
	{
		this._I_CONSIGNMENT = _I_CONSIGNMENT;
	}

	public String get_I_MAT_DESC()
	{
		return _I_MAT_DESC;
	}

	public void set_I_MAT_DESC(String _I_MAT_DESC)
	{
		this._I_MAT_DESC = _I_MAT_DESC;
	}


	public String get_I_SAPDOCNO() 
	{
		return _I_SAPDOCNO;
	}

	public void set_I_SAPDOCNO(String _I_SAPDOCNO) 
	{
		this._I_SAPDOCNO = _I_SAPDOCNO;
	}
	
	public String get_I_PONO() 
	{
		return _I_PONO;
	}

	public void set_I_PONO(String _I_PONO) 
	{
		this._I_PONO = _I_PONO;
	}
	
	public String get_I_APPVER() 
	{
		return _I_APPVER;
	}

	public void set_I_APPVER(String _I_APPVER) 
	{
		this._I_APPVER = _I_APPVER;
	}

	public String get_I_SUPP_NAME() 
	{
		return _I_SUPP_NAME;
	}

	public void set_I_SUPP_NAME(String _I_SUPP_NAME) 
	{
		this._I_SUPP_NAME = _I_SUPP_NAME;
	}
	
	public String get_I_STAT() {
		return _I_STAT;
	}

	public void set_I_STAT(String _I_STAT) {
		this._I_STAT = _I_STAT;
	}

	public String get_I_TRANS_STAT() {
		return _I_TRANS_STAT;
	}

	public void set_I_TRANS_STAT(String _I_TRANS_STAT) {
		this._I_TRANS_STAT = _I_TRANS_STAT;
	}

	public String get_I_PRJ_ID() {
		return _I_PRJ_ID;
	}

	public void set_I_PRJ_ID(String _I_PRJ_ID) {
		this._I_PRJ_ID = _I_PRJ_ID;
	}

	public String get_I_SNAP1() {
		return _I_SNAP1;
	}

	public void set_I_SNAP1(String _I_SNAP1) {
		this._I_SNAP1 = _I_SNAP1;
	}

	public String get_I_SNAP2() {
		return _I_SNAP2;
	}

	public void set_I_SNAP2(String _I_SNAP2) {
		this._I_SNAP2 = _I_SNAP2;
	}

	public String get_I_SNAP3() {
		return _I_SNAP3;
	}

	public void set_I_SNAP3(String _I_SNAP3) {
		this._I_SNAP3 = _I_SNAP3;
	}
	
	public String get_I_IMEI() {
		return _I_IMEI;
	}

	public void set_I_IMEI(String _I_IMEI) {
		this._I_IMEI = _I_IMEI;
	}

	public String get_I_NO() {
		return _I_NO;
	}

	public void set_I_NO(String _I_NO) {
		this._I_NO = _I_NO;
	}

	public String get_I_DATE() {
		return _I_DATE;
	}

	public void set_I_DATE(String _I_DATE) {
		this._I_DATE = _I_DATE;
	}

	public String get_I_TIME() {
		return _I_TIME;
	}

	public void set_I_TIME(String _I_TIME) {
		this._I_TIME = _I_TIME;
	}

	public String get_I_PO_ID() {
		return _I_PO_ID;
	}

	public void set_I_PO_ID(String _I_PO_ID) {
		this._I_PO_ID = _I_PO_ID;
	}

	public String get_I_PO_TYPE() {
		return _I_PO_TYPE;
	}

	public void set_I_PO_TYPE(String _I_PO_TYPE) {
		this._I_PO_TYPE = _I_PO_TYPE;
	}

	

	public String get_I_INVOICE_NO() {
		return _I_INVOICE_NO;
	}

	public void set_I_INVOICE_NO(String _I_INVOICE_NO) {
		this._I_INVOICE_NO = _I_INVOICE_NO;
	}

	public String get_I_VEHICLE_NO() {
		return _I_VEHICLE_NO;
	}

	public void set_I_VEHICLE_NO(String _I_VEHICLE_NO) {
		this._I_VEHICLE_NO = _I_VEHICLE_NO;
	}

	public String get_I_DRIVER_NAME() {
		return _I_DRIVER_NAME;
	}

	public void set_I_DRIVER_NAME(String _I_DRIVER_NAME) {
		this._I_DRIVER_NAME = _I_DRIVER_NAME;
	}



	
	
	// Empty constructor
	public Contact_Inward(){
		
	}

	public Contact_Inward(
			
			String I_NO,
			String I_IMEI,
			String I_DATE,
			String I_TIME,
			String I_PO_ID,
			String I_PO_TYPE,			
			String I_INVOICE_NO,
			String I_VEHICLE_NO,
			String I_DRIVER_NAME,
			String I_SNAP1,
			String I_SNAP2,
			String I_SNAP3,
			String I_PRj_ID,
			String I_TRANS_STAT,
			String I_STAT,
			String I_SUPP_NAME,
			String I_APPVER,
			String I_PONO,
			String I_SAPDOCNO ,
			String I_CONSIGNMENT,
			String I_MAT_DESC
			)						
	{			
			this._I_NO = 			I_NO;
			this._I_IMEI =  		I_IMEI;
			this._I_DATE = 			I_DATE;
			this._I_TIME = 			I_TIME;
			this._I_PO_ID = 		I_PO_ID;
			this._I_PO_TYPE = 		I_PO_TYPE;			
			this._I_INVOICE_NO = 	I_INVOICE_NO;
			this._I_VEHICLE_NO = 	I_VEHICLE_NO;
			this._I_DRIVER_NAME =   I_DRIVER_NAME;
			this._I_SNAP1 = 		I_SNAP1;
			this._I_SNAP2 =   		I_SNAP2;
			this._I_SNAP3 =   		I_SNAP3;
			this._I_PRJ_ID = 		I_PRj_ID;
			this._I_TRANS_STAT = 	I_TRANS_STAT;
			this._I_STAT = 			I_STAT;
			this._I_SUPP_NAME = 	I_SUPP_NAME;
			this._I_APPVER = 		I_APPVER;
			this._I_PONO=			I_PONO;
			this._I_SAPDOCNO=		I_SAPDOCNO;
			this._I_CONSIGNMENT=			I_CONSIGNMENT;
			this._I_MAT_DESC=		I_MAT_DESC;
	}		
			}
