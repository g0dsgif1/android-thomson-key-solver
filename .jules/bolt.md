## 2024-05-24 - [Redundant Hex String Allocations]
**Learning:** A major performance bottleneck was identified where multiple Keygen classes generated a full hex string from a 20-byte hash, only to immediately take a small substring (e.g., 10 chars) and convert it to uppercase. This triggered redundant string allocations, expensive charset decoding, and case transformations.
**Action:** Introduced an optimized `getHexString(byte[] raw, int len, boolean upper)` utility in `StringUtils` that writes directly to a `char[]` buffer. This bypasses intermediate String objects and achieved a ~4.4x speedup in benchmarks.

## 2024-05-24 - [Incorrectness of append().reverse() for multi-char segments]
**Learning:** In `StringUtils.dectoString`, prepending segments like "One", "Two" cannot be optimized by `append().reverse()` because it would corrupt the individual words (e.g., "enO", "owT").
**Action:** Use `StringBuilder.insert(0, segment)` to maintain segment integrity when prepending in a loop.
