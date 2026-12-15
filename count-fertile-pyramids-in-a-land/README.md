# Count Fertile Pyramids in a Land

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Hard](https://img.shields.io/badge/Difficulty-Hard-b42350?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given a binary grid of fertile and barren cells, count the total number of pyramids and inverted pyramids. A pyramid of height h has h cells in its base row and tapers to 1 at the apex.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Count Fertile Pyramids in a Land | Java | O(m \* n) where m is the number of rows and n is the number of columns, because every cell in the grid is visited a constant number of times. | O(m \* n) auxiliary space for the DP table storing pyramid heights for each cell. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Count Fertile Pyramids in a Land

> **Key idea:** Use dynamic programming where each cell stores the maximum height of a pyramid rooted at that cell, computed from adjacent rows.

The solution splits the problem into counting upright pyramids and inverted pyramids by reusing a helper method with a direction parameter. It iterates through the grid row by row, checking if a cell is fertile. If fertile, its DP value becomes 1 plus the minimum of the three adjacent cells in the pyramid's growth direction, representing the base extension constraint. The value minus one is added to the answer to account for pyramids of height greater than one.

<details>
<summary>Walk through the approach</summary>

**Dry run**

Grid: \[\[1,1,1\],\[1,1,1\]\]. For upright count, bottom row computes base heights \[1,2,1\]. Top row computes apex height \[1,1,1\] with accumulated sum contributing to pyramids of height  = 2.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize total answer by summing counts from upright and inverted pyramid helper calls."]
  step1["Allocate a DP table of the same dimensions as the grid."]
  step2["Iterate through rows in the appropriate direction based on whether counting upright or inv"]
  step3["For each fertile cell, set base DP value to 1 and check adjacent cells in the growth direc"]
  step4["Update DP value as 1 plus the minimum of the three supporting neighbor cells."]
  step5["Add the height contribution (dp i j - 1) to the running answer."]
  finish(["Done"])
  start --> step0 --> step1 --> step2 --> step3 --> step4 --> step5 --> finish
  classDef bookend fill:#c4f7e7,stroke:#268c75,color:#16372f,stroke-width:2px
  classDef lavender fill:#e9e3ff,stroke:#8269cc,color:#312354,stroke-width:2px
  classDef sky fill:#dcf0ff,stroke:#4d87b5,color:#203952,stroke-width:2px
  class start,finish bookend
  class step0 lavender
  class step1 sky
  class step2 lavender
  class step3 sky
  class step4 lavender
  class step5 sky
```

**Trade-off**

Requires O(m \* n) extra space to store intermediate states, which could be optimized to O(n) space since each row only depends on the immediately adjacent row.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IkNvdW50IEZlcnRpbGUgUHlyYW1pZHMgaW4gYSBMYW5kIiwiZGlmZmljdWx0eSI6IkhhcmQiLCJvdmVydmlldyI6IkdpdmVuIGEgYmluYXJ5IGdyaWQgb2YgZmVydGlsZSBhbmQgYmFycmVuIGNlbGxzLCBjb3VudCB0aGUgdG90YWwgbnVtYmVyIG9mIHB5cmFtaWRzIGFuZCBpbnZlcnRlZCBweXJhbWlkcy4gQSBweXJhbWlkIG9mIGhlaWdodCBoIGhhcyBoIGNlbGxzIGluIGl0cyBiYXNlIHJvdyBhbmQgdGFwZXJzIHRvIDEgYXQgdGhlIGFwZXguIiwibm90ZXMiOnsiNjBlMWViMGY2NGM4ZjhjZGUwODA1OTc5OGU2ZTk1MmJiNDNiMzdjNmFlMWM5Nzg2MTc0YjkwOTBkNzEzZjE2NiI6eyJzY2hlbWEiOjIsIm5hbWUiOiJDb3VudCBGZXJ0aWxlIFB5cmFtaWRzIGluIGEgTGFuZCIsInByb2JsZW1PdmVydmlldyI6IkdpdmVuIGEgYmluYXJ5IGdyaWQgb2YgZmVydGlsZSBhbmQgYmFycmVuIGNlbGxzLCBjb3VudCB0aGUgdG90YWwgbnVtYmVyIG9mIHB5cmFtaWRzIGFuZCBpbnZlcnRlZCBweXJhbWlkcy4gQSBweXJhbWlkIG9mIGhlaWdodCBoIGhhcyBoIGNlbGxzIGluIGl0cyBiYXNlIHJvdyBhbmQgdGFwZXJzIHRvIDEgYXQgdGhlIGFwZXguIiwiaWRlYSI6IlVzZSBkeW5hbWljIHByb2dyYW1taW5nIHdoZXJlIGVhY2ggY2VsbCBzdG9yZXMgdGhlIG1heGltdW0gaGVpZ2h0IG9mIGEgcHlyYW1pZCByb290ZWQgYXQgdGhhdCBjZWxsLCBjb21wdXRlZCBmcm9tIGFkamFjZW50IHJvd3MuIiwiZXhwbGFuYXRpb24iOiJUaGUgc29sdXRpb24gc3BsaXRzIHRoZSBwcm9ibGVtIGludG8gY291bnRpbmcgdXByaWdodCBweXJhbWlkcyBhbmQgaW52ZXJ0ZWQgcHlyYW1pZHMgYnkgcmV1c2luZyBhIGhlbHBlciBtZXRob2Qgd2l0aCBhIGRpcmVjdGlvbiBwYXJhbWV0ZXIuIEl0IGl0ZXJhdGVzIHRocm91Z2ggdGhlIGdyaWQgcm93IGJ5IHJvdywgY2hlY2tpbmcgaWYgYSBjZWxsIGlzIGZlcnRpbGUuIElmIGZlcnRpbGUsIGl0cyBEUCB2YWx1ZSBiZWNvbWVzIDEgcGx1cyB0aGUgbWluaW11bSBvZiB0aGUgdGhyZWUgYWRqYWNlbnQgY2VsbHMgaW4gdGhlIHB5cmFtaWQncyBncm93dGggZGlyZWN0aW9uLCByZXByZXNlbnRpbmcgdGhlIGJhc2UgZXh0ZW5zaW9uIGNvbnN0cmFpbnQuIFRoZSB2YWx1ZSBtaW51cyBvbmUgaXMgYWRkZWQgdG8gdGhlIGFuc3dlciB0byBhY2NvdW50IGZvciBweXJhbWlkcyBvZiBoZWlnaHQgZ3JlYXRlciB0aGFuIG9uZS4iLCJ0cmFjZSI6IkdyaWQ6IFtbMSwxLDFdLFsxLDEsMV1dLiBGb3IgdXByaWdodCBjb3VudCwgYm90dG9tIHJvdyBjb21wdXRlcyBiYXNlIGhlaWdodHMgWzEsMiwxXS4gVG9wIHJvdyBjb21wdXRlcyBhcGV4IGhlaWdodCBbMSwxLDFdIHdpdGggYWNjdW11bGF0ZWQgc3VtIGNvbnRyaWJ1dGluZyB0byBweXJhbWlkcyBvZiBoZWlnaHQgPj0gMi4iLCJ0aW1lIjoiTyhtICogbikgd2hlcmUgbSBpcyB0aGUgbnVtYmVyIG9mIHJvd3MgYW5kIG4gaXMgdGhlIG51bWJlciBvZiBjb2x1bW5zLCBiZWNhdXNlIGV2ZXJ5IGNlbGwgaW4gdGhlIGdyaWQgaXMgdmlzaXRlZCBhIGNvbnN0YW50IG51bWJlciBvZiB0aW1lcy4iLCJzcGFjZSI6Ik8obSAqIG4pIGF1eGlsaWFyeSBzcGFjZSBmb3IgdGhlIERQIHRhYmxlIHN0b3JpbmcgcHlyYW1pZCBoZWlnaHRzIGZvciBlYWNoIGNlbGwuIiwidHJhZGVvZmYiOiJSZXF1aXJlcyBPKG0gKiBuKSBleHRyYSBzcGFjZSB0byBzdG9yZSBpbnRlcm1lZGlhdGUgc3RhdGVzLCB3aGljaCBjb3VsZCBiZSBvcHRpbWl6ZWQgdG8gTyhuKSBzcGFjZSBzaW5jZSBlYWNoIHJvdyBvbmx5IGRlcGVuZHMgb24gdGhlIGltbWVkaWF0ZWx5IGFkamFjZW50IHJvdy4iLCJzdGVwcyI6WyJJbml0aWFsaXplIHRvdGFsIGFuc3dlciBieSBzdW1taW5nIGNvdW50cyBmcm9tIHVwcmlnaHQgYW5kIGludmVydGVkIHB5cmFtaWQgaGVscGVyIGNhbGxzLiIsIkFsbG9jYXRlIGEgRFAgdGFibGUgb2YgdGhlIHNhbWUgZGltZW5zaW9ucyBhcyB0aGUgZ3JpZC4iLCJJdGVyYXRlIHRocm91Z2ggcm93cyBpbiB0aGUgYXBwcm9wcmlhdGUgZGlyZWN0aW9uIGJhc2VkIG9uIHdoZXRoZXIgY291bnRpbmcgdXByaWdodCBvciBpbnYiLCJGb3IgZWFjaCBmZXJ0aWxlIGNlbGwsIHNldCBiYXNlIERQIHZhbHVlIHRvIDEgYW5kIGNoZWNrIGFkamFjZW50IGNlbGxzIGluIHRoZSBncm93dGggZGlyZWMiLCJVcGRhdGUgRFAgdmFsdWUgYXMgMSBwbHVzIHRoZSBtaW5pbXVtIG9mIHRoZSB0aHJlZSBzdXBwb3J0aW5nIG5laWdoYm9yIGNlbGxzLiIsIkFkZCB0aGUgaGVpZ2h0IGNvbnRyaWJ1dGlvbiAoZHBbaV1bal0gLSAxKSB0byB0aGUgcnVubmluZyBhbnN3ZXIuIl19fX0= -->
<!-- lc-pusher:problem:end -->
