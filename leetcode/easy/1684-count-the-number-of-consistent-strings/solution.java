class Solution {
    public int countConsistentStrings(String a, String[] s) {
        int n = a.length();
        HashSet<Character> hs = new HashSet<>();
        for(int i=0;i<n;i++){
            char ch = a.charAt(i);
            hs.add(ch);
        }
        int c = 0;
        for(int i=0;i<s.length;i++){
            String str = s[i];
            boolean flag = true;
            for(int j=0;j<str.length();j++){
                char ch = str.charAt(j);
                if(!hs.contains(ch)){
                    flag = false;
                    break;
                }
            }
            if(flag){
                c++;
            }
        }
        return c;
    }
}