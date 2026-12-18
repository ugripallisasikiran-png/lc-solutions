class Solution {
    public int minimumOperations(int[] nums) {
        int n = nums.length;
        int c = 0;
        for(int i=0;i<n;i++){
            int val = nums[i];
            if(val % 3 != 0){
                c++;
            }
        }
        return c;
    }
}