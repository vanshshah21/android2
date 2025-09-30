package com.db;


public class Contact_Prj 
{
	
	
	String _P_PRJ_ID;
	String _P_PRJ_CODE;
	String _P_PRJ_NAME;
	String _P_PRJ_IsAllowOther;

	String _P_PRJ_TIMEBOUND;
	String _P_PRJ_TIMEMINUTES;

	public String get_P_PRJ_TIMEMINUTES() {
		return _P_PRJ_TIMEMINUTES;
	}

	public void set_P_PRJ_TIMEMINUTES(String _P_PRJ_TIMEMINUTES) {
		this._P_PRJ_TIMEMINUTES = _P_PRJ_TIMEMINUTES;
	}

	public String get_P_PRJ_TIMEBOUND() {
		return _P_PRJ_TIMEBOUND;
	}

	public void set_P_PRJ_TIMEBOUND(String _P_PRJ_TIMEBOUND) {
		this._P_PRJ_TIMEBOUND = _P_PRJ_TIMEBOUND;
	}

	public String get_P_PRJ_IsAllowOther() {
		return _P_PRJ_IsAllowOther;
	}

	public void set_P_PRJ_IsAllowOther(String _P_PRJ_IsAllowOther) {
		this._P_PRJ_IsAllowOther = _P_PRJ_IsAllowOther;
	}
	
	public String get_P_PRJ_ID() {
		return _P_PRJ_ID;
	}

	public void set_P_PRJ_ID(String _P_PRJ_ID) {
		this._P_PRJ_ID = _P_PRJ_ID;
	}

	public String get_P_PRJ_CODE() {
		return _P_PRJ_CODE;
	}

	public void set_P_PRJ_CODE(String _P_PRJ_CREDT) {
		this._P_PRJ_CODE = _P_PRJ_CREDT;
	}

	public String get_P_PRJ_NAME() {
		return _P_PRJ_NAME;
	}

	public void set_P_PRJ_NAME(String _P_PRJ_USRID) {
		this._P_PRJ_NAME = _P_PRJ_USRID;
	}

	
	
	
	
	
	// Empty constructor
	public Contact_Prj(){
		
	}

	public Contact_Prj(
			
			String P_PRJ_ID,
			String P_PRJ_CODE,
			String P_PRJ_NAME,
			String P_PRJ_IsAllowOther,
			String P_PRJ_TIMEBOUND,
			String P_PRJ_TIMEMINUTES
			)
			
	{
		
		this._P_PRJ_ID	=		P_PRJ_ID;
		this._P_PRJ_CODE	=	P_PRJ_CODE;
		this._P_PRJ_NAME =		P_PRJ_NAME;
		this._P_PRJ_IsAllowOther = P_PRJ_IsAllowOther;

		this._P_PRJ_TIMEBOUND =		P_PRJ_TIMEBOUND;
		this._P_PRJ_TIMEMINUTES = P_PRJ_TIMEMINUTES;
	}
			}
