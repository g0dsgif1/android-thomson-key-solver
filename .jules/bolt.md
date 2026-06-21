## 2025-05-14 - [Hex String Generation Optimization]
**Learning:** Redundant hex string allocations (via `StringUtils.getHexString(hash).substring(0, N).toUpperCase()`) were a major bottleneck; use specialized `getHexString(byte[], int, boolean)` with `char[]` to bypass charset decoding and temporary objects.
**Action:** Always check for substring/toUpperCase patterns on hex strings and replace with direct construction from byte arrays.
