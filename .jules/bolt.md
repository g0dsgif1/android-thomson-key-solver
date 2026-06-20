## 2025-01-24 - Efficient Hex String Generation in Java
**Learning:** In Java, converting a byte array to a hex string using `new String(hexBytes, "ASCII")` is significantly slower than using a `char[]` with a lookup table. Furthermore, generating a full hex string only to take a substring and convert to uppercase introduces redundant allocations and processing.
**Action:** Use a specialized `getHexString(byte[] raw, int len, boolean upperCase)` method that directly populates a `char[]` of the required length with the correct casing, avoiding `substring()` and `toUpperCase()` calls.
