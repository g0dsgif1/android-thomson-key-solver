## 2024-05-24 - Efficient String Construction for Short Fixed-Length Strings
**Learning:** In Java (especially Android), constructing short fixed-length strings (e.g., SSID suffixes or passwords) using multiple `Character.toString()` or `Integer.toString()` calls with string concatenation (`+`) creates many temporary `String` and `StringBuilder` objects. Using `new String(new char[] { ... })` for single characters or a pre-sized `StringBuilder` for heterogeneous parts is significantly more efficient.
**Action:** Always prefer `char[]` or pre-sized `StringBuilder` for constructing keys and identifiers in performance-critical paths.

## 2024-05-24 - Avoiding Redundant String Normalization
**Learning:** `WifiNetwork.getMac()` in this codebase performs a `replace(":", "")` on every call. In a key generation loop, this causes thousands of redundant allocations.
**Action:** Cache the result of `router.getMac()` in a local variable before entering high-iteration loops or performing multiple lookups.

## 2024-05-24 - Manual Compilation Verification for Android
**Learning:** Verifying compilation of individual Android classes that depend on `R.java` or other project classes can be done by creating a stub `R.java` in a temporary directory and adding it to the `javac` classpath along with `android.jar` and the project's source root.
**Action:** Use a temporary verification directory with mock resources to ensure code correctness without requiring a full Android build environment.
