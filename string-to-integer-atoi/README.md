# String to Integer (atoi)

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/string-to-integer-atoi/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

The input asks to convert a string into a 32-bit signed integer following specific whitespace, sign, and overflow rules. The output is the resulting integer value.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · String to Integer (atoi) | Java | O(n) where n is the length of the string, because each character is visited at most once. | O(1) auxiliary space, because only a few scalar variables are used regardless of string length. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · String to Integer (atoi)

> **Key idea:** Iterate through the string sequentially while tracking sign and checking for potential 32-bit integer overflow before each multiplication step.

The solution first skips any leading space characters using a pointer. It then checks for an optional '+' or '-' sign to determine the multiplier. Next, it loops through consecutive digits, converting character codes to numeric values while checking against Integer.MAX\_VALUE / 10 to prevent arithmetic overflow. Finally, it returns the accumulated result multiplied by the sign.

<details>
<summary>Walk through the approach</summary>

**Dry run**

Input: "-42". i=0, skip spaces. i=1, sign=-1. i=2, digit=4, res=4. i=3, digit=2, res=42. Return 42 \* -1 = -42.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Skip leading whitespace characters by advancing the pointer."]
  step1["Check for an optional sign character and set the sign multiplier accordingly."]
  step2["Iterate through subsequent characters as long as they are valid digits."]
  step3["Check for potential overflow conditions before updating the accumulated result."]
  step4["Multiply the accumulated result by the sign and return."]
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

Requires manual overflow bounds checking since standard arithmetic overflows silently in Java.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IlN0cmluZyB0byBJbnRlZ2VyIChhdG9pKSIsImRpZmZpY3VsdHkiOiJNZWRpdW0iLCJvdmVydmlldyI6IlRoZSBpbnB1dCBhc2tzIHRvIGNvbnZlcnQgYSBzdHJpbmcgaW50byBhIDMyLWJpdCBzaWduZWQgaW50ZWdlciBmb2xsb3dpbmcgc3BlY2lmaWMgd2hpdGVzcGFjZSwgc2lnbiwgYW5kIG92ZXJmbG93IHJ1bGVzLiBUaGUgb3V0cHV0IGlzIHRoZSByZXN1bHRpbmcgaW50ZWdlciB2YWx1ZS4iLCJub3RlcyI6eyJlMTIwZmVmMDk4NGUwYWQyNTRkZDg1ZTZiNzU5YzhiY2IzNTk4MDJlOWQ0NTc3MGRhMWU0YjBhZWE0MjkzNmU2Ijp7InNjaGVtYSI6MiwibmFtZSI6IlN0cmluZyB0byBJbnRlZ2VyIChhdG9pKSIsInByb2JsZW1PdmVydmlldyI6IlRoZSBpbnB1dCBhc2tzIHRvIGNvbnZlcnQgYSBzdHJpbmcgaW50byBhIDMyLWJpdCBzaWduZWQgaW50ZWdlciBmb2xsb3dpbmcgc3BlY2lmaWMgd2hpdGVzcGFjZSwgc2lnbiwgYW5kIG92ZXJmbG93IHJ1bGVzLiBUaGUgb3V0cHV0IGlzIHRoZSByZXN1bHRpbmcgaW50ZWdlciB2YWx1ZS4iLCJpZGVhIjoiSXRlcmF0ZSB0aHJvdWdoIHRoZSBzdHJpbmcgc2VxdWVudGlhbGx5IHdoaWxlIHRyYWNraW5nIHNpZ24gYW5kIGNoZWNraW5nIGZvciBwb3RlbnRpYWwgMzItYml0IGludGVnZXIgb3ZlcmZsb3cgYmVmb3JlIGVhY2ggbXVsdGlwbGljYXRpb24gc3RlcC4iLCJleHBsYW5hdGlvbiI6IlRoZSBzb2x1dGlvbiBmaXJzdCBza2lwcyBhbnkgbGVhZGluZyBzcGFjZSBjaGFyYWN0ZXJzIHVzaW5nIGEgcG9pbnRlci4gSXQgdGhlbiBjaGVja3MgZm9yIGFuIG9wdGlvbmFsICcrJyBvciAnLScgc2lnbiB0byBkZXRlcm1pbmUgdGhlIG11bHRpcGxpZXIuIE5leHQsIGl0IGxvb3BzIHRocm91Z2ggY29uc2VjdXRpdmUgZGlnaXRzLCBjb252ZXJ0aW5nIGNoYXJhY3RlciBjb2RlcyB0byBudW1lcmljIHZhbHVlcyB3aGlsZSBjaGVja2luZyBhZ2FpbnN0IEludGVnZXIuTUFYX1ZBTFVFIC8gMTAgdG8gcHJldmVudCBhcml0aG1ldGljIG92ZXJmbG93LiBGaW5hbGx5LCBpdCByZXR1cm5zIHRoZSBhY2N1bXVsYXRlZCByZXN1bHQgbXVsdGlwbGllZCBieSB0aGUgc2lnbi4iLCJ0cmFjZSI6IklucHV0OiBcIi00MlwiLiBpPTAsIHNraXAgc3BhY2VzLiBpPTEsIHNpZ249LTEuIGk9MiwgZGlnaXQ9NCwgcmVzPTQuIGk9MywgZGlnaXQ9MiwgcmVzPTQyLiBSZXR1cm4gNDIgKiAtMSA9IC00Mi4iLCJ0aW1lIjoiTyhuKSB3aGVyZSBuIGlzIHRoZSBsZW5ndGggb2YgdGhlIHN0cmluZywgYmVjYXVzZSBlYWNoIGNoYXJhY3RlciBpcyB2aXNpdGVkIGF0IG1vc3Qgb25jZS4iLCJzcGFjZSI6Ik8oMSkgYXV4aWxpYXJ5IHNwYWNlLCBiZWNhdXNlIG9ubHkgYSBmZXcgc2NhbGFyIHZhcmlhYmxlcyBhcmUgdXNlZCByZWdhcmRsZXNzIG9mIHN0cmluZyBsZW5ndGguIiwidHJhZGVvZmYiOiJSZXF1aXJlcyBtYW51YWwgb3ZlcmZsb3cgYm91bmRzIGNoZWNraW5nIHNpbmNlIHN0YW5kYXJkIGFyaXRobWV0aWMgb3ZlcmZsb3dzIHNpbGVudGx5IGluIEphdmEuIiwic3RlcHMiOlsiU2tpcCBsZWFkaW5nIHdoaXRlc3BhY2UgY2hhcmFjdGVycyBieSBhZHZhbmNpbmcgdGhlIHBvaW50ZXIuIiwiQ2hlY2sgZm9yIGFuIG9wdGlvbmFsIHNpZ24gY2hhcmFjdGVyIGFuZCBzZXQgdGhlIHNpZ24gbXVsdGlwbGllciBhY2NvcmRpbmdseS4iLCJJdGVyYXRlIHRocm91Z2ggc3Vic2VxdWVudCBjaGFyYWN0ZXJzIGFzIGxvbmcgYXMgdGhleSBhcmUgdmFsaWQgZGlnaXRzLiIsIkNoZWNrIGZvciBwb3RlbnRpYWwgb3ZlcmZsb3cgY29uZGl0aW9ucyBiZWZvcmUgdXBkYXRpbmcgdGhlIGFjY3VtdWxhdGVkIHJlc3VsdC4iLCJNdWx0aXBseSB0aGUgYWNjdW11bGF0ZWQgcmVzdWx0IGJ5IHRoZSBzaWduIGFuZCByZXR1cm4uIl19fX0= -->
<!-- lc-pusher:problem:end -->
