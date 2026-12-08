package practiceProgrammingQuestion;

public class FindMissingNumber15 {
		public static void main(String[] args) {
			int [] a = {1,2,3,5};
			int n = 5 ;
			int sum = n*(n+1)/2;
			int actualsum = 0 ;
			
			for (int i = 0; i < a.length; i++) {
				 actualsum = actualsum + a[i];
				
			} 
			
			int MissingNumber = sum - actualsum ;
			
			System.out.println("Missing Number is :"+MissingNumber);
		}
}
