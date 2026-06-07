## 2026-06-07 - [Optimized StringUtils.dectoString]
**Learning:** String concatenation in a loop (e.g., `ret = "Word" + ret`) is a major performance bottleneck in Java due to repeated `StringBuilder` and `String` object allocations.
**Action:** Use a single `StringBuilder` and a lookup table for fixed string mappings to significantly reduce memory overhead and improve execution speed.
