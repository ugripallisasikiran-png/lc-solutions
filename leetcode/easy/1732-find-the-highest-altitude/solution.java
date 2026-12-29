class Solution {
    public int largestAltitude(int[] nums) {
        int n = nums.length;
        int max = 0;
        int val = 0;
        for(int i=0;i<n;i++){
            val += nums[i];
            max = Math.max(max,val);
        }
        return max;
    }
}