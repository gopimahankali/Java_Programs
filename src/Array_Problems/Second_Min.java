package Array_Problems;

public class Second_Min {
	public static void main(String[] args) {
		int[] arr = { 15, 21, 34, 14, 5 };
		int first = Integer.MAX_VALUE;
		int second = Integer.MAX_VALUE;
		for (int number : arr) {
			if(number < first) {
				second = first;
				first = number;
			}	
		}
		System.out.println("2nd Minimum in the array : "+second);
	}
}
