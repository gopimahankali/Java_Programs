package Daily_Problems;

import java.util.Scanner;

public class Count_of_Digit {
	public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        int count = 0;

	        while (num > 0) {
	            num = num / 10;
	            count++;
	        }

	        System.out.println("Number of digits: " + count);
	}
}
