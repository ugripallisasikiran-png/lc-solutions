class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> li = new ArrayList<>();
        HashSet<Integer> hs = new HashSet<>();
        for(int i : bulbs){
            if(hs.contains(i)){
                hs.remove(i);
            }
            else{
                hs.add(i);
            }
        }
        for(int i : hs){
            li.add(i);
        }
        Collections.sort(li);
        return li;
    }
}