# Longest Non-Decreasing Subarray After Replacing at Most One Element

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given an integer array nums, find the maximum length of a non-decreasing subarray after replacing at most one element. The output is an integer representing this maximum length.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Longest Non-Decreasing Subarray After Replacing at Most One Element | Java | O(n) where n is the length of nums, because each element is visited a constant number of times. | O(1) auxiliary space, as only a few scalar variables are used for tracking indices and lengths. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Longest Non-Decreasing Subarray After Replacing at Most One Element

> **Key idea:** We can segment the array into contiguous non-decreasing runs and use the lengths of adjacent runs to determine the maximum possible length when merging them via a single element replacement.

The algorithm iterates through the array by identifying maximal non-decreasing segments. For each segment starting at index l and ending at r with length len, it checks if it can be extended by either incrementing the current length by 1 or merging with the previous segment prev if the boundary conditions allow a valid replacement.

<details>
<summary>Walk through the approach</summary>

**Dry run**

nums = \[1, 2, 3, 1, 2\]. Segment 1: l=0, r=2, len=3, prev=0, ans=max(1, 4)=4. Segment 2: l=3, r=4, len=2, prev=3, ans=max(4, 3+2)=5. Final result is 4.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize pointers l to 0, ans to 1, and prev to 0."]
  step1["Find the end r of the current non-decreasing subarray starting at l."]
  step2["Calculate the current segment length as len = r - l + 1."]
  step3["Update ans considering a single element replacement within or extending the current segmen"]
  step4["Check if the current segment can be merged with the previous segment prev using one replac"]
  step5["Advance l to r + 1, update prev to len, and repeat until the end of the array."]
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

Performs a single pass through the array to collect segments, but requires careful index boundary checks for merging adjacent runs.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ikxvbmdlc3QgTm9uLURlY3JlYXNpbmcgU3ViYXJyYXkgQWZ0ZXIgUmVwbGFjaW5nIGF0IE1vc3QgT25lIEVsZW1lbnQiLCJkaWZmaWN1bHR5IjoiTWVkaXVtIiwib3ZlcnZpZXciOiJHaXZlbiBhbiBpbnRlZ2VyIGFycmF5IG51bXMsIGZpbmQgdGhlIG1heGltdW0gbGVuZ3RoIG9mIGEgbm9uLWRlY3JlYXNpbmcgc3ViYXJyYXkgYWZ0ZXIgcmVwbGFjaW5nIGF0IG1vc3Qgb25lIGVsZW1lbnQuIFRoZSBvdXRwdXQgaXMgYW4gaW50ZWdlciByZXByZXNlbnRpbmcgdGhpcyBtYXhpbXVtIGxlbmd0aC4iLCJub3RlcyI6eyJmZDI0MzdmZGVkMGMzNmJhYjUyOTk4OWY0ZTZkMGY0YmNkZGMwYWE5ZjkyNjc4MGRkZDg4MjY2NzEyM2Q2MTA4Ijp7InNjaGVtYSI6MiwibmFtZSI6Ikxvbmdlc3QgTm9uLURlY3JlYXNpbmcgU3ViYXJyYXkgQWZ0ZXIgUmVwbGFjaW5nIGF0IE1vc3QgT25lIEVsZW1lbnQiLCJwcm9ibGVtT3ZlcnZpZXciOiJHaXZlbiBhbiBpbnRlZ2VyIGFycmF5IG51bXMsIGZpbmQgdGhlIG1heGltdW0gbGVuZ3RoIG9mIGEgbm9uLWRlY3JlYXNpbmcgc3ViYXJyYXkgYWZ0ZXIgcmVwbGFjaW5nIGF0IG1vc3Qgb25lIGVsZW1lbnQuIFRoZSBvdXRwdXQgaXMgYW4gaW50ZWdlciByZXByZXNlbnRpbmcgdGhpcyBtYXhpbXVtIGxlbmd0aC4iLCJpZGVhIjoiV2UgY2FuIHNlZ21lbnQgdGhlIGFycmF5IGludG8gY29udGlndW91cyBub24tZGVjcmVhc2luZyBydW5zIGFuZCB1c2UgdGhlIGxlbmd0aHMgb2YgYWRqYWNlbnQgcnVucyB0byBkZXRlcm1pbmUgdGhlIG1heGltdW0gcG9zc2libGUgbGVuZ3RoIHdoZW4gbWVyZ2luZyB0aGVtIHZpYSBhIHNpbmdsZSBlbGVtZW50IHJlcGxhY2VtZW50LiIsImV4cGxhbmF0aW9uIjoiVGhlIGFsZ29yaXRobSBpdGVyYXRlcyB0aHJvdWdoIHRoZSBhcnJheSBieSBpZGVudGlmeWluZyBtYXhpbWFsIG5vbi1kZWNyZWFzaW5nIHNlZ21lbnRzLiBGb3IgZWFjaCBzZWdtZW50IHN0YXJ0aW5nIGF0IGluZGV4IGwgYW5kIGVuZGluZyBhdCByIHdpdGggbGVuZ3RoIGxlbiwgaXQgY2hlY2tzIGlmIGl0IGNhbiBiZSBleHRlbmRlZCBieSBlaXRoZXIgaW5jcmVtZW50aW5nIHRoZSBjdXJyZW50IGxlbmd0aCBieSAxIG9yIG1lcmdpbmcgd2l0aCB0aGUgcHJldmlvdXMgc2VnbWVudCBwcmV2IGlmIHRoZSBib3VuZGFyeSBjb25kaXRpb25zIGFsbG93IGEgdmFsaWQgcmVwbGFjZW1lbnQuIiwidHJhY2UiOiJudW1zID0gWzEsIDIsIDMsIDEsIDJdLiBTZWdtZW50IDE6IGw9MCwgcj0yLCBsZW49MywgcHJldj0wLCBhbnM9bWF4KDEsIDQpPTQuIFNlZ21lbnQgMjogbD0zLCByPTQsIGxlbj0yLCBwcmV2PTMsIGFucz1tYXgoNCwgMysyKT01LiBGaW5hbCByZXN1bHQgaXMgNC4iLCJ0aW1lIjoiTyhuKSB3aGVyZSBuIGlzIHRoZSBsZW5ndGggb2YgbnVtcywgYmVjYXVzZSBlYWNoIGVsZW1lbnQgaXMgdmlzaXRlZCBhIGNvbnN0YW50IG51bWJlciBvZiB0aW1lcy4iLCJzcGFjZSI6Ik8oMSkgYXV4aWxpYXJ5IHNwYWNlLCBhcyBvbmx5IGEgZmV3IHNjYWxhciB2YXJpYWJsZXMgYXJlIHVzZWQgZm9yIHRyYWNraW5nIGluZGljZXMgYW5kIGxlbmd0aHMuIiwidHJhZGVvZmYiOiJQZXJmb3JtcyBhIHNpbmdsZSBwYXNzIHRocm91Z2ggdGhlIGFycmF5IHRvIGNvbGxlY3Qgc2VnbWVudHMsIGJ1dCByZXF1aXJlcyBjYXJlZnVsIGluZGV4IGJvdW5kYXJ5IGNoZWNrcyBmb3IgbWVyZ2luZyBhZGphY2VudCBydW5zLiIsInN0ZXBzIjpbIkluaXRpYWxpemUgcG9pbnRlcnMgbCB0byAwLCBhbnMgdG8gMSwgYW5kIHByZXYgdG8gMC4iLCJGaW5kIHRoZSBlbmQgciBvZiB0aGUgY3VycmVudCBub24tZGVjcmVhc2luZyBzdWJhcnJheSBzdGFydGluZyBhdCBsLiIsIkNhbGN1bGF0ZSB0aGUgY3VycmVudCBzZWdtZW50IGxlbmd0aCBhcyBsZW4gPSByIC0gbCArIDEuIiwiVXBkYXRlIGFucyBjb25zaWRlcmluZyBhIHNpbmdsZSBlbGVtZW50IHJlcGxhY2VtZW50IHdpdGhpbiBvciBleHRlbmRpbmcgdGhlIGN1cnJlbnQgc2VnbWVuIiwiQ2hlY2sgaWYgdGhlIGN1cnJlbnQgc2VnbWVudCBjYW4gYmUgbWVyZ2VkIHdpdGggdGhlIHByZXZpb3VzIHNlZ21lbnQgcHJldiB1c2luZyBvbmUgcmVwbGFjIiwiQWR2YW5jZSBsIHRvIHIgKyAxLCB1cGRhdGUgcHJldiB0byBsZW4sIGFuZCByZXBlYXQgdW50aWwgdGhlIGVuZCBvZiB0aGUgYXJyYXkuIl19fX0= -->
<!-- lc-pusher:problem:end -->
