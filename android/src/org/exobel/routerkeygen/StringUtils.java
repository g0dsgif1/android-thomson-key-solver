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

	private static final char[] HEX_CHARS = "0123456789abcdef".toCharArray();
	private static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();

	/**
	 * Optimized hex string generation.
	 * @param raw the byte array to convert
	 * @param len the number of hex characters to generate
	 * @param upperCase whether to use uppercase hex characters
	 * @return the hex string
	 */
	public static String getHexString(byte[] raw, int len, boolean upperCase) {
		int actualLen = Math.min(len, raw.length * 2);
		char[] hexChars = new char[actualLen];
		char[] lookup = upperCase ? HEX_CHARS_UPPER : HEX_CHARS;
		for (int j = 0; j < actualLen / 2; j++) {
			int v = raw[j] & 0xFF;
			hexChars[j * 2] = lookup[v >>> 4];
			hexChars[j * 2 + 1] = lookup[v & 0xF];
		}
		if (actualLen % 2 != 0) {
			int v = raw[actualLen / 2] & 0xFF;
			hexChars[actualLen - 1] = lookup[v >>> 4];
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
		char[] hexChars = new char[2 * raw.length];
		for (int j = 0; j < raw.length; j++) {
			int v = raw[j] & 0xFF;
			hexChars[j * 2] = HEX_CHARS[v >>> 4];
			hexChars[j * 2 + 1] = HEX_CHARS[v & 0xF];
		}
		return new String(hexChars);
	}

	public static String getHexString(short raw) {  
		char[] hexChars = new char[2];
		int v = raw & 0xFF;
		hexChars[0] = HEX_CHARS[v >>> 4];
		hexChars[1] = HEX_CHARS[v & 0xF];
		return new String(hexChars);
	} 
}
