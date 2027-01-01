class Solution {
    public boolean isIsomorphic(String s, String t) {
        int n = s.length();
        HashMap<Character,Character> hm = new HashMap<>();
        HashMap<Character,Character> hm1= new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            char ch1 = t.charAt(i);
            if(hm.containsKey(ch) && hm.get(ch) != ch1){
                return false;
            }
            if(hm1.containsKey(ch1) && hm1.get(ch1) != ch ){
                return false;
            }
            hm.put(ch,ch1);
            hm1.put(ch1,ch);
        }
        return true;
    }
}