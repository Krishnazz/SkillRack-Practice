package Dailytest;
import java.io.*;
import java.util.*;
public class Arithmatic_progression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int f=s.nextInt();
		int d=s.nextInt();
		int n=s.nextInt();
		
		int t=s.nextInt();
		int x=s.nextInt();
		int y=s.nextInt();
		
		int[] a =new int[100];
		a[0]=f;
		for(int i=1;i<100;i++) {
			a[i]=a[i-1]+d;
		}
		
		System.out.println(a[n-1]);
		for(int i=0;i<n;i++) {
			if(a[i]==t) {
				System.out.println(i+1);
			}
		}
		System.out.print(Math.abs(a[x-1]-a[y-1]));
	}

}
