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
            int[] a = new int[n];
            for(int i=0;i<n;i++){
                a[i] = sc.nextInt();
            }
            int[] b = new int[n];
            for(int i=0;i<n;i++){
                b[i] = sc.nextInt();
            }
            int m1 = 0;
            int c1 = 0;
            for(int i=0;i<n;i++){
                if(a[i] != 0){
                    c1++;
                }
                m1 = Math.max(c1,m1);
                if(a[i] == 0){
                    c1 = 0;
                }
            }
            int m2 = 0;
            int c2 = 0;
            for(int i=0;i<n;i++){
                if(b[i] != 0){
                    c2++;
                }
                m2 = Math.max(c2,m2);
                if(b[i] == 0){
                    c2 = 0;
                }
            }
            if(m1 == m2){
                System.out.println("DRAW");
            }
            else if(m1 > m2){
                System.out.println("TARA");
            }
            else{
                System.out.println("NEEL");
            }
        }
	}
}
