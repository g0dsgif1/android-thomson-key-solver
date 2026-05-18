package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {
    
	/**
	 * Optimized version using StringBuilder to avoid multiple String allocations in the loop.
	 * This is particularly important for performance on older Android devices.
	 * For a 10-digit number, this reduces object allocations from ~20 to 1.
	 */
	static public String dectoString( int mac){
		StringBuilder builder = new StringBuilder();
		while ( mac > 0 ){
			switch (mac %10){
				case 0: builder.insert(0, "Zero");
						break;
				case 1: builder.insert(0, "One");
						break;
				case 2: builder.insert(0, "Two");
						break;
				case 3: builder.insert(0, "Three");
						break;
				case 4: builder.insert(0, "Four");
						break;
				case 5: builder.insert(0, "Five");
						break;
				case 6: builder.insert(0, "Six");
						break;	
				case 7: builder.insert(0, "Seven");
						break;
				case 8: builder.insert(0, "Eight");
						break;	
				case 9: builder.insert(0, "Nine");
						break;		
			}
			mac /=10;
		}
		return builder.toString();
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