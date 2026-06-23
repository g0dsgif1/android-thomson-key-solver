package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	private static final String[] STRING_TABLE = {
		"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"
	};

	/**
	 * Converts an integer to a string representation of its digits in words.
	 * Optimized with StringBuilder and a lookup table to avoid multiple string allocations.
	 * @param mac The integer to convert.
	 * @return A string representation of the digits in words.
	 */
	static public String dectoString( int mac){
		if (mac <= 0) {
			return "";
		}
		StringBuilder sb = new StringBuilder();
		dectoStringRecursive(mac, sb);
		return sb.toString();
	}

	private static void dectoStringRecursive(int mac, StringBuilder sb) {
		if (mac == 0) {
			return;
		}
		dectoStringRecursive(mac / 10, sb);
		sb.append(STRING_TABLE[mac % 10]);
	}

	private static final char[] HEX_CHARS = "0123456789abcdef".toCharArray();
	private static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();

	/**
	 * Converts a byte array to a hex string.
	 * Optimized by using a char array and avoiding charset decoding.
	 */
	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		return getHexString(raw, raw.length, false);
	}

	/**
	 * Converts a byte array to a hex string with a specified length and casing.
	 * This avoids unnecessary substring and toUpperCase calls.
	 */
	public static String getHexString(byte[] raw, int len, boolean upperCase) {
		char[] hexChars = upperCase ? HEX_CHARS_UPPER : HEX_CHARS;
		char[] hex = new char[2 * len];
		for (int i = 0; i < len; i++) {
			int v = raw[i] & 0xFF;
			hex[i * 2] = hexChars[v >>> 4];
			hex[i * 2 + 1] = hexChars[v & 0xF];
		}
		return new String(hex);
	}

	/**
	 * Converts a short array to a hex string.
	 */
	public static String getHexString(short[] raw) 
	throws UnsupportedEncodingException 
	{
		char[] hex = new char[2 * raw.length];
		for (int i = 0; i < raw.length; i++) {
			int v = raw[i] & 0xFF;
			hex[i * 2] = HEX_CHARS[v >>> 4];
			hex[i * 2 + 1] = HEX_CHARS[v & 0xF];
		}
		return new String(hex);
	}

	/**
	 * Converts a short to its hex string representation.
	 */
	public static String getHexString(short raw) {  
		char[] hex = new char[2];
		int v = raw & 0xFF;
		hex[0] = HEX_CHARS[v >>> 4];
		hex[1] = HEX_CHARS[v & 0xF];
		return new String(hex);
	} 
}
