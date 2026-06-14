## 2025-05-14 - Redundant hex string allocations in Keygens
**Learning:** In the Android Router Keygen application, several keygen implementations (Thomson, Eircom, Tecom, Wlan4) were generating full hex strings from hashes only to use a small leading substring and convert it to uppercase. This pattern was causing excessive object allocations and charset decoding overhead.

**Action:** Created a specialized `StringUtils.getHexString(byte[] raw, int len, boolean upperCase)` method that uses `char[]` lookup tables to directly generate the required substring with the correct casing in a single pass, yielding a ~3.7x speedup for this operation.
