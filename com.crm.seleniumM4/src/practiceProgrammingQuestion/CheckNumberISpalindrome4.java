package practiceProgrammingQuestion;

public class CheckNumberISpalindrome4 {
		public static void main(String[] args) {
			int num = 1221;
			int temp = num ;
			int rev = 0;
			
			while(num>0) {
				int last = num%10;
				rev= rev*10+last;
				num/=10;
			}
			
			if (temp==rev) {
				System.out.println("Number is palindrome");
			}
			
			else {
				System.out.println("is not palindrome");
			}
		}
}
