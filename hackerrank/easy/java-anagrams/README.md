# Java Anagrams

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Two strings, $a$ and $b$, are called anagrams if they contain all the same characters in the same frequencies.  For this challenge, the test is not case-sensitive. For example, the anagrams of `CAT` are `CAT`, `ACT`, `tac`, `TCA`, `aTC`, and `CtA`.

**Function Description**    

Complete the *isAnagram* function in the editor.   

*isAnagram* has the following parameters:  

- *string a:* the first string   
- *string b:* the second string   

**Returns**   

- *boolean:* If $a$ and $b$ are case-insensitive anagrams, return true.  Otherwise, return false.   

**Input Format**

The first line contains a string $a$.		
The second line contains a string $b$.

**Constraints**

- $1 \le length(a), length(b) \le 50$
- Strings $a$ and $b$ consist of English alphabetic characters.
- The comparison should NOT be case sensitive. 

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-20T05:20:27.596Z  

```java
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        String a = A.toLowerCase();
        String B = sc.next();
        String b = B.toLowerCase();
        
        int n = a.length();
        if(b.length() != n){
            System.out.println("Not Anagrams");
            return;
        }
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = a.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        HashMap<Character,Integer> hm1 = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = b.charAt(i);
            hm1.put(ch,hm1.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<n;i++){
            char ch = a.charAt(i);
            if(hm.getOrDefault(ch,0) != hm1.getOrDefault(ch,0)){
                System.out.println("Not Anagrams");
                return;
            }
        }
        System.out.println("Anagrams");
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/java-anagrams/problem)