package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	static public String dectoString( int mac){
		if (mac <= 0)
			return "";
		StringBuilder ret = new StringBuilder();
		while ( mac > 0 ){
			switch (mac %10){
				case 0: ret.insert(0, "Zero");
						break;
				case 1: ret.insert(0, "One");
						break;
				case 2: ret.insert(0, "Two");
						break;
				case 3: ret.insert(0, "Three");
						break;
				case 4: ret.insert(0, "Four");
						break;
				case 5: ret.insert(0, "Five") ;
						break;
				case 6: ret.insert(0, "Six");
						break;	
				case 7: ret.insert(0, "Seven");
						break;
				case 8: ret.insert(0, "Eight");
						break;	
				case 9: ret.insert(0, "Nine");
						break;		
			}
			mac /=10;
		}
		return ret.toString();
	}

	private static final char[] HEX_ARRAY_UPPER = "0123456789ABCDEF".toCharArray();
	private static final char[] HEX_ARRAY_LOWER = "0123456789abcdef".toCharArray();

	public static String getHexString(byte[] raw, boolean upper) {
		return getHexString(raw, raw.length * 2, upper);
	}

	public static String getHexString(byte[] raw, int len, boolean upper) {
		char[] hexChars = new char[len];
		char[] lookup = upper ? HEX_ARRAY_UPPER : HEX_ARRAY_LOWER;
		for (int j = 0; j < len / 2; j++) {
			int v = raw[j] & 0xFF;
			hexChars[j * 2] = lookup[v >>> 4];
			hexChars[j * 2 + 1] = lookup[v & 0xF];
		}
		return new String(hexChars);
	}
	
	static final byte[] HEX_CHAR_TABLE = {
		(byte)'0', (byte)'1', (byte)'2', (byte)'3',
		(byte)'4', (byte)'5', (byte)'6', (byte)'7',
		(byte)'8', (byte)'9', (byte)'a', (byte)'b',
		(byte)'c', (byte)'d', (byte)'e', (byte)'f'
	};    

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		return getHexString(raw, false);
	}
	public static String getHexString(short[] raw) 
	throws UnsupportedEncodingException 
	{
		char[] hexChars = new char[raw.length * 2];
		for (int j = 0; j < raw.length; j++) {
			int v = raw[j] & 0xFF;
			hexChars[j * 2] = HEX_ARRAY_LOWER[v >>> 4];
			hexChars[j * 2 + 1] = HEX_ARRAY_LOWER[v & 0xF];
		}
		return new String(hexChars);
	}
	public static String getHexString(short raw) {  
		char[] hexChars = new char[2];
		int v = raw & 0xFF;
		hexChars[0] = HEX_ARRAY_LOWER[v >>> 4];
		hexChars[1] = HEX_ARRAY_LOWER[v & 0xF];
		return new String(hexChars);
	} 
}