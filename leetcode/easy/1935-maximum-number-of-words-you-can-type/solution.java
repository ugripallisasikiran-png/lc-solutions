class Solution {
    public int canBeTypedWords(String s, String b) {
        int n = s.length();
        int m = b.length();
        String[] arr = s.split(" ");
        HashSet<Character> hs = new HashSet<>();
        for(int i=0;i<m;i++){
            char ch = b.charAt(i);
            hs.add(ch);
        }
        int c = 0;
        for(int i=0;i<arr.length;i++){
            String str = arr[i];
            boolean flag = true;
            for(int j=0;j<str.length();j++){
                char ch = str.charAt(j);
                if(hs.contains(ch)){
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