## 2025-05-14 - [String and Hex Optimization Patterns]
**Learning:** Redundant hex string allocations (via `StringUtils.getHexString(hash).substring(0, N).toUpperCase()`) were a major bottleneck in this codebase. Using specialized `getHexString(byte[], int, boolean)` with `char[]` bypasses charset decoding and temporary objects. Additionally, in `StringUtils.dectoString`, `StringBuilder.insert(0, segment)` must be used instead of `append(segment).reverse()` because individual multi-character segments (e.g., 'One', 'Two') would be internally corrupted by a global reverse.
**Action:** Use specialized hex conversion methods that support length and case from the start. Prefer direct character arithmetic over `Integer.parseInt` for hex digits.

## 2025-05-14 - [Android Compilation without Ant]
**Learning:** In this project, full compilation via `javac` fails without a complete Ant build environment because `R.java` and layout resources are not pre-generated.
**Action:** Use `javac -cp /opt/android-sdk/platforms/android-34/android.jar <source_file_path>` for individual file verification, but expect "package R does not exist" errors for files using resources.
