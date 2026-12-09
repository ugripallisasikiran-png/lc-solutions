class Solution {
    public int[] recoverOrder(int[] o, int[] f) {
        HashSet<Integer> hs = new HashSet<>();
        int n = f.length;
        int m = o.length;
        for(int i=0;i<n;i++){
            int val = f[i];
            hs.add(val);
        }
        int size = hs.size();
        int[] a = new int[size];
        int c=0;
        for(int i=0;i<m;i++){
            int val = o[i];
            if(hs.contains(val)){
                a[c] = val;
                c++;
            }
        }
        return a;
    }
}