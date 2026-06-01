## 2026-06-01 - Optimizing Hex String Generation
**Learning:** Java's `new String(byte[], "ASCII")` is significantly slower than `new String(char[])` because it involves charset decoding. Using a `char[]` lookup table and direct string construction provides a measurable performance boost (~2x) in hex conversion.
**Action:** Use `char[]` instead of `byte[]` for building hex strings or any string where the character set is known and simple. Avoid redundant charset decoding in performance-critical loops.
