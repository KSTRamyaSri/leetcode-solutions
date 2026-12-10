# Median of Two Sorted Arrays

<!-- lc-pusher:problem:start -->
## Problem brief

[Open on LeetCode](https://leetcode.com/problems/median-of-two-sorted-arrays/) · **Hard** · **2** approaches

Given two sorted arrays, find the median of the combined elements. The output is a floating-point number representing the median value.

## Approach comparison

| Approach | Language | Time | Space |
| :--- | :--- | :--- | :--- |
| 1 · Median of Two Sorted Arrays | Java | O((m + n) log(m + n)), where m and n are the lengths of nums1 and nums2, due to sorting the combined array. | O(m + n) auxiliary space to store the combined array of size m + n. |
| 2 · Binary Search on Partition | Java | Pending | Pending |

## Walkthroughs

### Java · [View solution](solution.java)

#### Approach 1 · Median of Two Sorted Arrays

> **Key idea:** Combine both arrays into a single array, sort the combined array, and compute the median based on the total length.

The solution allocates a new array of size equal to the sum of both input lengths. It copies elements from nums1 and nums2 into this combined array using System.arraycopy. Then, it sorts the array using Arrays.sort. Finally, it checks if the total length is even or odd to return the correct median value.

<details>
<summary>Walk through the approach</summary>

**Dry run**

nums1 = \[1, 3\], nums2 = \[2\]. arr = \[1, 3, 2\]. After sorting, arr = \[1, 2, 3\]. n = 3 (odd). Returns arr\[3/2\] = arr\[1\] = 2.0.

**Execution flow**

```mermaid
flowchart TD
  start(["Start"])
  step0["Create a new array with a capacity equal to the sum of the lengths of nums1 and nums2."]
  step1["Copy all elements from nums1 and nums2 into the new array."]
  step2["Sort the combined array in ascending order."]
  step3["Check if the total length of the array is even or odd."]
  step4["Calculate and return the median using the middle element or the average of the two middle"]
  finish(["Done"])
  start --> step0 --> step1 --> step2 --> step3 --> step4 --> finish
```

**Trade-off**

Extremely simple to implement, but violates the optimal O(log(min(m, n))) time complexity requirement for this problem.

</details>

#### Approach 2 · Binary Search on Partition

Study notes pending. The accepted code is already saved in the solution file.

<!-- lc-pusher-records:problem eyJ0aXRsZSI6Ik1lZGlhbiBvZiBUd28gU29ydGVkIEFycmF5cyIsImRpZmZpY3VsdHkiOiJIYXJkIiwib3ZlcnZpZXciOiJHaXZlbiB0d28gc29ydGVkIGFycmF5cywgZmluZCB0aGUgbWVkaWFuIG9mIHRoZSBjb21iaW5lZCBlbGVtZW50cy4gVGhlIG91dHB1dCBpcyBhIGZsb2F0aW5nLXBvaW50IG51bWJlciByZXByZXNlbnRpbmcgdGhlIG1lZGlhbiB2YWx1ZS4iLCJub3RlcyI6eyI0M2IwODUxODg0M2ZiOTJiNzQ0NWNkZjcxZDk4ZmU4MjBlNDFhYTk4ZDJkMGNkNTZmNjI3M2NiZGI3M2EzNGU1Ijp7InNjaGVtYSI6MiwibmFtZSI6Ik1lZGlhbiBvZiBUd28gU29ydGVkIEFycmF5cyIsInByb2JsZW1PdmVydmlldyI6IkdpdmVuIHR3byBzb3J0ZWQgYXJyYXlzLCBmaW5kIHRoZSBtZWRpYW4gb2YgdGhlIGNvbWJpbmVkIGVsZW1lbnRzLiBUaGUgb3V0cHV0IGlzIGEgZmxvYXRpbmctcG9pbnQgbnVtYmVyIHJlcHJlc2VudGluZyB0aGUgbWVkaWFuIHZhbHVlLiIsImlkZWEiOiJDb21iaW5lIGJvdGggYXJyYXlzIGludG8gYSBzaW5nbGUgYXJyYXksIHNvcnQgdGhlIGNvbWJpbmVkIGFycmF5LCBhbmQgY29tcHV0ZSB0aGUgbWVkaWFuIGJhc2VkIG9uIHRoZSB0b3RhbCBsZW5ndGguIiwiZXhwbGFuYXRpb24iOiJUaGUgc29sdXRpb24gYWxsb2NhdGVzIGEgbmV3IGFycmF5IG9mIHNpemUgZXF1YWwgdG8gdGhlIHN1bSBvZiBib3RoIGlucHV0IGxlbmd0aHMuIEl0IGNvcGllcyBlbGVtZW50cyBmcm9tIG51bXMxIGFuZCBudW1zMiBpbnRvIHRoaXMgY29tYmluZWQgYXJyYXkgdXNpbmcgU3lzdGVtLmFycmF5Y29weS4gVGhlbiwgaXQgc29ydHMgdGhlIGFycmF5IHVzaW5nIEFycmF5cy5zb3J0LiBGaW5hbGx5LCBpdCBjaGVja3MgaWYgdGhlIHRvdGFsIGxlbmd0aCBpcyBldmVuIG9yIG9kZCB0byByZXR1cm4gdGhlIGNvcnJlY3QgbWVkaWFuIHZhbHVlLiIsInRyYWNlIjoibnVtczEgPSBbMSwgM10sIG51bXMyID0gWzJdLiBhcnIgPSBbMSwgMywgMl0uIEFmdGVyIHNvcnRpbmcsIGFyciA9IFsxLCAyLCAzXS4gbiA9IDMgKG9kZCkuIFJldHVybnMgYXJyWzMvMl0gPSBhcnJbMV0gPSAyLjAuIiwidGltZSI6Ik8oKG0gKyBuKSBsb2cobSArIG4pKSwgd2hlcmUgbSBhbmQgbiBhcmUgdGhlIGxlbmd0aHMgb2YgbnVtczEgYW5kIG51bXMyLCBkdWUgdG8gc29ydGluZyB0aGUgY29tYmluZWQgYXJyYXkuIiwic3BhY2UiOiJPKG0gKyBuKSBhdXhpbGlhcnkgc3BhY2UgdG8gc3RvcmUgdGhlIGNvbWJpbmVkIGFycmF5IG9mIHNpemUgbSArIG4uIiwidHJhZGVvZmYiOiJFeHRyZW1lbHkgc2ltcGxlIHRvIGltcGxlbWVudCwgYnV0IHZpb2xhdGVzIHRoZSBvcHRpbWFsIE8obG9nKG1pbihtLCBuKSkpIHRpbWUgY29tcGxleGl0eSByZXF1aXJlbWVudCBmb3IgdGhpcyBwcm9ibGVtLiIsInN0ZXBzIjpbIkNyZWF0ZSBhIG5ldyBhcnJheSB3aXRoIGEgY2FwYWNpdHkgZXF1YWwgdG8gdGhlIHN1bSBvZiB0aGUgbGVuZ3RocyBvZiBudW1zMSBhbmQgbnVtczIuIiwiQ29weSBhbGwgZWxlbWVudHMgZnJvbSBudW1zMSBhbmQgbnVtczIgaW50byB0aGUgbmV3IGFycmF5LiIsIlNvcnQgdGhlIGNvbWJpbmVkIGFycmF5IGluIGFzY2VuZGluZyBvcmRlci4iLCJDaGVjayBpZiB0aGUgdG90YWwgbGVuZ3RoIG9mIHRoZSBhcnJheSBpcyBldmVuIG9yIG9kZC4iLCJDYWxjdWxhdGUgYW5kIHJldHVybiB0aGUgbWVkaWFuIHVzaW5nIHRoZSBtaWRkbGUgZWxlbWVudCBvciB0aGUgYXZlcmFnZSBvZiB0aGUgdHdvIG1pZGRsZSAiXX19fQ== -->
<!-- lc-pusher:problem:end -->

<details>
<summary>Previous README (preserved)</summary>

<!-- LC_PROBLEM_META_START -->
{"slug":"median-of-two-sorted-arrays","title":"Median of Two Sorted Arrays","difficulty":"Hard","url":"https://leetcode.com/problems/median-of-two-sorted-arrays/submissions/2165543145/","firstAdded":"2026-10-07","lastUpdated":"2026-10-07","problemExplanation":"Given two sorted arrays of different sizes, we need to find the median value of all elements combined as if the arrays were merged. The median is the middle number in a sorted list, or the average of the two middle numbers if the total count is even. We must do this efficiently without fully merging the arrays.","examples":[{"input":"nums1 = [1, 3], nums2 = [2]","output":"2.0","explanation":"Combined sorted array is [1, 2, 3]. The middle element is 2."}],"approaches":[{"language":"unknown","name":"Accepted Solution","firstAdded":"2026-10-07","lastUpdated":"2026-10-07","explanation":"No explanation recorded.","trace":"","flow":"","keyIdea":"Not provided.","timeComplexity":"Not provided","spaceComplexity":"Not provided","interviewNote":"","history":[]},{"language":"java","name":"Merge and Sort Approach","firstAdded":"2026-10-07","lastUpdated":"2026-10-07","explanation":"We create a new array large enough to hold all elements from both input arrays. We copy all elements of the first array and the second array into this new combined array. Then, we use Arrays.sort() to sort the entire combined array. Finally, we check if the total length is even or odd to calculate and return the median.","trace":"Input: nums1 = [1, 3], nums2 = [2]. Step 1: Create new array arr of size 3. Step 2: Copy nums1 into arr -> [1, 3, 0]. Step 3: Copy nums2 into arr starting at index 2 -> [1, 3, 2]. Step 4: Sort arr -> [1, 2, 3]. Step 5: Length n = 3, which is odd. Step 6: Return arr[n/2] = arr[1] = 2.0.","flow":"flowchart TD\nA[Start] --> B[Create new array of size nums1 + nums2]\nB --> C[Copy nums1 and nums2 into new array]\nC --> D[Sort the new array]\nD --> E{Is length even?}\nE -->|Yes| F[Return average of two middle elements]\nE -->|No| G[Return middle element]\nF --> H[End]\nG --> H[End]","keyIdea":"Combine both arrays into one, sort it, and find the middle element.","timeComplexity":"O((m + n) log(m + n))","spaceComplexity":"O(m + n)","interviewNote":"While this approach is easy to write, an optimal solution would achieve O(m + n) or O(log(min(m, n))) time using binary search without sorting the entire array.","history":["07 October 2026 — Recovered from existing solution file."]},{"language":"java","name":"Binary Search on Partition","firstAdded":"2026-10-07","lastUpdated":"2026-10-07","explanation":"We ensure we always perform binary search on the smaller array to keep the time complexity optimal. We partition both arrays such that the left side contains the smaller half of all combined elements and the right side contains the larger half. We adjust our partition points until the largest element on the left is less than or equal to the smallest element on the right for both arrays. Once this correct partition is found, we calculate the median using the boundary elements.","trace":"Initialize nums1 = [1, 3], nums2 = [2]. m = 2, n = 1. nums1 is smaller so we binary search on it. low = 0, high = 2. Iteration 1: partition1 = 1, partition2 = (2 + 1 + 1) / 2 - 1 = 1. maxLeft1 = 1, minRight1 = 3, maxLeft2 = 2, minRight2 = infinity. Check condition: maxLeft1 (1) <= minRight2 (infinity) and maxLeft2 (2) <= minRight1 (3). This is true. Total elements count is odd (3), so return max(maxLeft1, maxLeft2) = max(1, 2) = 2.0.","flow":"flowchart TD\nA[Start] --> B[Ensure nums1 is smaller]\nB --> C[Binary search on nums1 partition]\nC --> D[Calculate partition2]\nD --> E[Get left and right boundaries]\nE --> F{Are partitions valid?}\nF --\nYes --> G[Calculate and return median]\nF -- No, maxLeft1 >\nminRight2 --> H[Move left: high = partition1 - 1]\nF -- No, maxLeft2 >\nminRight1 --> I[Move right: low = partition1 + 1]\nH --> C\nI --> C","keyIdea":"Cut both sorted arrays into left and right halves using binary search so that all elements on the left are smaller than or equal to all elements on the right.","timeComplexity":"O(log(min(m, n)))","spaceComplexity":"O(1)","interviewNote":"Always check array lengths first to ensure you binary search the smaller array; this guarantees the logarithmic time complexity.","history":["07 October 2026 — New accepted approach added."]}],"reviewHistory":[]}
<!-- LC_PROBLEM_META_END -->

# Median of Two Sorted Arrays

- **Difficulty:** Hard
- **LeetCode:** https://leetcode.com/problems/median-of-two-sorted-arrays/submissions/2165543145/
- **First Added:** 07 October 2026
- **Last Updated:** 07 October 2026

## What Is the Problem?

Given two sorted arrays of different sizes, we need to find the median value of all elements combined as if the arrays were merged. The median is the middle number in a sorted list, or the average of the two middle numbers if the total count is even. We must do this efficiently without fully merging the arrays.

## Sample Input / Output

### Example 1

**Input:**

```text
nums1 = [1, 3], nums2 = [2]
```

**Output:**

```text
2.0
```

**Explanation:** Combined sorted array is [1, 2, 3]. The middle element is 2.


---


## Approach 1 — Accepted Solution

**Language:** unknown  
**First Added:** 07 October 2026  
**Last Updated:** 07 October 2026

### How This Approach Works

No explanation recorded.

### Step-by-Step Trace

No trace recorded.

### Simple Flow

_Flow diagram unavailable._

### Key Idea

Not provided.

### Complexity

- **Time:** Not provided
- **Space:** Not provided

### Interview Note

Review the key idea and complexity before an interview.

### History

- 07 October 2026 — Initial accepted approach added.


## Approach 2 — Merge and Sort Approach

**Language:** Java  
**First Added:** 07 October 2026  
**Last Updated:** 07 October 2026

### How This Approach Works

We create a new array large enough to hold all elements from both input arrays. We copy all elements of the first array and the second array into this new combined array. Then, we use Arrays.sort() to sort the entire combined array. Finally, we check if the total length is even or odd to calculate and return the median.

### Step-by-Step Trace

Input: nums1 = [1, 3], nums2 = [2]. Step 1: Create new array arr of size 3. Step 2: Copy nums1 into arr -> [1, 3, 0]. Step 3: Copy nums2 into arr starting at index 2 -> [1, 3, 2]. Step 4: Sort arr -> [1, 2, 3]. Step 5: Length n = 3, which is odd. Step 6: Return arr[n/2] = arr[1] = 2.0.

### Simple Flow

```mermaid
flowchart TD
A[Start] --> B[Create new array of size nums1 + nums2]
B --> C[Copy nums1 and nums2 into new array]
C --> D[Sort the new array]
D --> E{Is length even?}
E -->|Yes| F[Return average of two middle elements]
E -->|No| G[Return middle element]
F --> H[End]
G --> H[End]
```

### Key Idea

Combine both arrays into one, sort it, and find the middle element.

### Complexity

- **Time:** O((m + n) log(m + n))
- **Space:** O(m + n)

### Interview Note

While this approach is easy to write, an optimal solution would achieve O(m + n) or O(log(min(m, n))) time using binary search without sorting the entire array.

### History

- 07 October 2026 — Recovered from existing solution file.


## Approach 3 — Binary Search on Partition

**Language:** Java  
**First Added:** 07 October 2026  
**Last Updated:** 07 October 2026

### How This Approach Works

We ensure we always perform binary search on the smaller array to keep the time complexity optimal. We partition both arrays such that the left side contains the smaller half of all combined elements and the right side contains the larger half. We adjust our partition points until the largest element on the left is less than or equal to the smallest element on the right for both arrays. Once this correct partition is found, we calculate the median using the boundary elements.

### Step-by-Step Trace

Initialize nums1 = [1, 3], nums2 = [2]. m = 2, n = 1. nums1 is smaller so we binary search on it. low = 0, high = 2. Iteration 1: partition1 = 1, partition2 = (2 + 1 + 1) / 2 - 1 = 1. maxLeft1 = 1, minRight1 = 3, maxLeft2 = 2, minRight2 = infinity. Check condition: maxLeft1 (1) <= minRight2 (infinity) and maxLeft2 (2) <= minRight1 (3). This is true. Total elements count is odd (3), so return max(maxLeft1, maxLeft2) = max(1, 2) = 2.0.

### Simple Flow

```mermaid
flowchart TD
A[Start] --> B[Ensure nums1 is smaller]
B --> C[Binary search on nums1 partition]
C --> D[Calculate partition2]
D --> E[Get left and right boundaries]
E --> F{Are partitions valid?}
F --
Yes --> G[Calculate and return median]
F -- No, maxLeft1 >
minRight2 --> H[Move left: high = partition1 - 1]
F -- No, maxLeft2 >
minRight1 --> I[Move right: low = partition1 + 1]
H --> C
I --> C
```

### Key Idea

Cut both sorted arrays into left and right halves using binary search so that all elements on the left are smaller than or equal to all elements on the right.

### Complexity

- **Time:** O(log(min(m, n)))
- **Space:** O(1)

### Interview Note

Always check array lengths first to ensure you binary search the smaller array; this guarantees the logarithmic time complexity.

### History

- 07 October 2026 — New accepted approach added.


## Code

Solution code is stored in the language-specific solution file in this folder.

</details>
