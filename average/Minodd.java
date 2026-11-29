package Dailytest;
import java.io.*;
import java.util.*;
import java.math.*;
public class Minodd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Scanner s=new Scanner(System.in);
			int n=s.nextInt();
			ArrayList<Integer> a=new ArrayList<>();
			while(n>0)
			{
				int rem=n%10;
				n/=10;
				if(rem%2!=0)
					a.add(rem);
			}
			int i=0,x=0;
			while(a.size()<i)
			{
				 x=x*10+a.get(i);
				 
			}
			System.out.print(x);
			
			
	}

}
