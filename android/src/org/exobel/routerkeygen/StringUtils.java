package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	private static final String[] DIGITS = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};

	static public String dectoString( int mac){
		if (mac <= 0) return "";
		StringBuilder sb = new StringBuilder();
		dectoStringRecursive(mac, sb);
		return sb.toString();
	}

	private static void dectoStringRecursive(int mac, StringBuilder sb) {
		if (mac == 0) return;
		dectoStringRecursive(mac / 10, sb);
		sb.append(DIGITS[mac % 10]);
	}

	static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();
	static final char[] HEX_CHARS_LOWER = "0123456789abcdef".toCharArray();

	/**
	 * Returns a hex string representation of the first {@code len} nibbles of the byte array.
	 * This method is optimized to avoid redundant allocations and charset decoding.
	 * @param raw the byte array to convert
	 * @param len the number of hex digits (nibbles) to produce
	 * @param upperCase whether to use uppercase hex digits
	 * @return the hex string
	 */
	public static String getHexString(byte[] raw, int len, boolean upperCase) {
		char[] hexChars = upperCase ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
		char[] hex = new char[len];
		for (int j = 0; j < len; j++) {
			int v;
			if (j % 2 == 0) {
				v = (raw[j / 2] & 0xFF) >>> 4;
			} else {
				v = raw[j / 2] & 0x0F;
			}
			hex[j] = hexChars[v];
		}
		return new String(hex);
	}

	public static String getHexString(byte[] raw) 
		throws UnsupportedEncodingException 
	{
		return getHexString(raw, raw.length * 2, false);
	}

	public static String getHexString(short[] raw) 
		throws UnsupportedEncodingException
	{
		char[] hex = new char[2 * raw.length];
		for (int i = 0; i < raw.length; i++) {
			int v = raw[i] & 0xFF;
			hex[i * 2] = HEX_CHARS_LOWER[v >>> 4];
			hex[i * 2 + 1] = HEX_CHARS_LOWER[v & 0xF];
		}
		return new String(hex);
	}

	public static String getHexString(short raw) {  
		char[] hex = new char[2];
		int v = raw & 0xFF;
		hex[0] = HEX_CHARS_LOWER[v >>> 4];
		hex[1] = HEX_CHARS_LOWER[v & 0xF];
		return new String(hex);
	} 
}
