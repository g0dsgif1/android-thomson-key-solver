package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
    private static final String[] STRING_TABLE = { "Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine" };
	static public String dectoString( int mac){
		if (mac <= 0)
			return "";
		StringBuilder sb = new StringBuilder();
		dectoStringRecursive(mac, sb);
		return sb.toString();
	}

	private static void dectoStringRecursive(int mac, StringBuilder sb) {
		if (mac == 0)
			return;
		dectoStringRecursive(mac / 10, sb);
		sb.append(STRING_TABLE[mac % 10]);
	}

	
	private static final char[] HEX_CHAR_TABLE = {
		'0', '1', '2', '3',
		'4', '5', '6', '7',
		'8', '9', 'a', 'b',
		'c', 'd', 'e', 'f'
	};    

	private static final char[] HEX_CHAR_TABLE_UPPER = {
		'0', '1', '2', '3',
		'4', '5', '6', '7',
		'8', '9', 'A', 'B',
		'C', 'D', 'E', 'F'
	};

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		char[] hex = new char[2 * raw.length];
		for (int i = 0; i < raw.length; i++) {
			int v = raw[i] & 0xFF;
			hex[i * 2] = HEX_CHAR_TABLE[v >>> 4];
			hex[i * 2 + 1] = HEX_CHAR_TABLE[v & 0xF];
		}
		return new String(hex);
	}

	public static String getHexString(byte[] raw, int bytesToConvert, boolean upperCase) {
        char[] hexTable = upperCase ? HEX_CHAR_TABLE_UPPER : HEX_CHAR_TABLE;
		char[] hex = new char[2 * bytesToConvert];
		for (int i = 0; i < bytesToConvert; i++) {
			int v = raw[i] & 0xFF;
			hex[i * 2] = hexTable[v >>> 4];
			hex[i * 2 + 1] = hexTable[v & 0xF];
		}
		return new String(hex);
	}

	public static String getHexString(short[] raw) 
	throws UnsupportedEncodingException 
	{
		char[] hex = new char[2 * raw.length];
		for (int i = 0; i < raw.length; i++) {
			int v = raw[i] & 0xFF;
			hex[i * 2] = HEX_CHAR_TABLE[v >>> 4];
			hex[i * 2 + 1] = HEX_CHAR_TABLE[v & 0xF];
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