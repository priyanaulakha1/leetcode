# Squares of a Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums` sorted in **non-decreasing** order, return *an array of **the squares of each number** sorted in non-decreasing order*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]
Explanation: After squaring, the array becomes [16,1,0,9,100].
After sorting, it becomes [0,1,9,16,100].

```

 **Example 2:** 

```
Input: nums = [-7,-3,2,3,11]
Output: [4,9,9,49,121]

```

 

 **Constraints:** 

- `1 <= nums.length <= 104`
- `-104 <= nums[i] <= 104`
- `nums` is sorted in **non-decreasing** order.

 

 **Follow up:** Squaring each element and sorting the new array is very trivial, could you find an `O(n)` solution using a different approach?

## Solution

**Language:** Java  
**Runtime:** 10 ms (beats 38.64%)  
**Memory:** 48.2 MB (beats 12.39%)  
**Submitted:** 2026-12-26T08:21:17.765Z  

```java
class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        int k = 0;
        for(int i = 0; i < n; i++) {
            arr[k] = nums[i] * nums[i];
            k++;
        }
        Arrays.sort(arr);
        // for(int i = 0; i < n - 1; i++) {
        //     int swaps = 0;
        //     for(int j = 0; j < n - 1 - i; j++) {   // j++
        //         if(arr[j] > arr[j + 1]) {
        //             int temp = arr[j];
        //             arr[j] = arr[j + 1];
        //             arr[j + 1] = temp;
        //             swaps++;
        //         }
        //     }
        //     if(swaps == 0) {
        //         break;
        //     }
        // }

        return arr;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/squares-of-a-sorted-array/)