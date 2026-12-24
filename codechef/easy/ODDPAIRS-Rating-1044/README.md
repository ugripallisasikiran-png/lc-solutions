# ODDPAIRS - Rating 1044

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Odd Pairs

Given an integer $N$, determine the number of pairs $(A, B)$ such that:

- $1 \leq A, B \leq N$;
- $A + B$ is **odd**.
### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of a single integer $N$.
### Output Format

For each test case, output the number of required pairs.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq N \leq 10^9$
### Sample 1:
Input
Output
```
5
1
2
3
100
199

```
```
0
2
4
5000
19800

```
### Explanation:

 **Test case $1$:** There are no pairs satisfying the given conditions.

 **Test case $2$:** The pairs satisfying both conditions are: $(1, 2)$ and $(2, 1)$.

 **Test case $3$:** The pairs satisfying both conditions are: $(1, 2), (2, 1), (2, 3),$ and $(3, 2)$.

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T01:32:16.771Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- > 0){
		    long n = sc.nextInt();
		    long odd = (n+1)/2;
		    long even = n/2;
		    long ans = 2*even*odd;
		    System.out.println(ans);
		}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/ODDPAIRS)