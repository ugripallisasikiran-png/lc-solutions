import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		HashSet<Character> hs = new HashSet<>();
		 for(int i=0;i<s.length();i++)
		 {
		     char ch = s.charAt(i);
		     hs.add(ch);
		 }
		int t = sc.nextInt();
		while(t-- > 0){
		    String str = sc.next();
		    int p =0;
		    for(int i=0;i<str.length();i++){
		        char ch = str.charAt(i);
    		    if(!hs.contains(ch)){
    		        System.out.println("No");
    		        p = 1;
    		        break;
    		    }
		    }
		    if(p==0){
		        System.out.println("Yes");
		    }
		}

	}
}
