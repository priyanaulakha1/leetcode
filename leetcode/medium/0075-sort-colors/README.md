# Sort Colors

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an array `nums` with `n` objects colored red, white, or blue, sort them **in-place** so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.

You must solve this problem without using the library's sort function.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [2,0,2,1,1,0]

 **Output:** [0,0,1,1,2,2]

 **Explanation:** 

The array has two 0s, two 1s, and two 2s. Sorting them in-place places all 0s first, then all 1s, then all 2s.

 **Example 2:** 

 **Input:** nums = [2,0,1]

 **Output:** [0,1,2]

 **Explanation:** 

The array has one each of 0, 1, and 2, arranged in-place in the order 0, 1, 2.

 

 **Constraints:** 

- `n == nums.length`
- `1 <= n <= 300`
- `nums[i]` is either 0, 1, or 2.

 

 **Follow up:**  Could you come up with a one-pass algorithm using only constant extra space?

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.9 MB (beats 71.01%)  
**Submitted:** 2026-12-27T13:00:13.511Z  

```java
void sortColors(int[] nums) {
//         int red=0;int white=0;int blue=0;
//         for(int i=0;i<nums.length;i++){
//             if(nums[i]==0) red++;
//             else if(nums[i]==1) white++;
//             else blue++;
//         }
//         for(int i=0;i<red;i++){
//             nums[i]=0;
//         }
//         for(int i=red;i<red+white;i++){
//             nums[i]=1;
//         }
//         for(int i=red+white;i<nums.length;i++){
//             nums[i]=2;
//         }
//     }
// }

//  using two pointers
class Solution{
    public void sortColors(int[] nums){
        int i=0;int k=0;int j=nums.length-1;
        while(k<=j){
            if(nums[k]==1){
                k++;
            }
            else if( nums[k]==2){
                int temp=nums[k];
                nums[k]=nums[j];
                nums[j]=temp;
                j--;
                // we didnt increse k because we dont know after swapping whwther at k it is 0 0r 1;
            }
            else {
     
```

---

[View on LeetCode](https://leetcode.com/problems/sort-colors/)