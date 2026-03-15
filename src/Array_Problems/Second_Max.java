package Array_Problems;

public class Second_Max {
	public static void main(String[] args) {
		int[] arr = { 15, 21, 32,4, 14, 5,2 };
		int first = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		for (int number : arr) {
			if(number > first) {
				second = first;
				first = number;
			}	
		}
		System.out.println("2nd Maximum in the array : "+second);
	}

}
