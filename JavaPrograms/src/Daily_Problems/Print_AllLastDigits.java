package Daily_Problems;

import java.util.Scanner;

public class Print_AllLastDigits {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		while (num > 0) {
			int digit = num % 10;
			System.out.print(digit + " ");
			num = num / 10;
		}
	}
}
