## 2025-05-15 - ViewHolder Pattern & StringBuilder Optimization

**Learning:** Implementing the ViewHolder pattern in `BaseAdapter` subclasses is critical for list performance on Android, as it prevents redundant layout inflation and view lookups. Additionally, using `StringBuilder` for string construction in loops is significantly more efficient than string concatenation.

**Action:** Always check `getView` implementations in Adapters for the ViewHolder pattern and ensure loops avoid `String +=` operations.
