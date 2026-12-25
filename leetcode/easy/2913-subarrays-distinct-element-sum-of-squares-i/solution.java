class Solution {
    public int sumCounts(List<Integer> nums) {
        int n = nums.size();
        int[] a = new int[n];
        int c = 0;
        for(int i : nums){
            a[c++] = i;
        }
        int s = 0;
        for(int i=0;i<n;i++){
            HashSet<Integer> hs = new HashSet<>();
            for(int j=i;j<n;j++){
                hs.add(a[j]);
                int cnt = hs.size();
                s += (cnt * cnt);
            }
        }
        return s;
    }
}