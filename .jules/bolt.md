## 2026-06-18 - Hex string generation anti-pattern in loops
**Learning:** Found a common anti-pattern in the Android codebase where `Integer.toHexString()` is called repeatedly inside loops and concatenated, often followed by `.toUpperCase()`. This is extremely inefficient due to multiple string allocations and method call overhead.
**Action:** Use a static `char[]` lookup table and a local `char[]` array to build hex strings when the length is known, avoiding multiple allocations and the final `.toUpperCase()` call.
