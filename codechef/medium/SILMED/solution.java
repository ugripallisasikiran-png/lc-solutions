import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int[] a = new int[3];
		for(int i=0;i<3;i++){
		    a[i] = sc.nextInt();
		}
		Arrays.sort(a);
		System.out.println(a[1]);

	}
}
