# Digit Frequency Score

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer `n`.

The  **score**  of `n` is defined as the  **sum**  of `d * freq(d)` over all  **distinct**  digits `d`, where `freq(d)` denotes the number of times the digit `d` appears in `n`.

Return an integer denoting the score of `n`.

 

Original
Java
 **Example 1:** 

 **Input:**  n = 122

 **Output:**  5

 **Explanation:** 

- The digit 1 appears 1 time, contributing 1 * 1 = 1.
- The digit 2 appears 2 times, contributing 2 * 2 = 4.
- Thus, the score of n is 1 + 4 = 5.

 **Example 2:** 

 **Input:**  n = 101

 **Output:**  2

 **Explanation:** 

- The digit 0 appears 1 time, contributing 0 * 1 = 0.
- The digit 1 appears 2 times, contributing 1 * 2 = 2.
- Thus, the score of n is 2.

 

 **Constraints:** 

- 1 <= n <= 109

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 24.97%)  
**Memory:** 42.7 MB (beats 11.98%)  
**Submitted:** 2026-12-10T15:28:14.584Z  

```java
class Solution {
    public int digitFrequencyScore(int num) {
        String s = String.valueOf(num);
        int n = s.length();
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int c=0;
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            int freq = hm.get(ch);
            c += (ch-'0')*freq;
            hm.put(ch,0);
        }
        return c;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/digit-frequency-score/)