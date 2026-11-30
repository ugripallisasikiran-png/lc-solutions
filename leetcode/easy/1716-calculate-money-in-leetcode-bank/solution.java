class Solution {
    public int totalMoney(int n) {
        int c = 0;
        int mon = 1;
        while(n > 0){
            int amount = mon;
            for(int i=0;i<7 && n>0;i++){
                c += amount;
                amount++;
                n--;
            }
            mon += 1;
        }
        return c;
    }
}