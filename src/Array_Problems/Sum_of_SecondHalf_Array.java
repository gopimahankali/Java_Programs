package Array_Problems;

public class Sum_of_SecondHalf_Array {
public static void main(String[] args) {
	int[] arr = {12, 20, 30, 40, 50, 60, 70};
	int sum = 0;
	for(int i = arr.length/2; i<arr.length; i++) {
		sum += arr[i];
	}
	System.out.println("Sum of odd indexed array : "+sum);
}
}
