package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	static public String dectoString( int mac){
		if (mac <= 0) {
			return "";
		}
		StringBuilder sb = new StringBuilder();
		while ( mac > 0 ){
			switch (mac %10){
				case 0: sb.insert(0, "Zero");
						break;
				case 1: sb.insert(0, "One");
						break;
				case 2: sb.insert(0, "Two");
						break;
				case 3: sb.insert(0, "Three");
						break;
				case 4: sb.insert(0, "Four");
						break;
				case 5: sb.insert(0, "Five");
						break;
				case 6: sb.insert(0, "Six");
						break;	
				case 7: sb.insert(0, "Seven");
						break;
				case 8: sb.insert(0, "Eight");
						break;	
				case 9: sb.insert(0, "Nine");
						break;		
			}
			mac /=10;
		}
		return sb.toString();
	}

	
	static final byte[] HEX_CHAR_TABLE = {
		(byte)'0', (byte)'1', (byte)'2', (byte)'3',
		(byte)'4', (byte)'5', (byte)'6', (byte)'7',
		(byte)'8', (byte)'9', (byte)'a', (byte)'b',
		(byte)'c', (byte)'d', (byte)'e', (byte)'f'
	};
	static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();
	static final char[] HEX_CHARS_LOWER = "0123456789abcdef".toCharArray();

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

	public static String getHexString(byte[] raw, int len, boolean upper) {
		char[] hexChars = upper ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		char[] hex = new char[len];
		int byteCount = Math.min(raw.length, (len + 1) / 2);
		for (int j = 0; j < byteCount; j++) {
			int v = raw[j] & 0xFF;
			if (j * 2 < len) {
				hex[j * 2] = hexChars[v >>> 4];
			}
			if (j * 2 + 1 < len) {
				hex[j * 2 + 1] = hexChars[v & 0xF];
			}
		}
		return new String(hex);
	}
	public static String getHexString(byte raw, int len, boolean upper) {
		char[] hexChars = upper ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		char[] hex = new char[len];
		int v = raw & 0xFF;
		if (len > 0) {
			hex[0] = hexChars[v >>> 4];
		}
		if (len > 1) {
			hex[1] = hexChars[v & 0xF];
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