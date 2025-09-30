package com.db;


public class Contact_PO 
{	
	String _XPOPRJID;
	String _XPOJCODE;
	String _XPOPOID;
	String _XOPOPNUMBER;
	String _XPODATE;
	String _XPOSUPPNAME;
	String _XPOMATDESC;
	String _XPOSTATUS;
	String _XPODOCTYPE;	
	String _XPODOCNO;
	
	public String get_XPOPRJID() {
		return _XPOPRJID;
	}

	public void set_XPOPRJID(String _XPOPRJID) {
		this._XPOPRJID = _XPOPRJID;
	}

	public String get_XPOJCODE() {
		return _XPOJCODE;
	}

	public void set_XPOJCODE(String _XPOJCODE) {
		this._XPOJCODE = _XPOJCODE;
	}

	public String get_XPOPOID() {
		return _XPOPOID;
	}

	public void set_XPOPOID(String _XPOPOID) {
		this._XPOPOID = _XPOPOID;
	}

	public String get_XOPOPNUMBER() {
		return _XOPOPNUMBER;
	}

	public void set_XOPOPNUMBER(String _XOPOPNUMBER) {
		this._XOPOPNUMBER = _XOPOPNUMBER;
	}

	public String get_XPODATE() {
		return _XPODATE;
	}

	public void set_XPODATE(String _XPODATE) {
		this._XPODATE = _XPODATE;
	}

	public String get_XPOSUPPNAME() {
		return _XPOSUPPNAME;
	}

	public void set_XPOSUPPNAME(String _XPOSUPPNAME) {
		this._XPOSUPPNAME = _XPOSUPPNAME;
	}

	public String get_XPOMATDESC() {
		return _XPOMATDESC;
	}

	public void set_XPOMATDESC(String _XPOMATDESC) {
		this._XPOMATDESC = _XPOMATDESC;
	}

	public String get_XPOSTATUS() {
		return _XPOSTATUS;
	}

	public void set_XPOSTATUS(String _XPOSTATUS) {
		this._XPOSTATUS = _XPOSTATUS;
	}	
	
	public String get_XPODOCTYPE() 
	{
		return _XPODOCTYPE;
	}
	public void set_XPODOCTYPE(String _XPODOCTYPE) 
	{
		this._XPODOCTYPE = _XPODOCTYPE;
	}
	
	public String get_XPODOCNO() 
	{
		return _XPODOCNO;
	}
	public void set_XPODOCNO(String _XPODOCNO) 
	{
		this._XPODOCNO = _XPODOCNO;
	}
	
	// Empty constructor
	public Contact_PO()
	{
		
	}

	public Contact_PO(
			String XPOPRJID,
			String XPOJCODE,
			String XPOPOID,
			String XOPOPNUMBER,
			String XPODATE,
			String XPOSUPPNAME,
			String XPOMATDESC,
			String XPOSTATUS,
			String XPODOCTYPE,
			String XPODOCNO
			)
			
	{
			this._XPOPRJID 		= XPOPRJID;
			this._XPOJCODE 		= XPOJCODE;
			this._XPOPOID 		= XPOPOID;
			this._XOPOPNUMBER 	= XOPOPNUMBER;
			this._XPODATE 		= XPODATE;
			this._XPOSUPPNAME 	= XPOSUPPNAME;
			this._XPOMATDESC 	= XPOMATDESC;
			this._XPOSTATUS 	= XPOSTATUS;
			this._XPODOCTYPE 	= XPODOCTYPE;
			this._XPODOCNO      = XPODOCNO;
	}	
		
}
