# Replace Elements in an Array

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/replace-elements-in-an-array/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given an array of distinct integers and a list of replacement operations, return the array after applying all replacements. Each operation replaces a specific existing value with a new value.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Replace Elements in an Array | Java | O(n + m), where n is the length of nums and m is the number of operations, because building the map takes O(n) and processing m operations takes O(1) time each. | O(n) auxiliary space for the HashMap storing n distinct element-to-index mappings. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Replace Elements in an Array

> **Key idea:** Maintain a hash map from each value to its current index in the array to perform lookups and updates in constant time.

The solution first populates a HashMap mapping each number in nums to its index. Then, for each operation, it retrieves the index of the old value, updates the array at that index with the new value, removes the old value from the map, and inserts the new value mapped to that same index.

<details>
<summary>Walk through the approach</summary>

**Dry run**

nums = \[1, 2\], operations = \[\[1, 3\], \[2, 1\]\]. Map starts as {1:0, 2:1}. Op \[1, 3\]: index of 1 is 0, nums\[0\] = 3, map becomes {2:1, 3:0}. Op \[2, 1\]: index of 2 is 1, nums\[1\] = 1, map becomes {3:0, 1:1}. Final nums = \[3, 1\].

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize a HashMap to store the mapping from each number in nums to its index."]
  step1["Iterate through nums to populate the map with initial positions."]
  step2["Iterate through each operation to find the index of the old value using the map."]
  step3["Update the array at the retrieved index with the new value."]
  step4["Update the map by removing the old value and inserting the new value with the same index."]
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

Requires extra memory for the hash map to achieve O(1) lookups instead of scanning the array linearly for each operation.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IlJlcGxhY2UgRWxlbWVudHMgaW4gYW4gQXJyYXkiLCJkaWZmaWN1bHR5IjoiTWVkaXVtIiwib3ZlcnZpZXciOiJHaXZlbiBhbiBhcnJheSBvZiBkaXN0aW5jdCBpbnRlZ2VycyBhbmQgYSBsaXN0IG9mIHJlcGxhY2VtZW50IG9wZXJhdGlvbnMsIHJldHVybiB0aGUgYXJyYXkgYWZ0ZXIgYXBwbHlpbmcgYWxsIHJlcGxhY2VtZW50cy4gRWFjaCBvcGVyYXRpb24gcmVwbGFjZXMgYSBzcGVjaWZpYyBleGlzdGluZyB2YWx1ZSB3aXRoIGEgbmV3IHZhbHVlLiIsIm5vdGVzIjp7IjVkNmZlYmUwMWVmOTMxOTQ1YWYxMmYwYWJkM2Y1NzExMGJmOTA5OWJlZDUwYmEyNjZiNzlmMzcyOGY4Yzg5YmIiOnsic2NoZW1hIjoyLCJuYW1lIjoiUmVwbGFjZSBFbGVtZW50cyBpbiBhbiBBcnJheSIsInByb2JsZW1PdmVydmlldyI6IkdpdmVuIGFuIGFycmF5IG9mIGRpc3RpbmN0IGludGVnZXJzIGFuZCBhIGxpc3Qgb2YgcmVwbGFjZW1lbnQgb3BlcmF0aW9ucywgcmV0dXJuIHRoZSBhcnJheSBhZnRlciBhcHBseWluZyBhbGwgcmVwbGFjZW1lbnRzLiBFYWNoIG9wZXJhdGlvbiByZXBsYWNlcyBhIHNwZWNpZmljIGV4aXN0aW5nIHZhbHVlIHdpdGggYSBuZXcgdmFsdWUuIiwiaWRlYSI6Ik1haW50YWluIGEgaGFzaCBtYXAgZnJvbSBlYWNoIHZhbHVlIHRvIGl0cyBjdXJyZW50IGluZGV4IGluIHRoZSBhcnJheSB0byBwZXJmb3JtIGxvb2t1cHMgYW5kIHVwZGF0ZXMgaW4gY29uc3RhbnQgdGltZS4iLCJleHBsYW5hdGlvbiI6IlRoZSBzb2x1dGlvbiBmaXJzdCBwb3B1bGF0ZXMgYSBIYXNoTWFwIG1hcHBpbmcgZWFjaCBudW1iZXIgaW4gbnVtcyB0byBpdHMgaW5kZXguIFRoZW4sIGZvciBlYWNoIG9wZXJhdGlvbiwgaXQgcmV0cmlldmVzIHRoZSBpbmRleCBvZiB0aGUgb2xkIHZhbHVlLCB1cGRhdGVzIHRoZSBhcnJheSBhdCB0aGF0IGluZGV4IHdpdGggdGhlIG5ldyB2YWx1ZSwgcmVtb3ZlcyB0aGUgb2xkIHZhbHVlIGZyb20gdGhlIG1hcCwgYW5kIGluc2VydHMgdGhlIG5ldyB2YWx1ZSBtYXBwZWQgdG8gdGhhdCBzYW1lIGluZGV4LiIsInRyYWNlIjoibnVtcyA9IFsxLCAyXSwgb3BlcmF0aW9ucyA9IFtbMSwgM10sIFsyLCAxXV0uIE1hcCBzdGFydHMgYXMgezE6MCwgMjoxfS4gT3AgWzEsIDNdOiBpbmRleCBvZiAxIGlzIDAsIG51bXNbMF0gPSAzLCBtYXAgYmVjb21lcyB7MjoxLCAzOjB9LiBPcCBbMiwgMV06IGluZGV4IG9mIDIgaXMgMSwgbnVtc1sxXSA9IDEsIG1hcCBiZWNvbWVzIHszOjAsIDE6MX0uIEZpbmFsIG51bXMgPSBbMywgMV0uIiwidGltZSI6Ik8obiArIG0pLCB3aGVyZSBuIGlzIHRoZSBsZW5ndGggb2YgbnVtcyBhbmQgbSBpcyB0aGUgbnVtYmVyIG9mIG9wZXJhdGlvbnMsIGJlY2F1c2UgYnVpbGRpbmcgdGhlIG1hcCB0YWtlcyBPKG4pIGFuZCBwcm9jZXNzaW5nIG0gb3BlcmF0aW9ucyB0YWtlcyBPKDEpIHRpbWUgZWFjaC4iLCJzcGFjZSI6Ik8obikgYXV4aWxpYXJ5IHNwYWNlIGZvciB0aGUgSGFzaE1hcCBzdG9yaW5nIG4gZGlzdGluY3QgZWxlbWVudC10by1pbmRleCBtYXBwaW5ncy4iLCJ0cmFkZW9mZiI6IlJlcXVpcmVzIGV4dHJhIG1lbW9yeSBmb3IgdGhlIGhhc2ggbWFwIHRvIGFjaGlldmUgTygxKSBsb29rdXBzIGluc3RlYWQgb2Ygc2Nhbm5pbmcgdGhlIGFycmF5IGxpbmVhcmx5IGZvciBlYWNoIG9wZXJhdGlvbi4iLCJzdGVwcyI6WyJJbml0aWFsaXplIGEgSGFzaE1hcCB0byBzdG9yZSB0aGUgbWFwcGluZyBmcm9tIGVhY2ggbnVtYmVyIGluIG51bXMgdG8gaXRzIGluZGV4LiIsIkl0ZXJhdGUgdGhyb3VnaCBudW1zIHRvIHBvcHVsYXRlIHRoZSBtYXAgd2l0aCBpbml0aWFsIHBvc2l0aW9ucy4iLCJJdGVyYXRlIHRocm91Z2ggZWFjaCBvcGVyYXRpb24gdG8gZmluZCB0aGUgaW5kZXggb2YgdGhlIG9sZCB2YWx1ZSB1c2luZyB0aGUgbWFwLiIsIlVwZGF0ZSB0aGUgYXJyYXkgYXQgdGhlIHJldHJpZXZlZCBpbmRleCB3aXRoIHRoZSBuZXcgdmFsdWUuIiwiVXBkYXRlIHRoZSBtYXAgYnkgcmVtb3ZpbmcgdGhlIG9sZCB2YWx1ZSBhbmQgaW5zZXJ0aW5nIHRoZSBuZXcgdmFsdWUgd2l0aCB0aGUgc2FtZSBpbmRleC4iXX19fQ== -->
<!-- lc-pusher:problem:end -->
