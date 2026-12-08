package practiceProgrammingQuestion;

public class ArmStrongNumber20 {
	public static void main(String[] args) {
		int num = 153 ;
		int temp = num ;
		int sum = 0 ;
		while(num>0) {
			int last = num%10 ;
			 sum = sum + (last*last*last);
			num /=10 ;
		}
		if(temp==sum) {
		System.out.println("Its a armStrong number");
		}
		else {
			System.out.println("Its not a ArmStrong Number");
		}
	}
}
