# Maximum Count of Positive Integer and Negative Integer

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `nums` sorted in **non-decreasing** order, return *the maximum between the number of positive integers and the number of negative integers.* 

- In other words, if the number of positive integers in `nums` is `pos` and the number of negative integers is `neg`, then return the maximum of `pos` and `neg`.

 **Note** that `0` is neither positive nor negative.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-2,-1,-1,1,2,3]
Output: 3
Explanation: There are 3 positive integers and 3 negative integers. The maximum count among them is 3.

```

 **Example 2:** 

```
Input: nums = [-3,-2,-1,0,0,1,2]
Output: 3
Explanation: There are 2 positive integers and 3 negative integers. The maximum count among them is 3.

```

 **Example 3:** 

```
Input: nums = [5,20,66,1314]
Output: 4
Explanation: There are 4 positive integers and 0 negative integers. The maximum count among them is 4.

```

 

 **Constraints:** 

- `1 <= nums.length <= 2000`
- `-2000 <= nums[i] <= 2000`
- `nums` is sorted in a **non-decreasing order**.

 

 **Follow up:** Can you solve the problem in `O(log(n))` time complexity?

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 61.04%)  
**Memory:** 47 MB (beats 8.83%)  
**Submitted:** 2027-01-01T15:40:46.188Z  

```java
class Solution {
    public int maximumCount(int[] nums) {
        int p = 0,neg=0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(nums[i] < 0){
                neg++;
            }
            else if(nums[i] > 0){
                p++;
            }
        }
        return Math.max(p,neg);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/)