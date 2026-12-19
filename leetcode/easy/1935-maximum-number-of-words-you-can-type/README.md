# Maximum Number of Words You Can Type

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

There is a malfunctioning keyboard where some letter keys do not work. All other keys on the keyboard work properly.

Given a string `text` of words separated by a single space (no leading or trailing spaces) and a string `brokenLetters` of all **distinct** letter keys that are broken, return *the **number of words** in* `text` *you can fully type using this keyboard*.

 

Original
Java
 **Example 1:** 

```
Input: text = "hello world", brokenLetters = "ad"
Output: 1
Explanation: We cannot type "world" because the 'd' key is broken.

```

 **Example 2:** 

```
Input: text = "leet code", brokenLetters = "lt"
Output: 1
Explanation: We cannot type "leet" because the 'l' and 't' keys are broken.

```

 **Example 3:** 

```
Input: text = "leet code", brokenLetters = "e"
Output: 0
Explanation: We cannot type either word because the 'e' key is broken.

```

 

 **Constraints:** 

- `1 <= text.length <= 104`
- `0 <= brokenLetters.length <= 26`
- `text` consists of words separated by a single space without any leading or trailing spaces.
- Each word only consists of lowercase English letters.
- `brokenLetters` consists of **distinct** lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 65.92%)  
**Memory:** 43 MB (beats 54.48%)  
**Submitted:** 2026-12-19T02:00:02.277Z  

```java
class Solution {
    public int canBeTypedWords(String s, String b) {
        int n = s.length();
        int m = b.length();
        String[] arr = s.split(" ");
        HashSet<Character> hs = new HashSet<>();
        for(int i=0;i<m;i++){
            char ch = b.charAt(i);
            hs.add(ch);
        }
        int c = 0;
        for(int i=0;i<arr.length;i++){
            String str = arr[i];
            boolean flag = true;
            for(int j=0;j<str.length();j++){
                char ch = str.charAt(j);
                if(hs.contains(ch)){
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

[View on LeetCode](https://leetcode.com/problems/maximum-number-of-words-you-can-type/)