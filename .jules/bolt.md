## 2025-01-24 - Optimized Hex String Generation
**Learning:** In Java, generating hex strings from byte arrays using `new String(byte[], "ASCII")` is inefficient due to charset decoding overhead. Furthermore, common patterns like `getHexString(hash).substring(0, N).toUpperCase()` cause multiple redundant allocations (full string, substring, uppercase string).
**Action:** Use `char[]` and `new String(char[])` for direct hex conversion. Provide specialized methods that handle length truncation and case conversion during the initial pass to minimize object allocations and passes over the data.
