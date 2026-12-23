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
		    String s = sc.next();
		    int c = 0;
		    for(int i=1;i<n;i++){
		        char ch = s.charAt(i);
		        if(ch == '1' && s.charAt(i-1) == '1'){
		            c += 2;
		        }
		        else if(ch == '1'){
		            c += 1;
		        }
		    }
		    if(s.charAt(0) == '1'){
		        c = c+1;
		    }
		    System.out.println(c);
		}

	}
}
