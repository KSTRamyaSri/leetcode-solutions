# Replace All Digits with Characters

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-087f5b?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/replace-all-digits-with-characters/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given a string with letters at even indices and digits at odd indices, replace each digit with the character shifted forward by the digit's numeric value. Return the modified string.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Replace All Digits with Characters | Java | O(N) where N is the length of string s, because the loop traverses the array once. | O(N) auxiliary space, because converting the string to a character array and building the final string requires linear storage proportional to the input length. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Replace All Digits with Characters

> **Key idea:** Convert the string to a mutable character array and iterate through every odd index to compute the shifted character arithmetic in-place.

The solution converts the input string s into a char array because Java strings are immutable. It then iterates starting from index 1 with a step of 2. For each odd index i, the digit character s\[i\] is converted to its integer value by subtracting '0'. This integer is added to the preceding character chars\[i - 1\], and the resulting sum is cast back to a char to overwrite the digit. Finally, a new string is constructed from the modified character array and returned.

<details>
<summary>Walk through the approach</summary>

**Dry run**

Input: s = "a1c1e1", chars = \['a', '1', 'c', '1', 'e', '1'\], i = 1: chars\[1\] = 'a' + 1 = 'b'; i = 3: chars\[3\] = 'c' + 1 = 'd'; i = 5: chars\[5\] = 'e' + 1 = 'f'. Result: "abcdef".

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Convert the input string s into a mutable character array chars."]
  step1["Loop through the array starting at index 1 and incrementing by 2 to target every odd index"]
  step2["Calculate the shifted character by adding the numeric value of the digit at chars i to th"]
  step3["Update the digit at chars i with the newly computed character."]
  step4["Construct and return a new string from the modified chars array after the loop completes."]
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

Mutating a character array avoids repeated string concatenation overhead but requires allocating O(N) space for the array representation.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IlJlcGxhY2UgQWxsIERpZ2l0cyB3aXRoIENoYXJhY3RlcnMiLCJkaWZmaWN1bHR5IjoiRWFzeSIsIm92ZXJ2aWV3IjoiR2l2ZW4gYSBzdHJpbmcgd2l0aCBsZXR0ZXJzIGF0IGV2ZW4gaW5kaWNlcyBhbmQgZGlnaXRzIGF0IG9kZCBpbmRpY2VzLCByZXBsYWNlIGVhY2ggZGlnaXQgd2l0aCB0aGUgY2hhcmFjdGVyIHNoaWZ0ZWQgZm9yd2FyZCBieSB0aGUgZGlnaXQncyBudW1lcmljIHZhbHVlLiBSZXR1cm4gdGhlIG1vZGlmaWVkIHN0cmluZy4iLCJub3RlcyI6eyJkODY2NDMyNzA4NWM5N2ZkNjliYTk0ZjczOTBiNDZhZjE2YmYwZjg4NzhlZDhkMDZhN2IzYmI2YzI5NDU4MzkwIjp7InNjaGVtYSI6MiwibmFtZSI6IlJlcGxhY2UgQWxsIERpZ2l0cyB3aXRoIENoYXJhY3RlcnMiLCJwcm9ibGVtT3ZlcnZpZXciOiJHaXZlbiBhIHN0cmluZyB3aXRoIGxldHRlcnMgYXQgZXZlbiBpbmRpY2VzIGFuZCBkaWdpdHMgYXQgb2RkIGluZGljZXMsIHJlcGxhY2UgZWFjaCBkaWdpdCB3aXRoIHRoZSBjaGFyYWN0ZXIgc2hpZnRlZCBmb3J3YXJkIGJ5IHRoZSBkaWdpdCdzIG51bWVyaWMgdmFsdWUuIFJldHVybiB0aGUgbW9kaWZpZWQgc3RyaW5nLiIsImlkZWEiOiJDb252ZXJ0IHRoZSBzdHJpbmcgdG8gYSBtdXRhYmxlIGNoYXJhY3RlciBhcnJheSBhbmQgaXRlcmF0ZSB0aHJvdWdoIGV2ZXJ5IG9kZCBpbmRleCB0byBjb21wdXRlIHRoZSBzaGlmdGVkIGNoYXJhY3RlciBhcml0aG1ldGljIGluLXBsYWNlLiIsImV4cGxhbmF0aW9uIjoiVGhlIHNvbHV0aW9uIGNvbnZlcnRzIHRoZSBpbnB1dCBzdHJpbmcgcyBpbnRvIGEgY2hhciBhcnJheSBiZWNhdXNlIEphdmEgc3RyaW5ncyBhcmUgaW1tdXRhYmxlLiBJdCB0aGVuIGl0ZXJhdGVzIHN0YXJ0aW5nIGZyb20gaW5kZXggMSB3aXRoIGEgc3RlcCBvZiAyLiBGb3IgZWFjaCBvZGQgaW5kZXggaSwgdGhlIGRpZ2l0IGNoYXJhY3RlciBzW2ldIGlzIGNvbnZlcnRlZCB0byBpdHMgaW50ZWdlciB2YWx1ZSBieSBzdWJ0cmFjdGluZyAnMCcuIFRoaXMgaW50ZWdlciBpcyBhZGRlZCB0byB0aGUgcHJlY2VkaW5nIGNoYXJhY3RlciBjaGFyc1tpIC0gMV0sIGFuZCB0aGUgcmVzdWx0aW5nIHN1bSBpcyBjYXN0IGJhY2sgdG8gYSBjaGFyIHRvIG92ZXJ3cml0ZSB0aGUgZGlnaXQuIEZpbmFsbHksIGEgbmV3IHN0cmluZyBpcyBjb25zdHJ1Y3RlZCBmcm9tIHRoZSBtb2RpZmllZCBjaGFyYWN0ZXIgYXJyYXkgYW5kIHJldHVybmVkLiIsInRyYWNlIjoiSW5wdXQ6IHMgPSBcImExYzFlMVwiLCBjaGFycyA9IFsnYScsICcxJywgJ2MnLCAnMScsICdlJywgJzEnXSwgaSA9IDE6IGNoYXJzWzFdID0gJ2EnICsgMSA9ICdiJzsgaSA9IDM6IGNoYXJzWzNdID0gJ2MnICsgMSA9ICdkJzsgaSA9IDU6IGNoYXJzWzVdID0gJ2UnICsgMSA9ICdmJy4gUmVzdWx0OiBcImFiY2RlZlwiLiIsInRpbWUiOiJPKE4pIHdoZXJlIE4gaXMgdGhlIGxlbmd0aCBvZiBzdHJpbmcgcywgYmVjYXVzZSB0aGUgbG9vcCB0cmF2ZXJzZXMgdGhlIGFycmF5IG9uY2UuIiwic3BhY2UiOiJPKE4pIGF1eGlsaWFyeSBzcGFjZSwgYmVjYXVzZSBjb252ZXJ0aW5nIHRoZSBzdHJpbmcgdG8gYSBjaGFyYWN0ZXIgYXJyYXkgYW5kIGJ1aWxkaW5nIHRoZSBmaW5hbCBzdHJpbmcgcmVxdWlyZXMgbGluZWFyIHN0b3JhZ2UgcHJvcG9ydGlvbmFsIHRvIHRoZSBpbnB1dCBsZW5ndGguIiwidHJhZGVvZmYiOiJNdXRhdGluZyBhIGNoYXJhY3RlciBhcnJheSBhdm9pZHMgcmVwZWF0ZWQgc3RyaW5nIGNvbmNhdGVuYXRpb24gb3ZlcmhlYWQgYnV0IHJlcXVpcmVzIGFsbG9jYXRpbmcgTyhOKSBzcGFjZSBmb3IgdGhlIGFycmF5IHJlcHJlc2VudGF0aW9uLiIsInN0ZXBzIjpbIkNvbnZlcnQgdGhlIGlucHV0IHN0cmluZyBzIGludG8gYSBtdXRhYmxlIGNoYXJhY3RlciBhcnJheSBjaGFycy4iLCJMb29wIHRocm91Z2ggdGhlIGFycmF5IHN0YXJ0aW5nIGF0IGluZGV4IDEgYW5kIGluY3JlbWVudGluZyBieSAyIHRvIHRhcmdldCBldmVyeSBvZGQgaW5kZXgiLCJDYWxjdWxhdGUgdGhlIHNoaWZ0ZWQgY2hhcmFjdGVyIGJ5IGFkZGluZyB0aGUgbnVtZXJpYyB2YWx1ZSBvZiB0aGUgZGlnaXQgYXQgY2hhcnNbaV0gdG8gdGgiLCJVcGRhdGUgdGhlIGRpZ2l0IGF0IGNoYXJzW2ldIHdpdGggdGhlIG5ld2x5IGNvbXB1dGVkIGNoYXJhY3Rlci4iLCJDb25zdHJ1Y3QgYW5kIHJldHVybiBhIG5ldyBzdHJpbmcgZnJvbSB0aGUgbW9kaWZpZWQgY2hhcnMgYXJyYXkgYWZ0ZXIgdGhlIGxvb3AgY29tcGxldGVzLiJdfX19 -->
<!-- lc-pusher:problem:end -->
