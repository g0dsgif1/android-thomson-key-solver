## 2025-05-15 - [Hex String Generation Optimization]
**Learning:** Redundant hex string allocations (via `StringUtils.getHexString(hash).substring(0, N).toUpperCase()`) were a major bottleneck; use specialized `getHexString(byte[], int, boolean)` with `char[]` to bypass charset decoding and temporary objects.
**Action:** Always check for substring/case-change operations on hex strings generated from hashes, and provide specialized methods to generate exactly what is needed.
