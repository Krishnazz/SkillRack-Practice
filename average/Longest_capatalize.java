package Dailytest;
import java.io.*;
import java.util.*;
public class Longest_capatalize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		String Str=s.nextLine();
		char[] a=Str.toCharArray();
		ArrayList<Integer> al=new ArrayList<>();
		for(int i=0;i<a.length;i++) {
			if(Character.isUpperCase(a[i])) {
				al.add(i);
			}
		}
		//System.out.print(al);
		
		
		int max=0;
		String k[]=new String[al.size()];
		for(int i=0;i<al.size();i++) {
			if(i==al.size()-1)
				 k[i]=Str.substring(al.get(i),Str.length());
			else
				 k[i]=Str.substring(al.get(i),al.get(i+1));
     		
		  if(k[i].length()>max) {
			  max=k[i].length();
			  }
		 
			}
		
		//int flag=0;
		for(int i=0;i<k.length;i++) {
			if(k[i].length()<=1) {
				System.out.print(-1);
				return;
			}
			if(k[i].length()==max) {
				System.out.print(k[i]);
				break;
			}
		
		}
		
			
			
	}	

	

}
