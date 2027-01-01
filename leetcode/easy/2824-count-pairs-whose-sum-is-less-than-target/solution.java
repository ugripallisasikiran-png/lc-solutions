class Solution {
    public int countPairs(List<Integer> nums, int target) {
        int n = nums.size();
        int[] a = new int[n];
        int c = 0;
        for(int i : nums){
            a[c++] = i;
        }
        int cnt = 0;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(a[i]+a[j]<target){
                    cnt++;
                }
            }
        }
        return cnt;
    }
}