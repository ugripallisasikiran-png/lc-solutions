class Solution {
    public boolean checkIfPangram(String s) {
        int n = s.length();
        HashSet<Character> hs = new HashSet<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hs.add(ch);
        }
        if(hs.size() == 26){
            return true;
        }
        else{
            return false;
        }
    }
}