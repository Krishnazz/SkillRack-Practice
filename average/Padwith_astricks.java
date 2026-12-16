package dailyChellange;
import java.util.*;
import java.io.*;

public class Padwith_astricks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int a[][]=new int[n][n];
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				a[i][j]=s.nextInt();
			}
		}
		for(int i = 0; i < n; i++) {
            Arrays.sort(a[i]);
        }
		System.out.print(a);

	}

}
