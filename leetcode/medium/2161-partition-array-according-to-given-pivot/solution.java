class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n = nums.length;
        int[] a = new int[n];
        int k = 0,cnt=0;
        for(int i : nums){
            if(i < pivot)
                a[k++] = i;
            else if(i == pivot){
                cnt++;
            }
        }
        while(cnt > 0){
            a[k++] = pivot;
            cnt--;
        }
        for(int i : nums){
            if(i > pivot){
                a[k++] = i;
            }
        }
        return a;
    }
}