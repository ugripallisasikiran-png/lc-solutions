# Check if the Sentence Is Pangram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A **pangram** is a sentence where every letter of the English alphabet appears at least once.

Given a string `sentence` containing only lowercase English letters, return `true` *if* `sentence` *is a **pangram**, or* `false` *otherwise.* 

 

Original
Java
 **Example 1:** 

```
Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
Output: true
Explanation: sentence contains at least one of every letter of the English alphabet.

```

 **Example 2:** 

```
Input: sentence = "leetcode"
Output: false

```

 

 **Constraints:** 

- `1 <= sentence.length <= 1000`
- `sentence` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 41.73%)  
**Memory:** 42.4 MB (beats 51.99%)  
**Submitted:** 2026-12-28T15:46:36.069Z  

```java
class Solution {
    public boolean checkIfPangram(String s) {
        int n = s.length();
        HashSet<Character> hs = new HashSet<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hs.add(ch);
        }
        if(hs.size() == 26){
            return true;
        }
        else{
            return false;
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-the-sentence-is-pangram/)