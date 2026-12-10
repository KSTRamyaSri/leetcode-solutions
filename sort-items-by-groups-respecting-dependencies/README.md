# Sort Items by Groups Respecting Dependencies

<!-- lc-pusher:problem:start -->
## Problem brief

![Difficulty: Hard](https://img.shields.io/badge/Difficulty-Hard-b42350?style=flat-square) ![Approaches: 1](https://img.shields.io/badge/Approaches-1-6550c3?style=flat-square) ![Languages: 1](https://img.shields.io/badge/Languages-1-246895?style=flat-square)

[Open on LeetCode](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/) · **1** approach · [Compare approaches](#approach-comparison) · [Read the walkthroughs](#walkthroughs)

Sort items belonging to various groups such that group members are contiguous and all item dependencies are satisfied. Returns a valid sorted list of items or an empty list if a cycle prevents sorting.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Sort Items by Groups Respecting Dependencies | Python | O(V + E) where V is the number of items plus groups and E is the total number of dependencies, because each node and edge is processed a constant number of times during graph construction and Kahn's algorithm. | O(V + E) auxiliary space for storing the adjacency lists, in-degree arrays, queues, and sorted orders for both items and groups. |

## Walkthroughs

### Python · [View solution](solution.py)

#### Approach 1 · Sort Items by Groups Respecting Dependencies

> **Key idea:** Solve the problem using hierarchical topological sorting: one sort for items and another for groups, then combine them.

The algorithm first assigns unique group IDs to ungrouped items. It then constructs two separate directed graphs and computes in-degrees: an item-level graph capturing item dependencies and a group-level graph capturing dependencies between different groups. Kahn's algorithm for topological sorting is applied to both graphs. If valid orderings exist for both, items are grouped according to the item topological order and then assembled sequentially based on the group topological order.

<details>
<summary>Walk through the approach</summary>

**Dry run**

n = 3, m = 1, group = \[-1, 0, 0\], beforeItems = \[\[\], \[0\], \[1\]\]. Ungrouped item 0 gets group 1. item\_order = \[0, 1, 2\], group\_order = \[1, 0\]. Ordered groups map items into buckets, resulting in final output \[0, 1, 2\].

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Assign unique group IDs to any items with group -1."]
  step1["Build item-level and group-level dependency graphs alongside their respective in-degree ar"]
  step2["Perform topological sort on the item-level graph to obtain a valid item order."]
  step3["Perform topological sort on the group-level graph to obtain a valid group order."]
  step4["Bucket the sorted items into their respective groups and assemble the final result using t"]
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

Requires creating distinct surrogate groups for ungrouped items, which increases the total number of nodes in the group-level graph up to n + m.

</details>

<!-- lc-pusher-records:problem eyJ0aXRsZSI6IlNvcnQgSXRlbXMgYnkgR3JvdXBzIFJlc3BlY3RpbmcgRGVwZW5kZW5jaWVzIiwiZGlmZmljdWx0eSI6IkhhcmQiLCJvdmVydmlldyI6IlNvcnQgaXRlbXMgYmVsb25naW5nIHRvIHZhcmlvdXMgZ3JvdXBzIHN1Y2ggdGhhdCBncm91cCBtZW1iZXJzIGFyZSBjb250aWd1b3VzIGFuZCBhbGwgaXRlbSBkZXBlbmRlbmNpZXMgYXJlIHNhdGlzZmllZC4gUmV0dXJucyBhIHZhbGlkIHNvcnRlZCBsaXN0IG9mIGl0ZW1zIG9yIGFuIGVtcHR5IGxpc3QgaWYgYSBjeWNsZSBwcmV2ZW50cyBzb3J0aW5nLiIsIm5vdGVzIjp7IjIxNTY1OWUyNDJmM2RlMDU2MjMzNjE4ZjIxYTI0MmEyYWUxZjFmNjY2MDRhYzIyOTAzMTVlNzgxNDlmYjZlMWMiOnsic2NoZW1hIjoyLCJuYW1lIjoiU29ydCBJdGVtcyBieSBHcm91cHMgUmVzcGVjdGluZyBEZXBlbmRlbmNpZXMiLCJwcm9ibGVtT3ZlcnZpZXciOiJTb3J0IGl0ZW1zIGJlbG9uZ2luZyB0byB2YXJpb3VzIGdyb3VwcyBzdWNoIHRoYXQgZ3JvdXAgbWVtYmVycyBhcmUgY29udGlndW91cyBhbmQgYWxsIGl0ZW0gZGVwZW5kZW5jaWVzIGFyZSBzYXRpc2ZpZWQuIFJldHVybnMgYSB2YWxpZCBzb3J0ZWQgbGlzdCBvZiBpdGVtcyBvciBhbiBlbXB0eSBsaXN0IGlmIGEgY3ljbGUgcHJldmVudHMgc29ydGluZy4iLCJpZGVhIjoiU29sdmUgdGhlIHByb2JsZW0gdXNpbmcgaGllcmFyY2hpY2FsIHRvcG9sb2dpY2FsIHNvcnRpbmc6IG9uZSBzb3J0IGZvciBpdGVtcyBhbmQgYW5vdGhlciBmb3IgZ3JvdXBzLCB0aGVuIGNvbWJpbmUgdGhlbS4iLCJleHBsYW5hdGlvbiI6IlRoZSBhbGdvcml0aG0gZmlyc3QgYXNzaWducyB1bmlxdWUgZ3JvdXAgSURzIHRvIHVuZ3JvdXBlZCBpdGVtcy4gSXQgdGhlbiBjb25zdHJ1Y3RzIHR3byBzZXBhcmF0ZSBkaXJlY3RlZCBncmFwaHMgYW5kIGNvbXB1dGVzIGluLWRlZ3JlZXM6IGFuIGl0ZW0tbGV2ZWwgZ3JhcGggY2FwdHVyaW5nIGl0ZW0gZGVwZW5kZW5jaWVzIGFuZCBhIGdyb3VwLWxldmVsIGdyYXBoIGNhcHR1cmluZyBkZXBlbmRlbmNpZXMgYmV0d2VlbiBkaWZmZXJlbnQgZ3JvdXBzLiBLYWhuJ3MgYWxnb3JpdGhtIGZvciB0b3BvbG9naWNhbCBzb3J0aW5nIGlzIGFwcGxpZWQgdG8gYm90aCBncmFwaHMuIElmIHZhbGlkIG9yZGVyaW5ncyBleGlzdCBmb3IgYm90aCwgaXRlbXMgYXJlIGdyb3VwZWQgYWNjb3JkaW5nIHRvIHRoZSBpdGVtIHRvcG9sb2dpY2FsIG9yZGVyIGFuZCB0aGVuIGFzc2VtYmxlZCBzZXF1ZW50aWFsbHkgYmFzZWQgb24gdGhlIGdyb3VwIHRvcG9sb2dpY2FsIG9yZGVyLiIsInRyYWNlIjoibiA9IDMsIG0gPSAxLCBncm91cCA9IFstMSwgMCwgMF0sIGJlZm9yZUl0ZW1zID0gW1tdLCBbMF0sIFsxXV0uIFVuZ3JvdXBlZCBpdGVtIDAgZ2V0cyBncm91cCAxLiBpdGVtX29yZGVyID0gWzAsIDEsIDJdLCBncm91cF9vcmRlciA9IFsxLCAwXS4gT3JkZXJlZCBncm91cHMgbWFwIGl0ZW1zIGludG8gYnVja2V0cywgcmVzdWx0aW5nIGluIGZpbmFsIG91dHB1dCBbMCwgMSwgMl0uIiwidGltZSI6Ik8oViArIEUpIHdoZXJlIFYgaXMgdGhlIG51bWJlciBvZiBpdGVtcyBwbHVzIGdyb3VwcyBhbmQgRSBpcyB0aGUgdG90YWwgbnVtYmVyIG9mIGRlcGVuZGVuY2llcywgYmVjYXVzZSBlYWNoIG5vZGUgYW5kIGVkZ2UgaXMgcHJvY2Vzc2VkIGEgY29uc3RhbnQgbnVtYmVyIG9mIHRpbWVzIGR1cmluZyBncmFwaCBjb25zdHJ1Y3Rpb24gYW5kIEthaG4ncyBhbGdvcml0aG0uIiwic3BhY2UiOiJPKFYgKyBFKSBhdXhpbGlhcnkgc3BhY2UgZm9yIHN0b3JpbmcgdGhlIGFkamFjZW5jeSBsaXN0cywgaW4tZGVncmVlIGFycmF5cywgcXVldWVzLCBhbmQgc29ydGVkIG9yZGVycyBmb3IgYm90aCBpdGVtcyBhbmQgZ3JvdXBzLiIsInRyYWRlb2ZmIjoiUmVxdWlyZXMgY3JlYXRpbmcgZGlzdGluY3Qgc3Vycm9nYXRlIGdyb3VwcyBmb3IgdW5ncm91cGVkIGl0ZW1zLCB3aGljaCBpbmNyZWFzZXMgdGhlIHRvdGFsIG51bWJlciBvZiBub2RlcyBpbiB0aGUgZ3JvdXAtbGV2ZWwgZ3JhcGggdXAgdG8gbiArIG0uIiwic3RlcHMiOlsiQXNzaWduIHVuaXF1ZSBncm91cCBJRHMgdG8gYW55IGl0ZW1zIHdpdGggZ3JvdXAgLTEuIiwiQnVpbGQgaXRlbS1sZXZlbCBhbmQgZ3JvdXAtbGV2ZWwgZGVwZW5kZW5jeSBncmFwaHMgYWxvbmdzaWRlIHRoZWlyIHJlc3BlY3RpdmUgaW4tZGVncmVlIGFyIiwiUGVyZm9ybSB0b3BvbG9naWNhbCBzb3J0IG9uIHRoZSBpdGVtLWxldmVsIGdyYXBoIHRvIG9idGFpbiBhIHZhbGlkIGl0ZW0gb3JkZXIuIiwiUGVyZm9ybSB0b3BvbG9naWNhbCBzb3J0IG9uIHRoZSBncm91cC1sZXZlbCBncmFwaCB0byBvYnRhaW4gYSB2YWxpZCBncm91cCBvcmRlci4iLCJCdWNrZXQgdGhlIHNvcnRlZCBpdGVtcyBpbnRvIHRoZWlyIHJlc3BlY3RpdmUgZ3JvdXBzIGFuZCBhc3NlbWJsZSB0aGUgZmluYWwgcmVzdWx0IHVzaW5nIHQiXX19fQ== -->
<!-- lc-pusher:problem:end -->
