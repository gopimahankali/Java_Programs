package Array_Problems;

public class Min_Value_EvenIndexed_Array {
	public static void main(String[] ars) {
        int[] arr = {1, 32, 44, 15, 18};
        int min = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++) {
            if(i % 2 == 0) {  
                if(arr[i] < min) {
                    min = arr[i];
                }
            }
        }

        System.out.println(min);
    }

}
