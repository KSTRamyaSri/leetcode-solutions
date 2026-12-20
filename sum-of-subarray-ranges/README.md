# Sum of Subarray Ranges

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/sum-of-subarray-ranges/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given an integer array, calculate the sum of the difference between the maximum and minimum elements across all possible contiguous subarrays. The output is a single long integer representing this total sum.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Sum of Subarray Ranges | Java | O(n^2) where n is the length of nums, because of the nested loops evaluating all pairs of start and end indices. | O(1) auxiliary space, as only a few primitive variables are used for tracking indices, minimums, maximums, and the running sum. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Sum of Subarray Ranges

> **Key idea:** Iterate through every possible starting index of a subarray, expand the subarray to the right while tracking the running minimum and maximum values, and add their difference to a total sum.

The implementation uses a nested loop structure. The outer loop fixes the left boundary i of the subarray, and the inner loop extends the right boundary j from i to the end of the array, updating the local minimum and maximum values on the fly to compute each subarray range.

<details>
<summary>Walk through the approach</summary>

**Dry run**

nums = \[1, 2, 3\], i = 0: j=0 -  min=1, max=1, sum=0; j=1 -  min=1, max=2, sum=1; j=2 -  min=1, max=3, sum=3. Total accumulates across all i.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize sum to 0 and get the length n of nums."]
  step1["Loop i from 0 to n-1 to set the start of the subarray."]
  step2["Initialize minVal and maxVal to nums i at the start of each outer loop iteration."]
  step3["Loop j from i to n-1 to extend the subarray and update minVal and maxVal."]
  step4["Add the difference between maxVal and minVal to sum."]
  step5["Return the final accumulated sum."]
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

The brute-force O(n^2) approach is simple to implement but inefficient for large arrays, whereas a monotonic stack approach could achieve O(n) time.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IlN1bSBvZiBTdWJhcnJheSBSYW5nZXMiLCJkaWZmaWN1bHR5IjoiTWVkaXVtIiwib3ZlcnZpZXciOiJHaXZlbiBhbiBpbnRlZ2VyIGFycmF5LCBjYWxjdWxhdGUgdGhlIHN1bSBvZiB0aGUgZGlmZmVyZW5jZSBiZXR3ZWVuIHRoZSBtYXhpbXVtIGFuZCBtaW5pbXVtIGVsZW1lbnRzIGFjcm9zcyBhbGwgcG9zc2libGUgY29udGlndW91cyBzdWJhcnJheXMuIFRoZSBvdXRwdXQgaXMgYSBzaW5nbGUgbG9uZyBpbnRlZ2VyIHJlcHJlc2VudGluZyB0aGlzIHRvdGFsIHN1bS4iLCJub3RlcyI6eyI4NTYxMGFiM2ZkNTNkZDk0YWM3YjRiNjE0NDgxMzdkMTViM2EzYjFhZWVjNGI4YjE4ODc2MDRkOWE3MjY5NDY0Ijp7InNjaGVtYSI6MiwibmFtZSI6IlN1bSBvZiBTdWJhcnJheSBSYW5nZXMiLCJwcm9ibGVtT3ZlcnZpZXciOiJHaXZlbiBhbiBpbnRlZ2VyIGFycmF5LCBjYWxjdWxhdGUgdGhlIHN1bSBvZiB0aGUgZGlmZmVyZW5jZSBiZXR3ZWVuIHRoZSBtYXhpbXVtIGFuZCBtaW5pbXVtIGVsZW1lbnRzIGFjcm9zcyBhbGwgcG9zc2libGUgY29udGlndW91cyBzdWJhcnJheXMuIFRoZSBvdXRwdXQgaXMgYSBzaW5nbGUgbG9uZyBpbnRlZ2VyIHJlcHJlc2VudGluZyB0aGlzIHRvdGFsIHN1bS4iLCJpZGVhIjoiSXRlcmF0ZSB0aHJvdWdoIGV2ZXJ5IHBvc3NpYmxlIHN0YXJ0aW5nIGluZGV4IG9mIGEgc3ViYXJyYXksIGV4cGFuZCB0aGUgc3ViYXJyYXkgdG8gdGhlIHJpZ2h0IHdoaWxlIHRyYWNraW5nIHRoZSBydW5uaW5nIG1pbmltdW0gYW5kIG1heGltdW0gdmFsdWVzLCBhbmQgYWRkIHRoZWlyIGRpZmZlcmVuY2UgdG8gYSB0b3RhbCBzdW0uIiwiZXhwbGFuYXRpb24iOiJUaGUgaW1wbGVtZW50YXRpb24gdXNlcyBhIG5lc3RlZCBsb29wIHN0cnVjdHVyZS4gVGhlIG91dGVyIGxvb3AgZml4ZXMgdGhlIGxlZnQgYm91bmRhcnkgaSBvZiB0aGUgc3ViYXJyYXksIGFuZCB0aGUgaW5uZXIgbG9vcCBleHRlbmRzIHRoZSByaWdodCBib3VuZGFyeSBqIGZyb20gaSB0byB0aGUgZW5kIG9mIHRoZSBhcnJheSwgdXBkYXRpbmcgdGhlIGxvY2FsIG1pbmltdW0gYW5kIG1heGltdW0gdmFsdWVzIG9uIHRoZSBmbHkgdG8gY29tcHV0ZSBlYWNoIHN1YmFycmF5IHJhbmdlLiIsInRyYWNlIjoibnVtcyA9IFsxLCAyLCAzXSwgaSA9IDA6IGo9MCAtPiBtaW49MSwgbWF4PTEsIHN1bT0wOyBqPTEgLT4gbWluPTEsIG1heD0yLCBzdW09MTsgaj0yIC0+IG1pbj0xLCBtYXg9Mywgc3VtPTMuIFRvdGFsIGFjY3VtdWxhdGVzIGFjcm9zcyBhbGwgaS4iLCJ0aW1lIjoiTyhuXjIpIHdoZXJlIG4gaXMgdGhlIGxlbmd0aCBvZiBudW1zLCBiZWNhdXNlIG9mIHRoZSBuZXN0ZWQgbG9vcHMgZXZhbHVhdGluZyBhbGwgcGFpcnMgb2Ygc3RhcnQgYW5kIGVuZCBpbmRpY2VzLiIsInNwYWNlIjoiTygxKSBhdXhpbGlhcnkgc3BhY2UsIGFzIG9ubHkgYSBmZXcgcHJpbWl0aXZlIHZhcmlhYmxlcyBhcmUgdXNlZCBmb3IgdHJhY2tpbmcgaW5kaWNlcywgbWluaW11bXMsIG1heGltdW1zLCBhbmQgdGhlIHJ1bm5pbmcgc3VtLiIsInRyYWRlb2ZmIjoiVGhlIGJydXRlLWZvcmNlIE8obl4yKSBhcHByb2FjaCBpcyBzaW1wbGUgdG8gaW1wbGVtZW50IGJ1dCBpbmVmZmljaWVudCBmb3IgbGFyZ2UgYXJyYXlzLCB3aGVyZWFzIGEgbW9ub3RvbmljIHN0YWNrIGFwcHJvYWNoIGNvdWxkIGFjaGlldmUgTyhuKSB0aW1lLiIsInN0ZXBzIjpbIkluaXRpYWxpemUgc3VtIHRvIDAgYW5kIGdldCB0aGUgbGVuZ3RoIG4gb2YgbnVtcy4iLCJMb29wIGkgZnJvbSAwIHRvIG4tMSB0byBzZXQgdGhlIHN0YXJ0IG9mIHRoZSBzdWJhcnJheS4iLCJJbml0aWFsaXplIG1pblZhbCBhbmQgbWF4VmFsIHRvIG51bXNbaV0gYXQgdGhlIHN0YXJ0IG9mIGVhY2ggb3V0ZXIgbG9vcCBpdGVyYXRpb24uIiwiTG9vcCBqIGZyb20gaSB0byBuLTEgdG8gZXh0ZW5kIHRoZSBzdWJhcnJheSBhbmQgdXBkYXRlIG1pblZhbCBhbmQgbWF4VmFsLiIsIkFkZCB0aGUgZGlmZmVyZW5jZSBiZXR3ZWVuIG1heFZhbCBhbmQgbWluVmFsIHRvIHN1bS4iLCJSZXR1cm4gdGhlIGZpbmFsIGFjY3VtdWxhdGVkIHN1bS4iXX19fQ== -->
<!-- lc-pusher:problem:end -->
