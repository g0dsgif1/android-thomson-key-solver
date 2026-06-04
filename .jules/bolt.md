
## 2025-05-14 - Optimizing HuaweiKeygen and String Construction
**Learning:** Caching method results that involve string manipulation (like `router.getMac()` which calls `replace()`) and replacing `Integer.parseInt` with `Character.digit` significantly reduces object churn and CPU time. In HuaweiKeygen, these changes plus optimized string construction led to a ~6x performance improvement.
**Action:** Always cache string results from methods called repeatedly in loops. Prefer `Character.digit(c, 16)` over `Integer.parseInt(s, 16)` for single hex digits.
