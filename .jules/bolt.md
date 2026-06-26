## 2024-05-23 - Efficient Hex String Generation in Java
**Learning:** Redundant allocations (substring, toUpperCase) and charset decoding (new String(bytes, "ASCII")) are major bottlenecks in performance-critical paths like Wi-Fi key generation. Direct `char[]` manipulation with lookup tables is ~7.5x-9x faster.
**Action:** Use specialized hex conversion methods that accept length and case parameters to avoid intermediate objects.

## 2024-05-23 - Restoring Corrupted Files in Sandbox
**Learning:** If a file is accidentally overwritten or deleted and `git checkout` reports 0 paths updated, it might be because the change was already staged in the index.
**Action:** Use `git restore --source=HEAD <path>` to reliably restore files to their original state in the sandbox.
