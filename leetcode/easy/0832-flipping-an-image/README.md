# Flipping an Image

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an `n x n` binary matrix `image`, flip the image **horizontally**, then invert it, and return *the resulting image*.

To flip an image horizontally means that each row of the image is reversed.

- For example, flipping `[1,1,0]` horizontally results in `[0,1,1]`.

To invert an image means that each `0` is replaced by `1`, and each `1` is replaced by `0`.

- For example, inverting `[0,1,1]` results in `[1,0,0]`.

 

Original
Java
 **Example 1:** 

```
Input: image = [[1,1,0],[1,0,1],[0,0,0]]
Output: [[1,0,0],[0,1,0],[1,1,1]]
Explanation: First reverse each row: [[0,1,1],[1,0,1],[0,0,0]].
Then, invert the image: [[1,0,0],[0,1,0],[1,1,1]]

```

 **Example 2:** 

```
Input: image = [[1,1,0,0],[1,0,0,1],[0,1,1,1],[1,0,1,0]]
Output: [[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]
Explanation: First reverse each row: [[0,0,1,1],[1,0,0,1],[1,1,1,0],[0,1,0,1]].
Then invert the image: [[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]

```

 

 **Constraints:** 

- `n == image.length`
- `n == image[i].length`
- `1 <= n <= 20`
- `images[i][j]` is either `0` or `1`.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 57.35%)  
**Memory:** 45.7 MB (beats 6.38%)  
**Submitted:** 2026-12-31T02:46:28.769Z  

```java
class Solution {
    public int[][] flipAndInvertImage(int[][] a) {
        for(int i=0;i<a.length;i++){
           int l = 0;
           int r = a[i].length-1;
           while(l <= r){
            int temp = a[i][l];
            a[i][l] = 1-a[i][r];
            a[i][r] = 1-temp;

            l++;
            r--;
           }
        }
        return a;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/flipping-an-image/)