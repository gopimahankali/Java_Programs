package Array_Problems;

public class Sum_of_firstHalf_Array {
public static void main(String[] args) {
	int[] arr = {12, 20, 30, 40, 50, 60, 70};
	int sum = 0;
	for(int i = 0; i<arr.length/2; i++) {
		sum += arr[i];
	}
	System.out.println("Sum of first Half of Array : "+sum);
}
}
