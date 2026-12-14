import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String s = sc.nextLine();
		int c = 0;
		for(int i=0;i<s.length();i++){
		    char ch = s.charAt(i);
		    if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
		        c++;
		    }
		}
        System.out.println(c);
	}
}
