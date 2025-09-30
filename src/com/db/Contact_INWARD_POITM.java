package com.db;


public class Contact_INWARD_POITM 
{
	
	String _PODEVIMEI;
	String _POINWNO;
	String _PO_Powise;
	String _PO_POITM;
	
	
	public String get_PODEVIMEI() {
		return _PODEVIMEI;
	}


	public void set_PODEVIMEI(String _PODEVIMEI) {
		this._PODEVIMEI = _PODEVIMEI;
	}


	public String get_POINWNO() {
		return _POINWNO;
	}


	public void set_POINWNO(String _POINWNO) {
		this._POINWNO = _POINWNO;
	}


	public String get_PO_Powise() {
		return _PO_Powise;
	}


	public void set_PO_Powise(String _PO_Powise) {
		this._PO_Powise = _PO_Powise;
	}


	public String get_PO_POITM() {
		return _PO_POITM;
	}


	public void set_PO_POITM(String _PO_POITM) {
		this._PO_POITM = _PO_POITM;
	}

	// Empty constructor
	public Contact_INWARD_POITM()
	{
		
	}

	
	public Contact_INWARD_POITM(
			String PODEVIMEI,
			String POINWNO,
			String PO_Powise,
			String PO_POITM)
			
	{
			this._PODEVIMEI 	= PODEVIMEI;
			this._POINWNO 		= POINWNO;
			this._PO_Powise 	= PO_Powise;
			this._PO_POITM 		= PO_POITM;			
	}
	
	
}
