# Minimum Cost to Divide Array Into Subarrays

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Hard](https://img.shields.io/badge/Difficulty-Hard-b42350?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given arrays nums and cost and an integer k, find the minimum total cost to partition nums into contiguous subarrays. The cost function combines prefix sum weights and segment sums.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Minimum Cost to Divide Array Into Subarrays | Java | O(n^2) where n is the length of nums, due to the nested loop evaluating all split points for each index. | O(n) auxiliary space for prefix sum arrays and the DP table of size n + 1. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Minimum Cost to Divide Array Into Subarrays

> **Key idea:** Use dynamic programming to compute the minimum partition cost from right to left by testing all possible cut points.

The solution precomputes prefix sums for both nums and cost to calculate subarray ranges in constant time. It then builds a DP array from the end of the array to the beginning, where dp\[i\] represents the minimum cost to partition the suffix starting at index i.

<details>
<summary>Walk through the approach</summary>

**Dry run**

For nums = \[3,1,4\], cost = \[4,6,6\], k = 1, the algorithm computes suffix costs and evaluates partitions from right to left, ultimately yielding a minimum cost of 110 for partitions \[3,1\] and \[4\].

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Compute prefix sums for both nums and cost arrays."]
  step1["Initialize a DP array of size n + 1 to store minimum suffix costs."]
  step2["Iterate the starting index i from n - 1 down to 0."]
  step3["Iterate the ending index r from i to n - 1 to find the optimal split point."]
  step4["Update dp i with the minimum cost found and return dp 0 ."]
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

The O(n^2) DP approach is simple and efficient enough for n  = 1000, but would be too slow for very large n without advanced convex hull trick optimizations.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ik1pbmltdW0gQ29zdCB0byBEaXZpZGUgQXJyYXkgSW50byBTdWJhcnJheXMiLCJkaWZmaWN1bHR5IjoiSGFyZCIsIm92ZXJ2aWV3IjoiR2l2ZW4gYXJyYXlzIG51bXMgYW5kIGNvc3QgYW5kIGFuIGludGVnZXIgaywgZmluZCB0aGUgbWluaW11bSB0b3RhbCBjb3N0IHRvIHBhcnRpdGlvbiBudW1zIGludG8gY29udGlndW91cyBzdWJhcnJheXMuIFRoZSBjb3N0IGZ1bmN0aW9uIGNvbWJpbmVzIHByZWZpeCBzdW0gd2VpZ2h0cyBhbmQgc2VnbWVudCBzdW1zLiIsIm5vdGVzIjp7Ijc2MTRmNDJlM2RjODAxNjVjMGVjNjUyOThlYTI5OTg1ZDU2MGRlZWNhMmJjOGIxZDg4NGE0N2ZmMzA3Njg4NGEiOnsic2NoZW1hIjoyLCJuYW1lIjoiTWluaW11bSBDb3N0IHRvIERpdmlkZSBBcnJheSBJbnRvIFN1YmFycmF5cyIsInByb2JsZW1PdmVydmlldyI6IkdpdmVuIGFycmF5cyBudW1zIGFuZCBjb3N0IGFuZCBhbiBpbnRlZ2VyIGssIGZpbmQgdGhlIG1pbmltdW0gdG90YWwgY29zdCB0byBwYXJ0aXRpb24gbnVtcyBpbnRvIGNvbnRpZ3VvdXMgc3ViYXJyYXlzLiBUaGUgY29zdCBmdW5jdGlvbiBjb21iaW5lcyBwcmVmaXggc3VtIHdlaWdodHMgYW5kIHNlZ21lbnQgc3Vtcy4iLCJpZGVhIjoiVXNlIGR5bmFtaWMgcHJvZ3JhbW1pbmcgdG8gY29tcHV0ZSB0aGUgbWluaW11bSBwYXJ0aXRpb24gY29zdCBmcm9tIHJpZ2h0IHRvIGxlZnQgYnkgdGVzdGluZyBhbGwgcG9zc2libGUgY3V0IHBvaW50cy4iLCJleHBsYW5hdGlvbiI6IlRoZSBzb2x1dGlvbiBwcmVjb21wdXRlcyBwcmVmaXggc3VtcyBmb3IgYm90aCBudW1zIGFuZCBjb3N0IHRvIGNhbGN1bGF0ZSBzdWJhcnJheSByYW5nZXMgaW4gY29uc3RhbnQgdGltZS4gSXQgdGhlbiBidWlsZHMgYSBEUCBhcnJheSBmcm9tIHRoZSBlbmQgb2YgdGhlIGFycmF5IHRvIHRoZSBiZWdpbm5pbmcsIHdoZXJlIGRwW2ldIHJlcHJlc2VudHMgdGhlIG1pbmltdW0gY29zdCB0byBwYXJ0aXRpb24gdGhlIHN1ZmZpeCBzdGFydGluZyBhdCBpbmRleCBpLiIsInRyYWNlIjoiRm9yIG51bXMgPSBbMywxLDRdLCBjb3N0ID0gWzQsNiw2XSwgayA9IDEsIHRoZSBhbGdvcml0aG0gY29tcHV0ZXMgc3VmZml4IGNvc3RzIGFuZCBldmFsdWF0ZXMgcGFydGl0aW9ucyBmcm9tIHJpZ2h0IHRvIGxlZnQsIHVsdGltYXRlbHkgeWllbGRpbmcgYSBtaW5pbXVtIGNvc3Qgb2YgMTEwIGZvciBwYXJ0aXRpb25zIFszLDFdIGFuZCBbNF0uIiwidGltZSI6Ik8obl4yKSB3aGVyZSBuIGlzIHRoZSBsZW5ndGggb2YgbnVtcywgZHVlIHRvIHRoZSBuZXN0ZWQgbG9vcCBldmFsdWF0aW5nIGFsbCBzcGxpdCBwb2ludHMgZm9yIGVhY2ggaW5kZXguIiwic3BhY2UiOiJPKG4pIGF1eGlsaWFyeSBzcGFjZSBmb3IgcHJlZml4IHN1bSBhcnJheXMgYW5kIHRoZSBEUCB0YWJsZSBvZiBzaXplIG4gKyAxLiIsInRyYWRlb2ZmIjoiVGhlIE8obl4yKSBEUCBhcHByb2FjaCBpcyBzaW1wbGUgYW5kIGVmZmljaWVudCBlbm91Z2ggZm9yIG4gPD0gMTAwMCwgYnV0IHdvdWxkIGJlIHRvbyBzbG93IGZvciB2ZXJ5IGxhcmdlIG4gd2l0aG91dCBhZHZhbmNlZCBjb252ZXggaHVsbCB0cmljayBvcHRpbWl6YXRpb25zLiIsInN0ZXBzIjpbIkNvbXB1dGUgcHJlZml4IHN1bXMgZm9yIGJvdGggbnVtcyBhbmQgY29zdCBhcnJheXMuIiwiSW5pdGlhbGl6ZSBhIERQIGFycmF5IG9mIHNpemUgbiArIDEgdG8gc3RvcmUgbWluaW11bSBzdWZmaXggY29zdHMuIiwiSXRlcmF0ZSB0aGUgc3RhcnRpbmcgaW5kZXggaSBmcm9tIG4gLSAxIGRvd24gdG8gMC4iLCJJdGVyYXRlIHRoZSBlbmRpbmcgaW5kZXggciBmcm9tIGkgdG8gbiAtIDEgdG8gZmluZCB0aGUgb3B0aW1hbCBzcGxpdCBwb2ludC4iLCJVcGRhdGUgZHBbaV0gd2l0aCB0aGUgbWluaW11bSBjb3N0IGZvdW5kIGFuZCByZXR1cm4gZHBbMF0uIl19fX0= -->
<!-- lc-pusher:problem:end -->
