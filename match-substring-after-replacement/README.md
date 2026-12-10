# Match Substring After Replacement

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Hard](https://img.shields.io/badge/Difficulty-Hard-b42350?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/match-substring-after-replacement/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Determine if string sub can become a substring of s after applying zero or more allowed character replacements from mappings. Returns a boolean value.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Match Substring After Replacement | Java | O(m \* n / 64 + K), where n is the length of s, m is the length of sub, and K is the number of mappings. BitSet operations process 64 bits at a time. | O(n + K) auxiliary space to store character occurrence BitSets for string s and the adjacency list for mappings. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Match Substring After Replacement

> **Key idea:** Use bitsets to track valid starting indices in s for each character in sub, updating potential matches incrementally from left to right.

The solution builds an adjacency list for character replacements and maps every character's indices in s using BitSet. It initializes all possible starting indices in s as valid, then iteratively checks each character in sub. For each character, it computes the set of indices where allowed replacement characters appear in s, shifts the set to align with the current sub index, and intersects it with the running valid starts bitset.

<details>
<summary>Walk through the approach</summary>

**Dry run**

s = "fool3e7bar", sub = "leet", mappings = \[\["e","3"\],\["t","7"\]\]. Character 'l' can match 'l' at index 0 and 3. Character 'e' can match 'e' and '3'. Valid start indices are filtered down until a valid substring match remains.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Populate BitSets for every character marking their occurrence indices in s."]
  step1["Build an adjacency array representing all allowed target replacements for each character."]
  step2["Initialize a BitSet of valid start indices of size n - m + 1 to true."]
  step3["Iterate through each character of sub, collect allowed characters in s using the adjacency"]
  step4["Perform a bitwise AND between the shifted allowed positions and the running validStarts Bi"]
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

BitSet operations provide significant speedups via bit-parallelism, but consume fixed memory overhead for the ASCII character range regardless of actual character variety.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ik1hdGNoIFN1YnN0cmluZyBBZnRlciBSZXBsYWNlbWVudCIsImRpZmZpY3VsdHkiOiJIYXJkIiwib3ZlcnZpZXciOiJEZXRlcm1pbmUgaWYgc3RyaW5nIHN1YiBjYW4gYmVjb21lIGEgc3Vic3RyaW5nIG9mIHMgYWZ0ZXIgYXBwbHlpbmcgemVybyBvciBtb3JlIGFsbG93ZWQgY2hhcmFjdGVyIHJlcGxhY2VtZW50cyBmcm9tIG1hcHBpbmdzLiBSZXR1cm5zIGEgYm9vbGVhbiB2YWx1ZS4iLCJub3RlcyI6eyIwNzZjMTliNWI1OGI0MGNjZTVhODAxMWM4ZjQ4MzUxZjI0NmIzODBhMDY1MTdjNGM2N2U2MmIwYTY2MGM0M2ZkIjp7InNjaGVtYSI6MiwibmFtZSI6Ik1hdGNoIFN1YnN0cmluZyBBZnRlciBSZXBsYWNlbWVudCIsInByb2JsZW1PdmVydmlldyI6IkRldGVybWluZSBpZiBzdHJpbmcgc3ViIGNhbiBiZWNvbWUgYSBzdWJzdHJpbmcgb2YgcyBhZnRlciBhcHBseWluZyB6ZXJvIG9yIG1vcmUgYWxsb3dlZCBjaGFyYWN0ZXIgcmVwbGFjZW1lbnRzIGZyb20gbWFwcGluZ3MuIFJldHVybnMgYSBib29sZWFuIHZhbHVlLiIsImlkZWEiOiJVc2UgYml0c2V0cyB0byB0cmFjayB2YWxpZCBzdGFydGluZyBpbmRpY2VzIGluIHMgZm9yIGVhY2ggY2hhcmFjdGVyIGluIHN1YiwgdXBkYXRpbmcgcG90ZW50aWFsIG1hdGNoZXMgaW5jcmVtZW50YWxseSBmcm9tIGxlZnQgdG8gcmlnaHQuIiwiZXhwbGFuYXRpb24iOiJUaGUgc29sdXRpb24gYnVpbGRzIGFuIGFkamFjZW5jeSBsaXN0IGZvciBjaGFyYWN0ZXIgcmVwbGFjZW1lbnRzIGFuZCBtYXBzIGV2ZXJ5IGNoYXJhY3RlcidzIGluZGljZXMgaW4gcyB1c2luZyBCaXRTZXQuIEl0IGluaXRpYWxpemVzIGFsbCBwb3NzaWJsZSBzdGFydGluZyBpbmRpY2VzIGluIHMgYXMgdmFsaWQsIHRoZW4gaXRlcmF0aXZlbHkgY2hlY2tzIGVhY2ggY2hhcmFjdGVyIGluIHN1Yi4gRm9yIGVhY2ggY2hhcmFjdGVyLCBpdCBjb21wdXRlcyB0aGUgc2V0IG9mIGluZGljZXMgd2hlcmUgYWxsb3dlZCByZXBsYWNlbWVudCBjaGFyYWN0ZXJzIGFwcGVhciBpbiBzLCBzaGlmdHMgdGhlIHNldCB0byBhbGlnbiB3aXRoIHRoZSBjdXJyZW50IHN1YiBpbmRleCwgYW5kIGludGVyc2VjdHMgaXQgd2l0aCB0aGUgcnVubmluZyB2YWxpZCBzdGFydHMgYml0c2V0LiIsInRyYWNlIjoicyA9IFwiZm9vbDNlN2JhclwiLCBzdWIgPSBcImxlZXRcIiwgbWFwcGluZ3MgPSBbW1wiZVwiLFwiM1wiXSxbXCJ0XCIsXCI3XCJdXS4gQ2hhcmFjdGVyICdsJyBjYW4gbWF0Y2ggJ2wnIGF0IGluZGV4IDAgYW5kIDMuIENoYXJhY3RlciAnZScgY2FuIG1hdGNoICdlJyBhbmQgJzMnLiBWYWxpZCBzdGFydCBpbmRpY2VzIGFyZSBmaWx0ZXJlZCBkb3duIHVudGlsIGEgdmFsaWQgc3Vic3RyaW5nIG1hdGNoIHJlbWFpbnMuIiwidGltZSI6Ik8obSAqIG4gLyA2NCArIEspLCB3aGVyZSBuIGlzIHRoZSBsZW5ndGggb2YgcywgbSBpcyB0aGUgbGVuZ3RoIG9mIHN1YiwgYW5kIEsgaXMgdGhlIG51bWJlciBvZiBtYXBwaW5ncy4gQml0U2V0IG9wZXJhdGlvbnMgcHJvY2VzcyA2NCBiaXRzIGF0IGEgdGltZS4iLCJzcGFjZSI6Ik8obiArIEspIGF1eGlsaWFyeSBzcGFjZSB0byBzdG9yZSBjaGFyYWN0ZXIgb2NjdXJyZW5jZSBCaXRTZXRzIGZvciBzdHJpbmcgcyBhbmQgdGhlIGFkamFjZW5jeSBsaXN0IGZvciBtYXBwaW5ncy4iLCJ0cmFkZW9mZiI6IkJpdFNldCBvcGVyYXRpb25zIHByb3ZpZGUgc2lnbmlmaWNhbnQgc3BlZWR1cHMgdmlhIGJpdC1wYXJhbGxlbGlzbSwgYnV0IGNvbnN1bWUgZml4ZWQgbWVtb3J5IG92ZXJoZWFkIGZvciB0aGUgQVNDSUkgY2hhcmFjdGVyIHJhbmdlIHJlZ2FyZGxlc3Mgb2YgYWN0dWFsIGNoYXJhY3RlciB2YXJpZXR5LiIsInN0ZXBzIjpbIlBvcHVsYXRlIEJpdFNldHMgZm9yIGV2ZXJ5IGNoYXJhY3RlciBtYXJraW5nIHRoZWlyIG9jY3VycmVuY2UgaW5kaWNlcyBpbiBzLiIsIkJ1aWxkIGFuIGFkamFjZW5jeSBhcnJheSByZXByZXNlbnRpbmcgYWxsIGFsbG93ZWQgdGFyZ2V0IHJlcGxhY2VtZW50cyBmb3IgZWFjaCBjaGFyYWN0ZXIuIiwiSW5pdGlhbGl6ZSBhIEJpdFNldCBvZiB2YWxpZCBzdGFydCBpbmRpY2VzIG9mIHNpemUgbiAtIG0gKyAxIHRvIHRydWUuIiwiSXRlcmF0ZSB0aHJvdWdoIGVhY2ggY2hhcmFjdGVyIG9mIHN1YiwgY29sbGVjdCBhbGxvd2VkIGNoYXJhY3RlcnMgaW4gcyB1c2luZyB0aGUgYWRqYWNlbmN5IiwiUGVyZm9ybSBhIGJpdHdpc2UgQU5EIGJldHdlZW4gdGhlIHNoaWZ0ZWQgYWxsb3dlZCBwb3NpdGlvbnMgYW5kIHRoZSBydW5uaW5nIHZhbGlkU3RhcnRzIEJpIl19fX0= -->
<!-- lc-pusher:problem:end -->
