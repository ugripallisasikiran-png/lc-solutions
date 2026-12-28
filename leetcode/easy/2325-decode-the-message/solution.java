class Solution {
    public String decodeMessage(String key, String s) {
        int n = s.length();
        HashMap<Character,Character> hm = new HashMap<>();
        hm.put(' ',' ');
        char ch = 'a';
        for(int i=0;i<key.length();i++){
            char c = key.charAt(i);
            if(c != ' ' && !hm.containsKey(c)){
                hm.put(c,ch);
                ch++;
            }
        }
        char[] ans = new char[n];
        for(int i =0;i<s.length();i++){
            ans[i] = hm.get(s.charAt(i));
        }
        return new String(ans);
    }
}