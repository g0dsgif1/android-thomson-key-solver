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

	static final char[] HEX_CHARS_LOWER = "0123456789abcdef".toCharArray();
	static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		byte[] hex = new byte[2 * raw.length];
		int index = 0;

		for (byte b : raw) {
			int v = b & 0xFF;
			hex[index++] = HEX_CHAR_TABLE[v >>> 4];
			hex[index++] = HEX_CHAR_TABLE[v & 0xF];
		}
		return new String(hex, "ASCII");
	}

	/**
	 * Optimized version to get a hex string from a byte array.
	 * @param raw the byte array to convert
	 * @param hexLen the desired length of the hex string (number of hex characters)
	 * @param upperCase whether to return uppercase hex string
	 * @return the hex string
	 */
	public static String getHexString(byte[] raw, int hexLen, boolean upperCase) {
		char[] hexChars = upperCase ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		char[] hex = new char[hexLen];
		int byteLen = (hexLen + 1) / 2;
		for (int i = 0; i < byteLen; i++) {
			int v = raw[i] & 0xFF;
			if (i * 2 < hexLen) {
				hex[i * 2] = hexChars[v >>> 4];
			}
			if (i * 2 + 1 < hexLen) {
				hex[i * 2 + 1] = hexChars[v & 0xF];
			}
		}
		return new String(hex);
	}

	public static String getHexString(short[] raw) 
	throws UnsupportedEncodingException 
	{
		byte[] hex = new byte[2 * raw.length];
		int index = 0;
		
		for (short b : raw) {
			int v = b & 0xFF;
			hex[index++] = HEX_CHAR_TABLE[v >>> 4];
			hex[index++] = HEX_CHAR_TABLE[v & 0xF];
		}
		return new String(hex, "ASCII");
	}

	/**
	 * Optimized version to get a hex string from a short array.
	 * @param raw the short array to convert
	 * @param hexLen the desired length of the hex string (number of hex characters)
	 * @param upperCase whether to return uppercase hex string
	 * @return the hex string
	 */
	public static String getHexString(short[] raw, int hexLen, boolean upperCase) {
		char[] hexChars = upperCase ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		char[] hex = new char[hexLen];
		int shortLen = (hexLen + 1) / 2;
		for (int i = 0; i < shortLen; i++) {
			int v = raw[i] & 0xFF;
			if (i * 2 < hexLen) {
				hex[i * 2] = hexChars[v >>> 4];
			}
			if (i * 2 + 1 < hexLen) {
				hex[i * 2 + 1] = hexChars[v & 0xF];
			}
		}
		return new String(hex);
	}

	public static String getHexString(short raw) {  
		byte[] hex = new byte[2];
		int v = raw & 0xFF;
		hex[0] = HEX_CHAR_TABLE[v >>> 4];
		hex[1] = HEX_CHAR_TABLE[v & 0xF];
		try {
			return new String(hex, "ASCII");
		} catch (UnsupportedEncodingException e) {}
		return "";
	} 
}