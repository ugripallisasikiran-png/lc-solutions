# Java Int to String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer $n$, you have to convert it into a string.

Please complete the partially completed code in the editor. If your code successfully converts $n$ into a string $s$ the code will print "*Good job*". Otherwise it will print "*Wrong answer*".

$n$ can range between $-100$ to $100$ inclusive.

**Input Format**

 

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-25T14:06:16.561Z  

```java
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int min = Integer.MIN_VALUE;
       int max = Integer.MAX_VALUE;
       if(n >= min && n <= max){
        System.out.println("Good job");
       }
       else{
        System.out.println("Wrong answer");
       }
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/java-int-to-string/problem)