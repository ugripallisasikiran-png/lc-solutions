class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int[] a = new int[n];
        int c = 0;
        for(int i=0;i<n;i++){
            int ls = 0,rs=0;
            for(int j = 0;j<i;j++){
                ls += nums[j];
            }
            for(int j=i+1;j<n;j++){
                rs += nums[j];
            }
            a[c++] = Math.abs(ls-rs);
        }
        return a;
    }
}