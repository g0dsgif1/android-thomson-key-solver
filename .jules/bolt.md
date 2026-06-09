## 2025-05-14 - Direct hex string generation with char[] lookup
**Learning:** Using `Integer.toHexString()` followed by `toUpperCase()` and string concatenation in a loop is extremely inefficient in Java/Android. It creates numerous temporary `String` and `StringBuilder` objects.
**Action:** Replace with a `char[]` lookup table and a `char[]` buffer to generate the final string in a single allocation. This can result in a >15x speedup for hex key generation.
