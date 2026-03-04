<<<<<<< HEAD
package Daily_Problems;

public class Largest_Of_Three_Numbers {
	/*
	 * W.A.J.P to find the largest of the three numbers?
	 */
	public static void main(String[] args) {
		/*
		 * Using Ternary Operator
		 */
		int num1 = 10;
		int num2 = 20;
		int num3 = 15;
		int result = num1 > num2 ? (num1 > num3 ? num1:num3):(num2 > num3 ? num2:num3);
		System.out.println("Largest Number Is : "+result);
		
		/*
		 * Using IF ELSE
		 */
		if(num1>num2 && num1>num3) {
			System.out.println("Largest Number Is : "+num1);
		}else if(num2>num1 && num2>num3) {
			System.out.println("Largest Number Is : "+num2);
		}else {
			System.out.println("Largest Number Is : "+num3);
		}

	}

}
=======
package Daily_Problems;

public class Largest_Of_Three_Numbers {
	/*
	 * W.A.J.P to find the largest of the three numbers?
	 */
	public static void main(String[] args) {
		/*
		 * Using Ternary Operator
		 */
		int num1 = 10;
		int num2 = 20;
		int num3 = 15;
		int result = num1 > num2 ? (num1 > num3 ? num1:num3):(num2 > num3 ? num2:num3);
		System.out.println("Largest Number Is : "+result);
		
		/*
		 * Using IF ELSE
		 */
		if(num1>num2 && num1>num3) {
			System.out.println("Largest Number Is : "+num1);
		}else if(num2>num1 && num2>num3) {
			System.out.println("Largest Number Is : "+num2);
		}else {
			System.out.println("Largest Number Is : "+num3);
		}

	}

}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
