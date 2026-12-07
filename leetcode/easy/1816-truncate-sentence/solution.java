class Solution {
    public String truncateSentence(String s, int k) {
        String[] ch = s.split(" ");
        String res = "";
        for(int i=0;i<k;i++){
            res += ch[i];
            if(i < k-1){
                res += " ";
            }
        }
        return res;
    }
}