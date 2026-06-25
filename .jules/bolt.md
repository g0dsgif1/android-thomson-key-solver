## 2026-06-25 - [Optimized dectoString with StringBuilder and Recursion]
**Learning:** Performance anti-pattern identified in `StringUtils.dectoString`: string concatenation (`ret = "Word" + ret`) in a loop results in (N^2)$ character copying. Prepending to a string (or inserting at index 0 of a StringBuilder) is expensive.
**Action:** Used a recursive approach with `StringBuilder.append()` to maintain digit order while achieving (N)$ performance. Replaced `switch` with a lookup table for faster digit-to-word mapping.
