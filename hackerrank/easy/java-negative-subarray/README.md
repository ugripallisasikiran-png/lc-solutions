# Java Subarray

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

We define the following:

- A *subarray* of an $n$-element array is an array composed from a contiguous block of the original array's elements. For example, if $array = [1, 2, 3]$, then the subarrays are $[1]$, $[2]$, $[3]$, $[1, 2]$, $[2, 3]$, and $[1, 2, 3]$. Something like $[1, 3]$ would *not* be a subarray as it's not a contiguous subsection of the original array.
- The *sum* of an array is the total sum of its elements.
	- An array's sum is *negative* if the total sum of its elements is negative.
    - An array's sum is *positive* if the total sum of its elements is positive.

Given an array of $n$ integers, find and print its number of *negative subarrays* on a new line.

**Input Format**

The first line contains a single integer, $n$, denoting the length of array $A = [a_0, a_1, \ldots, a_{n - 1}]$.	
The second line contains $n$ space-separated integers describing each respective element, $a_i$, in array $A$. 

**Constraints**

- $1 \le n \le 100$
- $-10^4 \le a_i \le 10^4$

**Output Format**

Print the number of subarrays of $A$ having negative sums.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-29T13:28:55.622Z  

```java
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int c = 0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int sum = 0;
                for(int k=i;k<=j;k++){
                    sum += a[k];
                }
                if(sum < 0){
                    c++;
                }
            }
        }
            System.out.println(c);
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/java-negative-subarray/problem)