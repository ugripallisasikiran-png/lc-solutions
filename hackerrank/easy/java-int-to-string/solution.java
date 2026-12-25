import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int min = Integer.MIN_VALUE;
       int max = Integer.MAX_VALUE;
       if(n >= min && n <= max){
        System.out.println("Good job");
       }
       else{
        System.out.println("Wrong answer");
       }
    }
}
