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
		    int a = sc.nextInt();
		    int b = sc.nextInt();
		    
		    int d = sc.nextInt();
		    int dist = Math.abs(a-b);
		    
		    if(d < dist){
		        System.out.println(0);
		    }
		    else if(dist == d){
		        System.out.println(dist+1);
		    }
		    else if((d-dist) % 2 != 0){
		        System.out.println(0);
		    }
		    else{
		        System.out.println(2);
		    }
		}

	}
}
