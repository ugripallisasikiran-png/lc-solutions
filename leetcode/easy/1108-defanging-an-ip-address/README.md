# Defanging an IP Address

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a valid (IPv4) IP `address`, return a defanged version of that IP address.

A *defanged IP address*  replaces every period `"."` with `"[.]"`.

 

Original
Java
 **Example 1:** 

```
Input: address = "1.1.1.1"
Output: "1[.]1[.]1[.]1"

```

 **Example 2:** 

```
Input: address = "255.100.50.0"
Output: "255[.]100[.]50[.]0"

```

 

 **Constraints:** 

- The given `address` is a valid IPv4 address.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.6 MB (beats 12.16%)  
**Submitted:** 2026-12-23T02:12:57.854Z  

```java
class Solution {
    public String defangIPaddr(String address) {
        int n = address.length();
        StringBuilder str = new StringBuilder();
        for(int i=0;i<n;i++){
            char ch  = address.charAt(i);
            if(ch == '.'){
                str.append("[.]");
            }
            else{
                str.append(ch);
            }
        }
        return str.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/defanging-an-ip-address/)