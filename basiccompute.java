package basiccompute;
import java.util.Scanner;

public class basiccompute {
	public static void main(String[]args) {
		int num1, num2;
		System.out.print("Enter 1st number: ");
		Scanner input = new Scanner(System.in);
		num1 = Integer.parseInt(input.nextLine());
		System.out.print("Enter 2nd number: ");
		num2 = Integer.parseInt(input.nextLine());
		System.out.println("The Sum is: " + (num1 + num2));
		System.out.println("The Difference is: " + (num1 - num2));
		System.out.println("The Product is: " + (num1 * num2));
	}
}
