## 2024-12-16 - [Optimizing Hex String Construction in Java]
**Learning:** In performance-critical loops, replacing `Integer.toHexString(val & 0xf)` and string concatenation with a static `char[]` lookup table and a `new String(char[])` constructor significantly reduces memory allocations and CPU overhead. Using an uppercase lookup table also eliminates the need for `.toUpperCase()` calls.
**Action:** Apply this pattern whenever a key or hash needs to be converted to a hexadecimal string representation within a loop.
