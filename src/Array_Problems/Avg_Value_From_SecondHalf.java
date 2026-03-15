package Array_Problems;

public class Avg_Value_From_SecondHalf {
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50, 60};
		int sum = 0;
		int count = 0;
		for(int i = arr.length/2; i < arr.length; i++) {
			sum += arr[i];
			count++;
		}
		int avg = sum/count;
		System.out.println("Avg value from Secondhalf : "+avg);
	}
}
