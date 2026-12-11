# Subsequence After One Replacement

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/subsequence-after-one-replacement/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Determine if string s can become a subsequence of string t after replacing at most one character in s. Returns a boolean indicating feasibility.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · canMakeSubsequence | Java | O(n + m), where n is the length of s and m is the length of t, because both strings are traversed a constant number of times for prefix, suffix, and gap checks. | O(n) auxiliary space for storing the pref and suff arrays of size n. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · canMakeSubsequence

> **Key idea:** Compute prefix match ends and suffix match starts, then check if any single character can be replaced to bridge the gap.

The solution first checks if the length of s exceeds t, returning false immediately if so. It calculates a prefix array pref where pref\[i\] stores the earliest ending index in t for matching s\[0..i\]. It then calculates a suffix array suff where suff\[i\] stores the latest starting index in t for matching s\[i..n-1\]. If s is already a subsequence, it returns true. Otherwise, it iterates through each index i in s, assuming s\[i\] is the single replaced character, and verifies if there is at least one unused character in t between the prefix match end (left) and suffix match start (right).

<details>
<summary>Walk through the approach</summary>

**Dry run**

s = "cat", t = "chat". pref computes match indices for prefix segments. suff computes match indices for suffix segments. Checking index 1 ('a'), left = 0 ('c'), right = 2 ('t'), left + 1   right (0 + 1   2) holds, returns true.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Check if length of s is greater than length of t, returning false if true."]
  step1["Compute the pref array to store the earliest matching end index in t for each prefix of s."]
  step2["Return true if pref n - 1 != -1, meaning s is already a subsequence without replacements."]
  step3["Compute the suff array to store the latest matching start index in t for each suffix of s."]
  step4["Iterate through each index i, treating s i as the replaced character, and check if a vali"]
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

Uses additional O(n) memory for prefix and suffix arrays to optimize check times compared to a brute-force approach.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IlN1YnNlcXVlbmNlIEFmdGVyIE9uZSBSZXBsYWNlbWVudCIsImRpZmZpY3VsdHkiOiJNZWRpdW0iLCJvdmVydmlldyI6IkRldGVybWluZSBpZiBzdHJpbmcgcyBjYW4gYmVjb21lIGEgc3Vic2VxdWVuY2Ugb2Ygc3RyaW5nIHQgYWZ0ZXIgcmVwbGFjaW5nIGF0IG1vc3Qgb25lIGNoYXJhY3RlciBpbiBzLiBSZXR1cm5zIGEgYm9vbGVhbiBpbmRpY2F0aW5nIGZlYXNpYmlsaXR5LiIsIm5vdGVzIjp7IjlmOTg0OTk3YjM1MWNlMzU1MGZkMTFmY2UwMzA0NWMxNTBlMzk2NmEyYWExMzVmZTdiZjYxZTE3N2M1OWU5N2IiOnsic2NoZW1hIjoyLCJuYW1lIjoiY2FuTWFrZVN1YnNlcXVlbmNlIiwicHJvYmxlbU92ZXJ2aWV3IjoiRGV0ZXJtaW5lIGlmIHN0cmluZyBzIGNhbiBiZWNvbWUgYSBzdWJzZXF1ZW5jZSBvZiBzdHJpbmcgdCBhZnRlciByZXBsYWNpbmcgYXQgbW9zdCBvbmUgY2hhcmFjdGVyIGluIHMuIFJldHVybnMgYSBib29sZWFuIGluZGljYXRpbmcgZmVhc2liaWxpdHkuIiwiaWRlYSI6IkNvbXB1dGUgcHJlZml4IG1hdGNoIGVuZHMgYW5kIHN1ZmZpeCBtYXRjaCBzdGFydHMsIHRoZW4gY2hlY2sgaWYgYW55IHNpbmdsZSBjaGFyYWN0ZXIgY2FuIGJlIHJlcGxhY2VkIHRvIGJyaWRnZSB0aGUgZ2FwLiIsImV4cGxhbmF0aW9uIjoiVGhlIHNvbHV0aW9uIGZpcnN0IGNoZWNrcyBpZiB0aGUgbGVuZ3RoIG9mIHMgZXhjZWVkcyB0LCByZXR1cm5pbmcgZmFsc2UgaW1tZWRpYXRlbHkgaWYgc28uIEl0IGNhbGN1bGF0ZXMgYSBwcmVmaXggYXJyYXkgcHJlZiB3aGVyZSBwcmVmW2ldIHN0b3JlcyB0aGUgZWFybGllc3QgZW5kaW5nIGluZGV4IGluIHQgZm9yIG1hdGNoaW5nIHNbMC4uaV0uIEl0IHRoZW4gY2FsY3VsYXRlcyBhIHN1ZmZpeCBhcnJheSBzdWZmIHdoZXJlIHN1ZmZbaV0gc3RvcmVzIHRoZSBsYXRlc3Qgc3RhcnRpbmcgaW5kZXggaW4gdCBmb3IgbWF0Y2hpbmcgc1tpLi5uLTFdLiBJZiBzIGlzIGFscmVhZHkgYSBzdWJzZXF1ZW5jZSwgaXQgcmV0dXJucyB0cnVlLiBPdGhlcndpc2UsIGl0IGl0ZXJhdGVzIHRocm91Z2ggZWFjaCBpbmRleCBpIGluIHMsIGFzc3VtaW5nIHNbaV0gaXMgdGhlIHNpbmdsZSByZXBsYWNlZCBjaGFyYWN0ZXIsIGFuZCB2ZXJpZmllcyBpZiB0aGVyZSBpcyBhdCBsZWFzdCBvbmUgdW51c2VkIGNoYXJhY3RlciBpbiB0IGJldHdlZW4gdGhlIHByZWZpeCBtYXRjaCBlbmQgKGxlZnQpIGFuZCBzdWZmaXggbWF0Y2ggc3RhcnQgKHJpZ2h0KS4iLCJ0cmFjZSI6InMgPSBcImNhdFwiLCB0ID0gXCJjaGF0XCIuIHByZWYgY29tcHV0ZXMgbWF0Y2ggaW5kaWNlcyBmb3IgcHJlZml4IHNlZ21lbnRzLiBzdWZmIGNvbXB1dGVzIG1hdGNoIGluZGljZXMgZm9yIHN1ZmZpeCBzZWdtZW50cy4gQ2hlY2tpbmcgaW5kZXggMSAoJ2EnKSwgbGVmdCA9IDAgKCdjJyksIHJpZ2h0ID0gMiAoJ3QnKSwgbGVmdCArIDEgPCByaWdodCAoMCArIDEgPCAyKSBob2xkcywgcmV0dXJucyB0cnVlLiIsInRpbWUiOiJPKG4gKyBtKSwgd2hlcmUgbiBpcyB0aGUgbGVuZ3RoIG9mIHMgYW5kIG0gaXMgdGhlIGxlbmd0aCBvZiB0LCBiZWNhdXNlIGJvdGggc3RyaW5ncyBhcmUgdHJhdmVyc2VkIGEgY29uc3RhbnQgbnVtYmVyIG9mIHRpbWVzIGZvciBwcmVmaXgsIHN1ZmZpeCwgYW5kIGdhcCBjaGVja3MuIiwic3BhY2UiOiJPKG4pIGF1eGlsaWFyeSBzcGFjZSBmb3Igc3RvcmluZyB0aGUgcHJlZiBhbmQgc3VmZiBhcnJheXMgb2Ygc2l6ZSBuLiIsInRyYWRlb2ZmIjoiVXNlcyBhZGRpdGlvbmFsIE8obikgbWVtb3J5IGZvciBwcmVmaXggYW5kIHN1ZmZpeCBhcnJheXMgdG8gb3B0aW1pemUgY2hlY2sgdGltZXMgY29tcGFyZWQgdG8gYSBicnV0ZS1mb3JjZSBhcHByb2FjaC4iLCJzdGVwcyI6WyJDaGVjayBpZiBsZW5ndGggb2YgcyBpcyBncmVhdGVyIHRoYW4gbGVuZ3RoIG9mIHQsIHJldHVybmluZyBmYWxzZSBpZiB0cnVlLiIsIkNvbXB1dGUgdGhlIHByZWYgYXJyYXkgdG8gc3RvcmUgdGhlIGVhcmxpZXN0IG1hdGNoaW5nIGVuZCBpbmRleCBpbiB0IGZvciBlYWNoIHByZWZpeCBvZiBzLiIsIlJldHVybiB0cnVlIGlmIHByZWZbbiAtIDFdICE9IC0xLCBtZWFuaW5nIHMgaXMgYWxyZWFkeSBhIHN1YnNlcXVlbmNlIHdpdGhvdXQgcmVwbGFjZW1lbnRzLiIsIkNvbXB1dGUgdGhlIHN1ZmYgYXJyYXkgdG8gc3RvcmUgdGhlIGxhdGVzdCBtYXRjaGluZyBzdGFydCBpbmRleCBpbiB0IGZvciBlYWNoIHN1ZmZpeCBvZiBzLiIsIkl0ZXJhdGUgdGhyb3VnaCBlYWNoIGluZGV4IGksIHRyZWF0aW5nIHNbaV0gYXMgdGhlIHJlcGxhY2VkIGNoYXJhY3RlciwgYW5kIGNoZWNrIGlmIGEgdmFsaSJdfX19 -->
<!-- lc-pusher:problem:end -->
