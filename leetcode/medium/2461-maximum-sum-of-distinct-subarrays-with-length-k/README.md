# Maximum Sum of Distinct Subarrays With Length K

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` and an integer `k`. Find the maximum subarray sum of all the subarrays of `nums` that meet the following conditions:

- The length of the subarray is `k`, and
- All the elements of the subarray are **distinct**.

Return *the maximum subarray sum of all the subarrays that meet the conditions**.* If no subarray meets the conditions, return `0`.

 *A **subarray** is a contiguous non-empty sequence of elements within an array.* 

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,5,4,2,9,9,9], k = 3
Output: 15
Explanation: The subarrays of nums with length 3 are:
- [1,5,4] which meets the requirements and has a sum of 10.
- [5,4,2] which meets the requirements and has a sum of 11.
- [4,2,9] which meets the requirements and has a sum of 15.
- [2,9,9] which does not meet the requirements because the element 9 is repeated.
- [9,9,9] which does not meet the requirements because the element 9 is repeated.
We return 15 because it is the maximum subarray sum of all the subarrays that meet the conditions

```

 **Example 2:** 

```
Input: nums = [4,4,4], k = 3
Output: 0
Explanation: The subarrays of nums with length 3 are:
- [4,4,4] which does not meet the requirements because the element 4 is repeated.
We return 0 because no subarrays meet the conditions.

```

 

 **Constraints:** 

- `1 <= k <= nums.length <= 105`
- `1 <= nums[i] <= 105`

## Solution

**Language:** Java  
**Runtime:** 82 ms (beats 5.45%)  
**Memory:** 105.4 MB (beats 5.01%)  
**Submitted:** 2027-01-01T08:00:17.447Z  

```java
nums[i];
            if (count.get(nums[i]) > 1) {
                dup=dup+1;
            }
        }
        if (dup == 0) {
            max = Math.max(sum, max);
        }

        // Sliding window
        for (int i = k; i < n; i++) {

            // Add incoming element
            if (!count.containsKey(nums[i])) {
                count.put(nums[i], 0);
            }

            count.put(nums[i], count.get(nums[i]) + 1);
            if (count.get(nums[i]) > 1) {
                dup=dup+1;
            }
            sum += nums[i];
            // Remove outgoing element
            if (count.get(nums[i-k]) >1) {
                dup--;
            }

            count.put(nums[i-k], count.get(nums[i-k]) - 1);
            sum -= nums[i-k];
            if (dup == 0) {
                max = Math.max(max, sum);
            }
        }

        return max;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/)