
package dailyChellange;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class removeOddHalfEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int k;
		ArrayList<Integer> al=new ArrayList<>();
		for(int i=0;i<n;i++) {
			 k=s.nextInt();
			if(k%2==0) {
				al.add(k);
			}
		}
		//System.out.println((al));
		while(al.size()>0) {
			
			for(int i=al.size()-1;i>=0;i--) {
				if(al.get(i)%2==0) {
					al.set(i,al.get(i)/2);
				}
				else {
					al.remove(i);
				}
				
			}
			System.out.println((al));
		}
		//System.out.println((al));
	}

}
