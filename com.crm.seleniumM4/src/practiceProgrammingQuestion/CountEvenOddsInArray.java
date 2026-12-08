package practiceProgrammingQuestion;

public class CountEvenOddsInArray {
		public static void main(String[] args) {
			int [] a = {8,10, 15, 20, 25, 30, 35, 40, 45,};
			int Odd_Count = 0 ;
			int Even_Count = 0 ;
			
			for (int i = 0; i < a.length; i++) {
				if(i%2==0) {
					Even_Count++ ;
				}
				else {
					Odd_Count++ ;
				}
				
			}
			System.out.println("Odd Count :"+Odd_Count+ "\nEven Count : "+Even_Count);
			
		}
}
