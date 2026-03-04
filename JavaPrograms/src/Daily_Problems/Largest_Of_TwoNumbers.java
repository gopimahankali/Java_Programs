<<<<<<< HEAD
package Daily_Problems;

import java.util.Scanner;

public class Largest_Of_TwoNumbers {
	/*
	 * W.A.J.P to find the largest of the two numbers?
	 * 
	 */
	public static void main(String[] args) {
		/*
		 * Using Ternary Operator
		 */
		int num1 = 10;
		int num2 = 8;
		int result = num1 > num2 ? num1 : num2;
		System.out.println("Largest Number : " + result);

		/*
		 * Using IF ELSE
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number1 : ");
		int n1 = sc.nextInt();
		System.out.println("Enter Number2 : ");
		int n2 = sc.nextInt();
		if (n1 > n2) {
			System.out.println("Largest Number : " + n1);
		} else {
			System.out.println("Largest Number : " + n2);
		}

	}
}
=======
package Daily_Problems;

import java.util.Scanner;

public class Largest_Of_TwoNumbers {
	/*
	 * W.A.J.P to find the largest of the two numbers?
	 * 
	 */
	public static void main(String[] args) {
		/*
		 * Using Ternary Operator
		 */
		int num1 = 10;
		int num2 = 8;
		int result = num1 > num2 ? num1 : num2;
		System.out.println("Largest Number : " + result);

		/*
		 * Using IF ELSE
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number1 : ");
		int n1 = sc.nextInt();
		System.out.println("Enter Number2 : ");
		int n2 = sc.nextInt();
		if (n1 > n2) {
			System.out.println("Largest Number : " + n1);
		} else {
			System.out.println("Largest Number : " + n2);
		}

	}
}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
