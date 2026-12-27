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
		    String s = sc.next();
		    int p = 0;
		    for(int i=0;i<s.length()-1;i += 2){
		        if(s.charAt(i) == s.charAt(i+1)){
		            System.out.println("no");
		            p=1;
		            break;
		        }
		    }
		    if(p == 0){
		        System.out.println("yes");
		    }
		}
	}
}
