## 2025-05-22 - [Optimizing Hex String and Numeric Formatting]
**Learning:** Redundant hex string allocations (via `StringUtils.getHexString(hash).substring(0, N).toUpperCase()`) were a major bottleneck in the key generation path. Replacing this with specialized `getHexString(byte[], int, boolean)` that writes directly to `char[]` bypasses expensive charset decoding and avoids multiple temporary string allocations per iteration.
**Action:** Prefer writing directly to `char[]` and using `new String(char[])` for high-frequency string transformations instead of chaining `substring()` and `toUpperCase()`.

## 2025-05-22 - [StringBuilder insert vs append+reverse]
**Learning:** In `StringUtils.dectoString`, `StringBuilder.insert(0, segment)` is more correct than `append(segment).reverse()` when the segment contains multiple characters (e.g., "One"), as a global `reverse()` would corrupt the individual word order (e.g., "enO").
**Action:** Use `insert(0, ...)` for building strings backwards if the segments are multi-character, or ensure the reversal logic accounts for segment boundaries.
