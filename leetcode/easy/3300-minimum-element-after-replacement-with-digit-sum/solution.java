class Solution {
    public int minElement(int[] nums) {
        int n = nums.length;
        int max = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int s = 0;
            int num = nums[i];
            while(num > 0){
                int last = num % 10;
                s += last;
                num /= 10;
            }
            max = Math.min(max,s);
        }
        return max;
    }
}