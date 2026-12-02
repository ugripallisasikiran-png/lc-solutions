class Solution {
    public int digitFrequencyScore(int num) {
        String s = String.valueOf(num);
        int n = s.length();
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        HashSet<Character> hs = new HashSet<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hs.add(ch);
        }
        int c = 0;
        for(char ch : hs){
            c += ((ch-'0')*(hm.get(ch)));
        }
        return c;
    }
}