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
		    int x = sc.nextInt();
		    int[] a = new int[n];
		    for(int i=0;i<n;i++){
		        a[i] = sc.nextInt();
		    }
		    HashMap<Integer,Integer> hm = new HashMap<>();
		    int sum = 0;
		    for(int i=0;i<n;i++){
		        sum += a[i];
		        int val = a[i];
		        hm.put(val,hm.getOrDefault(val,0)+1);
		    }
		    int ans = x-sum;
		    if(hm.getOrDefault(ans,0) == 1){
		        System.out.println("YES");
		    }
		    else{
		        System.out.println("NO");
		    }
		}
	}
}
