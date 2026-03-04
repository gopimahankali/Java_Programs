<<<<<<< HEAD
package Daily_Problems;

import java.util.Scanner;

public class Even_Odd_Switch {
	/*
	 * W.A.J.P to check even or odd by using switch case?
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Number");
		int number = sc.nextInt();
		switch (number % 2) {
		case 0:
			System.out.println("Even");
			break;
		case 1:
			System.out.println("odd");
			break;
		default:
			System.out.println("Invalid Number");
		}

	}

}
=======
package Daily_Problems;

import java.util.Scanner;

public class Even_Odd_Switch {
	/*
	 * W.A.J.P to check even or odd by using switch case?
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Number");
		int number = sc.nextInt();
		switch (number % 2) {
		case 0:
			System.out.println("Even");
			break;
		case 1:
			System.out.println("odd");
			break;
		default:
			System.out.println("Invalid Number");
		}

	}

}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
