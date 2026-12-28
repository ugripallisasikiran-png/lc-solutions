# Decode the Message

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given the strings `key` and `message`, which represent a cipher key and a secret message, respectively. The steps to decode `message` are as follows:

- Use the **first** appearance of all 26 lowercase English letters in `key` as the **order** of the substitution table.
- Align the substitution table with the regular English alphabet.
- Each letter in `message` is then **substituted** using the table.
- Spaces `' '` are transformed to themselves.
- For example, given `key = " **hap** p **y** **bo** y"` (actual key would have **at least one** instance of each letter in the alphabet), we have the partial substitution table of (`'h' -> 'a'`, `'a' -> 'b'`, `'p' -> 'c'`, `'y' -> 'd'`, `'b' -> 'e'`, `'o' -> 'f'`).

Return *the decoded message*.

 

Original
Java
 **Example 1:** 

```
Input: key = "the quick brown fox jumps over the lazy dog", message = "vkbs bs t suepuv"
Output: "this is a secret"
Explanation: The diagram above shows the substitution table.
It is obtained by taking the first appearance of each letter in "the quick brown fox jumps over the lazy dog".

```

 **Example 2:** 

```
Input: key = "eljuxhpwnyrdgtqkviszcfmabo", message = "zwx hnfx lqantp mnoeius ycgk vcnjrdb"
Output: "the five boxing wizards jump quickly"
Explanation: The diagram above shows the substitution table.
It is obtained by taking the first appearance of each letter in "eljuxhpwnyrdgtqkviszcfmabo".

```

 

 **Constraints:** 

- `26 <= key.length <= 2000`
- `key` consists of lowercase English letters and `' '`.
- `key` contains every letter in the English alphabet (`'a'` to `'z'`) **at least once**.
- `1 <= message.length <= 2000`
- `message` consists of lowercase English letters and `' '`.

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 70.60%)  
**Memory:** 43.3 MB (beats 71.62%)  
**Submitted:** 2026-12-28T16:17:03.690Z  

```java
class Solution {
    public String decodeMessage(String key, String s) {
        int n = s.length();
        HashMap<Character,Character> hm = new HashMap<>();
        hm.put(' ',' ');
        char ch = 'a';
        for(int i=0;i<key.length();i++){
            char c = key.charAt(i);
            if(c != ' ' && !hm.containsKey(c)){
                hm.put(c,ch);
                ch++;
            }
        }
        char[] ans = new char[n];
        for(int i =0;i<s.length();i++){
            ans[i] = hm.get(s.charAt(i));
        }
        return new String(ans);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/decode-the-message/)