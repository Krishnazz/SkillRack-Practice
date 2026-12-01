package Dailytest;
import java.io.*;
import java.util.*;
public class Sum_of_xy_equalS_Z {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int x=s.nextInt();
		int y=s.nextInt();
		int z=s.nextInt();
		int sum=0;
		int flag=0;
		
		while(true) {
			sum+=x+y;
		if(sum==z) {
			System.out.print("yes");
			flag=1;
			break;
		}
		else {
			sum+=x;
			if(sum==z) {
				System.out.print("yes");
				flag=1;
				break;
			}
			else
			{
				sum+=y;
				if(sum==z) {
					System.out.print("yes");
					flag=1;
					break;
				}
			}
		   }
		
		}
		if(flag==0) {
			System.out.print("No");
		}
	}

}
