class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int min = nums[0],max = nums[n-1];
        HashSet<Integer> li = new HashSet<>();
        for(int i=0;i<n;i++){
            li.add(nums[i]);
        }
        ArrayList<Integer> li1 = new ArrayList<>();
        for(int i=min;i<=max;i++){
            if(!li.contains(i)){
                li1.add(i);
            }
        }
        return li1;
    }
}