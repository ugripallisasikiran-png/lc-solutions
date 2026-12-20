class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n = chars.length();
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<word.length();i++){
            char ch = word.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int sum = 0;
        for(int i=0;i<n;i++){
            char ch = chars.charAt(i);
            int freq = hm.getOrDefault(ch,0);
            sum += Math.min(freq,limits[i]);
        }
        return sum;
    }
}