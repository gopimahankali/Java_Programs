package Array_Problems;

public class Average_Value_of_Int_Array {
	public static void main(String[] args) {
		int[] arr = {12, 15, 20, 25, 30};
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
			
		}
		double average = (double)sum/arr.length;
		System.out.println("Average value of the array is: " + average);
	}

}
