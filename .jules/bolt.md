## 2025-05-14 - [Anti-pattern] Repetitive hex string conversion in loops
**Learning:** Using `Integer.toHexString()` combined with string concatenation inside loops (especially for building long keys) is extremely inefficient due to excessive object allocations and `StringBuilder` overhead. In `Wlan6Keygen`, this pattern was ~20x slower than a simple `char[]` lookup approach.
**Action:** Replace `Integer.toHexString` concatenation loops with a `static final char[]` lookup table and `new String(char[])` for a massive performance boost.
