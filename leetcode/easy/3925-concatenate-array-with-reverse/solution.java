class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n = nums.length;
        int[] a = new int[2*n];
        int c = 0;
        for(int i=0;i<n;i++){
            a[c++] = nums[i];
        }
        for(int i = n-1;i>=0;i--){
            a[c++] = nums[i];
        }
        return a;
    }
}