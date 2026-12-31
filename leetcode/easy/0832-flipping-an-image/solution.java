class Solution {
    public int[][] flipAndInvertImage(int[][] a) {
        for(int i=0;i<a.length;i++){
           int l = 0;
           int r = a[i].length-1;
           while(l <= r){
            int temp = a[i][l];
            a[i][l] = 1-a[i][r];
            a[i][r] = 1-temp;

            l++;
            r--;
           }
        }
        return a;
    }
}