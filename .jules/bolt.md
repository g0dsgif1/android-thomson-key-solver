## 2025-01-24 - Optimized Hex String Generation
**Learning:** Repetitive use of `StringUtils.getHexString(raw).substring(0, N).toUpperCase()` in keygen loops creates significant overhead due to multiple intermediate String allocations and expensive charset decoding in `new String(byte[], "ASCII")`.
**Action:** Use a specialized `getHexString(byte[] raw, int len, boolean upperCase)` that uses `char[]` and a direct lookup table to avoid allocations and decoding.
