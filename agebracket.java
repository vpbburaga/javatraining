package agebracket;
import java.util.Scanner;

public class agebracket {
	public static void main (String[]args) {
		System.out.print("Enter your age: ");
		Scanner input = new Scanner(System.in);
		int age = Integer.parseInt(input.nextLine());
		if (age < 18) 
			System.out.println("Minor");
		else if (age >= 60)
			System.out.println("Senior");
		else
			System.out.println("Adult");
	}
}
