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
		    long n = sc.nextInt();
		    long odd = (n+1)/2;
		    long even = n/2;
		    long ans = 2*even*odd;
		    System.out.println(ans);
		}
	}
}
