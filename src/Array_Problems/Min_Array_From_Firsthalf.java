package Array_Problems;

public class Min_Array_From_Firsthalf {
	public static void main(String[] args) {
		int[] arr = {12, 20, 30, 40, 50, 60, 70};
		int min = Integer.MAX_VALUE;
		for(int i = 0; i<arr.length/2; i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.println("Min value from first half : "+min);
	}
}
