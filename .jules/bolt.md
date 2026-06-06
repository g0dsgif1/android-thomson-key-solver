## 2025-05-14 - Optimized hex string construction in key generation loops
**Learning:** Using `Integer.toHexString` and string concatenation in a loop (especially for 10+ segments) is extremely inefficient due to excessive object churn and intermediate string allocations. A direct `char[]` construction with a hex lookup table is ~16x faster.
**Action:** Use `char[]` and a static hex lookup table for building fixed-length hex strings in performance-sensitive loops instead of repeated `toHexString` and `+` operations.
