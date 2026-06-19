## 2025-05-14 - [Anti-pattern: String concatenation and Integer.toHexString in loops]
**Learning:** In the Java Android component, several keygen classes use multiple `Integer.toHexString` calls and string concatenations inside hot loops to build hex keys. This results in excessive object allocations and string processing overhead. In `Wlan6Keygen`, this pattern was found to be ~12x slower than using a static `char[]` lookup table.
**Action:** When generating hex strings in performance-critical loops, prefer using a static `char[]` lookup table and a single `new String(char[])` construction.
