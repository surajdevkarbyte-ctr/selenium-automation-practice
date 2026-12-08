package practiceProgrammingQuestion;

import java.util.Arrays;

public class SortAnArray {
		public static void main(String[] args) {
			int [] a = {6,40,10,30,20,60,50};
			
			for (int i = 0; i < a.length-1; i++) {
				
				if(a[i]>a[i+1]) {
					int temp = a[i];
					a[i]=a[i+1];
					a[i+1]=temp;
					i=-1;
				}
				
				
				
				
			}
			
			System.out.println(Arrays.toString(a));
			
		}
}
