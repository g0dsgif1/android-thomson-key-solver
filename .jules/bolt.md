# Bolt's Journal - Critical Learnings

## 2025-05-14 - Initial Assessment
**Learning:** Found multiple instances of inefficient string concatenation in loops and redundant hex string conversions (creating full hex strings then taking substrings).
**Action:** Optimize `StringUtils` to provide more efficient hex conversion and string building, and update keygens to use these.

## 2025-05-14 - API Compatibility and Legacy Behavior
**Learning:** Modifying public utility signatures (like removing `throws UnsupportedEncodingException`) breaks the entire project even if the new implementation is safer. Also, `dectoString(0)` returning `""` was a specific legacy behavior that must be preserved to avoid breaking keygen logic.
**Action:** Maintain checked exceptions in signatures for backward compatibility and strictly match legacy edge-case behavior unless explicitly asked to change it.
