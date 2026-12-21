import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i=0;i<n;i++){
                a[i] = sc.nextInt();
            }
            HashMap<Integer,Integer> hm = new HashMap<>();
            for(int i=0;i<n;i++){
                hm.put(a[i],hm.getOrDefault(a[i],0)+1);
            }
            HashMap<Integer,Integer> hm1 = new HashMap<>();
            for(int i : hm.values()){
                hm1.put(i,hm1.getOrDefault(i,0)+1);
            }
            int max = 0;
            int ans = Integer.MAX_VALUE;
            for(int i : hm1.keySet()){
                int c = hm1.get(i);
                if(max < c){
                    max = c;
                    ans = i;
                }
                else if(max == c){
                    ans = Math.min(ans,i);
                }
            }
            System.out.println(ans);
        }
	}
}
