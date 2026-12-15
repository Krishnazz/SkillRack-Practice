package Dailytest;
import java.io.*;
import java.util.*;
public class from_x_to_y {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int x=s.nextInt();
		int y=s.nextInt();
		int n=s.nextInt();
		int count=0;
		for(int i=x;i<=y;i++) {
			String str=Integer.toString(i);
			for(int j=0;j<=str.length()-1;j++) {
				if(str.substring(j, j+1).equals(Integer.toString(n)))
					System.out.print(str.substring(j, j+1));
			}
		}
		System.out.print(count);
		

	}

}
