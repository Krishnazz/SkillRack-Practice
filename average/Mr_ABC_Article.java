package Dailytest;
import java.io.*;
import java.util.*;
public class Mr_ABC_Article {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int x=s.nextInt();
		int y=s.nextInt();
		int z=s.nextInt();
		int page=0,t=x;
		
		while(x>0)
		{
			x=x-(y*z);
			page++;
			System.out.println(x+"::::");
		}
		System.out.print(page);
		int line=(t/(y*z))*y;
		int mod=t%(y*z);
		while(mod>0) {
			mod=mod-z;
			line++;
		}
		System.out.print(line);
	}

}
