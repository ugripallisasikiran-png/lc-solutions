# Count Number of Pairs With Absolute Difference K

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums` and an integer `k`, return  *the number of pairs*  `(i, j)`  *where*  `i < j`  *such that*  `|nums[i] - nums[j]| == k`.

The value of `|x|` is defined as:

- x if x >= 0.
- -x if x < 0.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,2,1], k = 1
Output: 4
Explanation: The pairs with an absolute difference of 1 are:
- [1,2,2,1]
- [1,2,2,1]
- [1,2,2,1]
- [1,2,2,1]

```

 **Example 2:** 

```
Input: nums = [1,3], k = 3
Output: 0
Explanation: There are no pairs with an absolute difference of 3.

```

 **Example 3:** 

```
Input: nums = [3,2,1,5,4], k = 2
Output: 3
Explanation: The pairs with an absolute difference of 2 are:
- [3,2,1,5,4]
- [3,2,1,5,4]
- [3,2,1,5,4]

```

 

 **Constraints:** 

- 1 <= nums.length <= 200
- 1 <= nums[i] <= 100
- 1 <= k <= 99

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 93.77%)  
**Memory:** 44.5 MB (beats 81.70%)  
**Submitted:** 2026-12-09T15:50:47.198Z  

```java
class Solution {
    public int countKDifference(int[] nums, int k) {
        int n = nums.length;
        int c = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(nums[i]-nums[j]==k){
                    c++;
                }
            }
        }
        return c;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/)