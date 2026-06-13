## 2025-05-15 - [Hex String Optimization]
**Learning:** Redundant hex string allocations (via `StringUtils.getHexString(hash).substring(0, N).toUpperCase()`) were a major bottleneck; using a specialized `getHexString(byte[], int, boolean)` with `char[]` and direct `String` construction bypasses expensive charset decoding and multiple temporary object allocations.
**Action:** Use specialized hex conversion methods that accept length and case parameters when only a portion of the hash is needed or a specific casing is required.
