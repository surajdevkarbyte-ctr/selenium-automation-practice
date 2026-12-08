package practiceProgrammingQuestion;

public class SmallestElementInArray {
	public static void main(String[] args) {
		int [] a = {5,10,25,7,45,18};
		int Smallest= a[0];
		
		for (int i = 0; i < a.length; i++) {
			if(a[i]<Smallest) {
				Smallest=a[i];
			}
			
		}
		System.out.println("Smallest Element : "+ Smallest);
	}
}
