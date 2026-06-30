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

	
	static final byte[] HEX_CHAR_TABLE = {
		(byte)'0', (byte)'1', (byte)'2', (byte)'3',
		(byte)'4', (byte)'5', (byte)'6', (byte)'7',
		(byte)'8', (byte)'9', (byte)'a', (byte)'b',
		(byte)'c', (byte)'d', (byte)'e', (byte)'f'
	};    

	static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();
	static final char[] HEX_CHARS_LOWER = "0123456789abcdef".toCharArray();

	/**
	 * Optimized hex string generation.
	 * Avoids charset decoding and reduces object allocations by using a char array lookup.
	 *
	 * @param raw the byte array to convert
	 * @param byteLen number of bytes to convert (results in byteLen * 2 characters)
	 * @param upperCase whether to use uppercase hex characters
	 * @return the hex string
	 */
	public static String getHexString(byte[] raw, int byteLen, boolean upperCase) {
		char[] lookup = upperCase ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		char[] hexChars = new char[byteLen * 2];
		for (int j = 0; j < byteLen; j++) {
			int v = raw[j] & 0xFF;
			hexChars[j * 2] = lookup[v >>> 4];
			hexChars[j * 2 + 1] = lookup[v & 0x0F];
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
			hexChars[j * 2] = HEX_CHARS_LOWER[v >>> 4];
			hexChars[j * 2 + 1] = HEX_CHARS_LOWER[v & 0x0F];
		}
		return new String(hexChars);
	}

	public static String getHexString(short raw) {  
		int v = raw & 0xFF;
		char[] hexChars = new char[2];
		hexChars[0] = HEX_CHARS_LOWER[v >>> 4];
		hexChars[1] = HEX_CHARS_LOWER[v & 0x0F];
		return new String(hexChars);
	} 
}
