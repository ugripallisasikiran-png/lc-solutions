class Solution {
    public int calculateScore(String s, String ch, int[] l) {
        HashMap<Character,Integer> hm = new HashMap<>();
        int n = ch.length();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            hm.put(c,hm.getOrDefault(c,0)+1);
        }
        int sum = 0;
        for(int i=0;i<n;i++){
            char c = ch.charAt(i);
            int freq = hm.getOrDefault(c,0);
            sum += Math.min(freq,l[i]);
        }
        return sum;
    }
}