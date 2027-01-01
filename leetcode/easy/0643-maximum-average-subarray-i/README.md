# Maximum Average Subarray I

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums` consisting of `n` elements, and an integer `k`.

Find a contiguous subarray whose **length is equal to** `k` that has the maximum average value and return *this value*. Any answer with a calculation error less than `10-5` will be accepted.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75

```

 **Example 2:** 

```
Input: nums = [5], k = 1
Output: 5.00000

```

 

 **Constraints:** 

- `n == nums.length`
- `1 <= k <= n <= 105`
- `-104 <= nums[i] <= 104`

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 45.1 MB  
**Submitted:** 2027-01-01T15:46:40.349Z  

```java
th.max(maxavg, avg);
//         }

//         return maxavg;
//     }
// }



class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double maxavg = Double.NEGATIVE_INFINITY;
        for(int i = 0; i <= n-k; i++){
            double sum = 0;
            for(int j = i; j < i+k; j++){
                sum += nums[j];
            }
            double avg = sum/k;
            maxavg = Math.max(avg, maxavg);
        }
        return maxavg;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/maximum-average-subarray-i/)