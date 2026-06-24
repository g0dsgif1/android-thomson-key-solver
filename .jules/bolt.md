## 2025-01-24 - Optimized Hex String Generation
**Learning:** Redundant hex string allocations (via `StringUtils.getHexString(hash).substring(0, N).toUpperCase()`) were a major bottleneck. The original implementation used `new String(byte[], "ASCII")` which involves expensive charset decoding.
**Action:** Use a specialized `getHexString(byte[], int, boolean)` method with `char[]` and a direct lookup table to bypass charset decoding and eliminate temporary object allocations for substring and casing operations.
