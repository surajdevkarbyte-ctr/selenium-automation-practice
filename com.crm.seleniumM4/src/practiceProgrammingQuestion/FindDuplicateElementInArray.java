package practiceProgrammingQuestion;

import java.util.ArrayList;
import java.util.Iterator;

public class FindDuplicateElementInArray {
		public static void main(String[] args) {
			int [] a = {8,10,20,30,20,40,10,50,30};
			ArrayList<Integer> list = new  ArrayList();
			
			for(int i = 0; i<a.length ; i++) {
				for(int j =i+1 ; j<a.length ;j++) {
					if(a[i]==a[j]&& !list.contains(a[i])) {
						list.add(a[j]);
					}
				}
			}
			System.out.println(list);
		}
}	
