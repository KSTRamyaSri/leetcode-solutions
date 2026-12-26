# Toggle Light Bulbs

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-087f5b?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/toggle-light-bulbs/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given a list of light bulb toggle operations, determine which light bulbs remain switched on at the end. Return the sorted list of numbers for the bulbs that are on.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Toggle Light Bulbs | Java | O(N + M) where N is the length of bulbs and M is the total number of bulbs (100). | O(M) auxiliary space for the boolean array of size 101 and the result list. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Toggle Light Bulbs

> **Key idea:** Use a boolean array to track the state of each bulb, toggling the state for each occurrence in the input list, and then collect all bulbs that end up on.

We initialize a boolean array of size 101 to keep track of the state of bulbs numbered 1 through 100. As we iterate through the input bulbs list, we flip the boolean value at the index corresponding to the bulb number. After processing all inputs, we iterate from 1 to 100 and add indices with a true value to the result list.

<details>
<summary>Walk through the approach</summary>

**Dry run**

bulbs = \[10, 30, 20, 10\]. After 10: isOn\[10\]=true. After 30: isOn\[30\]=true. After 20: isOn\[20\]=true. After 10: isOn\[10\]=false. Result collects indices with true: \[20, 30\].

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Initialize a boolean array isOn of size 101 with false values."]
  step1["Iterate through each bulb number in the input list and negate the boolean value at that in"]
  step2["Iterate from index 1 to 100 to check which bulbs are on."]
  step3["Add indices with true values to the result list in ascending order."]
  step4["Return the result list."]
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

Requires fixed extra space proportional to the maximum possible bulb number rather than the input size alone.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IlRvZ2dsZSBMaWdodCBCdWxicyIsImRpZmZpY3VsdHkiOiJFYXN5Iiwib3ZlcnZpZXciOiJHaXZlbiBhIGxpc3Qgb2YgbGlnaHQgYnVsYiB0b2dnbGUgb3BlcmF0aW9ucywgZGV0ZXJtaW5lIHdoaWNoIGxpZ2h0IGJ1bGJzIHJlbWFpbiBzd2l0Y2hlZCBvbiBhdCB0aGUgZW5kLiBSZXR1cm4gdGhlIHNvcnRlZCBsaXN0IG9mIG51bWJlcnMgZm9yIHRoZSBidWxicyB0aGF0IGFyZSBvbi4iLCJub3RlcyI6eyIxZTFhMGQ0NTI3OGU1YjQxYTRhNDMxYTY5NTJkMTJmMzhlYzJkZDlkMDlmOTQ4NDY0NDI0Y2YxYzRmOTY3YmUyIjp7InNjaGVtYSI6MiwibmFtZSI6IlRvZ2dsZSBMaWdodCBCdWxicyIsInByb2JsZW1PdmVydmlldyI6IkdpdmVuIGEgbGlzdCBvZiBsaWdodCBidWxiIHRvZ2dsZSBvcGVyYXRpb25zLCBkZXRlcm1pbmUgd2hpY2ggbGlnaHQgYnVsYnMgcmVtYWluIHN3aXRjaGVkIG9uIGF0IHRoZSBlbmQuIFJldHVybiB0aGUgc29ydGVkIGxpc3Qgb2YgbnVtYmVycyBmb3IgdGhlIGJ1bGJzIHRoYXQgYXJlIG9uLiIsImlkZWEiOiJVc2UgYSBib29sZWFuIGFycmF5IHRvIHRyYWNrIHRoZSBzdGF0ZSBvZiBlYWNoIGJ1bGIsIHRvZ2dsaW5nIHRoZSBzdGF0ZSBmb3IgZWFjaCBvY2N1cnJlbmNlIGluIHRoZSBpbnB1dCBsaXN0LCBhbmQgdGhlbiBjb2xsZWN0IGFsbCBidWxicyB0aGF0IGVuZCB1cCBvbi4iLCJleHBsYW5hdGlvbiI6IldlIGluaXRpYWxpemUgYSBib29sZWFuIGFycmF5IG9mIHNpemUgMTAxIHRvIGtlZXAgdHJhY2sgb2YgdGhlIHN0YXRlIG9mIGJ1bGJzIG51bWJlcmVkIDEgdGhyb3VnaCAxMDAuIEFzIHdlIGl0ZXJhdGUgdGhyb3VnaCB0aGUgaW5wdXQgYnVsYnMgbGlzdCwgd2UgZmxpcCB0aGUgYm9vbGVhbiB2YWx1ZSBhdCB0aGUgaW5kZXggY29ycmVzcG9uZGluZyB0byB0aGUgYnVsYiBudW1iZXIuIEFmdGVyIHByb2Nlc3NpbmcgYWxsIGlucHV0cywgd2UgaXRlcmF0ZSBmcm9tIDEgdG8gMTAwIGFuZCBhZGQgaW5kaWNlcyB3aXRoIGEgdHJ1ZSB2YWx1ZSB0byB0aGUgcmVzdWx0IGxpc3QuIiwidHJhY2UiOiJidWxicyA9IFsxMCwgMzAsIDIwLCAxMF0uIEFmdGVyIDEwOiBpc09uWzEwXT10cnVlLiBBZnRlciAzMDogaXNPblszMF09dHJ1ZS4gQWZ0ZXIgMjA6IGlzT25bMjBdPXRydWUuIEFmdGVyIDEwOiBpc09uWzEwXT1mYWxzZS4gUmVzdWx0IGNvbGxlY3RzIGluZGljZXMgd2l0aCB0cnVlOiBbMjAsIDMwXS4iLCJ0aW1lIjoiTyhOICsgTSkgd2hlcmUgTiBpcyB0aGUgbGVuZ3RoIG9mIGJ1bGJzIGFuZCBNIGlzIHRoZSB0b3RhbCBudW1iZXIgb2YgYnVsYnMgKDEwMCkuIiwic3BhY2UiOiJPKE0pIGF1eGlsaWFyeSBzcGFjZSBmb3IgdGhlIGJvb2xlYW4gYXJyYXkgb2Ygc2l6ZSAxMDEgYW5kIHRoZSByZXN1bHQgbGlzdC4iLCJ0cmFkZW9mZiI6IlJlcXVpcmVzIGZpeGVkIGV4dHJhIHNwYWNlIHByb3BvcnRpb25hbCB0byB0aGUgbWF4aW11bSBwb3NzaWJsZSBidWxiIG51bWJlciByYXRoZXIgdGhhbiB0aGUgaW5wdXQgc2l6ZSBhbG9uZS4iLCJzdGVwcyI6WyJJbml0aWFsaXplIGEgYm9vbGVhbiBhcnJheSBpc09uIG9mIHNpemUgMTAxIHdpdGggZmFsc2UgdmFsdWVzLiIsIkl0ZXJhdGUgdGhyb3VnaCBlYWNoIGJ1bGIgbnVtYmVyIGluIHRoZSBpbnB1dCBsaXN0IGFuZCBuZWdhdGUgdGhlIGJvb2xlYW4gdmFsdWUgYXQgdGhhdCBpbiIsIkl0ZXJhdGUgZnJvbSBpbmRleCAxIHRvIDEwMCB0byBjaGVjayB3aGljaCBidWxicyBhcmUgb24uIiwiQWRkIGluZGljZXMgd2l0aCB0cnVlIHZhbHVlcyB0byB0aGUgcmVzdWx0IGxpc3QgaW4gYXNjZW5kaW5nIG9yZGVyLiIsIlJldHVybiB0aGUgcmVzdWx0IGxpc3QuIl19fX0= -->
<!-- lc-pusher:problem:end -->
