# Container With Most Water (LeetCode 11)

Given an array `height` where each element represents the height of a vertical line on the x‑axis, pick two lines that, with the x‑axis, form a container that holds the **maximum** amount of water. Return that maximum area.

---

## Intuition

* The **width** between two lines at indices `l` and `r` is `r - l`.
* The **height** of water the container can hold is limited by the **shorter** line: `min(height[l], height[r])`.
* Start with the **widest** container (`l = 0`, `r = n - 1`) and **shrink the window** while tracking the best area.
* To possibly increase area when we shrink the width, we must try to increase the limiting height → **move the pointer at the shorter line**.

> Area formula: `area = (r - l) * min(height[l], height[r])`

---

## Two‑Pointer Algorithm

1. Set `l = 0`, `r = n - 1`, `best = 0`.
2. While `l < r`:

   * `width = r - l`
   * `h = min(height[l], height[r])`
   * `best = max(best, width * h)`
   * If `height[l] < height[r]` → `l++` else `r--`.
3. Return `best`.

**Why this works:** If the shorter side stays, reducing width cannot increase height beyond that short side; moving the taller side never helps because the height cap stays the same or worse while width decreases. Moving the shorter side is the only chance to find a taller limiting line.

---

## Complexity

* **Time:** `O(n)` — each index moves at most once.
* **Space:** `O(1)` — constant extra memory.

---

## Example

**Input:** `height = [1,8,6,2,5,4,8,3,7]`

Sorted? Not needed.

**Walkthrough:**

* Start `(l=0, r=8)` → area = `8 * min(1,7) = 8`
* Move `l` (shorter side). Eventually `(l=1, r=8)` → area = `7 * min(8,7) = 49` (maximum).

**Output:** `49`

---

## Java Implementation

```java
class Solution {
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1, best = 0;
        while (l < r) {
            int h = Math.min(height[l], height[r]);
            best = Math.max(best, h * (r - l));
            if (height[l] < height[r]) l++;
            else r--;
        }
        return best;
    }
}
```

---

## Edge Cases & Tips

* **All zeros** → answer is `0`.
* **Strictly increasing/decreasing** arrays are handled naturally by the rule “move the shorter side”.
* **Duplicates** do not need special handling.
* **Minimum size**: Need at least two lines (n ≥ 2).

---

## Interview Sound‑bite

> “I start with the widest pair and greedily move the pointer at the shorter line because only that can raise the height cap while width shrinks. This yields an O(n) scan with O(1) space.”

---

## Optional Follow‑ups

* Also return the **indices** of the two lines forming the max container.
* Track **all** pairs achieving the same max area if needed.
