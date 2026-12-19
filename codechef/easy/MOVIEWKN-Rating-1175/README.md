# MOVIEWKN - Rating 1175

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Movie Weekend

Little Egor is a huge movie fan. He likes watching different kinds of movies: from drama movies to comedy movies, from teen movies to horror movies. He is planning to visit cinema this weekend, but he's not sure which movie he should watch.

There are **n** movies to watch during this weekend. Each movie can be characterized by two integers **Li** and **Ri**, denoting the length and the rating of the corresponding movie. Egor wants to watch *exactly* one movie with the maximal value of **Li × Ri**. If there are several such movies, he would pick a one with the maximal **Ri** among them. If there is still a tie, he would pick the one with the minimal index among them.

Your task is to help Egor to pick a movie to watch during this weekend.

### Input

The first line of the input contains an integer **T** denoting the number of test cases.

The first line of the test case description contains an integer **n**.

The second line of the test case description contains **n** integers **L1, L2,...,Ln**. The following line contains **n** integers **R1, R2,..., Rn**.

### Output

For each test case, output a single integer **i** denoting the index of the movie that Egor should watch during this weekend. Note that we follow 1-based indexing.

### Constraints
- **1 ≤ T ≤ 5** 
- **1 ≤ n ≤ 100** 
- **1 ≤ Li, Ri ≤ 100** 
### Sample 1:
Input
Output
```
2
2
1 2
2 1
4
2 1 4 1
2 4 1 4
```
```
1
2
```
### Explanation:

In the first example case, both films have the same value of **L × R**, but the first film has a better rating.

In the second example case, the second and the fourth movies are equally good, but the second movie has a smaller index.

## Solution

**Language:** Java  
**Runtime:** 0.10 s  
**Memory:** N/A  
**Submitted:** 2026-12-19T02:23:02.501Z  

```java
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
		    int[]l = new int[n];
		    for(int i=0;i<n;i++){
		        l[i] = sc.nextInt();
		    }
		    int[]r = new int[n];
		    for(int i=0;i<n;i++){
		        r[i] = sc.nextInt();
		    }
		    int max = 0,p=0;
		    for(int i=0;i<n;i++){
		        int val = l[i]*r[i];
		        if(val > max){
		            max = val;
		            p=i+1;
		        }
		        else if(val == max){
		            if(r[i] > r[p-1]){
		                max = val;
		                p = i+1;
		            }
		          
		        }
		        
		    }
		    System.out.println(p);
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MOVIEWKN)