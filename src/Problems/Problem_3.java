
package Problems;

public class Problem_3 {
	public static void main(String[] args) {
		String str = "I am learning Automation";
		String rev = " " ;
		char[] chars = str.toCharArray();
		for(int i=chars.length-1; i>=0; i--) {
			rev += chars[i];
		}
		System.out.println(rev);
		
	}

}
