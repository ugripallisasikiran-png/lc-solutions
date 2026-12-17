class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        int[] a = new int[n];
        int k = 0;
        for(int i=0;i<n;i++){
            int c = 0;
            for(int j=0;j<n;j++){
                if(nums[i] > nums[j]){
                    c++;
                }
            }
            a[k++] = c;
        }
        return a;
    }
}