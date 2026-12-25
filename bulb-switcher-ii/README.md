# Bulb Switcher II

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/bulb-switcher-ii/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given n bulbs and a specific number of button presses with four different toggle operations, return the number of distinct bulb status configurations possible. The output is an integer representing the count of unique end states.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Bulb Switcher II | Java | O(1) because the solution uses constant-time conditional checks. | O(1) auxiliary space as no additional data structures are allocated. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Bulb Switcher II

> **Key idea:** The number of unique states stops growing after a small number of presses and bulbs due to cyclic button interactions, allowing the result to be computed via direct condition checks.

The solution evaluates edge cases for small values of n and presses where the number of combinations is strictly constrained. For larger inputs, the number of reachable configurations saturates at a maximum of 8 distinct states.

<details>
<summary>Walk through the approach</summary>

**Dry run**

Given n = 1, presses = 1. Since presses   0 and n = 1, it returns 2 possible statuses (\[off\] and \[on\]).

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Check if presses is 0 if so, return 1 since no bulbs change state."]
  step1["Handle n = 1 separately by returning 2 possible states."]
  step2["Handle n = 2 by returning 3 states for 1 press and 4 states for 2 or more presses."]
  step3["For n = 3, return 4 states if presses is 1, 7 states if presses is 2, and 8 states for pr"]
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

Extremely fast execution with O(1) complexity, but relies on hardcoded mathematical bounds derived from the problem constraints rather than dynamic simulation.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IkJ1bGIgU3dpdGNoZXIgSUkiLCJkaWZmaWN1bHR5IjoiTWVkaXVtIiwib3ZlcnZpZXciOiJHaXZlbiBuIGJ1bGJzIGFuZCBhIHNwZWNpZmljIG51bWJlciBvZiBidXR0b24gcHJlc3NlcyB3aXRoIGZvdXIgZGlmZmVyZW50IHRvZ2dsZSBvcGVyYXRpb25zLCByZXR1cm4gdGhlIG51bWJlciBvZiBkaXN0aW5jdCBidWxiIHN0YXR1cyBjb25maWd1cmF0aW9ucyBwb3NzaWJsZS4gVGhlIG91dHB1dCBpcyBhbiBpbnRlZ2VyIHJlcHJlc2VudGluZyB0aGUgY291bnQgb2YgdW5pcXVlIGVuZCBzdGF0ZXMuIiwibm90ZXMiOnsiMDIwOWU5MjcyNjc4YjNlNzZkNDI2M2Q4ODgyOWI5YzNjYTEwZjZjMGZmOThhODBiMmIxMDhiNzYwNWY4Njk2YyI6eyJzY2hlbWEiOjIsIm5hbWUiOiJCdWxiIFN3aXRjaGVyIElJIiwicHJvYmxlbU92ZXJ2aWV3IjoiR2l2ZW4gbiBidWxicyBhbmQgYSBzcGVjaWZpYyBudW1iZXIgb2YgYnV0dG9uIHByZXNzZXMgd2l0aCBmb3VyIGRpZmZlcmVudCB0b2dnbGUgb3BlcmF0aW9ucywgcmV0dXJuIHRoZSBudW1iZXIgb2YgZGlzdGluY3QgYnVsYiBzdGF0dXMgY29uZmlndXJhdGlvbnMgcG9zc2libGUuIFRoZSBvdXRwdXQgaXMgYW4gaW50ZWdlciByZXByZXNlbnRpbmcgdGhlIGNvdW50IG9mIHVuaXF1ZSBlbmQgc3RhdGVzLiIsImlkZWEiOiJUaGUgbnVtYmVyIG9mIHVuaXF1ZSBzdGF0ZXMgc3RvcHMgZ3Jvd2luZyBhZnRlciBhIHNtYWxsIG51bWJlciBvZiBwcmVzc2VzIGFuZCBidWxicyBkdWUgdG8gY3ljbGljIGJ1dHRvbiBpbnRlcmFjdGlvbnMsIGFsbG93aW5nIHRoZSByZXN1bHQgdG8gYmUgY29tcHV0ZWQgdmlhIGRpcmVjdCBjb25kaXRpb24gY2hlY2tzLiIsImV4cGxhbmF0aW9uIjoiVGhlIHNvbHV0aW9uIGV2YWx1YXRlcyBlZGdlIGNhc2VzIGZvciBzbWFsbCB2YWx1ZXMgb2YgbiBhbmQgcHJlc3NlcyB3aGVyZSB0aGUgbnVtYmVyIG9mIGNvbWJpbmF0aW9ucyBpcyBzdHJpY3RseSBjb25zdHJhaW5lZC4gRm9yIGxhcmdlciBpbnB1dHMsIHRoZSBudW1iZXIgb2YgcmVhY2hhYmxlIGNvbmZpZ3VyYXRpb25zIHNhdHVyYXRlcyBhdCBhIG1heGltdW0gb2YgOCBkaXN0aW5jdCBzdGF0ZXMuIiwidHJhY2UiOiJHaXZlbiBuID0gMSwgcHJlc3NlcyA9IDEuIFNpbmNlIHByZXNzZXMgPiAwIGFuZCBuID0gMSwgaXQgcmV0dXJucyAyIHBvc3NpYmxlIHN0YXR1c2VzIChbb2ZmXSBhbmQgW29uXSkuIiwidGltZSI6Ik8oMSkgYmVjYXVzZSB0aGUgc29sdXRpb24gdXNlcyBjb25zdGFudC10aW1lIGNvbmRpdGlvbmFsIGNoZWNrcy4iLCJzcGFjZSI6Ik8oMSkgYXV4aWxpYXJ5IHNwYWNlIGFzIG5vIGFkZGl0aW9uYWwgZGF0YSBzdHJ1Y3R1cmVzIGFyZSBhbGxvY2F0ZWQuIiwidHJhZGVvZmYiOiJFeHRyZW1lbHkgZmFzdCBleGVjdXRpb24gd2l0aCBPKDEpIGNvbXBsZXhpdHksIGJ1dCByZWxpZXMgb24gaGFyZGNvZGVkIG1hdGhlbWF0aWNhbCBib3VuZHMgZGVyaXZlZCBmcm9tIHRoZSBwcm9ibGVtIGNvbnN0cmFpbnRzIHJhdGhlciB0aGFuIGR5bmFtaWMgc2ltdWxhdGlvbi4iLCJzdGVwcyI6WyJDaGVjayBpZiBwcmVzc2VzIGlzIDA7IGlmIHNvLCByZXR1cm4gMSBzaW5jZSBubyBidWxicyBjaGFuZ2Ugc3RhdGUuIiwiSGFuZGxlIG4gPSAxIHNlcGFyYXRlbHkgYnkgcmV0dXJuaW5nIDIgcG9zc2libGUgc3RhdGVzLiIsIkhhbmRsZSBuID0gMiBieSByZXR1cm5pbmcgMyBzdGF0ZXMgZm9yIDEgcHJlc3MgYW5kIDQgc3RhdGVzIGZvciAyIG9yIG1vcmUgcHJlc3Nlcy4iLCJGb3IgbiA+PSAzLCByZXR1cm4gNCBzdGF0ZXMgaWYgcHJlc3NlcyBpcyAxLCA3IHN0YXRlcyBpZiBwcmVzc2VzIGlzIDIsIGFuZCA4IHN0YXRlcyBmb3IgcHIiXX19fQ== -->
<!-- lc-pusher:problem:end -->
