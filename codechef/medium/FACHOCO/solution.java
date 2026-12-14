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
	    if(a[0]+a[1] == a[2]){
	        System.out.println("YES");
	    }
	    else{
	        System.out.println("NO");
	    }
	}
}
