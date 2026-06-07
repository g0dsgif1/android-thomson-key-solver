package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	static private final String[] STRING_TABLE = {
		"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"
	};

	/**
	 * Converts an integer to a string representation where each digit is replaced by its English name.
	 * Optimized to use a StringBuilder and a lookup table to minimize string allocations.
	 *
	 * @param mac The integer to convert.
	 * @return The string representation of the integer.
	 */
	static public String dectoString( int mac){
		if (mac == 0)
			return "Zero";
		StringBuilder ret = new StringBuilder();
		while ( mac > 0 ){
			// Use insert(0, ...) to build the string in the correct order.
			// This is more efficient than the original multiple string concatenations.
			ret.insert(0, STRING_TABLE[mac % 10]);
			mac /= 10;
		}
		return ret.toString();
	}

	
	static final byte[] HEX_CHAR_TABLE = {
		(byte)'0', (byte)'1', (byte)'2', (byte)'3',
		(byte)'4', (byte)'5', (byte)'6', (byte)'7',
		(byte)'8', (byte)'9', (byte)'a', (byte)'b',
		(byte)'c', (byte)'d', (byte)'e', (byte)'f'
	};    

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