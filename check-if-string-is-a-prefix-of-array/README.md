# Check If String Is a Prefix of Array

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-087f5b?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Determine if a given string s can be formed by concatenating an initial sequence of strings from the array words. Returns true if such a prefix exists, and false otherwise.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Check If String Is a Prefix of Array | Java | O(N \* M) where N is the number of words and M is the maximum length of a word, because we concatenate strings up to the length of s. | O(S) auxiliary space where S is the length of string s, used by the StringBuilder to store the prefix. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Check If String Is a Prefix of Array

> **Key idea:** Iteratively append words to a builder and compare its length and content with s to short-circuit early.

The solution initializes an empty StringBuilder. It loops through each word in the array, appending the word to the builder. If the accumulated length exceeds the length of s, it immediately returns false. If the lengths match, it checks for exact string equality and returns the result. If the loop finishes without matching, it returns false.

<details>
<summary>Walk through the approach</summary>

**Dry run**

s = "abc", words = \["a", "bc", "d"\]. 1. Append "a": prefix = "a", length 1   3. 2. Append "bc": prefix = "abc", length 3 == 3. prefix.toString().equals("abc") is true. Returns true.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize an empty StringBuilder named prefix."]
  step1["Iterate through each word in the words array."]
  step2["Append the current word to prefix."]
  step3["Return false if the length of prefix exceeds the length of s."]
  step4["Return true if the length of prefix equals s and the contents match, otherwise continue."]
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

StringBuilder allocation matches the prefix length, avoiding extra overhead but requiring space proportional to the prefix size.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IkNoZWNrIElmIFN0cmluZyBJcyBhIFByZWZpeCBvZiBBcnJheSIsImRpZmZpY3VsdHkiOiJFYXN5Iiwib3ZlcnZpZXciOiJEZXRlcm1pbmUgaWYgYSBnaXZlbiBzdHJpbmcgcyBjYW4gYmUgZm9ybWVkIGJ5IGNvbmNhdGVuYXRpbmcgYW4gaW5pdGlhbCBzZXF1ZW5jZSBvZiBzdHJpbmdzIGZyb20gdGhlIGFycmF5IHdvcmRzLiBSZXR1cm5zIHRydWUgaWYgc3VjaCBhIHByZWZpeCBleGlzdHMsIGFuZCBmYWxzZSBvdGhlcndpc2UuIiwibm90ZXMiOnsiNDNlMGQ0Y2RlZTJiOTdjZmNmZGUxY2VhYjNhMjZlODY3NDE1Y2YxZmJjYTYyMzFlOGUwMGM5YjkzZWU2YWYzOCI6eyJzY2hlbWEiOjIsIm5hbWUiOiJDaGVjayBJZiBTdHJpbmcgSXMgYSBQcmVmaXggb2YgQXJyYXkiLCJwcm9ibGVtT3ZlcnZpZXciOiJEZXRlcm1pbmUgaWYgYSBnaXZlbiBzdHJpbmcgcyBjYW4gYmUgZm9ybWVkIGJ5IGNvbmNhdGVuYXRpbmcgYW4gaW5pdGlhbCBzZXF1ZW5jZSBvZiBzdHJpbmdzIGZyb20gdGhlIGFycmF5IHdvcmRzLiBSZXR1cm5zIHRydWUgaWYgc3VjaCBhIHByZWZpeCBleGlzdHMsIGFuZCBmYWxzZSBvdGhlcndpc2UuIiwiaWRlYSI6Ikl0ZXJhdGl2ZWx5IGFwcGVuZCB3b3JkcyB0byBhIGJ1aWxkZXIgYW5kIGNvbXBhcmUgaXRzIGxlbmd0aCBhbmQgY29udGVudCB3aXRoIHMgdG8gc2hvcnQtY2lyY3VpdCBlYXJseS4iLCJleHBsYW5hdGlvbiI6IlRoZSBzb2x1dGlvbiBpbml0aWFsaXplcyBhbiBlbXB0eSBTdHJpbmdCdWlsZGVyLiBJdCBsb29wcyB0aHJvdWdoIGVhY2ggd29yZCBpbiB0aGUgYXJyYXksIGFwcGVuZGluZyB0aGUgd29yZCB0byB0aGUgYnVpbGRlci4gSWYgdGhlIGFjY3VtdWxhdGVkIGxlbmd0aCBleGNlZWRzIHRoZSBsZW5ndGggb2YgcywgaXQgaW1tZWRpYXRlbHkgcmV0dXJucyBmYWxzZS4gSWYgdGhlIGxlbmd0aHMgbWF0Y2gsIGl0IGNoZWNrcyBmb3IgZXhhY3Qgc3RyaW5nIGVxdWFsaXR5IGFuZCByZXR1cm5zIHRoZSByZXN1bHQuIElmIHRoZSBsb29wIGZpbmlzaGVzIHdpdGhvdXQgbWF0Y2hpbmcsIGl0IHJldHVybnMgZmFsc2UuIiwidHJhY2UiOiJzID0gXCJhYmNcIiwgd29yZHMgPSBbXCJhXCIsIFwiYmNcIiwgXCJkXCJdLlxuMS4gQXBwZW5kIFwiYVwiOiBwcmVmaXggPSBcImFcIiwgbGVuZ3RoIDEgPCAzLlxuMi4gQXBwZW5kIFwiYmNcIjogcHJlZml4ID0gXCJhYmNcIiwgbGVuZ3RoIDMgPT0gMy4gcHJlZml4LnRvU3RyaW5nKCkuZXF1YWxzKFwiYWJjXCIpIGlzIHRydWUuIFJldHVybnMgdHJ1ZS4iLCJ0aW1lIjoiTyhOICogTSkgd2hlcmUgTiBpcyB0aGUgbnVtYmVyIG9mIHdvcmRzIGFuZCBNIGlzIHRoZSBtYXhpbXVtIGxlbmd0aCBvZiBhIHdvcmQsIGJlY2F1c2Ugd2UgY29uY2F0ZW5hdGUgc3RyaW5ncyB1cCB0byB0aGUgbGVuZ3RoIG9mIHMuIiwic3BhY2UiOiJPKFMpIGF1eGlsaWFyeSBzcGFjZSB3aGVyZSBTIGlzIHRoZSBsZW5ndGggb2Ygc3RyaW5nIHMsIHVzZWQgYnkgdGhlIFN0cmluZ0J1aWxkZXIgdG8gc3RvcmUgdGhlIHByZWZpeC4iLCJ0cmFkZW9mZiI6IlN0cmluZ0J1aWxkZXIgYWxsb2NhdGlvbiBtYXRjaGVzIHRoZSBwcmVmaXggbGVuZ3RoLCBhdm9pZGluZyBleHRyYSBvdmVyaGVhZCBidXQgcmVxdWlyaW5nIHNwYWNlIHByb3BvcnRpb25hbCB0byB0aGUgcHJlZml4IHNpemUuIiwic3RlcHMiOlsiSW5pdGlhbGl6ZSBhbiBlbXB0eSBTdHJpbmdCdWlsZGVyIG5hbWVkIHByZWZpeC4iLCJJdGVyYXRlIHRocm91Z2ggZWFjaCB3b3JkIGluIHRoZSB3b3JkcyBhcnJheS4iLCJBcHBlbmQgdGhlIGN1cnJlbnQgd29yZCB0byBwcmVmaXguIiwiUmV0dXJuIGZhbHNlIGlmIHRoZSBsZW5ndGggb2YgcHJlZml4IGV4Y2VlZHMgdGhlIGxlbmd0aCBvZiBzLiIsIlJldHVybiB0cnVlIGlmIHRoZSBsZW5ndGggb2YgcHJlZml4IGVxdWFscyBzIGFuZCB0aGUgY29udGVudHMgbWF0Y2gsIG90aGVyd2lzZSBjb250aW51ZS4iXX19fQ== -->
<!-- lc-pusher:problem:end -->
