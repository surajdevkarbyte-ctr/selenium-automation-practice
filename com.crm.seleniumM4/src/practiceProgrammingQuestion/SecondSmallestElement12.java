package practiceProgrammingQuestion;

public class SecondSmallestElement12 {
	public static void main(String[] args) {
		int [] a = {6,10,25,7,45,18};
		int Smallest = Integer.MAX_VALUE;
		int SecondSmallest=Smallest;
		
		
		for (int i = 0; i < a.length; i++) {
			if(a[i]<Smallest) {
				Smallest=a[i] ;
			}
			else if(a[i]<SecondSmallest && a[i]!=Smallest) {
				SecondSmallest=a[i];
			}
			
			
		}
		System.out.println("SecondSmallest element is : "+SecondSmallest);
	}
}
