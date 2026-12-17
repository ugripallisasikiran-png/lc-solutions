class Solution {
    public int countBalls(int low, int high) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=low;i<=high;i++){
            int sum = 0;
            int val = i;
            while(val > 0){
                int last = val % 10;
                sum += last;
                val /= 10;
            }
            hm.put(sum,hm.getOrDefault(sum,0)+1);
        }
        int max = 0;
        for(int freq : hm.values()){
            max = Math.max(max,freq);
        }
        return max;

    }
}