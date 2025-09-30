package com.SESSAPNEW;

import com.global.Global;

import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.util.Log;

public class MyPhoneStateListener  extends PhoneStateListener
{
	 @Override
     public void onSignalStrengthsChanged(SignalStrength signalStrength)
     {
        super.onSignalStrengthsChanged(signalStrength);
        
        Global g = Global.getInstance();
        g.set_Net_Stat_GSM(String.valueOf(signalStrength.getGsmSignalStrength()));
        
        
     }
	 
}
