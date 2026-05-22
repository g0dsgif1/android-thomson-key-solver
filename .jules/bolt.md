## 2025-05-14 - String allocation anti-pattern in key generation loops
**Learning:** Several keygen classes (Thomson, Eircom, Tecom, Wlan4) were generating full hex strings from hashes only to use a small leading substring (e.g., 10 or 20 characters out of 40). This causes redundant string allocations and hex conversions. Additionally, `StringUtils.dectoString` used repeated string concatenation in a loop.
**Action:** Optimize `StringUtils` to support length-limited and case-specific hex conversion, and use `StringBuilder` for decimal to string conversion.
