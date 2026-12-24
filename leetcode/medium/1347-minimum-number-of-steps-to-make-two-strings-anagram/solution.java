class Solution {
    public int minSteps(String s, String t) {
        int n = s.length();
        HashMap<Character,Integer> hm1 = new HashMap<>();
        HashMap<Character,Integer> hm2= new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            hm1.put(ch,hm1.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<n;i++){
            char ch = t.charAt(i);
            hm2.put(ch,hm2.getOrDefault(ch,0)+1);
        }
        int c = 0;
        for(char ch : hm2.keySet()){
            
            int a = hm1.getOrDefault(ch,0);
            int b = hm2.get(ch);
            if(b > a){
                c += b-a;
            }
        }
        return c;
    }
}