# Count Fertile Pyramids in a Land

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Hard](https://img.shields.io/badge/Difficulty-Hard-b42350?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given a grid of 1s and 0s, count the total number of pyramids and inverse pyramids that can be formed using only 1s. The output is the total count of valid pyramid structures.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Count Fertile Pyramids in a Land | Java | O(m \* n) because every cell in the m by n grid is visited a constant number of times. m is the number of rows and n is the number of columns. | O(m \* n) auxiliary space for the DP table of dimensions m by n, where m is rows and n is columns. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Count Fertile Pyramids in a Land

> **Key idea:** Use dynamic programming where each cell stores the height of the largest pyramid with its apex at that cell, computed from the adjacent rows.

The solution delegates to a helper method that computes pyramids for a specific direction (dir = 1 for normal pyramids, dir = -1 for inverse pyramids). It iterates bottom-up (or top-down) and checks the minimum pyramid height of the three neighboring cells in the next row. The height minus one is added to the answer because a cell with value 1 alone forms a height-1 pyramid but contributes zero multi-level pyramids.

<details>
<summary>Walk through the approach</summary>

**Dry run**

Grid row \[1, 1, 1\], next row \[1, 1, 1\]. Middle cell gets dp value 1 + min(1, 1, 1) = 2. Added to ans: 2 - 1 = 1.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize total answer by summing normal and inverse pyramid counts."]
  step1["Allocate a DP table of the same dimensions as the input grid."]
  step2["Iterate through the grid rows in the direction determined by the pyramid type."]
  step3["For each cell with value 1, set its base DP value to 1 and update using the minimum of its"]
  step4["Add the height minus one to the cumulative answer and return the total."]
  finish(["Done"])
  start --> step0 --> step1 --> step2 --> step3 --> step4 --> finish
  classDef bookend fill:#c4f7e7,stroke:#268c75,color:#16372f,stroke-width:2px
  classDef lavender fill:#e9e3ff,stroke:#8269cc,color:#312354,stroke-width:2px
  classDef sky fill:#dcf0ff,stroke:#4d87b5,color:#203952,stroke-width:2px
  class start,finish bookend
  class step0 lavender
  class step1 sky
  class step2 lavender
  class step3 sky
  class step4 lavender
```

**Trade-off**

Requires O(m \* n) auxiliary space to store intermediate DP states instead of optimizing to O(n) space by tracking only the previous row.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IkNvdW50IEZlcnRpbGUgUHlyYW1pZHMgaW4gYSBMYW5kIiwiZGlmZmljdWx0eSI6IkhhcmQiLCJvdmVydmlldyI6IkdpdmVuIGEgZ3JpZCBvZiAxcyBhbmQgMHMsIGNvdW50IHRoZSB0b3RhbCBudW1iZXIgb2YgcHlyYW1pZHMgYW5kIGludmVyc2UgcHlyYW1pZHMgdGhhdCBjYW4gYmUgZm9ybWVkIHVzaW5nIG9ubHkgMXMuIFRoZSBvdXRwdXQgaXMgdGhlIHRvdGFsIGNvdW50IG9mIHZhbGlkIHB5cmFtaWQgc3RydWN0dXJlcy4iLCJub3RlcyI6eyI2MGUxZWIwZjY0YzhmOGNkZTA4MDU5Nzk4ZTZlOTUyYmI0M2IzN2M2YWUxYzk3ODYxNzRiOTA5MGQ3MTNmMTY2Ijp7InNjaGVtYSI6MiwibmFtZSI6IkNvdW50IEZlcnRpbGUgUHlyYW1pZHMgaW4gYSBMYW5kIiwicHJvYmxlbU92ZXJ2aWV3IjoiR2l2ZW4gYSBncmlkIG9mIDFzIGFuZCAwcywgY291bnQgdGhlIHRvdGFsIG51bWJlciBvZiBweXJhbWlkcyBhbmQgaW52ZXJzZSBweXJhbWlkcyB0aGF0IGNhbiBiZSBmb3JtZWQgdXNpbmcgb25seSAxcy4gVGhlIG91dHB1dCBpcyB0aGUgdG90YWwgY291bnQgb2YgdmFsaWQgcHlyYW1pZCBzdHJ1Y3R1cmVzLiIsImlkZWEiOiJVc2UgZHluYW1pYyBwcm9ncmFtbWluZyB3aGVyZSBlYWNoIGNlbGwgc3RvcmVzIHRoZSBoZWlnaHQgb2YgdGhlIGxhcmdlc3QgcHlyYW1pZCB3aXRoIGl0cyBhcGV4IGF0IHRoYXQgY2VsbCwgY29tcHV0ZWQgZnJvbSB0aGUgYWRqYWNlbnQgcm93cy4iLCJleHBsYW5hdGlvbiI6IlRoZSBzb2x1dGlvbiBkZWxlZ2F0ZXMgdG8gYSBoZWxwZXIgbWV0aG9kIHRoYXQgY29tcHV0ZXMgcHlyYW1pZHMgZm9yIGEgc3BlY2lmaWMgZGlyZWN0aW9uIChkaXIgPSAxIGZvciBub3JtYWwgcHlyYW1pZHMsIGRpciA9IC0xIGZvciBpbnZlcnNlIHB5cmFtaWRzKS4gSXQgaXRlcmF0ZXMgYm90dG9tLXVwIChvciB0b3AtZG93bikgYW5kIGNoZWNrcyB0aGUgbWluaW11bSBweXJhbWlkIGhlaWdodCBvZiB0aGUgdGhyZWUgbmVpZ2hib3JpbmcgY2VsbHMgaW4gdGhlIG5leHQgcm93LiBUaGUgaGVpZ2h0IG1pbnVzIG9uZSBpcyBhZGRlZCB0byB0aGUgYW5zd2VyIGJlY2F1c2UgYSBjZWxsIHdpdGggdmFsdWUgMSBhbG9uZSBmb3JtcyBhIGhlaWdodC0xIHB5cmFtaWQgYnV0IGNvbnRyaWJ1dGVzIHplcm8gbXVsdGktbGV2ZWwgcHlyYW1pZHMuIiwidHJhY2UiOiJHcmlkIHJvdyBbMSwgMSwgMV0sIG5leHQgcm93IFsxLCAxLCAxXS4gTWlkZGxlIGNlbGwgZ2V0cyBkcCB2YWx1ZSAxICsgbWluKDEsIDEsIDEpID0gMi4gQWRkZWQgdG8gYW5zOiAyIC0gMSA9IDEuIiwidGltZSI6Ik8obSAqIG4pIGJlY2F1c2UgZXZlcnkgY2VsbCBpbiB0aGUgbSBieSBuIGdyaWQgaXMgdmlzaXRlZCBhIGNvbnN0YW50IG51bWJlciBvZiB0aW1lcy4gbSBpcyB0aGUgbnVtYmVyIG9mIHJvd3MgYW5kIG4gaXMgdGhlIG51bWJlciBvZiBjb2x1bW5zLiIsInNwYWNlIjoiTyhtICogbikgYXV4aWxpYXJ5IHNwYWNlIGZvciB0aGUgRFAgdGFibGUgb2YgZGltZW5zaW9ucyBtIGJ5IG4sIHdoZXJlIG0gaXMgcm93cyBhbmQgbiBpcyBjb2x1bW5zLiIsInRyYWRlb2ZmIjoiUmVxdWlyZXMgTyhtICogbikgYXV4aWxpYXJ5IHNwYWNlIHRvIHN0b3JlIGludGVybWVkaWF0ZSBEUCBzdGF0ZXMgaW5zdGVhZCBvZiBvcHRpbWl6aW5nIHRvIE8obikgc3BhY2UgYnkgdHJhY2tpbmcgb25seSB0aGUgcHJldmlvdXMgcm93LiIsInN0ZXBzIjpbIkluaXRpYWxpemUgdG90YWwgYW5zd2VyIGJ5IHN1bW1pbmcgbm9ybWFsIGFuZCBpbnZlcnNlIHB5cmFtaWQgY291bnRzLiIsIkFsbG9jYXRlIGEgRFAgdGFibGUgb2YgdGhlIHNhbWUgZGltZW5zaW9ucyBhcyB0aGUgaW5wdXQgZ3JpZC4iLCJJdGVyYXRlIHRocm91Z2ggdGhlIGdyaWQgcm93cyBpbiB0aGUgZGlyZWN0aW9uIGRldGVybWluZWQgYnkgdGhlIHB5cmFtaWQgdHlwZS4iLCJGb3IgZWFjaCBjZWxsIHdpdGggdmFsdWUgMSwgc2V0IGl0cyBiYXNlIERQIHZhbHVlIHRvIDEgYW5kIHVwZGF0ZSB1c2luZyB0aGUgbWluaW11bSBvZiBpdHMiLCJBZGQgdGhlIGhlaWdodCBtaW51cyBvbmUgdG8gdGhlIGN1bXVsYXRpdmUgYW5zd2VyIGFuZCByZXR1cm4gdGhlIHRvdGFsLiJdfX19 -->
<!-- lc-pusher:problem:end -->
