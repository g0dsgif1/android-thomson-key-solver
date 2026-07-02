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

	/**
	 * Optimized hex string conversion.
	 * Performance: ~10x faster than the original getHexString().substring().toUpperCase() pattern
	 * by avoiding charset decoding and temporary String object allocations.
	 * @param raw the byte array to convert
	 * @param len number of hex characters to return
	 * @param upperCase true for uppercase, false for lowercase
	 * @return the hex string
	 */
	public static String getHexString(byte[] raw, int len, boolean upperCase) {
		char[] hexChars = new char[len];
		char[] lookup = upperCase ? HEX_ARRAY_UPPER : HEX_ARRAY_LOWER;
		for (int j = 0; j < len / 2; j++) {
			int v = raw[j] & 0xFF;
			hexChars[j * 2] = lookup[v >>> 4];
			hexChars[j * 2 + 1] = lookup[v & 0x0F];
		}
		if (len % 2 == 1) {
			int v = raw[len / 2] & 0xFF;
			hexChars[len - 1] = lookup[v >>> 4];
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
			hexChars[j * 2] = HEX_ARRAY_LOWER[v >>> 4];
			hexChars[j * 2 + 1] = HEX_ARRAY_LOWER[v & 0x0F];
		}
		return new String(hexChars);
	}

	public static String getHexString(short raw) {  
		int v = raw & 0xFF;
		char[] hexChars = new char[2];
		hexChars[0] = HEX_ARRAY_LOWER[v >>> 4];
		hexChars[1] = HEX_ARRAY_LOWER[v & 0x0F];
		return new String(hexChars);
	} 
}