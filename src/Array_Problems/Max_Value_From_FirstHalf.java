package Array_Problems;

public class Max_Value_From_FirstHalf {
	public static void main(String[] args) {
		int[] arr = {12, 20, 30, 40, 50, 60, 70, 80};
		int max = Integer.MIN_VALUE;
		for(int i = 0; i<arr.length/2; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("Max value from first half : "+ max);
	}
}
