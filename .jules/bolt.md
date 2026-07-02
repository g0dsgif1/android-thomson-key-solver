## 2025-05-14 - [Java Hex String Optimization]
**Learning:** Repetitive string allocations from `getHexString(hash).substring(0, N).toUpperCase()` are a major bottleneck in keygen loops. Using a specialized `getHexString(byte[], int, boolean)` with `char[]` bypasses charset decoding and multiple temporary objects.
**Action:** Always provide and use specialized utility methods that return the exact required substring and case in a single pass for performance-critical loops.
