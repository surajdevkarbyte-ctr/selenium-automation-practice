package practiceProgrammingQuestion;

public class ReverseANumber3 {
		public static void main(String[] args) {
			int input  = 12345 ;
			int rev = 0 ;
		while(input>0) {	
		int 	last =  input%10 ;
			rev = rev*10+last ;
			  input/=10;
		}
		System.out.println("rev  " + rev);
		}
}
