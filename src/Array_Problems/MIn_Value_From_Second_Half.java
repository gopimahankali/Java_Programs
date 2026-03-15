package Array_Problems;

public class MIn_Value_From_Second_Half {
	public static void main(String[] args) {
		int[] arr = {12, 20, 30, 40, 50, 60, 70};
		int min = Integer.MAX_VALUE;
		for(int i = arr.length/2; i<arr.length; i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.println("Min value from second half : "+min);
	}
}
