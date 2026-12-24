# Kth Largest Element in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` and an integer `k`, return *the* `kth` *largest element in the array*.

Note that it is the `kth` largest element in the sorted order, not the `kth` distinct element.

Can you solve it without sorting?

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,1,5,6,4], k = 2
Output: 5

```

 **Example 2:** 

```
Input: nums = [3,2,3,1,2,4,5,5,6], k = 4
Output: 4

```

 

 **Constraints:** 

- `1 <= k <= nums.length <= 105`
- `-104 <= nums[i] <= 104`

## Solution

**Language:** Java  
**Runtime:** 31 ms (beats 92.30%)  
**Memory:** 75.6 MB (beats 14.61%)  
**Submitted:** 2026-12-24T05:45:36.082Z  

```java
class Solution {
    public int findKthLargest(int[] nums, int 
    k) {
        int n=nums.length;
        Arrays.sort(nums);
        return nums[n-k];
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/kth-largest-element-in-an-array/)