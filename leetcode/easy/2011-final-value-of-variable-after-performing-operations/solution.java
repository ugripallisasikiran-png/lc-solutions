class Solution {
    public int finalValueAfterOperations(String[] s) {
        int x = 0;
        int n = s.length;
        for(int i=0;i<n;i++){
            String ch = s[i];
            if(ch.contains("+")){
                x++;
            }
            else{
                x--;
            }
        }
        return x;
    }
}