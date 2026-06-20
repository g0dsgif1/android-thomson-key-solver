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

	
	private static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();
	private static final char[] HEX_CHARS_LOWER = "0123456789abcdef".toCharArray();

	/**
	 * Optimized hex string generation.
	 * @param raw the byte array to convert
	 * @param len the number of hex characters to generate
	 * @param upperCase whether to use upper case characters
	 * @return the hex string
	 */
	public static String getHexString(byte[] raw, int len, boolean upperCase) {
		char[] hexChars = new char[len];
		char[] table = upperCase ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		for (int j = 0; j < len / 2; j++) {
			int v = raw[j] & 0xFF;
			hexChars[j * 2] = table[v >>> 4];
			hexChars[j * 2 + 1] = table[v & 0xF];
		}
		if (len % 2 == 1) {
			int v = raw[len / 2] & 0xFF;
			hexChars[len - 1] = table[v >>> 4];
		}
		return new String(hexChars);
	}

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		return getHexString(raw, 2 * raw.length, false);
	}

	public static String getHexString(short[] raw) 
	throws UnsupportedEncodingException 
	{
		char[] hexChars = new char[2 * raw.length];
		for (int j = 0; j < raw.length; j++) {
			int v = raw[j] & 0xFF;
			hexChars[j * 2] = HEX_CHARS_LOWER[v >>> 4];
			hexChars[j * 2 + 1] = HEX_CHARS_LOWER[v & 0xF];
		}
		return new String(hexChars);
	}

	public static String getHexString(short raw) {  
		char[] hexChars = new char[2];
		int v = raw & 0xFF;
		hexChars[0] = HEX_CHARS_LOWER[v >>> 4];
		hexChars[1] = HEX_CHARS_LOWER[v & 0xF];
		return new String(hexChars);
	} 
}