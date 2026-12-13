class Solution {
    public int countGoodSubstrings(String s) {
        int n = s.length();
        int count = 0;
        
        for(int i=0;i<n-2;i++){
            HashSet<Character> hs = new HashSet<>();
            hs.add(s.charAt(i));
            hs.add(s.charAt(i+1));
            hs.add(s.charAt(i+2));

            if(hs.size() == 3){
                count++;
            }
        }
        return count;
    }
}