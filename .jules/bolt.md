## 2026-05-18 - [Optimized StringUtils.dectoString]
**Learning:** In older Android apps (pre-ART, pre-modern JVM), string concatenation in loops (`ret = "Word" + ret`) is a major source of object allocation and GC churn. Replacing it with `StringBuilder` is a high-impact, low-risk optimization.
**Action:** Always look for loops where strings are built via concatenation, especially in utility classes.
