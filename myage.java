package myage;

import java.util.Scanner;

public class myage {
	public static void main(String[]args) {
		System.out.print("How old are you? ");
		Scanner input = new Scanner(System.in);
		String age = input.nextLine();
		System.out.println("Your age in int: " + Integer.parseInt(age));
		System.out.println("Your age in double: " + Double.parseDouble(age));
		
	}

}
