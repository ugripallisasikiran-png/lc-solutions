class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        for(int i=0;i<n;i++){
            int ls = 0,rs =0;
            for(int j=0;j<i;j++){
                ls += nums[j];
            }
            for(int k=i+1;k<n;k++){
                rs += nums[k];
            }
            if(ls == rs){
                return i;
            }
        }
        return -1;
    }
}