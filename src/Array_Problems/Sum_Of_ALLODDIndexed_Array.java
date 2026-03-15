package Array_Problems;

public class Sum_Of_ALLODDIndexed_Array {
	public static void main(String[] args) {
		int[] arr = { 12, 15, 20, 25, 30 };
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			if (i % 2 != 0)
				sum += arr[i];
		}
		System.out.println(sum);
	}
}
