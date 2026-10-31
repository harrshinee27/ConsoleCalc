import java.util.Scanner;

public class ConsoleCalc {

	public static void main(String[] args) {
		Scanner hk = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int a = hk.nextInt();
		hk.nextLine();
		System.out.println("Enter the operators(+,-,*,/): ");
		String op= hk.nextLine();
		System.out.println("Enter the second number: ");
		int b = hk.nextInt();
		int result;
		if(op.equals("+")) {
			 result = a+b;
			 System.out.println("Result: "+result);
		}
		else if(op.equals("-")) {
			 result = a-b;
			 System.out.println("Result: "+result);
			
		}
		else if(op.equals("*")) {
			 result = a*b;
			 System.out.println("Result: "+result);
		}
		else if(op.equals("/")) {
			if(b==0) {
			System.out.println("Undefined Value");
			}
		
		else {
			 result = a/b;
			 System.out.println("Result: "+result);
		}
		}
		
	}

}