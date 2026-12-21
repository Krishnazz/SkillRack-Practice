package Dailytest;
import java.io.*;
import java.util.*;
public class Shift_double {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		String str=String.valueOf(n);
		//System.out.print(str);
		ArrayList<Character> al=new ArrayList<>();
		for(int i=0;i<=str.length()-1;i++) {
			if(i%2!=0) {
				al.add(str.charAt(i));
			}
		}
		char[] ab=new char[al.size()];
		ab[0]=al.get(al.size()-1);
		for(int i=1;i<=al.size()-1;i++) {
			ab[i]=al.get(i-1);
		}
		//System.out.print(ab);
		
		char[] k=new char[str.length()];
		int it=0;
		for(int i=0;i<k.length;i++) {
			if(i%2==0) {
				k[i]=str.charAt(i);
			}
			else {
				k[i]=ab[it];
				it++;
			}
		}
		String str1=String.valueOf(k);
		System.out.print(Integer.valueOf(str1)*2);
		
	}

}
