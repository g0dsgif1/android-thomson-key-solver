## 2025-05-22 - Regex Optimization via Pre-compilation
**Learning:** In applications that process lists of data (like WiFi scan results), repeatedly calling `String.matches()` in Java or creating new `QRegExp` objects in Qt introduces significant overhead because the regular expression must be parsed and compiled on every call. Pre-compiling these into static/constant objects reduces this overhead from O(N) to O(1) compilation-wise.
**Action:** Always check for repeated regex usage in loops or frequently called methods and pre-compile them into static constants.
