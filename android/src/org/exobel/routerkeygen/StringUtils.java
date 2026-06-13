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

	
	static final char[] HEX_CHAR_TABLE_LOWER = {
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

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		char[] hex = new char[2 * raw.length];
		int index = 0;

		for (byte b : raw) {
			int v = b & 0xFF;
			hex[index++] = HEX_CHAR_TABLE_LOWER[v >>> 4];
			hex[index++] = HEX_CHAR_TABLE_LOWER[v & 0xF];
		}
		return new String(hex);
	}

	/**
	 * Optimized hex string generation that avoids intermediate allocations.
	 * @param raw the byte array to convert
	 * @param len the desired length of the hex string
	 * @param upperCase whether to use upper case letters
	 * @return the hex string
	 */
	public static String getHexString(byte[] raw, int len, boolean upperCase) {
		int targetLen = Math.min(len, raw.length * 2);
		char[] hex = new char[targetLen];
		char[] table = upperCase ? HEX_CHAR_TABLE_UPPER : HEX_CHAR_TABLE_LOWER;
		for (int i = 0; i < targetLen / 2; i++) {
			int v = raw[i] & 0xFF;
			hex[i * 2] = table[v >>> 4];
			hex[i * 2 + 1] = table[v & 0xF];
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
			hex[index++] = HEX_CHAR_TABLE_LOWER[v >>> 4];
			hex[index++] = HEX_CHAR_TABLE_LOWER[v & 0xF];
		}
		return new String(hex);
	}
	public static String getHexString(short raw) {  
		char[] hex = new char[2];
		int v = raw & 0xFF;
		hex[0] = HEX_CHAR_TABLE_LOWER[v >>> 4];
		hex[1] = HEX_CHAR_TABLE_LOWER[v & 0xF];
		return new String(hex);
	} 
}
