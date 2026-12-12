# Maximum Product of Three Elements After One Replacement

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given an integer array, replace exactly one element with any value between -105 and 105 to maximize the product of any three distinct elements. Returns the maximum product achievable.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Maximum Product of Three Elements After One Replacement | Java | O(N) where N is the number of elements in nums, because we traverse the array once. | O(1) auxiliary space as only a few scalar variables are used. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Maximum Product of Three Elements After One Replacement

> **Key idea:** To maximize the product of three elements where one can be replaced by 105, we should choose the two elements with the largest absolute values from the array and multiply them by 105.

The code tracks the two largest absolute values found in the array using variables max1 and max2. Since we can replace any single element with 105, the maximum possible product of three distinct elements is obtained by multiplying these two largest absolute values by 105 (represented as 100\_000L).

<details>
<summary>Walk through the approach</summary>

**Dry run**

Input: \[-5, 7, 0\]. Absolute values: 5, 7, 0. max1 becomes 7, max2 becomes 5. Result: 7 \* 5 \* 100000 = 3500000.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize max1 and max2 to 0 to track the top two largest absolute values."]
  step1["Iterate through each number in the array."]
  step2["Compute the absolute value of the current number."]
  step3["Update max1 and max2 if the current absolute value exceeds them."]
  step4["Return the product of max1, max2, and 100000."]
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

Assumes replacing an element with 105 is always optimal for scaling the top two absolute values, which works because the replacement range upper bound is 105.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ik1heGltdW0gUHJvZHVjdCBvZiBUaHJlZSBFbGVtZW50cyBBZnRlciBPbmUgUmVwbGFjZW1lbnQiLCJkaWZmaWN1bHR5IjoiTWVkaXVtIiwib3ZlcnZpZXciOiJHaXZlbiBhbiBpbnRlZ2VyIGFycmF5LCByZXBsYWNlIGV4YWN0bHkgb25lIGVsZW1lbnQgd2l0aCBhbnkgdmFsdWUgYmV0d2VlbiAtMTA1IGFuZCAxMDUgdG8gbWF4aW1pemUgdGhlIHByb2R1Y3Qgb2YgYW55IHRocmVlIGRpc3RpbmN0IGVsZW1lbnRzLiBSZXR1cm5zIHRoZSBtYXhpbXVtIHByb2R1Y3QgYWNoaWV2YWJsZS4iLCJub3RlcyI6eyJkZDVmYjk5ZjE2YzhiMmU1YWI3MmQ0OWM5ZGFhNTUzYjEyYWM2MmE4Y2ZmNTU2MTcxYTE3YmM3NzYwNTAyODg4Ijp7InNjaGVtYSI6MiwibmFtZSI6Ik1heGltdW0gUHJvZHVjdCBvZiBUaHJlZSBFbGVtZW50cyBBZnRlciBPbmUgUmVwbGFjZW1lbnQiLCJwcm9ibGVtT3ZlcnZpZXciOiJHaXZlbiBhbiBpbnRlZ2VyIGFycmF5LCByZXBsYWNlIGV4YWN0bHkgb25lIGVsZW1lbnQgd2l0aCBhbnkgdmFsdWUgYmV0d2VlbiAtMTA1IGFuZCAxMDUgdG8gbWF4aW1pemUgdGhlIHByb2R1Y3Qgb2YgYW55IHRocmVlIGRpc3RpbmN0IGVsZW1lbnRzLiBSZXR1cm5zIHRoZSBtYXhpbXVtIHByb2R1Y3QgYWNoaWV2YWJsZS4iLCJpZGVhIjoiVG8gbWF4aW1pemUgdGhlIHByb2R1Y3Qgb2YgdGhyZWUgZWxlbWVudHMgd2hlcmUgb25lIGNhbiBiZSByZXBsYWNlZCBieSAxMDUsIHdlIHNob3VsZCBjaG9vc2UgdGhlIHR3byBlbGVtZW50cyB3aXRoIHRoZSBsYXJnZXN0IGFic29sdXRlIHZhbHVlcyBmcm9tIHRoZSBhcnJheSBhbmQgbXVsdGlwbHkgdGhlbSBieSAxMDUuIiwiZXhwbGFuYXRpb24iOiJUaGUgY29kZSB0cmFja3MgdGhlIHR3byBsYXJnZXN0IGFic29sdXRlIHZhbHVlcyBmb3VuZCBpbiB0aGUgYXJyYXkgdXNpbmcgdmFyaWFibGVzIG1heDEgYW5kIG1heDIuIFNpbmNlIHdlIGNhbiByZXBsYWNlIGFueSBzaW5nbGUgZWxlbWVudCB3aXRoIDEwNSwgdGhlIG1heGltdW0gcG9zc2libGUgcHJvZHVjdCBvZiB0aHJlZSBkaXN0aW5jdCBlbGVtZW50cyBpcyBvYnRhaW5lZCBieSBtdWx0aXBseWluZyB0aGVzZSB0d28gbGFyZ2VzdCBhYnNvbHV0ZSB2YWx1ZXMgYnkgMTA1IChyZXByZXNlbnRlZCBhcyAxMDBfMDAwTCkuIiwidHJhY2UiOiJJbnB1dDogWy01LCA3LCAwXS4gQWJzb2x1dGUgdmFsdWVzOiA1LCA3LCAwLiBtYXgxIGJlY29tZXMgNywgbWF4MiBiZWNvbWVzIDUuIFJlc3VsdDogNyAqIDUgKiAxMDAwMDAgPSAzNTAwMDAwLiIsInRpbWUiOiJPKE4pIHdoZXJlIE4gaXMgdGhlIG51bWJlciBvZiBlbGVtZW50cyBpbiBudW1zLCBiZWNhdXNlIHdlIHRyYXZlcnNlIHRoZSBhcnJheSBvbmNlLiIsInNwYWNlIjoiTygxKSBhdXhpbGlhcnkgc3BhY2UgYXMgb25seSBhIGZldyBzY2FsYXIgdmFyaWFibGVzIGFyZSB1c2VkLiIsInRyYWRlb2ZmIjoiQXNzdW1lcyByZXBsYWNpbmcgYW4gZWxlbWVudCB3aXRoIDEwNSBpcyBhbHdheXMgb3B0aW1hbCBmb3Igc2NhbGluZyB0aGUgdG9wIHR3byBhYnNvbHV0ZSB2YWx1ZXMsIHdoaWNoIHdvcmtzIGJlY2F1c2UgdGhlIHJlcGxhY2VtZW50IHJhbmdlIHVwcGVyIGJvdW5kIGlzIDEwNS4iLCJzdGVwcyI6WyJJbml0aWFsaXplIG1heDEgYW5kIG1heDIgdG8gMCB0byB0cmFjayB0aGUgdG9wIHR3byBsYXJnZXN0IGFic29sdXRlIHZhbHVlcy4iLCJJdGVyYXRlIHRocm91Z2ggZWFjaCBudW1iZXIgaW4gdGhlIGFycmF5LiIsIkNvbXB1dGUgdGhlIGFic29sdXRlIHZhbHVlIG9mIHRoZSBjdXJyZW50IG51bWJlci4iLCJVcGRhdGUgbWF4MSBhbmQgbWF4MiBpZiB0aGUgY3VycmVudCBhYnNvbHV0ZSB2YWx1ZSBleGNlZWRzIHRoZW0uIiwiUmV0dXJuIHRoZSBwcm9kdWN0IG9mIG1heDEsIG1heDIsIGFuZCAxMDAwMDAuIl19fX0= -->
<!-- lc-pusher:problem:end -->
