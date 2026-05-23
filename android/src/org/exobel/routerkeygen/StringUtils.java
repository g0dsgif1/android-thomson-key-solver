package org.exobel.routerkeygen;

public class StringUtils {

	static public String dectoString(int mac) {
		StringBuilder ret = new StringBuilder();
		while (mac > 0) {
			switch (mac % 10) {
			case 0:
				ret.insert(0, "Zero");
				break;
			case 1:
				ret.insert(0, "One");
				break;
			case 2:
				ret.insert(0, "Two");
				break;
			case 3:
				ret.insert(0, "Three");
				break;
			case 4:
				ret.insert(0, "Four");
				break;
			case 5:
				ret.insert(0, "Five");
				break;
			case 6:
				ret.insert(0, "Six");
				break;
			case 7:
				ret.insert(0, "Seven");
				break;
			case 8:
				ret.insert(0, "Eight");
				break;
			case 9:
				ret.insert(0, "Nine");
				break;
			}
			mac /= 10;
		}
		return ret.toString();
	}

	static final char[] HEX_CHAR_TABLE = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
	static final char[] HEX_CHAR_TABLE_UPPER = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E',
			'F' };

	public static String getHexString(byte[] raw) {
		return getHexString(raw, raw.length * 2, false);
	}

	public static String getHexString(byte[] raw, int charLen, boolean uppercase) {
		char[] hex = new char[Math.min(charLen, raw.length * 2)];
		final char[] table = uppercase ? HEX_CHAR_TABLE_UPPER : HEX_CHAR_TABLE;
		for (int i = 0; i < hex.length; i += 2) {
			int v = raw[i / 2] & 0xFF;
			hex[i] = table[v >>> 4];
			if (i + 1 < hex.length)
				hex[i + 1] = table[v & 0xF];
		}
		return new String(hex);
	}

	public static String getHexString(short[] raw) {
		char[] hex = new char[2 * raw.length];
		for (int i = 0; i < raw.length; i++) {
			int v = raw[i] & 0xFF;
			hex[2 * i] = HEX_CHAR_TABLE[v >>> 4];
			hex[2 * i + 1] = HEX_CHAR_TABLE[v & 0xF];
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
