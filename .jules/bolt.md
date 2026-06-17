## 2026-06-17 - Optimized String and Hex conversions
**Learning:** Redundant hex string allocations (via `StringUtils.getHexString(hash).substring(0, N).toUpperCase()`) were a major bottleneck. The original implementation also suffered from expensive charset decoding in `new String(bytes, "ASCII")`.
**Action:** Use a specialized `getHexString(byte[], int, boolean)` that uses a `char[]` lookup table to bypass charset decoding and temporary object creation. Replace string concatenation in loops with `StringBuilder` or direct `char[]` manipulation.
