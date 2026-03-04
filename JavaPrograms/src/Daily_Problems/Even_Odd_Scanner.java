<<<<<<< HEAD
package Daily_Problems;

import java.util.Scanner;

public class Even_Odd_Scanner {
	/*W.A.J.P to check weather even or odd by 
	 * using the scanner class 
	 * and without using if else?
	 */
	public static void main(String[] args) {
		/*
		 * Using Ternary Operator
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Number");
		int number = sc.nextInt();
		String result = (number%2==0) ? "Even": "Odd";
		
		/*
		 * Using Array
		 */
		System.out.println(result);
		String [] EO = {"EVEN", "ODD"};
		System.out.println("Number is "+EO[number%2]);
	}
}
=======
package Daily_Problems;

import java.util.Scanner;

public class Even_Odd_Scanner {
	/*W.A.J.P to check weather even or odd by 
	 * using the scanner class 
	 * and without using if else?
	 */
	public static void main(String[] args) {
		/*
		 * Using Ternary Operator
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Number");
		int number = sc.nextInt();
		String result = (number%2==0) ? "Even": "Odd";
		
		/*
		 * Using Array
		 */
		System.out.println(result);
		String [] EO = {"EVEN", "ODD"};
		System.out.println("Number is "+EO[number%2]);
	}
}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
