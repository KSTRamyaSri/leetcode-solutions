# Replace Elements in an Array

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/replace-elements-in-an-array/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given an array of distinct integers and a list of replacement operations, update the array by replacing specified values with new ones. Return the final modified array.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Replace Elements in an Array | Java | O(n + m), where n is the length of nums and m is the number of operations, because each element is inserted initially and each operation performs O(1) hash map and array updates. | O(n) auxiliary space, because the hash map stores n entries corresponding to the elements in nums. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Replace Elements in an Array

> **Key idea:** Maintain a hash map tracking the current index of each value to perform updates in constant time.

The solution first populates a HashMap mapping each number in nums to its index. Then, for each operation, it retrieves the index of the old value, updates the array at that index with the new value, and updates the hash map by removing the old value and inserting the new value with the same index.

<details>
<summary>Walk through the approach</summary>

**Dry run**

nums = \[1, 2\], operations = \[\[1, 3\], \[2, 1\]\]. Initial map: {1: 0, 2: 1}. Op \[1, 3\]: index 0 gets 3, map becomes {3: 0, 2: 1}, nums becomes \[3, 2\]. Op \[2, 1\]: index 1 gets 1, map becomes {3: 0, 1: 1}, nums becomes \[3, 1\]. Output: \[3, 1\].

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize a hash map to store the index of each number in nums."]
  step1["Iterate through nums and populate the map with number-to-index pairs."]
  step2["Iterate through each operation containing an old value and a new value."]
  step3["Retrieve the index of the old value from the hash map and update nums at that index."]
  step4["Update the hash map by removing the old value and mapping the new value to the same index."]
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

Uses extra memory for the hash map to achieve O(1) time complexity per operation instead of scanning the array linearly.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IlJlcGxhY2UgRWxlbWVudHMgaW4gYW4gQXJyYXkiLCJkaWZmaWN1bHR5IjoiTWVkaXVtIiwib3ZlcnZpZXciOiJHaXZlbiBhbiBhcnJheSBvZiBkaXN0aW5jdCBpbnRlZ2VycyBhbmQgYSBsaXN0IG9mIHJlcGxhY2VtZW50IG9wZXJhdGlvbnMsIHVwZGF0ZSB0aGUgYXJyYXkgYnkgcmVwbGFjaW5nIHNwZWNpZmllZCB2YWx1ZXMgd2l0aCBuZXcgb25lcy4gUmV0dXJuIHRoZSBmaW5hbCBtb2RpZmllZCBhcnJheS4iLCJub3RlcyI6eyI1ZDZmZWJlMDFlZjkzMTk0NWFmMTJmMGFiZDNmNTcxMTBiZjkwOTliZWQ1MGJhMjY2Yjc5ZjM3MjhmOGM4OWJiIjp7InNjaGVtYSI6MiwibmFtZSI6IlJlcGxhY2UgRWxlbWVudHMgaW4gYW4gQXJyYXkiLCJwcm9ibGVtT3ZlcnZpZXciOiJHaXZlbiBhbiBhcnJheSBvZiBkaXN0aW5jdCBpbnRlZ2VycyBhbmQgYSBsaXN0IG9mIHJlcGxhY2VtZW50IG9wZXJhdGlvbnMsIHVwZGF0ZSB0aGUgYXJyYXkgYnkgcmVwbGFjaW5nIHNwZWNpZmllZCB2YWx1ZXMgd2l0aCBuZXcgb25lcy4gUmV0dXJuIHRoZSBmaW5hbCBtb2RpZmllZCBhcnJheS4iLCJpZGVhIjoiTWFpbnRhaW4gYSBoYXNoIG1hcCB0cmFja2luZyB0aGUgY3VycmVudCBpbmRleCBvZiBlYWNoIHZhbHVlIHRvIHBlcmZvcm0gdXBkYXRlcyBpbiBjb25zdGFudCB0aW1lLiIsImV4cGxhbmF0aW9uIjoiVGhlIHNvbHV0aW9uIGZpcnN0IHBvcHVsYXRlcyBhIEhhc2hNYXAgbWFwcGluZyBlYWNoIG51bWJlciBpbiBudW1zIHRvIGl0cyBpbmRleC4gVGhlbiwgZm9yIGVhY2ggb3BlcmF0aW9uLCBpdCByZXRyaWV2ZXMgdGhlIGluZGV4IG9mIHRoZSBvbGQgdmFsdWUsIHVwZGF0ZXMgdGhlIGFycmF5IGF0IHRoYXQgaW5kZXggd2l0aCB0aGUgbmV3IHZhbHVlLCBhbmQgdXBkYXRlcyB0aGUgaGFzaCBtYXAgYnkgcmVtb3ZpbmcgdGhlIG9sZCB2YWx1ZSBhbmQgaW5zZXJ0aW5nIHRoZSBuZXcgdmFsdWUgd2l0aCB0aGUgc2FtZSBpbmRleC4iLCJ0cmFjZSI6Im51bXMgPSBbMSwgMl0sIG9wZXJhdGlvbnMgPSBbWzEsIDNdLCBbMiwgMV1dLiBJbml0aWFsIG1hcDogezE6IDAsIDI6IDF9LiBPcCBbMSwgM106IGluZGV4IDAgZ2V0cyAzLCBtYXAgYmVjb21lcyB7MzogMCwgMjogMX0sIG51bXMgYmVjb21lcyBbMywgMl0uIE9wIFsyLCAxXTogaW5kZXggMSBnZXRzIDEsIG1hcCBiZWNvbWVzIHszOiAwLCAxOiAxfSwgbnVtcyBiZWNvbWVzIFszLCAxXS4gT3V0cHV0OiBbMywgMV0uIiwidGltZSI6Ik8obiArIG0pLCB3aGVyZSBuIGlzIHRoZSBsZW5ndGggb2YgbnVtcyBhbmQgbSBpcyB0aGUgbnVtYmVyIG9mIG9wZXJhdGlvbnMsIGJlY2F1c2UgZWFjaCBlbGVtZW50IGlzIGluc2VydGVkIGluaXRpYWxseSBhbmQgZWFjaCBvcGVyYXRpb24gcGVyZm9ybXMgTygxKSBoYXNoIG1hcCBhbmQgYXJyYXkgdXBkYXRlcy4iLCJzcGFjZSI6Ik8obikgYXV4aWxpYXJ5IHNwYWNlLCBiZWNhdXNlIHRoZSBoYXNoIG1hcCBzdG9yZXMgbiBlbnRyaWVzIGNvcnJlc3BvbmRpbmcgdG8gdGhlIGVsZW1lbnRzIGluIG51bXMuIiwidHJhZGVvZmYiOiJVc2VzIGV4dHJhIG1lbW9yeSBmb3IgdGhlIGhhc2ggbWFwIHRvIGFjaGlldmUgTygxKSB0aW1lIGNvbXBsZXhpdHkgcGVyIG9wZXJhdGlvbiBpbnN0ZWFkIG9mIHNjYW5uaW5nIHRoZSBhcnJheSBsaW5lYXJseS4iLCJzdGVwcyI6WyJJbml0aWFsaXplIGEgaGFzaCBtYXAgdG8gc3RvcmUgdGhlIGluZGV4IG9mIGVhY2ggbnVtYmVyIGluIG51bXMuIiwiSXRlcmF0ZSB0aHJvdWdoIG51bXMgYW5kIHBvcHVsYXRlIHRoZSBtYXAgd2l0aCBudW1iZXItdG8taW5kZXggcGFpcnMuIiwiSXRlcmF0ZSB0aHJvdWdoIGVhY2ggb3BlcmF0aW9uIGNvbnRhaW5pbmcgYW4gb2xkIHZhbHVlIGFuZCBhIG5ldyB2YWx1ZS4iLCJSZXRyaWV2ZSB0aGUgaW5kZXggb2YgdGhlIG9sZCB2YWx1ZSBmcm9tIHRoZSBoYXNoIG1hcCBhbmQgdXBkYXRlIG51bXMgYXQgdGhhdCBpbmRleC4iLCJVcGRhdGUgdGhlIGhhc2ggbWFwIGJ5IHJlbW92aW5nIHRoZSBvbGQgdmFsdWUgYW5kIG1hcHBpbmcgdGhlIG5ldyB2YWx1ZSB0byB0aGUgc2FtZSBpbmRleC4iXX19fQ== -->
<!-- lc-pusher:problem:end -->
