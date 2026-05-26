## 2024-05-23 - [Optimizing Hex and Decimal String Conversion]
**Learning:** Redundant hex string allocations using `StringUtils.getHexString(hash).substring(0, N).toUpperCase()` are a major bottleneck in key generation loops. Specialized `getHexString(byte[], int, boolean)` using `char[]` bypasses charset decoding and avoids multiple temporary `String` objects.
**Action:** Use specialized `getHexString` overloads that support length and casing directly.

**Learning:** In `StringUtils.dectoString`, using `StringBuilder.insert(0, segment)` is necessary if building from the end to keep individual word segments (e.g., "One", "Two") intact, as a global `reverse()` would corrupt them.
**Action:** Use `insert(0, ...)` for small strings or build in correct order if possible.
