# Valid Palindrome II

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, return `true` *if the* `s` *can be palindrome after deleting **at most one** character from it*.

 

Original
Java
 **Example 1:** 

```
Input: s = "aba"
Output: true

```

 **Example 2:** 

```
Input: s = "abca"
Output: true
Explanation: You could delete the character 'c'.

```

 **Example 3:** 

```
Input: s = "abc"
Output: false

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 40.38%)  
**Memory:** 47.2 MB (beats 65.39%)  
**Submitted:** 2026-12-26T08:46:49.144Z  

```java
class Solution {
    public boolean validPalindrome(String s) {
        int left=0;int right=s.length()-1;
        while(left<=right){
            if(s.charAt(left)==s.charAt(right)){
                left++;right--;
            }
            else{
                return ispalindrome(s,left+1,right)|| ispalindrome(s,left,right-1) ;
            }
        }
        return true;
       
    }
    public boolean ispalindrome(String s,int i,int j){
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-palindrome-ii/)