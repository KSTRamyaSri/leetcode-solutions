# Minimum Average Difference

<!-- lc-pusher:problem:start -->
## Problem brief

[Open on LeetCode](https://leetcode.com/problems/minimum-average-difference/) · **Difficulty not recorded** · **1** approach

Given an integer array nums, find the index where the absolute difference between the integer average of the first i + 1 elements and the integer average of the remaining elements is minimized. If there are ties, return the smallest index.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · minimumAverageDifference | Java | O(n) time complexity because we iterate through the array twice: once to compute the total sum and once to find the minimum average difference. | O(1) auxiliary space because only a few scalar variables are used regardless of the input array size. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · minimumAverageDifference

> **Key idea:** Precompute the total sum of the array and dynamically maintain the left and right prefix sums during a single iteration to compute averages in constant time.

The solution first calculates the total sum of all elements in nums. It then iterates through each index i, accumulating elements into a leftSum and deriving the rightSum as totalSum - leftSum. For each index, it computes the integer averages of the left and right partitions, calculates their absolute difference, and tracks the index that yields the minimum difference.

<details>
<summary>Walk through the approach</summary>

**Dry run**

nums = \[2, 5, 3\], totalSum = 10. i=0: leftSum=2, rightSum=8, leftAvg=2/1=2, rightAvg=8/2=4, diff=\|2-4\|=2, minDiff=2, minIndex=0. i=1: leftSum=7, rightSum=3, leftAvg=7/2=3, rightAvg=3/1=3, diff=\|3-3\|=0, minDiff=0, minIndex=1.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Calculate the total sum of all elements in the array."]
  step1["Initialize leftSum to 0, minDiff to maximum possible value, and minIndex to 0."]
  step2["Iterate through each index i from 0 to n - 1, updating leftSum and rightSum."]
  step3["Compute the left average and right average for the current index, handling the division-by"]
  step4["Compare the absolute difference of the averages with minDiff and update minDiff and minInd"]
  finish(["Done"])
  start --> step0 --> step1 --> step2 --> step3 --> step4 --> finish
```

**Trade-off**

Requires long integers to prevent overflow during sum calculations when array elements and lengths are large.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ik1pbmltdW0gQXZlcmFnZSBEaWZmZXJlbmNlIiwiZGlmZmljdWx0eSI6IiIsIm92ZXJ2aWV3IjoiR2l2ZW4gYW4gaW50ZWdlciBhcnJheSBudW1zLCBmaW5kIHRoZSBpbmRleCB3aGVyZSB0aGUgYWJzb2x1dGUgZGlmZmVyZW5jZSBiZXR3ZWVuIHRoZSBpbnRlZ2VyIGF2ZXJhZ2Ugb2YgdGhlIGZpcnN0IGkgKyAxIGVsZW1lbnRzIGFuZCB0aGUgaW50ZWdlciBhdmVyYWdlIG9mIHRoZSByZW1haW5pbmcgZWxlbWVudHMgaXMgbWluaW1pemVkLiBJZiB0aGVyZSBhcmUgdGllcywgcmV0dXJuIHRoZSBzbWFsbGVzdCBpbmRleC4iLCJub3RlcyI6eyJiZTEzMTEzNGU1MDg0NGIxMjI0NTNiMGU2NWFhOTY2ZmUxMWQ4N2RhMGIyYjYxZjQ4OWFlMTg0YjdmYjQ5MjY5Ijp7InNjaGVtYSI6MiwibmFtZSI6Im1pbmltdW1BdmVyYWdlRGlmZmVyZW5jZSIsInByb2JsZW1PdmVydmlldyI6IkdpdmVuIGFuIGludGVnZXIgYXJyYXkgbnVtcywgZmluZCB0aGUgaW5kZXggd2hlcmUgdGhlIGFic29sdXRlIGRpZmZlcmVuY2UgYmV0d2VlbiB0aGUgaW50ZWdlciBhdmVyYWdlIG9mIHRoZSBmaXJzdCBpICsgMSBlbGVtZW50cyBhbmQgdGhlIGludGVnZXIgYXZlcmFnZSBvZiB0aGUgcmVtYWluaW5nIGVsZW1lbnRzIGlzIG1pbmltaXplZC4gSWYgdGhlcmUgYXJlIHRpZXMsIHJldHVybiB0aGUgc21hbGxlc3QgaW5kZXguIiwiaWRlYSI6IlByZWNvbXB1dGUgdGhlIHRvdGFsIHN1bSBvZiB0aGUgYXJyYXkgYW5kIGR5bmFtaWNhbGx5IG1haW50YWluIHRoZSBsZWZ0IGFuZCByaWdodCBwcmVmaXggc3VtcyBkdXJpbmcgYSBzaW5nbGUgaXRlcmF0aW9uIHRvIGNvbXB1dGUgYXZlcmFnZXMgaW4gY29uc3RhbnQgdGltZS4iLCJleHBsYW5hdGlvbiI6IlRoZSBzb2x1dGlvbiBmaXJzdCBjYWxjdWxhdGVzIHRoZSB0b3RhbCBzdW0gb2YgYWxsIGVsZW1lbnRzIGluIG51bXMuIEl0IHRoZW4gaXRlcmF0ZXMgdGhyb3VnaCBlYWNoIGluZGV4IGksIGFjY3VtdWxhdGluZyBlbGVtZW50cyBpbnRvIGEgbGVmdFN1bSBhbmQgZGVyaXZpbmcgdGhlIHJpZ2h0U3VtIGFzIHRvdGFsU3VtIC0gbGVmdFN1bS4gRm9yIGVhY2ggaW5kZXgsIGl0IGNvbXB1dGVzIHRoZSBpbnRlZ2VyIGF2ZXJhZ2VzIG9mIHRoZSBsZWZ0IGFuZCByaWdodCBwYXJ0aXRpb25zLCBjYWxjdWxhdGVzIHRoZWlyIGFic29sdXRlIGRpZmZlcmVuY2UsIGFuZCB0cmFja3MgdGhlIGluZGV4IHRoYXQgeWllbGRzIHRoZSBtaW5pbXVtIGRpZmZlcmVuY2UuIiwidHJhY2UiOiJudW1zID0gWzIsIDUsIDNdLCB0b3RhbFN1bSA9IDEwLiBpPTA6IGxlZnRTdW09MiwgcmlnaHRTdW09OCwgbGVmdEF2Zz0yLzE9MiwgcmlnaHRBdmc9OC8yPTQsIGRpZmY9fDItNHw9MiwgbWluRGlmZj0yLCBtaW5JbmRleD0wLiBpPTE6IGxlZnRTdW09NywgcmlnaHRTdW09MywgbGVmdEF2Zz03LzI9MywgcmlnaHRBdmc9My8xPTMsIGRpZmY9fDMtM3w9MCwgbWluRGlmZj0wLCBtaW5JbmRleD0xLiIsInRpbWUiOiJPKG4pIHRpbWUgY29tcGxleGl0eSBiZWNhdXNlIHdlIGl0ZXJhdGUgdGhyb3VnaCB0aGUgYXJyYXkgdHdpY2U6IG9uY2UgdG8gY29tcHV0ZSB0aGUgdG90YWwgc3VtIGFuZCBvbmNlIHRvIGZpbmQgdGhlIG1pbmltdW0gYXZlcmFnZSBkaWZmZXJlbmNlLiIsInNwYWNlIjoiTygxKSBhdXhpbGlhcnkgc3BhY2UgYmVjYXVzZSBvbmx5IGEgZmV3IHNjYWxhciB2YXJpYWJsZXMgYXJlIHVzZWQgcmVnYXJkbGVzcyBvZiB0aGUgaW5wdXQgYXJyYXkgc2l6ZS4iLCJ0cmFkZW9mZiI6IlJlcXVpcmVzIGxvbmcgaW50ZWdlcnMgdG8gcHJldmVudCBvdmVyZmxvdyBkdXJpbmcgc3VtIGNhbGN1bGF0aW9ucyB3aGVuIGFycmF5IGVsZW1lbnRzIGFuZCBsZW5ndGhzIGFyZSBsYXJnZS4iLCJzdGVwcyI6WyJDYWxjdWxhdGUgdGhlIHRvdGFsIHN1bSBvZiBhbGwgZWxlbWVudHMgaW4gdGhlIGFycmF5LiIsIkluaXRpYWxpemUgbGVmdFN1bSB0byAwLCBtaW5EaWZmIHRvIG1heGltdW0gcG9zc2libGUgdmFsdWUsIGFuZCBtaW5JbmRleCB0byAwLiIsIkl0ZXJhdGUgdGhyb3VnaCBlYWNoIGluZGV4IGkgZnJvbSAwIHRvIG4gLSAxLCB1cGRhdGluZyBsZWZ0U3VtIGFuZCByaWdodFN1bS4iLCJDb21wdXRlIHRoZSBsZWZ0IGF2ZXJhZ2UgYW5kIHJpZ2h0IGF2ZXJhZ2UgZm9yIHRoZSBjdXJyZW50IGluZGV4LCBoYW5kbGluZyB0aGUgZGl2aXNpb24tYnkiLCJDb21wYXJlIHRoZSBhYnNvbHV0ZSBkaWZmZXJlbmNlIG9mIHRoZSBhdmVyYWdlcyB3aXRoIG1pbkRpZmYgYW5kIHVwZGF0ZSBtaW5EaWZmIGFuZCBtaW5JbmQiXX19fQ== -->
<!-- lc-pusher:problem:end -->
