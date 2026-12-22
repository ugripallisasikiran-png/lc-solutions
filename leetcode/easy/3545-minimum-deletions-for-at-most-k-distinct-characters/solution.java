class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        ArrayList<Integer> li = new ArrayList<>(hm.values());
        Collections.sort(li);
        int c = 0;
        int m = li.size();
        for(int i=0;i<m-k;i++){
            c += li.get(i);
        }
        return c;
    }
}