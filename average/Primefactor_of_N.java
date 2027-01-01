package Dailytest;
import java.io.*;
import java.util.*;
public class Primefactor_of_N {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		ArrayList<Integer> al=new ArrayList<>();
		for(int i=1;i<=n;i++) {
		    if(n%i==0) {
		    	if((n%i)%(i+1)==0)
		           al.add(i);

		    		
		    } 	
		}
		System.out.print(al);
		

	}

}
