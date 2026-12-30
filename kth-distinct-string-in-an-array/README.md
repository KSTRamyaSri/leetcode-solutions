# Kth Distinct String in an Array

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-087f5b?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/kth-distinct-string-in-an-array/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given an array of strings arr and an integer k, return the kth distinct string in the order of appearance. If fewer than k distinct strings exist, return an empty string.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Kth Distinct String in an Array | Java | O(N \* M) where N is the number of strings in arr and M is the maximum length of a string, due to hashing and string comparisons. | O(N \* M) auxiliary space for the hash map storing the string counts. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Kth Distinct String in an Array

> **Key idea:** Use a hash map to count string frequencies first, then iterate through the original array to find the kth element with a frequency of one.

The solution populates a frequency map by traversing the input array once. It then traverses the array a second time, decrementing k each time a string with a frequency of one is encountered, and returns that string when k reaches zero.

<details>
<summary>Walk through the approach</summary>

**Dry run**

arr = \["d","b","c","b","c","a"\], k = 2. Freq map: {d:1, b:2, c:2, a:1}. First pass finds "d" (freq 1, k becomes 1), skips "b" and "c", finds "a" (freq 1, k becomes 0), returns "a".

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize a frequency map for strings."]
  step1["Iterate through arr to populate string counts."]
  step2["Iterate through arr again to check each string s frequency."]
  step3["Decrement k when a string has a frequency of 1, returning it if k reaches 0."]
  step4["Return an empty string if the loop finishes without finding k distinct strings."]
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

Requires two passes over the array and additional memory for the hash map, trading space for faster frequency lookups.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ikt0aCBEaXN0aW5jdCBTdHJpbmcgaW4gYW4gQXJyYXkiLCJkaWZmaWN1bHR5IjoiRWFzeSIsIm92ZXJ2aWV3IjoiR2l2ZW4gYW4gYXJyYXkgb2Ygc3RyaW5ncyBhcnIgYW5kIGFuIGludGVnZXIgaywgcmV0dXJuIHRoZSBrdGggZGlzdGluY3Qgc3RyaW5nIGluIHRoZSBvcmRlciBvZiBhcHBlYXJhbmNlLiBJZiBmZXdlciB0aGFuIGsgZGlzdGluY3Qgc3RyaW5ncyBleGlzdCwgcmV0dXJuIGFuIGVtcHR5IHN0cmluZy4iLCJub3RlcyI6eyIzOWMyZGMwMmFkNDA0YTE2ZDc1OTFkNTE3YzJmYzdiZDBlYTcxNjI3ZmYyMjk2MmM5NGVmMzljZjk1OTM5NDNjIjp7InNjaGVtYSI6MiwibmFtZSI6Ikt0aCBEaXN0aW5jdCBTdHJpbmcgaW4gYW4gQXJyYXkiLCJwcm9ibGVtT3ZlcnZpZXciOiJHaXZlbiBhbiBhcnJheSBvZiBzdHJpbmdzIGFyciBhbmQgYW4gaW50ZWdlciBrLCByZXR1cm4gdGhlIGt0aCBkaXN0aW5jdCBzdHJpbmcgaW4gdGhlIG9yZGVyIG9mIGFwcGVhcmFuY2UuIElmIGZld2VyIHRoYW4gayBkaXN0aW5jdCBzdHJpbmdzIGV4aXN0LCByZXR1cm4gYW4gZW1wdHkgc3RyaW5nLiIsImlkZWEiOiJVc2UgYSBoYXNoIG1hcCB0byBjb3VudCBzdHJpbmcgZnJlcXVlbmNpZXMgZmlyc3QsIHRoZW4gaXRlcmF0ZSB0aHJvdWdoIHRoZSBvcmlnaW5hbCBhcnJheSB0byBmaW5kIHRoZSBrdGggZWxlbWVudCB3aXRoIGEgZnJlcXVlbmN5IG9mIG9uZS4iLCJleHBsYW5hdGlvbiI6IlRoZSBzb2x1dGlvbiBwb3B1bGF0ZXMgYSBmcmVxdWVuY3kgbWFwIGJ5IHRyYXZlcnNpbmcgdGhlIGlucHV0IGFycmF5IG9uY2UuIEl0IHRoZW4gdHJhdmVyc2VzIHRoZSBhcnJheSBhIHNlY29uZCB0aW1lLCBkZWNyZW1lbnRpbmcgayBlYWNoIHRpbWUgYSBzdHJpbmcgd2l0aCBhIGZyZXF1ZW5jeSBvZiBvbmUgaXMgZW5jb3VudGVyZWQsIGFuZCByZXR1cm5zIHRoYXQgc3RyaW5nIHdoZW4gayByZWFjaGVzIHplcm8uIiwidHJhY2UiOiJhcnIgPSBbXCJkXCIsXCJiXCIsXCJjXCIsXCJiXCIsXCJjXCIsXCJhXCJdLCBrID0gMi4gRnJlcSBtYXA6IHtkOjEsIGI6MiwgYzoyLCBhOjF9LiBGaXJzdCBwYXNzIGZpbmRzIFwiZFwiIChmcmVxIDEsIGsgYmVjb21lcyAxKSwgc2tpcHMgXCJiXCIgYW5kIFwiY1wiLCBmaW5kcyBcImFcIiAoZnJlcSAxLCBrIGJlY29tZXMgMCksIHJldHVybnMgXCJhXCIuIiwidGltZSI6Ik8oTiAqIE0pIHdoZXJlIE4gaXMgdGhlIG51bWJlciBvZiBzdHJpbmdzIGluIGFyciBhbmQgTSBpcyB0aGUgbWF4aW11bSBsZW5ndGggb2YgYSBzdHJpbmcsIGR1ZSB0byBoYXNoaW5nIGFuZCBzdHJpbmcgY29tcGFyaXNvbnMuIiwic3BhY2UiOiJPKE4gKiBNKSBhdXhpbGlhcnkgc3BhY2UgZm9yIHRoZSBoYXNoIG1hcCBzdG9yaW5nIHRoZSBzdHJpbmcgY291bnRzLiIsInRyYWRlb2ZmIjoiUmVxdWlyZXMgdHdvIHBhc3NlcyBvdmVyIHRoZSBhcnJheSBhbmQgYWRkaXRpb25hbCBtZW1vcnkgZm9yIHRoZSBoYXNoIG1hcCwgdHJhZGluZyBzcGFjZSBmb3IgZmFzdGVyIGZyZXF1ZW5jeSBsb29rdXBzLiIsInN0ZXBzIjpbIkluaXRpYWxpemUgYSBmcmVxdWVuY3kgbWFwIGZvciBzdHJpbmdzLiIsIkl0ZXJhdGUgdGhyb3VnaCBhcnIgdG8gcG9wdWxhdGUgc3RyaW5nIGNvdW50cy4iLCJJdGVyYXRlIHRocm91Z2ggYXJyIGFnYWluIHRvIGNoZWNrIGVhY2ggc3RyaW5nJ3MgZnJlcXVlbmN5LiIsIkRlY3JlbWVudCBrIHdoZW4gYSBzdHJpbmcgaGFzIGEgZnJlcXVlbmN5IG9mIDEsIHJldHVybmluZyBpdCBpZiBrIHJlYWNoZXMgMC4iLCJSZXR1cm4gYW4gZW1wdHkgc3RyaW5nIGlmIHRoZSBsb29wIGZpbmlzaGVzIHdpdGhvdXQgZmluZGluZyBrIGRpc3RpbmN0IHN0cmluZ3MuIl19fX0= -->
<!-- lc-pusher:problem:end -->
