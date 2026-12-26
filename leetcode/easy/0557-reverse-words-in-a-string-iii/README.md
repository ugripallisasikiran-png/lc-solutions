# Reverse Words in a String III

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, reverse the order of characters in each word within a sentence while still preserving whitespace and initial word order.

 

Original
Java
 **Example 1:** 

```
Input: s = "Let's take LeetCode contest"
Output: "s'teL ekat edoCteeL tsetnoc"

```

 **Example 2:** 

```
Input: s = "Mr Ding"
Output: "rM gniD"

```

 

 **Constraints:** 

- `1 <= s.length <= 5 * 104`
- `s` contains printable **ASCII** characters.
- `s` does not contain any leading or trailing spaces.
- There is **at least one** word in `s`.
- All the words in `s` are separated by a single space.

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 39.44%)  
**Memory:** 46.1 MB (beats 63.44%)  
**Submitted:** 2026-12-26T12:25:28.446Z  

```java
class Solution {
    public String reverseWords(String str) {
        String[] ch = str.split(" ");
        for(int i=0;i<ch.length;i++){
            String s = ch[i];
            char[] a = s.toCharArray();
            int low = 0;
            int high = s.length()-1;
            while(low <= high){
                char c = a[low];
                a[low] = a[high];
                a[high] = c;
                low++;
                high--;
            }
            ch[i] = new String(a);
        }
        return String.join(" ",ch);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-words-in-a-string-iii/)