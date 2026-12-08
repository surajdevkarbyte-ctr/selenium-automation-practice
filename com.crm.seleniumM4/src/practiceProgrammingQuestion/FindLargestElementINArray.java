package practiceProgrammingQuestion;

public class FindLargestElementINArray {
		public static void main(String[] args) {
			int [] a = {5,10,25,7,45,18};
			int Largest= a[0];
			
			for (int i = 0; i < a.length; i++) {
				if(a[i]>Largest) {
					Largest=a[i];
				}
				
			}
			System.out.println("Largest Element : "+ Largest);
		}
}
