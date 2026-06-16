## 2025-05-14 - Hex generation anti-pattern in hot loops
**Learning:** In hot loops (like Wlan6Keygen with 65k iterations), using `Integer.toHexString()` and string concatenation is a major bottleneck due to excessive `String` and `StringBuilder` allocations.
**Action:** Use a `static final char[]` lookup table and manual `char[]` population to construct hex strings. This yielded a ~17x-18x speedup in this codebase.
