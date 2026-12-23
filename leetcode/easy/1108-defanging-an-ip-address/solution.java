class Solution {
    public String defangIPaddr(String a) {
        int n = a.length();
        StringBuilder str = new StringBuilder();
        for(int i=0;i<n;i++){
            char  ch = a.charAt(i);
            if(ch == '.'){
                str.append("[.]");
            }
            else{
                str.append(ch);
            }
        }
        return str.toString();
    }
}