package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	private static final String[] DIGITS = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};

	static public String dectoString( int mac){
		if (mac <= 0)
			return "";
		StringBuilder ret = new StringBuilder();
		while ( mac > 0 ){
			ret.insert(0, DIGITS[mac % 10]);
			mac /=10;
		}
		return ret.toString();
	}

	private static final char[] HEX_CHARS_LOWER = "0123456789abcdef".toCharArray();
	private static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		return getHexString(raw, raw.length * 2, false);
	}

	public static String getHexString(byte[] raw, boolean uppercase)
		throws UnsupportedEncodingException
	{
		return getHexString(raw, raw.length * 2, uppercase);
	}

	public static String getHexString(byte[] raw, int len, boolean uppercase)
		throws UnsupportedEncodingException
	{
		char[] hexChars = uppercase ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		char[] hex = new char[len];
		int byteCount = Math.min(raw.length, (len + 1) / 2);
		for (int j = 0; j < byteCount; j++) {
			int v = raw[j] & 0xFF;
			if (j * 2 < len)
				hex[j * 2] = hexChars[v >>> 4];
			if (j * 2 + 1 < len)
				hex[j * 2 + 1] = hexChars[v & 0xF];
		}
		return new String(hex);
	}

	public static String getHexString(short[] raw) 
	throws UnsupportedEncodingException 
	{
		char[] hex = new char[2 * raw.length];
		int index = 0;
		
		for (short b : raw) {
			int v = b & 0xFF;
			hex[index++] = HEX_CHARS_LOWER[v >>> 4];
			hex[index++] = HEX_CHARS_LOWER[v & 0xF];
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
