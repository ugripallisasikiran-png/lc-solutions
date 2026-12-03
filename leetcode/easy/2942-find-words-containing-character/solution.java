class Solution {
    public List<Integer> findWordsContaining(String[] s, char x) {
       int n = s.length;
       ArrayList<Integer> li = new ArrayList<>();
       for(int i=0;i<n;i++){
        String str = s[i];
        if(str.indexOf(x) != -1){
            li.add(i);
        }
       }
       return li;
    }
}