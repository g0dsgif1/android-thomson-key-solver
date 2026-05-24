package org.exobel.routerkeygen;

import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	private static final String[] DIGITS = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};

	static public String dectoString( int mac){
		if (mac <= 0) return "";
		StringBuilder sb = new StringBuilder();
		while ( mac > 0 ){
			sb.append(DIGITS[mac % 10]);
			mac /= 10;
		}
		return sb.reverse().toString();
	}

	static final char[] HEX_CHAR_TABLE = {
		'0', '1', '2', '3',
		'4', '5', '6', '7',
		'8', '9', 'a', 'b',
		'c', 'd', 'e', 'f'
	};    

	static final char[] HEX_CHAR_TABLE_UPPER = {
		'0', '1', '2', '3',
		'4', '5', '6', '7',
		'8', '9', 'A', 'B',
		'C', 'D', 'E', 'F'
	};

	/**
	 * Returns a hex string representation of the byte array.
	 * Optimized to use char array directly and avoid charset decoding.
	 */
	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		char[] hex = new char[2 * raw.length];
		int index = 0;

		for (byte b : raw) {
			int v = b & 0xFF;
			hex[index++] = HEX_CHAR_TABLE[v >>> 4];
			hex[index++] = HEX_CHAR_TABLE[v & 0xF];
		}
		return new String(hex);
	}

	/**
	 * Returns a hex string representation of the first N characters of the byte array.
	 * @param raw the byte array
	 * @param numChars number of hex characters to produce (each byte is 2 chars)
	 * @param upperCase whether to use uppercase hex characters
	 */
	public static String getHexString(byte[] raw, int numChars, boolean upperCase)
	{
		char[] hex = new char[numChars];
		char[] table = upperCase ? HEX_CHAR_TABLE_UPPER : HEX_CHAR_TABLE;
		for (int i = 0; i < numChars; i++) {
			int byteIdx = i / 2;
			int v = raw[byteIdx] & 0xFF;
			if (i % 2 == 0) {
				hex[i] = table[v >>> 4];
			} else {
				hex[i] = table[v & 0xF];
			}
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
			hex[index++] = HEX_CHAR_TABLE[v >>> 4];
			hex[index++] = HEX_CHAR_TABLE[v & 0xF];
		}
		return new String(hex);
	}

	public static String getHexString(short raw) {  
		char[] hex = new char[2];
		int v = raw & 0xFF;
		hex[0] = HEX_CHAR_TABLE[v >>> 4];
		hex[1] = HEX_CHAR_TABLE[v & 0xF];
		return new String(hex);
	} 
}