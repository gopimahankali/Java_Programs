package Array_Problems;

public class Avg_Value_From_FirstHalf {
public static void main(String[] args) {
	int[] arr = {10, 20, 30, 40, 50, 60};
	int sum = 0;
	int count = 0;
	for(int i = 0; i < arr.length/2; i++) {
		sum += arr[i];
		count++;
	}
	int avg = sum/count;
	System.out.println("Avg value from firsthalf : "+avg);
}
}
