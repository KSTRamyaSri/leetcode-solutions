# Minimum Deletions for At Most K Distinct Characters

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-087f5b?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

The input asks for the minimum number of character deletions required from a string so that the remaining string contains at most k distinct characters. The output is the minimum deletion count.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Minimum Deletions for At Most K Distinct Characters | Java | O(N + D log D) where N is the length of the string and D is the number of distinct characters, due to frequency counting and sorting the distinct frequencies. | O(U) auxiliary space where U is the alphabet size (26) to store frequencies and the counts array. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Minimum Deletions for At Most K Distinct Characters

> **Key idea:** To minimize deletions when reducing distinct characters to k, always remove all occurrences of the characters that have the smallest frequencies.

The solution counts the frequency of each character in the string. It identifies the total number of distinct characters present. If this count is already less than or equal to k, it returns zero. Otherwise, it extracts the non-zero frequencies, sorts them in ascending order, and sums up the smallest frequencies until the number of remaining distinct characters equals k.

<details>
<summary>Walk through the approach</summary>

**Dry run**

s = "yyyzz", k = 1. Frequencies: y=3, z=2. Distinct count = 2. Since 2   1, extract frequencies \[2, 3\]. Sort stays \[2, 3\]. toRemove = 2 - 1 = 1. Add smallest frequency counts\[0\] = 2 to deletions. Output = 2.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Count the frequency of each character in the input string using an integer array of size 2"]
  step1["Count how many distinct characters have a frequency greater than zero."]
  step2["Return 0 if the number of distinct characters is less than or equal to k."]
  step3["Store the non-zero frequencies in a separate array and sort them in ascending order."]
  step4["Sum the smallest frequencies up to the number of excess distinct characters to find the mi"]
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

Requires sorting the distinct character frequencies, which adds a logarithmic factor relative to the alphabet size.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ik1pbmltdW0gRGVsZXRpb25zIGZvciBBdCBNb3N0IEsgRGlzdGluY3QgQ2hhcmFjdGVycyIsImRpZmZpY3VsdHkiOiJFYXN5Iiwib3ZlcnZpZXciOiJUaGUgaW5wdXQgYXNrcyBmb3IgdGhlIG1pbmltdW0gbnVtYmVyIG9mIGNoYXJhY3RlciBkZWxldGlvbnMgcmVxdWlyZWQgZnJvbSBhIHN0cmluZyBzbyB0aGF0IHRoZSByZW1haW5pbmcgc3RyaW5nIGNvbnRhaW5zIGF0IG1vc3QgayBkaXN0aW5jdCBjaGFyYWN0ZXJzLiBUaGUgb3V0cHV0IGlzIHRoZSBtaW5pbXVtIGRlbGV0aW9uIGNvdW50LiIsIm5vdGVzIjp7IjZhZjI5NzE2NWIyNTAxYjM4NjhmZTIyZDAxNThmNjMzYTI2ZTFlYWIxZmFjODNhMWZlYjVkNzc2ZTRlYjIxMzAiOnsic2NoZW1hIjoyLCJuYW1lIjoiTWluaW11bSBEZWxldGlvbnMgZm9yIEF0IE1vc3QgSyBEaXN0aW5jdCBDaGFyYWN0ZXJzIiwicHJvYmxlbU92ZXJ2aWV3IjoiVGhlIGlucHV0IGFza3MgZm9yIHRoZSBtaW5pbXVtIG51bWJlciBvZiBjaGFyYWN0ZXIgZGVsZXRpb25zIHJlcXVpcmVkIGZyb20gYSBzdHJpbmcgc28gdGhhdCB0aGUgcmVtYWluaW5nIHN0cmluZyBjb250YWlucyBhdCBtb3N0IGsgZGlzdGluY3QgY2hhcmFjdGVycy4gVGhlIG91dHB1dCBpcyB0aGUgbWluaW11bSBkZWxldGlvbiBjb3VudC4iLCJpZGVhIjoiVG8gbWluaW1pemUgZGVsZXRpb25zIHdoZW4gcmVkdWNpbmcgZGlzdGluY3QgY2hhcmFjdGVycyB0byBrLCBhbHdheXMgcmVtb3ZlIGFsbCBvY2N1cnJlbmNlcyBvZiB0aGUgY2hhcmFjdGVycyB0aGF0IGhhdmUgdGhlIHNtYWxsZXN0IGZyZXF1ZW5jaWVzLiIsImV4cGxhbmF0aW9uIjoiVGhlIHNvbHV0aW9uIGNvdW50cyB0aGUgZnJlcXVlbmN5IG9mIGVhY2ggY2hhcmFjdGVyIGluIHRoZSBzdHJpbmcuIEl0IGlkZW50aWZpZXMgdGhlIHRvdGFsIG51bWJlciBvZiBkaXN0aW5jdCBjaGFyYWN0ZXJzIHByZXNlbnQuIElmIHRoaXMgY291bnQgaXMgYWxyZWFkeSBsZXNzIHRoYW4gb3IgZXF1YWwgdG8gaywgaXQgcmV0dXJucyB6ZXJvLiBPdGhlcndpc2UsIGl0IGV4dHJhY3RzIHRoZSBub24temVybyBmcmVxdWVuY2llcywgc29ydHMgdGhlbSBpbiBhc2NlbmRpbmcgb3JkZXIsIGFuZCBzdW1zIHVwIHRoZSBzbWFsbGVzdCBmcmVxdWVuY2llcyB1bnRpbCB0aGUgbnVtYmVyIG9mIHJlbWFpbmluZyBkaXN0aW5jdCBjaGFyYWN0ZXJzIGVxdWFscyBrLiIsInRyYWNlIjoicyA9IFwieXl5enpcIiwgayA9IDEuIEZyZXF1ZW5jaWVzOiB5PTMsIHo9Mi4gRGlzdGluY3QgY291bnQgPSAyLiBTaW5jZSAyID4gMSwgZXh0cmFjdCBmcmVxdWVuY2llcyBbMiwgM10uIFNvcnQgc3RheXMgWzIsIDNdLiB0b1JlbW92ZSA9IDIgLSAxID0gMS4gQWRkIHNtYWxsZXN0IGZyZXF1ZW5jeSBjb3VudHNbMF0gPSAyIHRvIGRlbGV0aW9ucy4gT3V0cHV0ID0gMi4iLCJ0aW1lIjoiTyhOICsgRCBsb2cgRCkgd2hlcmUgTiBpcyB0aGUgbGVuZ3RoIG9mIHRoZSBzdHJpbmcgYW5kIEQgaXMgdGhlIG51bWJlciBvZiBkaXN0aW5jdCBjaGFyYWN0ZXJzLCBkdWUgdG8gZnJlcXVlbmN5IGNvdW50aW5nIGFuZCBzb3J0aW5nIHRoZSBkaXN0aW5jdCBmcmVxdWVuY2llcy4iLCJzcGFjZSI6Ik8oVSkgYXV4aWxpYXJ5IHNwYWNlIHdoZXJlIFUgaXMgdGhlIGFscGhhYmV0IHNpemUgKDI2KSB0byBzdG9yZSBmcmVxdWVuY2llcyBhbmQgdGhlIGNvdW50cyBhcnJheS4iLCJ0cmFkZW9mZiI6IlJlcXVpcmVzIHNvcnRpbmcgdGhlIGRpc3RpbmN0IGNoYXJhY3RlciBmcmVxdWVuY2llcywgd2hpY2ggYWRkcyBhIGxvZ2FyaXRobWljIGZhY3RvciByZWxhdGl2ZSB0byB0aGUgYWxwaGFiZXQgc2l6ZS4iLCJzdGVwcyI6WyJDb3VudCB0aGUgZnJlcXVlbmN5IG9mIGVhY2ggY2hhcmFjdGVyIGluIHRoZSBpbnB1dCBzdHJpbmcgdXNpbmcgYW4gaW50ZWdlciBhcnJheSBvZiBzaXplIDIiLCJDb3VudCBob3cgbWFueSBkaXN0aW5jdCBjaGFyYWN0ZXJzIGhhdmUgYSBmcmVxdWVuY3kgZ3JlYXRlciB0aGFuIHplcm8uIiwiUmV0dXJuIDAgaWYgdGhlIG51bWJlciBvZiBkaXN0aW5jdCBjaGFyYWN0ZXJzIGlzIGxlc3MgdGhhbiBvciBlcXVhbCB0byBrLiIsIlN0b3JlIHRoZSBub24temVybyBmcmVxdWVuY2llcyBpbiBhIHNlcGFyYXRlIGFycmF5IGFuZCBzb3J0IHRoZW0gaW4gYXNjZW5kaW5nIG9yZGVyLiIsIlN1bSB0aGUgc21hbGxlc3QgZnJlcXVlbmNpZXMgdXAgdG8gdGhlIG51bWJlciBvZiBleGNlc3MgZGlzdGluY3QgY2hhcmFjdGVycyB0byBmaW5kIHRoZSBtaSJdfX19 -->
<!-- lc-pusher:problem:end -->
