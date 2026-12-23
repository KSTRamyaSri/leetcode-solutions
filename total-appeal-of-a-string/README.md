# Total Appeal of A String

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Hard](https://img.shields.io/badge/Difficulty-Hard-b42350?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/total-appeal-of-a-string/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given a string s, calculate the sum of the appeal (number of distinct characters) of all its possible substrings. The output is the total appeal sum as a 64-bit integer.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Total Appeal of A String | Java | O(n) where n is the length of the string, because we loop through the string once with constant-time array lookups. | O(1) auxiliary space, because the tracking array lastPos has a fixed size of 26 for lowercase English letters. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Total Appeal of A String

> **Key idea:** Compute the contribution of each character ending at index i by tracking its last seen position, adding this to the running appeal sum of substrings ending at i.

We iterate through the string and maintain the current appeal sum for all substrings ending at the current index. For each character, its contribution to new substrings is determined by its distance from its previous occurrence, since it adds 1 distinct character to all substrings starting after its last position up to the current index.

<details>
<summary>Walk through the approach</summary>

**Dry run**

For s = "aba": i=0 ('a', last=-1): curr=1, total=1, last\['a'\]=0. i=1 ('b', last=-1): curr=1+2=3, total=1+3=4, last\['b'\]=1. i=2 ('a', last=0): curr=3 + (2-0)=5, total=4+5=9, last\['a'\]=2. Final total = 9.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize an array lastPos of size 26 with values -1 to record the most recent index of e"]
  step1["Initialize totalAppeal and currAppeal to 0."]
  step2["Iterate through the string s character by character using index i."]
  step3["Calculate the contribution of the current character as i - lastPos ch and update currAppe"]
  step4["Add currAppeal to totalAppeal and update lastPos ch to the current index i."]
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

Requires maintaining a fixed-size frequency/position array which restricts the solution to fixed alphabets unless resized.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IlRvdGFsIEFwcGVhbCBvZiBBIFN0cmluZyIsImRpZmZpY3VsdHkiOiJIYXJkIiwib3ZlcnZpZXciOiJHaXZlbiBhIHN0cmluZyBzLCBjYWxjdWxhdGUgdGhlIHN1bSBvZiB0aGUgYXBwZWFsIChudW1iZXIgb2YgZGlzdGluY3QgY2hhcmFjdGVycykgb2YgYWxsIGl0cyBwb3NzaWJsZSBzdWJzdHJpbmdzLiBUaGUgb3V0cHV0IGlzIHRoZSB0b3RhbCBhcHBlYWwgc3VtIGFzIGEgNjQtYml0IGludGVnZXIuIiwibm90ZXMiOnsiMDI2OWVhMGFkYmQxMDhiOGZkNWNiYTk3Mzc1NzZjZmQwNTkzODM2MmRiMmZkOGY2Zjg5OGM5OTljN2VkMjdmMSI6eyJzY2hlbWEiOjIsIm5hbWUiOiJUb3RhbCBBcHBlYWwgb2YgQSBTdHJpbmciLCJwcm9ibGVtT3ZlcnZpZXciOiJHaXZlbiBhIHN0cmluZyBzLCBjYWxjdWxhdGUgdGhlIHN1bSBvZiB0aGUgYXBwZWFsIChudW1iZXIgb2YgZGlzdGluY3QgY2hhcmFjdGVycykgb2YgYWxsIGl0cyBwb3NzaWJsZSBzdWJzdHJpbmdzLiBUaGUgb3V0cHV0IGlzIHRoZSB0b3RhbCBhcHBlYWwgc3VtIGFzIGEgNjQtYml0IGludGVnZXIuIiwiaWRlYSI6IkNvbXB1dGUgdGhlIGNvbnRyaWJ1dGlvbiBvZiBlYWNoIGNoYXJhY3RlciBlbmRpbmcgYXQgaW5kZXggaSBieSB0cmFja2luZyBpdHMgbGFzdCBzZWVuIHBvc2l0aW9uLCBhZGRpbmcgdGhpcyB0byB0aGUgcnVubmluZyBhcHBlYWwgc3VtIG9mIHN1YnN0cmluZ3MgZW5kaW5nIGF0IGkuIiwiZXhwbGFuYXRpb24iOiJXZSBpdGVyYXRlIHRocm91Z2ggdGhlIHN0cmluZyBhbmQgbWFpbnRhaW4gdGhlIGN1cnJlbnQgYXBwZWFsIHN1bSBmb3IgYWxsIHN1YnN0cmluZ3MgZW5kaW5nIGF0IHRoZSBjdXJyZW50IGluZGV4LiBGb3IgZWFjaCBjaGFyYWN0ZXIsIGl0cyBjb250cmlidXRpb24gdG8gbmV3IHN1YnN0cmluZ3MgaXMgZGV0ZXJtaW5lZCBieSBpdHMgZGlzdGFuY2UgZnJvbSBpdHMgcHJldmlvdXMgb2NjdXJyZW5jZSwgc2luY2UgaXQgYWRkcyAxIGRpc3RpbmN0IGNoYXJhY3RlciB0byBhbGwgc3Vic3RyaW5ncyBzdGFydGluZyBhZnRlciBpdHMgbGFzdCBwb3NpdGlvbiB1cCB0byB0aGUgY3VycmVudCBpbmRleC4iLCJ0cmFjZSI6IkZvciBzID0gXCJhYmFcIjogaT0wICgnYScsIGxhc3Q9LTEpOiBjdXJyPTEsIHRvdGFsPTEsIGxhc3RbJ2EnXT0wLiBpPTEgKCdiJywgbGFzdD0tMSk6IGN1cnI9MSsyPTMsIHRvdGFsPTErMz00LCBsYXN0WydiJ109MS4gaT0yICgnYScsIGxhc3Q9MCk6IGN1cnI9MyArICgyLTApPTUsIHRvdGFsPTQrNT05LCBsYXN0WydhJ109Mi4gRmluYWwgdG90YWwgPSA5LiIsInRpbWUiOiJPKG4pIHdoZXJlIG4gaXMgdGhlIGxlbmd0aCBvZiB0aGUgc3RyaW5nLCBiZWNhdXNlIHdlIGxvb3AgdGhyb3VnaCB0aGUgc3RyaW5nIG9uY2Ugd2l0aCBjb25zdGFudC10aW1lIGFycmF5IGxvb2t1cHMuIiwic3BhY2UiOiJPKDEpIGF1eGlsaWFyeSBzcGFjZSwgYmVjYXVzZSB0aGUgdHJhY2tpbmcgYXJyYXkgbGFzdFBvcyBoYXMgYSBmaXhlZCBzaXplIG9mIDI2IGZvciBsb3dlcmNhc2UgRW5nbGlzaCBsZXR0ZXJzLiIsInRyYWRlb2ZmIjoiUmVxdWlyZXMgbWFpbnRhaW5pbmcgYSBmaXhlZC1zaXplIGZyZXF1ZW5jeS9wb3NpdGlvbiBhcnJheSB3aGljaCByZXN0cmljdHMgdGhlIHNvbHV0aW9uIHRvIGZpeGVkIGFscGhhYmV0cyB1bmxlc3MgcmVzaXplZC4iLCJzdGVwcyI6WyJJbml0aWFsaXplIGFuIGFycmF5IGxhc3RQb3Mgb2Ygc2l6ZSAyNiB3aXRoIHZhbHVlcyAtMSB0byByZWNvcmQgdGhlIG1vc3QgcmVjZW50IGluZGV4IG9mIGUiLCJJbml0aWFsaXplIHRvdGFsQXBwZWFsIGFuZCBjdXJyQXBwZWFsIHRvIDAuIiwiSXRlcmF0ZSB0aHJvdWdoIHRoZSBzdHJpbmcgcyBjaGFyYWN0ZXIgYnkgY2hhcmFjdGVyIHVzaW5nIGluZGV4IGkuIiwiQ2FsY3VsYXRlIHRoZSBjb250cmlidXRpb24gb2YgdGhlIGN1cnJlbnQgY2hhcmFjdGVyIGFzIGkgLSBsYXN0UG9zW2NoXSBhbmQgdXBkYXRlIGN1cnJBcHBlIiwiQWRkIGN1cnJBcHBlYWwgdG8gdG90YWxBcHBlYWwgYW5kIHVwZGF0ZSBsYXN0UG9zW2NoXSB0byB0aGUgY3VycmVudCBpbmRleCBpLiJdfX19 -->
<!-- lc-pusher:problem:end -->
