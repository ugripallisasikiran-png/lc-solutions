import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        String a = A.toLowerCase();
        String B = sc.next();
        String b = B.toLowerCase();
        
        int n = a.length();
        if(b.length() != n){
            System.out.println("Not Anagrams");
            return;
        }
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = a.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        HashMap<Character,Integer> hm1 = new HashMap<>();
        for(int i=0;i<n;i++){
            char ch = b.charAt(i);
            hm1.put(ch,hm1.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<n;i++){
            char ch = a.charAt(i);
            if(hm.getOrDefault(ch,0) != hm1.getOrDefault(ch,0)){
                System.out.println("Not Anagrams");
                return;
            }
        }
        System.out.println("Anagrams");
    }
}
