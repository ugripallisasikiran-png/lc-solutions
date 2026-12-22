# Minimum Deletions for At Most K Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string `s` consisting of lowercase English letters, and an integer `k`.

Your task is to delete some (possibly none) of the characters in the string so that the number of **distinct** characters in the resulting string is **at most** `k`.

Return the **minimum** number of deletions required to achieve this.

 

Original
Java
 **Example 1:** 

 **Input:** s = "abc", k = 2

 **Output:** 1

 **Explanation:** 

- `s` has three distinct characters: `'a'`, `'b'` and `'c'`, each with a frequency of 1.
- Since we can have at most `k = 2` distinct characters, remove all occurrences of any one character from the string.
- For example, removing all occurrences of `'c'` results in at most `k` distinct characters. Thus, the answer is 1.

 **Example 2:** 

 **Input:** s = "aabb", k = 2

 **Output:** 0

 **Explanation:** 

- `s` has two distinct characters (`'a'` and `'b'`) with frequencies of 2 and 2, respectively.
- Since we can have at most `k = 2` distinct characters, no deletions are required. Thus, the answer is 0.

 **Example 3:** 

 **Input:** s = "yyyzz", k = 1

 **Output:** 2

 **Explanation:** 

- `s` has two distinct characters (`'y'` and `'z'`) with frequencies of 3 and 2, respectively.
- Since we can have at most `k = 1` distinct character, remove all occurrences of any one character from the string.
- Removing all `'z'` results in at most `k` distinct characters. Thus, the answer is 2.

 

 **Constraints:** 

- `1 <= s.length <= 16`
- `1 <= k <= 16`
- `s` consists only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 17.34%)  
**Memory:** 43.5 MB (beats 64.74%)  
**Submitted:** 2026-12-22T13:05:55.615Z  

```java
class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        ArrayList<Integer> li = new ArrayList<>(hm.values());
        Collections.sort(li);
        int c = 0;
        int m = li.size();
        for(int i=0;i<m-k;i++){
            c += li.get(i);
        }
        return c;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/)