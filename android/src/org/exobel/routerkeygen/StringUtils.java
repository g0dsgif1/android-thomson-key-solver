package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	private static final String[] DIGIT_NAMES = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};

	/**
	 * Converts an integer to a string by replacing each digit with its name.
	 * Optimized to use a lookup table and StringBuilder to avoid multiple string allocations.
	 */
	static public String dectoString( int mac){
		if ( mac <= 0 )
			return "";
		String[] parts = new String[10];
		int i = 0;
		while ( mac > 0 ){
			parts[i++] = DIGIT_NAMES[mac % 10];
			mac /=10;
		}
		StringBuilder sb = new StringBuilder();
		for (int j = i - 1; j >= 0; j--) {
			sb.append(parts[j]);
		}
		return sb.toString();
	}

	private static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

	/**
	 * Converts a byte array to a hex string.
	 * Optimized to use char array and String constructor, avoiding byte-to-string conversion with encoding.
	 */
	public static String getHexString(byte[] raw) 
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
	 * Converts a short array to a hex string.
	 * Optimized to use char array and String constructor.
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
	 * Converts a single short to a hex string.
	 * Optimized to avoid unnecessary allocations and encoding overhead.
	 */
	public static String getHexString(short raw) {  
		char[] hex = new char[2];
		int v = raw & 0xFF;
		hex[0] = HEX_CHARS[v >>> 4];
		hex[1] = HEX_CHARS[v & 0xF];
		return new String(hex);
	} 
}
