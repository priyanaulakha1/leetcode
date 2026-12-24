# Sort 0s, 1s and 2s

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** containing only 0s, 1s, and 2s **.** Sort the array in ascending order. 

 **Examples:** 

```
Input: arr[] = [0, 1, 2, 0, 1, 2]
Output: [0, 0, 1, 1, 2, 2]
Explanation: 0s, 1s and 2s are segregated into ascending order.
``` ```
Input: arr[] = [0, 1, 1, 0, 1, 2, 1, 2, 0, 0, 0, 1]
Output: [0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2]
Explanation: 0s, 1s and 2s are segregated into ascending order.
```

## Solution

**Language:** Java  
**Runtime:** 1.71 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T06:03:27.326Z  

```java
class Solution {
    public void sort012(int[] arr) {
       int zeroes=0;
       int ones=0;
       int twos=0;
       for(int i=0;i<arr.length;i++){
           if(arr[i]==0) zeroes++;
           else if(arr[i]==1) ones++;
           else twos++;
       }
       for(int i=0;i<zeroes;i++){
           arr[i]=0;
       }
       for(int i=zeroes;i<zeroes+ones;i++){
           arr[i]=1;
       }
       for(int i=zeroes+ones;i<arr.length;i++){
           arr[i]=2;
       }
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sort-an-array-of-0s-1s-and-2s4231/1)