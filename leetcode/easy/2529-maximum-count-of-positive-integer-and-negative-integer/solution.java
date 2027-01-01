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