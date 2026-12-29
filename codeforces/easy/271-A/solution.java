import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        while(true){
            x++;
            String s = String.valueOf(x);
            HashSet<Character> hs = new HashSet<>();
            for(int i=0;i<s.length();i++){
                hs.add(s.charAt(i));
            }
            if(hs.size() == 4){
                System.out.println(x);
                break;
            }
        }
    }
}