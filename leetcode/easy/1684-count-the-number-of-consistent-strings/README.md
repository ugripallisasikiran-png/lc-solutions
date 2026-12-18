# Count the Number of Consistent Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string `allowed` consisting of **distinct** characters and an array of strings `words`. A string is **consistent** if all characters in the string appear in the string `allowed`.

Return *the number of **consistent** strings in the array* `words`.

 

Original
Java
 **Example 1:** 

```
Input: allowed = "ab", words = ["ad","bd","aaab","baa","badab"]
Output: 2
Explanation: Strings "aaab" and "baa" are consistent since they only contain characters 'a' and 'b'.

```

 **Example 2:** 

```
Input: allowed = "abc", words = ["a","b","c","ab","ac","bc","abc"]
Output: 7
Explanation: All strings are consistent.

```

 **Example 3:** 

```
Input: allowed = "cad", words = ["cc","acd","b","ba","bac","bad","ac","d"]
Output: 4
Explanation: Strings "cc", "acd", "ac", and "d" are consistent.

```

 

 **Constraints:** 

- `1 <= words.length <= 104`
- `1 <= allowed.length <= 26`
- `1 <= words[i].length <= 10`
- The characters in `allowed` are **distinct**.
- `words[i]` and `allowed` contain only lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 12 ms (beats 70.04%)  
**Memory:** 47 MB (beats 54.72%)  
**Submitted:** 2026-12-18T02:03:55.216Z  

```java
class Solution {
    public int countConsistentStrings(String a, String[] s) {
        int n = a.length();
        HashSet<Character> hs = new HashSet<>();
        for(int i=0;i<n;i++){
            char ch = a.charAt(i);
            hs.add(ch);
        }
        int c = 0;
        for(int i=0;i<s.length;i++){
            String str = s[i];
            boolean flag = true;
            for(int j=0;j<str.length();j++){
                char ch = str.charAt(j);
                if(!hs.contains(ch)){
                    flag = false;
                    break;
                }
            }
            if(flag){
                c++;
            }
        }
        return c;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-the-number-of-consistent-strings/)