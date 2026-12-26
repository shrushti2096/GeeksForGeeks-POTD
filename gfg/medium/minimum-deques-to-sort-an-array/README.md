# Minimum Deques to Sort Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** of distinct integers, find the minimum number of deques required to arrange the elements in increasing order.

- Process the elements from left to right.
- Each element must be inserted at either the front or the back of any existing deque, or into a new empty deque.
- Once inserted, an element cannot be moved or removed.
- After processing all elements, each deque must contain its elements in increasing order.
- The deques can be arranged in some order such that concatenating them gives the sorted array.

 **Examples:** 

```
Input: arr[] = [3, 6, 0, 9, 5, 4]
Output: 2
Explanation: After inserting 3, 6, 0, 9, deque holds [0, 3, 6, 9], and 5 cannot be inserted at either end while maintaining the increasing order. Hence, one deque is not enough. The elements can be arranged into two deques: [0, 3] and [4, 5, 6, 9]. Concatenating them forms a sorted array. Hence, the minimum number of deques required is 2.
``` ```
Input: arr[] = [50, 45, 55, 60, 65, 40, 70, 35, 30, 75]
Output: 1
Explanation: All elements can be inserted into a single deque to obtain [30, 35, 40, 45, 50, 55, 60, 65, 70, 75]. Hence, only one deque is required.
```

## Solution

**Language:** Java  
**Runtime:** 0.56 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T05:17:33.095Z  

```java
import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        TreeSet<Integer> set = new TreeSet<>();
        ArrayList<int[]> intervals = new ArrayList<>();

        for (int x : arr) {
            Integer lower = set.lower(x);
            Integer higher = set.higher(x);

            if (lower != null && higher != null) {
                int l = Arrays.binarySearch(sorted, lower);
                int r = Arrays.binarySearch(sorted, higher);

                intervals.add(new int[]{l, r - 1});
            }

            set.add(x);
        }

        intervals.sort((a, b) -> Integer.compare(a[1], b[1]));

        int cuts = 0;
        int lastCut = -1;

        for (int[] interval : intervals) {
            if (lastCut < interval[0]) {
                lastCut = interval[1];
                cuts++;
            }
        }

        return cuts + 1;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-deques-to-sort-an-array/1)