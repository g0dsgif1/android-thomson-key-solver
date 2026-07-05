## 2025-05-14 - Negligible gains in hash-heavy keygens
**Learning:** In keygens that use expensive hashing algorithms like SHA-256 (e.g., AliceKeygen), standard CPU-bound optimizations like replacing string concatenation with StringBuilder or refactoring loops for numeric arithmetic yield negligible measurable impact because the execution time is dominated by the cryptographic hash function.
**Action:** Prioritize profiling to identify if a bottleneck is truly string/object-related or dominated by native/heavy methods before implementing complex refactors.
