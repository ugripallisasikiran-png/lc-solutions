class Solution {
    public int findPermutationDifference(String s, String t) {
        int n = s.length();
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hm.put(ch,i);
        }
        int sum = 0;
        for(int i=0;i<n;i++){
            char ch = t.charAt(i);
            int c = hm.get(ch);
            sum += Math.abs(i-c);
        }
        return sum;
    }
}