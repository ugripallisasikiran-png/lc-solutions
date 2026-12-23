class Solution {
    public String defangIPaddr(String address) {
        int n = address.length();
        StringBuilder str = new StringBuilder();
        for(int i=0;i<n;i++){
            char ch  = address.charAt(i);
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