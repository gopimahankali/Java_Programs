package Array_Problems;

public class AVG_OF_All_Odd_Indexed_Array {
public static void main(String[] args) {
		int[] arr = {12, 20, 30, 40, 50, 60, 70};
		int sum = 0;
		int count = 0;
		for(int i = 0; i<arr.length; i++) {
			if(i % 2 != 0) {
				sum = (sum + arr[i]);
				count++;
			}
		}
		double avg = sum/count;
		System.out.println(sum);
		System.out.println(avg);
}
}
