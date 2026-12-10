class Solution {
    public int digitFrequencyScore(int num) {
        String s = String.valueOf(num);
        int n = s.length();
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int c=0;
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            int freq = hm.get(ch);
            c += (ch-'0')*freq;
            hm.put(ch,0);
        }
        return c;
    }
}