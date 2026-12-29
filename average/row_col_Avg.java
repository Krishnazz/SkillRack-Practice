package Dailytest;
import java.io.*;
import java.util.*;
public class row_col_Avg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int r=s.nextInt();
		int c=s.nextInt();
		int[][] a=new int[r][c];
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				a[i][j]=s.nextInt();
			}
		}
		int sum1=0;
		for(int i=0;i<r;i++) {
			int max1=Integer.MIN_VALUE;
			for(int j=0;j<c;j++) {
				if(a[i][j]>max1)
					max1=a[i][j];
			}
			sum1+=max1;
		}
		int sum2=0;
		for(int j=0;j<c;j++) {
			int max2=Integer.MIN_VALUE;
			for(int i=0;i<r;i++) {
				if(a[i][j]>max2)
					max2=a[i][j];
			}
			sum2+=max2;
		}
		System.out.printf("%.2f",(float)sum1/r);
		System.out.println();
		System.out.printf("%.2f",(float)sum2/c);
	}

}
