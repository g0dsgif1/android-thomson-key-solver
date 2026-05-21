package org.exobel.routerkeygen;
import java.io.UnsupportedEncodingException;

public class StringUtils {

    private static final String[] DIGIT_NAMES = {
        "Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"
    };

    /**
     * Converts a decimal integer to its string representation of digit names.
     * e.g., 123 -> "OneTwoThree"
     * Optimized to avoid repeated string concatenation and unnecessary inserts.
     */
    static public String dectoString(int mac) {
        if (mac <= 0) return "";
        int temp = mac;
        int count = 0;
        while (temp > 0) {
            count++;
            temp /= 10;
        }
        String[] parts = new String[count];
        temp = mac;
        for (int i = count - 1; i >= 0; i--) {
            parts[i] = DIGIT_NAMES[temp % 10];
            temp /= 10;
        }
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            sb.append(part);
        }
        return sb.toString();
    }

    private static final char[] HEX_CHARS_LOWER = "0123456789abcdef".toCharArray();
    private static final char[] HEX_CHARS_UPPER = "0123456789ABCDEF".toCharArray();

    /**
     * Converts a byte array to a hex string.
     */
    public static String getHexString(byte[] raw) throws UnsupportedEncodingException {
        return getHexString(raw, raw.length * 2, false);
    }

    /**
     * Converts a byte array to a hex string with specified length and casing.
     * Optimized to avoid full string generation and subsequent substring/toUpperCase calls.
     */
    public static String getHexString(byte[] raw, int len, boolean upperCase) {
        char[] hexChars = upperCase ? HEX_CHARS_UPPER : HEX_CHARS_LOWER;
        int maxLen = Math.min(len, raw.length * 2);
        char[] hex = new char[maxLen];
        int byteLen = maxLen / 2;
        for (int i = 0; i < byteLen; i++) {
            int v = raw[i] & 0xFF;
            hex[i * 2] = hexChars[v >>> 4];
            hex[i * 2 + 1] = hexChars[v & 0xF];
        }
        if (maxLen % 2 != 0 && byteLen < raw.length) {
            int v = raw[byteLen] & 0xFF;
            hex[maxLen - 1] = hexChars[v >>> 4];
        }
        return new String(hex);
    }

    /**
     * Converts a short array to a hex string.
     */
    public static String getHexString(short[] raw) throws UnsupportedEncodingException {
        char[] hex = new char[2 * raw.length];
        for (int i = 0; i < raw.length; i++) {
            int v = raw[i] & 0xFF;
            hex[i * 2] = HEX_CHARS_LOWER[v >>> 4];
            hex[i * 2 + 1] = HEX_CHARS_LOWER[v & 0xF];
        }
        return new String(hex);
    }

    /**
     * Converts a single short to its hex string representation.
     */
    public static String getHexString(short raw) {
        char[] hex = new char[2];
        int v = raw & 0xFF;
        hex[0] = HEX_CHARS_LOWER[v >>> 4];
        hex[1] = HEX_CHARS_LOWER[v & 0xF];
        return new String(hex);
    }
}
