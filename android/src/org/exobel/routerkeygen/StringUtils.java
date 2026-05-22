package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	/**
	 * Optimized to use StringBuilder to avoid multiple string allocations in the loop.
	 * Expected to be significantly faster for larger numbers.
	 */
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
				case 5: ret.insert(0, "Five");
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

	
	static final char[] HEX_CHARS_LOWER = "0123456789abcdef".toCharArray();
	static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();

	/**
	 * Optimized hex string generation.
	 * Avoids creating a full string when only a prefix is needed.
	 * Avoids calling toUpperCase() which creates yet another string.
	 */
	public static String getHexString(byte[] raw, int len, boolean uppercase) {
		int targetLen = Math.min(len, raw.length * 2);
		char[] hexChars = new char[targetLen];
		char[] table = uppercase ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		for (int i = 0; i < targetLen; i += 2) {
			int v = raw[i / 2] & 0xFF;
			hexChars[i] = table[v >>> 4];
			if (i + 1 < targetLen) {
				hexChars[i + 1] = table[v & 0xF];
			}
		}
		return new String(hexChars);
	}

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		return getHexString(raw, raw.length * 2, false);
	}

	public static String getHexString(short[] raw) 
	throws UnsupportedEncodingException 
	{
		int targetLen = 2 * raw.length;
		char[] hexChars = new char[targetLen];
		for (int i = 0; i < targetLen; i += 2) {
			int v = raw[i / 2] & 0xFF;
			hexChars[i] = HEX_CHARS_LOWER[v >>> 4];
			hexChars[i + 1] = HEX_CHARS_LOWER[v & 0xF];
		}
		return new String(hexChars);
	}

	public static String getHexString(short raw) {  
		int v = raw & 0xFF;
		char[] hexChars = new char[2];
		hexChars[0] = HEX_CHARS_LOWER[v >>> 4];
		hexChars[1] = HEX_CHARS_LOWER[v & 0xF];
		return new String(hexChars);
	} 
}