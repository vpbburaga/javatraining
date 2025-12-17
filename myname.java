package myname;
import java.util.Scanner;

public class myname {
	public static void main(String[]args) {
		System.out.print("What is your name? ");
		Scanner input = new Scanner(System.in);
		String myname = input.nextLine();
		System.out.println("Your name is " + myname);
	
	}
}
