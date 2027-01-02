# Longest Substring Without Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, find the length of the **longest** **substring** without duplicate characters.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

```

 **Example 2:** 

```
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

```

 **Example 3:** 

```
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

```

 

 **Constraints:** 

- `0 <= s.length <= 105`
- `s` consists of English letters, digits, symbols and spaces.

## Solution

**Language:** Java  
**Runtime:** 68 ms (beats 37.33%)  
**Memory:** 47.1 MB (beats 91.15%)  
**Submitted:** 2027-01-02T04:20:20.698Z  

```java
              }
//                 set.add(s.charAt(j));
//                 length = Math.max(length, j-i+1);
//             }
//         }

//         return length;
//     }
// }


class Solution{
    public int lengthOfLongestSubstring(String s){
        int length=0;
        Set<Character> set=new HashSet<>();
        int i=0;
        int j=0;
        while(j<s.length()){
            while(set.contains(s.charAt(j))){
                set.remove(s.charAt(i));
                i++;
            }
            set.add(s.charAt(j));
            length=Math.max(length,j-i+1);
            j++;
        }
        return length;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)