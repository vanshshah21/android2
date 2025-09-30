package com.db;


public class Contact_POITM 
{
	String _XPOPOID;
	String _XPOPONUMBER;
	String _XPODITMID;
	String _XPODITMDESC;
	String _DEVICEIMEI;
	String _XPOPRJID;
	
	
	public String get_XPOPRJID() 
	{
		return _XPOPRJID;
	}

	public void set_XPOPRJID(String XPOPRJID) 
	{
		this._XPOPRJID = XPOPRJID;
	}
	
	
	public String get_DEVICEIMEI() 
	{
		return _DEVICEIMEI;
	}

	public void set_DEVICEIMEI(String DEVICEIMEI) 
	{
		this._DEVICEIMEI = DEVICEIMEI;
	}
	
	public String get_XPOPONUMBER() {
		return _XPOPONUMBER;
	}

	public void set_XPOPONUMBER(String _XPOPONUMBER) {
		this._XPOPONUMBER = _XPOPONUMBER;
	}

	public String get_XPODITMID() {
		return _XPODITMID;
	}

	public void set_XPODITMID(String _XPODITMID) {
		this._XPODITMID = _XPODITMID;
	}

	public String get_XPODITMDESC() {
		return _XPODITMDESC;
	}

	public void set_XPODITMDESC(String _XPODITMDESC) {
		this._XPODITMDESC = _XPODITMDESC;
	}


	public String get_XPOPOID() {
		return _XPOPOID;
	}

	public void set_XPOPOID(String _XPOPOID) {
		this._XPOPOID = _XPOPOID;
	}

	
	// Empty constructor
	public Contact_POITM()
	{
		
	}

	
	public Contact_POITM(
			String XPOPRJID,
			String XPOPOID,
			String XPOPONUMBER,
			String XPODITMID,
			String XPODITMDESC,
			String DEVICEIMEI
			)
			
	{
			this._XPOPRJID 		= XPOPRJID;
			this._XPOPOID 		= XPOPOID;
			this._XPOPONUMBER 	= XPOPONUMBER;
			this._XPODITMID 	= XPODITMID;
			this._XPODITMDESC 	= XPODITMDESC;
			this._DEVICEIMEI 	= DEVICEIMEI;
	}	
			}
