# Repeated DNA Sequences

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

The **DNA sequence** is composed of a series of nucleotides abbreviated as `'A'`, `'C'`, `'G'`, and `'T'`.

- For example, `"ACGAATTCCG"` is a **DNA sequence**.

When studying **DNA**, it is useful to identify repeated sequences within the DNA.

Given a string `s` that represents a **DNA sequence**, return all the **`10`-letter-long** sequences (substrings) that occur more than once in a DNA molecule. You may return the answer in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
Output: ["AAAAACCCCC","CCCCCAAAAA"]

```

 **Example 2:** 

```
Input: s = "AAAAAAAAAAAAA"
Output: ["AAAAAAAAAA"]

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s[i]` is either `'A'`, `'C'`, `'G'`, or `'T'`.

## Solution

**Language:** Java  
**Runtime:** 531 ms (beats 29.76%)  
**Memory:** 273.5 MB (beats 15.42%)  
**Submitted:** 2027-01-02T06:46:37.785Z  

```java
class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> result= new HashSet<>();
        for(int i=0;i<=s.length()-10;i++){
            String dna=s.substring(i,i+10);
            if(seen.contains(dna)){
                result.add(dna);
            }
            seen.add(dna);
        }
        return new ArrayList<String>(result);
    }

} 


```

---

[View on LeetCode](https://leetcode.com/problems/repeated-dna-sequences/)