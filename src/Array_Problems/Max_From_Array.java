package Array_Problems;

public class Max_From_Array {
	public static void main(String[] args) {
		int[] arr = { 15, 21, 34, 14, 5 };
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]>max) {
				max = arr[i]; 
				
			}
		}
		System.out.println("Maximum element in the array: " + max);
	}
}
