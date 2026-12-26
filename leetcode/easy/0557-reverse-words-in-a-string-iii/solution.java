class Solution {
    public String reverseWords(String str) {
        String[] ch = str.split(" ");
        for(int i=0;i<ch.length;i++){
            String s = ch[i];
            char[] a = s.toCharArray();
            int low = 0;
            int high = s.length()-1;
            while(low <= high){
                char c = a[low];
                a[low] = a[high];
                a[high] = c;
                low++;
                high--;
            }
            ch[i] = new String(a);
        }
        return String.join(" ",ch);
    }
}