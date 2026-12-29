# Find the Duplicate Number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers `nums` containing `n + 1` integers where each integer is in the range `[1, n]` inclusive.

There is only **one repeated number** in `nums`, return *this repeated number*.

You must solve the problem **without** modifying the array `nums` and using only constant extra space.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,3,4,2,2]
Output: 2

```

 **Example 2:** 

```
Input: nums = [3,1,3,4,2]
Output: 3

```

 **Example 3:** 

```
Input: nums = [3,3,3,3,3]
Output: 3
```

 

 **Constraints:** 

- `1 <= n <= 105`
- `nums.length == n + 1`
- `1 <= nums[i] <= n`
- All the integers in `nums` appear only **once** except for **precisely one integer** which appears **two or more** times.

 

 **Follow up:** 

- How can we prove that at least one duplicate number must exist in `nums`?
- Can you solve the problem in linear runtime complexity?

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 70.24%)  
**Memory:** 82.7 MB (beats 30.47%)  
**Submitted:** 2026-12-29T10:42:34.538Z  

```java
hSet<>();
//         for(int i=0;i<nums.length;i++){
//             if(set.contains(nums[i])) return nums[i];
//             else set.add(nums[i]);
//         }
//         return -1;
//     }
// }



// class Solution{
//     public int findDuplicate(int[] nums){
//         Arrays.sort(nums);
//         for(int i=0;i<nums.length-1;i++){
//             if(nums[i]==nums[i+1]) return nums[i];
//         }
//         return -1;
//     }
// }



class Solution{
    public int findDuplicate(int[] nums){
       int slow=0;int fast=0;
       do{
        slow=nums[slow];
        fast=nums[nums[fast]];
        if(slow==fast) break;
       }while(slow!=fast);

       int n1=0;int n2=slow;
       while(n1!=n2){
        n1=nums[n1];
        n2=nums[n2];
       }
       return n1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-duplicate-number/)