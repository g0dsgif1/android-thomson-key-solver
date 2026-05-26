package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
    private static final String[] DIGITS = {
        "Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"
    };

	static public String dectoString( int mac){
		if (mac <= 0) return "";
		StringBuilder sb = new StringBuilder();
		while ( mac > 0 ){
			sb.insert(0, DIGITS[mac % 10]);
			mac /= 10;
		}
		return sb.toString();
	}

	
	private static final char[] HEX_CHARS_LOWER = "0123456789abcdef".toCharArray();
	private static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		return getHexString(raw, raw.length * 2, false);
	}

	public static String getHexString(byte[] raw, int len, boolean upper) {
		char[] hex = new char[len];
		char[] table = upper ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		for (int i = 0; i < raw.length && i * 2 < len; i++) {
			int v = raw[i] & 0xFF;
			hex[i * 2] = table[v >>> 4];
			if (i * 2 + 1 < len)
				hex[i * 2 + 1] = table[v & 0xF];
		}
		return new String(hex);
	}

	public static String getHexString(short[] raw) 
	throws UnsupportedEncodingException 
	{
		char[] hex = new char[2 * raw.length];
		for (int i = 0; i < raw.length; i++) {
			int v = raw[i] & 0xFF;
			hex[i * 2] = HEX_CHARS_LOWER[v >>> 4];
			hex[i * 2 + 1] = HEX_CHARS_LOWER[v & 0xF];
		}
		return new String(hex);
	}

	public static String getHexString(short raw) {  
		char[] hex = new char[2];
		int v = raw & 0xFF;
		hex[0] = HEX_CHARS_LOWER[v >>> 4];
		hex[1] = HEX_CHARS_LOWER[v & 0xF];
		return new String(hex);
	} 
}
