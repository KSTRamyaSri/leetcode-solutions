# Minimum Average Difference

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 2](https://img.shields.io/badge/Approaches-2-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/minimum-average-difference/) · **2** approaches · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given an integer array nums, find the index where the absolute difference between the integer average of the first i + 1 elements and the integer average of the remaining elements is minimized. If there are ties, return the smallest index.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · minimumAverageDifference | Java | O(n) where n is the length of nums, because we iterate through the array twice (once for total sum, once for average calculation). | O(1) auxiliary space, as only a few scalar variables are used regardless of input size. |
| 2 · minimumAverageDifference | Java | O(n) where n is the length of nums, because we make two linear passes through the array. | O(n) auxiliary space for the prefix sum array of size n. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · minimumAverageDifference

> **Key idea:** Compute the total sum once, then iterate through each index to maintain a running left sum and calculate the right sum in O(1) time.

The solution first calculates the total sum of all elements in the array. It then loops through each index i, accumulating the left sum and deriving the right sum by subtracting the left sum from the total sum. For each index, it computes the integer averages of both partitions, finds their absolute difference, and tracks the index that yields the minimum difference.

<details>
<summary>Walk through the approach</summary>

**Dry run**

nums = \[2, 5, 3\], totalSum = 10. i=0: leftSum=2, rightSum=8, leftAvg=2/1=2, rightAvg=8/2=4, diff=\|2-4\|=2, minDiff=2, minIndex=0. i=1: leftSum=7, rightSum=3, leftAvg=7/2=3, rightAvg=3/1=3, diff=\|3-3\|=0, minDiff=0, minIndex=1.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Compute the total sum of all elements in nums."]
  step1["Initialize leftSum to 0, minDiff to maximum value, and minIndex to 0."]
  step2["Iterate through each index i, adding nums i to leftSum."]
  step3["Calculate rightSum as totalSum minus leftSum."]
  step4["Compute left average and right average, handling the zero divisor case for the last index."]
  step5["Update minDiff and minIndex if the current absolute difference is strictly less than minDi"]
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

Requires using 64-bit integers (long) to prevent overflow during sum calculations when array elements and lengths are large.

</details>

#### Approach 2 · minimumAverageDifference

> **Key idea:** Precompute prefix sums to calculate left and right subset averages in constant time for every possible index split.

The solution first constructs a prefix sum array using 64-bit integers to prevent overflow during sum calculations. It then iterates through each index i, computes the prefix sum for the left partition and the remaining sum for the right partition, divides by their respective counts using integer division, and tracks the index that yields the smallest absolute difference.

<details>
<summary>Walk through the approach</summary>

**Dry run**

nums = \[2, 5, 3\], prefix = \[2, 7, 10\], totalSum = 10. i=0: leftAvg=2/1=2, right=10-2=8, rightAvg=8/2=4, diff=\|2-4\|=2. i=1: leftAvg=7/2=3, right=10-7=3, rightAvg=3/1=3, diff=\|3-3\|=0. i=2: leftAvg=10/3=3, right=10-10=0, rightAvg=0, diff=\|3-0\|=3. Minimum diff is 0 at index 1.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Compute the prefix sum array for nums."]
  step1["Initialize totalSum as the sum of all elements."]
  step2["Initialize minDiff to maximum possible value and minIndex to 0."]
  step3["Loop through each index i from 0 to n-1."]
  step4["Calculate left and right integer averages using prefix sums."]
  step5["Update minIndex if the current absolute difference is strictly less than minDiff."]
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

Precomputing prefix sums uses O(n) extra space but avoids redundant O(n) range sum queries for each index.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ik1pbmltdW0gQXZlcmFnZSBEaWZmZXJlbmNlIiwiZGlmZmljdWx0eSI6Ik1lZGl1bSIsIm92ZXJ2aWV3IjoiR2l2ZW4gYW4gaW50ZWdlciBhcnJheSBudW1zLCBmaW5kIHRoZSBpbmRleCB3aGVyZSB0aGUgYWJzb2x1dGUgZGlmZmVyZW5jZSBiZXR3ZWVuIHRoZSBpbnRlZ2VyIGF2ZXJhZ2Ugb2YgdGhlIGZpcnN0IGkgKyAxIGVsZW1lbnRzIGFuZCB0aGUgaW50ZWdlciBhdmVyYWdlIG9mIHRoZSByZW1haW5pbmcgZWxlbWVudHMgaXMgbWluaW1pemVkLiBJZiB0aGVyZSBhcmUgdGllcywgcmV0dXJuIHRoZSBzbWFsbGVzdCBpbmRleC4iLCJub3RlcyI6eyJiZTEzMTEzNGU1MDg0NGIxMjI0NTNiMGU2NWFhOTY2ZmUxMWQ4N2RhMGIyYjYxZjQ4OWFlMTg0YjdmYjQ5MjY5Ijp7InNjaGVtYSI6MiwibmFtZSI6Im1pbmltdW1BdmVyYWdlRGlmZmVyZW5jZSIsInByb2JsZW1PdmVydmlldyI6IkdpdmVuIGFuIGludGVnZXIgYXJyYXkgbnVtcywgZmluZCB0aGUgaW5kZXggd2hlcmUgdGhlIGFic29sdXRlIGRpZmZlcmVuY2UgYmV0d2VlbiB0aGUgaW50ZWdlciBhdmVyYWdlIG9mIHRoZSBmaXJzdCBpICsgMSBlbGVtZW50cyBhbmQgdGhlIGludGVnZXIgYXZlcmFnZSBvZiB0aGUgcmVtYWluaW5nIGVsZW1lbnRzIGlzIG1pbmltaXplZC4gSWYgdGhlcmUgYXJlIHRpZXMsIHJldHVybiB0aGUgc21hbGxlc3QgaW5kZXguIiwiaWRlYSI6IkNvbXB1dGUgdGhlIHRvdGFsIHN1bSBvbmNlLCB0aGVuIGl0ZXJhdGUgdGhyb3VnaCBlYWNoIGluZGV4IHRvIG1haW50YWluIGEgcnVubmluZyBsZWZ0IHN1bSBhbmQgY2FsY3VsYXRlIHRoZSByaWdodCBzdW0gaW4gTygxKSB0aW1lLiIsImV4cGxhbmF0aW9uIjoiVGhlIHNvbHV0aW9uIGZpcnN0IGNhbGN1bGF0ZXMgdGhlIHRvdGFsIHN1bSBvZiBhbGwgZWxlbWVudHMgaW4gdGhlIGFycmF5LiBJdCB0aGVuIGxvb3BzIHRocm91Z2ggZWFjaCBpbmRleCBpLCBhY2N1bXVsYXRpbmcgdGhlIGxlZnQgc3VtIGFuZCBkZXJpdmluZyB0aGUgcmlnaHQgc3VtIGJ5IHN1YnRyYWN0aW5nIHRoZSBsZWZ0IHN1bSBmcm9tIHRoZSB0b3RhbCBzdW0uIEZvciBlYWNoIGluZGV4LCBpdCBjb21wdXRlcyB0aGUgaW50ZWdlciBhdmVyYWdlcyBvZiBib3RoIHBhcnRpdGlvbnMsIGZpbmRzIHRoZWlyIGFic29sdXRlIGRpZmZlcmVuY2UsIGFuZCB0cmFja3MgdGhlIGluZGV4IHRoYXQgeWllbGRzIHRoZSBtaW5pbXVtIGRpZmZlcmVuY2UuIiwidHJhY2UiOiJudW1zID0gWzIsIDUsIDNdLCB0b3RhbFN1bSA9IDEwLiBpPTA6IGxlZnRTdW09MiwgcmlnaHRTdW09OCwgbGVmdEF2Zz0yLzE9MiwgcmlnaHRBdmc9OC8yPTQsIGRpZmY9fDItNHw9MiwgbWluRGlmZj0yLCBtaW5JbmRleD0wLiBpPTE6IGxlZnRTdW09NywgcmlnaHRTdW09MywgbGVmdEF2Zz03LzI9MywgcmlnaHRBdmc9My8xPTMsIGRpZmY9fDMtM3w9MCwgbWluRGlmZj0wLCBtaW5JbmRleD0xLiIsInRpbWUiOiJPKG4pIHdoZXJlIG4gaXMgdGhlIGxlbmd0aCBvZiBudW1zLCBiZWNhdXNlIHdlIGl0ZXJhdGUgdGhyb3VnaCB0aGUgYXJyYXkgdHdpY2UgKG9uY2UgZm9yIHRvdGFsIHN1bSwgb25jZSBmb3IgYXZlcmFnZSBjYWxjdWxhdGlvbikuIiwic3BhY2UiOiJPKDEpIGF1eGlsaWFyeSBzcGFjZSwgYXMgb25seSBhIGZldyBzY2FsYXIgdmFyaWFibGVzIGFyZSB1c2VkIHJlZ2FyZGxlc3Mgb2YgaW5wdXQgc2l6ZS4iLCJ0cmFkZW9mZiI6IlJlcXVpcmVzIHVzaW5nIDY0LWJpdCBpbnRlZ2VycyAobG9uZykgdG8gcHJldmVudCBvdmVyZmxvdyBkdXJpbmcgc3VtIGNhbGN1bGF0aW9ucyB3aGVuIGFycmF5IGVsZW1lbnRzIGFuZCBsZW5ndGhzIGFyZSBsYXJnZS4iLCJzdGVwcyI6WyJDb21wdXRlIHRoZSB0b3RhbCBzdW0gb2YgYWxsIGVsZW1lbnRzIGluIG51bXMuIiwiSW5pdGlhbGl6ZSBsZWZ0U3VtIHRvIDAsIG1pbkRpZmYgdG8gbWF4aW11bSB2YWx1ZSwgYW5kIG1pbkluZGV4IHRvIDAuIiwiSXRlcmF0ZSB0aHJvdWdoIGVhY2ggaW5kZXggaSwgYWRkaW5nIG51bXNbaV0gdG8gbGVmdFN1bS4iLCJDYWxjdWxhdGUgcmlnaHRTdW0gYXMgdG90YWxTdW0gbWludXMgbGVmdFN1bS4iLCJDb21wdXRlIGxlZnQgYXZlcmFnZSBhbmQgcmlnaHQgYXZlcmFnZSwgaGFuZGxpbmcgdGhlIHplcm8gZGl2aXNvciBjYXNlIGZvciB0aGUgbGFzdCBpbmRleC4iLCJVcGRhdGUgbWluRGlmZiBhbmQgbWluSW5kZXggaWYgdGhlIGN1cnJlbnQgYWJzb2x1dGUgZGlmZmVyZW5jZSBpcyBzdHJpY3RseSBsZXNzIHRoYW4gbWluRGkiXX0sImYxY2NkMjM0ODA3ODg5OTgzODVlZGZlNGQxOTVkYThkNTNlMDYxZTEwMDc2ZTMzY2E4MzgyOWZlZGQ2YWNiYzMiOnsic2NoZW1hIjoyLCJuYW1lIjoibWluaW11bUF2ZXJhZ2VEaWZmZXJlbmNlIiwicHJvYmxlbU92ZXJ2aWV3IjoiR2l2ZW4gYW4gaW50ZWdlciBhcnJheSBudW1zLCBmaW5kIHRoZSBpbmRleCB3aGVyZSB0aGUgYWJzb2x1dGUgZGlmZmVyZW5jZSBiZXR3ZWVuIHRoZSBpbnRlZ2VyIGF2ZXJhZ2Ugb2YgdGhlIHByZWZpeCBhbmQgdGhlIGludGVnZXIgYXZlcmFnZSBvZiB0aGUgc3VmZml4IGlzIG1pbmltaXplZC4gUmV0dXJuIHRoZSBpbmRleCB3aXRoIHRoaXMgbWluaW11bSBhdmVyYWdlIGRpZmZlcmVuY2UsIGJyZWFraW5nIHRpZXMgYnkgcmV0dXJuaW5nIHRoZSBzbWFsbGVzdCBpbmRleC4iLCJpZGVhIjoiUHJlY29tcHV0ZSBwcmVmaXggc3VtcyB0byBjYWxjdWxhdGUgbGVmdCBhbmQgcmlnaHQgc3Vic2V0IGF2ZXJhZ2VzIGluIGNvbnN0YW50IHRpbWUgZm9yIGV2ZXJ5IHBvc3NpYmxlIGluZGV4IHNwbGl0LiIsImV4cGxhbmF0aW9uIjoiVGhlIHNvbHV0aW9uIGZpcnN0IGNvbnN0cnVjdHMgYSBwcmVmaXggc3VtIGFycmF5IHVzaW5nIDY0LWJpdCBpbnRlZ2VycyB0byBwcmV2ZW50IG92ZXJmbG93IGR1cmluZyBzdW0gY2FsY3VsYXRpb25zLiBJdCB0aGVuIGl0ZXJhdGVzIHRocm91Z2ggZWFjaCBpbmRleCBpLCBjb21wdXRlcyB0aGUgcHJlZml4IHN1bSBmb3IgdGhlIGxlZnQgcGFydGl0aW9uIGFuZCB0aGUgcmVtYWluaW5nIHN1bSBmb3IgdGhlIHJpZ2h0IHBhcnRpdGlvbiwgZGl2aWRlcyBieSB0aGVpciByZXNwZWN0aXZlIGNvdW50cyB1c2luZyBpbnRlZ2VyIGRpdmlzaW9uLCBhbmQgdHJhY2tzIHRoZSBpbmRleCB0aGF0IHlpZWxkcyB0aGUgc21hbGxlc3QgYWJzb2x1dGUgZGlmZmVyZW5jZS4iLCJ0cmFjZSI6Im51bXMgPSBbMiwgNSwgM10sIHByZWZpeCA9IFsyLCA3LCAxMF0sIHRvdGFsU3VtID0gMTAuIGk9MDogbGVmdEF2Zz0yLzE9MiwgcmlnaHQ9MTAtMj04LCByaWdodEF2Zz04LzI9NCwgZGlmZj18Mi00fD0yLiBpPTE6IGxlZnRBdmc9Ny8yPTMsIHJpZ2h0PTEwLTc9MywgcmlnaHRBdmc9My8xPTMsIGRpZmY9fDMtM3w9MC4gaT0yOiBsZWZ0QXZnPTEwLzM9MywgcmlnaHQ9MTAtMTA9MCwgcmlnaHRBdmc9MCwgZGlmZj18My0wfD0zLiBNaW5pbXVtIGRpZmYgaXMgMCBhdCBpbmRleCAxLiIsInRpbWUiOiJPKG4pIHdoZXJlIG4gaXMgdGhlIGxlbmd0aCBvZiBudW1zLCBiZWNhdXNlIHdlIG1ha2UgdHdvIGxpbmVhciBwYXNzZXMgdGhyb3VnaCB0aGUgYXJyYXkuIiwic3BhY2UiOiJPKG4pIGF1eGlsaWFyeSBzcGFjZSBmb3IgdGhlIHByZWZpeCBzdW0gYXJyYXkgb2Ygc2l6ZSBuLiIsInRyYWRlb2ZmIjoiUHJlY29tcHV0aW5nIHByZWZpeCBzdW1zIHVzZXMgTyhuKSBleHRyYSBzcGFjZSBidXQgYXZvaWRzIHJlZHVuZGFudCBPKG4pIHJhbmdlIHN1bSBxdWVyaWVzIGZvciBlYWNoIGluZGV4LiIsInN0ZXBzIjpbIkNvbXB1dGUgdGhlIHByZWZpeCBzdW0gYXJyYXkgZm9yIG51bXMuIiwiSW5pdGlhbGl6ZSB0b3RhbFN1bSBhcyB0aGUgc3VtIG9mIGFsbCBlbGVtZW50cy4iLCJJbml0aWFsaXplIG1pbkRpZmYgdG8gbWF4aW11bSBwb3NzaWJsZSB2YWx1ZSBhbmQgbWluSW5kZXggdG8gMC4iLCJMb29wIHRocm91Z2ggZWFjaCBpbmRleCBpIGZyb20gMCB0byBuLTEuIiwiQ2FsY3VsYXRlIGxlZnQgYW5kIHJpZ2h0IGludGVnZXIgYXZlcmFnZXMgdXNpbmcgcHJlZml4IHN1bXMuIiwiVXBkYXRlIG1pbkluZGV4IGlmIHRoZSBjdXJyZW50IGFic29sdXRlIGRpZmZlcmVuY2UgaXMgc3RyaWN0bHkgbGVzcyB0aGFuIG1pbkRpZmYuIl19fX0= -->
<!-- lc-pusher:problem:end -->
