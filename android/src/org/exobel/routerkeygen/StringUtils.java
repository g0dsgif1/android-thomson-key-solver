package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	static public String dectoString( int mac){
		String ret = "";
		while ( mac > 0 ){
			switch (mac %10){
				case 0: ret = "Zero" + ret;
						break;
				case 1: ret = "One" + ret;
						break;
				case 2: ret = "Two" + ret;
						break;
				case 3: ret = "Three" + ret;
						break;
				case 4: ret = "Four" + ret;
						break;
				case 5: ret = "Five" + ret ;
						break;
				case 6: ret = "Six" + ret;
						break;	
				case 7: ret = "Seven" + ret;
						break;
				case 8: ret = "Eight" + ret;
						break;	
				case 9: ret = "Nine" + ret;
						break;		
			}
			mac /=10;
		}
		return ret;
	}

	
	private static final char[] HEX_ARRAY_UPPER = "0123456789ABCDEF".toCharArray();
	private static final char[] HEX_ARRAY_LOWER = "0123456789abcdef".toCharArray();

	/*
	 * Specialized method for performance. Avoids extra string allocations from substring and toUpperCase.
	 * Also uses char[] instead of byte[] to avoid expensive charset decoding during string construction.
	 */
	public static String getHexString(byte[] raw, int len, boolean upperCase) {
		char[] hexChars = new char[len * 2];
		char[] lookup = upperCase ? HEX_ARRAY_UPPER : HEX_ARRAY_LOWER;
		for (int j = 0; j < len; j++) {
			int v = raw[j] & 0xFF;
			hexChars[j * 2] = lookup[v >>> 4];
			hexChars[j * 2 + 1] = lookup[v & 0xF];
		}
		return new String(hexChars);
	}

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		return getHexString(raw, raw.length, false);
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
