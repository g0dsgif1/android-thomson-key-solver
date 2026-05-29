## 2025-05-14 - [HuaweiKeygen Performance Bottleneck]
**Learning:** In `HuaweiKeygen.java`, the use of `Integer.parseInt(mac.substring(i, i+1), 16)` inside a loop to parse the MAC address was a significant performance bottleneck, along with inefficient string concatenation using `Character.toString` and `Integer.toString`.
**Action:** Use direct character-to-integer conversion for hex digits and `StringBuilder` for string construction in key generation algorithms to minimize object allocations and CPU overhead.
