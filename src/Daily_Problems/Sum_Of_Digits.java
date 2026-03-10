package Daily_Problems;

import java.util.Scanner;

public class Sum_Of_Digits {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	        int result = 0;
	        while(num>0) {
	        	int digit = num%10;
	        	 result=digit+result;
	        	 num=num/10;
	        	
	        }
	        System.out.println(result);
	}

}
