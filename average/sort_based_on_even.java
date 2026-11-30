package dailyChellange;

import java.util.*;

public class sort_based_on_even {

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
		//int[] num=new int[r];
		Map<Integer, Integer> mp = new HashMap<>();
		for(int i=0;i<r;i++) {
			int count=0;
			for(int j=0;j<c;j++) {
				if(a[i][j]%2==0) {
					count+=1;
				}
			}
		    mp.put(count, i);
		}
		Map<Integer, Integer> treeMap = new TreeMap<>(mp);

		 for (Map.Entry<Integer, Integer> entry : treeMap.entrySet()) {
	           for(int j=0;j<c;j++) {
	        	   System.out.print(a[entry.getValue()][j]+" ");
	           }
	           System.out.println();
	        }
		
//       for(int i=0;i<index.length;i++) {
//    	   for(int j=0;j<c;j++) {
//    		   System.out.print(a[index[i]][j]+" ");
//    	   }
//    	   System.out.println();
//       }
	}

}
