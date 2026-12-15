class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<n;i++){
            hs.add(nums[i]);
        }
        int min = nums[0],max = nums[n-1];
        ArrayList<Integer> li = new ArrayList<>();
        for(int i = min;i<= max;i++){
            if(!hs.contains(i)){
                li.add(i);
            }
        }
        return li;
    }
}