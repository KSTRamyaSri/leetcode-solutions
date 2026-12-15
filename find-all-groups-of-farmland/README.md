# Find All Groups of Farmland

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-9a5b08?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/find-all-groups-of-farmland/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Given a 2D grid representing land and forest, find all rectangular groups of farmland. The output is a list of coordinate quadruplets representing the top-left and bottom-right corners of each rectangle.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Find All Groups of Farmland | Java | O(m \* n) where m is the number of rows and n is the number of columns, because each cell is visited and processed a constant number of times either during the initial scan, boundary expansion, or clearing phase | O(k) auxiliary space where k is the number of farmland rectangles stored in the result list, plus O(1) extra memory since the grid is modified in-place. |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Find All Groups of Farmland

> **Key idea:** Since the farmland regions are guaranteed to be rectangular, finding the top-left cell allows extending downwards and rightwards to determine the bottom-right corner in linear scan time.

The solution iterates through every cell in the grid. When it encounters a 1, it treats it as the top-left corner (r1, c1) of a farmland rectangle. It then scans downwards to find the bottom-most row (r2) and rightwards to find the right-most column (c2). Once the rectangle boundaries are established, it marks all cells within that rectangle as 0 to prevent re-processing, and adds the coordinates \[r1, c1, r2, c2\] to the result list.

<details>
<summary>Walk through the approach</summary>

**Dry run**

Input grid: \[\[1,0\],\[0,1\]\]. At r1=0, c1=0, value is 1. r2 extends to 0, c2 extends to 0. Rectangle \[0,0,0,0\] added. Grid cell (0,0) set to 0. Next at r1=1, c1=1, value is 1. r2 extends to 1, c2 extends to 1. Rectangle \[1,1,1,1\] added. Result: \[\[0,0,0,0\], \[1,1,1,1\]\].

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Iterate through each cell (r1, c1) in the 2D grid."]
  step1["If a cell contains 1, treat it as the top-left corner of a rectangle."]
  step2["Scan downward to find the bottom-most row r2 and rightward to find the right-most column c"]
  step3["Mark all cells within the found rectangle (r1 to r2, c1 to c2) as 0 to mark them as visite"]
  step4["Add the rectangle coordinates r1, c1, r2, c2 to the result list and continue the search."]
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

Mutates the input grid in-place to track visited cells, which saves auxiliary memory at the cost of altering the original data structure.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IkZpbmQgQWxsIEdyb3VwcyBvZiBGYXJtbGFuZCIsImRpZmZpY3VsdHkiOiJNZWRpdW0iLCJvdmVydmlldyI6IkdpdmVuIGEgMkQgZ3JpZCByZXByZXNlbnRpbmcgbGFuZCBhbmQgZm9yZXN0LCBmaW5kIGFsbCByZWN0YW5ndWxhciBncm91cHMgb2YgZmFybWxhbmQuIFRoZSBvdXRwdXQgaXMgYSBsaXN0IG9mIGNvb3JkaW5hdGUgcXVhZHJ1cGxldHMgcmVwcmVzZW50aW5nIHRoZSB0b3AtbGVmdCBhbmQgYm90dG9tLXJpZ2h0IGNvcm5lcnMgb2YgZWFjaCByZWN0YW5nbGUuIiwibm90ZXMiOnsiMDQ2YWUwZDY2NDQ4YzIwNjU1ZGFlMzMxNzdmMTJjYzNjMDFlM2RjZWEwY2ZiZjk3ZGQ1OTY2MjM0NWM2NzNkOCI6eyJzY2hlbWEiOjIsIm5hbWUiOiJGaW5kIEFsbCBHcm91cHMgb2YgRmFybWxhbmQiLCJwcm9ibGVtT3ZlcnZpZXciOiJHaXZlbiBhIDJEIGdyaWQgcmVwcmVzZW50aW5nIGxhbmQgYW5kIGZvcmVzdCwgZmluZCBhbGwgcmVjdGFuZ3VsYXIgZ3JvdXBzIG9mIGZhcm1sYW5kLiBUaGUgb3V0cHV0IGlzIGEgbGlzdCBvZiBjb29yZGluYXRlIHF1YWRydXBsZXRzIHJlcHJlc2VudGluZyB0aGUgdG9wLWxlZnQgYW5kIGJvdHRvbS1yaWdodCBjb3JuZXJzIG9mIGVhY2ggcmVjdGFuZ2xlLiIsImlkZWEiOiJTaW5jZSB0aGUgZmFybWxhbmQgcmVnaW9ucyBhcmUgZ3VhcmFudGVlZCB0byBiZSByZWN0YW5ndWxhciwgZmluZGluZyB0aGUgdG9wLWxlZnQgY2VsbCBhbGxvd3MgZXh0ZW5kaW5nIGRvd253YXJkcyBhbmQgcmlnaHR3YXJkcyB0byBkZXRlcm1pbmUgdGhlIGJvdHRvbS1yaWdodCBjb3JuZXIgaW4gbGluZWFyIHNjYW4gdGltZS4iLCJleHBsYW5hdGlvbiI6IlRoZSBzb2x1dGlvbiBpdGVyYXRlcyB0aHJvdWdoIGV2ZXJ5IGNlbGwgaW4gdGhlIGdyaWQuIFdoZW4gaXQgZW5jb3VudGVycyBhIDEsIGl0IHRyZWF0cyBpdCBhcyB0aGUgdG9wLWxlZnQgY29ybmVyIChyMSwgYzEpIG9mIGEgZmFybWxhbmQgcmVjdGFuZ2xlLiBJdCB0aGVuIHNjYW5zIGRvd253YXJkcyB0byBmaW5kIHRoZSBib3R0b20tbW9zdCByb3cgKHIyKSBhbmQgcmlnaHR3YXJkcyB0byBmaW5kIHRoZSByaWdodC1tb3N0IGNvbHVtbiAoYzIpLiBPbmNlIHRoZSByZWN0YW5nbGUgYm91bmRhcmllcyBhcmUgZXN0YWJsaXNoZWQsIGl0IG1hcmtzIGFsbCBjZWxscyB3aXRoaW4gdGhhdCByZWN0YW5nbGUgYXMgMCB0byBwcmV2ZW50IHJlLXByb2Nlc3NpbmcsIGFuZCBhZGRzIHRoZSBjb29yZGluYXRlcyBbcjEsIGMxLCByMiwgYzJdIHRvIHRoZSByZXN1bHQgbGlzdC4iLCJ0cmFjZSI6IklucHV0IGdyaWQ6IFtbMSwwXSxbMCwxXV0uIEF0IHIxPTAsIGMxPTAsIHZhbHVlIGlzIDEuIHIyIGV4dGVuZHMgdG8gMCwgYzIgZXh0ZW5kcyB0byAwLiBSZWN0YW5nbGUgWzAsMCwwLDBdIGFkZGVkLiBHcmlkIGNlbGwgKDAsMCkgc2V0IHRvIDAuIE5leHQgYXQgcjE9MSwgYzE9MSwgdmFsdWUgaXMgMS4gcjIgZXh0ZW5kcyB0byAxLCBjMiBleHRlbmRzIHRvIDEuIFJlY3RhbmdsZSBbMSwxLDEsMV0gYWRkZWQuIFJlc3VsdDogW1swLDAsMCwwXSwgWzEsMSwxLDFdXS4iLCJ0aW1lIjoiTyhtICogbikgd2hlcmUgbSBpcyB0aGUgbnVtYmVyIG9mIHJvd3MgYW5kIG4gaXMgdGhlIG51bWJlciBvZiBjb2x1bW5zLCBiZWNhdXNlIGVhY2ggY2VsbCBpcyB2aXNpdGVkIGFuZCBwcm9jZXNzZWQgYSBjb25zdGFudCBudW1iZXIgb2YgdGltZXMgZWl0aGVyIGR1cmluZyB0aGUgaW5pdGlhbCBzY2FuLCBib3VuZGFyeSBleHBhbnNpb24sIG9yIGNsZWFyaW5nIHBoYXNlIiwic3BhY2UiOiJPKGspIGF1eGlsaWFyeSBzcGFjZSB3aGVyZSBrIGlzIHRoZSBudW1iZXIgb2YgZmFybWxhbmQgcmVjdGFuZ2xlcyBzdG9yZWQgaW4gdGhlIHJlc3VsdCBsaXN0LCBwbHVzIE8oMSkgZXh0cmEgbWVtb3J5IHNpbmNlIHRoZSBncmlkIGlzIG1vZGlmaWVkIGluLXBsYWNlLiIsInRyYWRlb2ZmIjoiTXV0YXRlcyB0aGUgaW5wdXQgZ3JpZCBpbi1wbGFjZSB0byB0cmFjayB2aXNpdGVkIGNlbGxzLCB3aGljaCBzYXZlcyBhdXhpbGlhcnkgbWVtb3J5IGF0IHRoZSBjb3N0IG9mIGFsdGVyaW5nIHRoZSBvcmlnaW5hbCBkYXRhIHN0cnVjdHVyZS4iLCJzdGVwcyI6WyJJdGVyYXRlIHRocm91Z2ggZWFjaCBjZWxsIChyMSwgYzEpIGluIHRoZSAyRCBncmlkLiIsIklmIGEgY2VsbCBjb250YWlucyAxLCB0cmVhdCBpdCBhcyB0aGUgdG9wLWxlZnQgY29ybmVyIG9mIGEgcmVjdGFuZ2xlLiIsIlNjYW4gZG93bndhcmQgdG8gZmluZCB0aGUgYm90dG9tLW1vc3Qgcm93IHIyIGFuZCByaWdodHdhcmQgdG8gZmluZCB0aGUgcmlnaHQtbW9zdCBjb2x1bW4gYyIsIk1hcmsgYWxsIGNlbGxzIHdpdGhpbiB0aGUgZm91bmQgcmVjdGFuZ2xlIChyMSB0byByMiwgYzEgdG8gYzIpIGFzIDAgdG8gbWFyayB0aGVtIGFzIHZpc2l0ZSIsIkFkZCB0aGUgcmVjdGFuZ2xlIGNvb3JkaW5hdGVzIFtyMSwgYzEsIHIyLCBjMl0gdG8gdGhlIHJlc3VsdCBsaXN0IGFuZCBjb250aW51ZSB0aGUgc2VhcmNoLiJdfX19 -->
<!-- lc-pusher:problem:end -->
