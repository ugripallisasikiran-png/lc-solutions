# DPFIBONACCI - Rating 1050

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Fibonacci Series

Given an integer $N$, output the $N^{th}$ term in the Fibonacci Series.
The Fibonacci Series is: `0 1 1 2 3 5 8...`

Complete the function `fib()` function to solve this problem using  **recursion**.

### Input Format
- The input contains a single integer $N$.
### Output Format

Output the $N^{th}$ term in the Fibonacci Series.

### Constraints
- $1 \leq N \leq 100$
### Sample 1:
Input
Output

```
1
```

```
0
```

### Sample 2:
Input
Output

```
2
```

```
1
```

### Sample 3:
Input
Output

```
7
```

```
8
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T13:59:01.292Z  

```java
import java.util.*;

class Codechef {

    static long[] dp = new long[100005];

    static long fib(int n) {
        if (n == 1) return 0;
        if (n == 2) return 1;

        // Return if already computed
        if (dp[n] != -1) return dp[n];

        // Store and return the computed result
        return dp[n] = fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        // Initialize the dp array with -1
        Arrays.fill(dp, -1);

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(fib(n));
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DPFIBONACCI)