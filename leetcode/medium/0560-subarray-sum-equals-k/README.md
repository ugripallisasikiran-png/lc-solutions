# Subarray Sum Equals K

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers `nums` and an integer `k`, return *the total number of subarrays whose sum equals to* `k`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,1], k = 2
Output: 2

```

 **Example 2:** 

```
Input: nums = [1,2,3], k = 3
Output: 2

```

 

 **Constraints:** 

- `1 <= nums.length <= 2 * 104`
- `-1000 <= nums[i] <= 1000`
- `-107 <= k <= 107`

## Solution

**Language:** Java  
**Runtime:** 1561 ms (beats 11.58%)  
**Memory:** 48.2 MB (beats 64.80%)  
**Submitted:** 2026-12-29T01:30:26.975Z  

```java
class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int max = 0;
        for(int i=0;i<n;i++){
            int s = 0;
            for(int j=i;j<n;j++){
                s += nums[j];
                if(s == k){
                    max++;
                }
            }
        }
        return max;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/subarray-sum-equals-k/)