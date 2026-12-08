package practiceProgrammingQuestion;

public class FindSecondLargestElement11 {
		public static void main(String[] args) {
			int [] a = {6,10,25,7,45,18};
			int Largest = Integer.MIN_VALUE;
			int SecondLargest = Largest ;
			
			for (int i = 0; i < a.length; i++) {
				if(a[i]>Largest) {
					Largest = a[i];
				}
				else if (a[i]>SecondLargest && a[i]!=Largest) {
					SecondLargest = a[i];
				}
			}
			System.out.println("Second Largest : = "+SecondLargest);
		}
}
