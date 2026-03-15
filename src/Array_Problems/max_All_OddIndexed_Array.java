package Array_Problems;

public class max_All_OddIndexed_Array {
	public static void main(String[] ars) {
        int[] arr = {1, 32, 44, 15, 18};
        int max = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++) {
            if(i % 2 != 0) {  
                if(arr[i] > max) {
                    max = arr[i];
                }
            }
        }

        System.out.println(max);
    }


}
