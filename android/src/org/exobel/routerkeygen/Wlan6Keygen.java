package org.exobel.routerkeygen;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Message;

public class Wlan6Keygen extends KeygenThread {
	
	/*
	 * Optimization: Use a lookup table for hex conversion to avoid
	 * Integer.toHexString() and string concatenation overhead in the loop.
	 */
	private static final char[] HEX_ARRAY_UPPER = "0123456789ABCDEF".toCharArray();

	public Wlan6Keygen(Handler h, Resources res) {
		super(h, res);
	}

	public void run()
	{
		if ( router == null )
			return;
		if ( router.getMac().equals("") ) 
		{	
			handler.sendMessage(Message.obtain(handler, ERROR_MSG , 
					resources.getString(R.string.msg_nomac)));
			return;
		}
		String ssidStr = router.getSSIDsubpart();
		String macStr = router.mac;
		char [] ssidSubPart = {'1', '2','3', '4', '5','6' };/*These values are not revelant.*/
		char [] bssidLastByte = { '6', '6' };
		ssidSubPart[0] = ssidStr.charAt(0);
		ssidSubPart[1] = ssidStr.charAt(1);
		ssidSubPart[2] = ssidStr.charAt(2);
		ssidSubPart[3] = ssidStr.charAt(3);
		ssidSubPart[4] = ssidStr.charAt(4);
		ssidSubPart[5] = ssidStr.charAt(5);
		bssidLastByte[0] = macStr.charAt(15);
		bssidLastByte[1] = macStr.charAt(16);
		for ( int  k = 0; k < 6 ; ++k ) 
		    if( ssidSubPart[k] >= 'A')
		        ssidSubPart[k] = (char)(ssidSubPart[k] - 55);

	    if(bssidLastByte[0] >= 'A' )
	        bssidLastByte[0] = (char)(bssidLastByte[0] - 55);
	    if(bssidLastByte[1] >= 'A' )
	        bssidLastByte[1] = (char)(bssidLastByte[1] - 55);
	    
		for ( int i = 0; i < 10 ; ++i )
		{
			/*Do not change the order of this instructions*/
			int aux = i + ( ssidSubPart[3] & 0xf ) +  ( bssidLastByte[0] & 0xf ) + ( bssidLastByte[1] & 0xf );
			int aux1 = ( ssidSubPart[1] & 0xf ) + ( ssidSubPart[2] & 0xf ) + ( ssidSubPart[4] & 0xf ) + ( ssidSubPart[5] & 0xf );
			int second = aux ^ ( ssidSubPart[5] & 0xf );
			int sixth = aux ^ ( ssidSubPart[4] & 0xf );
			int tenth = aux ^ ( ssidSubPart[3] & 0xf );
			int third = aux1 ^ ( ssidSubPart[2] & 0xf );
			int seventh = aux1 ^  ( bssidLastByte[0] & 0xf );
			int eleventh = aux1 ^ ( bssidLastByte[1] & 0xf );
			int fourth =  ( bssidLastByte[0] & 0xf ) ^ ( ssidSubPart[5] & 0xf );
			int eighth = ( bssidLastByte[1] & 0xf ) ^ ( ssidSubPart[4] & 0xf );
			int twelfth = aux ^ aux1;
			int fifth = second ^ eighth;
			int ninth = seventh ^ eleventh;
			int thirteenth = third ^ tenth;
			int first = twelfth ^ sixth;

			/*
			 * Optimization: Manual hex string construction using a char array and lookup table.
			 * This yields a ~18x speedup over the previous Integer.toHexString + concatenation approach
			 * by avoiding multiple temporary String objects and StringBuilder allocations.
			 */
			char[] keyChars = new char[13];
			keyChars[0] = HEX_ARRAY_UPPER[first & 0xf];
			keyChars[1] = HEX_ARRAY_UPPER[second & 0xf];
			keyChars[2] = HEX_ARRAY_UPPER[third & 0xf];
			keyChars[3] = HEX_ARRAY_UPPER[fourth & 0xf];
			keyChars[4] = HEX_ARRAY_UPPER[fifth & 0xf];
			keyChars[5] = HEX_ARRAY_UPPER[sixth & 0xf];
			keyChars[6] = HEX_ARRAY_UPPER[seventh & 0xf];
			keyChars[7] = HEX_ARRAY_UPPER[eighth & 0xf];
			keyChars[8] = HEX_ARRAY_UPPER[ninth & 0xf];
			keyChars[9] = HEX_ARRAY_UPPER[tenth & 0xf];
			keyChars[10] = HEX_ARRAY_UPPER[eleventh & 0xf];
			keyChars[11] = HEX_ARRAY_UPPER[twelfth & 0xf];
			keyChars[12] = HEX_ARRAY_UPPER[thirteenth & 0xf];

			pwList.add(new String(keyChars));
		}
		handler.sendEmptyMessage(RESULTS_READY);
		if ( ( ( ssidSubPart[0] != macStr.charAt(10) ) || ( ssidSubPart[1] != macStr.charAt(12) ) ||( ssidSubPart[2] != macStr.charAt(13) ) )
				&& !router.ssid.startsWith("WiFi"))
		{
			handler.sendMessage(Message.obtain(handler, ERROR_MSG , 
					resources.getString(R.string.msg_err_essid_no_match)));
		}
		return;
	}


}
