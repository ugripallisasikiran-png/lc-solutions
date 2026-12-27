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
		    int x = sc.nextInt();
		    String s = sc.next();
		    int car = 0,draw=0,not = 0;
		    for(int i=0;i<s.length();i++){
		        char ch = s.charAt(i);
		        if(ch == 'C'){
		            car++;
		        }
		        else if(ch == 'D'){
		            draw++;
		        }
		        else{
		            not++;
		        }
		    }
		    int carlsen = (car*2)+(draw);
		    int chef = (not*2)+(draw);
		    
		    if(carlsen > chef){
		        System.out.println(60*x);
		    }
		    else if(carlsen == chef){
		        System.out.println(55*x);
		    }
		    else{
		        System.out.println(40*x);
		    }
		}
	}
}
