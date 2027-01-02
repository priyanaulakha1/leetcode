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
**Runtime:** 1102 ms (beats 5.01%)  
**Memory:** 47.7 MB (beats 15.67%)  
**Submitted:** 2027-01-02T04:02:11.640Z  

```java
p.put(s.charAt(i), i);
//             length = Math.max(length, i - st + 1);
//         }
//         return length;
//     }
// }

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int length = 0;
        for(int i = 0; i < s.length(); i++) {
            Set<Character> set = new HashSet<>();
            for(int j = i; j < s.length(); j++) {
                if(set.contains(s.charAt(j))) {
                    break;
                }
                set.add(s.charAt(j));
                length = Math.max(length, j-i+1);
            }
        }

        return length;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)