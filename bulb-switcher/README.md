# Bulb Switcher

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/bulb-switcher/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given n initially off bulbs toggled in n rounds according to their divisor positions, return the count of remaining active bulbs. The output represents the total number of bulbs that end up in the on state.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Bulb Switcher | Java | O(1) because computing the square root takes constant time. | O(1) auxiliary space because no additional memory structures are allocated. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Bulb Switcher

> **Key idea:** A bulb ends up on if and only if it is toggled an odd number of times, which happens exclusively for perfect square numbered bulbs.

Every round i toggles bulbs at multiples of i, meaning bulb k is toggled for each of its divisors. Divisors typically come in pairs (e.g., d and k/d), except when k is a perfect square where one divisor is repeated. Therefore, only bulbs with an odd number of divisors—perfect squares—remain on.

<details>
<summary>Walk through the approach</summary>

**Dry run**

For n = 10, the perfect squares less than or equal to 10 are 1, 4, and 9. The square root of 10 is 3.16, and casting to int gives 3.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Receive integer n representing the total number of bulbs."]
  step1["Compute the square root of n using Math.sqrt."]
  step2["Cast the resulting floating-point value to an integer to find the count of perfect squares"]
  step3["Return the integer result."]
  finish(["Done"])
  start --> step0 --> step1 --> step2 --> step3 --> finish
  classDef bookend fill:#c4f7e7,stroke:#268c75,color:#16372f,stroke-width:2px
  classDef lavender fill:#e9e3ff,stroke:#8269cc,color:#312354,stroke-width:2px
  classDef sky fill:#dcf0ff,stroke:#4d87b5,color:#203952,stroke-width:2px
  class start,finish bookend
  class step0 lavender
  class step1 sky
  class step2 lavender
  class step3 sky
```

**Trade-off**

Relies entirely on mathematical properties, meaning it cannot simulate the actual round-by-round state changes if required by a variant problem.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IkJ1bGIgU3dpdGNoZXIiLCJkaWZmaWN1bHR5IjoiTWVkaXVtIiwib3ZlcnZpZXciOiJHaXZlbiBuIGluaXRpYWxseSBvZmYgYnVsYnMgdG9nZ2xlZCBpbiBuIHJvdW5kcyBhY2NvcmRpbmcgdG8gdGhlaXIgZGl2aXNvciBwb3NpdGlvbnMsIHJldHVybiB0aGUgY291bnQgb2YgcmVtYWluaW5nIGFjdGl2ZSBidWxicy4gVGhlIG91dHB1dCByZXByZXNlbnRzIHRoZSB0b3RhbCBudW1iZXIgb2YgYnVsYnMgdGhhdCBlbmQgdXAgaW4gdGhlIG9uIHN0YXRlLiIsIm5vdGVzIjp7ImUwZjk2YjczMTBmN2ZiOTI0MmJlMTJkMDFlNzhhMWYzZjc4MDM5YjQ5NjBlOThjYTNhMzlmNmMwYThjMmYxOWIiOnsic2NoZW1hIjoyLCJuYW1lIjoiQnVsYiBTd2l0Y2hlciIsInByb2JsZW1PdmVydmlldyI6IkdpdmVuIG4gaW5pdGlhbGx5IG9mZiBidWxicyB0b2dnbGVkIGluIG4gcm91bmRzIGFjY29yZGluZyB0byB0aGVpciBkaXZpc29yIHBvc2l0aW9ucywgcmV0dXJuIHRoZSBjb3VudCBvZiByZW1haW5pbmcgYWN0aXZlIGJ1bGJzLiBUaGUgb3V0cHV0IHJlcHJlc2VudHMgdGhlIHRvdGFsIG51bWJlciBvZiBidWxicyB0aGF0IGVuZCB1cCBpbiB0aGUgb24gc3RhdGUuIiwiaWRlYSI6IkEgYnVsYiBlbmRzIHVwIG9uIGlmIGFuZCBvbmx5IGlmIGl0IGlzIHRvZ2dsZWQgYW4gb2RkIG51bWJlciBvZiB0aW1lcywgd2hpY2ggaGFwcGVucyBleGNsdXNpdmVseSBmb3IgcGVyZmVjdCBzcXVhcmUgbnVtYmVyZWQgYnVsYnMuIiwiZXhwbGFuYXRpb24iOiJFdmVyeSByb3VuZCBpIHRvZ2dsZXMgYnVsYnMgYXQgbXVsdGlwbGVzIG9mIGksIG1lYW5pbmcgYnVsYiBrIGlzIHRvZ2dsZWQgZm9yIGVhY2ggb2YgaXRzIGRpdmlzb3JzLiBEaXZpc29ycyB0eXBpY2FsbHkgY29tZSBpbiBwYWlycyAoZS5nLiwgZCBhbmQgay9kKSwgZXhjZXB0IHdoZW4gayBpcyBhIHBlcmZlY3Qgc3F1YXJlIHdoZXJlIG9uZSBkaXZpc29yIGlzIHJlcGVhdGVkLiBUaGVyZWZvcmUsIG9ubHkgYnVsYnMgd2l0aCBhbiBvZGQgbnVtYmVyIG9mIGRpdmlzb3Jz4oCUcGVyZmVjdCBzcXVhcmVz4oCUcmVtYWluIG9uLiIsInRyYWNlIjoiRm9yIG4gPSAxMCwgdGhlIHBlcmZlY3Qgc3F1YXJlcyBsZXNzIHRoYW4gb3IgZXF1YWwgdG8gMTAgYXJlIDEsIDQsIGFuZCA5LiBUaGUgc3F1YXJlIHJvb3Qgb2YgMTAgaXMgMy4xNiwgYW5kIGNhc3RpbmcgdG8gaW50IGdpdmVzIDMuIiwidGltZSI6Ik8oMSkgYmVjYXVzZSBjb21wdXRpbmcgdGhlIHNxdWFyZSByb290IHRha2VzIGNvbnN0YW50IHRpbWUuIiwic3BhY2UiOiJPKDEpIGF1eGlsaWFyeSBzcGFjZSBiZWNhdXNlIG5vIGFkZGl0aW9uYWwgbWVtb3J5IHN0cnVjdHVyZXMgYXJlIGFsbG9jYXRlZC4iLCJ0cmFkZW9mZiI6IlJlbGllcyBlbnRpcmVseSBvbiBtYXRoZW1hdGljYWwgcHJvcGVydGllcywgbWVhbmluZyBpdCBjYW5ub3Qgc2ltdWxhdGUgdGhlIGFjdHVhbCByb3VuZC1ieS1yb3VuZCBzdGF0ZSBjaGFuZ2VzIGlmIHJlcXVpcmVkIGJ5IGEgdmFyaWFudCBwcm9ibGVtLiIsInN0ZXBzIjpbIlJlY2VpdmUgaW50ZWdlciBuIHJlcHJlc2VudGluZyB0aGUgdG90YWwgbnVtYmVyIG9mIGJ1bGJzLiIsIkNvbXB1dGUgdGhlIHNxdWFyZSByb290IG9mIG4gdXNpbmcgTWF0aC5zcXJ0LiIsIkNhc3QgdGhlIHJlc3VsdGluZyBmbG9hdGluZy1wb2ludCB2YWx1ZSB0byBhbiBpbnRlZ2VyIHRvIGZpbmQgdGhlIGNvdW50IG9mIHBlcmZlY3Qgc3F1YXJlcyIsIlJldHVybiB0aGUgaW50ZWdlciByZXN1bHQuIl19fX0= -->
<!-- lc-pusher:problem:end -->
