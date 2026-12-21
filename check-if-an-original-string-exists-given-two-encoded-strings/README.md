# Check if an Original String Exists Given Two Encoded Strings

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Hard](https://img.shields.io/badge/Difficulty-Hard-b42350?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Determine if two encoded strings could represent the same original string by expanding numeric wildcards and matching letters. Return true if a matching original string exists, and false otherwise.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Check if an Original String Exists Given Two Encoded Strings | Java | O(N1 \* N2 \* D) where N1 and N2 are string lengths and D is the range of possible diff values (2000), bounded by the state space size. | O(N1 \* N2 \* D) auxiliary space for the 3D visited memoization array. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Check if an Original String Exists Given Two Encoded Strings

> **Key idea:** Use depth-first search with memoization, tracking the length difference between the substrings consumed from s1 and s2.

The algorithm recursively traverses both strings. The integer parameter diff tracks the net character balance: positive means s1 has consumed more characters than s2 via numeric wildcards, and negative means s2 has consumed more. When both pointers reach the end of their respective strings, a valid match is found if diff equals zero. Visited states are cached using indices i, j, and the offset diff to avoid redundant computations.

<details>
<summary>Walk through the approach</summary>

**Dry run**

s1 = "a5b", s2 = "c5b", i = 0, j = 0, diff = 0. s1\[0\] is 'a' and s2\[0\] is 'c', which do not match when diff == 0, leading to a mismatch branch and returning false.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Check base case where both string pointers reach the end and return true if diff is zero."]
  step1["Retrieve and check memoization table using current indices i, j, and shifted diff."]
  step2["If the current character in s1 is a digit and diff = 0, branch on all possible numeric va"]
  step3["If the current character in s2 is a digit and diff = 0, branch on all possible numeric va"]
  step4["When diff is zero, match identical letters from s1 and s2 directly otherwise, consume cha"]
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

High memory consumption due to the large 3D visited table required to store states of indices and diff combinations.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IkNoZWNrIGlmIGFuIE9yaWdpbmFsIFN0cmluZyBFeGlzdHMgR2l2ZW4gVHdvIEVuY29kZWQgU3RyaW5ncyIsImRpZmZpY3VsdHkiOiJIYXJkIiwib3ZlcnZpZXciOiJEZXRlcm1pbmUgaWYgdHdvIGVuY29kZWQgc3RyaW5ncyBjb3VsZCByZXByZXNlbnQgdGhlIHNhbWUgb3JpZ2luYWwgc3RyaW5nIGJ5IGV4cGFuZGluZyBudW1lcmljIHdpbGRjYXJkcyBhbmQgbWF0Y2hpbmcgbGV0dGVycy4gUmV0dXJuIHRydWUgaWYgYSBtYXRjaGluZyBvcmlnaW5hbCBzdHJpbmcgZXhpc3RzLCBhbmQgZmFsc2Ugb3RoZXJ3aXNlLiIsIm5vdGVzIjp7IjQ1NDRjYmI0Njg4ZDE4YzNiNDZlNTZmMzIyYzcxNDdiN2ZjZjM1YTIwYmE0YzZjZjljYzQzMTFiOTIxNjY2YzgiOnsic2NoZW1hIjoyLCJuYW1lIjoiQ2hlY2sgaWYgYW4gT3JpZ2luYWwgU3RyaW5nIEV4aXN0cyBHaXZlbiBUd28gRW5jb2RlZCBTdHJpbmdzIiwicHJvYmxlbU92ZXJ2aWV3IjoiRGV0ZXJtaW5lIGlmIHR3byBlbmNvZGVkIHN0cmluZ3MgY291bGQgcmVwcmVzZW50IHRoZSBzYW1lIG9yaWdpbmFsIHN0cmluZyBieSBleHBhbmRpbmcgbnVtZXJpYyB3aWxkY2FyZHMgYW5kIG1hdGNoaW5nIGxldHRlcnMuIFJldHVybiB0cnVlIGlmIGEgbWF0Y2hpbmcgb3JpZ2luYWwgc3RyaW5nIGV4aXN0cywgYW5kIGZhbHNlIG90aGVyd2lzZS4iLCJpZGVhIjoiVXNlIGRlcHRoLWZpcnN0IHNlYXJjaCB3aXRoIG1lbW9pemF0aW9uLCB0cmFja2luZyB0aGUgbGVuZ3RoIGRpZmZlcmVuY2UgYmV0d2VlbiB0aGUgc3Vic3RyaW5ncyBjb25zdW1lZCBmcm9tIHMxIGFuZCBzMi4iLCJleHBsYW5hdGlvbiI6IlRoZSBhbGdvcml0aG0gcmVjdXJzaXZlbHkgdHJhdmVyc2VzIGJvdGggc3RyaW5ncy4gVGhlIGludGVnZXIgcGFyYW1ldGVyIGRpZmYgdHJhY2tzIHRoZSBuZXQgY2hhcmFjdGVyIGJhbGFuY2U6IHBvc2l0aXZlIG1lYW5zIHMxIGhhcyBjb25zdW1lZCBtb3JlIGNoYXJhY3RlcnMgdGhhbiBzMiB2aWEgbnVtZXJpYyB3aWxkY2FyZHMsIGFuZCBuZWdhdGl2ZSBtZWFucyBzMiBoYXMgY29uc3VtZWQgbW9yZS4gV2hlbiBib3RoIHBvaW50ZXJzIHJlYWNoIHRoZSBlbmQgb2YgdGhlaXIgcmVzcGVjdGl2ZSBzdHJpbmdzLCBhIHZhbGlkIG1hdGNoIGlzIGZvdW5kIGlmIGRpZmYgZXF1YWxzIHplcm8uIFZpc2l0ZWQgc3RhdGVzIGFyZSBjYWNoZWQgdXNpbmcgaW5kaWNlcyBpLCBqLCBhbmQgdGhlIG9mZnNldCBkaWZmIHRvIGF2b2lkIHJlZHVuZGFudCBjb21wdXRhdGlvbnMuIiwidHJhY2UiOiJzMSA9IFwiYTViXCIsIHMyID0gXCJjNWJcIiwgaSA9IDAsIGogPSAwLCBkaWZmID0gMC4gczFbMF0gaXMgJ2EnIGFuZCBzMlswXSBpcyAnYycsIHdoaWNoIGRvIG5vdCBtYXRjaCB3aGVuIGRpZmYgPT0gMCwgbGVhZGluZyB0byBhIG1pc21hdGNoIGJyYW5jaCBhbmQgcmV0dXJuaW5nIGZhbHNlLiIsInRpbWUiOiJPKE4xICogTjIgKiBEKSB3aGVyZSBOMSBhbmQgTjIgYXJlIHN0cmluZyBsZW5ndGhzIGFuZCBEIGlzIHRoZSByYW5nZSBvZiBwb3NzaWJsZSBkaWZmIHZhbHVlcyAoMjAwMCksIGJvdW5kZWQgYnkgdGhlIHN0YXRlIHNwYWNlIHNpemUuIiwic3BhY2UiOiJPKE4xICogTjIgKiBEKSBhdXhpbGlhcnkgc3BhY2UgZm9yIHRoZSAzRCB2aXNpdGVkIG1lbW9pemF0aW9uIGFycmF5LiIsInRyYWRlb2ZmIjoiSGlnaCBtZW1vcnkgY29uc3VtcHRpb24gZHVlIHRvIHRoZSBsYXJnZSAzRCB2aXNpdGVkIHRhYmxlIHJlcXVpcmVkIHRvIHN0b3JlIHN0YXRlcyBvZiBpbmRpY2VzIGFuZCBkaWZmIGNvbWJpbmF0aW9ucy4iLCJzdGVwcyI6WyJDaGVjayBiYXNlIGNhc2Ugd2hlcmUgYm90aCBzdHJpbmcgcG9pbnRlcnMgcmVhY2ggdGhlIGVuZCBhbmQgcmV0dXJuIHRydWUgaWYgZGlmZiBpcyB6ZXJvLiIsIlJldHJpZXZlIGFuZCBjaGVjayBtZW1vaXphdGlvbiB0YWJsZSB1c2luZyBjdXJyZW50IGluZGljZXMgaSwgaiwgYW5kIHNoaWZ0ZWQgZGlmZi4iLCJJZiB0aGUgY3VycmVudCBjaGFyYWN0ZXIgaW4gczEgaXMgYSBkaWdpdCBhbmQgZGlmZiA8PSAwLCBicmFuY2ggb24gYWxsIHBvc3NpYmxlIG51bWVyaWMgdmEiLCJJZiB0aGUgY3VycmVudCBjaGFyYWN0ZXIgaW4gczIgaXMgYSBkaWdpdCBhbmQgZGlmZiA+PSAwLCBicmFuY2ggb24gYWxsIHBvc3NpYmxlIG51bWVyaWMgdmEiLCJXaGVuIGRpZmYgaXMgemVybywgbWF0Y2ggaWRlbnRpY2FsIGxldHRlcnMgZnJvbSBzMSBhbmQgczIgZGlyZWN0bHk7IG90aGVyd2lzZSwgY29uc3VtZSBjaGEiXX19fQ== -->
<!-- lc-pusher:problem:end -->
