class Solution {
    public String restoreString(String s, int[] indices) {
        int n = s.length();
        char[] ch = new char[n];
        int c = 0;
        for(int i=0;i<n;i++){
            ch[indices[i]] = s.charAt(i);
            c++;
        }
        return new String(ch);
    }
}