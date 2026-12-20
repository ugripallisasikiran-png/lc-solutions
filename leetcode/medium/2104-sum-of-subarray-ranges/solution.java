class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long s = 0;
        for(int i=0;i<n;i++){
            int max = nums[i];
            int min = nums[i];
            for(int j=i;j<n;j++){
                min = Math.min(min,nums[j]);
                max = Math.max(max,nums[j]);
                s += (long)max-min;
            }
        }
        return s;
    }
}