package org.exobel.routerkeygen;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Message;

public class AliceKeygen extends KeygenThread {

	public AliceKeygen(Handler h, Resources res) {
		super(h, res);
		// TODO Auto-generated constructor stub
	}

	final private String preInitCharset =
			 "0123456789abcdefghijklmnopqrstuvwxyz0123456789abcdefghijklmnopqrstuvwxyz0123456789abcdefghijklmnopqrstuvwxyz0123456789abcdefghijklmnopqrstuvwxyz0123456789abcdefghijklmnopqrstuvwxyz0123456789abcdefghijklmnopqrstuvwxyz0123456789abcdefghijklmnopqrstuvWxyz0123";
	 
	 private byte specialSeq[/*32*/]= {
		0x64, (byte) 0xC6, (byte) 0xDD, (byte) 0xE3, 
		(byte) 0xE5, 0x79, (byte) 0xB6, (byte) 0xD9, 
		(byte) 0x86, (byte) 0x96, (byte) 0x8D, 0x34, 
		0x45, (byte) 0xD2, 0x3B, 0x15, 
		(byte) 0xCA, (byte) 0xAF, 0x12, (byte) 0x84, 
		0x02, (byte) 0xAC, 0x56, 0x00, 
		0x05, (byte) 0xCE, 0x20, 0x75, 
		(byte) 0x91, 0x3F, (byte) 0xDC, (byte) 0xE8};
	
	
	public void run() {

		if ( router == null)
			return;
		if ( router.supportedAlice == null )
		{
			handler.sendMessage(Message.obtain(handler, ERROR_MSG , 
					resources.getString(R.string.msg_erralicenotsupported)));
			return;
		}
		if ( router.supportedAlice.isEmpty() )
		{
			handler.sendMessage(Message.obtain(handler, ERROR_MSG , 
					resources.getString(R.string.msg_erralicenotsupported)));
			return;
		}
		
		try {
			md = MessageDigest.getInstance("SHA256");
		} catch (NoSuchAlgorithmException e1) {
			handler.sendMessage(Message.obtain(handler, ERROR_MSG , 
					resources.getString(R.string.msg_nosha256)));
			return;
		}

		// Performance Optimization: Cache common router getters and parse numeric SSID once
		final String macStr = router.getMac();
		final String ssidSubpart = router.getSSIDsubpart();
		final int baseSsid = Integer.parseInt(ssidSubpart);

		/*For post AGPF 4.5.0sx*/
		// Performance Optimization: This search is invariant across the supportedAlice loop, so we move it outside.
		// It previously performed redundant string concatenations and conversions inside the main loop.
		String macEth = macStr.substring(0,6);
		int extraNumber = 0;
		final char targetChar = macEth.charAt(5);
		boolean found = false;
		while ( extraNumber <= 9 )
		{
			String calc = Integer.toHexString(extraNumber * 100000000 + baseSsid).toUpperCase();
			if ( targetChar == calc.charAt(0))
			{
				macEth += calc.substring(1);
				found = true;
				break;
			}
			extraNumber++;
		}
		if ( !found )
		{
			handler.sendEmptyMessage(RESULTS_READY);
			return;
		}

		final byte[] macEthBytes = new byte[6];
		for (int i = 0; i < 12; i += 2)
			macEthBytes[i / 2] = (byte) ((Character.digit(macEth.charAt(i), 16) << 4)
					+ Character.digit(macEth.charAt(i + 1), 16));

		// Performance Optimization: Reuse StringBuilders and byte arrays to minimize object allocations in the loop
		final StringBuilder serialStrBuilder = new StringBuilder();
		final StringBuilder keyBuilder = new StringBuilder();
		final byte [] mac = new byte[6];
		for ( int j = 0 ; j <router.supportedAlice.size() ; ++j )
		{/*For pre AGPF 4.5.0sx*/
			serialStrBuilder.setLength(0);
			serialStrBuilder.append(router.supportedAlice.get(j).serial);
			serialStrBuilder.append('X');
			int Q = router.supportedAlice.get(j).magic[0];
			int k = router.supportedAlice.get(j).magic[1] ;
			int serial = ( baseSsid - Q ) / k;
			String tmp = Integer.toString(serial);
			for (int i = 0; i < 7 - tmp.length(); i++){
				serialStrBuilder.append('0');
			}
			serialStrBuilder.append(tmp);
			String serialStr = serialStrBuilder.toString();
			
			byte [] hash;		
			
			if (  macStr.length() == 12 ) {
					
				
				for (int i = 0; i < 12; i += 2)
					mac[i / 2] = (byte) ((Character.digit(macStr.charAt(i), 16) << 4)
							+ Character.digit(macStr.charAt(i + 1), 16));
	
				md.reset();
				md.update(specialSeq);
				try {
					md.update(serialStr.getBytes("ASCII"));
				} catch (UnsupportedEncodingException e) {
					e.printStackTrace();
				}
				md.update(mac);
				hash = md.digest();
				for ( int i = 0 ; i < 24 ; ++i )
				{
					keyBuilder.append(preInitCharset.charAt(hash[i] & 0xFF));
				}
				String key = keyBuilder.toString();
				if ( !pwList.contains(key)  ) 
					pwList.add(key);
			}
			
			/*For post AGPF 4.5.0sx*/
			md.reset();
			md.update(specialSeq);
			try {
				md.update(serialStr.getBytes("ASCII"));
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			}
			md.update(macEthBytes);
			keyBuilder.setLength(0);
			hash = md.digest();
			for ( int i = 0 ; i < 24 ; ++i )
				keyBuilder.append(preInitCharset.charAt(hash[i] & 0xFF));
			String key = keyBuilder.toString();
			if ( !pwList.contains(key)  ) 
				pwList.add(key);
		}
		handler.sendEmptyMessage(RESULTS_READY);
		return;
	}
}
