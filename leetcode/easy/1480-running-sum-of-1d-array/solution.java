class Solution {
    public int[] runningSum(int[] nums) {
        int n = nums.length;
        int[] a = new int[n];
        int c=0;
        int val = 0;
        for(int i=0;i<n;i++){
            val += nums[i];
            a[c++] = val;
        }
        return a;
    }
}