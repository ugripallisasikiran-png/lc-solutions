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
		    int cnt = 0;
		    for(int i=0;i<n;i++){
		        char ch = s.charAt(i);
		        if(ch == '0'){
		            c++;
		        }
		        else{
		            cnt++;
		        }
		    }
		        System.out.println(Math.min(cnt,c+1));
		}

	}
}
