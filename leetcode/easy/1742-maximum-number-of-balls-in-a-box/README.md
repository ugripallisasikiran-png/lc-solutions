# Maximum Number of Balls in a Box

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are working in a ball factory where you have `n` balls numbered from `lowLimit` up to `highLimit` **inclusive** (i.e., `n == highLimit - lowLimit + 1`), and an infinite number of boxes numbered from `1` to `infinity`.

Your job at this factory is to put each ball in the box with a number equal to the sum of digits of the ball's number. For example, the ball number `321` will be put in the box number `3 + 2 + 1 = 6` and the ball number `10` will be put in the box number `1 + 0 = 1`.

Given two integers `lowLimit` and `highLimit`, return *the number of balls in the box with the most balls.* 

 

Original
Java
 **Example 1:** 

```
Input: lowLimit = 1, highLimit = 10
Output: 2
Explanation:
Box Number: 1 2 3 4 5 6 7 8 9 10 11...
Ball Count: 2 1 1 1 1 1 1 1 1 0 0 ...
Box 1 has the most number of balls with 2 balls.
```

 **Example 2:** 

```
Input: lowLimit = 5, highLimit = 15
Output: 2
Explanation:
Box Number: 1 2 3 4 5 6 7 8 9 10 11...
Ball Count: 1 1 1 1 2 2 1 1 1 0 0 ...
Boxes 5 and 6 have the most number of balls with 2 balls in each.

```

 **Example 3:** 

```
Input: lowLimit = 19, highLimit = 28
Output: 2
Explanation:
Box Number: 1 2 3 4 5 6 7 8 9 10 11 12...
Ball Count: 0 1 1 1 1 1 1 1 1 2 0  0 ...
Box 10 has the most number of balls with 2 balls.

```

 

 **Constraints:** 

- `1 <= lowLimit <= highLimit <= 105`

## Solution

**Language:** Java  
**Runtime:** 25 ms (beats 34.43%)  
**Memory:** 45.6 MB (beats 33.16%)  
**Submitted:** 2026-12-17T02:14:43.603Z  

```java
class Solution {
    public int countBalls(int low, int high) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=low;i<=high;i++){
            int sum = 0;
            int val = i;
            while(val > 0){
                int last = val % 10;
                sum += last;
                val /= 10;
            }
            hm.put(sum,hm.getOrDefault(sum,0)+1);
        }
        int max = 0;
        for(int freq : hm.values()){
            max = Math.max(max,freq);
        }
        return max;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-number-of-balls-in-a-box/)