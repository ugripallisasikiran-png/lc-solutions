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
		    int[]l = new int[n];
		    for(int i=0;i<n;i++){
		        l[i] = sc.nextInt();
		    }
		    int[]r = new int[n];
		    for(int i=0;i<n;i++){
		        r[i] = sc.nextInt();
		    }
		    int max = 0,p=0;
		    for(int i=0;i<n;i++){
		        int val = l[i]*r[i];
		        if(val > max){
		            max = val;
		            p=i+1;
		        }
		        else if(val == max){
		            if(r[i] > r[p-1]){
		                max = val;
		                p = i+1;
		            }
		          
		        }
		        
		    }
		    System.out.println(p);
		}

	}
}
