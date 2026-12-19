# Longest Arithmetic Sequence After Changing At Most One Element

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

The input gives an integer array and asks for the maximum length of an arithmetic subarray after modifying at most one element. The output is the maximum number of elements in such a subarray.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Longest Arithmetic Sequence After Changing At Most One Element | Java | O(n) time complexity, where n is the length of nums, because we perform a constant number of linear scans over the array. | O(n) auxiliary space for storing the difference array d and the left and right run-length arrays. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Longest Arithmetic Sequence After Changing At Most One Element

> **Key idea:** Transform the problem into analyzing differences between adjacent elements, where changing one element affects at most two adjacent differences and can potentially bridge two matching arithmetic runs.

First, compute the difference array d where d\[i\] = nums\[i+1\] - nums\[i\]. Compute left and right run lengths of identical differences. Then, check two cases: extending an existing run by changing an endpoint, or merging two runs by changing an interior element such that the combined sum of two adjacent differences can be split into two equal halves.

<details>
<summary>Walk through the approach</summary>

**Dry run**

For nums = \[1, 2, 6, 7\], diffs d = \[1, 4, 1\]. Left runs = \[1, 1, 1\], right runs = \[1, 1, 1\]. Interior check at index 1 combines d\[0\] + d\[1\] = 5, which does not divide evenly, but edge changes and individual runs yield max length 3.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Compute the adjacent difference array d of size n - 1."]
  step1["Calculate left run lengths of identical adjacent differences."]
  step2["Calculate right run lengths of identical adjacent differences."]
  step3["Evaluate the maximum possible arithmetic sequence length by modifying an endpoint."]
  step4["Iterate through interior elements to check if merging adjacent runs via one modification y"]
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

Requires additional linear space arrays for left and right runs instead of a single-pass constant space approach.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ikxvbmdlc3QgQXJpdGhtZXRpYyBTZXF1ZW5jZSBBZnRlciBDaGFuZ2luZyBBdCBNb3N0IE9uZSBFbGVtZW50IiwiZGlmZmljdWx0eSI6Ik1lZGl1bSIsIm92ZXJ2aWV3IjoiVGhlIGlucHV0IGdpdmVzIGFuIGludGVnZXIgYXJyYXkgYW5kIGFza3MgZm9yIHRoZSBtYXhpbXVtIGxlbmd0aCBvZiBhbiBhcml0aG1ldGljIHN1YmFycmF5IGFmdGVyIG1vZGlmeWluZyBhdCBtb3N0IG9uZSBlbGVtZW50LiBUaGUgb3V0cHV0IGlzIHRoZSBtYXhpbXVtIG51bWJlciBvZiBlbGVtZW50cyBpbiBzdWNoIGEgc3ViYXJyYXkuIiwibm90ZXMiOnsiNjI0YTcyNDNmYmJkNGY0ZjVjMmJhMDlmZmJlMjE0MGNhMDMxN2M2M2QwMzRhOTY4ODdlNWE4NDQ1MTRiMDQxMCI6eyJzY2hlbWEiOjIsIm5hbWUiOiJMb25nZXN0IEFyaXRobWV0aWMgU2VxdWVuY2UgQWZ0ZXIgQ2hhbmdpbmcgQXQgTW9zdCBPbmUgRWxlbWVudCIsInByb2JsZW1PdmVydmlldyI6IlRoZSBpbnB1dCBnaXZlcyBhbiBpbnRlZ2VyIGFycmF5IGFuZCBhc2tzIGZvciB0aGUgbWF4aW11bSBsZW5ndGggb2YgYW4gYXJpdGhtZXRpYyBzdWJhcnJheSBhZnRlciBtb2RpZnlpbmcgYXQgbW9zdCBvbmUgZWxlbWVudC4gVGhlIG91dHB1dCBpcyB0aGUgbWF4aW11bSBudW1iZXIgb2YgZWxlbWVudHMgaW4gc3VjaCBhIHN1YmFycmF5LiIsImlkZWEiOiJUcmFuc2Zvcm0gdGhlIHByb2JsZW0gaW50byBhbmFseXppbmcgZGlmZmVyZW5jZXMgYmV0d2VlbiBhZGphY2VudCBlbGVtZW50cywgd2hlcmUgY2hhbmdpbmcgb25lIGVsZW1lbnQgYWZmZWN0cyBhdCBtb3N0IHR3byBhZGphY2VudCBkaWZmZXJlbmNlcyBhbmQgY2FuIHBvdGVudGlhbGx5IGJyaWRnZSB0d28gbWF0Y2hpbmcgYXJpdGhtZXRpYyBydW5zLiIsImV4cGxhbmF0aW9uIjoiRmlyc3QsIGNvbXB1dGUgdGhlIGRpZmZlcmVuY2UgYXJyYXkgZCB3aGVyZSBkW2ldID0gbnVtc1tpKzFdIC0gbnVtc1tpXS4gQ29tcHV0ZSBsZWZ0IGFuZCByaWdodCBydW4gbGVuZ3RocyBvZiBpZGVudGljYWwgZGlmZmVyZW5jZXMuIFRoZW4sIGNoZWNrIHR3byBjYXNlczogZXh0ZW5kaW5nIGFuIGV4aXN0aW5nIHJ1biBieSBjaGFuZ2luZyBhbiBlbmRwb2ludCwgb3IgbWVyZ2luZyB0d28gcnVucyBieSBjaGFuZ2luZyBhbiBpbnRlcmlvciBlbGVtZW50IHN1Y2ggdGhhdCB0aGUgY29tYmluZWQgc3VtIG9mIHR3byBhZGphY2VudCBkaWZmZXJlbmNlcyBjYW4gYmUgc3BsaXQgaW50byB0d28gZXF1YWwgaGFsdmVzLiIsInRyYWNlIjoiRm9yIG51bXMgPSBbMSwgMiwgNiwgN10sIGRpZmZzIGQgPSBbMSwgNCwgMV0uIExlZnQgcnVucyA9IFsxLCAxLCAxXSwgcmlnaHQgcnVucyA9IFsxLCAxLCAxXS4gSW50ZXJpb3IgY2hlY2sgYXQgaW5kZXggMSBjb21iaW5lcyBkWzBdICsgZFsxXSA9IDUsIHdoaWNoIGRvZXMgbm90IGRpdmlkZSBldmVubHksIGJ1dCBlZGdlIGNoYW5nZXMgYW5kIGluZGl2aWR1YWwgcnVucyB5aWVsZCBtYXggbGVuZ3RoIDMuIiwidGltZSI6Ik8obikgdGltZSBjb21wbGV4aXR5LCB3aGVyZSBuIGlzIHRoZSBsZW5ndGggb2YgbnVtcywgYmVjYXVzZSB3ZSBwZXJmb3JtIGEgY29uc3RhbnQgbnVtYmVyIG9mIGxpbmVhciBzY2FucyBvdmVyIHRoZSBhcnJheS4iLCJzcGFjZSI6Ik8obikgYXV4aWxpYXJ5IHNwYWNlIGZvciBzdG9yaW5nIHRoZSBkaWZmZXJlbmNlIGFycmF5IGQgYW5kIHRoZSBsZWZ0IGFuZCByaWdodCBydW4tbGVuZ3RoIGFycmF5cy4iLCJ0cmFkZW9mZiI6IlJlcXVpcmVzIGFkZGl0aW9uYWwgbGluZWFyIHNwYWNlIGFycmF5cyBmb3IgbGVmdCBhbmQgcmlnaHQgcnVucyBpbnN0ZWFkIG9mIGEgc2luZ2xlLXBhc3MgY29uc3RhbnQgc3BhY2UgYXBwcm9hY2guIiwic3RlcHMiOlsiQ29tcHV0ZSB0aGUgYWRqYWNlbnQgZGlmZmVyZW5jZSBhcnJheSBkIG9mIHNpemUgbiAtIDEuIiwiQ2FsY3VsYXRlIGxlZnQgcnVuIGxlbmd0aHMgb2YgaWRlbnRpY2FsIGFkamFjZW50IGRpZmZlcmVuY2VzLiIsIkNhbGN1bGF0ZSByaWdodCBydW4gbGVuZ3RocyBvZiBpZGVudGljYWwgYWRqYWNlbnQgZGlmZmVyZW5jZXMuIiwiRXZhbHVhdGUgdGhlIG1heGltdW0gcG9zc2libGUgYXJpdGhtZXRpYyBzZXF1ZW5jZSBsZW5ndGggYnkgbW9kaWZ5aW5nIGFuIGVuZHBvaW50LiIsIkl0ZXJhdGUgdGhyb3VnaCBpbnRlcmlvciBlbGVtZW50cyB0byBjaGVjayBpZiBtZXJnaW5nIGFkamFjZW50IHJ1bnMgdmlhIG9uZSBtb2RpZmljYXRpb24geSJdfX19 -->
<!-- lc-pusher:problem:end -->
