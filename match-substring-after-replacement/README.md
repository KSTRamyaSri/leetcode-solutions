# Match Substring After Replacement

<!-- lc-pusher:problem:start -->
## Problem brief

[Open on LeetCode](https://leetcode.com/problems/match-substring-after-replacement/) · **Difficulty not recorded** · **2** approaches

Determine if a string sub can be formed from a substring of s using a given set of character replacement mappings. The output is a boolean indicating whether a valid match exists.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Original solution | Java | Pending | Pending |
| 2 · Match Substring After Replacement | Java | O(m \* n / 64) where n is the length of s and m is the length of sub, because BitSet operations process words of 64 bits. | O(n + Sigma^2) auxiliary space where Sigma is the character set size of 128, used for storing character position BitSets and the adjacency list. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Original solution

Study notes pending. The accepted code is already saved in the solution file.

#### Approach 2 · Match Substring After Replacement

> **Key idea:** Precompute allowed character mappings and indices in s, then use BitSet operations to track which starting indices remain valid for each character in sub.

The solution maps every ASCII character to a BitSet representing its indices in s. It constructs an adjacency list for allowed replacements. It initializes a BitSet of all possible starting indices from 0 to n-m. For each character in sub, it gathers all characters it can be replaced with, creates a BitSet of their positions in s, shifts this BitSet left by the current character's index in sub, and intersects it with the running valid starting positions. If at any point no valid starts remain, it returns false.

<details>
<summary>Walk through the approach</summary>

**Dry run**

s = "fool323", sub = "f12", mappings = \[\['1','l'\], \['2','3'\]\]; posInS stores indices of each character; adj stores replacements; validStarts filters indices starting at 0; after processing all characters in sub, validStarts is checked for non-empty state.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize BitSets for every character to store their indices in string s."]
  step1["Build an adjacency list for character replacements, including identity mappings."]
  step2["Initialize a BitSet of valid starting indices for sub within s."]
  step3["Iterate through each character in sub, compute allowed positions via replacements, shift t"]
  finish(["Done"])
  start --> step0 --> step1 --> step2 --> step3 --> finish
```

**Trade-off**

High memory overhead for large character sets due to multiple BitSets, but achieves fast bit-parallel execution for matching.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ik1hdGNoIFN1YnN0cmluZyBBZnRlciBSZXBsYWNlbWVudCIsImRpZmZpY3VsdHkiOiIiLCJvdmVydmlldyI6IkRldGVybWluZSBpZiBhIHN0cmluZyBzdWIgY2FuIGJlIGZvcm1lZCBmcm9tIGEgc3Vic3RyaW5nIG9mIHMgdXNpbmcgYSBnaXZlbiBzZXQgb2YgY2hhcmFjdGVyIHJlcGxhY2VtZW50IG1hcHBpbmdzLiBUaGUgb3V0cHV0IGlzIGEgYm9vbGVhbiBpbmRpY2F0aW5nIHdoZXRoZXIgYSB2YWxpZCBtYXRjaCBleGlzdHMuIiwibm90ZXMiOnsiMDc2YzE5YjViNThiNDBjY2U1YTgwMTFjOGY0ODM1MWYyNDZiMzgwYTA2NTE3YzRjNjdlNjJiMGE2NjBjNDNmZCI6eyJzY2hlbWEiOjIsIm5hbWUiOiJNYXRjaCBTdWJzdHJpbmcgQWZ0ZXIgUmVwbGFjZW1lbnQiLCJwcm9ibGVtT3ZlcnZpZXciOiJEZXRlcm1pbmUgaWYgYSBzdHJpbmcgc3ViIGNhbiBiZSBmb3JtZWQgZnJvbSBhIHN1YnN0cmluZyBvZiBzIHVzaW5nIGEgZ2l2ZW4gc2V0IG9mIGNoYXJhY3RlciByZXBsYWNlbWVudCBtYXBwaW5ncy4gVGhlIG91dHB1dCBpcyBhIGJvb2xlYW4gaW5kaWNhdGluZyB3aGV0aGVyIGEgdmFsaWQgbWF0Y2ggZXhpc3RzLiIsImlkZWEiOiJQcmVjb21wdXRlIGFsbG93ZWQgY2hhcmFjdGVyIG1hcHBpbmdzIGFuZCBpbmRpY2VzIGluIHMsIHRoZW4gdXNlIEJpdFNldCBvcGVyYXRpb25zIHRvIHRyYWNrIHdoaWNoIHN0YXJ0aW5nIGluZGljZXMgcmVtYWluIHZhbGlkIGZvciBlYWNoIGNoYXJhY3RlciBpbiBzdWIuIiwiZXhwbGFuYXRpb24iOiJUaGUgc29sdXRpb24gbWFwcyBldmVyeSBBU0NJSSBjaGFyYWN0ZXIgdG8gYSBCaXRTZXQgcmVwcmVzZW50aW5nIGl0cyBpbmRpY2VzIGluIHMuIEl0IGNvbnN0cnVjdHMgYW4gYWRqYWNlbmN5IGxpc3QgZm9yIGFsbG93ZWQgcmVwbGFjZW1lbnRzLiBJdCBpbml0aWFsaXplcyBhIEJpdFNldCBvZiBhbGwgcG9zc2libGUgc3RhcnRpbmcgaW5kaWNlcyBmcm9tIDAgdG8gbi1tLiBGb3IgZWFjaCBjaGFyYWN0ZXIgaW4gc3ViLCBpdCBnYXRoZXJzIGFsbCBjaGFyYWN0ZXJzIGl0IGNhbiBiZSByZXBsYWNlZCB3aXRoLCBjcmVhdGVzIGEgQml0U2V0IG9mIHRoZWlyIHBvc2l0aW9ucyBpbiBzLCBzaGlmdHMgdGhpcyBCaXRTZXQgbGVmdCBieSB0aGUgY3VycmVudCBjaGFyYWN0ZXIncyBpbmRleCBpbiBzdWIsIGFuZCBpbnRlcnNlY3RzIGl0IHdpdGggdGhlIHJ1bm5pbmcgdmFsaWQgc3RhcnRpbmcgcG9zaXRpb25zLiBJZiBhdCBhbnkgcG9pbnQgbm8gdmFsaWQgc3RhcnRzIHJlbWFpbiwgaXQgcmV0dXJucyBmYWxzZS4iLCJ0cmFjZSI6InMgPSBcImZvb2wzMjNcIiwgc3ViID0gXCJmMTJcIiwgbWFwcGluZ3MgPSBbWycxJywnbCddLCBbJzInLCczJ11dOyBwb3NJblMgc3RvcmVzIGluZGljZXMgb2YgZWFjaCBjaGFyYWN0ZXI7IGFkaiBzdG9yZXMgcmVwbGFjZW1lbnRzOyB2YWxpZFN0YXJ0cyBmaWx0ZXJzIGluZGljZXMgc3RhcnRpbmcgYXQgMDsgYWZ0ZXIgcHJvY2Vzc2luZyBhbGwgY2hhcmFjdGVycyBpbiBzdWIsIHZhbGlkU3RhcnRzIGlzIGNoZWNrZWQgZm9yIG5vbi1lbXB0eSBzdGF0ZS4iLCJ0aW1lIjoiTyhtICogbiAvIDY0KSB3aGVyZSBuIGlzIHRoZSBsZW5ndGggb2YgcyBhbmQgbSBpcyB0aGUgbGVuZ3RoIG9mIHN1YiwgYmVjYXVzZSBCaXRTZXQgb3BlcmF0aW9ucyBwcm9jZXNzIHdvcmRzIG9mIDY0IGJpdHMuIiwic3BhY2UiOiJPKG4gKyBTaWdtYV4yKSBhdXhpbGlhcnkgc3BhY2Ugd2hlcmUgU2lnbWEgaXMgdGhlIGNoYXJhY3RlciBzZXQgc2l6ZSBvZiAxMjgsIHVzZWQgZm9yIHN0b3JpbmcgY2hhcmFjdGVyIHBvc2l0aW9uIEJpdFNldHMgYW5kIHRoZSBhZGphY2VuY3kgbGlzdC4iLCJ0cmFkZW9mZiI6IkhpZ2ggbWVtb3J5IG92ZXJoZWFkIGZvciBsYXJnZSBjaGFyYWN0ZXIgc2V0cyBkdWUgdG8gbXVsdGlwbGUgQml0U2V0cywgYnV0IGFjaGlldmVzIGZhc3QgYml0LXBhcmFsbGVsIGV4ZWN1dGlvbiBmb3IgbWF0Y2hpbmcuIiwic3RlcHMiOlsiSW5pdGlhbGl6ZSBCaXRTZXRzIGZvciBldmVyeSBjaGFyYWN0ZXIgdG8gc3RvcmUgdGhlaXIgaW5kaWNlcyBpbiBzdHJpbmcgcy4iLCJCdWlsZCBhbiBhZGphY2VuY3kgbGlzdCBmb3IgY2hhcmFjdGVyIHJlcGxhY2VtZW50cywgaW5jbHVkaW5nIGlkZW50aXR5IG1hcHBpbmdzLiIsIkluaXRpYWxpemUgYSBCaXRTZXQgb2YgdmFsaWQgc3RhcnRpbmcgaW5kaWNlcyBmb3Igc3ViIHdpdGhpbiBzLiIsIkl0ZXJhdGUgdGhyb3VnaCBlYWNoIGNoYXJhY3RlciBpbiBzdWIsIGNvbXB1dGUgYWxsb3dlZCBwb3NpdGlvbnMgdmlhIHJlcGxhY2VtZW50cywgc2hpZnQgdCJdfX19 -->
<!-- lc-pusher:problem:end -->
