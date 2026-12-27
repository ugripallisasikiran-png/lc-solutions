class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while((x <= 100 && t >= fastRate) && t >= slowRate){
            if(x < 70){
                x = x+1;
                t -= fastRate;
            }
            else{
                x = x+1;
                t = t-slowRate;
            }
        }
        return x;
    }
}