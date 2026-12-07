class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] a = new int[2*n];
        int c = 0;
        for(int i=0;i<n;i++){
            a[c] = nums[i];
            c++;
        }
        for(int i=0;i<n;i++){
            a[c] = nums[i];
            c++;
        }
        return a;
    }
}