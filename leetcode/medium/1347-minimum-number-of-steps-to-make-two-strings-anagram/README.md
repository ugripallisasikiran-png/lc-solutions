# Minimum Number of Steps to Make Two Strings Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings of the same length `s` and `t`. In one step you can choose **any character** of `t` and replace it with **another character**.

Return *the minimum number of steps* to make `t` an anagram of `s`.

An **Anagram** of a string is a string that contains the same characters with a different (or the same) ordering.

 

Original
Java
 **Example 1:** 

```
Input: s = "bab", t = "aba"
Output: 1
Explanation: Replace the first 'a' in t with b, t = "bba" which is anagram of s.

```

 **Example 2:** 

```
Input: s = "leetcode", t = "practice"
Output: 5
Explanation: Replace 'p', 'r', 'a', 'i' and 'c' from t with proper characters to make t anagram of s.

```

 **Example 3:** 

```
Input: s = "anagram", t = "mangaar"
Output: 0
Explanation: "anagram" and "mangaar" are anagrams. 

```

 

 **Constraints:** 

- `1 <= s.length <= 5 * 104`
- `s.length == t.length`
- `s` and `t` consist of lowercase English letters only.

## Solution

**Language:** Java  
**Runtime:** 51 ms (beats 26.97%)  
**Memory:** 47 MB (beats 60.71%)  
**Submitted:** 2026-12-24T01:11:20.908Z  

```java
class Solution {
    public int minSteps(String s, String t) {
        int n = s.length();
        HashMap<Character,Integer> hm1 = new HashMap<>();
        HashMap<Character,Integer> hm2= new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hm1.put(ch,hm1.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<n;i++){
            char ch = t.charAt(i);
            hm2.put(ch,hm2.getOrDefault(ch,0)+1);
        }
        int c = 0;
        for(char ch : hm2.keySet()){
            
            int a = hm1.getOrDefault(ch,0);
            int b = hm2.get(ch);
            if(b > a){
                c += b-a;
            }
        }
        return c;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram/)